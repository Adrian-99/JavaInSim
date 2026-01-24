/*
 * Copyright (c) 2023, Adrian-99
 * All rights reserved.
 *
 * This source code is licensed under the BSD-style license found in the
 * LICENSE file in the root directory of this source tree.
 */

package com.github.adrian99.javainsim.api.insim.packets;

import com.github.adrian99.javainsim.testutil.AbstractPacketTest;
import com.github.adrian99.javainsim.testutil.AssertionUtils;
import com.github.adrian99.javainsim.testutil.MockedInSimConnection;
import org.junit.jupiter.api.Test;
import com.github.adrian99.javainsim.api.insim.packets.enums.PacketType;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static com.github.adrian99.javainsim.testutil.AssertionUtils.*;

class SlcPacketTest extends AbstractPacketTest {
    @Test
    void readSlcPacket() {
        testInfoPacket(
                SlcPacket.class,
                PacketType.SLC,
                (builder, valuesProvider) ->
                        builder.append(valuesProvider.byteValue().nextRandomLfsValue())
                                .append(-63, 104, 74, 0),
                (castedReadPacket, valuesProvider) -> {
                    assertEquals(valuesProvider.byteValue().correspondingPacketValue(), castedReadPacket.getUcid());
                    assertCarEquals("4A68C1", castedReadPacket.getCar());
                }
        );
    }

    @Test
    void requestSlcPacket() throws IOException {
        var inSimConnectionMock = new MockedInSimConnection();

        SlcPacket.request(inSimConnectionMock).listen(((inSimConnection, packet) -> {}));

        var expectedRequestPacketBytes = new byte[] { 1, 3, 0, 26 };
        AssertionUtils.assertRequestPacketBytesEqual(expectedRequestPacketBytes, inSimConnectionMock.assertAndPopSentPacketBytes());
    }
}
