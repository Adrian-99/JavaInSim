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

class MstPacketTest extends AbstractPacketTest {
    @Test
    void createMstPacket() {
        testInstructionPacket(
                valuesProvider -> new MstPacket("The test message to be sent"),
                (builder, valuesProvider) ->
                        builder.append(17, 13, 0, 0, 84, 104, 101, 32,
                                116, 101, 115, 116, 32, 109, 101, 115,
                                115, 97, 103, 101, 32, 116, 111, 32,
                                98, 101, 32, 115, 101, 110, 116, 0,
                                0, 0, 0, 0, 0, 0, 0, 0,
                                0, 0, 0, 0, 0, 0, 0, 0,
                                0, 0, 0, 0, 0, 0, 0, 0,
                                0, 0, 0, 0, 0, 0, 0, 0,
                                0, 0, 0, 0)
        );
    }
}
