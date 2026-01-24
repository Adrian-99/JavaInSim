/*
 * Copyright (c) 2023, Adrian-99
 * All rights reserved.
 *
 * This source code is licensed under the BSD-style license found in the
 * LICENSE file in the root directory of this source tree.
 */

package com.github.adrian99.javainsim.api.insim.packets;

import com.github.adrian99.javainsim.testutil.AbstractPacketTest;
import com.github.adrian99.javainsim.testutil.AssertionUtils;
import com.github.adrian99.javainsim.testutil.MockedInSimConnection;
import org.junit.jupiter.api.Test;
import com.github.adrian99.javainsim.api.insim.packets.enums.PacketType;
import com.github.adrian99.javainsim.api.insim.packets.flags.NcnFlag;

import java.io.IOException;
import java.util.Set;

import static com.github.adrian99.javainsim.testutil.AssertionUtils.*;
import static org.junit.jupiter.api.Assertions.*;

class NcnPacketTest extends AbstractPacketTest {
    @Test
    void readNcnPacket() {
        testInfoPacket(
                NcnPacket.class,
                PacketType.NCN,
                (builder, valuesProvider) ->
                        builder.append(valuesProvider.byteValue().nextRandomLfsValue())
                                .append(116, 104, 101, 117, 115, 101, 114, 0,
                                        0, 0, 0, 0, 0, 0, 0, 0,
                                        0, 0, 0, 0, 0, 0, 0, 0,
                                        78, 101, 119, 32, 85, 115, 101, 114,
                                        32, 78, 105, 99, 107, 0, 0, 0,
                                        0, 0, 0, 0, 0, 0, 0, 0,
                                        1)
                                .append(valuesProvider.byteValue().nextRandomLfsValue())
                                .append(4, 0),
                (packet, valuesProvider) -> {
                    assertEquals(valuesProvider.byteValue().correspondingPacketValue(), packet.getUcid());
                    assertEquals("theuser", packet.getUName());
                    assertEquals("New User Nick", packet.getPName());
                    assertTrue(packet.isAdmin());
                    assertEquals(valuesProvider.byteValue().correspondingPacketValue(), packet.getTotal());
                    assertFlagsEqual(NcnFlag.class, Set.of(NcnFlag.REMOTE), packet.getFlags());
                }
        );
    }

    @Test
    void requestNcnPacket() throws IOException {
        var inSimConnectionMock = new MockedInSimConnection();

        NcnPacket.request(inSimConnectionMock).listen(((inSimConnection, packet) -> {}));

        var expectedRequestPacketBytes = new byte[] { 1, 3, 0, 13 };
        AssertionUtils.assertRequestPacketBytesEqual(expectedRequestPacketBytes, inSimConnectionMock.assertAndPopSentPacketBytes());
    }
}
