/*
 * Copyright (c) 2024, Adrian-99
 * All rights reserved.
 *
 * This source code is licensed under the BSD-style license found in the
 * LICENSE file in the root directory of this source tree.
 */

package com.github.adrian99.javainsim.api.insim.packets;

import com.github.adrian99.javainsim.api.insim.packets.enums.License;
import com.github.adrian99.javainsim.testutil.AbstractPacketTest;
import com.github.adrian99.javainsim.testutil.AssertionUtils;
import com.github.adrian99.javainsim.testutil.MockedInSimConnection;
import org.junit.jupiter.api.Test;
import com.github.adrian99.javainsim.api.insim.packets.enums.Language;
import com.github.adrian99.javainsim.api.insim.packets.enums.PacketType;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.*;

class NciPacketTest extends AbstractPacketTest {
    @Test
    void readNciPacket() {
        testInfoPacket(
                NciPacket.class,
                PacketType.NCI,
                (builder, valuesProvider) ->
                        builder.append(valuesProvider.byteValue().nextRandomLfsValue())
                                .append(17, 2, 0, 0)
                                .append(valuesProvider.unsignedValue().nextRandomLfsValue())
                                .append(54, 120, -95, 64),
                (packet, valuesProvider) -> {
                    assertEquals(valuesProvider.byteValue().correspondingPacketValue(), packet.getUcid());
                    assertEquals(Language.POLSKI, packet.getLanguage());
                    assertEquals(License.S2, packet.getLicense());
                    assertEquals(valuesProvider.unsignedValue().correspondingPacketValue(), packet.getUserId());
                    assertEquals(1084323894L, packet.getIpAddress().getUnsignedValue());
                    assertEquals("64.161.120.54", packet.getIpAddress().getStringValue());
                }
        );
    }

    @Test
    void requestNciPacket() throws IOException {
        var inSimConnectionMock = new MockedInSimConnection();

        NciPacket.request(inSimConnectionMock).listen(((inSimConnection, packet) -> {}));

        var expectedRequestPacketBytes = new byte[] { 1, 3, 0, 23 };
        AssertionUtils.assertRequestPacketBytesEqual(expectedRequestPacketBytes, inSimConnectionMock.assertAndPopSentPacketBytes());
    }
}
