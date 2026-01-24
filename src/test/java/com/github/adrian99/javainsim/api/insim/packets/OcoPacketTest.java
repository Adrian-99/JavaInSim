/*
 * Copyright (c) 2024, Adrian-99
 * All rights reserved.
 *
 * This source code is licensed under the BSD-style license found in the
 * LICENSE file in the root directory of this source tree.
 */

package com.github.adrian99.javainsim.api.insim.packets;

import com.github.adrian99.javainsim.api.common.flags.Flags;
import com.github.adrian99.javainsim.testutil.AbstractPacketTest;
import org.junit.jupiter.api.Test;
import com.github.adrian99.javainsim.api.insim.packets.enums.OcoAction;
import com.github.adrian99.javainsim.api.insim.packets.enums.StartLightsIndex;
import com.github.adrian99.javainsim.api.insim.packets.flags.StartLightsDataFlag;

class OcoPacketTest extends AbstractPacketTest {
    @Test
    void createOcoPacket() {
        testInstructionPacket(
                valuesProvider -> new OcoPacket(
                        OcoAction.LIGHTS_SET,
                        StartLightsIndex.START_LIGHTS1,
                        valuesProvider.byteValue().nextRandomPacketValue(),
                        new Flags<>(StartLightsDataFlag.RED1, StartLightsDataFlag.RED2_AMBER)
                ),
                (builder, valuesProvider) ->
                        builder.append(2, 60, 0, 0, 5, -107)
                                .append(valuesProvider.byteValue().correspondingLfsValue())
                                .append(3)
        );
    }
}
