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
import com.github.adrian99.javainsim.api.insim.packets.enums.PacketType;
import com.github.adrian99.javainsim.api.insim.packets.enums.PenaltyValue;

import static org.junit.jupiter.api.Assertions.assertEquals;

class SpxPacketTest extends AbstractPacketTest {
    @Test
    void readSpxPacket() {
        testInfoPacket(
                SpxPacket.class,
                PacketType.SPX,
                (builder, valuesProvider) ->
                        builder.append(valuesProvider.byteValue().nextRandomLfsValue())
                                .append(valuesProvider.unsignedValue().nextRandomLfsValue())
                                .append(valuesProvider.unsignedValue().nextRandomLfsValue())
                                .append(valuesProvider.byteValue().nextRandomLfsValue())
                                .append(0)
                                .append(valuesProvider.byteValue().nextRandomLfsValue())
                                .append(valuesProvider.byteValue().nextRandomLfsValue()),
                (castedReadPacket, valuesProvider) -> {
                    assertEquals(valuesProvider.byteValue().correspondingPacketValue(), castedReadPacket.getPlid());
                    assertEquals(valuesProvider.unsignedValue().correspondingPacketValue(), castedReadPacket.getSTime());
                    assertEquals(valuesProvider.unsignedValue().correspondingPacketValue(), castedReadPacket.getETime());
                    assertEquals(valuesProvider.byteValue().correspondingPacketValue(), castedReadPacket.getSplit());
                    assertEquals(PenaltyValue.NONE, castedReadPacket.getPenalty());
                    assertEquals(valuesProvider.byteValue().correspondingPacketValue(), castedReadPacket.getNumStops());
                    assertEquals(valuesProvider.byteValue().correspondingPacketValue(), castedReadPacket.getFuel200());
                }
        );
    }
}
