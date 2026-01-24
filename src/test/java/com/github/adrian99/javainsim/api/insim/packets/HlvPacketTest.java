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
import com.github.adrian99.javainsim.api.insim.packets.enums.Hlvc;
import com.github.adrian99.javainsim.api.insim.packets.enums.PacketType;

import static org.junit.jupiter.api.Assertions.assertEquals;

class HlvPacketTest extends AbstractPacketTest {
    @Test
    void readHlvPacket() {
        testInfoPacket(
                HlvPacket.class,
                PacketType.HLV,
                (builder, valuesProvider) ->
                        builder.append(valuesProvider.byteValue().nextRandomLfsValue())
                                .append(4, 0, 0, 0)
                                .append(valuesProvider.unsignedValue().nextRandomLfsValue())
                                .append(valuesProvider.byteValue().nextRandomLfsValue())
                                .append(valuesProvider.byteValue().nextRandomLfsValue())
                                .append(valuesProvider.byteValue().nextRandomLfsValue())
                                .append(valuesProvider.byteValue().nextRandomLfsValue())
                                .append(valuesProvider.shortValue().nextRandomLfsValue())
                                .append(valuesProvider.shortValue().nextRandomLfsValue()),
                (packet, valuesProvider) -> {
                    assertEquals(valuesProvider.byteValue().correspondingPacketValue(), packet.getPlid());
                    assertEquals(Hlvc.SPEEDING, packet.getHlvc());
                    assertEquals(valuesProvider.unsignedValue().correspondingPacketValue(), packet.getTime());
                    assertEquals(valuesProvider.byteValue().correspondingPacketValue(), packet.getC().getDirection());
                    assertEquals(valuesProvider.byteValue().correspondingPacketValue(), packet.getC().getHeading());
                    assertEquals(valuesProvider.byteValue().correspondingPacketValue(), packet.getC().getSpeed());
                    assertEquals(valuesProvider.byteValue().correspondingPacketValue(), packet.getC().getZByte());
                    assertEquals(valuesProvider.shortValue().correspondingPacketValue(), packet.getC().getX());
                    assertEquals(valuesProvider.shortValue().correspondingPacketValue(), packet.getC().getY());
                }
        );
    }
}
