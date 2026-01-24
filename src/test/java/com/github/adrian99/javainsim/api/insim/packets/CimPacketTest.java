/*
 * Copyright (c) 2023, Adrian-99
 * All rights reserved.
 *
 * This source code is licensed under the BSD-style license found in the
 * LICENSE file in the root directory of this source tree.
 */

package com.github.adrian99.javainsim.api.insim.packets;

import com.github.adrian99.javainsim.api.insim.packets.enums.*;
import com.github.adrian99.javainsim.testutil.AbstractPacketTest;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class CimPacketTest extends AbstractPacketTest {
    @Test
    void readCimPacket_withNormalMode() {
        testInfoPacket(
                CimPacket.class,
                PacketType.CIM,
                (builder, valuesProvider) ->
                        builder.append(valuesProvider.byteValue().nextRandomLfsValue())
                                .append(0, 2, 0, 0),
                (packet, valuesProvider) -> {
                    assertEquals(valuesProvider.byteValue().correspondingPacketValue(), packet.getUcid());
                    assertEquals(InterfaceMode.NORMAL, packet.getMode());
                    assertTrue(packet.getNormalSubmode().isPresent());
                    assertEquals(NormalInterfaceSubmode.WHEEL_DAMAGE, packet.getNormalSubmode().get());
                    assertTrue(packet.getGarageSubmode().isEmpty());
                    assertTrue(packet.getShiftUSubmode().isEmpty());
                    assertEquals(ObjectType.NULL, packet.getSelType());
                }
        );
    }

    @Test
    void readCimPacket_withGarageMode() {
        testInfoPacket(
                CimPacket.class,
                PacketType.CIM,
                (builder, valuesProvider) ->
                        builder.append(valuesProvider.byteValue().nextRandomLfsValue())
                                .append(3, 5, 0, 0),
                (packet, valuesProvider) -> {
                    assertEquals(valuesProvider.byteValue().correspondingPacketValue(), packet.getUcid());
                    assertEquals(InterfaceMode.GARAGE, packet.getMode());
                    assertTrue(packet.getNormalSubmode().isEmpty());
                    assertTrue(packet.getGarageSubmode().isPresent());
                    assertEquals(GarageInterfaceSubmode.DRIVE, packet.getGarageSubmode().get());
                    assertTrue(packet.getShiftUSubmode().isEmpty());
                    assertEquals(ObjectType.NULL, packet.getSelType());
                }
        );
    }

    @Test
    void readCimPacket_withShiftUMode() {
        testInfoPacket(
                CimPacket.class,
                PacketType.CIM,
                (builder, valuesProvider) ->
                        builder.append(valuesProvider.byteValue().nextRandomLfsValue())
                                .append(6, 2, -118, 0),
                (packet, valuesProvider) -> {
                    assertEquals(valuesProvider.byteValue().correspondingPacketValue(), packet.getUcid());
                    assertEquals(InterfaceMode.SHIFTU, packet.getMode());
                    assertTrue(packet.getNormalSubmode().isEmpty());
                    assertTrue(packet.getGarageSubmode().isEmpty());
                    assertTrue(packet.getShiftUSubmode().isPresent());
                    assertEquals(ShiftUInterfaceSubmode.EDIT, packet.getShiftUSubmode().get());
                    assertEquals(ObjectType.POST_RED, packet.getSelType());
                }
        );
    }

    @Test
    void readCimPacket_withOtherMode() {
        testInfoPacket(
                CimPacket.class,
                PacketType.CIM,
                (builder, valuesProvider) ->
                        builder.append(valuesProvider.byteValue().nextRandomLfsValue())
                                .append(4, 0, 1, 0),
                (packet, valuesProvider) -> {
                    assertEquals(valuesProvider.byteValue().correspondingPacketValue(), packet.getUcid());
                    assertEquals(InterfaceMode.CAR_SELECT, packet.getMode());
                    assertTrue(packet.getNormalSubmode().isEmpty());
                    assertTrue(packet.getGarageSubmode().isEmpty());
                    assertTrue(packet.getShiftUSubmode().isEmpty());
                    assertEquals(ObjectType.NULL, packet.getSelType());
                }
        );
    }
}
