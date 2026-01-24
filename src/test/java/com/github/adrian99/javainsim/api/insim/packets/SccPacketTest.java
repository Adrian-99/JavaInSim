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
import com.github.adrian99.javainsim.api.insim.packets.enums.ViewIdentifier;

class SccPacketTest extends AbstractPacketTest {
    @Test
    void createSccPacket() {
        testInstructionPacket(
                valuesProvider -> new SccPacket(
                        valuesProvider.byteValue().nextRandomPacketValue(),
                        ViewIdentifier.DRIVER
                ),
                (builder, valuesProvider) ->
                        builder.append(2, 8, 0, 0)
                                .append(valuesProvider.byteValue().correspondingLfsValue())
                                .append(3, 0, 0)
        );
    }
}
