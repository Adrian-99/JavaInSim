/*
 * Copyright (c) 2024, Adrian-99
 * All rights reserved.
 *
 * This source code is licensed under the BSD-style license found in the
 * LICENSE file in the root directory of this source tree.
 */

package com.github.adrian99.javainsim.api.insim.packets;

import com.github.adrian99.javainsim.api.common.flags.Flags;
import com.github.adrian99.javainsim.api.insim.packets.enums.*;
import com.github.adrian99.javainsim.api.insim.packets.structures.objectinfo.*;
import com.github.adrian99.javainsim.testutil.AbstractPacketTest;
import com.github.adrian99.javainsim.testutil.AssertionUtils;
import com.github.adrian99.javainsim.testutil.MockedInSimConnection;
import org.junit.jupiter.api.Test;
import com.github.adrian99.javainsim.api.insim.packets.flags.PmoFlag;

import java.io.IOException;
import java.util.List;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

class AxmPacketTest extends AbstractPacketTest {
    @Test
    void createAxmPacket() {
        testInstructionPacket(
                valuesProvider -> new AxmPacket(
                        valuesProvider.byteValue().nextRandomPacketValue(),
                        PmoAction.ADD_OBJECTS,
                        new Flags<>(PmoFlag.FILE_END, PmoFlag.AVOID_CHECK),
                        List.of(
                                new AutocrossObjectInfo(
                                        valuesProvider.shortValue().nextRandomPacketValue(),
                                        valuesProvider.shortValue().nextRandomPacketValue(),
                                        valuesProvider.byteValue().nextRandomPacketValue(),
                                        false,
                                        ObjectType.CONE_GREEN,
                                        valuesProvider.byteValue().nextRandomPacketValue()
                                ),
                                new ChalkLineInfo(
                                        valuesProvider.shortValue().nextRandomPacketValue(),
                                        valuesProvider.shortValue().nextRandomPacketValue(),
                                        valuesProvider.byteValue().nextRandomPacketValue(),
                                        false,
                                        ChalkLineColour.WHITE,
                                        ObjectType.CHALK_AHEAD,
                                        valuesProvider.byteValue().nextRandomPacketValue()
                                ),
                                new ConcretePillarInfo(
                                        valuesProvider.shortValue().nextRandomPacketValue(),
                                        valuesProvider.shortValue().nextRandomPacketValue(),
                                        valuesProvider.byteValue().nextRandomPacketValue(),
                                        0.5f,
                                        0.75f,
                                        2.0f,
                                        valuesProvider.byteValue().nextRandomPacketValue()
                                ),
                                new ConcreteRampInfo(
                                        valuesProvider.shortValue().nextRandomPacketValue(),
                                        valuesProvider.shortValue().nextRandomPacketValue(),
                                        valuesProvider.byteValue().nextRandomPacketValue(),
                                        8,
                                        16,
                                        0.5f,
                                        valuesProvider.byteValue().nextRandomPacketValue()
                                ),
                                new ConcreteRampWallInfo(
                                        valuesProvider.shortValue().nextRandomPacketValue(),
                                        valuesProvider.shortValue().nextRandomPacketValue(),
                                        valuesProvider.byteValue().nextRandomPacketValue(),
                                        ConcreteObjectColour.BLUE,
                                        2,
                                        1.0f,
                                        valuesProvider.byteValue().nextRandomPacketValue()
                                ),
                                new ConcreteShortSlabWallInfo(
                                        valuesProvider.shortValue().nextRandomPacketValue(),
                                        valuesProvider.shortValue().nextRandomPacketValue(),
                                        valuesProvider.byteValue().nextRandomPacketValue(),
                                        ConcreteObjectColour.RED,
                                        0.75f,
                                        57,
                                        valuesProvider.byteValue().nextRandomPacketValue()
                                ),
                                new ConcreteSlabInfo(
                                        valuesProvider.shortValue().nextRandomPacketValue(),
                                        valuesProvider.shortValue().nextRandomPacketValue(),
                                        valuesProvider.byteValue().nextRandomPacketValue(),
                                        4,
                                        20,
                                        95,
                                        valuesProvider.byteValue().nextRandomPacketValue()
                                ),
                                new ConcreteSlabWallInfo(
                                        valuesProvider.shortValue().nextRandomPacketValue(),
                                        valuesProvider.shortValue().nextRandomPacketValue(),
                                        valuesProvider.byteValue().nextRandomPacketValue(),
                                        ConcreteObjectColour.GREY,
                                        -3,
                                        -5,
                                        valuesProvider.byteValue().nextRandomPacketValue()
                                ),
                                new ConcreteWallInfo(
                                        valuesProvider.shortValue().nextRandomPacketValue(),
                                        valuesProvider.shortValue().nextRandomPacketValue(),
                                        valuesProvider.byteValue().nextRandomPacketValue(),
                                        ConcreteObjectColour.YELLOW,
                                        8,
                                        3.75f,
                                        valuesProvider.byteValue().nextRandomPacketValue()
                                ),
                                new ConcreteWedgeInfo(
                                        valuesProvider.shortValue().nextRandomPacketValue(),
                                        valuesProvider.shortValue().nextRandomPacketValue(),
                                        valuesProvider.byteValue().nextRandomPacketValue(),
                                        ConcreteObjectColour.RED,
                                        16,
                                        22.5f,
                                        valuesProvider.byteValue().nextRandomPacketValue()
                                ),
                                new InSimCheckpointInfo(
                                        valuesProvider.shortValue().nextRandomPacketValue(),
                                        valuesProvider.shortValue().nextRandomPacketValue(),
                                        valuesProvider.byteValue().nextRandomPacketValue(),
                                        true,
                                        InSimCheckpointType.CHECKPOINT_3,
                                        6,
                                        valuesProvider.byteValue().nextRandomPacketValue()
                                ),
                                new InSimCircleInfo(
                                        valuesProvider.shortValue().nextRandomPacketValue(),
                                        valuesProvider.shortValue().nextRandomPacketValue(),
                                        valuesProvider.byteValue().nextRandomPacketValue(),
                                        true,
                                        34,
                                        valuesProvider.byteValue().nextRandomPacketValue()
                                ),
                                new RestrictedAreaInfo(
                                        valuesProvider.shortValue().nextRandomPacketValue(),
                                        valuesProvider.shortValue().nextRandomPacketValue(),
                                        valuesProvider.byteValue().nextRandomPacketValue(),
                                        false,
                                        MarshallType.POINTING_LEFT,
                                        28,
                                        valuesProvider.byteValue().nextRandomPacketValue()
                                ),
                                new RouteCheckerInfo(
                                        valuesProvider.shortValue().nextRandomPacketValue(),
                                        valuesProvider.shortValue().nextRandomPacketValue(),
                                        valuesProvider.byteValue().nextRandomPacketValue(),
                                        true,
                                        12,
                                        9
                                ),
                                new SpecialControlObjectInfo(
                                        valuesProvider.shortValue().nextRandomPacketValue(),
                                        valuesProvider.shortValue().nextRandomPacketValue(),
                                        valuesProvider.byteValue().nextRandomPacketValue(),
                                        true,
                                        SpecialControlObjectType.FINISH_LINE,
                                        6,
                                        valuesProvider.byteValue().nextRandomPacketValue()
                                ),
                                new SpecialControlObjectInfo(
                                        valuesProvider.shortValue().nextRandomPacketValue(),
                                        valuesProvider.shortValue().nextRandomPacketValue(),
                                        valuesProvider.byteValue().nextRandomPacketValue(),
                                        false,
                                        SpecialControlObjectType.START_POSITION,
                                        16,
                                        valuesProvider.byteValue().nextRandomPacketValue()
                                ),
                                new StartLightsInfo(
                                        valuesProvider.shortValue().nextRandomPacketValue(),
                                        valuesProvider.shortValue().nextRandomPacketValue(),
                                        valuesProvider.byteValue().nextRandomPacketValue(),
                                        false,
                                        3,
                                        ObjectType.START_LIGHTS1,
                                        valuesProvider.byteValue().nextRandomPacketValue()
                                ),
                                new StartObjectInfo(
                                        valuesProvider.shortValue().nextRandomPacketValue(),
                                        valuesProvider.shortValue().nextRandomPacketValue(),
                                        valuesProvider.byteValue().nextRandomPacketValue(),
                                        false,
                                        2,
                                        ObjectType.PIT_START_POINT,
                                        valuesProvider.byteValue().nextRandomPacketValue()
                                ),
                                new TyreObjectInfo(
                                        valuesProvider.shortValue().nextRandomPacketValue(),
                                        valuesProvider.shortValue().nextRandomPacketValue(),
                                        valuesProvider.byteValue().nextRandomPacketValue(),
                                        true,
                                        TyreObjectColour.BLUE,
                                        ObjectType.TYRE_SINGLE_BIG,
                                        valuesProvider.byteValue().nextRandomPacketValue()
                                )
                        )
                ),
                (builder, valuesProvider) ->
                        builder.append(40, 54, 0, 19)
                                .append(valuesProvider.byteValue().correspondingLfsValue())
                                .append(1, 9, 0)
                                .append(valuesProvider.shortValue().correspondingLfsValue())
                                .append(valuesProvider.shortValue().correspondingLfsValue())
                                .append(valuesProvider.byteValue().correspondingLfsValue())
                                .append(0, 25)
                                .append(valuesProvider.byteValue().correspondingLfsValue())
                                .append(valuesProvider.shortValue().correspondingLfsValue())
                                .append(valuesProvider.shortValue().correspondingLfsValue())
                                .append(valuesProvider.byteValue().correspondingLfsValue())
                                .append(0, 6)
                                .append(valuesProvider.byteValue().correspondingLfsValue())
                                .append(valuesProvider.shortValue().correspondingLfsValue())
                                .append(valuesProvider.shortValue().correspondingLfsValue())
                                .append(valuesProvider.byteValue().correspondingLfsValue())
                                .append(121, -81)
                                .append(valuesProvider.byteValue().correspondingLfsValue())
                                .append(valuesProvider.shortValue().correspondingLfsValue())
                                .append(valuesProvider.shortValue().correspondingLfsValue())
                                .append(valuesProvider.byteValue().correspondingLfsValue())
                                .append(30, -83)
                                .append(valuesProvider.byteValue().correspondingLfsValue())
                                .append(valuesProvider.shortValue().correspondingLfsValue())
                                .append(valuesProvider.shortValue().correspondingLfsValue())
                                .append(valuesProvider.byteValue().correspondingLfsValue())
                                .append(50, -79)
                                .append(valuesProvider.byteValue().correspondingLfsValue())
                                .append(valuesProvider.shortValue().correspondingLfsValue())
                                .append(valuesProvider.shortValue().correspondingLfsValue())
                                .append(valuesProvider.byteValue().correspondingLfsValue())
                                .append(-103, -78)
                                .append(valuesProvider.byteValue().correspondingLfsValue())
                                .append(valuesProvider.shortValue().correspondingLfsValue())
                                .append(valuesProvider.shortValue().correspondingLfsValue())
                                .append(valuesProvider.byteValue().correspondingLfsValue())
                                .append(-3, -84)
                                .append(valuesProvider.byteValue().correspondingLfsValue())
                                .append(valuesProvider.shortValue().correspondingLfsValue())
                                .append(valuesProvider.shortValue().correspondingLfsValue())
                                .append(valuesProvider.byteValue().correspondingLfsValue())
                                .append(0, -80)
                                .append(valuesProvider.byteValue().correspondingLfsValue())
                                .append(valuesProvider.shortValue().correspondingLfsValue())
                                .append(valuesProvider.shortValue().correspondingLfsValue())
                                .append(valuesProvider.byteValue().correspondingLfsValue())
                                .append(-21, -82)
                                .append(valuesProvider.byteValue().correspondingLfsValue())
                                .append(valuesProvider.shortValue().correspondingLfsValue())
                                .append(valuesProvider.shortValue().correspondingLfsValue())
                                .append(valuesProvider.byteValue().correspondingLfsValue())
                                .append(61, -77)
                                .append(valuesProvider.byteValue().correspondingLfsValue())
                                .append(valuesProvider.shortValue().correspondingLfsValue())
                                .append(valuesProvider.shortValue().correspondingLfsValue())
                                .append(valuesProvider.byteValue().correspondingLfsValue())
                                .append(-113, -4)
                                .append(valuesProvider.byteValue().correspondingLfsValue())
                                .append(valuesProvider.shortValue().correspondingLfsValue())
                                .append(valuesProvider.shortValue().correspondingLfsValue())
                                .append(valuesProvider.byteValue().correspondingLfsValue())
                                .append(-60, -3)
                                .append(valuesProvider.byteValue().correspondingLfsValue())
                                .append(valuesProvider.shortValue().correspondingLfsValue())
                                .append(valuesProvider.shortValue().correspondingLfsValue())
                                .append(valuesProvider.byteValue().correspondingLfsValue())
                                .append(58, -2)
                                .append(valuesProvider.byteValue().correspondingLfsValue())
                                .append(valuesProvider.shortValue().correspondingLfsValue())
                                .append(valuesProvider.shortValue().correspondingLfsValue())
                                .append(valuesProvider.byteValue().correspondingLfsValue())
                                .append(-104, -1, 8)
                                .append(valuesProvider.shortValue().correspondingLfsValue())
                                .append(valuesProvider.shortValue().correspondingLfsValue())
                                .append(valuesProvider.byteValue().correspondingLfsValue())
                                .append(-116, 0)
                                .append(valuesProvider.byteValue().correspondingLfsValue())
                                .append(valuesProvider.shortValue().correspondingLfsValue())
                                .append(valuesProvider.shortValue().correspondingLfsValue())
                                .append(valuesProvider.byteValue().correspondingLfsValue())
                                .append(0, 0)
                                .append(valuesProvider.byteValue().correspondingLfsValue())
                                .append(valuesProvider.shortValue().correspondingLfsValue())
                                .append(valuesProvider.shortValue().correspondingLfsValue())
                                .append(valuesProvider.byteValue().correspondingLfsValue())
                                .append(3, -107)
                                .append(valuesProvider.byteValue().correspondingLfsValue())
                                .append(valuesProvider.shortValue().correspondingLfsValue())
                                .append(valuesProvider.shortValue().correspondingLfsValue())
                                .append(valuesProvider.byteValue().correspondingLfsValue())
                                .append(1, -71)
                                .append(valuesProvider.byteValue().correspondingLfsValue())
                                .append(valuesProvider.shortValue().correspondingLfsValue())
                                .append(valuesProvider.shortValue().correspondingLfsValue())
                                .append(valuesProvider.byteValue().correspondingLfsValue())
                                .append(-125, 52)
                                .append(valuesProvider.byteValue().correspondingLfsValue())
        );
    }

