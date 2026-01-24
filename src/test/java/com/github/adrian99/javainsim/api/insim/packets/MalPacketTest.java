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
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class MalPacketTest extends AbstractPacketTest {
    @Test
    void createMalPacket() {
        testInstructionPacket(
                valuesProvider -> new MalPacket(
                        List.of("31A475", "DB2790", "2C6037", "A03FE5")
                ),
                (builder, valuesProvider) ->
                        builder.append(6, 65, 0, 4, 0, 0, 0, 0,
                                117, -92, 49, 0, -112, 39, -37, 0,
                                55, 96, 44, 0, -27, 63, -96, 0)
        );
    }

    @Test
    void readMalPacket() {
        testInfoPacket(
                MalPacket.class,
                PacketType.MAL,
                (builder, valuesProvider) ->
                        builder.append(3)
                                .append(valuesProvider.byteValue().nextRandomLfsValue())
                                .append(0, 0, 0, 46, 71, 61, 0, 54,
                                        -84, 87, 0, -72, 65, -97, 0),
                (packet, valuesProvider) -> {
                    assertEquals(3, packet.getNumM());
                    assertEquals(valuesProvider.byteValue().correspondingPacketValue(), packet.getUcid());
                    assertEquals(3, packet.getSkinId().size());
                    assertEquals("3D472E", packet.getSkinId().get(0));
                    assertEquals("57AC36", packet.getSkinId().get(1));
                    assertEquals("9F41B8", packet.getSkinId().get(2));
                }
        );
    }

    @Test
    void requestMalPacket() throws IOException {
        var inSimConnectionMock = new MockedInSimConnection();

        MalPacket.request(inSimConnectionMock).listen(((inSimConnection, packet) -> {}));

        var expectedRequestPacketBytes = new byte[] { 1, 3, 0, 27 };
        AssertionUtils.assertRequestPacketBytesEqual(expectedRequestPacketBytes, inSimConnectionMock.assertAndPopSentPacketBytes());
    }
}
