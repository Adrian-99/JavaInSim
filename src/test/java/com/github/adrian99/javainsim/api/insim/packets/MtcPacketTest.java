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
import com.github.adrian99.javainsim.api.insim.packets.enums.MessageSound;

class MtcPacketTest extends AbstractPacketTest {
    @Test
    void createMtcPacket() {
        testInstructionPacket(
                valuesProvider -> new MtcPacket(
                        MessageSound.MESSAGE,
                        valuesProvider.byteValue().nextRandomPacketValue(),
                        valuesProvider.byteValue().nextRandomPacketValue(),
                        "text sent to single player"
                ),
                (builder, valuesProvider) ->
                        builder.append(9, 14, 0, 1)
                                .append(valuesProvider.byteValue().correspondingLfsValue())
                                .append(valuesProvider.byteValue().correspondingLfsValue())
                                .append(0, 0, 116, 101, 120, 116, 32, 115,
                                        101, 110, 116, 32, 116, 111, 32, 115,
                                        105, 110, 103, 108, 101, 32, 112, 108,
                                        97, 121, 101, 114, 0, 0)
        );
    }
}
