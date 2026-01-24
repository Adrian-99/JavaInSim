/*
 * Copyright (c) 2025, Adrian-99
 * All rights reserved.
 *
 * This source code is licensed under the BSD-style license found in the
 * LICENSE file in the root directory of this source tree.
 */

package com.github.adrian99.javainsim.testutil;

import com.github.adrian99.javainsim.api.insim.packets.enums.PacketType;
import com.github.adrian99.javainsim.internal.insim.packets.base.InfoPacket;
import com.github.adrian99.javainsim.internal.insim.packets.base.InstructionPacket;
import com.github.adrian99.javainsim.internal.insim.packets.util.PacketReader;
import com.github.adrian99.javainsim.internal.insim.packets.util.PacketValidator;
import org.junit.jupiter.api.AfterEach;

import java.util.function.BiConsumer;
import java.util.function.BiFunction;
import java.util.function.Function;

import static com.github.adrian99.javainsim.testutil.AssertionUtils.assertPacketHeaderEquals;
import static com.github.adrian99.javainsim.testutil.TestUtils.intToByte;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mockStatic;

public abstract class AbstractPacketTest {
    protected TestValuesProvider valuesProvider = new TestValuesProvider();

    @AfterEach
    void afterEach() {
        valuesProvider.reset();
    }

    protected <T extends InstructionPacket> void testInstructionPacket(
            Function<TestValuesProvider, T> packetProvider,
            BiFunction<BytesArrayBuilder, TestValuesProvider, BytesArrayBuilder> packetBytesProvider
    ) {
        T packet;
        try (var validatorMock = mockStatic(PacketValidator.class)) {
            validatorMock.when(() -> PacketValidator.validate(any())).thenCallRealMethod();
            packet = packetProvider.apply(valuesProvider);
            validatorMock.verify(() -> PacketValidator.validate(packet));
        }
        var bytes = packet.getBytes();
        var expectedBytes = packetBytesProvider.apply(new BytesArrayBuilder(), valuesProvider).build();

        assertArrayEquals(expectedBytes, bytes);
        assertTrue(valuesProvider.isCleared());
    }

    protected <T extends InfoPacket> void testInfoPacket(
            Class<T> packetClass,
            PacketType packetType,
            BiFunction<BytesArrayBuilder, TestValuesProvider, BytesArrayBuilder> dataBytesProvider,
            BiConsumer<T, TestValuesProvider> packetTester
    ) {
        var lfsReqIValue = valuesProvider.byteValue().nextRandomLfsValue();
        var packetReqIValue = valuesProvider.byteValue().correspondingPacketValue();
        var dataBytes = dataBytesProvider.apply(new BytesArrayBuilder(), valuesProvider).build();

        assertEquals(1, dataBytes.length % 4);

        var headerBytes = new byte[] { intToByte((dataBytes.length + 3) / 4), intToByte(packetType.ordinal()), lfsReqIValue };
        var packetReader = new PacketReader(headerBytes);

        assertPacketHeaderEquals(dataBytes.length, packetType, packetReqIValue, packetReader);

        var readPacket = packetReader.read(dataBytes);

        assertTrue(packetClass.isAssignableFrom(readPacket.getClass()));
        assertPacketHeaderEquals(dataBytes.length + 3, packetType, packetReqIValue, readPacket);

        packetTester.accept(packetClass.cast(readPacket), valuesProvider);
        assertTrue(valuesProvider.isCleared());
    }
}
