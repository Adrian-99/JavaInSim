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

class IiiPacketTest extends AbstractPacketTest {
    @Test
    void readIiiPacket() {
        testInfoPacket(
                IiiPacket.class,
                PacketType.III,
                (builder, valuesProvider) ->
                        builder.append(0)
                                .append(valuesProvider.byteValue().nextRandomLfsValue())
                                .append(valuesProvider.byteValue().nextRandomLfsValue())
                                .append(0, 0, 116, 101, 115, 116, 0, 0, 0, 0),
                (castedReadPacket, valuesProvider) -> {
                    assertEquals(valuesProvider.byteValue().correspondingPacketValue(), castedReadPacket.getUcid());
                    assertEquals(valuesProvider.byteValue().correspondingPacketValue(), castedReadPacket.getPlid());
                    assertEquals("test", castedReadPacket.getMsg());
                }
        );
    }
}
