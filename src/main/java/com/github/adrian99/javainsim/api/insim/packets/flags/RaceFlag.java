/*
 * Copyright (c) 2023, Adrian-99
 * All rights reserved.
 *
 * This source code is licensed under the BSD-style license found in the
 * LICENSE file in the root directory of this source tree.
 */

package com.github.adrian99.javainsim.api.insim.packets.flags;

import com.github.adrian99.javainsim.internal.common.flags.FlagWithCustomValue;

/**
 * Enumeration for race flags.
 */
public enum RaceFlag implements FlagWithCustomValue {
    /**
     * bit 0, value 1: can vote
     */
    CAN_VOTE(0),
    /**
     * bit 1, value 2: can select
     */
    CAN_SELECT(1),
    /**
     * bit 5, value 32: mid race
     */
    MID_RACE(5),
    /**
     * bit 6, value 64: must pit
     */
    MUST_PIT(6),
    /**
     * bit 7, value 128: can reset
     */
    CAN_RESET(7),
    /**
     * bit 8, value 256: force cockpit view
     */
    FCV(8),
    /**
     * bit 9, value 512: cruise
     */
    CRUISE(9),
    /**
     * bit 10, value 1024: show fuel
     */
    SHOW_FUEL(10),
    /**
     * bit 11, value 2048: can refuel
     */
    CAN_REFUEL(11),
    /**
     * bit 12, value 4096: allow mods
     */
    ALLOW_MODS(12),
    /**
     * bit 13, value 8192: unapproved
     */
    UNAPPROVED(13),
    /**
     * bit 14, value 16384: team arrows
     */
    TEAMARROWS(14),
    /**
     * bit 15, value 32768: no flood
     */
    NO_FLOOD(15);

    private final short value;

    RaceFlag(int bit) {
        this.value = (short) (1 << bit);
    }

    @Override
    public int getValue() {
        return value;
    }

    @Override
    public int getValueMask() {
        return value;
    }
}
