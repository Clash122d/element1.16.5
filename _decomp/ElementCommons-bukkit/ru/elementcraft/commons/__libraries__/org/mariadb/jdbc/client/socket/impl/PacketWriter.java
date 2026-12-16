// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.socket.impl;

import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.util.log.Loggers;
import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.HostAddress;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.export.MaxAllowedPacketException;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.util.log.LoggerHelper;
import java.nio.charset.StandardCharsets;
import java.io.IOException;
import java.io.OutputStream;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.util.MutableByte;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.util.log.Logger;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.socket.Writer;

public class PacketWriter implements Writer
{
    public static final int SMALL_BUFFER_SIZE = 8192;
    private static final Logger logger;
    private static final byte QUOTE = 39;
    private static final byte DBL_QUOTE = 34;
    private static final byte ZERO_BYTE = 0;
    private static final byte BACKSLASH = 92;
    private static final int MEDIUM_BUFFER_SIZE = 131072;
    private static final int LARGE_BUFFER_SIZE = 1048576;
    private static final int MAX_PACKET_LENGTH = 16777219;
    protected final MutableByte sequence;
    protected final MutableByte compressSequence;
    private final int maxQuerySizeToLog;
    private final OutputStream out;
    private final int maxPacketLength = 16777219;
    private final Integer maxAllowedPacket;
    protected byte[] buf;
    protected int pos;
    private long cmdLength;
    private boolean permitTrace;
    private String serverThreadLog;
    private int mark;
    private boolean bufContainDataAfterMark;
    
    public PacketWriter(final OutputStream out, final int maxQuerySizeToLog, final Integer maxAllowedPacket, final MutableByte sequence, final MutableByte compressSequence) {
        this.pos = 4;
        this.permitTrace = true;
        this.serverThreadLog = "";
        this.mark = -1;
        this.bufContainDataAfterMark = false;
        this.out = out;
        this.buf = new byte[8192];
        this.maxQuerySizeToLog = maxQuerySizeToLog;
        this.cmdLength = 0L;
        this.sequence = sequence;
        this.compressSequence = compressSequence;
        this.maxAllowedPacket = maxAllowedPacket;
    }
    
    @Override
    public int pos() {
        return this.pos;
    }
    
    @Override
    public void pos(final int pos) throws IOException {
        if (pos > this.buf.length) {
            this.growBuffer(pos);
        }
        this.pos = pos;
    }
    
    @Override
    public long getCmdLength() {
        return this.cmdLength;
    }
    
    @Override
    public void writeByte(final int value) throws IOException {
        if (this.pos >= this.buf.length) {
            if (this.pos >= 16777219 && !this.bufContainDataAfterMark) {
                this.writeSocket(false);
            }
            else {
                this.growBuffer(1);
            }
        }
        this.buf[this.pos++] = (byte)value;
    }
    
    @Override
    public void writeShort(final short value) throws IOException {
        if (2 > this.buf.length - this.pos) {
            this.writeBytes(new byte[] { (byte)value, (byte)(value >> 8) }, 0, 2);
            return;
        }
        this.buf[this.pos] = (byte)value;
        this.buf[this.pos + 1] = (byte)(value >> 8);
        this.pos += 2;
    }
    
    @Override
    public void writeInt(final int value) throws IOException {
        if (4 > this.buf.length - this.pos) {
            final byte[] arr = { (byte)value, (byte)(value >> 8), (byte)(value >> 16), (byte)(value >> 24) };
            this.writeBytes(arr, 0, 4);
            return;
        }
        this.buf[this.pos] = (byte)value;
        this.buf[this.pos + 1] = (byte)(value >> 8);
        this.buf[this.pos + 2] = (byte)(value >> 16);
        this.buf[this.pos + 3] = (byte)(value >> 24);
        this.pos += 4;
    }
    
    @Override
    public void writeLong(final long value) throws IOException {
        if (8 > this.buf.length - this.pos) {
            final byte[] arr = { (byte)value, (byte)(value >> 8), (byte)(value >> 16), (byte)(value >> 24), (byte)(value >> 32), (byte)(value >> 40), (byte)(value >> 48), (byte)(value >> 56) };
            this.writeBytes(arr, 0, 8);
            return;
        }
        this.buf[this.pos] = (byte)value;
        this.buf[this.pos + 1] = (byte)(value >> 8);
        this.buf[this.pos + 2] = (byte)(value >> 16);
        this.buf[this.pos + 3] = (byte)(value >> 24);
        this.buf[this.pos + 4] = (byte)(value >> 32);
        this.buf[this.pos + 5] = (byte)(value >> 40);
        this.buf[this.pos + 6] = (byte)(value >> 48);
        this.buf[this.pos + 7] = (byte)(value >> 56);
        this.pos += 8;
    }
    
