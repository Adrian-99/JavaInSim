/*
 * Copyright (c) 2023, Adrian-99
 * All rights reserved.
 *
 * This source code is licensed under the BSD-style license found in the
 * LICENSE file in the root directory of this source tree.
 */

package com.github.adrian99.javainsim.api.insim.packets;

import com.github.adrian99.javainsim.api.insim.packets.structures.objectinfo.PositionObjectInfo;
import com.github.adrian99.javainsim.testutil.AbstractPacketTest;
import org.junit.jupiter.api.Test;
import com.github.adrian99.javainsim.api.insim.packets.enums.JrrAction;

class JrrPacketTest extends AbstractPacketTest {
    @Test
    void createJrrPacket() {
        testInstructionPacket(
                valuesProvider -> new JrrPacket(
                        valuesProvider.byteValue().nextRandomPacketValue(),
                        valuesProvider.byteValue().nextRandomPacketValue(),
                        JrrAction.SPAWN,
                        new PositionObjectInfo(
                                valuesProvider.shortValue().nextRandomPacketValue(),
                                valuesProvider.shortValue().nextRandomPacketValue(),
                                valuesProvider.byteValue().nextRandomPacketValue(),
                                valuesProvider.byteValue().nextRandomPacketValue()
                        )
                ),
                (builder, valuesProvider) ->
                        builder.append(4, 58, 0)
                                .append(valuesProvider.byteValue().correspondingLfsValue())
                                .append(valuesProvider.byteValue().correspondingLfsValue())
                                .append(1, 0, 0)
                                .append(valuesProvider.shortValue().correspondingLfsValue())
                                .append(valuesProvider.shortValue().correspondingLfsValue())
                                .append(valuesProvider.byteValue().correspondingLfsValue())
                                .append(-128, 0)
                                .append(valuesProvider.byteValue().correspondingLfsValue())
        );
    }

    @Test
    void createJrrPacket_withoutStartPos() {
        testInstructionPacket(
                valuesProvider -> new JrrPacket(
                        valuesProvider.byteValue().nextRandomPacketValue(),
                        valuesProvider.byteValue().nextRandomPacketValue(),
                        JrrAction.REJECT
                ),
                (builder, valuesProvider) ->
                        builder.append(4, 58, 0)
                                .append(valuesProvider.byteValue().correspondingLfsValue())
                                .append(valuesProvider.byteValue().correspondingLfsValue())
                                .append(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0)
        );
    }
}
