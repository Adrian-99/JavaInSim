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
import com.github.adrian99.javainsim.api.insim.packets.enums.VoteAction;

import static org.junit.jupiter.api.Assertions.assertEquals;

class VtnPacketTest extends AbstractPacketTest {
    @Test
    void readVtnPacket() {
        testInfoPacket(
                VtnPacket.class,
                PacketType.VTN,
                (builder, valuesProvider) ->
                        builder.append(0)
                                .append(valuesProvider.byteValue().nextRandomLfsValue())
                                .append(2, 0, 0),
                (packet, valuesProvider) -> {
                    assertEquals(valuesProvider.byteValue().correspondingPacketValue(), packet.getUcid());
                    assertEquals(VoteAction.RESTART, packet.getAction());
                }
        );
    }
}
