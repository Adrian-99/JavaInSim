/*
 * Copyright (c) 2023, Adrian-99
 * All rights reserved.
 *
 * This source code is licensed under the BSD-style license found in the
 * LICENSE file in the root directory of this source tree.
 */

package com.github.adrian99.javainsim.api.insim.packets;

import com.github.adrian99.javainsim.api.insim.packets.enums.*;
import com.github.adrian99.javainsim.internal.insim.packets.util.PacketReader;
import com.github.adrian99.javainsim.testutil.AbstractPacketTest;
import com.github.adrian99.javainsim.testutil.AssertionUtils;
import com.github.adrian99.javainsim.testutil.MockedInSimConnection;
import org.junit.jupiter.api.Test;
import com.github.adrian99.javainsim.api.insim.packets.flags.StaFlag;

import java.io.IOException;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static com.github.adrian99.javainsim.testutil.AssertionUtils.*;

class StaPacketTest extends AbstractPacketTest {
    @Test
    void readStaPacket_withPracticeRaceLaps() {
        testInfoPacket(
                StaPacket.class,
                PacketType.STA,
                (builder, valuesProvider) ->
                        builder.append(0)
                                .append(valuesProvider.floatValue().nextRandomLfsValue())
                                .append(25, 74, 3)
                                .append(valuesProvider.byteValue().nextRandomLfsValue())
                                .append(valuesProvider.byteValue().nextRandomLfsValue())
                                .append(valuesProvider.byteValue().nextRandomLfsValue())
                                .append(valuesProvider.byteValue().nextRandomLfsValue())
                                .append(0)
                                .append(valuesProvider.byteValue().nextRandomLfsValue())
                                .append(0, 0, 1, 65, 83, 49, 88, 0, 0)
                                .append(valuesProvider.byteValue().nextRandomLfsValue())
                                .append(1),
                (packet, valuesProvider) -> {
                    assertEquals(valuesProvider.floatValue().correspondingPacketValue(), packet.getReplaySpeed());
                    assertFlagsEqual(
                            StaFlag.class,
                            Set.of(StaFlag.GAME, StaFlag.SHIFTU, StaFlag.DIALOG, StaFlag.MULTI, StaFlag.WINDOWED, StaFlag.VISIBLE),
                            packet.getFlags()
                    );
                    assertEquals(ViewIdentifier.DRIVER, packet.getInGameCam());
                    assertEquals(valuesProvider.byteValue().correspondingPacketValue(), packet.getViewPlid());
                    assertEquals(valuesProvider.byteValue().correspondingPacketValue(), packet.getNumP());
                    assertEquals(valuesProvider.byteValue().correspondingPacketValue(), packet.getNumConns());
                    assertEquals(valuesProvider.byteValue().correspondingPacketValue(), packet.getNumFinished());
                    assertEquals(RaceProgress.NO_RACE, packet.getRaceInProg());
                    assertEquals(valuesProvider.byteValue().correspondingPacketValue(), packet.getQualMins());
                    assertEquals(RaceLapsUnit.PRACTICE, packet.getRaceLaps().getUnit());
                    assertEquals(0, packet.getRaceLaps().getValue());
                    assertEquals(ServerStatus.SUCCESS, packet.getServerStatus());
                    assertEquals("AS1X", packet.getTrack());
                    assertEquals(valuesProvider.byteValue().correspondingPacketValue(), packet.getWeather());
                    assertEquals(Wind.WEAK, packet.getWind());
                }
        );
    }

