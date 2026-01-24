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

import java.io.IOException;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class ReoPacketTest extends AbstractPacketTest {
    @Test
    void createReoPacket() {
        testInstructionPacket(
                valuesProvider -> new ReoPacket(List.of(
                        valuesProvider.byteValue().nextRandomPacketValue(),
                        valuesProvider.byteValue().nextRandomPacketValue(),
                        valuesProvider.byteValue().nextRandomPacketValue(),
                        valuesProvider.byteValue().nextRandomPacketValue(),
                        valuesProvider.byteValue().nextRandomPacketValue(),
                        valuesProvider.byteValue().nextRandomPacketValue(),
                        valuesProvider.byteValue().nextRandomPacketValue(),
                        valuesProvider.byteValue().nextRandomPacketValue(),
                        valuesProvider.byteValue().nextRandomPacketValue(),
                        valuesProvider.byteValue().nextRandomPacketValue(),
                        valuesProvider.byteValue().nextRandomPacketValue(),
                        valuesProvider.byteValue().nextRandomPacketValue(),
                        valuesProvider.byteValue().nextRandomPacketValue(),
                        valuesProvider.byteValue().nextRandomPacketValue(),
                        valuesProvider.byteValue().nextRandomPacketValue(),
                        valuesProvider.byteValue().nextRandomPacketValue()
                )),
                (builder, valuesProvider) ->
                        builder.append(13, 36, 0, 16)
                                .append(valuesProvider.byteValue().correspondingLfsValue())
                                .append(valuesProvider.byteValue().correspondingLfsValue())
                                .append(valuesProvider.byteValue().correspondingLfsValue())
                                .append(valuesProvider.byteValue().correspondingLfsValue())
                                .append(valuesProvider.byteValue().correspondingLfsValue())
                                .append(valuesProvider.byteValue().correspondingLfsValue())
                                .append(valuesProvider.byteValue().correspondingLfsValue())
                                .append(valuesProvider.byteValue().correspondingLfsValue())
                                .append(valuesProvider.byteValue().correspondingLfsValue())
                                .append(valuesProvider.byteValue().correspondingLfsValue())
                                .append(valuesProvider.byteValue().correspondingLfsValue())
                                .append(valuesProvider.byteValue().correspondingLfsValue())
                                .append(valuesProvider.byteValue().correspondingLfsValue())
                                .append(valuesProvider.byteValue().correspondingLfsValue())
                                .append(valuesProvider.byteValue().correspondingLfsValue())
                                .append(valuesProvider.byteValue().correspondingLfsValue())
                                .append(0, 0, 0, 0, 0, 0, 0, 0,
                                        0, 0, 0, 0, 0, 0, 0, 0,
                                        0, 0, 0, 0, 0, 0, 0, 0,
                                        0, 0, 0, 0, 0, 0, 0, 0)
        );
    }

    @Test
    void readReoPacket() {
        testInfoPacket(
                ReoPacket.class,
                PacketType.REO,
                (builder, valuesProvider) ->
                        builder.append(23)
                                .append(valuesProvider.byteValue().nextRandomLfsValue())
                                .append(valuesProvider.byteValue().nextRandomLfsValue())
                                .append(valuesProvider.byteValue().nextRandomLfsValue())
                                .append(valuesProvider.byteValue().nextRandomLfsValue())
                                .append(valuesProvider.byteValue().nextRandomLfsValue())
                                .append(valuesProvider.byteValue().nextRandomLfsValue())
                                .append(valuesProvider.byteValue().nextRandomLfsValue())
                                .append(valuesProvider.byteValue().nextRandomLfsValue())
                                .append(valuesProvider.byteValue().nextRandomLfsValue())
                                .append(valuesProvider.byteValue().nextRandomLfsValue())
                                .append(valuesProvider.byteValue().nextRandomLfsValue())
                                .append(valuesProvider.byteValue().nextRandomLfsValue())
                                .append(valuesProvider.byteValue().nextRandomLfsValue())
                                .append(valuesProvider.byteValue().nextRandomLfsValue())
                                .append(valuesProvider.byteValue().nextRandomLfsValue())
                                .append(valuesProvider.byteValue().nextRandomLfsValue())
                                .append(valuesProvider.byteValue().nextRandomLfsValue())
                                .append(valuesProvider.byteValue().nextRandomLfsValue())
                                .append(valuesProvider.byteValue().nextRandomLfsValue())
                                .append(valuesProvider.byteValue().nextRandomLfsValue())
                                .append(valuesProvider.byteValue().nextRandomLfsValue())
                                .append(valuesProvider.byteValue().nextRandomLfsValue())
                                .append(valuesProvider.byteValue().nextRandomLfsValue())
                                .append(0, 0, 0, 0, 0, 0, 0, 0,
                                        0, 0, 0, 0, 0, 0, 0, 0,
                                        0, 0, 0, 0, 0, 0, 0, 0,
                                        0),
                (packet, valuesProvider) -> {
                    assertEquals(23, packet.getNumP());
                    assertEquals(
                            List.of(
                                    valuesProvider.byteValue().correspondingPacketValue().shortValue(),
                                    valuesProvider.byteValue().correspondingPacketValue().shortValue(),
                                    valuesProvider.byteValue().correspondingPacketValue().shortValue(),
                                    valuesProvider.byteValue().correspondingPacketValue().shortValue(),
                                    valuesProvider.byteValue().correspondingPacketValue().shortValue(),
                                    valuesProvider.byteValue().correspondingPacketValue().shortValue(),
                                    valuesProvider.byteValue().correspondingPacketValue().shortValue(),
                                    valuesProvider.byteValue().correspondingPacketValue().shortValue(),
                                    valuesProvider.byteValue().correspondingPacketValue().shortValue(),
                                    valuesProvider.byteValue().correspondingPacketValue().shortValue(),
                                    valuesProvider.byteValue().correspondingPacketValue().shortValue(),
                                    valuesProvider.byteValue().correspondingPacketValue().shortValue(),
                                    valuesProvider.byteValue().correspondingPacketValue().shortValue(),
                                    valuesProvider.byteValue().correspondingPacketValue().shortValue(),
                                    valuesProvider.byteValue().correspondingPacketValue().shortValue(),
                                    valuesProvider.byteValue().correspondingPacketValue().shortValue(),
                                    valuesProvider.byteValue().correspondingPacketValue().shortValue(),
                                    valuesProvider.byteValue().correspondingPacketValue().shortValue(),
                                    valuesProvider.byteValue().correspondingPacketValue().shortValue(),
                                    valuesProvider.byteValue().correspondingPacketValue().shortValue(),
                                    valuesProvider.byteValue().correspondingPacketValue().shortValue(),
                                    valuesProvider.byteValue().correspondingPacketValue().shortValue(),
                                    valuesProvider.byteValue().correspondingPacketValue().shortValue()
                            ),
                            packet.getPlid()
                    );
                }
        );
    }

    @Test
    void requestReoPacket() throws IOException {
        var inSimConnectionMock = new MockedInSimConnection();

        ReoPacket.request(inSimConnectionMock).listen(((inSimConnection, packet) -> {}));

        var expectedRequestPacketBytes = new byte[] { 1, 3, 0, 18 };
        AssertionUtils.assertRequestPacketBytesEqual(expectedRequestPacketBytes, inSimConnectionMock.assertAndPopSentPacketBytes());
    }
}