    @Override
    public void writeDouble(final double value) throws IOException {
        this.writeLong(Double.doubleToLongBits(value));
    }
    
    @Override
    public void writeFloat(final float value) throws IOException {
        this.writeInt(Float.floatToIntBits(value));
    }
    
    @Override
    public void writeBytes(final byte[] arr) throws IOException {
        this.writeBytes(arr, 0, arr.length);
    }
    
    @Override
    public void writeBytesAtPos(final byte[] arr, final int pos) {
        System.arraycopy(arr, 0, this.buf, pos, arr.length);
    }
    
    @Override
    public void writeBytes(final byte[] arr, int off, final int len) throws IOException {
        if (len > this.buf.length - this.pos) {
            if (this.buf.length != 16777219) {
                this.growBuffer(len);
            }
            if (len > this.buf.length - this.pos) {
                if (this.mark != -1) {
                    this.growBuffer(len);
                    if (this.mark != -1) {
                        this.flushBufferStopAtMark();
                    }
                }
                if (len > this.buf.length - this.pos) {
                    int remainingLen = len;
                    while (true) {
                        final int lenToFillbuf = Math.min(16777219 - this.pos, remainingLen);
                        System.arraycopy(arr, off, this.buf, this.pos, lenToFillbuf);
                        remainingLen -= lenToFillbuf;
                        off += lenToFillbuf;
                        this.pos += lenToFillbuf;
                        if (remainingLen <= 0) {
                            break;
                        }
                        this.writeSocket(false);
                    }
                    return;
                }
            }
        }
        System.arraycopy(arr, off, this.buf, this.pos, len);
        this.pos += len;
    }
    
    @Override
    public void writeLength(final long length) throws IOException {
        if (length < 251L) {
            this.writeByte((byte)length);
            return;
        }
        if (length < 65536L) {
            if (3 > this.buf.length - this.pos) {
                final byte[] arr = { -4, (byte)length, (byte)(length >>> 8) };
                this.writeBytes(arr, 0, 3);
                return;
            }
            this.buf[this.pos] = -4;
            this.buf[this.pos + 1] = (byte)length;
            this.buf[this.pos + 2] = (byte)(length >>> 8);
            this.pos += 3;
        }
        else if (length < 16777216L) {
            if (4 > this.buf.length - this.pos) {
                final byte[] arr = { -3, (byte)length, (byte)(length >>> 8), (byte)(length >>> 16) };
                this.writeBytes(arr, 0, 4);
                return;
            }
            this.buf[this.pos] = -3;
            this.buf[this.pos + 1] = (byte)length;
            this.buf[this.pos + 2] = (byte)(length >>> 8);
            this.buf[this.pos + 3] = (byte)(length >>> 16);
            this.pos += 4;
        }
        else {
            if (9 > this.buf.length - this.pos) {
                final byte[] arr = { -2, (byte)length, (byte)(length >>> 8), (byte)(length >>> 16), (byte)(length >>> 24), (byte)(length >>> 32), (byte)(length >>> 40), (byte)(length >>> 48), (byte)(length >>> 56) };
                this.writeBytes(arr, 0, 9);
                return;
            }
            this.buf[this.pos] = -2;
            this.buf[this.pos + 1] = (byte)length;
            this.buf[this.pos + 2] = (byte)(length >>> 8);
            this.buf[this.pos + 3] = (byte)(length >>> 16);
            this.buf[this.pos + 4] = (byte)(length >>> 24);
            this.buf[this.pos + 5] = (byte)(length >>> 32);
            this.buf[this.pos + 6] = (byte)(length >>> 40);
            this.buf[this.pos + 7] = (byte)(length >>> 48);
            this.buf[this.pos + 8] = (byte)(length >>> 56);
            this.pos += 9;
        }
    }
    
    @Override
    public void writeAscii(final String str) throws IOException {
        final int len = str.length();
        if (len > this.buf.length - this.pos) {
            final byte[] arr = str.getBytes(StandardCharsets.US_ASCII);
            this.writeBytes(arr, 0, arr.length);
            return;
        }
        for (int off = 0; off < len; this.buf[this.pos++] = (byte)str.charAt(off++)) {}
    }
    
