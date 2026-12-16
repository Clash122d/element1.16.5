// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.socket.impl;

import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.util.log.Loggers;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.HostAddress;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.util.log.LoggerHelper;
import java.io.EOFException;
import java.io.IOException;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.ReadableByteBuf;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.Configuration;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.impl.StandardReadableByteBuf;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.util.MutableByte;
import java.io.InputStream;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.util.log.Logger;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.socket.Reader;

public class PacketReader implements Reader
{
    private static final int REUSABLE_BUFFER_LENGTH = 1024;
    private static final int MAX_PACKET_SIZE = 16777215;
    private static final Logger logger;
    private final byte[] header;
    private final byte[] reusableArray;
    private final InputStream inputStream;
    private final int maxQuerySizeToLog;
    private final MutableByte sequence;
    private final StandardReadableByteBuf readBuf;
    private String serverThreadLog;
    
    public PacketReader(final InputStream in, final Configuration conf, final MutableByte sequence) {
        this.header = new byte[4];
        this.reusableArray = new byte[1024];
        this.readBuf = new StandardReadableByteBuf(null, 0);
        this.serverThreadLog = "";
        this.inputStream = in;
        this.maxQuerySizeToLog = conf.maxQuerySizeToLog();
        this.sequence = sequence;
    }
    
    @Override
    public ReadableByteBuf readableBufFromArray(final byte[] buf) {
        this.readBuf.buf(buf, buf.length, 0);
        return this.readBuf;
    }
    
    @Override
    public ReadableByteBuf readReusablePacket() throws IOException {
        return this.readReusablePacket(PacketReader.logger.isTraceEnabled());
    }
    
    @Override
    public ReadableByteBuf readReusablePacket(final boolean traceEnable) throws IOException {
        int remaining = 4;
        int off = 0;
        do {
            final int count = this.inputStream.read(this.header, off, remaining);
            if (count < 0) {
                throw new EOFException("unexpected end of stream, read " + off + " bytes from 4 (socket was closed by server)");
            }
            remaining -= count;
            off += count;
        } while (remaining > 0);
        final int lastPacketLength = (this.header[0] & 0xFF) + ((this.header[1] & 0xFF) << 8) + ((this.header[2] & 0xFF) << 16);
        this.sequence.set(this.header[3]);
        byte[] rawBytes;
        if (lastPacketLength < 1024) {
            rawBytes = this.reusableArray;
        }
        else {
            rawBytes = new byte[lastPacketLength];
        }
        remaining = lastPacketLength;
        off = 0;
        do {
            final int count2 = this.inputStream.read(rawBytes, off, remaining);
            if (count2 < 0) {
                throw new EOFException("unexpected end of stream, read " + (lastPacketLength - remaining) + " bytes from " + lastPacketLength + " (socket was closed by server)");
            }
            remaining -= count2;
            off += count2;
        } while (remaining > 0);
        if (traceEnable) {
            PacketReader.logger.trace("read: {}\n{}", this.serverThreadLog, LoggerHelper.hex(this.header, rawBytes, 0, lastPacketLength, this.maxQuerySizeToLog));
        }
        this.readBuf.buf(rawBytes, lastPacketLength, 0);
        return this.readBuf;
    }
    
