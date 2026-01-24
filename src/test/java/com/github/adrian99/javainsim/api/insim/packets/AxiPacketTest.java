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

class AxiPacketTest extends AbstractPacketTest {
    @Test
    void readAxiPacket() {
        testInfoPacket(
                AxiPacket.class,
                PacketType.AXI,
                (builder, valuesProvider) ->
                        builder.append(0)
                                .append(valuesProvider.byteValue().nextRandomLfsValue())
                                .append(valuesProvider.byteValue().nextRandomLfsValue())
                                .append(valuesProvider.wordValue().nextRandomLfsValue())
                                .append(116, 101, 115, 116,
                                        95, 108, 97, 121,
                                        111, 117, 116, 95,
                                        110, 97, 109, 101,
                                        0, 0, 0, 0,
                                        0, 0, 0, 0,
                                        0, 0, 0, 0,
                                        0, 0, 0, 0),
                (packet, valuesProvider) -> {
                    assertEquals(valuesProvider.byteValue().correspondingPacketValue(), packet.getAXStart());
                    assertEquals(valuesProvider.byteValue().correspondingPacketValue(), packet.getNumCP());
                    assertEquals(valuesProvider.wordValue().correspondingPacketValue(), packet.getNumO());
                    assertEquals("test_layout_name", packet.getLName());
                }
        );
    }

    @Test
    void requestAxiPacket() throws IOException {
        var inSimConnectionMock = new MockedInSimConnection();

        AxiPacket.request(inSimConnectionMock).listen((connection, packet) -> {});

        var expectedRequestPacketBytes = new byte[] { 1, 3, 0, 20 };
        AssertionUtils.assertRequestPacketBytesEqual(expectedRequestPacketBytes, inSimConnectionMock.assertAndPopSentPacketBytes());
    }
}
