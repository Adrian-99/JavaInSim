/*
 * Copyright (c) 2023, Adrian-99
 * All rights reserved.
 *
 * This source code is licensed under the BSD-style license found in the
 * LICENSE file in the root directory of this source tree.
 */

package com.github.adrian99.javainsim.api.insim.packets;

import com.github.adrian99.javainsim.api.common.enums.DefaultCar;
import com.github.adrian99.javainsim.api.insim.packets.structures.CarHandicaps;
import com.github.adrian99.javainsim.testutil.AbstractPacketTest;
import org.junit.jupiter.api.Test;

import java.util.Map;

class HcpPacketTest extends AbstractPacketTest {
    @Test
    void createHcpPacket() {
        testInstructionPacket(
                valuesProvider -> new HcpPacket(Map.of(
                        DefaultCar.LX6, new CarHandicaps(5, 15),
                        DefaultCar.RAC, new CarHandicaps(15, 20),
                        DefaultCar.FZ5, new CarHandicaps(15, 25)
                )),
                (builder, valuesProvider) ->
                        builder.append(17, 56, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
                                5, 15, 0, 0, 0, 0, 15, 20, 15, 25, 0, 0, 0, 0, 0, 0,
                                0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
                                0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
                                0, 0, 0, 0)
        );
    }
}