    @Override
    public byte[] readPacket(final boolean traceEnable) throws IOException {
        int remaining = 4;
        int off = 0;
        do {
            final int count = this.inputStream.read(this.header, off, remaining);
            if (count < 0) {
                throw new EOFException("unexpected end of stream, read " + off + " bytes from 4 (socket was closed by server)");
            }
            remaining -= count;
            off += count;
        } while (remaining > 0);
        int lastPacketLength = (this.header[0] & 0xFF) + ((this.header[1] & 0xFF) << 8) + ((this.header[2] & 0xFF) << 16);
        byte[] rawBytes = new byte[lastPacketLength];
        remaining = lastPacketLength;
        off = 0;
        do {
            final int count2 = this.inputStream.read(rawBytes, off, remaining);
            if (count2 < 0) {
                throw new EOFException("unexpected end of stream, read " + (lastPacketLength - remaining) + " bytes from " + lastPacketLength + " (socket was closed by server)");
            }
            remaining -= count2;
            off += count2;
        } while (remaining > 0);
        if (traceEnable) {
            PacketReader.logger.trace("read: {}\n{}", this.serverThreadLog, LoggerHelper.hex(this.header, rawBytes, 0, lastPacketLength, this.maxQuerySizeToLog));
        }
        if (lastPacketLength == 16777215) {
            int packetLength;
            do {
                remaining = 4;
                off = 0;
                do {
                    final int count3 = this.inputStream.read(this.header, off, remaining);
                    if (count3 < 0) {
                        throw new EOFException("unexpected end of stream, read " + off + " bytes from 4");
                    }
                    remaining -= count3;
                    off += count3;
                } while (remaining > 0);
                packetLength = (this.header[0] & 0xFF) + ((this.header[1] & 0xFF) << 8) + ((this.header[2] & 0xFF) << 16);
                final int currentbufLength = rawBytes.length;
                final byte[] newRawBytes = new byte[currentbufLength + packetLength];
                System.arraycopy(rawBytes, 0, newRawBytes, 0, currentbufLength);
                rawBytes = newRawBytes;
                remaining = packetLength;
                off = currentbufLength;
                do {
                    final int count4 = this.inputStream.read(rawBytes, off, remaining);
                    if (count4 < 0) {
                        throw new EOFException("unexpected end of stream, read " + (packetLength - remaining) + " bytes from " + packetLength);
                    }
                    remaining -= count4;
                    off += count4;
                } while (remaining > 0);
                if (traceEnable) {
                    PacketReader.logger.trace("read: {}\n{}", this.serverThreadLog, LoggerHelper.hex(this.header, rawBytes, currentbufLength, packetLength, this.maxQuerySizeToLog));
                }
                lastPacketLength += packetLength;
            } while (packetLength == 16777215);
        }
        return rawBytes;
    }
    
    @Override
    public void skipPacket() throws IOException {
        if (PacketReader.logger.isTraceEnabled()) {
            this.readReusablePacket(PacketReader.logger.isTraceEnabled());
            return;
        }
        int remaining = 4;
        int off = 0;
        do {
            final int count = this.inputStream.read(this.header, off, remaining);
            if (count < 0) {
                throw new EOFException("unexpected end of stream, read " + off + " bytes from 4 (socket was closed by server)");
            }
            remaining -= count;
            off += count;
        } while (remaining > 0);
        int lastPacketLength = remaining = (this.header[0] & 0xFF) + ((this.header[1] & 0xFF) << 8) + ((this.header[2] & 0xFF) << 16);
        do {
            remaining -= (int)this.inputStream.skip(remaining);
        } while (remaining > 0);
        if (lastPacketLength == 16777215) {
            int packetLength;
            do {
                remaining = 4;
                off = 0;
                do {
                    final int count2 = this.inputStream.read(this.header, off, remaining);
                    if (count2 < 0) {
                        throw new EOFException("unexpected end of stream, read " + off + " bytes from 4");
                    }
                    remaining -= count2;
                    off += count2;
                } while (remaining > 0);
                packetLength = (remaining = (this.header[0] & 0xFF) + ((this.header[1] & 0xFF) << 8) + ((this.header[2] & 0xFF) << 16));
                do {
                    remaining -= (int)this.inputStream.skip(remaining);
                } while (remaining > 0);
                lastPacketLength += packetLength;
            } while (packetLength == 16777215);
        }
    }
    
    @Override
    public MutableByte getSequence() {
        return this.sequence;
    }
    
    @Override
    public void close() throws IOException {
        this.inputStream.close();
    }
    
    @Override
    public void setServerThreadId(final Long serverThreadId, final HostAddress hostAddress) {
        final Boolean isMaster = (hostAddress != null) ? hostAddress.primary : null;
        this.serverThreadLog = "conn=" + ((serverThreadId == null) ? "-1" : serverThreadId) + ((isMaster != null) ? (" (" + (isMaster ? "M" : "S") + ")") : "");
    }
    
    static {
        logger = Loggers.getLogger(PacketReader.class);
    }
}
