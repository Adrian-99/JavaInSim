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
import com.github.adrian99.javainsim.api.insim.packets.enums.FlagType;
import com.github.adrian99.javainsim.api.insim.packets.enums.PacketType;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class FlgPacketTest extends AbstractPacketTest {
    @Test
    void readFlgPacket() {
        testInfoPacket(
                FlgPacket.class,
                PacketType.FLG,
                (builder, valuesProvider) ->
                        builder.append(valuesProvider.byteValue().nextRandomLfsValue())
                                .append(1, 2)
                                .append(valuesProvider.byteValue().nextRandomLfsValue())
                                .append(0),
                (packet, valuesProvider) -> {
                    assertEquals(valuesProvider.byteValue().correspondingPacketValue(), packet.getPlid());
                    assertTrue(packet.isOn());
                    assertEquals(FlagType.CAUSING_YELLOW, packet.getFlag());
                    assertEquals(valuesProvider.byteValue().correspondingPacketValue(), packet.getCarBehind());
                }
        );
    }
}
