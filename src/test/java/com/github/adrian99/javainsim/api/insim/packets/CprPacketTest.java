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

import static org.junit.jupiter.api.Assertions.assertEquals;

class CprPacketTest extends AbstractPacketTest {
    @Test
    void readCprPacket() {
        testInfoPacket(
                CprPacket.class,
                PacketType.CPR,
                (builder, valuesProvider) ->
                        builder.append(valuesProvider.byteValue().nextRandomLfsValue())
                                .append(94, 49, 78, 101, 119, 32, 94, 50,
                                        80, 108, 97, 121, 101, 114, 32, 94,
                                        51, 78, 97, 109, 101, 0, 0, 0,
                                        65, 68, 51, 54, 32, 82, 70, 89),
                (packet, valuesProvider) -> {
                    assertEquals(valuesProvider.byteValue().correspondingPacketValue(), packet.getUcid());
                    assertEquals("^1New ^2Player ^3Name", packet.getPName());
                    assertEquals("AD36 RFY", packet.getPlate());
                }
        );
    }
}
