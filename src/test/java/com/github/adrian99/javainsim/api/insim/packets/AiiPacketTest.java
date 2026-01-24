/*
 * Copyright (c) 2025, Adrian-99
 * All rights reserved.
 *
 * This source code is licensed under the BSD-style license found in the
 * LICENSE file in the root directory of this source tree.
 */

package com.github.adrian99.javainsim.api.insim.packets;

import com.github.adrian99.javainsim.api.insim.packets.enums.PacketType;
import com.github.adrian99.javainsim.api.insim.packets.flags.AiiFlag;
import com.github.adrian99.javainsim.api.outgauge.flags.DashLight;
import com.github.adrian99.javainsim.testutil.AbstractPacketTest;
import com.github.adrian99.javainsim.testutil.MockedInSimConnection;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.util.Set;

import static com.github.adrian99.javainsim.testutil.AssertionUtils.*;
import static org.junit.jupiter.api.Assertions.assertEquals;

class AiiPacketTest extends AbstractPacketTest {
    @Test
    void readAiiPacket() {
        testInfoPacket(
                AiiPacket.class,
                PacketType.AII,
                (builder, valuesProvider) ->
                        builder.append(valuesProvider.byteValue().nextRandomLfsValue())
                                .append(valuesProvider.floatValue().nextRandomLfsValue())
                                .append(valuesProvider.floatValue().nextRandomLfsValue())
                                .append(valuesProvider.floatValue().nextRandomLfsValue())
                                .append(valuesProvider.floatValue().nextRandomLfsValue())
                                .append(valuesProvider.floatValue().nextRandomLfsValue())
                                .append(valuesProvider.floatValue().nextRandomLfsValue())
                                .append(valuesProvider.floatValue().nextRandomLfsValue())
                                .append(valuesProvider.floatValue().nextRandomLfsValue())
                                .append(valuesProvider.floatValue().nextRandomLfsValue())
                                .append(valuesProvider.floatValue().nextRandomLfsValue())
                                .append(valuesProvider.floatValue().nextRandomLfsValue())
                                .append(valuesProvider.floatValue().nextRandomLfsValue())
                                .append(valuesProvider.intValue().nextRandomLfsValue())
                                .append(valuesProvider.intValue().nextRandomLfsValue())
                                .append(valuesProvider.intValue().nextRandomLfsValue())
                                .append(1)
                                .append(valuesProvider.byteValue().nextRandomLfsValue())
                                .append(0, 0)
                                .append(valuesProvider.floatValue().nextRandomLfsValue())
                                .append(0, 0, 0, 0, 0, 0, 0, 0, 16, -116, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0),
                (castedReadPacket, valuesProvider) -> {
                    assertEquals(valuesProvider.byteValue().correspondingPacketValue(), castedReadPacket.getPlid());
                    assertEquals(valuesProvider.floatValue().correspondingPacketValue(), castedReadPacket.getOsData().getAngVel().getX());
                    assertEquals(valuesProvider.floatValue().correspondingPacketValue(), castedReadPacket.getOsData().getAngVel().getY());
                    assertEquals(valuesProvider.floatValue().correspondingPacketValue(), castedReadPacket.getOsData().getAngVel().getZ());
                    assertEquals(valuesProvider.floatValue().correspondingPacketValue(), castedReadPacket.getOsData().getHeading());
                    assertEquals(valuesProvider.floatValue().correspondingPacketValue(), castedReadPacket.getOsData().getPitch());
                    assertEquals(valuesProvider.floatValue().correspondingPacketValue(), castedReadPacket.getOsData().getRoll());
                    assertEquals(valuesProvider.floatValue().correspondingPacketValue(), castedReadPacket.getOsData().getAccel().getX());
                    assertEquals(valuesProvider.floatValue().correspondingPacketValue(), castedReadPacket.getOsData().getAccel().getY());
                    assertEquals(valuesProvider.floatValue().correspondingPacketValue(), castedReadPacket.getOsData().getAccel().getZ());
                    assertEquals(valuesProvider.floatValue().correspondingPacketValue(), castedReadPacket.getOsData().getVel().getX());
                    assertEquals(valuesProvider.floatValue().correspondingPacketValue(), castedReadPacket.getOsData().getVel().getY());
                    assertEquals(valuesProvider.floatValue().correspondingPacketValue(), castedReadPacket.getOsData().getVel().getZ());
                    assertEquals(valuesProvider.intValue().correspondingPacketValue(), castedReadPacket.getOsData().getPos().getX());
                    assertEquals(valuesProvider.intValue().correspondingPacketValue(), castedReadPacket.getOsData().getPos().getY());
                    assertEquals(valuesProvider.intValue().correspondingPacketValue(), castedReadPacket.getOsData().getPos().getZ());
                    assertFlagsEqual(AiiFlag.class, Set.of(AiiFlag.IGNITION), castedReadPacket.getFlags());
                    assertEquals(valuesProvider.byteValue().correspondingPacketValue(), castedReadPacket.getGear());
                    assertEquals(valuesProvider.floatValue().correspondingPacketValue(), castedReadPacket.getRpm());
                    assertFlagsEqual(
                            DashLight.class,
                            Set.of(DashLight.TC, DashLight.ABS, DashLight.ENGINE, DashLight.FUELWARN),
                            castedReadPacket.getShowLights()
                    );
                }
        );
    }

    @Test
    void requestAiiPacket() throws IOException {
        var inSimConnectionMock = new MockedInSimConnection();

        AiiPacket.request(inSimConnectionMock, 74).listen(((inSimConnection, packet) -> {}));

        var expectedRequestPacketBytes = new byte[] { 2, 4, 0, 11, 74, 0, 0, 0 };
        assertRequestPacketBytesEqual(expectedRequestPacketBytes, inSimConnectionMock.assertAndPopSentPacketBytes());
    }
}
