/*
 * Copyright (c) 2023, Adrian-99
 * All rights reserved.
 *
 * This source code is licensed under the BSD-style license found in the
 * LICENSE file in the root directory of this source tree.
 */

package com.github.adrian99.javainsim.api.insim.packets;

import com.github.adrian99.javainsim.api.insim.packets.flags.ClickFlag;
import com.github.adrian99.javainsim.testutil.AbstractPacketTest;
import com.github.adrian99.javainsim.testutil.AssertionUtils;
import org.junit.jupiter.api.Test;
import com.github.adrian99.javainsim.api.insim.packets.enums.PacketType;
import com.github.adrian99.javainsim.api.insim.packets.flags.ButtonInstFlag;

import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;

class BtcPacketTest extends AbstractPacketTest {
    @Test
    void readBtcPacket() {
        testInfoPacket(
                BtcPacket.class,
                PacketType.BTC,
                (builder, valuesProvider) ->
                        builder.append(valuesProvider.byteValue().nextRandomLfsValue())
                                .append(valuesProvider.byteValue().nextRandomLfsValue())
                                .append(-128, 5, 0),
                (packet, valuesProvider) -> {
                    assertEquals(valuesProvider.byteValue().correspondingPacketValue(), packet.getUcid());
                    assertEquals(valuesProvider.byteValue().correspondingPacketValue(), packet.getClickID());
                    AssertionUtils.assertFlagsEqual(ButtonInstFlag.class, Set.of(ButtonInstFlag.ALWAYS_ON), packet.getInst());
                    AssertionUtils.assertFlagsEqual(ClickFlag.class, Set.of(ClickFlag.LMB, ClickFlag.CTRL), packet.getCFlags());
                }
        );
    }
}
