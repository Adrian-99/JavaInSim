/*
 * Copyright (c) 2023, Adrian-99
 * All rights reserved.
 *
 * This source code is licensed under the BSD-style license found in the
 * LICENSE file in the root directory of this source tree.
 */

package com.github.adrian99.javainsim.api.insim.packets;

import com.github.adrian99.javainsim.api.common.enums.DefaultCar;
import com.github.adrian99.javainsim.api.common.flags.Flags;
import com.github.adrian99.javainsim.testutil.AbstractPacketTest;
import org.junit.jupiter.api.Test;

class PlcPacketTest extends AbstractPacketTest {
    @Test
    void createPlcPacket() {
        testInstructionPacket(
                valuesProvider -> new PlcPacket(
                        valuesProvider.byteValue().nextRandomPacketValue(),
                        new Flags<>(DefaultCar.RB4, DefaultCar.FXO, DefaultCar.XRT)
                ),
                (builder, valuesProvider) ->
                        builder.append(3, 53, 0, 0)
                                .append(valuesProvider.byteValue().correspondingLfsValue())
                                .append(0, 0, 0, 28, 0, 0, 0)
        );
    }
}