    @Test
    void createAxmPacket_withGetZAction() {
        testInstructionPacket(
                valuesProvider -> {
                    var reqI = valuesProvider.byteValue().nextRandomPacketValue();
                    return new AxmPacket(
                            List.of(
                                    new PositionObjectInfo(
                                            valuesProvider.shortValue().nextRandomPacketValue(),
                                            valuesProvider.shortValue().nextRandomPacketValue(),
                                            valuesProvider.byteValue().nextRandomPacketValue()
                                    ),
                                    new PositionObjectInfo(
                                            valuesProvider.shortValue().nextRandomPacketValue(),
                                            valuesProvider.shortValue().nextRandomPacketValue(),
                                            valuesProvider.byteValue().nextRandomPacketValue()
                                    )
                            ),
                            reqI
                    );
                },
                (builder, valuesProvider) ->
                        builder.append(6, 54)
                                .append(valuesProvider.byteValue().correspondingLfsValue())
                                .append(2, 0, 8, 0, 0)
                                .append(valuesProvider.shortValue().correspondingLfsValue())
                                .append(valuesProvider.shortValue().correspondingLfsValue())
                                .append(valuesProvider.byteValue().correspondingLfsValue())
                                .append(-128, 0, 0)
                                .append(valuesProvider.shortValue().correspondingLfsValue())
                                .append(valuesProvider.shortValue().correspondingLfsValue())
                                .append(valuesProvider.byteValue().correspondingLfsValue())
                                .append(-128, 0, 0)
        );
    }

