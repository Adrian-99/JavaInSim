/*
 * Copyright (c) 2025, Adrian-99
 * All rights reserved.
 *
 * This source code is licensed under the BSD-style license found in the
 * LICENSE file in the root directory of this source tree.
 */

package com.github.adrian99.javainsim.testutil;

import java.util.List;

public class TestValuesProvider {
    private final TestValuesContainer<Integer, Byte> byteValues = TestValuesContainer.generated(0, 255, TestUtils::intToByte);
    private final TestValuesContainer<Byte, Byte> charValues = TestValuesContainer.generated(-127, 128, Integer::byteValue, Integer::byteValue);
    private final TestValuesContainer<Integer, byte[]> wordValues = new TestValuesContainer<>(List.of(
            new TestValuePair<>(0, new byte[] { 0, 0 }),
            new TestValuePair<>(1, new byte[] { 1, 0 }),
            new TestValuePair<>(3, new byte[] { 3, 0 }),
            new TestValuePair<>(4, new byte[] { 4, 0 }),
            new TestValuePair<>(9, new byte[] { 9, 0 }),
            new TestValuePair<>(15, new byte[] { 15, 0 }),
            new TestValuePair<>(16, new byte[] { 16, 0 }),
            new TestValuePair<>(18, new byte[] { 18, 0 }),
            new TestValuePair<>(34, new byte[] { 34, 0 }),
            new TestValuePair<>(45, new byte[] { 45, 0 }),
            new TestValuePair<>(55, new byte[] { 55, 0 }),
            new TestValuePair<>(59, new byte[] { 59, 0 }),
            new TestValuePair<>(154, new byte[] { -102, 0 }),
            new TestValuePair<>(224, new byte[] { -32, 0 }),
            new TestValuePair<>(238, new byte[] { -18, 0 }),
            new TestValuePair<>(302, new byte[] { 46, 1 }),
            new TestValuePair<>(315, new byte[] { 59, 1 }),
            new TestValuePair<>(325, new byte[] { 69, 1 }),
            new TestValuePair<>(329, new byte[] { 73, 1 }),
            new TestValuePair<>(358, new byte[] { 102, 1 }),
            new TestValuePair<>(500, new byte[] { -12, 1 }),
            new TestValuePair<>(589, new byte[] { 77, 2 }),
            new TestValuePair<>(684, new byte[] { -84, 2 }),
            new TestValuePair<>(701, new byte[] { -67, 2 }),
            new TestValuePair<>(1000, new byte[] { -24, 3 }),
            new TestValuePair<>(1452, new byte[] { -84, 5 }),
            new TestValuePair<>(1605, new byte[] { 69, 6 }),
            new TestValuePair<>(2770, new byte[] { -46, 10 }),
            new TestValuePair<>(3000, new byte[] { -72, 11 }),
            new TestValuePair<>(6825, new byte[] { -87, 26 }),
            new TestValuePair<>(7851, new byte[] { -85, 30 }),
            new TestValuePair<>(10583, new byte[] { 87, 41 }),
            new TestValuePair<>(12586, new byte[] { 42, 49 }),
            new TestValuePair<>(14998, new byte[] { -106, 58 }),
            new TestValuePair<>(15642, new byte[] { 26, 61 }),
            new TestValuePair<>(15842, new byte[] { -30, 61 }),
            new TestValuePair<>(16352, new byte[] { -32, 63 }),
            new TestValuePair<>(18632, new byte[] { -56, 72 }),
            new TestValuePair<>(30692, new byte[] { -28, 119 })
    ));
    private final TestValuesContainer<Integer, byte[]> shortValues = new TestValuesContainer<>(List.<TestValuePair<Integer, byte[]>>of(
            new TestValuePair<>(-32621, new byte[] { -109, -128 }),
            new TestValuePair<>(-25703, new byte[] { -103, -101 }),
            new TestValuePair<>(-25698, new byte[] { -98, -101 }),
            new TestValuePair<>(-18521, new byte[] { -89, -73 }),
            new TestValuePair<>(-16985, new byte[] { -89, -67 }),
            new TestValuePair<>(-16969, new byte[] { -73, -67 }),
            new TestValuePair<>(-16958, new byte[] { -62, -67 }),
            new TestValuePair<>(-16952, new byte[] { -56, -67 }),
            new TestValuePair<>(-15963, new byte[] { -91, -63 }),
            new TestValuePair<>(-14596, new byte[] { -4, -58 }),
            new TestValuePair<>(-14068, new byte[] { 12, -55 }),
            new TestValuePair<>(-12650, new byte[] { -106, -50 }),
            new TestValuePair<>(-11258, new byte[] { 6, -44 }),
            new TestValuePair<>(-10054, new byte[] { -70, -40 }),
            new TestValuePair<>(-9852, new byte[] { -124, -39 }),
            new TestValuePair<>(-9456, new byte[] { 16, -37 }),
            new TestValuePair<>(-9554, new byte[] { -82, -38 }),
            new TestValuePair<>(-8945, new byte[] { 15, -35 }),
            new TestValuePair<>(-8552, new byte[] { -104, -34 }),
            new TestValuePair<>(-8516, new byte[] { -68, -34 }),
            new TestValuePair<>(-8455, new byte[] { -7, -34 }),
            new TestValuePair<>(-8452, new byte[] { -4, -34 }),
            new TestValuePair<>(-7896, new byte[] { 40, -31 }),
            new TestValuePair<>(-7856, new byte[] { 80, -31 }),
            new TestValuePair<>(-7596, new byte[] { 84, -30 }),
            new TestValuePair<>(-7490, new byte[] { -66, -30 }),
            new TestValuePair<>(-7095, new byte[] { 73, -28 }),
            new TestValuePair<>(-6987, new byte[] { -75, -28 }),
            new TestValuePair<>(-6952, new byte[] { -40, -28 }),
            new TestValuePair<>(-6948, new byte[] { -36, -28 }),
            new TestValuePair<>(-6365, new byte[] { 35, -25 }),
            new TestValuePair<>(-5991, new byte[] { -103, -24 }),
            new TestValuePair<>(-5984, new byte[] { -96, -24 }),
            new TestValuePair<>(-5974, new byte[] { -86, -24 }),
            new TestValuePair<>(-5392, new byte[] { -16, -22 }),
            new TestValuePair<>(-4790, new byte[] { 74, -19 }),
            new TestValuePair<>(-3658, new byte[] { -74, -15 }),
            new TestValuePair<>(-3657, new byte[] { -73, -15 }),
            new TestValuePair<>(-3654, new byte[] { -70, -15 }),
            new TestValuePair<>(-3005, new byte[] { 67, -12 }),
            new TestValuePair<>(-2589, new byte[] { -29, -11 }),
            new TestValuePair<>(-2005, new byte[] { 43, -8 }),
            new TestValuePair<>(-1964, new byte[] { 84, -8 }),
            new TestValuePair<>(-1594, new byte[] { -58, -7 }),
            new TestValuePair<>(-785, new byte[] { -17, -4 }),
            new TestValuePair<>(-521, new byte[] { -9, -3 }),
            new TestValuePair<>(-509, new byte[] { 3, -2 }),
            new TestValuePair<>(-365, new byte[] { -109, -2 }),
            new TestValuePair<>(-354, new byte[] { -98, -2 }),
            new TestValuePair<>(-248, new byte[] { 8, -1 }),
            new TestValuePair<>(-78, new byte[] { -78, -1 }),
            new TestValuePair<>(-75, new byte[] { -75, -1 }),
            new TestValuePair<>(-53, new byte[] { -53, -1 }),
            new TestValuePair<>(-48, new byte[] { -48, -1 }),
            new TestValuePair<>(-16, new byte[] { -16, -1 }),
            new TestValuePair<>(25, new byte[] { 25, 0 }),
            new TestValuePair<>(71, new byte[] { 71, 0 }),
            new TestValuePair<>(90, new byte[] { 90, 0 }),
            new TestValuePair<>(654, new byte[] { -114, 2 }),
            new TestValuePair<>(785, new byte[] { 17, 3 }),
            new TestValuePair<>(845, new byte[] { 77, 3 }),
            new TestValuePair<>(849, new byte[] { 81, 3 }),
            new TestValuePair<>(954, new byte[] { -70, 3 }),
            new TestValuePair<>(2896, new byte[] { 80, 11 }),
            new TestValuePair<>(3070, new byte[] { -2, 11 }),
            new TestValuePair<>(3654, new byte[] { 70, 14 }),
            new TestValuePair<>(3658, new byte[] { 74, 14 }),
            new TestValuePair<>(4896, new byte[] { 32, 19 }),
            new TestValuePair<>(5632, new byte[] { 0, 22 }),
            new TestValuePair<>(5702, new byte[] { 70, 22 }),
            new TestValuePair<>(6258, new byte[] { 114, 24 }),
            new TestValuePair<>(7093, new byte[] { -75, 27 }),
            new TestValuePair<>(7456, new byte[] { 32, 29 }),
            new TestValuePair<>(7485, new byte[] { 61, 29 }),
            new TestValuePair<>(7543, new byte[] { 119, 29 }),
            new TestValuePair<>(7845, new byte[] { -91, 30 }),
            new TestValuePair<>(7856, new byte[] { -80, 30 }),
            new TestValuePair<>(8456, new byte[] { 8, 33 }),
            new TestValuePair<>(8596, new byte[] { -108, 33 }),
            new TestValuePair<>(8675, new byte[] { -29, 33 }),
            new TestValuePair<>(8750, new byte[] { 46, 34 }),
            new TestValuePair<>(9048, new byte[] { 88, 35 }),
            new TestValuePair<>(9543, new byte[] { 71, 37 }),
            new TestValuePair<>(9654, new byte[] { -74, 37 }),
            new TestValuePair<>(9950, new byte[] { -34, 38 }),
            new TestValuePair<>(10590, new byte[] { 94, 41 }),
            new TestValuePair<>(10596, new byte[] { 100, 41 }),
            new TestValuePair<>(10648, new byte[] { -104, 41 }),
            new TestValuePair<>(12369, new byte[] { 81, 48 }),
            new TestValuePair<>(12587, new byte[] { 43, 49 }),
            new TestValuePair<>(12589, new byte[] { 45, 49 }),
            new TestValuePair<>(12596, new byte[] { 52, 49 }),
            new TestValuePair<>(12674, new byte[] { -126, 49 }),
            new TestValuePair<>(15698, new byte[] { 82, 61 }),
            new TestValuePair<>(15897, new byte[] { 25, 62 }),
            new TestValuePair<>(16458, new byte[] { 74, 64 }),
            new TestValuePair<>(21479, new byte[] { -25, 83 }),
            new TestValuePair<>(21548, new byte[] { 44, 84 }),
            new TestValuePair<>(21572, new byte[] { 68, 84 }),
            new TestValuePair<>(21584, new byte[] { 80, 84 })
    ));
    private final TestValuesContainer<Long, byte[]> unsignedValues = new TestValuesContainer<>(List.of(
            new TestValuePair<>(3L, new byte[] { 3, 0, 0, 0 }),
            new TestValuePair<>(2000L, new byte[] { -48, 7, 0, 0 }),
            new TestValuePair<>(26190L, new byte[] { 78, 102, 0, 0 }),
            new TestValuePair<>(54896L, new byte[] { 112, -42, 0, 0 }),
            new TestValuePair<>(56350L, new byte[] { 30, -36, 0, 0 }),
            new TestValuePair<>(56820L, new byte[] { -12, -35, 0, 0 }),
            new TestValuePair<>(65870L, new byte[] { 78, 1, 1, 0 }),
            new TestValuePair<>(137120L, new byte[] { -96, 23, 2, 0 }),
            new TestValuePair<>(140560L, new byte[] { 16, 37, 2, 0 }),
            new TestValuePair<>(169253L, new byte[] { 37, -107, 2, 0 }),
            new TestValuePair<>(228849L, new byte[] { -15, 125, 3, 0 }),
            new TestValuePair<>(799534L, new byte[] { 46, 51, 12, 0 }),
            new TestValuePair<>(804864L, new byte[] { 0, 72, 12, 0 }),
            new TestValuePair<>(2100920L, new byte[] { -72, 14, 32, 0 }),
            new TestValuePair<>(2569345L, new byte[] { -127, 52, 39, 0 }),
            new TestValuePair<>(2958164L, new byte[] { 84, 35, 45, 0 }),
            new TestValuePair<>(3759420L, new byte[] { 60, 93, 57, 0 }),
            new TestValuePair<>(12673516L, new byte[] { -20, 97, -63, 0 }),
            new TestValuePair<>(1084323894L, new byte[] { 54, 120, -95, 64 }),
            new TestValuePair<>(2987918144L, new byte[] { 64, 3, 24, -78 }),
            new TestValuePair<>(3392567457L, new byte[] { -95, 120, 54, -54 }),
            new TestValuePair<>(3646985702L, new byte[] { -26, -107, 96, -39 }),
            new TestValuePair<>(3885174239L, new byte[] { -33, 13, -109, -25 })
    ));
    private final TestValuesContainer<Integer, byte[]> intValues = new TestValuesContainer<>(List.of(
            new TestValuePair<>(-15489656, new byte[] { -120, -91, 19, -1 }),
            new TestValuePair<>(-2589854, new byte[] { 98, 123, -40, -1 }),
            new TestValuePair<>(-2569841, new byte[] { -113, -55, -40, -1 }),
            new TestValuePair<>(-2517938, new byte[] { 78, -108, -39, -1 }),
            new TestValuePair<>(-935219, new byte[] { -51, -70, -15, -1 }),
            new TestValuePair<>(-98235, new byte[] { 69, -128, -2, -1 }),
            new TestValuePair<>(-6537, new byte[] { 119, -26, -1, -1 }),
            new TestValuePair<>(3695, new byte[] { 111, 14, 0, 0 }),
            new TestValuePair<>(16, new byte[] { 16, 0, 0, 0 }),
            new TestValuePair<>(60, new byte[] { 60, 0, 0, 0 }),
            new TestValuePair<>(480, new byte[] { -32, 1, 0, 0 }),
            new TestValuePair<>(640, new byte[] { -128, 2, 0, 0 }),
            new TestValuePair<>(58934, new byte[] { 54, -26, 0, 0 }),
            new TestValuePair<>(83542, new byte[] { 86, 70, 1, 0 }),
            new TestValuePair<>(120658, new byte[] { 82, -41, 1, 0 }),
            new TestValuePair<>(126645, new byte[] { -75, -18, 1, 0 }),
            new TestValuePair<>(162581, new byte[] { 21, 123, 2, 0 }),
            new TestValuePair<>(7984562, new byte[] { -78, -43, 121, 0 }),
            new TestValuePair<>(156212582, new byte[] { 102, -99, 79, 9 })
    ));
    private final TestValuesContainer<Float, byte[]> floatValues = new TestValuesContainer<>(List.of(
            new TestValuePair<>(-5.754499912261963f, new byte[] { -35, 36, -72, -64 }),
            new TestValuePair<>(-2.903485059738159f, new byte[] { -77, -46, 57, -64 }),
            new TestValuePair<>(-0.37542998790740967f, new byte[] { 92, 56, -64, -66 }),
            new TestValuePair<>(-0.072856001555919647216796875f, new byte[] { -121, 53, -107, -67 }),
            new TestValuePair<>(0.010239999741315842f, new byte[] { -84, -59, 39, 60 }),
            new TestValuePair<>(0.12849999964237213f, new byte[] { -127, -107, 3, 62 }),
            new TestValuePair<>(1.12345683574676513671875f, new byte[] { 111, -51, -113, 63 }),
            new TestValuePair<>(1.5f, new byte[] { 0, 0, -64, 63 }),
            new TestValuePair<>(1.5631999969482421875f, new byte[] { -16, 22, -56, 63 }),
            new TestValuePair<>(1.9264999628067017f, new byte[] { -115, -105, -10, 63 }),
            new TestValuePair<>(2.559999942779541f, new byte[] { 10, -41, 35, 64 }),
            new TestValuePair<>(10.65464973449707f, new byte[] { 114, 121, 42, 65 }),
            new TestValuePair<>(68.65599822998047f, new byte[] { -33, 79, -119, 66 }),
            new TestValuePair<>(95.5f, new byte[] { 0, 0, -65, 66 }),
            new TestValuePair<>(105f, new byte[] { 0, 0, -46, 66 }),
            new TestValuePair<>(5368.63671875f, new byte[] { 24, -59, -89, 69 })
    ));

    public TestValuesContainer<Integer, Byte> byteValue() {
        return byteValues;
    }

    public TestValuesContainer<Byte, Byte> charValue() {
        return charValues;
    }

    public TestValuesContainer<Integer, byte[]> wordValue() {
        return wordValues;
    }

    public TestValuesContainer<Integer, byte[]> shortValue() {
        return shortValues;
    }

    public TestValuesContainer<Long, byte[]> unsignedValue() {
        return unsignedValues;
    }

    public TestValuesContainer<Integer, byte[]> intValue() {
        return intValues;
    }

    public TestValuesContainer<Float, byte[]> floatValue() {
        return floatValues;
    }

    public boolean isCleared() {
        return byteValues.isCleared() &&
                charValues.isCleared() &&
                wordValues.isCleared() &&
                shortValues.isCleared() &&
                unsignedValues.isCleared() &&
                intValues.isCleared() &&
                floatValues.isCleared();
    }

    public void reset() {
        byteValues.reset();
        charValues.reset();
        wordValues.reset();
        shortValues.reset();
        unsignedValues.reset();
        intValues.reset();
        floatValues.reset();
    }
}
