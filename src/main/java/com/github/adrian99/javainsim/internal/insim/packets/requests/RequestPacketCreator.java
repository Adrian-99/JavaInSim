/*
 * Copyright (c) 2025, Adrian-99
 * All rights reserved.
 *
 * This source code is licensed under the BSD-style license found in the
 * LICENSE file in the root directory of this source tree.
 */

package com.github.adrian99.javainsim.internal.insim.packets.requests;

import com.github.adrian99.javainsim.internal.insim.packets.base.InstructionPacket;

@FunctionalInterface
public interface RequestPacketCreator<T extends InstructionPacket> {
    T create(short reqI);
}
