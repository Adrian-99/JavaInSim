/*
 * Copyright (c) 2024, Adrian-99
 * All rights reserved.
 *
 * This source code is licensed under the BSD-style license found in the
 * LICENSE file in the root directory of this source tree.
 */

package com.github.adrian99.javainsim.api.insim.packets;

import com.github.adrian99.javainsim.api.common.enums.DefaultCar;
import com.github.adrian99.javainsim.api.insim.packets.flags.LclFlag;
import com.github.adrian99.javainsim.api.insim.packets.subtypes.small.SmallSubtypes;
import com.github.adrian99.javainsim.testutil.AbstractPacketTest;
import com.github.adrian99.javainsim.testutil.AssertionUtils;
import com.github.adrian99.javainsim.testutil.MockedInSimConnection;
import org.junit.jupiter.api.Test;
import com.github.adrian99.javainsim.api.insim.packets.enums.PacketType;
import com.github.adrian99.javainsim.api.insim.packets.enums.VoteAction;
import com.github.adrian99.javainsim.api.insim.packets.flags.LcsFlag;

import java.io.IOException;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.assertTrue;

class SmallPacketTest extends AbstractPacketTest {
    @Test
    void createSmallPacket() {
        testInstructionPacket(
                valuesProvider -> new SmallPacket(
                        SmallSubtypes.NONE,
                        valuesProvider.unsignedValue().nextRandomPacketValue()
                ),
                (builder, valuesProvider) ->
                        builder.append(2, 4, 0, 0)
                                .append(valuesProvider.unsignedValue().correspondingLfsValue())
        );
    }

    @Test
    @SuppressWarnings("deprecation")
    void createSmallPacket_withLcsFlags() {
        testInstructionPacket(
                valuesProvider -> new SmallPacket(
                        LcsFlag.SIGNALS_LEFT,
                        LcsFlag.HEADLIGHTS_OFF,
                        LcsFlag.HORN_1
                ),
                (builder, valuesProvider) ->
                        builder.append(2, 4, 0, 9, 13, 1, 1, 0)
        );
    }

    @Test
    void createSmallPacket_withLclFlags() {
        testInstructionPacket(
                valuesProvider -> new SmallPacket(
                        LclFlag.SIGNALS_RIGHT,
                        LclFlag.LIGHTS_LOW,
                        LclFlag.EXTRA_ON
                ),
                (builder, valuesProvider) ->
                        builder.append(2, 4, 0, 10, 69, 0, 74, 0)
        );
    }

    @Test
    void createSmallPacket_withCars() {
        testInstructionPacket(
                valuesProvider -> new SmallPacket(
                        DefaultCar.FXR,
                        DefaultCar.XRR,
                        DefaultCar.FZR
                ),
                (builder, valuesProvider) ->
                        builder.append(2, 4, 0, 8, 0, -128, 3, 0)
        );
    }

    @Test
    void createSmallPacket_withInterval() {
        testInstructionPacket(
                valuesProvider -> new SmallPacket(
                        valuesProvider.unsignedValue().nextRandomPacketValue()
                ),
                (builder, valuesProvider) ->
                        builder.append(2, 4, 0, 7)
                                .append(valuesProvider.unsignedValue().correspondingLfsValue())
        );
    }

    @Test
    void readSmallPacket() {
        testInfoPacket(
                SmallPacket.class,
                PacketType.SMALL,
                (builder, valuesProvider) ->
                        builder.append(0)
                                .append(valuesProvider.unsignedValue().nextRandomLfsValue()),
                (packet, valuesProvider) -> {
                    assertEquals(SmallSubtypes.NONE, packet.getSubT());
                    assertEquals(valuesProvider.unsignedValue().correspondingPacketValue(), packet.getUVal());
                    assertTrue(packet.getVoteAction().isEmpty());
                    assertTrue(packet.getCars().isEmpty());
                }
        );
    }

    @Test
    void readSmallPacket_withVtaSubtype() {
        testInfoPacket(
                SmallPacket.class,
                PacketType.SMALL,
                (builder, valuesProvider) ->
                        builder.append(3, 3, 0, 0, 0),
                (packet, valuesProvider) -> {
                    assertEquals(SmallSubtypes.VTA, packet.getSubT());
                    assertEquals(3, packet.getUVal());
                    assertTrue(packet.getVoteAction().isPresent());
                    assertEquals(VoteAction.QUALIFY, packet.getVoteAction().get());
                    assertTrue(packet.getCars().isEmpty());
                }
        );
    }

    @Test
    void readSmallPacket_withAlcSubtype() {
        testInfoPacket(
                SmallPacket.class,
                PacketType.SMALL,
                (builder, valuesProvider) ->
                        builder.append(8, 0, 72, 12, 0),
                (packet, valuesProvider) -> {
                    assertEquals(SmallSubtypes.ALC, packet.getSubT());
                    assertEquals(804864, packet.getUVal());
                    assertTrue(packet.getVoteAction().isEmpty());
                    assertTrue(packet.getCars().isPresent());
                    AssertionUtils.assertFlagsEqual(DefaultCar.class, Set.of(DefaultCar.FOX, DefaultCar.FO8, DefaultCar.BF1, DefaultCar.FBM), packet.getCars().get());
                }
        );
    }

    @Test
    void requestSmallPacketForAllowedCars() throws IOException {
        var inSimConnectionMock = new MockedInSimConnection();

        SmallPacket.request(inSimConnectionMock)
                .forAllowedCars()
                .listen(((inSimConnection, packet) -> {}));

        var expectedRequestPacketBytes = new byte[] { 1, 3, 0, 24 };
        AssertionUtils.assertRequestPacketBytesEqual(expectedRequestPacketBytes, inSimConnectionMock.assertAndPopSentPacketBytes());
    }

    @Test
    void requestSmallPacketForCurrentTime() throws IOException {
        var inSimConnectionMock = new MockedInSimConnection();

        SmallPacket.request(inSimConnectionMock)
                .forCurrentTime()
                .listen(((inSimConnection, packet) -> {}));

        var expectedRequestPacketBytes = new byte[] { 1, 3, 0, 8 };
        AssertionUtils.assertRequestPacketBytesEqual(expectedRequestPacketBytes, inSimConnectionMock.assertAndPopSentPacketBytes());
    }

    @Test
    void requestSmallPacketForLocalCarLights() throws IOException {
        var inSimConnectionMock = new MockedInSimConnection();

        SmallPacket.request(inSimConnectionMock)
                .forLocalCarLights()
                .listen(((inSimConnection, packet) -> {}));

        var expectedRequestPacketBytes = new byte[] { 1, 3, 0, 30 };
        AssertionUtils.assertRequestPacketBytesEqual(expectedRequestPacketBytes, inSimConnectionMock.assertAndPopSentPacketBytes());
    }
}