    @Test
    @SuppressWarnings("java:S5961")
    void readAxmPacket() {
        testInfoPacket(
                AxmPacket.class,
                PacketType.AXM,
                (builder, valuesProvider) ->
                        builder.append(20)
                                .append(valuesProvider.byteValue().nextRandomLfsValue())
                                .append(4, 1, 0)
                                .append(valuesProvider.shortValue().nextRandomLfsValue())
                                .append(valuesProvider.shortValue().nextRandomLfsValue())
                                .append(valuesProvider.byteValue().nextRandomLfsValue())
                                .append(-128, 40)
                                .append(valuesProvider.byteValue().nextRandomLfsValue())
                                .append(valuesProvider.shortValue().nextRandomLfsValue())
                                .append(valuesProvider.shortValue().nextRandomLfsValue())
                                .append(valuesProvider.byteValue().nextRandomLfsValue())
                                .append(3, 5)
                                .append(valuesProvider.byteValue().nextRandomLfsValue())
                                .append(valuesProvider.shortValue().nextRandomLfsValue())
                                .append(valuesProvider.shortValue().nextRandomLfsValue())
                                .append(valuesProvider.byteValue().nextRandomLfsValue())
                                .append(105, -81)
                                .append(valuesProvider.byteValue().nextRandomLfsValue())
                                .append(valuesProvider.shortValue().nextRandomLfsValue())
                                .append(valuesProvider.shortValue().nextRandomLfsValue())
                                .append(valuesProvider.byteValue().nextRandomLfsValue())
                                .append(40, -83)
                                .append(valuesProvider.byteValue().nextRandomLfsValue())
                                .append(valuesProvider.shortValue().nextRandomLfsValue())
                                .append(valuesProvider.shortValue().nextRandomLfsValue())
                                .append(valuesProvider.byteValue().nextRandomLfsValue())
                                .append(-18, -79)
                                .append(valuesProvider.byteValue().nextRandomLfsValue())
                                .append(valuesProvider.shortValue().nextRandomLfsValue())
                                .append(valuesProvider.shortValue().nextRandomLfsValue())
                                .append(valuesProvider.byteValue().nextRandomLfsValue())
                                .append(113, -78)
                                .append(valuesProvider.byteValue().nextRandomLfsValue())
                                .append(valuesProvider.shortValue().nextRandomLfsValue())
                                .append(valuesProvider.shortValue().nextRandomLfsValue())
                                .append(valuesProvider.byteValue().nextRandomLfsValue())
                                .append(77, -84)
                                .append(valuesProvider.byteValue().nextRandomLfsValue())
                                .append(valuesProvider.shortValue().nextRandomLfsValue())
                                .append(valuesProvider.shortValue().nextRandomLfsValue())
                                .append(valuesProvider.byteValue().nextRandomLfsValue())
                                .append(-8, -80)
                                .append(valuesProvider.byteValue().nextRandomLfsValue())
                                .append(valuesProvider.shortValue().nextRandomLfsValue())
                                .append(valuesProvider.shortValue().nextRandomLfsValue())
                                .append(valuesProvider.byteValue().nextRandomLfsValue())
                                .append(-109, -82)
                                .append(valuesProvider.byteValue().nextRandomLfsValue())
                                .append(valuesProvider.shortValue().nextRandomLfsValue())
                                .append(valuesProvider.shortValue().nextRandomLfsValue())
                                .append(valuesProvider.byteValue().nextRandomLfsValue())
                                .append(22, -77)
                                .append(valuesProvider.byteValue().nextRandomLfsValue())
                                .append(valuesProvider.shortValue().nextRandomLfsValue())
                                .append(valuesProvider.shortValue().nextRandomLfsValue())
                                .append(valuesProvider.byteValue().nextRandomLfsValue())
                                .append(-59, -4)
                                .append(valuesProvider.byteValue().nextRandomLfsValue())
                                .append(valuesProvider.shortValue().nextRandomLfsValue())
                                .append(valuesProvider.shortValue().nextRandomLfsValue())
                                .append(valuesProvider.byteValue().nextRandomLfsValue())
                                .append(48, -3)
                                .append(valuesProvider.byteValue().nextRandomLfsValue())
                                .append(valuesProvider.shortValue().nextRandomLfsValue())
                                .append(valuesProvider.shortValue().nextRandomLfsValue())
                                .append(valuesProvider.byteValue().nextRandomLfsValue())
                                .append(33, -2)
                                .append(valuesProvider.byteValue().nextRandomLfsValue())
                                .append(valuesProvider.shortValue().nextRandomLfsValue())
                                .append(valuesProvider.shortValue().nextRandomLfsValue())
                                .append(valuesProvider.byteValue().nextRandomLfsValue())
                                .append(-44, -1, 2)
                                .append(valuesProvider.shortValue().nextRandomLfsValue())
                                .append(valuesProvider.shortValue().nextRandomLfsValue())
                                .append(valuesProvider.byteValue().nextRandomLfsValue())
                                .append(-102, 0)
                                .append(valuesProvider.byteValue().nextRandomLfsValue())
                                .append(valuesProvider.shortValue().nextRandomLfsValue())
                                .append(valuesProvider.shortValue().nextRandomLfsValue())
                                .append(valuesProvider.byteValue().nextRandomLfsValue())
                                .append(0, 0)
                                .append(valuesProvider.byteValue().nextRandomLfsValue())
                                .append(valuesProvider.shortValue().nextRandomLfsValue())
                                .append(valuesProvider.shortValue().nextRandomLfsValue())
                                .append(valuesProvider.byteValue().nextRandomLfsValue())
                                .append(15, -107)
                                .append(valuesProvider.byteValue().nextRandomLfsValue())
                                .append(valuesProvider.shortValue().nextRandomLfsValue())
                                .append(valuesProvider.shortValue().nextRandomLfsValue())
                                .append(valuesProvider.byteValue().nextRandomLfsValue())
                                .append(-117, -72)
                                .append(valuesProvider.byteValue().nextRandomLfsValue())
                                .append(valuesProvider.shortValue().nextRandomLfsValue())
                                .append(valuesProvider.shortValue().nextRandomLfsValue())
                                .append(valuesProvider.byteValue().nextRandomLfsValue())
                                .append(4, 50)
                                .append(valuesProvider.byteValue().nextRandomLfsValue())
                                .append(valuesProvider.shortValue().nextRandomLfsValue())
                                .append(valuesProvider.shortValue().nextRandomLfsValue())
                                .append(valuesProvider.byteValue().nextRandomLfsValue())
                                .append(95, -54)
                                .append(valuesProvider.byteValue().nextRandomLfsValue()),
        (packet, valuesProvider) -> {
                    assertEquals(20, packet.getNumO());
                    assertEquals(valuesProvider.byteValue().correspondingPacketValue(), packet.getUcid());
                    assertEquals(PmoAction.TINY_AXM, packet.getPmoAction());
                    AssertionUtils.assertFlagsEqual(PmoFlag.class, Set.of(PmoFlag.FILE_END), packet.getPmoFlags());

                    assertInstanceOf(AutocrossObjectInfo.class, packet.getInfo().get(0));
                    var object1 = (AutocrossObjectInfo) packet.getInfo().get(0);
                    assertEquals(valuesProvider.shortValue().correspondingPacketValue(), object1.getX());
                    assertEquals(valuesProvider.shortValue().correspondingPacketValue(), object1.getY());
                    assertEquals(valuesProvider.byteValue().correspondingPacketValue(), object1.getZByte());
                    assertTrue(object1.isFloating());
                    assertEquals(ObjectType.CONE_PTR_RED, object1.getIndex());
                    assertEquals(valuesProvider.byteValue().correspondingPacketValue(), object1.getHeading());

                    assertInstanceOf(ChalkLineInfo.class, packet.getInfo().get(1));
                    var object2 = (ChalkLineInfo) packet.getInfo().get(1);
                    assertEquals(valuesProvider.shortValue().correspondingPacketValue(), object2.getX());
                    assertEquals(valuesProvider.shortValue().correspondingPacketValue(), object2.getY());
                    assertEquals(valuesProvider.byteValue().correspondingPacketValue(), object2.getZByte());
                    assertFalse(object2.isFloating());
                    assertEquals(ChalkLineColour.YELLOW, object2.getColour());
                    assertEquals(ObjectType.CHALK_LINE2, object2.getIndex());
                    assertEquals(valuesProvider.byteValue().correspondingPacketValue(), object2.getHeading());

                    assertInstanceOf(ConcretePillarInfo.class, packet.getInfo().get(2));
                    var object3 = (ConcretePillarInfo) packet.getInfo().get(2);
                    assertEquals(valuesProvider.shortValue().correspondingPacketValue(), object3.getX());
                    assertEquals(valuesProvider.shortValue().correspondingPacketValue(), object3.getY());
                    assertEquals(valuesProvider.byteValue().correspondingPacketValue(), object3.getZByte());
                    assertTrue(object3.isFloating());
                    assertEquals(0.5f, object3.getSizeX());
                    assertEquals(0.75f, object3.getSizeY());
                    assertEquals(1.75f, object3.getHeight());
                    assertEquals(ObjectType.CONCRETE_PILLAR, object3.getIndex());
                    assertEquals(valuesProvider.byteValue().correspondingPacketValue(), object3.getHeading());

                    assertInstanceOf(ConcreteRampInfo.class, packet.getInfo().get(3));
                    var object4 = (ConcreteRampInfo) packet.getInfo().get(3);
                    assertEquals(valuesProvider.shortValue().correspondingPacketValue(), object4.getX());
                    assertEquals(valuesProvider.shortValue().correspondingPacketValue(), object4.getY());
                    assertEquals(valuesProvider.byteValue().correspondingPacketValue(), object4.getZByte());
                    assertTrue(object4.isFloating());
                    assertEquals(2, object4.getWidth());
                    assertEquals(8, object4.getLength());
                    assertEquals(0.75f, object4.getHeight());
                    assertEquals(ObjectType.CONCRETE_RAMP, object4.getIndex());
                    assertEquals(valuesProvider.byteValue().correspondingPacketValue(), object4.getHeading());

                    assertInstanceOf(ConcreteRampWallInfo.class, packet.getInfo().get(4));
                    var object5 = (ConcreteRampWallInfo) packet.getInfo().get(4);
                    assertEquals(valuesProvider.shortValue().correspondingPacketValue(), object5.getX());
                    assertEquals(valuesProvider.shortValue().correspondingPacketValue(), object5.getY());
                    assertEquals(valuesProvider.byteValue().correspondingPacketValue(), object5.getZByte());
                    assertTrue(object5.isFloating());
                    assertEquals(ConcreteObjectColour.BLUE, object5.getColour());
                    assertEquals(16, object5.getLength());
                    assertEquals(3.75f, object5.getHeight());
                    assertEquals(ObjectType.CONCRETE_RAMP_WALL, object5.getIndex());
                    assertEquals(valuesProvider.byteValue().correspondingPacketValue(), object5.getHeading());

                    assertInstanceOf(ConcreteShortSlabWallInfo.class, packet.getInfo().get(5));
                    var object6 = (ConcreteShortSlabWallInfo) packet.getInfo().get(5);
                    assertEquals(valuesProvider.shortValue().correspondingPacketValue(), object6.getX());
                    assertEquals(valuesProvider.shortValue().correspondingPacketValue(), object6.getY());
                    assertEquals(valuesProvider.byteValue().correspondingPacketValue(), object6.getZByte());
                    assertTrue(object6.isFloating());
                    assertEquals(ConcreteObjectColour.RED, object6.getColour());
                    assertEquals(0.25f, object6.getSizeY());
                    assertEquals(42, object6.getPitch());
                    assertEquals(ObjectType.CONCRETE_SHORT_SLAB_WALL, object6.getIndex());
                    assertEquals(valuesProvider.byteValue().correspondingPacketValue(), object6.getHeading());

                    assertInstanceOf(ConcreteSlabInfo.class, packet.getInfo().get(6));
                    var object7 = (ConcreteSlabInfo) packet.getInfo().get(6);
                    assertEquals(valuesProvider.shortValue().correspondingPacketValue(), object7.getX());
                    assertEquals(valuesProvider.shortValue().correspondingPacketValue(), object7.getY());
                    assertEquals(valuesProvider.byteValue().correspondingPacketValue(), object7.getZByte());
                    assertTrue(object7.isFloating());
                    assertEquals(4, object7.getWidth());
                    assertEquals(16, object7.getLength());
                    assertEquals(24, object7.getPitch());
                    assertEquals(ObjectType.CONCRETE_SLAB, object7.getIndex());
                    assertEquals(valuesProvider.byteValue().correspondingPacketValue(), object7.getHeading());

                    assertInstanceOf(ConcreteSlabWallInfo.class, packet.getInfo().get(7));
                    var object8 = (ConcreteSlabWallInfo) packet.getInfo().get(7);
                    assertEquals(valuesProvider.shortValue().correspondingPacketValue(), object8.getX());
                    assertEquals(valuesProvider.shortValue().correspondingPacketValue(), object8.getY());
                    assertEquals(valuesProvider.byteValue().correspondingPacketValue(), object8.getZByte());
                    assertTrue(object8.isFloating());
                    assertEquals(ConcreteObjectColour.GREY, object8.getColour());
                    assertEquals(8, object8.getLength());
                    assertEquals(90, object8.getPitch());
                    assertEquals(ObjectType.CONCRETE_SLAB_WALL, object8.getIndex());
                    assertEquals(valuesProvider.byteValue().correspondingPacketValue(), object8.getHeading());

                    assertInstanceOf(ConcreteWallInfo.class, packet.getInfo().get(8));
                    var object9 = (ConcreteWallInfo) packet.getInfo().get(8);
                    assertEquals(valuesProvider.shortValue().correspondingPacketValue(), object9.getX());
                    assertEquals(valuesProvider.shortValue().correspondingPacketValue(), object9.getY());
                    assertEquals(valuesProvider.byteValue().correspondingPacketValue(), object9.getZByte());
                    assertTrue(object9.isFloating());
                    assertEquals(ConcreteObjectColour.YELLOW, object9.getColour());
                    assertEquals(2, object9.getLength());
                    assertEquals(2.5f, object9.getHeight());
                    assertEquals(ObjectType.CONCRETE_WALL, object9.getIndex());
                    assertEquals(valuesProvider.byteValue().correspondingPacketValue(), object9.getHeading());

                    assertInstanceOf(ConcreteWedgeInfo.class, packet.getInfo().get(9));
                    var object10 = (ConcreteWedgeInfo) packet.getInfo().get(9);
                    assertEquals(valuesProvider.shortValue().correspondingPacketValue(), object10.getX());
                    assertEquals(valuesProvider.shortValue().correspondingPacketValue(), object10.getY());
                    assertEquals(valuesProvider.byteValue().correspondingPacketValue(), object10.getZByte());
                    assertTrue(object10.isFloating());
                    assertEquals(ConcreteObjectColour.BLUE, object10.getColour());
                    assertEquals(4, object10.getLength());
                    assertEquals(11.25f, object10.getAngle());
                    assertEquals(ObjectType.CONCRETE_WEDGE, object10.getIndex());
                    assertEquals(valuesProvider.byteValue().correspondingPacketValue(), object10.getHeading());

                    assertInstanceOf(InSimCheckpointInfo.class, packet.getInfo().get(10));
                    var object11 = (InSimCheckpointInfo) packet.getInfo().get(10);
                    assertEquals(valuesProvider.shortValue().correspondingPacketValue(), object11.getX());
                    assertEquals(valuesProvider.shortValue().correspondingPacketValue(), object11.getY());
                    assertEquals(valuesProvider.byteValue().correspondingPacketValue(), object11.getZByte());
                    assertTrue(object11.isFloating());
                    assertEquals(InSimCheckpointType.CHECKPOINT_1, object11.getCheckpointIndex());
                    assertEquals(34, object11.getWidth());
                    assertEquals(ObjectType.MARSH_IS_CP, object11.getIndex());
                    assertEquals(valuesProvider.byteValue().correspondingPacketValue(), object11.getHeading());

                    assertInstanceOf(InSimCircleInfo.class, packet.getInfo().get(11));
                    var object12 = (InSimCircleInfo) packet.getInfo().get(11);
                    assertEquals(valuesProvider.shortValue().correspondingPacketValue(), object12.getX());
                    assertEquals(valuesProvider.shortValue().correspondingPacketValue(), object12.getY());
                    assertEquals(valuesProvider.byteValue().correspondingPacketValue(), object12.getZByte());
                    assertFalse(object12.isFloating());
                    assertEquals(24, object12.getDiameter());
                    assertEquals(ObjectType.MARSH_IS_AREA, object12.getIndex());
                    assertEquals(valuesProvider.byteValue().correspondingPacketValue(), object12.getCircleIndex());

                    assertInstanceOf(RestrictedAreaInfo.class, packet.getInfo().get(12));
                    var object13 = (RestrictedAreaInfo) packet.getInfo().get(12);
                    assertEquals(valuesProvider.shortValue().correspondingPacketValue(), object13.getX());
                    assertEquals(valuesProvider.shortValue().correspondingPacketValue(), object13.getY());
                    assertEquals(valuesProvider.byteValue().correspondingPacketValue(), object13.getZByte());
                    assertFalse(object13.isFloating());
                    assertEquals(MarshallType.STANDING, object13.getMarshallType());
                    assertEquals(16, object13.getDiameter());
                    assertEquals(ObjectType.MARSH_MARSHAL, object13.getIndex());
                    assertEquals(valuesProvider.byteValue().correspondingPacketValue(), object13.getHeading());

                    assertInstanceOf(RouteCheckerInfo.class, packet.getInfo().get(13));
                    var object14 = (RouteCheckerInfo) packet.getInfo().get(13);
                    assertEquals(valuesProvider.shortValue().correspondingPacketValue(), object14.getX());
                    assertEquals(valuesProvider.shortValue().correspondingPacketValue(), object14.getY());
                    assertEquals(valuesProvider.byteValue().correspondingPacketValue(), object14.getZByte());
                    assertTrue(object14.isFloating());
                    assertEquals(42, object14.getDiameter());
                    assertEquals(ObjectType.MARSH_ROUTE, object14.getIndex());
                    assertEquals(3, object14.getRouteIndex());

                    assertInstanceOf(SpecialControlObjectInfo.class, packet.getInfo().get(14));
                    var object15 = (SpecialControlObjectInfo) packet.getInfo().get(14);
                    assertEquals(valuesProvider.shortValue().correspondingPacketValue(), object15.getX());
                    assertEquals(valuesProvider.shortValue().correspondingPacketValue(), object15.getY());
                    assertEquals(valuesProvider.byteValue().correspondingPacketValue(), object15.getZByte());
                    assertTrue(object15.isFloating());
                    assertEquals(SpecialControlObjectType.CHECKPOINT_2, object15.getType());
                    assertEquals(12, object15.getWidth());
                    assertEquals(ObjectType.NULL, object15.getIndex());
                    assertEquals(valuesProvider.byteValue().correspondingPacketValue(), object15.getHeading());

                    assertInstanceOf(SpecialControlObjectInfo.class, packet.getInfo().get(15));
                    var object16 = (SpecialControlObjectInfo) packet.getInfo().get(15);
                    assertEquals(valuesProvider.shortValue().correspondingPacketValue(), object16.getX());
                    assertEquals(valuesProvider.shortValue().correspondingPacketValue(), object16.getY());
                    assertEquals(valuesProvider.byteValue().correspondingPacketValue(), object16.getZByte());
                    assertFalse(object16.isFloating());
                    assertEquals(SpecialControlObjectType.START_POSITION, object16.getType());
                    assertEquals(0, object16.getWidth());
                    assertEquals(ObjectType.NULL, object16.getIndex());
                    assertEquals(valuesProvider.byteValue().correspondingPacketValue(), object16.getHeading());

                    assertInstanceOf(StartLightsInfo.class, packet.getInfo().get(16));
                    var object17 = (StartLightsInfo) packet.getInfo().get(16);
                    assertEquals(valuesProvider.shortValue().correspondingPacketValue(), object17.getX());
                    assertEquals(valuesProvider.shortValue().correspondingPacketValue(), object17.getY());
                    assertEquals(valuesProvider.byteValue().correspondingPacketValue(), object17.getZByte());
                    assertFalse(object17.isFloating());
                    assertEquals(15, object17.getIdentifier());
                    assertEquals(ObjectType.START_LIGHTS1, object17.getIndex());
                    assertEquals(valuesProvider.byteValue().correspondingPacketValue(), object17.getHeading());

                    assertInstanceOf(StartObjectInfo.class, packet.getInfo().get(17));
                    var object18 = (StartObjectInfo) packet.getInfo().get(17);
                    assertEquals(valuesProvider.shortValue().correspondingPacketValue(), object18.getX());
                    assertEquals(valuesProvider.shortValue().correspondingPacketValue(), object18.getY());
                    assertEquals(valuesProvider.byteValue().correspondingPacketValue(), object18.getZByte());
                    assertTrue(object18.isFloating());
                    assertEquals(12, object18.getPositionIndex());
                    assertEquals(ObjectType.START_POSITION, object18.getIndex());
                    assertEquals(valuesProvider.byteValue().correspondingPacketValue(), object18.getHeading());

                    assertInstanceOf(TyreObjectInfo.class, packet.getInfo().get(18));
                    var object19 = (TyreObjectInfo) packet.getInfo().get(18);
                    assertEquals(valuesProvider.shortValue().correspondingPacketValue(), object19.getX());
                    assertEquals(valuesProvider.shortValue().correspondingPacketValue(), object19.getY());
                    assertEquals(valuesProvider.byteValue().correspondingPacketValue(), object19.getZByte());
                    assertFalse(object19.isFloating());
                    assertEquals(TyreObjectColour.GREEN, object19.getColour());
                    assertEquals(ObjectType.TYRE_STACK3, object19.getIndex());
                    assertEquals(valuesProvider.byteValue().correspondingPacketValue(), object19.getHeading());

                    assertInstanceOf(UnknownObjectInfo.class, packet.getInfo().get(19));
                    var object20 = (UnknownObjectInfo) packet.getInfo().get(19);
                    assertEquals(valuesProvider.shortValue().correspondingPacketValue(), object20.getX());
                    assertEquals(valuesProvider.shortValue().correspondingPacketValue(), object20.getY());
                    assertEquals(valuesProvider.byteValue().correspondingPacketValue(), object20.getZByte());
                    assertFalse(object20.isFloating());
                    assertEquals(95, object20.getFlags());
                    assertEquals(ObjectType.NULL, object20.getIndex());
                    assertEquals(valuesProvider.byteValue().correspondingPacketValue(), object20.getHeading());
                }
        );
    }

