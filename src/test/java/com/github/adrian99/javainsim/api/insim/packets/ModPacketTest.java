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

class ModPacketTest extends AbstractPacketTest {
    @Test
    void createModPacket() {
        testInstructionPacket(
                valuesProvider -> new ModPacket(
                        valuesProvider.intValue().nextRandomPacketValue(),
                        valuesProvider.intValue().nextRandomPacketValue(),
                        valuesProvider.intValue().nextRandomPacketValue(),
                        valuesProvider.intValue().nextRandomPacketValue()
                ),
                (builder, valuesProvider) ->
                        builder.append(5, 15, 0, 0)
                                .append(valuesProvider.intValue().correspondingLfsValue())
                                .append(valuesProvider.intValue().correspondingLfsValue())
                                .append(valuesProvider.intValue().correspondingLfsValue())
                                .append(valuesProvider.intValue().correspondingLfsValue())
        );
    }
}
