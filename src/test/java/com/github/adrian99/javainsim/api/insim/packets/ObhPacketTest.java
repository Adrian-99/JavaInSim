/*
 * Copyright (c) 2023, Adrian-99
 * All rights reserved.
 *
 * This source code is licensed under the BSD-style license found in the
 * LICENSE file in the root directory of this source tree.
 */

package com.github.adrian99.javainsim.api.insim.packets;

import com.github.adrian99.javainsim.testutil.AbstractPacketTest;
import org.junit.jupiter.api.Test;
import com.github.adrian99.javainsim.api.insim.packets.enums.ObjectType;
import com.github.adrian99.javainsim.api.insim.packets.enums.PacketType;
import com.github.adrian99.javainsim.api.insim.packets.flags.ObhFlag;

import java.util.Set;

import static com.github.adrian99.javainsim.testutil.AssertionUtils.assertFlagsEqual;
import static org.junit.jupiter.api.Assertions.assertEquals;

class ObhPacketTest extends AbstractPacketTest {
    @Test
    void readObhPacket() {
        testInfoPacket(
                ObhPacket.class,
                PacketType.OBH,
                (builder, valuesProvider) ->
                        builder.append(valuesProvider.byteValue().nextRandomLfsValue())
                                .append(valuesProvider.wordValue().nextRandomLfsValue())
                                .append(0, 0)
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
                                .append(0, 20, 11),
                (packet, valuesProvider) -> {
                    assertEquals(valuesProvider.byteValue().correspondingPacketValue(), packet.getPlid());
                    assertEquals(valuesProvider.wordValue().correspondingPacketValue(), packet.getClose());
                    assertEquals(valuesProvider.unsignedValue().correspondingPacketValue(), packet.getTime());
                    assertEquals(valuesProvider.byteValue().correspondingPacketValue(), packet.getC().getDirection());
                    assertEquals(valuesProvider.byteValue().correspondingPacketValue(), packet.getC().getHeading());
                    assertEquals(valuesProvider.byteValue().correspondingPacketValue(), packet.getC().getSpeed());
                    assertEquals(valuesProvider.byteValue().correspondingPacketValue(), packet.getC().getZByte());
                    assertEquals(valuesProvider.shortValue().correspondingPacketValue(), packet.getC().getX());
                    assertEquals(valuesProvider.shortValue().correspondingPacketValue(), packet.getC().getY());
                    assertEquals(valuesProvider.shortValue().correspondingPacketValue(), packet.getX());
                    assertEquals(valuesProvider.shortValue().correspondingPacketValue(), packet.getY());
                    assertEquals(valuesProvider.byteValue().correspondingPacketValue(), packet.getZByte());
                    assertEquals(ObjectType.CONE_RED, packet.getIndex());
                    assertFlagsEqual(
                            ObhFlag.class,
                            Set.of(ObhFlag.LAYOUT, ObhFlag.CAN_MOVE, ObhFlag.ON_SPOT),
                            packet.getObhFlags()
                    );
                }
        );
    }
}
