/*
 * Copyright (c) 2025, Adrian-99
 * All rights reserved.
 *
 * This source code is licensed under the BSD-style license found in the
 * LICENSE file in the root directory of this source tree.
 */

package com.github.adrian99.javainsim.api.insim.packets;

import com.github.adrian99.javainsim.api.insim.packets.enums.AIInputType;
import com.github.adrian99.javainsim.api.insim.packets.structures.AIInputVal;
import com.github.adrian99.javainsim.testutil.AbstractPacketTest;
import org.junit.jupiter.api.Test;

import java.util.List;

class AicPacketTest extends AbstractPacketTest {
    @Test
    void createAicPacket() {
        testInstructionPacket(
                valuesProvider -> new AicPacket(
                        valuesProvider.byteValue().nextRandomPacketValue(),
                        List.of(
                                new AIInputVal(
                                        AIInputType.IGNITION,
                                        valuesProvider.wordValue().nextRandomPacketValue()
                                ),
                                new AIInputVal(
                                        AIInputType.HORN,
                                        valuesProvider.byteValue().nextRandomPacketValue(),
                                        valuesProvider.wordValue().nextRandomPacketValue()
                                )
                        )
                ),
                (builder, valuesProvider) ->
                        builder.append(3, 68, 0)
                                .append(valuesProvider.byteValue().correspondingLfsValue())
                                .append(5, 0)
                                .append(valuesProvider.wordValue().correspondingLfsValue())
                                .append(9)
                                .append(valuesProvider.byteValue().correspondingLfsValue())
                                .append(valuesProvider.wordValue().correspondingLfsValue())
        );
    }
}
