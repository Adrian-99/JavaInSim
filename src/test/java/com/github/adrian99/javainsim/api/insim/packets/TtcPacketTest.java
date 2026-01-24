/*
 * Copyright (c) 2023, Adrian-99
 * All rights reserved.
 *
 * This source code is licensed under the BSD-style license found in the
 * LICENSE file in the root directory of this source tree.
 */

package com.github.adrian99.javainsim.api.insim.packets;

import com.github.adrian99.javainsim.api.insim.packets.subtypes.ttc.TtcSubtypes;
import com.github.adrian99.javainsim.testutil.AbstractPacketTest;
import org.junit.jupiter.api.Test;

class TtcPacketTest extends AbstractPacketTest {
    @Test
    void createTtcPacket_withReqI() {
        testInstructionPacket(
                valuesProvider -> {
                    var reqI = valuesProvider.byteValue().nextRandomPacketValue();
                    return new TtcPacket(
                            TtcSubtypes.NONE,
                            valuesProvider.byteValue().nextRandomPacketValue(),
                            valuesProvider.byteValue().nextRandomPacketValue(),
                            valuesProvider.byteValue().nextRandomPacketValue(),
                            valuesProvider.byteValue().nextRandomPacketValue(),
                            reqI
                    );
                },
                (builder, valuesProvider) ->
                        builder.append(2, 61)
                                .append(valuesProvider.byteValue().correspondingLfsValue())
                                .append(0)
                                .append(valuesProvider.byteValue().correspondingLfsValue())
                                .append(valuesProvider.byteValue().correspondingLfsValue())
                                .append(valuesProvider.byteValue().correspondingLfsValue())
                                .append(valuesProvider.byteValue().correspondingLfsValue())
        );
    }

    @Test
    void createTtcPacket_withoutReqI() {
        testInstructionPacket(
                valuesProvider -> new TtcPacket(
                        TtcSubtypes.NONE,
                        valuesProvider.byteValue().nextRandomPacketValue(),
                        valuesProvider.byteValue().nextRandomPacketValue(),
                        valuesProvider.byteValue().nextRandomPacketValue(),
                        valuesProvider.byteValue().nextRandomPacketValue()
                ),
                (builder, valuesProvider) ->
                        builder.append(2, 61, 0, 0)
                                .append(valuesProvider.byteValue().correspondingLfsValue())
                                .append(valuesProvider.byteValue().correspondingLfsValue())
                                .append(valuesProvider.byteValue().correspondingLfsValue())
                                .append(valuesProvider.byteValue().correspondingLfsValue())
        );
    }
}
