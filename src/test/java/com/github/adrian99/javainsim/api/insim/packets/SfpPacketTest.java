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
import com.github.adrian99.javainsim.api.insim.packets.enums.SfpFlag;

class SfpPacketTest extends AbstractPacketTest {
    @Test
    void createSfpPacket() {
        testInstructionPacket(
                valuesProvider -> new SfpPacket(
                        SfpFlag.MPSPEEDUP,
                        true
                ),
                (builder, valuesProvider) ->
                        builder.append(2, 7, 0, 0, 0, 4, 1, 0)
        );
    }
}