    @Test
    void readAxmPacket_withAxmPositionAction() {
        testInfoPacket(
                AxmPacket.class,
                PacketType.AXM,
                (builder, valuesProvider) ->
                        builder.append(1)
                                .append(valuesProvider.byteValue().nextRandomLfsValue())
                                .append(7, 0, 0)
                                .append(valuesProvider.shortValue().nextRandomLfsValue())
                                .append(valuesProvider.shortValue().nextRandomLfsValue())
                                .append(valuesProvider.byteValue().nextRandomLfsValue())
                                .append(0, 0)
                                .append(valuesProvider.byteValue().nextRandomLfsValue()),
                (packet, valuesProvider) -> {
                    assertEquals(1, packet.getNumO());
                    assertEquals(valuesProvider.byteValue().correspondingPacketValue(), packet.getUcid());
                    assertEquals(PmoAction.POSITION, packet.getPmoAction());
                    AssertionUtils.assertFlagsEqual(PmoFlag.class, Set.of(), packet.getPmoFlags());

                    assertInstanceOf(UnknownObjectInfo.class, packet.getInfo().get(0));
                    var object1 = (UnknownObjectInfo) packet.getInfo().get(0);
                    assertEquals(valuesProvider.shortValue().correspondingPacketValue(), object1.getX());
                    assertEquals(valuesProvider.shortValue().correspondingPacketValue(), object1.getY());
                    assertEquals(valuesProvider.byteValue().correspondingPacketValue(), object1.getZByte());
                    assertFalse(object1.isFloating());
                    assertEquals(0, object1.getFlags());
                    assertEquals(ObjectType.NULL, object1.getIndex());
                    assertEquals(valuesProvider.byteValue().correspondingPacketValue(), object1.getHeading());
                }
        );
    }

