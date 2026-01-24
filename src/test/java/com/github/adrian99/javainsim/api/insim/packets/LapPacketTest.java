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
import com.github.adrian99.javainsim.api.insim.packets.enums.PenaltyValue;
import com.github.adrian99.javainsim.api.insim.packets.flags.PlayerFlag;

import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;

class LapPacketTest extends AbstractPacketTest {
    @Test
    void readLapPacket() {
        testInfoPacket(
                LapPacket.class,
                PacketType.LAP,
                (builder, valuesProvider) ->
                        builder.append(valuesProvider.byteValue().nextRandomLfsValue())
                                .append(valuesProvider.unsignedValue().nextRandomLfsValue())
                                .append(valuesProvider.unsignedValue().nextRandomLfsValue())
                                .append(valuesProvider.wordValue().nextRandomLfsValue())
                                .append(-111, 0, 0, 5)
                                .append(valuesProvider.byteValue().nextRandomLfsValue())
                                .append(valuesProvider.byteValue().nextRandomLfsValue()),
                (packet, valuesProvider) -> {
                    assertEquals(valuesProvider.byteValue().correspondingPacketValue(), packet.getPlid());
                    assertEquals(valuesProvider.unsignedValue().correspondingPacketValue(), packet.getLTime());
                    assertEquals(valuesProvider.unsignedValue().correspondingPacketValue(), packet.getETime());
                    assertEquals(valuesProvider.wordValue().correspondingPacketValue(), packet.getLapsDone());
                    AssertionUtils.assertFlagsEqual(
                            PlayerFlag.class,
                            Set.of(PlayerFlag.LEFTSIDE, PlayerFlag.SHIFTER, PlayerFlag.AXIS_CLUTCH),
                            packet.getFlags()
                    );
                    assertEquals(PenaltyValue.PLUS_30_S, packet.getPenalty());
                    assertEquals(valuesProvider.byteValue().correspondingPacketValue(), packet.getNumStops());
                    assertEquals(valuesProvider.byteValue().correspondingPacketValue(), packet.getFuel200());
                }
        );
    }
}