    @Test
    void readStaPacket_withLapsRaceLaps() {
        testInfoPacket(
                StaPacket.class,
                PacketType.STA,
                (builder, valuesProvider) ->
                        builder.append(0)
                                .append(valuesProvider.floatValue().nextRandomLfsValue())
                                .append(25, 74, 3)
                                .append(valuesProvider.byteValue().nextRandomLfsValue())
                                .append(valuesProvider.byteValue().nextRandomLfsValue())
                                .append(valuesProvider.byteValue().nextRandomLfsValue())
                                .append(valuesProvider.byteValue().nextRandomLfsValue())
                                .append(0)
                                .append(valuesProvider.byteValue().nextRandomLfsValue())
                                .append(50, 0, 1, 65, 83, 49, 88, 0, 0)
                                .append(valuesProvider.byteValue().nextRandomLfsValue())
                                .append(1),
                (packet, valuesProvider) -> {
                    assertEquals(valuesProvider.floatValue().correspondingPacketValue(), packet.getReplaySpeed());
                    assertFlagsEqual(
                            StaFlag.class,
                            Set.of(StaFlag.GAME, StaFlag.SHIFTU, StaFlag.DIALOG, StaFlag.MULTI, StaFlag.WINDOWED, StaFlag.VISIBLE),
                            packet.getFlags()
                    );
                    assertEquals(ViewIdentifier.DRIVER, packet.getInGameCam());
                    assertEquals(valuesProvider.byteValue().correspondingPacketValue(), packet.getViewPlid());
                    assertEquals(valuesProvider.byteValue().correspondingPacketValue(), packet.getNumP());
                    assertEquals(valuesProvider.byteValue().correspondingPacketValue(), packet.getNumConns());
                    assertEquals(valuesProvider.byteValue().correspondingPacketValue(), packet.getNumFinished());
                    assertEquals(RaceProgress.NO_RACE, packet.getRaceInProg());
                    assertEquals(valuesProvider.byteValue().correspondingPacketValue(), packet.getQualMins());
                    assertEquals(RaceLapsUnit.LAPS, packet.getRaceLaps().getUnit());
                    assertEquals(50, packet.getRaceLaps().getValue());
                    assertEquals(ServerStatus.SUCCESS, packet.getServerStatus());
                    assertEquals("AS1X", packet.getTrack());
                    assertEquals(valuesProvider.byteValue().correspondingPacketValue(), packet.getWeather());
                    assertEquals(Wind.WEAK, packet.getWind());
                }
        );
    }

    @Test
    void readStaPacket_withHundredsOfLapsRaceLaps() {
        testInfoPacket(
                StaPacket.class,
                PacketType.STA,
                (builder, valuesProvider) ->
                        builder.append(0)
                                .append(valuesProvider.floatValue().nextRandomLfsValue())
                                .append(25, 74, 3)
                                .append(valuesProvider.byteValue().nextRandomLfsValue())
                                .append(valuesProvider.byteValue().nextRandomLfsValue())
                                .append(valuesProvider.byteValue().nextRandomLfsValue())
                                .append(valuesProvider.byteValue().nextRandomLfsValue())
                                .append(0)
                                .append(valuesProvider.byteValue().nextRandomLfsValue())
                                .append(-106, 0, 1, 65, 83, 49, 88, 0, 0)
                                .append(valuesProvider.byteValue().nextRandomLfsValue())
                                .append(1),
                (packet, valuesProvider) -> {
                    assertEquals(valuesProvider.floatValue().correspondingPacketValue(), packet.getReplaySpeed());
                    assertFlagsEqual(
                            StaFlag.class,
                            Set.of(StaFlag.GAME, StaFlag.SHIFTU, StaFlag.DIALOG, StaFlag.MULTI, StaFlag.WINDOWED, StaFlag.VISIBLE),
                            packet.getFlags()
                    );
                    assertEquals(ViewIdentifier.DRIVER, packet.getInGameCam());
                    assertEquals(valuesProvider.byteValue().correspondingPacketValue(), packet.getViewPlid());
                    assertEquals(valuesProvider.byteValue().correspondingPacketValue(), packet.getNumP());
                    assertEquals(valuesProvider.byteValue().correspondingPacketValue(), packet.getNumConns());
                    assertEquals(valuesProvider.byteValue().correspondingPacketValue(), packet.getNumFinished());
                    assertEquals(RaceProgress.NO_RACE, packet.getRaceInProg());
                    assertEquals(valuesProvider.byteValue().correspondingPacketValue(), packet.getQualMins());
                    assertEquals(RaceLapsUnit.LAPS, packet.getRaceLaps().getUnit());
                    assertEquals(600, packet.getRaceLaps().getValue());
                    assertEquals(ServerStatus.SUCCESS, packet.getServerStatus());
                    assertEquals("AS1X", packet.getTrack());
                    assertEquals(valuesProvider.byteValue().correspondingPacketValue(), packet.getWeather());
                    assertEquals(Wind.WEAK, packet.getWind());
                }
        );
    }

