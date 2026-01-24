/*
 * Copyright (c) 2024, Adrian-99
 * All rights reserved.
 *
 * This source code is licensed under the BSD-style license found in the
 * LICENSE file in the root directory of this source tree.
 */

package com.github.adrian99.javainsim.api.insim.packets;

import com.github.adrian99.javainsim.api.insim.packets.enums.PacketType;
import com.github.adrian99.javainsim.api.insim.packets.flags.PlayerHandicapsFlag;
import com.github.adrian99.javainsim.api.insim.packets.structures.PlayerHandicaps;
import com.github.adrian99.javainsim.testutil.AbstractPacketTest;
import com.github.adrian99.javainsim.testutil.MockedInSimConnection;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.util.List;
import java.util.Set;

import static com.github.adrian99.javainsim.testutil.AssertionUtils.*;
import static org.junit.jupiter.api.Assertions.*;

class PlhPacketTest extends AbstractPacketTest {
    @Test
    void createPlhPacket() {
        testInstructionPacket(
                valuesProvider -> new PlhPacket(List.of(
                        new PlayerHandicaps(
                                valuesProvider.byteValue().nextRandomPacketValue(),
                                false,
                                null,
                                5
                        ),
                        new PlayerHandicaps(
                                valuesProvider.byteValue().nextRandomPacketValue(),
                                true,
                                50,
                                null
                        ),
                        new PlayerHandicaps(
                                valuesProvider.byteValue().nextRandomPacketValue(),
                                true,
                                200,
                                25
                        )
                )),
                (builder, valuesProvider) ->
                        builder.append(4, 66, 0, 3)
                                .append(valuesProvider.byteValue().correspondingLfsValue())
                                .append(2, 0, 5)
                                .append(valuesProvider.byteValue().correspondingLfsValue())
                                .append(-127, 50, 0)
                                .append(valuesProvider.byteValue().correspondingLfsValue())
                                .append(-125, -56, 25)
        );
    }

    @Test
    void readPlhPacket() {
        testInfoPacket(
                PlhPacket.class,
                PacketType.PLH,
                (builder, valuesProvider) ->
                        builder.append(3)
                                .append(valuesProvider.byteValue().nextRandomLfsValue())
                                .append(2, 0, 5)
                                .append(valuesProvider.byteValue().nextRandomLfsValue())
                                .append(1, -106, 0)
                                .append(valuesProvider.byteValue().nextRandomLfsValue())
                                .append(3, 90, 10),
                (packet, valuesProvider) -> {
                    assertEquals(3, packet.getNumP());
                    assertEquals(valuesProvider.byteValue().correspondingPacketValue(), packet.getHCaps().get(0).getPlid());
                    assertFlagsEqual(PlayerHandicapsFlag.class, Set.of(PlayerHandicapsFlag.SET_TRES), packet.getHCaps().get(0).getFlags());
                    assertEquals(0, packet.getHCaps().get(0).getHMass());
                    assertEquals(5, packet.getHCaps().get(0).getHTRes());
                    assertEquals(valuesProvider.byteValue().correspondingPacketValue(), packet.getHCaps().get(1).getPlid());
                    assertFlagsEqual(PlayerHandicapsFlag.class, Set.of(PlayerHandicapsFlag.SET_MASS), packet.getHCaps().get(1).getFlags());
                    assertEquals(150, packet.getHCaps().get(1).getHMass());
                    assertEquals(0, packet.getHCaps().get(1).getHTRes());
                    assertEquals(valuesProvider.byteValue().correspondingPacketValue(), packet.getHCaps().get(2).getPlid());
                    assertFlagsEqual(PlayerHandicapsFlag.class, Set.of(PlayerHandicapsFlag.SET_MASS, PlayerHandicapsFlag.SET_TRES), packet.getHCaps().get(2).getFlags());
                    assertEquals(90, packet.getHCaps().get(2).getHMass());
                    assertEquals(10, packet.getHCaps().get(2).getHTRes());
                }
        );
    }

    @Test
    void requestPlhPacket() throws IOException {
        var inSimConnectionMock = new MockedInSimConnection();

        PlhPacket.request(inSimConnectionMock).listen((inSimConnection, packet) -> {});

        var expectedRequestPacketBytes = new byte[] { 1, 3, 0, 28 };
        assertRequestPacketBytesEqual(expectedRequestPacketBytes, inSimConnectionMock.assertAndPopSentPacketBytes());
    }
}