    @Test
    void requestAxmPacketForAllLayoutObjects() throws IOException {
        var inSimConnectionMock = new MockedInSimConnection();

        AxmPacket.request(inSimConnectionMock)
                .forAllLayoutObjects()
                .listen((connection, packet) -> {});

        var expectedRequestPacketBytes = new byte[] { 1, 3, 0, 25 };
        AssertionUtils.assertRequestPacketBytesEqual(expectedRequestPacketBytes, inSimConnectionMock.assertAndPopSentPacketBytes());
    }

    @Test
    void requestAxmPacketForConnectionLayoutEditorSelection() throws IOException {
        var inSimConnectionMock = new MockedInSimConnection();

        AxmPacket.request(inSimConnectionMock)
                .forConnectionLayoutEditorSelection(36)
                .listen((connection, packet) -> {});

        var expectedRequestPacketBytes = new byte[] { 2, 61, 0, 1, 36, 0, 0, 0 };
        AssertionUtils.assertRequestPacketBytesEqual(expectedRequestPacketBytes, inSimConnectionMock.assertAndPopSentPacketBytes());
    }

    @Test
    void requestAndCancelRecurringAxmPacketForConnectionLayoutEditorSelection() throws IOException {
        var inSimConnectionMock = new MockedInSimConnection();

        var subscription = AxmPacket.request(inSimConnectionMock)
                .forConnectionLayoutEditorSelection(36)
                .forEverySelectionChange()
                .subscribe((connection, packet) -> {});

        var expectedRequestPacketBytes = new byte[] { 2, 61, 0, 2, 36, 0, 0, 0 };
        var actualRequestPacketBytes = inSimConnectionMock.assertAndPopSentPacketBytes();
        AssertionUtils.assertRequestPacketBytesEqual(expectedRequestPacketBytes, actualRequestPacketBytes);

        subscription.cancel();

        var expectedCancellingPacketBytes = new byte[] { 2, 61, actualRequestPacketBytes[2], 3, 36, 0, 0, 0 };
        assertArrayEquals(expectedCancellingPacketBytes, inSimConnectionMock.assertAndPopSentPacketBytes());
    }
}
