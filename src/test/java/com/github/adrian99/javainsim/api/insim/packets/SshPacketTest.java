/*
 * Copyright (c) 2023, Adrian-99
 * All rights reserved.
 *
 * This source code is licensed under the BSD-style license found in the
 * LICENSE file in the root directory of this source tree.
 */

package com.github.adrian99.javainsim.api.insim.packets;

import com.github.adrian99.javainsim.api.insim.packets.enums.SshErrorCode;
import com.github.adrian99.javainsim.testutil.AbstractPacketTest;
import com.github.adrian99.javainsim.testutil.AssertionUtils;
import com.github.adrian99.javainsim.testutil.MockedInSimConnection;
import org.junit.jupiter.api.Test;
import com.github.adrian99.javainsim.api.insim.packets.enums.PacketType;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.*;

class SshPacketTest extends AbstractPacketTest {
    @Test
    void createSshPacket() {
        testInstructionPacket(
                valuesProvider -> new SshPacket(
                        valuesProvider.byteValue().nextRandomPacketValue(),
                        "screenshotName1"
                ),
                (builder, valuesProvider) ->
                        builder.append(10, 49)
                                .append(valuesProvider.byteValue().correspondingLfsValue())
                                .append(0, 0, 0, 0, 0, 115, 99, 114,
                                        101, 101, 110, 115, 104, 111, 116, 78,
                                        97, 109, 101, 49, 0, 0, 0, 0,
                                        0, 0, 0, 0, 0, 0, 0, 0,
                                        0, 0, 0, 0, 0)
        );
    }

    @Test
    void readSshPacket() {
        testInfoPacket(
                SshPacket.class,
                PacketType.SSH,
                (builder, valuesProvider) ->
                        builder.append(3, 0, 0, 0, 0, 108, 102, 115,
                                95, 48, 48, 48, 48, 48, 48, 48,
                                50, 0, 0, 0, 0, 0, 0, 0,
                                0, 0, 0, 0, 0, 0, 0, 0,
                                0, 0, 0, 0, 0),
                (packet, valuesProvider) -> {
                    assertEquals(SshErrorCode.NO_SAVE, packet.getError());
                    assertEquals("lfs_00000002", packet.getName());
                }
        );
    }

    @Test
    void requestSshPacket() throws IOException {
        var inSimConnectionMock = new MockedInSimConnection();

        SshPacket.request(inSimConnectionMock, new SshPacket(0, "img003"))
                .listen((inSimConnection, packet) -> {});

        var expectedRequestPacketBytes = new byte[] {
                10, 49, 0, 0, 0, 0, 0, 0, 105, 109, 103, 48, 48, 51, 0, 0,
                0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
                0, 0, 0, 0, 0, 0, 0, 0
        };
        AssertionUtils.assertRequestPacketBytesEqual(expectedRequestPacketBytes, inSimConnectionMock.assertAndPopSentPacketBytes());
    }
}
