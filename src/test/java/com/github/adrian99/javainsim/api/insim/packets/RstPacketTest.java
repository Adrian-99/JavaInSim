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
import com.github.adrian99.javainsim.api.insim.packets.enums.LapTimingType;
import com.github.adrian99.javainsim.api.insim.packets.enums.PacketType;
import com.github.adrian99.javainsim.api.insim.packets.enums.RaceLapsUnit;
import com.github.adrian99.javainsim.api.insim.packets.enums.Wind;
import com.github.adrian99.javainsim.api.insim.packets.flags.RaceFlag;

import java.io.IOException;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static com.github.adrian99.javainsim.testutil.AssertionUtils.*;

class RstPacketTest extends AbstractPacketTest {
    @Test
    void readRstPacket_withStandardLapTiming() {
        testInfoPacket(
                RstPacket.class,
                PacketType.RST,
                (builder, valuesProvider) ->
                        builder.append(0, 15)
                                .append(valuesProvider.byteValue().nextRandomLfsValue())
                                .append(valuesProvider.byteValue().nextRandomLfsValue())
                                .append(67, 70, 69, 49, 82, 0, 0)
                                .append(valuesProvider.byteValue().nextRandomLfsValue())
                                .append(2, 33, 1)
                                .append(valuesProvider.wordValue().nextRandomLfsValue())
                                .append(valuesProvider.wordValue().nextRandomLfsValue())
                                .append(valuesProvider.wordValue().nextRandomLfsValue())
                                .append(valuesProvider.wordValue().nextRandomLfsValue())
                                .append(valuesProvider.wordValue().nextRandomLfsValue()),
                (packet, valuesProvider) -> {
                    assertEquals(RaceLapsUnit.LAPS, packet.getRaceLaps().getUnit());
                    assertEquals(15, packet.getRaceLaps().getValue());
                    assertEquals(valuesProvider.byteValue().correspondingPacketValue(), packet.getQualMins());
                    assertEquals(valuesProvider.byteValue().correspondingPacketValue(), packet.getNumP());
                    assertEquals(LapTimingType.STANDARD, packet.getTiming().getType());
                    assertEquals(3, packet.getTiming().getNumberOfCheckpoints());
                    assertEquals("FE1R", packet.getTrack());
                    assertEquals(valuesProvider.byteValue().correspondingPacketValue(), packet.getWeather());
                    assertEquals(Wind.STRONG, packet.getWind());
                    assertFlagsEqual(
                            RaceFlag.class,
                            Set.of(RaceFlag.CAN_VOTE, RaceFlag.MID_RACE, RaceFlag.FCV),
                            packet.getFlags()
                    );
                    assertEquals(valuesProvider.wordValue().correspondingPacketValue(), packet.getNumNodes());
                    assertEquals(valuesProvider.wordValue().correspondingPacketValue(), packet.getFinish());
                    assertEquals(valuesProvider.wordValue().correspondingPacketValue(), packet.getSplit1());
                    assertEquals(valuesProvider.wordValue().correspondingPacketValue(), packet.getSplit2());
                    assertEquals(valuesProvider.wordValue().correspondingPacketValue(), packet.getSplit3());
                }
        );
    }

