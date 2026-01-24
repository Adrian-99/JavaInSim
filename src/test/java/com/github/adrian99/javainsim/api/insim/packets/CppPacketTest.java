/*
 * Copyright (c) 2023, Adrian-99
 * All rights reserved.
 *
 * This source code is licensed under the BSD-style license found in the
 * LICENSE file in the root directory of this source tree.
 */

package com.github.adrian99.javainsim.api.insim.packets;

import com.github.adrian99.javainsim.api.common.flags.Flags;
import com.github.adrian99.javainsim.api.common.structures.Vec;
import com.github.adrian99.javainsim.testutil.AbstractPacketTest;
import com.github.adrian99.javainsim.testutil.AssertionUtils;
import com.github.adrian99.javainsim.testutil.MockedInSimConnection;
import org.junit.jupiter.api.Test;
import com.github.adrian99.javainsim.api.insim.packets.enums.PacketType;
import com.github.adrian99.javainsim.api.insim.packets.enums.ViewIdentifier;
import com.github.adrian99.javainsim.api.insim.packets.flags.CppFlag;

import java.io.IOException;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;
import static com.github.adrian99.javainsim.testutil.AssertionUtils.*;

class CppPacketTest extends AbstractPacketTest {
    @Test
    void createCppPacket() {
        testInstructionPacket(
                valuesProvider -> new CppPacket(
                        new Vec(
                                valuesProvider.intValue().nextRandomPacketValue(),
                                valuesProvider.intValue().nextRandomPacketValue(),
                                valuesProvider.intValue().nextRandomPacketValue()
                        ),
                        valuesProvider.wordValue().nextRandomPacketValue(),
                        valuesProvider.wordValue().nextRandomPacketValue(),
                        valuesProvider.wordValue().nextRandomPacketValue(),
                        valuesProvider.byteValue().nextRandomPacketValue(),
                        ViewIdentifier.CUSTOM,
                        valuesProvider.floatValue().nextRandomPacketValue(),
                        valuesProvider.wordValue().nextRandomPacketValue(),
                        new Flags<>(CppFlag.SHIFTU, CppFlag.SHIFTU_FOLLOW)
                ),
                (builder, valuesProvider) ->
                        builder.append(8, 9, 0, 0)
                                .append(valuesProvider.intValue().correspondingLfsValue())
                                .append(valuesProvider.intValue().correspondingLfsValue())
                                .append(valuesProvider.intValue().correspondingLfsValue())
                                .append(valuesProvider.wordValue().correspondingLfsValue())
                                .append(valuesProvider.wordValue().correspondingLfsValue())
                                .append(valuesProvider.wordValue().correspondingLfsValue())
                                .append(valuesProvider.byteValue().correspondingLfsValue())
                                .append(4)
                                .append(valuesProvider.floatValue().correspondingLfsValue())
                                .append(valuesProvider.wordValue().correspondingLfsValue())
                                .append(40, 0)
        );
    }

    @Test
    void readCppPacket() {
        testInfoPacket(
                CppPacket.class,
                PacketType.CPP,
                (builder, valuesProvider) ->
                        builder.append(0)
                                .append(valuesProvider.intValue().nextRandomLfsValue())
                                .append(valuesProvider.intValue().nextRandomLfsValue())
                                .append(valuesProvider.intValue().nextRandomLfsValue())
                                .append(valuesProvider.wordValue().nextRandomLfsValue())
                                .append(valuesProvider.wordValue().nextRandomLfsValue())
                                .append(valuesProvider.wordValue().nextRandomLfsValue())
                                .append(valuesProvider.byteValue().nextRandomLfsValue())
                                .append(2)
                                .append(valuesProvider.floatValue().nextRandomLfsValue())
                                .append(valuesProvider.wordValue().nextRandomLfsValue())
                                .append(8, 0),
                (packet, valuesProvider) -> {
                    assertEquals(valuesProvider.intValue().correspondingPacketValue(), packet.getPos().getX());
                    assertEquals(valuesProvider.intValue().correspondingPacketValue(), packet.getPos().getY());
                    assertEquals(valuesProvider.intValue().correspondingPacketValue(), packet.getPos().getZ());
                    assertEquals(valuesProvider.wordValue().correspondingPacketValue(), packet.getH());
                    assertEquals(valuesProvider.wordValue().correspondingPacketValue(), packet.getP());
                    assertEquals(valuesProvider.wordValue().correspondingPacketValue(), packet.getR());
                    assertEquals(valuesProvider.byteValue().correspondingPacketValue(), packet.getViewPlid());
                    assertEquals(ViewIdentifier.CAM, packet.getInGameCam());
                    assertEquals(valuesProvider.floatValue().correspondingPacketValue(), packet.getFov());
                    assertEquals(valuesProvider.wordValue().correspondingPacketValue(), packet.getTime());
                    assertFlagsEqual(CppFlag.class, Set.of(CppFlag.SHIFTU), packet.getFlags());
                }
        );
    }

    @Test
    void requestCppPacket() throws IOException {
        var inSimConnectionMock = new MockedInSimConnection();

        CppPacket.request(inSimConnectionMock).listen(((inSimConnection, packet) -> {}));

        var expectedRequestPacketBytes = new byte[] { 1, 3, 0, 6 };
        AssertionUtils.assertRequestPacketBytesEqual(expectedRequestPacketBytes, inSimConnectionMock.assertAndPopSentPacketBytes());
    }
}
