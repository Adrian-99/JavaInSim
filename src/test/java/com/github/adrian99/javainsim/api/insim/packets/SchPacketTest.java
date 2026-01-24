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
import com.github.adrian99.javainsim.api.insim.packets.flags.SchFlag;

class SchPacketTest extends AbstractPacketTest {
    @Test
    void createSchPacket() {
        testInstructionPacket(
                valuesProvider -> new SchPacket(
                        'A',
                        new Flags<>(SchFlag.SHIFT, SchFlag.CTRL)
                ),
                (builder, valuesProvider) ->
                        builder.append(2, 6, 0, 0, 65, 3, 0, 0)
        );
    }
}
