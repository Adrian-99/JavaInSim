/*
 * Copyright (c) 2025, Adrian-99
 * All rights reserved.
 *
 * This source code is licensed under the BSD-style license found in the
 * LICENSE file in the root directory of this source tree.
 */

package com.github.adrian99.javainsim.testutil;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Random;
import java.util.function.Function;

public class TestValuesContainer<T, U> {
    private final List<TestValuePair<T, U>> valuesList;
    private final LinkedList<Integer> returnedPacketValueIndexes = new LinkedList<>();
    private final LinkedList<Integer> returnedLfsValueIndexes = new LinkedList<>();
    private final Random random = new Random();

    public TestValuesContainer(List<TestValuePair<T, U>> valuesList) {
        if (valuesList == null || valuesList.isEmpty()) {
            throw new IllegalArgumentException("Values list must not be empty");
        }
        this.valuesList = valuesList;
    }

    public T nextRandomPacketValue() {
        var randomIndex = random.nextInt(valuesList.size());
        returnedPacketValueIndexes.add(randomIndex);
        return valuesList.get(randomIndex).packetValue();
    }

    public U nextRandomLfsValue() {
        var randomIndex = random.nextInt(valuesList.size());
        returnedLfsValueIndexes.add(randomIndex);
        return valuesList.get(randomIndex).lfsValue();
    }

    public U correspondingLfsValue() {
        var index = returnedPacketValueIndexes.removeFirst();
        return valuesList.get(index).lfsValue();
    }

    public T correspondingPacketValue() {
        var index = returnedLfsValueIndexes.removeFirst();
        return valuesList.get(index).packetValue();
    }

    public boolean isCleared() {
        return returnedPacketValueIndexes.isEmpty() && returnedLfsValueIndexes.isEmpty();
    }

    public void reset() {
        returnedPacketValueIndexes.clear();
        returnedLfsValueIndexes.clear();
    }

    public static <T, U> TestValuesContainer<T, U> generated(int from, int to, Function<Integer, U> generatorFunction, Function<Integer, T> packetValueGeneratorFunction) {
        if (to - from < 1) {
            throw new IllegalArgumentException("Invalid generator function bounds");
        }
        var valuesList = new ArrayList<TestValuePair<T, U>>();
        for (var i = from; i <= to; i++) {
            valuesList.add(new TestValuePair<>(packetValueGeneratorFunction.apply(i), generatorFunction.apply(i)));
        }
        return new TestValuesContainer<>(valuesList);
    }

    public static <T> TestValuesContainer<Integer, T> generated(int from, int to, Function<Integer, T> generatorFunction) {
        return generated(from, to, generatorFunction, Function.identity());
    }
}