    @Test
    void readRstPacket_withCustomLapTiming() {
        testInfoPacket(
                RstPacket.class,
                PacketType.RST,
                (builder, valuesProvider) ->
                        builder.append(0, 15)
                                .append(valuesProvider.byteValue().nextRandomLfsValue())
                                .append(valuesProvider.byteValue().nextRandomLfsValue())
                                .append(-126, 70, 69, 49, 82, 0, 0)
                                .append(valuesProvider.byteValue().nextRandomLfsValue())
                                .append(2, 33, 1)
                                .append(valuesProvider.wordValue().nextRandomLfsValue())
                                .append(valuesProvider.wordValue().nextRandomLfsValue())
                                .append(valuesProvider.wordValue().nextRandomLfsValue())
                                .append(valuesProvider.wordValue().nextRandomLfsValue())
                                .append(valuesProvider.wordValue().nextRandomLfsValue()),
                (packet, valuesProvider) -> {
                    assertEquals(RaceLapsUnit.LAPS, packet.getRaceLaps().getUnit());
                    assertEquals(15, packet.getRaceLaps().getValue());
                    assertEquals(valuesProvider.byteValue().correspondingPacketValue(), packet.getQualMins());
                    assertEquals(valuesProvider.byteValue().correspondingPacketValue(), packet.getNumP());
                    assertEquals(LapTimingType.CUSTOM, packet.getTiming().getType());
                    assertEquals(2, packet.getTiming().getNumberOfCheckpoints());
                    assertEquals("FE1R", packet.getTrack());
                    assertEquals(valuesProvider.byteValue().correspondingPacketValue(), packet.getWeather());
                    assertEquals(Wind.STRONG, packet.getWind());
                    assertFlagsEqual(
                            RaceFlag.class,
                            Set.of(RaceFlag.CAN_VOTE, RaceFlag.MID_RACE, RaceFlag.FCV),
                            packet.getFlags()
                    );
                    assertEquals(valuesProvider.wordValue().correspondingPacketValue(), packet.getNumNodes());
                    assertEquals(valuesProvider.wordValue().correspondingPacketValue(), packet.getFinish());
                    assertEquals(valuesProvider.wordValue().correspondingPacketValue(), packet.getSplit1());
                    assertEquals(valuesProvider.wordValue().correspondingPacketValue(), packet.getSplit2());
                    assertEquals(valuesProvider.wordValue().correspondingPacketValue(), packet.getSplit3());
                }
        );
    }

    @Test
    void readRstPacket_withNoLapTiming() {
        testInfoPacket(
                RstPacket.class,
                PacketType.RST,
                (builder, valuesProvider) ->
                        builder.append(0, 15)
                                .append(valuesProvider.byteValue().nextRandomLfsValue())
                                .append(valuesProvider.byteValue().nextRandomLfsValue())
                                .append(-64, 70, 69, 49, 82, 0, 0)
                                .append(valuesProvider.byteValue().nextRandomLfsValue())
                                .append(2, 33, 1)
                                .append(valuesProvider.wordValue().nextRandomLfsValue())
                                .append(valuesProvider.wordValue().nextRandomLfsValue())
                                .append(valuesProvider.wordValue().nextRandomLfsValue())
                                .append(valuesProvider.wordValue().nextRandomLfsValue())
                                .append(valuesProvider.wordValue().nextRandomLfsValue()),
                (packet, valuesProvider) -> {
                    assertEquals(RaceLapsUnit.LAPS, packet.getRaceLaps().getUnit());
                    assertEquals(15, packet.getRaceLaps().getValue());
                    assertEquals(valuesProvider.byteValue().correspondingPacketValue(), packet.getQualMins());
                    assertEquals(valuesProvider.byteValue().correspondingPacketValue(), packet.getNumP());
                    assertEquals(LapTimingType.NONE, packet.getTiming().getType());
                    assertEquals(0, packet.getTiming().getNumberOfCheckpoints());
                    assertEquals("FE1R", packet.getTrack());
                    assertEquals(valuesProvider.byteValue().correspondingPacketValue(), packet.getWeather());
                    assertEquals(Wind.STRONG, packet.getWind());
                    assertFlagsEqual(
                            RaceFlag.class,
                            Set.of(RaceFlag.CAN_VOTE, RaceFlag.MID_RACE, RaceFlag.FCV),
                            packet.getFlags()
                    );
                    assertEquals(valuesProvider.wordValue().correspondingPacketValue(), packet.getNumNodes());
                    assertEquals(valuesProvider.wordValue().correspondingPacketValue(), packet.getFinish());
                    assertEquals(valuesProvider.wordValue().correspondingPacketValue(), packet.getSplit1());
                    assertEquals(valuesProvider.wordValue().correspondingPacketValue(), packet.getSplit2());
                    assertEquals(valuesProvider.wordValue().correspondingPacketValue(), packet.getSplit3());
                }
        );
    }

    @Test
    void requestRstPacket() throws IOException {
        var inSimConnectionMock = new MockedInSimConnection();

        RstPacket.request(inSimConnectionMock).listen(((inSimConnection, packet) -> {}));

        var expectedRequestPacketBytes = new byte[] { 1, 3, 0, 19 };
        AssertionUtils.assertRequestPacketBytesEqual(expectedRequestPacketBytes, inSimConnectionMock.assertAndPopSentPacketBytes());
    }
}
