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
import com.github.adrian99.javainsim.api.insim.packets.enums.Product;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.*;

class VerPacketTest extends AbstractPacketTest {
    @Test
    void readVerPacket() {
        testInfoPacket(
                VerPacket.class,
                PacketType.VER,
                (builder, valuesProvider) ->
                        builder.append(0, 48, 46, 55, 68, 0, 0, 0, 0, 83, 51, 0, 0, 0, 0, 9, 0),
                (packet, valuesProvider) -> {
                    assertEquals("0.7D", packet.getVersion());
                    assertEquals(Product.S3, packet.getProduct());
                    assertEquals(9, packet.getInSimVer());
                }
        );
    }

    @Test
    void requestVerPacket() throws IOException {
        var inSimConnectionMock = new MockedInSimConnection();

        VerPacket.request(inSimConnectionMock).listen(((inSimConnection, packet) -> {}));

        var expectedRequestPacketBytes = new byte[] { 1, 3, 0, 1 };
        AssertionUtils.assertRequestPacketBytesEqual(expectedRequestPacketBytes, inSimConnectionMock.assertAndPopSentPacketBytes());
    }
}
