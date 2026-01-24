/*
 * Copyright (c) 2023, Adrian-99
 * All rights reserved.
 *
 * This source code is licensed under the BSD-style license found in the
 * LICENSE file in the root directory of this source tree.
 */

package com.github.adrian99.javainsim.api.insim.packets;

import com.github.adrian99.javainsim.api.insim.packets.subtypes.tiny.TinySubtypes;
import com.github.adrian99.javainsim.testutil.AbstractPacketTest;
import org.junit.jupiter.api.Test;
import com.github.adrian99.javainsim.api.insim.packets.enums.PacketType;

import static org.junit.jupiter.api.Assertions.*;

class TinyPacketTest extends AbstractPacketTest {
    @Test
    void createTinyPacket() {
        testInstructionPacket(
                valuesProvider -> new TinyPacket(
                        valuesProvider.byteValue().nextRandomPacketValue(),
                        TinySubtypes.NONE
                ),
                (builder, valuesProvider) ->
                        builder.append(1, 3)
                                .append(valuesProvider.byteValue().correspondingLfsValue())
                                .append(0)
        );
    }

    @Test
    void readTinyPacket() {
        testInfoPacket(
                TinyPacket.class,
                PacketType.TINY,
                (builder, valuesProvider) ->
                        builder.append(0),
                (castedReadPacket, valuesProvider) ->
                        assertEquals(TinySubtypes.NONE, castedReadPacket.getSubT())
        );
    }
}
