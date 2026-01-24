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
import org.junit.jupiter.api.Test;
import com.github.adrian99.javainsim.api.insim.packets.enums.PacketType;
import com.github.adrian99.javainsim.api.insim.packets.flags.CompCarFlag;

import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;

class ConPacketTest extends AbstractPacketTest {
    @Test
    @SuppressWarnings("java:S5961")
    void readConPacket() {
        testInfoPacket(
                ConPacket.class,
                PacketType.CON,
                (builder, valuesProvider) ->
                        builder.append(0, -93, 2, 0, 0)
                                .append(valuesProvider.unsignedValue().nextRandomLfsValue())
                                .append(valuesProvider.byteValue().nextRandomLfsValue())
                                .append(32, 0)
                                .append(valuesProvider.charValue().nextRandomLfsValue())
                                .append(45, -16, 64)
                                .append(valuesProvider.byteValue().nextRandomLfsValue())
                                .append(valuesProvider.byteValue().nextRandomLfsValue())
                                .append(valuesProvider.byteValue().nextRandomLfsValue())
                                .append(valuesProvider.charValue().nextRandomLfsValue())
                                .append(valuesProvider.charValue().nextRandomLfsValue())
                                .append(valuesProvider.shortValue().nextRandomLfsValue())
                                .append(valuesProvider.shortValue().nextRandomLfsValue())
                                .append(valuesProvider.byteValue().nextRandomLfsValue())
                                .append(0, 0)
                                .append(valuesProvider.charValue().nextRandomLfsValue())
                                .append(13, -1, 48)
                                .append(valuesProvider.byteValue().nextRandomLfsValue())
                                .append(valuesProvider.byteValue().nextRandomLfsValue())
                                .append(valuesProvider.byteValue().nextRandomLfsValue())
                                .append(valuesProvider.charValue().nextRandomLfsValue())
                                .append(valuesProvider.charValue().nextRandomLfsValue())
                                .append(valuesProvider.shortValue().nextRandomLfsValue())
                                .append(valuesProvider.shortValue().nextRandomLfsValue()),
                (packet, valuesProvider) -> {
                    assertEquals(675, packet.getClose());
                    assertEquals(valuesProvider.unsignedValue().correspondingPacketValue(), packet.getTime());
                    assertEquals(valuesProvider.byteValue().correspondingPacketValue(), packet.getA().getPlid());
                    AssertionUtils.assertFlagsEqual(CompCarFlag.class, Set.of(CompCarFlag.LAG), packet.getA().getInfo());
                    assertEquals(valuesProvider.charValue().correspondingPacketValue(), packet.getA().getSteer());
                    assertEquals(2, packet.getA().getThr());
                    assertEquals(13, packet.getA().getBrk());
                    assertEquals(15, packet.getA().getClu());
                    assertEquals(0, packet.getA().getHan());
                    assertEquals(4, packet.getA().getGear());
                    assertEquals(valuesProvider.byteValue().correspondingPacketValue(), packet.getA().getSpeed());
                    assertEquals(valuesProvider.byteValue().correspondingPacketValue(), packet.getA().getDirection());
                    assertEquals(valuesProvider.byteValue().correspondingPacketValue(), packet.getA().getHeading());
                    assertEquals(valuesProvider.charValue().correspondingPacketValue(), packet.getA().getAccelF());
                    assertEquals(valuesProvider.charValue().correspondingPacketValue(), packet.getA().getAccelR());
                    assertEquals(valuesProvider.shortValue().correspondingPacketValue(), packet.getA().getX());
                    assertEquals(valuesProvider.shortValue().correspondingPacketValue(), packet.getA().getY());
                    assertEquals(valuesProvider.byteValue().correspondingPacketValue(), packet.getB().getPlid());
                    AssertionUtils.assertFlagsEqual(CompCarFlag.class, Set.of(), packet.getB().getInfo());
                    assertEquals(valuesProvider.charValue().correspondingPacketValue(), packet.getB().getSteer());
                    assertEquals(0, packet.getB().getThr());
                    assertEquals(13, packet.getB().getBrk());
                    assertEquals(15, packet.getB().getClu());
                    assertEquals(15, packet.getB().getHan());
                    assertEquals(3, packet.getB().getGear());
                    assertEquals(valuesProvider.byteValue().correspondingPacketValue(), packet.getB().getSpeed());
                    assertEquals(valuesProvider.byteValue().correspondingPacketValue(), packet.getB().getDirection());
                    assertEquals(valuesProvider.byteValue().correspondingPacketValue(), packet.getB().getHeading());
                    assertEquals(valuesProvider.charValue().correspondingPacketValue(), packet.getB().getAccelF());
                    assertEquals(valuesProvider.charValue().correspondingPacketValue(), packet.getB().getAccelR());
                    assertEquals(valuesProvider.shortValue().correspondingPacketValue(), packet.getB().getX());
                    assertEquals(valuesProvider.shortValue().correspondingPacketValue(), packet.getB().getY());
                }
        );
    }
}
