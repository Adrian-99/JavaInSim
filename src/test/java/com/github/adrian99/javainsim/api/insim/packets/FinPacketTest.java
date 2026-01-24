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
import com.github.adrian99.javainsim.api.insim.packets.flags.ConfirmationFlag;
import com.github.adrian99.javainsim.api.insim.packets.flags.PlayerFlag;

import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;

class FinPacketTest extends AbstractPacketTest {
    @Test
    void readFinPacket() {
        testInfoPacket(
                FinPacket.class,
                PacketType.FIN,
                (builder, valuesProvider) ->
                        builder.append(valuesProvider.byteValue().nextRandomLfsValue())
                                .append(valuesProvider.unsignedValue().nextRandomLfsValue())
                                .append(valuesProvider.unsignedValue().nextRandomLfsValue())
                                .append(0)
                                .append(valuesProvider.byteValue().nextRandomLfsValue())
                                .append(18, 0)
                                .append(valuesProvider.wordValue().nextRandomLfsValue())
                                .append(1, 38),
                (castedReadPacket, valuesProvider) -> {
                    assertEquals(valuesProvider.byteValue().correspondingPacketValue(), castedReadPacket.getPlid());
                    assertEquals(valuesProvider.unsignedValue().correspondingPacketValue(), castedReadPacket.getTTime());
                    assertEquals(valuesProvider.unsignedValue().correspondingPacketValue(), castedReadPacket.getBTime());
                    assertEquals(valuesProvider.byteValue().correspondingPacketValue(), castedReadPacket.getNumStops());
                    AssertionUtils.assertFlagsEqual(
                            ConfirmationFlag.class,
                            Set.of(ConfirmationFlag.CONFIRMED, ConfirmationFlag.PENALTY_30, ConfirmationFlag.TIME),
                            castedReadPacket.getConfirm()
                    );
                    assertEquals(valuesProvider.wordValue().correspondingPacketValue(), castedReadPacket.getLapsDone());
                    AssertionUtils.assertFlagsEqual(
                            PlayerFlag.class,
                            Set.of(PlayerFlag.LEFTSIDE, PlayerFlag.AUTOCLUTCH, PlayerFlag.MOUSE, PlayerFlag.CUSTOM_VIEW),
                            castedReadPacket.getFlags()
                    );
                }
        );
    }
}
