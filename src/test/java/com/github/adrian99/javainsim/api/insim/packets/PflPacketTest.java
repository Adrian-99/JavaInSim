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
import com.github.adrian99.javainsim.api.insim.packets.flags.PlayerFlag;

import java.util.Set;

import static com.github.adrian99.javainsim.testutil.AssertionUtils.assertFlagsEqual;
import static org.junit.jupiter.api.Assertions.assertEquals;

class PflPacketTest extends AbstractPacketTest {
    @Test
    void readPflPacket() {
        testInfoPacket(
                PflPacket.class,
                PacketType.PFL,
                (builder, valuesProvider) ->
                        builder.append(valuesProvider.byteValue().nextRandomLfsValue())
                                .append(9, 11, 0, 0),
                (packet, valuesProvider) -> {
                    assertEquals(valuesProvider.byteValue().correspondingPacketValue(), packet.getPlid());
                    assertFlagsEqual(
                            PlayerFlag.class,
                            Set.of(
                                    PlayerFlag.LEFTSIDE,
                                    PlayerFlag.AUTOGEARS,
                                    PlayerFlag.INPITS,
                                    PlayerFlag.AUTOCLUTCH,
                                    PlayerFlag.KB_NO_HELP
                            ),
                            packet.getFlags()
                    );
                }
        );
    }
}
