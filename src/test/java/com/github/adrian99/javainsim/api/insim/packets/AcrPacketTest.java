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
import com.github.adrian99.javainsim.api.insim.packets.enums.AcrResult;
import com.github.adrian99.javainsim.api.insim.packets.enums.PacketType;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class AcrPacketTest extends AbstractPacketTest {
    @Test
    void readAcrPacket() {
        testInfoPacket(
                AcrPacket.class,
                PacketType.ACR,
                (builder, valuesProvider) ->
                    builder.append(0)
                            .append(valuesProvider.byteValue().nextRandomLfsValue())
                            .append(1, 3, 0, 47, 99, 111, 109, 109, 97, 110, 100, 0, 0, 0, 0),
                (packet, valuesProvider) -> {
                    assertEquals(valuesProvider.byteValue().correspondingPacketValue(), packet.getUcid());
                    assertTrue(packet.isAdmin());
                    assertEquals(AcrResult.UNKNOWN_COMMAND, packet.getResult());
                    assertEquals("/command", packet.getText());
                }
        );
    }
}