    @Override
    public void writeString(final String str) throws IOException {
        final int charsLength = str.length();
        if (charsLength * 3 >= this.buf.length - this.pos) {
            final byte[] arr = str.getBytes(StandardCharsets.UTF_8);
            this.writeBytes(arr, 0, arr.length);
            return;
        }
        int charsOffset;
        char currChar;
        for (charsOffset = 0; charsOffset < charsLength && (currChar = str.charAt(charsOffset)) < '\u0080'; ++charsOffset) {
            this.buf[this.pos++] = (byte)currChar;
        }
        while (charsOffset < charsLength) {
            currChar = str.charAt(charsOffset++);
            if (currChar < '\u0080') {
                this.buf[this.pos++] = (byte)currChar;
            }
            else if (currChar < '\u0800') {
                this.buf[this.pos++] = (byte)(0xC0 | currChar >> 6);
                this.buf[this.pos++] = (byte)(0x80 | (currChar & '?'));
            }
            else if (currChar >= '\ud800' && currChar < '\ue000') {
                if (currChar < '\udc00') {
                    if (charsOffset + 1 > charsLength) {
                        this.buf[this.pos++] = 99;
                    }
                    else {
                        final char nextChar = str.charAt(charsOffset);
                        if (nextChar >= '\udc00' && nextChar < '\ue000') {
                            final int surrogatePairs = (currChar << 10) + nextChar - 56613888;
                            this.buf[this.pos++] = (byte)(0xF0 | surrogatePairs >> 18);
                            this.buf[this.pos++] = (byte)(0x80 | (surrogatePairs >> 12 & 0x3F));
                            this.buf[this.pos++] = (byte)(0x80 | (surrogatePairs >> 6 & 0x3F));
                            this.buf[this.pos++] = (byte)(0x80 | (surrogatePairs & 0x3F));
                            ++charsOffset;
                        }
                        else {
                            this.buf[this.pos++] = 63;
                        }
                    }
                }
                else {
                    this.buf[this.pos++] = 63;
                }
            }
            else {
                this.buf[this.pos++] = (byte)(0xE0 | currChar >> 12);
                this.buf[this.pos++] = (byte)(0x80 | (currChar >> 6 & 0x3F));
                this.buf[this.pos++] = (byte)(0x80 | (currChar & '?'));
            }
        }
    }
    
    @Override
    public byte[] buf() {
        return this.buf;
    }
    
    @Override
    public void writeStringEscaped(final String str, final boolean noBackslashEscapes) throws IOException {
        final int charsLength = str.length();
        if (charsLength * 3 >= this.buf.length - this.pos) {
            final byte[] arr = str.getBytes(StandardCharsets.UTF_8);
            this.writeBytesEscaped(arr, arr.length, noBackslashEscapes);
            return;
        }
        int charsOffset = 0;
        if (noBackslashEscapes) {
            char currChar;
            while (charsOffset < charsLength && (currChar = str.charAt(charsOffset)) < '\u0080') {
                if (currChar == '\'') {
                    this.buf[this.pos++] = 39;
                }
                this.buf[this.pos++] = (byte)currChar;
                ++charsOffset;
            }
        }
        else {
            char currChar;
            while (charsOffset < charsLength && (currChar = str.charAt(charsOffset)) < '\u0080') {
                if (currChar == '\\' || currChar == '\'' || currChar == '\0' || currChar == '\"') {
                    this.buf[this.pos++] = 92;
                }
                this.buf[this.pos++] = (byte)currChar;
                ++charsOffset;
            }
        }
        while (charsOffset < charsLength) {
            final char currChar = str.charAt(charsOffset++);
            if (currChar < '\u0080') {
                if (noBackslashEscapes) {
                    if (currChar == '\'') {
                        this.buf[this.pos++] = 39;
                    }
                }
                else if (currChar == '\\' || currChar == '\'' || currChar == '\0' || currChar == '\"') {
                    this.buf[this.pos++] = 92;
                }
                this.buf[this.pos++] = (byte)currChar;
            }
            else if (currChar < '\u0800') {
                this.buf[this.pos++] = (byte)(0xC0 | currChar >> 6);
                this.buf[this.pos++] = (byte)(0x80 | (currChar & '?'));
            }
            else if (currChar >= '\ud800' && currChar < '\ue000') {
                if (currChar < '\udc00') {
                    if (charsOffset + 1 > charsLength) {
                        this.buf[this.pos++] = 99;
                    }
                    else {
                        final char nextChar = str.charAt(charsOffset);
                        if (nextChar >= '\udc00' && nextChar < '\ue000') {
                            final int surrogatePairs = (currChar << 10) + nextChar - 56613888;
                            this.buf[this.pos++] = (byte)(0xF0 | surrogatePairs >> 18);
                            this.buf[this.pos++] = (byte)(0x80 | (surrogatePairs >> 12 & 0x3F));
                            this.buf[this.pos++] = (byte)(0x80 | (surrogatePairs >> 6 & 0x3F));
                            this.buf[this.pos++] = (byte)(0x80 | (surrogatePairs & 0x3F));
                            ++charsOffset;
                        }
                        else {
                            this.buf[this.pos++] = 63;
                        }
                    }
                }
                else {
                    this.buf[this.pos++] = 63;
                }
            }
            else {
                this.buf[this.pos++] = (byte)(0xE0 | currChar >> 12);
                this.buf[this.pos++] = (byte)(0x80 | (currChar >> 6 & 0x3F));
                this.buf[this.pos++] = (byte)(0x80 | (currChar & '?'));
            }
        }
    }
    
