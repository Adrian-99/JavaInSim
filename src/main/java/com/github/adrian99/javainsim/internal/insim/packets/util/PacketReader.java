/*
 * Copyright (c) 2024, Adrian-99
 * All rights reserved.
 *
 * This source code is licensed under the BSD-style license found in the
 * LICENSE file in the root directory of this source tree.
 */

package com.github.adrian99.javainsim.internal.insim.packets.util;

import com.github.adrian99.javainsim.api.insim.packets.*;
import com.github.adrian99.javainsim.api.insim.packets.enums.PacketType;
import com.github.adrian99.javainsim.internal.common.util.PacketDataBytes;
import com.github.adrian99.javainsim.internal.insim.packets.base.InfoPacket;
import com.github.adrian99.javainsim.internal.insim.packets.exceptions.PacketReadingException;

/**
 * This class is a helper that is used to convert incoming byte array to appropriate {@link InfoPacket}.
 */
public class PacketReader {
    private final short packetSize;
    private final PacketType packetType;
    private final short packetReqI;

    /**
     * Creates packet reader, which helps to convert byte array to appropriate {@link InfoPacket}.
     * @param headerBytes header bytes of packet - length must be equal to 3 (size, type, reqI)
     * @throws PacketReadingException if length of header bytes was not equal to 3
     */
    public PacketReader(byte[] headerBytes) throws PacketReadingException {
        if (headerBytes.length == Constants.PACKET_HEADER_SIZE) {
            packetSize = (short) (PacketDataBytes.convertByte(headerBytes[0]) * 4);
            packetType = PacketType.fromOrdinal(PacketDataBytes.convertByte(headerBytes[1]));
            packetReqI = PacketDataBytes.convertByte(headerBytes[2]);
        } else {
            throw new PacketReadingException(
                    "Received packet header bytes length was not equal to " + Constants.PACKET_HEADER_SIZE
            );
        }
    }

    /**
     * @return packet identifier extracted from header bytes
     */
    public PacketType getPacketType() {
        return packetType;
    }

    /**
     * @return packet reqI value extracted from header bytes
     */
    public short getPacketReqI() {
        return packetReqI;
    }

    /**
     * @return count of data bytes of packet (total packet size minus header size)
     */
    public int getDataBytesCount() {
        return packetSize - Constants.PACKET_HEADER_SIZE;
    }

    /**
     * Converts data bytes and header bytes (passed in constructor) into appropriate {@link InfoPacket}.
     * @param dataBytes data bytes of packet
     * @return packet class instance
     * @throws PacketReadingException if reading given packet type (type is extracted from header bytes)
     * is not supported
     */
    @SuppressWarnings("java:S1479")
    public InfoPacket read(byte[] dataBytes) throws PacketReadingException {
        final var packetDataBytes = new PacketDataBytes(dataBytes);
        return switch (packetType) {
            case VER -> new VerPacket(packetReqI, packetDataBytes);
            case TINY -> new TinyPacket(packetReqI, packetDataBytes);
            case SMALL -> new SmallPacket(packetReqI, packetDataBytes);
            case STA -> new StaPacket(packetReqI, packetDataBytes);
            case MSO -> new MsoPacket(packetSize, packetReqI, packetDataBytes);
            case III -> new IiiPacket(packetSize, packetReqI, packetDataBytes);
            case ACR -> new AcrPacket(packetSize, packetReqI, packetDataBytes);
            case ISM -> new IsmPacket(packetReqI, packetDataBytes);
            case VTN -> new VtnPacket(packetReqI, packetDataBytes);
            case PLH -> new PlhPacket(packetSize, packetReqI, packetDataBytes);
            case RST -> new RstPacket(packetReqI, packetDataBytes);
            case NCN -> new NcnPacket(packetReqI, packetDataBytes);
            case NCI -> new NciPacket(packetReqI, packetDataBytes);
            case SLC -> new SlcPacket(packetReqI, packetDataBytes);
            case MAL -> new MalPacket(packetSize, packetReqI, packetDataBytes);
            case IPB -> new IpbPacket(packetSize, packetReqI, packetDataBytes);
            case CIM -> new CimPacket(packetReqI, packetDataBytes);
            case CNL -> new CnlPacket(packetReqI, packetDataBytes);
            case CPR -> new CprPacket(packetReqI, packetDataBytes);
            case NPL -> new NplPacket(packetReqI, packetDataBytes);
            case PLP -> new PlpPacket(packetReqI, packetDataBytes);
            case PLL -> new PllPacket(packetReqI, packetDataBytes);
            case CRS -> new CrsPacket(packetReqI, packetDataBytes);
            case LAP -> new LapPacket(packetReqI, packetDataBytes);
            case SPX -> new SpxPacket(packetReqI, packetDataBytes);
            case PIT -> new PitPacket(packetReqI, packetDataBytes);
            case PSF -> new PsfPacket(packetReqI, packetDataBytes);
            case PLA -> new PlaPacket(packetReqI, packetDataBytes);
            case CCH -> new CchPacket(packetReqI, packetDataBytes);
            case PEN -> new PenPacket(packetReqI, packetDataBytes);
            case TOC -> new TocPacket(packetReqI, packetDataBytes);
            case FLG -> new FlgPacket(packetReqI, packetDataBytes);
            case PFL -> new PflPacket(packetReqI, packetDataBytes);
            case FIN -> new FinPacket(packetReqI, packetDataBytes);
            case RES -> new ResPacket(packetReqI, packetDataBytes);
            case REO -> new ReoPacket(packetReqI, packetDataBytes);
            case AXI -> new AxiPacket(packetReqI, packetDataBytes);
            case AXO -> new AxoPacket(packetReqI, packetDataBytes);
            case NLP -> new NlpPacket(packetSize, packetReqI, packetDataBytes);
            case MCI -> new MciPacket(packetSize, packetReqI, packetDataBytes);
            case CON -> new ConPacket(packetReqI, packetDataBytes);
            case OBH -> new ObhPacket(packetReqI, packetDataBytes);
            case HLV -> new HlvPacket(packetReqI, packetDataBytes);
            case UCO -> new UcoPacket(packetReqI, packetDataBytes);
            case CSC -> new CscPacket(packetReqI, packetDataBytes);
            case AXM -> new AxmPacket(packetSize, packetReqI, packetDataBytes);
            case CPP -> new CppPacket(packetReqI, packetDataBytes);
            case RIP -> new RipPacket(packetReqI, packetDataBytes);
            case SSH -> new SshPacket(packetReqI, packetDataBytes);
            case BFN -> new BfnPacket(packetReqI, packetDataBytes);
            case BTC -> new BtcPacket(packetReqI, packetDataBytes);
            case BTT -> new BttPacket(packetReqI, packetDataBytes);
            case AII -> new AiiPacket(packetReqI, packetDataBytes);
            default -> throw new PacketReadingException("Unrecognized readable packet type");
        };
    }
}
