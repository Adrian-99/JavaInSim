/*
 * Copyright (c) 2023, Adrian-99
 * All rights reserved.
 *
 * This source code is licensed under the BSD-style license found in the
 * LICENSE file in the root directory of this source tree.
 */

package com.github.adrian99.javainsim.api.insim.packets;

import com.github.adrian99.javainsim.api.insim.packets.subtypes.bfn.BfnSubtypes;
import com.github.adrian99.javainsim.testutil.AbstractPacketTest;
import org.junit.jupiter.api.Test;
import com.github.adrian99.javainsim.api.insim.packets.enums.PacketType;

import static org.junit.jupiter.api.Assertions.*;

class BfnPacketTest extends AbstractPacketTest {
    @Test
    void createBfnPacket() {
        testInstructionPacket(
                valuesProvider ->
                        new BfnPacket(
                                BfnSubtypes.DEL_BTN,
                                valuesProvider.byteValue().nextRandomPacketValue(),
                                valuesProvider.byteValue().nextRandomPacketValue(),
                                valuesProvider.byteValue().nextRandomPacketValue()
                        ),
                (builder, valuesProvider) ->
                        builder.append(2, 42, 0, 0)
                                .append(valuesProvider.byteValue().correspondingLfsValue())
                                .append(valuesProvider.byteValue().correspondingLfsValue())
                                .append(valuesProvider.byteValue().correspondingLfsValue())
                                .append(0)
        );
    }

    @Test
    void readBfnPacket() {
        testInfoPacket(
                BfnPacket.class,
                PacketType.BFN,
                (builder, valuesProvider) ->
                        builder.append(2)
                                .append(valuesProvider.byteValue().nextRandomLfsValue())
                                .append(0, 0, 0),
                (packet, valuesProvider) -> {
                    assertEquals(BfnSubtypes.USER_CLEAR, packet.getSubT());
                    assertEquals(valuesProvider.byteValue().correspondingPacketValue(), packet.getUcid());
                }
        );
    }
}
