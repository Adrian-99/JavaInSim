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

import static org.junit.jupiter.api.Assertions.*;

class NlpPacketTest extends AbstractPacketTest {
    @Test
    void readNlpPacket() {
        testInfoPacket(
                NlpPacket.class,
                PacketType.NLP,
                (builder, valuesProvider) ->
                        builder.append(3)
                                .append(valuesProvider.wordValue().nextRandomLfsValue())
                                .append(valuesProvider.wordValue().nextRandomLfsValue())
                                .append(valuesProvider.byteValue().nextRandomLfsValue())
                                .append(valuesProvider.byteValue().nextRandomLfsValue())
                                .append(valuesProvider.wordValue().nextRandomLfsValue())
                                .append(valuesProvider.wordValue().nextRandomLfsValue())
                                .append(valuesProvider.byteValue().nextRandomLfsValue())
                                .append(valuesProvider.byteValue().nextRandomLfsValue())
                                .append(valuesProvider.wordValue().nextRandomLfsValue())
                                .append(valuesProvider.wordValue().nextRandomLfsValue())
                                .append(valuesProvider.byteValue().nextRandomLfsValue())
                                .append(valuesProvider.byteValue().nextRandomLfsValue())
                                .append(0, 0),
                (packet, valuesProvider) -> {
                    assertEquals(3, packet.getNumP());
                    assertEquals(3, packet.getInfo().size());
                    assertEquals(valuesProvider.wordValue().correspondingPacketValue(), packet.getInfo().get(0).getNode());
                    assertEquals(valuesProvider.wordValue().correspondingPacketValue(), packet.getInfo().get(0).getLap());
                    assertEquals(valuesProvider.byteValue().correspondingPacketValue(), packet.getInfo().get(0).getPlid());
                    assertEquals(valuesProvider.byteValue().correspondingPacketValue(), packet.getInfo().get(0).getPosition());
                    assertEquals(valuesProvider.wordValue().correspondingPacketValue(), packet.getInfo().get(1).getNode());
                    assertEquals(valuesProvider.wordValue().correspondingPacketValue(), packet.getInfo().get(1).getLap());
                    assertEquals(valuesProvider.byteValue().correspondingPacketValue(), packet.getInfo().get(1).getPlid());
                    assertEquals(valuesProvider.byteValue().correspondingPacketValue(), packet.getInfo().get(1).getPosition());
                    assertEquals(valuesProvider.wordValue().correspondingPacketValue(), packet.getInfo().get(2).getNode());
                    assertEquals(valuesProvider.wordValue().correspondingPacketValue(), packet.getInfo().get(2).getLap());
                    assertEquals(valuesProvider.byteValue().correspondingPacketValue(), packet.getInfo().get(2).getPlid());
                    assertEquals(valuesProvider.byteValue().correspondingPacketValue(), packet.getInfo().get(2).getPosition());
                }
        );
    }

    @Test
    void requestNlpPacket() throws IOException {
        var inSimConnectionMock = new MockedInSimConnection();

        NlpPacket.request(inSimConnectionMock).listen(((inSimConnection, packet) -> {}));

        var expectedRequestPacketBytes = new byte[] { 1, 3, 0, 16 };
        AssertionUtils.assertRequestPacketBytesEqual(expectedRequestPacketBytes, inSimConnectionMock.assertAndPopSentPacketBytes());
    }
}
