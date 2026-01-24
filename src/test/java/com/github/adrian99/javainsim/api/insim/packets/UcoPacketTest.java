/*
 * Copyright (c) 2023, Adrian-99
 * All rights reserved.
 *
 * This source code is licensed under the BSD-style license found in the
 * LICENSE file in the root directory of this source tree.
 */

package com.github.adrian99.javainsim.api.insim.packets;

import com.github.adrian99.javainsim.api.insim.packets.structures.objectinfo.InSimCheckpointInfo;
import com.github.adrian99.javainsim.api.insim.packets.structures.objectinfo.InSimCircleInfo;
import com.github.adrian99.javainsim.testutil.AbstractPacketTest;
import org.junit.jupiter.api.Test;
import com.github.adrian99.javainsim.api.insim.packets.enums.InSimCheckpointType;
import com.github.adrian99.javainsim.api.insim.packets.enums.ObjectType;
import com.github.adrian99.javainsim.api.insim.packets.enums.PacketType;
import com.github.adrian99.javainsim.api.insim.packets.enums.UcoAction;

import static org.junit.jupiter.api.Assertions.*;

class UcoPacketTest extends AbstractPacketTest {
    @Test
    void readUcoPacket_forInSimCheckpoint() {
        testInfoPacket(
                UcoPacket.class,
                PacketType.UCO,
                (builder, valuesProvider) ->
                        builder.append(valuesProvider.byteValue().nextRandomLfsValue())
                                .append(0, 0, 0, 0)
                                .append(valuesProvider.unsignedValue().nextRandomLfsValue())
                                .append(valuesProvider.byteValue().nextRandomLfsValue())
                                .append(valuesProvider.byteValue().nextRandomLfsValue())
                                .append(valuesProvider.byteValue().nextRandomLfsValue())
                                .append(valuesProvider.byteValue().nextRandomLfsValue())
                                .append(valuesProvider.shortValue().nextRandomLfsValue())
                                .append(valuesProvider.shortValue().nextRandomLfsValue())
                                .append(valuesProvider.shortValue().nextRandomLfsValue())
                                .append(valuesProvider.shortValue().nextRandomLfsValue())
                                .append(valuesProvider.byteValue().nextRandomLfsValue())
                                .append(-67, -4)
                                .append(valuesProvider.byteValue().nextRandomLfsValue()),
                (packet, valuesProvider) -> {
                    assertEquals(valuesProvider.byteValue().correspondingPacketValue(), packet.getPlid());
                    assertEquals(UcoAction.CIRCLE_ENTER, packet.getUcoAction());
                    assertEquals(valuesProvider.unsignedValue().correspondingPacketValue(), packet.getTime());
                    assertEquals(valuesProvider.byteValue().correspondingPacketValue(), packet.getC().getDirection());
                    assertEquals(valuesProvider.byteValue().correspondingPacketValue(), packet.getC().getHeading());
                    assertEquals(valuesProvider.byteValue().correspondingPacketValue(), packet.getC().getSpeed());
                    assertEquals(valuesProvider.byteValue().correspondingPacketValue(), packet.getC().getZByte());
                    assertEquals(valuesProvider.shortValue().correspondingPacketValue(), packet.getC().getX());
                    assertEquals(valuesProvider.shortValue().correspondingPacketValue(), packet.getC().getY());

                    assertInstanceOf(InSimCheckpointInfo.class, packet.getInfo());
                    var info = (InSimCheckpointInfo) packet.getInfo();

                    assertEquals(valuesProvider.shortValue().correspondingPacketValue(), info.getX());
                    assertEquals(valuesProvider.shortValue().correspondingPacketValue(), info.getY());
                    assertEquals(valuesProvider.byteValue().correspondingPacketValue(), info.getZByte());
                    assertTrue(info.isFloating());
                    assertEquals(InSimCheckpointType.CHECKPOINT_1, info.getCheckpointIndex());
                    assertEquals(30, info.getWidth());
                    assertEquals(ObjectType.MARSH_IS_CP, info.getIndex());
                    assertEquals(valuesProvider.byteValue().correspondingPacketValue(), info.getHeading());
                }
        );
    }

    @Test
    void readUcoPacket_forInSimCircle() {
        testInfoPacket(
                UcoPacket.class,
                PacketType.UCO,
                (builder, valuesProvider) ->
                        builder.append(valuesProvider.byteValue().nextRandomLfsValue())
                                .append(0, 3, 0, 0)
                                .append(valuesProvider.unsignedValue().nextRandomLfsValue())
                                .append(valuesProvider.byteValue().nextRandomLfsValue())
                                .append(valuesProvider.byteValue().nextRandomLfsValue())
                                .append(valuesProvider.byteValue().nextRandomLfsValue())
                                .append(valuesProvider.byteValue().nextRandomLfsValue())
                                .append(valuesProvider.shortValue().nextRandomLfsValue())
                                .append(valuesProvider.shortValue().nextRandomLfsValue())
                                .append(valuesProvider.shortValue().nextRandomLfsValue())
                                .append(valuesProvider.shortValue().nextRandomLfsValue())
                                .append(valuesProvider.byteValue().nextRandomLfsValue())
                                .append(20, -3)
                                .append(valuesProvider.byteValue().nextRandomLfsValue()),
                (packet, valuesProvider) -> {
                    assertEquals(valuesProvider.byteValue().correspondingPacketValue(), packet.getPlid());
                    assertEquals(UcoAction.CP_REV, packet.getUcoAction());
                    assertEquals(valuesProvider.unsignedValue().correspondingPacketValue(), packet.getTime());
                    assertEquals(valuesProvider.byteValue().correspondingPacketValue(), packet.getC().getDirection());
                    assertEquals(valuesProvider.byteValue().correspondingPacketValue(), packet.getC().getHeading());
                    assertEquals(valuesProvider.byteValue().correspondingPacketValue(), packet.getC().getSpeed());
                    assertEquals(valuesProvider.byteValue().correspondingPacketValue(), packet.getC().getZByte());
                    assertEquals(valuesProvider.shortValue().correspondingPacketValue(), packet.getC().getX());
                    assertEquals(valuesProvider.shortValue().correspondingPacketValue(), packet.getC().getY());

                    assertInstanceOf(InSimCircleInfo.class, packet.getInfo());
                    var info = (InSimCircleInfo) packet.getInfo();

                    assertEquals(valuesProvider.shortValue().correspondingPacketValue(), info.getX());
                    assertEquals(valuesProvider.shortValue().correspondingPacketValue(), info.getY());
                    assertEquals(valuesProvider.byteValue().correspondingPacketValue(), info.getZByte());
                    assertFalse(info.isFloating());
                    assertEquals(10, info.getDiameter());
                    assertEquals(ObjectType.MARSH_IS_AREA, info.getIndex());
                    assertEquals(valuesProvider.byteValue().correspondingPacketValue(), info.getCircleIndex());
                }
        );
    }
}
