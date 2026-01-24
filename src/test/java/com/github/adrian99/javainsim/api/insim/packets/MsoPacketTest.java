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
import com.github.adrian99.javainsim.api.insim.packets.enums.MessageType;
import com.github.adrian99.javainsim.api.insim.packets.enums.PacketType;

import static org.junit.jupiter.api.Assertions.assertEquals;

class MsoPacketTest extends AbstractPacketTest {
    @Test
    void readMsoPacket() {
        testInfoPacket(
                MsoPacket.class,
                PacketType.MSO,
                (builder, valuesProvider) ->
                        builder.append(0)
                                .append(valuesProvider.byteValue().nextRandomLfsValue())
                                .append(valuesProvider.byteValue().nextRandomLfsValue())
                                .append(1)
                                .append(valuesProvider.byteValue().nextRandomLfsValue())
                                .append(117, 115, 101, 114, 110, 97, 109, 101,
                                        58, 32, 116, 101, 115, 116, 32, 116,
                                        101, 120, 116, 0),
                (packet, valuesProvider) -> {
                    assertEquals(valuesProvider.byteValue().correspondingPacketValue(), packet.getUcid());
                    assertEquals(valuesProvider.byteValue().correspondingPacketValue(), packet.getPlid());
                    assertEquals(MessageType.USER, packet.getUserType());
                    assertEquals(valuesProvider.byteValue().correspondingPacketValue(), packet.getTextStart());
                    assertEquals("username: test text", packet.getMsg());
                }
        );
    }
}
