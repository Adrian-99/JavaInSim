/*
 * Copyright (c) 2023, Adrian-99
 * All rights reserved.
 *
 * This source code is licensed under the BSD-style license found in the
 * LICENSE file in the root directory of this source tree.
 */

package com.github.adrian99.javainsim.api.insim.packets;

import com.github.adrian99.javainsim.testutil.AbstractPacketTest;
import com.github.adrian99.javainsim.testutil.MockedInSimConnection;
import org.junit.jupiter.api.Test;
import com.github.adrian99.javainsim.api.common.enums.DefaultCar;
import com.github.adrian99.javainsim.api.insim.packets.enums.PacketType;
import com.github.adrian99.javainsim.api.insim.packets.flags.ConfirmationFlag;
import com.github.adrian99.javainsim.api.insim.packets.flags.PlayerFlag;

import java.io.IOException;
import java.util.Set;

import static com.github.adrian99.javainsim.testutil.AssertionUtils.*;
import static com.github.adrian99.javainsim.testutil.AssertionUtils.assertFlagsEqual;
import static org.junit.jupiter.api.Assertions.*;

class ResPacketTest extends AbstractPacketTest {
    @Test
    void readResPacket() {
        testInfoPacket(
                ResPacket.class,
                PacketType.RES,
                (builder, valuesProvider) ->
                        builder.append(valuesProvider.byteValue().nextRandomLfsValue())
                                .append(116, 104, 101, 95, 117, 115, 101, 114,
                                        0, 0, 0, 0, 0, 0, 0, 0,
                                        0, 0, 0, 0, 0, 0, 0, 0,
                                        94, 50, 85, 115, 101, 114, 94, 51,
                                        78, 97, 109, 101, 0, 0, 0, 0,
                                        0, 0, 0, 0, 0, 0, 0, 0,
                                        85, 115, 114, 80, 108, 97, 116, 101,
                                        76, 88, 52, 0)
                                .append(valuesProvider.unsignedValue().nextRandomLfsValue())
                                .append(valuesProvider.unsignedValue().nextRandomLfsValue())
                                .append(0)
                                .append(valuesProvider.byteValue().nextRandomLfsValue())
                                .append(65, 0)
                                .append(valuesProvider.wordValue().nextRandomLfsValue())
                                .append(-111, 1)
                                .append(valuesProvider.byteValue().nextRandomLfsValue())
                                .append(valuesProvider.byteValue().nextRandomLfsValue())
                                .append(valuesProvider.wordValue().nextRandomLfsValue()),
                (packet, valuesProvider) -> {
                    assertEquals(valuesProvider.byteValue().correspondingPacketValue(), packet.getPlid());
                    assertEquals("the_user", packet.getUName());
                    assertEquals("^2User^3Name", packet.getPName());
                    assertEquals("UsrPlate", packet.getPlate());
                    assertCarEquals(DefaultCar.LX4, packet.getCar());
                    assertEquals(valuesProvider.unsignedValue().correspondingPacketValue(), packet.getTTime());
                    assertEquals(valuesProvider.unsignedValue().correspondingPacketValue(), packet.getBTime());
                    assertEquals(valuesProvider.byteValue().correspondingPacketValue(), packet.getNumStops());
                    assertFlagsEqual(
                            ConfirmationFlag.class,
                            Set.of(ConfirmationFlag.MENTIONED, ConfirmationFlag.DID_NOT_PIT, ConfirmationFlag.DISQ),
                            packet.getConfirm()
                    );
                    assertEquals(valuesProvider.wordValue().correspondingPacketValue(), packet.getLapsDone());
                    assertFlagsEqual(
                            PlayerFlag.class,
                            Set.of(PlayerFlag.LEFTSIDE, PlayerFlag.SHIFTER, PlayerFlag.AXIS_CLUTCH, PlayerFlag.INPITS),
                            packet.getFlags()
                    );
                    assertEquals(valuesProvider.byteValue().correspondingPacketValue(), packet.getResultNum());
                    assertEquals(valuesProvider.byteValue().correspondingPacketValue(), packet.getNumRes());
                    assertEquals(valuesProvider.wordValue().correspondingPacketValue(), packet.getPSeconds());
                }
        );
    }

    @Test
    void requestResPacket() throws IOException {
        var inSimConnectionMock = new MockedInSimConnection();

        ResPacket.request(inSimConnectionMock).listen(((inSimConnection, packet) -> {}));

        var expectedRequestPacketBytes = new byte[] { 1, 3, 0, 15 };
        assertRequestPacketBytesEqual(expectedRequestPacketBytes, inSimConnectionMock.assertAndPopSentPacketBytes());
    }
}
