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

import static org.junit.jupiter.api.Assertions.*;

class IsmPacketTest extends AbstractPacketTest {
    @Test
    void readIsmPacket() {
        testInfoPacket(
                IsmPacket.class,
                PacketType.ISM,
                (builder, valuesProvider) ->
                        builder.append(0, 1, 0, 0, 0, 69, 120, 97, 109, 112, 108, 101, 32, 76, 70, 83,
                                32, 83, 101, 114, 118, 101, 114, 0, 0, 0, 0, 0, 0, 0, 0, 0,
                                0, 0, 0, 0, 0),
                (packet, valuesProvider) -> {
                    assertTrue(packet.isHost());
                    assertEquals("Example LFS Server", packet.getHName());
                }
        );
    }

    @Test
    void requestIsmPacket() throws IOException {
        var inSimConnectionMock = new MockedInSimConnection();

        IsmPacket.request(inSimConnectionMock).listen(((inSimConnection, packet) -> {}));

        var expectedRequestPacketBytes = new byte[] { 1, 3, 0, 10 };
        AssertionUtils.assertRequestPacketBytesEqual(expectedRequestPacketBytes, inSimConnectionMock.assertAndPopSentPacketBytes());
    }
}
