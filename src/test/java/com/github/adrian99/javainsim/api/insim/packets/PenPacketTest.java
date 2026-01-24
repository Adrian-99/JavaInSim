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
import com.github.adrian99.javainsim.api.insim.packets.enums.PenaltyReason;
import com.github.adrian99.javainsim.api.insim.packets.enums.PenaltyValue;

import static org.junit.jupiter.api.Assertions.assertEquals;

class PenPacketTest extends AbstractPacketTest {
    @Test
    void readPenPacket() {
        testInfoPacket(
                PenPacket.class,
                PacketType.PEN,
                (builder, valuesProvider) ->
                        builder.append(valuesProvider.byteValue().nextRandomLfsValue())
                                .append(0, 6, 3, 0),
                (packet, valuesProvider) -> {
                    assertEquals(valuesProvider.byteValue().correspondingPacketValue(), packet.getPlid());
                    assertEquals(PenaltyValue.NONE, packet.getOldPen());
                    assertEquals(PenaltyValue.PLUS_45_S, packet.getNewPen());
                    assertEquals(PenaltyReason.FALSE_START, packet.getReason());
                }
        );
    }
}