    @Override
    public void writeBytesEscaped(final byte[] bytes, final int len, final boolean noBackslashEscapes) throws IOException {
        if (len * 2 > this.buf.length - this.pos) {
            if (this.buf.length != 16777219) {
                this.growBuffer(len * 2);
            }
            if (len * 2 > this.buf.length - this.pos) {
                if (this.mark == -1) {
                    if (this.buf.length <= this.pos) {
                        this.writeSocket(false);
                    }
                    if (noBackslashEscapes) {
                        for (int i = 0; i < len; ++i) {
                            if (39 == bytes[i]) {
                                this.buf[this.pos++] = 39;
                                if (this.buf.length <= this.pos) {
                                    this.writeSocket(false);
                                }
                            }
                            this.buf[this.pos++] = bytes[i];
                            if (this.buf.length <= this.pos) {
                                this.writeSocket(false);
                            }
                        }
                    }
                    else {
                        for (int i = 0; i < len; ++i) {
                            if (bytes[i] == 39 || bytes[i] == 92 || bytes[i] == 34 || bytes[i] == 0) {
                                this.buf[this.pos++] = 92;
                                if (this.buf.length <= this.pos) {
                                    this.writeSocket(false);
                                }
                            }
                            this.buf[this.pos++] = bytes[i];
                            if (this.buf.length <= this.pos) {
                                this.writeSocket(false);
                            }
                        }
                    }
                    return;
                }
                this.growBuffer(len * 2);
                if (this.mark != -1) {
                    this.flushBufferStopAtMark();
                }
            }
        }
        if (noBackslashEscapes) {
            for (int i = 0; i < len; ++i) {
                if (39 == bytes[i]) {
                    this.buf[this.pos++] = 39;
                }
                this.buf[this.pos++] = bytes[i];
            }
        }
        else {
            for (int i = 0; i < len; ++i) {
                if (bytes[i] == 39 || bytes[i] == 92 || bytes[i] == 34 || bytes[i] == 0) {
                    this.buf[this.pos++] = 92;
                }
                this.buf[this.pos++] = bytes[i];
            }
        }
    }
    
    private void growBuffer(final int len) throws IOException {
        final int bufLength = this.buf.length;
        int newCapacity;
        if (bufLength == 8192) {
            if (len + this.pos <= 131072) {
                newCapacity = 131072;
            }
            else if (len + this.pos <= 1048576) {
                newCapacity = 1048576;
            }
            else {
                newCapacity = 16777219;
            }
        }
        else if (bufLength == 131072) {
            if (len + this.pos < 1048576) {
                newCapacity = 1048576;
            }
            else {
                newCapacity = 16777219;
            }
        }
        else if (this.bufContainDataAfterMark) {
            newCapacity = Math.max(len + this.pos, 16777219);
        }
        else {
            newCapacity = 16777219;
        }
        if (len + this.pos <= newCapacity || this.mark == -1) {
            final byte[] newBuf = new byte[newCapacity];
            System.arraycopy(this.buf, 0, newBuf, 0, this.pos);
            this.buf = newBuf;
            return;
        }
        this.flushBufferStopAtMark();
        if (len + this.pos <= bufLength) {
            return;
        }
        this.growBuffer(len);
    }
    
    @Override
    public void writeEmptyPacket() throws IOException {
        this.buf[0] = 0;
        this.buf[1] = 0;
        this.buf[2] = 0;
        this.buf[3] = this.sequence.incrementAndGet();
        this.out.write(this.buf, 0, 4);
        if (PacketWriter.logger.isTraceEnabled()) {
            PacketWriter.logger.trace("send com : content length=0 {}\n{}", this.serverThreadLog, LoggerHelper.hex(this.buf, 0, 4));
        }
        this.out.flush();
        this.cmdLength = 0L;
    }
    
