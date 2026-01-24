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
import com.github.adrian99.javainsim.api.insim.packets.flags.CompCarFlag;

import java.io.IOException;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

class MciPacketTest extends AbstractPacketTest {
    @Test
    @SuppressWarnings("java:S5961")
    void readMciPacket() {
        testInfoPacket(
                MciPacket.class,
                PacketType.MCI,
                (builder, valuesProvider) ->
                        builder.append(2)
                                .append(valuesProvider.wordValue().nextRandomLfsValue())
                                .append(valuesProvider.wordValue().nextRandomLfsValue())
                                .append(valuesProvider.byteValue().nextRandomLfsValue())
                                .append(valuesProvider.byteValue().nextRandomLfsValue())
                                .append(96, 0)
                                .append(valuesProvider.intValue().nextRandomLfsValue())
                                .append(valuesProvider.intValue().nextRandomLfsValue())
                                .append(valuesProvider.intValue().nextRandomLfsValue())
                                .append(valuesProvider.wordValue().nextRandomLfsValue())
                                .append(valuesProvider.wordValue().nextRandomLfsValue())
                                .append(valuesProvider.wordValue().nextRandomLfsValue())
                                .append(valuesProvider.shortValue().nextRandomLfsValue())
                                .append(valuesProvider.wordValue().nextRandomLfsValue())
                                .append(valuesProvider.wordValue().nextRandomLfsValue())
                                .append(valuesProvider.byteValue().nextRandomLfsValue())
                                .append(valuesProvider.byteValue().nextRandomLfsValue())
                                .append(-94, 0)
                                .append(valuesProvider.intValue().nextRandomLfsValue())
                                .append(valuesProvider.intValue().nextRandomLfsValue())
                                .append(valuesProvider.intValue().nextRandomLfsValue())
                                .append(valuesProvider.wordValue().nextRandomLfsValue())
                                .append(valuesProvider.wordValue().nextRandomLfsValue())
                                .append(valuesProvider.wordValue().nextRandomLfsValue())
                                .append(valuesProvider.shortValue().nextRandomLfsValue()),
                (packet, valuesProvider) -> {
                    assertEquals(2, packet.getNumC());
                    assertEquals(2, packet.getInfo().size());
                    assertEquals(valuesProvider.wordValue().correspondingPacketValue(), packet.getInfo().get(0).getNode());
                    assertEquals(valuesProvider.wordValue().correspondingPacketValue(), packet.getInfo().get(0).getLap());
                    assertEquals(valuesProvider.byteValue().correspondingPacketValue(), packet.getInfo().get(0).getPlid());
                    assertEquals(valuesProvider.byteValue().correspondingPacketValue(), packet.getInfo().get(0).getPosition());
                    AssertionUtils.assertFlagsEqual(
                            CompCarFlag.class,
                            Set.of(CompCarFlag.LAG, CompCarFlag.FIRST),
                            packet.getInfo().get(0).getInfo()
                    );
                    assertEquals(valuesProvider.intValue().correspondingPacketValue(), packet.getInfo().get(0).getX());
                    assertEquals(valuesProvider.intValue().correspondingPacketValue(), packet.getInfo().get(0).getY());
                    assertEquals(valuesProvider.intValue().correspondingPacketValue(), packet.getInfo().get(0).getZ());
                    assertEquals(valuesProvider.wordValue().correspondingPacketValue(), packet.getInfo().get(0).getSpeed());
                    assertEquals(valuesProvider.wordValue().correspondingPacketValue(), packet.getInfo().get(0).getDirection());
                    assertEquals(valuesProvider.wordValue().correspondingPacketValue(), packet.getInfo().get(0).getHeading());
                    assertEquals(valuesProvider.shortValue().correspondingPacketValue(), packet.getInfo().get(0).getAngVel());
                    assertEquals(valuesProvider.wordValue().correspondingPacketValue(), packet.getInfo().get(1).getNode());
                    assertEquals(valuesProvider.wordValue().correspondingPacketValue(), packet.getInfo().get(1).getLap());
                    assertEquals(valuesProvider.byteValue().correspondingPacketValue(), packet.getInfo().get(1).getPlid());
                    assertEquals(valuesProvider.byteValue().correspondingPacketValue(), packet.getInfo().get(1).getPosition());
                    AssertionUtils.assertFlagsEqual(
                            CompCarFlag.class,
                            Set.of(CompCarFlag.YELLOW, CompCarFlag.LAG, CompCarFlag.LAST),
                            packet.getInfo().get(1).getInfo()
                    );
                    assertEquals(valuesProvider.intValue().correspondingPacketValue(), packet.getInfo().get(1).getX());
                    assertEquals(valuesProvider.intValue().correspondingPacketValue(), packet.getInfo().get(1).getY());
                    assertEquals(valuesProvider.intValue().correspondingPacketValue(), packet.getInfo().get(1).getZ());
                    assertEquals(valuesProvider.wordValue().correspondingPacketValue(), packet.getInfo().get(1).getSpeed());
                    assertEquals(valuesProvider.wordValue().correspondingPacketValue(), packet.getInfo().get(1).getDirection());
                    assertEquals(valuesProvider.wordValue().correspondingPacketValue(), packet.getInfo().get(1).getHeading());
                    assertEquals(valuesProvider.shortValue().correspondingPacketValue(), packet.getInfo().get(1).getAngVel());
                }
        );
    }

    @Test
    void requestMciPacket() throws IOException {
        var inSimConnectionMock = new MockedInSimConnection();

        MciPacket.request(inSimConnectionMock).listen(((inSimConnection, packet) -> {}));

        var expectedRequestPacketBytes = new byte[] { 1, 3, 0, 17 };
        AssertionUtils.assertRequestPacketBytesEqual(expectedRequestPacketBytes, inSimConnectionMock.assertAndPopSentPacketBytes());
    }
}
