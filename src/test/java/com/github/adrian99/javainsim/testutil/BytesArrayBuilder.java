/*
 * Copyright (c) 2025, Adrian-99
 * All rights reserved.
 *
 * This source code is licensed under the BSD-style license found in the
 * LICENSE file in the root directory of this source tree.
 */

package com.github.adrian99.javainsim.testutil;

import java.util.ArrayList;
import java.util.List;

public class BytesArrayBuilder {
    private final List<Integer> bytes = new ArrayList<>();

    public BytesArrayBuilder append(int... values) {
        for (var value : values) {
            bytes.add(value);
        }
        return this;
    }

    public BytesArrayBuilder append(byte... values) {
        for (var value : values) {
            bytes.add((int) value);
        }
        return this;
    }

    public byte[] build() {
        var array = new byte[bytes.size()];
        for (var i = 0; i < bytes.size(); i++) {
            array[i] = bytes.get(i).byteValue();
        }
        return array;
    }
}