    @Test
    void readStaPacket_withHoursRaceLaps() {
        testInfoPacket(
                StaPacket.class,
                PacketType.STA,
                (builder, valuesProvider) ->
                        builder.append(0)
                                .append(valuesProvider.floatValue().nextRandomLfsValue())
                                .append(25, 74, 3)
                                .append(valuesProvider.byteValue().nextRandomLfsValue())
                                .append(valuesProvider.byteValue().nextRandomLfsValue())
                                .append(valuesProvider.byteValue().nextRandomLfsValue())
                                .append(valuesProvider.byteValue().nextRandomLfsValue())
                                .append(0)
                                .append(valuesProvider.byteValue().nextRandomLfsValue())
                                .append(-56, 0, 1, 65, 83, 49, 88, 0, 0)
                                .append(valuesProvider.byteValue().nextRandomLfsValue())
                                .append(1),
                (packet, valuesProvider) -> {
                    assertEquals(valuesProvider.floatValue().correspondingPacketValue(), packet.getReplaySpeed());
                    AssertionUtils.assertFlagsEqual(
                            StaFlag.class,
                            Set.of(StaFlag.GAME, StaFlag.SHIFTU, StaFlag.DIALOG, StaFlag.MULTI, StaFlag.WINDOWED, StaFlag.VISIBLE),
                            packet.getFlags()
                    );
                    assertEquals(ViewIdentifier.DRIVER, packet.getInGameCam());
                    assertEquals(valuesProvider.byteValue().correspondingPacketValue(), packet.getViewPlid());
                    assertEquals(valuesProvider.byteValue().correspondingPacketValue(), packet.getNumP());
                    assertEquals(valuesProvider.byteValue().correspondingPacketValue(), packet.getNumConns());
                    assertEquals(valuesProvider.byteValue().correspondingPacketValue(), packet.getNumFinished());
                    assertEquals(RaceProgress.NO_RACE, packet.getRaceInProg());
                    assertEquals(valuesProvider.byteValue().correspondingPacketValue(), packet.getQualMins());
                    assertEquals(RaceLapsUnit.HOURS, packet.getRaceLaps().getUnit());
                    assertEquals(10, packet.getRaceLaps().getValue());
                    assertEquals(ServerStatus.SUCCESS, packet.getServerStatus());
                    assertEquals("AS1X", packet.getTrack());
                    assertEquals(valuesProvider.byteValue().correspondingPacketValue(), packet.getWeather());
                    assertEquals(Wind.WEAK, packet.getWind());
                }
        );
    }

    @Test
    void readStaPacket_withInvalidRaceLaps() {
        var headerBytes = new byte[] { 7, 5, -112 };
        var dataBytes = new byte[] {
                0, 0, 0, -64, 63, 25, 74, 3, 0, 35, 41, 0, 0, 0, -11, 0,
                1, 65, 83, 49, 88, 0, 0, 1, 1
        };
        var packetReader = new PacketReader(headerBytes);

        assertPacketHeaderEquals(25, PacketType.STA, 144, packetReader);

        assertThrows(IllegalStateException.class, () -> packetReader.read(dataBytes));
    }

    @Test
    void requestStaPacket() throws IOException {
        var inSimConnectionMock = new MockedInSimConnection();

        StaPacket.request(inSimConnectionMock).listen(((inSimConnection, packet) -> {}));

        var expectedRequestPacketBytes = new byte[] { 1, 3, 0, 7 };
        AssertionUtils.assertRequestPacketBytesEqual(expectedRequestPacketBytes, inSimConnectionMock.assertAndPopSentPacketBytes());
    }
}