    @Override
    public void flush() throws IOException {
        this.writeSocket(true);
        if (this.buf.length > 8192 && this.cmdLength * 2L < this.buf.length) {
            this.buf = new byte[8192];
        }
        this.pos = 4;
        this.cmdLength = 0L;
        this.mark = -1;
    }
    
    @Override
    public void flushPipeline() throws IOException {
        this.writeSocket(false);
        if (this.buf.length > 8192 && this.cmdLength * 2L < this.buf.length) {
            this.buf = new byte[8192];
        }
        this.pos = 4;
        this.cmdLength = 0L;
        this.mark = -1;
    }
    
    private void checkMaxAllowedLength(final int length) throws MaxAllowedPacketException {
        if (this.maxAllowedPacket != null && this.cmdLength + length >= this.maxAllowedPacket) {
            throw new MaxAllowedPacketException("query size (" + (this.cmdLength + length) + ") is >= to max_allowed_packet (" + this.maxAllowedPacket + ")", this.cmdLength != 0L);
        }
    }
    
    @Override
    public boolean throwMaxAllowedLength(final int length) {
        return this.maxAllowedPacket != null && this.cmdLength + length >= this.maxAllowedPacket;
    }
    
    @Override
    public void permitTrace(final boolean permitTrace) {
        this.permitTrace = permitTrace;
    }
    
    @Override
    public void setServerThreadId(final Long serverThreadId, final HostAddress hostAddress) {
        final Boolean isMaster = (hostAddress != null) ? hostAddress.primary : null;
        this.serverThreadLog = "conn=" + ((serverThreadId == null) ? "-1" : serverThreadId) + ((isMaster != null) ? (" (" + (isMaster ? "M" : "S") + ")") : "");
    }
    
    @Override
    public void mark() {
        this.mark = this.pos;
    }
    
    @Override
    public boolean isMarked() {
        return this.mark != -1;
    }
    
    @Override
    public boolean hasFlushed() {
        return this.sequence.get() != -1;
    }
    
    @Override
    public void flushBufferStopAtMark() throws IOException {
        final int end = this.pos;
        this.pos = this.mark;
        this.writeSocket(true);
        this.out.flush();
        this.cmdLength = 0L;
        System.arraycopy(this.buf, this.mark, this.buf, this.pos, end - this.mark);
        this.pos += end - this.mark;
        this.mark = -1;
        this.bufContainDataAfterMark = true;
    }
    
    @Override
    public boolean bufIsDataAfterMark() {
        return this.bufContainDataAfterMark;
    }
    
    @Override
    public byte[] resetMark() {
        this.pos = this.mark;
        this.mark = -1;
        if (this.bufContainDataAfterMark) {
            final byte[] data = Arrays.copyOfRange(this.buf, 4, this.pos);
            this.initPacket();
            this.bufContainDataAfterMark = false;
            return data;
        }
        return null;
    }
    
    @Override
    public void initPacket() {
        this.sequence.set((byte)(-1));
        this.compressSequence.set((byte)(-1));
        this.pos = 4;
        this.cmdLength = 0L;
    }
    
    protected void writeSocket(final boolean commandEnd) throws IOException {
        if (this.pos > 4) {
            this.buf[0] = (byte)(this.pos - 4);
            this.buf[1] = (byte)(this.pos - 4 >>> 8);
            this.buf[2] = (byte)(this.pos - 4 >>> 16);
            this.buf[3] = this.sequence.incrementAndGet();
            this.checkMaxAllowedLength(this.pos - 4);
            this.out.write(this.buf, 0, this.pos);
            if (commandEnd) {
                this.out.flush();
            }
            this.cmdLength += this.pos - 4;
            if (PacketWriter.logger.isTraceEnabled()) {
                if (this.permitTrace) {
                    PacketWriter.logger.trace("send: {}\n{}", this.serverThreadLog, LoggerHelper.hex(this.buf, 0, this.pos, this.maxQuerySizeToLog));
                }
                else {
                    PacketWriter.logger.trace("send: content length={} {} com=<hidden>", this.pos - 4, this.serverThreadLog);
                }
            }
            if (commandEnd && this.pos == 16777219) {
                this.writeEmptyPacket();
            }
            this.pos = 4;
        }
    }
    
    @Override
    public void close() throws IOException {
        this.out.close();
    }
    
    @Override
    public byte getSequence() {
        return this.sequence.get();
    }
    
    static {
        logger = Loggers.getLogger(PacketWriter.class);
    }
}
