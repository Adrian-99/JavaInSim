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
import com.github.adrian99.javainsim.testutil.AssertionUtils;
import com.github.adrian99.javainsim.testutil.MockedInSimConnection;
import org.junit.jupiter.api.Test;
import com.github.adrian99.javainsim.api.insim.packets.enums.PacketType;
import com.github.adrian99.javainsim.api.insim.packets.enums.RipErrorCode;
import com.github.adrian99.javainsim.api.insim.packets.flags.RipOption;

import java.io.IOException;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;
import static com.github.adrian99.javainsim.testutil.AssertionUtils.*;

class RipPacketTest extends AbstractPacketTest {
    @Test
    void createRipPacket() {
        testInstructionPacket(
                valuesProvider -> new RipPacket(
                        valuesProvider.byteValue().nextRandomPacketValue(),
                        true,
                        false,
                        new Flags<>(RipOption.SKINS),
                        valuesProvider.unsignedValue().nextRandomPacketValue(),
                        "FE2R_Some_test_replay_name"
                ),
                (builder, valuesProvider) ->
                        builder.append(20, 48)
                                .append(valuesProvider.byteValue().correspondingLfsValue())
                                .append(0, 1, 0, 2, 0)
                                .append(valuesProvider.unsignedValue().correspondingLfsValue())
                                .append(0, 0, 0, 0, 70, 69, 50, 82,
                                        95, 83, 111, 109, 101, 95, 116, 101,
                                        115, 116, 95, 114, 101, 112, 108, 97,
                                        121, 95, 110, 97, 109, 101, 0, 0,
                                        0, 0, 0, 0, 0, 0, 0, 0,
                                        0, 0, 0, 0, 0, 0, 0, 0,
                                        0, 0, 0, 0, 0, 0, 0, 0,
                                        0, 0, 0, 0, 0, 0, 0, 0,
                                        0, 0, 0, 0)
        );
    }

    @Test
    void readRipPacket() {
        testInfoPacket(
                RipPacket.class,
                PacketType.RIP,
                (builder, valuesProvider) ->
                        builder.append(1, 0, 1, 1, 0)
                                .append(valuesProvider.unsignedValue().nextRandomLfsValue())
                                .append(valuesProvider.unsignedValue().nextRandomLfsValue())
                                .append(65, 83, 53, 88, 95, 82, 101, 112,
                                        108, 97, 121, 70, 114, 111, 109, 65,
                                        115, 116, 111, 110, 0, 0, 0, 0,
                                        0, 0, 0, 0, 0, 0, 0, 0,
                                        0, 0, 0, 0, 0, 0, 0, 0,
                                        0, 0, 0, 0, 0, 0, 0, 0,
                                        0, 0, 0, 0, 0, 0, 0, 0,
                                        0, 0, 0, 0, 0, 0, 0, 0),
                (packet, valuesProvider) -> {
                    assertEquals(RipErrorCode.ALREADY, packet.getError());
                    assertFalse(packet.isMpr());
                    assertTrue(packet.isPaused());
                    AssertionUtils.assertFlagsEqual(RipOption.class, Set.of(RipOption.LOOP), packet.getOptions());
                    assertEquals(valuesProvider.unsignedValue().correspondingPacketValue(), packet.getCTime());
                    assertEquals(valuesProvider.unsignedValue().correspondingPacketValue(), packet.getTTime());
                    assertEquals("AS5X_ReplayFromAston", packet.getRName());
                }
        );
    }

    @Test
    void requestRipPacket() throws IOException {
        var inSimConnectionMock = new MockedInSimConnection();

        RipPacket.request(inSimConnectionMock).listen(((inSimConnection, packet) -> {}));

        var expectedRequestPacketBytes = new byte[] { 1, 3, 0, 22 };
        assertRequestPacketBytesEqual(expectedRequestPacketBytes, inSimConnectionMock.assertAndPopSentPacketBytes());
    }

    @Test
    void requestRipPacketAsConfirmationFor() throws IOException {
        var inSimConnectionMock = new MockedInSimConnection();

        RipPacket.request(inSimConnectionMock)
                .asConfirmationFor(new RipPacket(
                        15,
                        true,
                        false,
                        new Flags<>(RipOption.SKINS),
                        7437647,
                        "test_mpr"
                ))
                .listen(((inSimConnection, packet) -> {}));

        var expectedRequestPacketBytes = new byte[] {
                20, 48, 0, 0, 1, 0, 2, 0, 79, 125, 113, 0, 0, 0, 0, 0,
                116, 101, 115, 116, 95, 109, 112, 114, 0, 0, 0, 0, 0, 0, 0, 0,
                0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
                0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
                0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0
        };
        assertRequestPacketBytesEqual(expectedRequestPacketBytes, inSimConnectionMock.assertAndPopSentPacketBytes());
    }
}
