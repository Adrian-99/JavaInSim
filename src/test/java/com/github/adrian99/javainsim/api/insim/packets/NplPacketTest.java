/*
 * Copyright (c) 2023, Adrian-99
 * All rights reserved.
 *
 * This source code is licensed under the BSD-style license found in the
 * LICENSE file in the root directory of this source tree.
 */

package com.github.adrian99.javainsim.api.insim.packets;

import com.github.adrian99.javainsim.api.common.enums.DefaultCar;
import com.github.adrian99.javainsim.testutil.AbstractPacketTest;
import com.github.adrian99.javainsim.testutil.AssertionUtils;
import com.github.adrian99.javainsim.testutil.MockedInSimConnection;
import org.junit.jupiter.api.Test;
import com.github.adrian99.javainsim.api.insim.packets.enums.PacketType;
import com.github.adrian99.javainsim.api.insim.packets.enums.TyreCompound;
import com.github.adrian99.javainsim.api.insim.packets.flags.PassengerFlag;
import com.github.adrian99.javainsim.api.insim.packets.flags.PlayerFlag;
import com.github.adrian99.javainsim.api.insim.packets.flags.PlayerTypeFlag;
import com.github.adrian99.javainsim.api.insim.packets.flags.SetupFlag;

import java.io.IOException;
import java.util.Set;

import static com.github.adrian99.javainsim.testutil.AssertionUtils.*;
import static org.junit.jupiter.api.Assertions.*;

class NplPacketTest extends AbstractPacketTest {
    @Test
    void readNplPacket() {
        testInfoPacket(
                NplPacket.class,
                PacketType.NPL,
                (builder, valuesProvider) ->
                        builder.append(valuesProvider.byteValue().nextRandomLfsValue())
                                .append(valuesProvider.byteValue().nextRandomLfsValue())
                                .append(6, 9, 50, 80, 108, 97, 121, 101,
                                        114, 0, 0, 0, 0, 0, 0, 0,
                                        0, 0, 0, 0, 0, 0, 0, 0,
                                        0, 0, 0, 77, 121, 32, 80, 108,
                                        97, 116, 101, 85, 70, 49, 0, 100,
                                        101, 102, 97, 117, 108, 116, 0, 0,
                                        0, 0, 0, 0, 0, 0, 0, 5,
                                        5, 5, 5)
                                .append(valuesProvider.byteValue().nextRandomLfsValue())
                                .append(valuesProvider.byteValue().nextRandomLfsValue())
                                .append(valuesProvider.byteValue().nextRandomLfsValue())
                                .append(100)
                                .append(valuesProvider.byteValue().nextRandomLfsValue())
                                .append(valuesProvider.byteValue().nextRandomLfsValue())
                                .append(0, 0, 7)
                                .append(valuesProvider.byteValue().nextRandomLfsValue())
                                .append(valuesProvider.byteValue().nextRandomLfsValue())
                                .append(valuesProvider.byteValue().nextRandomLfsValue()),
                (packet, valuesProvider) -> {
                    assertEquals(valuesProvider.byteValue().correspondingPacketValue(), packet.getPlid());
                    assertEquals(valuesProvider.byteValue().correspondingPacketValue(), packet.getUcid());
                    assertFlagsEqual(PlayerTypeFlag.class, Set.of(PlayerTypeFlag.AI, PlayerTypeFlag.REMOTE), packet.getPType());
                    assertFlagsEqual(
                            PlayerFlag.class,
                            Set.of(
                                    PlayerFlag.LEFTSIDE,
                                    PlayerFlag.AUTOGEARS,
                                    PlayerFlag.AUTOCLUTCH,
                                    PlayerFlag.KB_STABILISED,
                                    PlayerFlag.CUSTOM_VIEW
                            ),
                            packet.getFlags()
                    );
                    assertEquals("Player", packet.getPName());
                    assertEquals("My Plate", packet.getPlate());
                    assertCarEquals(DefaultCar.UF1, packet.getCar());
                    assertEquals("default", packet.getSName());
                    assertEquals(TyreCompound.ROAD_NORMAL, packet.getTyres().getFrontLeft());
                    assertEquals(TyreCompound.ROAD_NORMAL, packet.getTyres().getFrontRight());
                    assertEquals(TyreCompound.ROAD_NORMAL, packet.getTyres().getRearLeft());
                    assertEquals(TyreCompound.ROAD_NORMAL, packet.getTyres().getRearRight());
                    assertEquals(valuesProvider.byteValue().correspondingPacketValue(), packet.getHMass());
                    assertEquals(valuesProvider.byteValue().correspondingPacketValue(), packet.getHTRes());
                    assertEquals(valuesProvider.byteValue().correspondingPacketValue(), packet.getModel());
                    assertFlagsEqual(
                            PassengerFlag.class,
                            Set.of(PassengerFlag.REAR_LEFT_MALE, PassengerFlag.REAR_MIDDLE_FEMALE, PassengerFlag.REAR_RIGHT_MALE),
                            packet.getPass()
                    );
                    assertEquals(valuesProvider.byteValue().correspondingPacketValue(), packet.getRWAdj());
                    assertEquals(valuesProvider.byteValue().correspondingPacketValue(), packet.getFWAdj());
                    assertFlagsEqual(
                            SetupFlag.class,
                            Set.of(SetupFlag.SYMM_WHEELS, SetupFlag.TC_ENABLE, SetupFlag.ABS_ENABLE),
                            packet.getSetF()
                    );
                    assertEquals(valuesProvider.byteValue().correspondingPacketValue(), packet.getNumP());
                    assertEquals(valuesProvider.byteValue().correspondingPacketValue(), packet.getConfig());
                    assertEquals(valuesProvider.byteValue().correspondingPacketValue(), packet.getFuel());
                }
        );
    }

    @Test
    void requestNplPacket() throws IOException {
        var inSimConnectionMock = new MockedInSimConnection();

        NplPacket.request(inSimConnectionMock).listen(((inSimConnection, packet) -> {}));

        var expectedRequestPacketBytes = new byte[] { 1, 3, 0, 14 };
        AssertionUtils.assertRequestPacketBytesEqual(expectedRequestPacketBytes, inSimConnectionMock.assertAndPopSentPacketBytes());
    }
}
