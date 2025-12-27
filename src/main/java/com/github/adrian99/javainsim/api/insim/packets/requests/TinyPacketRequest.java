/*
 * Copyright (c) 2023, Adrian-99
 * All rights reserved.
 *
 * This source code is licensed under the BSD-style license found in the
 * LICENSE file in the root directory of this source tree.
 */

package com.github.adrian99.javainsim.api.insim.packets.requests;

import com.github.adrian99.javainsim.api.insim.InSimConnection;
import com.github.adrian99.javainsim.api.insim.PacketListener;
import com.github.adrian99.javainsim.api.insim.packets.subtypes.tiny.TinyRequestingSubtype;
import com.github.adrian99.javainsim.internal.insim.packets.requests.AbstractPacketRequest;
import com.github.adrian99.javainsim.internal.insim.packets.requests.PacketRequest;
import com.github.adrian99.javainsim.internal.insim.packets.requests.builders.base.NonRecurringPacketRequestBuilder;
import com.github.adrian99.javainsim.internal.insim.packets.requests.builders.base.SinglePacketRequestBuilder;
import org.slf4j.LoggerFactory;
import com.github.adrian99.javainsim.api.insim.packets.TinyPacket;
import com.github.adrian99.javainsim.api.insim.packets.enums.PacketType;
import com.github.adrian99.javainsim.internal.insim.packets.base.RequestablePacket;

/**
 * Packet request where {@link TinyPacket} serves as a request packet.
 */
public class TinyPacketRequest<T extends RequestablePacket> extends AbstractPacketRequest<TinyPacket, T> {
    /**
     * Creates packet request.
     * @param tinySubtype subtype to be used in request packet
     * @param callback method to be called when requested packet is received
     * @param timeoutMillis period of time (in milliseconds) after which packet request should be considered timed out
     */
    public TinyPacketRequest(TinyRequestingSubtype<T> tinySubtype, PacketListener<T> callback, long timeoutMillis) {
        super(
                LoggerFactory.getLogger(TinyPacketRequest.class),
                reqI -> new TinyPacket(reqI, tinySubtype),
                PacketType.fromPacketClass(tinySubtype.getRequestingPacketClass()),
                tinySubtype.isSinglePacketResponse(),
                callback,
                timeoutMillis
        );
    }

    /**
     * Basic builder of packet request where {@link TinyPacket} serves as a request. Both single and multiple packet
     * responses are allowed.
     * @param <T> type of packet to be requested
     */
    public static class Builder<T extends RequestablePacket> extends NonRecurringPacketRequestBuilder<T> {
        private final TinyRequestingSubtype<T> tinySubtype;

        /**
         * Creates basic packet request builder.
         * @param inSimConnection InSim connection to request packet from
         * @param tinySubtype subtype to be used in request packet
         */
        public Builder(InSimConnection inSimConnection, TinyRequestingSubtype<T> tinySubtype) {
            super(inSimConnection);
            this.tinySubtype = tinySubtype;
        }

        @Override
        protected PacketRequest buildPacketRequest(PacketListener<T> callback) {
            return new TinyPacketRequest<>(tinySubtype, callback, requestTimeoutMillis);
        }
    }

    /**
     * Builder of packet request where {@link TinyPacket} serves as a request. Only single packet response is allowed.
     * @param <T> type of packet to be requested
     */
    public static class SingleBuilder<T extends RequestablePacket>
            extends Builder<T>
            implements SinglePacketRequestBuilder<T> {
        /**
         * Creates packet request builder.
         * @param inSimConnection InSim connection to request packet from
         * @param tinySubtype subtype to be used in request packet
         */
        public SingleBuilder(InSimConnection inSimConnection, TinyRequestingSubtype<T> tinySubtype) {
            super(inSimConnection, tinySubtype);
        }
    }
}
