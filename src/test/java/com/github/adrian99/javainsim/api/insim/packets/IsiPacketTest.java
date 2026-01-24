/*
 * Copyright (c) 2023, Adrian-99
 * All rights reserved.
 *
 * This source code is licensed under the BSD-style license found in the
 * LICENSE file in the root directory of this source tree.
 */

package com.github.adrian99.javainsim.api.insim.packets;

import com.github.adrian99.javainsim.api.common.flags.Flags;
import com.github.adrian99.javainsim.testutil.AbstractPacketTest;
import org.junit.jupiter.api.Test;
import com.github.adrian99.javainsim.api.insim.packets.flags.IsiFlag;

class IsiPacketTest extends AbstractPacketTest {
    @Test
    void createIsiPacket() {
        testInstructionPacket(
                valuesProvider -> new IsiPacket(
                        valuesProvider.wordValue().nextRandomPacketValue(),
                        new Flags<>(IsiFlag.LOCAL, IsiFlag.MSO_COLS, IsiFlag.MCI, IsiFlag.AXM_LOAD),
                        '!',
                        valuesProvider.wordValue().nextRandomPacketValue(),
                        "admin123",
                        "test app"
                ),
                (builder, valuesProvider) ->
                        builder.append(11, 1, 1, 0)
                                .append(valuesProvider.wordValue().correspondingLfsValue())
                                .append(44, 2, 10, 33)
                                .append(valuesProvider.wordValue().correspondingLfsValue())
                                .append(97, 100, 109, 105, 110, 49, 50, 51,
                                        0, 0, 0, 0, 0, 0, 0, 0,
                                        116, 101, 115, 116, 32, 97, 112, 112,
                                        0, 0, 0, 0, 0, 0, 0, 0)
        );
    }
}
