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
import com.github.adrian99.javainsim.api.insim.packets.enums.TyreCompound;
import com.github.adrian99.javainsim.api.insim.packets.flags.PitWorkFlag;
import com.github.adrian99.javainsim.api.insim.packets.flags.PlayerFlag;

import java.util.Set;

import static com.github.adrian99.javainsim.testutil.AssertionUtils.assertFlagsEqual;
import static org.junit.jupiter.api.Assertions.assertEquals;

class PitPacketTest extends AbstractPacketTest {
    @Test
    void readPitPacket() {
        testInfoPacket(
                PitPacket.class,
                PacketType.PIT,
                (builder, valuesProvider) ->
                        builder.append(valuesProvider.byteValue().nextRandomLfsValue())
                                .append(valuesProvider.wordValue().nextRandomLfsValue())
                                .append(72, 6)
                                .append(valuesProvider.byteValue().nextRandomLfsValue())
                                .append(2)
                                .append(valuesProvider.byteValue().nextRandomLfsValue())
                                .append(0, 7, -1, -1, 7, -62, -116, 0,
                                        0, 0, 0, 0, 0),
                (packet, valuesProvider) -> {
                    assertEquals(valuesProvider.byteValue().correspondingPacketValue(), packet.getPlid());
                    assertEquals(valuesProvider.wordValue().correspondingPacketValue(), packet.getLapsDone());
                    assertFlagsEqual(
                            PlayerFlag.class,
                            Set.of(PlayerFlag.AUTOGEARS, PlayerFlag.HELP_B, PlayerFlag.AUTOCLUTCH, PlayerFlag.MOUSE),
                            packet.getFlags()
                    );
                    assertEquals(valuesProvider.byteValue().correspondingPacketValue(), packet.getFuelAdd());
                    assertEquals(PenaltyValue.DT_VALID, packet.getPenalty());
                    assertEquals(valuesProvider.byteValue().correspondingPacketValue(), packet.getNumStops());
                    assertEquals(TyreCompound.KNOBBLY, packet.getTyres().getFrontRight());
                    assertEquals(TyreCompound.NOT_CHANGED, packet.getTyres().getFrontLeft());
                    assertEquals(TyreCompound.NOT_CHANGED, packet.getTyres().getRearRight());
                    assertEquals(TyreCompound.KNOBBLY, packet.getTyres().getRearLeft());
                    assertFlagsEqual(
                            PitWorkFlag.class,
                            Set.of(
                                    PitWorkFlag.STOP,
                                    PitWorkFlag.RI_FR_DAM,
                                    PitWorkFlag.RI_FR_WHL,
                                    PitWorkFlag.LE_RE_DAM,
                                    PitWorkFlag.LE_RE_WHL,
                                    PitWorkFlag.BODY_MAJOR
                            ),
                            packet.getWork()
                    );
                }
        );
    }
}
