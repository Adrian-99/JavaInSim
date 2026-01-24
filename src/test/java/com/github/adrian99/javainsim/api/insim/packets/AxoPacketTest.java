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

class AxoPacketTest extends AbstractPacketTest {
    @Test
    void readAxoPacket() {
        testInfoPacket(
                AxoPacket.class,
                PacketType.AXO,
                (builder, valuesProvider) ->
                        builder.append(valuesProvider.byteValue().nextRandomLfsValue()),
                (packet, valuesProvider) ->
                    assertEquals(valuesProvider.byteValue().correspondingPacketValue(), packet.getPlid())
        );
    }
}
