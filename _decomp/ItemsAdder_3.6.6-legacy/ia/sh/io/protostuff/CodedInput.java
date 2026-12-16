// 
// Decompiled by Procyon v0.6.0
// 

package ia.sh.io.protostuff;

import java.util.Iterator;
import java.util.ArrayList;
import java.io.DataInput;
import java.nio.ByteBuffer;
import java.io.InputStream;

public final class CodedInput implements Input
{
    private final byte[] buffer;
    private int bufferSize;
    private int bufferSizeAfterLimit;
    private int bufferPos;
    private final InputStream input;
    private int lastTag;
    private int packedLimit;
    private int totalBytesRetired;
    private int currentLimit;
    public final boolean decodeNestedMessageAsGroup;
    private int sizeLimit;
    static final int DEFAULT_SIZE_LIMIT = 67108864;
    static final int DEFAULT_BUFFER_SIZE = 4096;
    
    public static CodedInput newInstance(final InputStream inputStream) {
        return new CodedInput(inputStream, false);
    }
    
    public static CodedInput newInstance(final byte[] array) {
        return newInstance(array, 0, array.length);
    }
    
    public static CodedInput newInstance(final byte[] array, final int n, final int n2) {
        return new CodedInput(array, n, n2, false);
    }
    
    public int readTag() {
        if (this.isAtEnd()) {
            return this.lastTag = 0;
        }
        final int rawVarint32 = this.readRawVarint32();
        if (rawVarint32 >>> 3 == 0) {
            throw ProtobufException.invalidTag();
        }
        return this.lastTag = rawVarint32;
    }
    
    public void checkLastTagWas(final int n) {
        if (this.lastTag != n) {
            throw ProtobufException.invalidEndTag();
        }
    }
    
    public boolean skipField(final int n) {
        switch (WireFormat.getTagWireType(n)) {
            case 0: {
                this.readInt32();
                return true;
            }
            case 1: {
                this.readRawLittleEndian64();
                return true;
            }
            case 2: {
                this.skipRawBytes(this.readRawVarint32());
                return true;
            }
            case 3: {
                this.skipMessage();
                this.checkLastTagWas(WireFormat.makeTag(WireFormat.getTagFieldNumber(n), 4));
                return true;
            }
            case 4: {
                return false;
            }
            case 5: {
                this.readRawLittleEndian32();
                return true;
            }
            default: {
                throw ProtobufException.invalidWireType();
            }
        }
    }
    
    public void skipMessage() {
        int tag;
        do {
            tag = this.readTag();
        } while (tag != 0 && this.skipField(tag));
    }
    
    @Override
    public double readDouble() {
        this.checkIfPackedField();
        return Double.longBitsToDouble(this.readRawLittleEndian64());
    }
    
    @Override
    public float readFloat() {
        this.checkIfPackedField();
        return Float.intBitsToFloat(this.readRawLittleEndian32());
    }
    
    @Override
    public long readUInt64() {
        this.checkIfPackedField();
        return this.readRawVarint64();
    }
    
    @Override
    public long readInt64() {
        this.checkIfPackedField();
        return this.readRawVarint64();
    }
    
    @Override
    public int readInt32() {
        this.checkIfPackedField();
        return this.readRawVarint32();
    }
    
    @Override
    public long readFixed64() {
        this.checkIfPackedField();
        return this.readRawLittleEndian64();
    }
    
    @Override
    public int readFixed32() {
        this.checkIfPackedField();
        return this.readRawLittleEndian32();
    }
    
    @Override
    public boolean readBool() {
        this.checkIfPackedField();
        return this.readRawVarint32() != 0;
    }
    
    @Override
    public String readString() {
        final int rawVarint32 = this.readRawVarint32();
        if (rawVarint32 <= this.bufferSize - this.bufferPos && rawVarint32 > 0) {
            final String deser = StringSerializer$STRING.deser(this.buffer, this.bufferPos, rawVarint32);
            this.bufferPos += rawVarint32;
            return deser;
        }
        return StringSerializer$STRING.deser(this.readRawBytes(rawVarint32));
    }
    
    @Override
    public void readBytes(final ByteBuffer byteBuffer) {
        final int rawVarint32 = this.readRawVarint32();
        if (rawVarint32 <= this.bufferSize - this.bufferPos && rawVarint32 > 0) {
            byteBuffer.limit();
            byteBuffer.put(this.buffer, this.bufferPos, rawVarint32);
            this.bufferPos += rawVarint32;
        }
        else {
            byteBuffer.put(this.readRawBytes(rawVarint32));
        }
    }
    
    @Override
    public <T> T mergeObject(T message, final Schema<T> schema) {
        if (this.decodeNestedMessageAsGroup) {
            return (T)this.mergeObjectEncodedAsGroup(message, (Schema<Object>)schema);
        }
        final int pushLimit = this.pushLimit(this.readRawVarint32());
        if (message == null) {
            message = schema.newMessage();
        }
        schema.mergeFrom(this, message);
        if (!schema.isInitialized(message)) {
            throw new UninitializedMessageException(message, schema);
        }
        this.checkLastTagWas(0);
        this.popLimit(pushLimit);
        return message;
    }
    
    private <T> T mergeObjectEncodedAsGroup(T message, final Schema<T> schema) {
        if (message == null) {
            message = schema.newMessage();
        }
        schema.mergeFrom(this, message);
        if (!schema.isInitialized(message)) {
            throw new UninitializedMessageException(message, schema);
        }
        this.checkLastTagWas(0);
        return message;
    }
    
    @Override
    public ByteString readBytes() {
        final int rawVarint32 = this.readRawVarint32();
        if (rawVarint32 == 0) {
            return ByteString.EMPTY;
        }
        if (rawVarint32 <= this.bufferSize - this.bufferPos && rawVarint32 > 0) {
            final ByteString copy = ByteString.copyFrom(this.buffer, this.bufferPos, rawVarint32);
            this.bufferPos += rawVarint32;
            return copy;
        }
        return ByteString.wrap(this.readRawBytes(rawVarint32));
    }
    
    @Override
    public int readUInt32() {
        this.checkIfPackedField();
        return this.readRawVarint32();
    }
    
    @Override
    public int readEnum() {
        this.checkIfPackedField();
        return this.readRawVarint32();
    }
    
    @Override
    public int readSFixed32() {
        this.checkIfPackedField();
        return this.readRawLittleEndian32();
    }
    
    @Override
    public long readSFixed64() {
        this.checkIfPackedField();
        return this.readRawLittleEndian64();
    }
    
    @Override
    public int readSInt32() {
        this.checkIfPackedField();
        return decodeZigZag32(this.readRawVarint32());
    }
    
    @Override
    public long readSInt64() {
        this.checkIfPackedField();
        return decodeZigZag64(this.readRawVarint64());
    }
    
    public int readRawVarint32() {
        final byte rawByte = this.readRawByte();
        if (rawByte >= 0) {
            return rawByte;
        }
        final int n = rawByte & 0x7F;
        final byte rawByte2;
        int n2;
        if ((rawByte2 = this.readRawByte()) >= 0) {
            n2 = (n | rawByte2 << 7);
        }
        else {
            final int n3 = n | (rawByte2 & 0x7F) << 7;
            final byte rawByte3;
            if ((rawByte3 = this.readRawByte()) >= 0) {
                n2 = (n3 | rawByte3 << 14);
            }
            else {
                final int n4 = n3 | (rawByte3 & 0x7F) << 14;
                final byte rawByte4;
                if ((rawByte4 = this.readRawByte()) >= 0) {
                    n2 = (n4 | rawByte4 << 21);
                }
                else {
                    final int rawByte5;
                    n2 = (n4 | (rawByte4 & 0x7F) << 21 | (rawByte5 = this.readRawByte()) << 28);
                    if (rawByte5 < 0) {
                        for (int i = 0; i < 5; ++i) {
                            if (this.readRawByte() >= 0) {
                                return n2;
                            }
                        }
                        throw ProtobufException.malformedVarint();
                    }
                }
            }
        }
        return n2;
    }
    
    static int readRawVarint32(final InputStream inputStream) {
        final int read = inputStream.read();
        if (read == -1) {
            throw ProtobufException.truncatedMessage();
        }
        if ((read & 0x80) == 0x0) {
            return read;
        }
        return readRawVarint32(inputStream, read);
    }
    
    static int readRawVarint32(final InputStream inputStream, final int n) {
        int n2 = n & 0x7F;
        int i;
        for (i = 7; i < 32; i += 7) {
            final int read = inputStream.read();
            if (read == -1) {
                throw ProtobufException.truncatedMessage();
            }
            n2 |= (read & 0x7F) << i;
            if ((read & 0x80) == 0x0) {
                return n2;
            }
        }
        while (i < 64) {
            final int read2 = inputStream.read();
            if (read2 == -1) {
                throw ProtobufException.truncatedMessage();
            }
            if ((read2 & 0x80) == 0x0) {
                return n2;
            }
            i += 7;
        }
        throw ProtobufException.malformedVarint();
    }
    
    static int readRawVarint32(final DataInput dataInput, final byte b) {
        int n = b & 0x7F;
        int i;
        for (i = 7; i < 32; i += 7) {
            final byte byte1 = dataInput.readByte();
            n |= (byte1 & 0x7F) << i;
            if ((byte1 & 0x80) == 0x0) {
                return n;
            }
        }
        while (i < 64) {
            if ((dataInput.readByte() & 0x80) == 0x0) {
                return n;
            }
            i += 7;
        }
        throw ProtobufException.malformedVarint();
    }
    
    public long readRawVarint64() {
        int i = 0;
        long n = 0L;
        while (i < 64) {
            final byte rawByte = this.readRawByte();
            n |= (long)(rawByte & 0x7F) << i;
            if ((rawByte & 0x80) == 0x0) {
                return n;
            }
            i += 7;
        }
        throw ProtobufException.malformedVarint();
    }
    
    public int readRawLittleEndian32() {
        return (this.readRawByte() & 0xFF) | (this.readRawByte() & 0xFF) << 8 | (this.readRawByte() & 0xFF) << 16 | (this.readRawByte() & 0xFF) << 24;
    }
    
    public long readRawLittleEndian64() {
        return ((long)this.readRawByte() & 0xFFL) | ((long)this.readRawByte() & 0xFFL) << 8 | ((long)this.readRawByte() & 0xFFL) << 16 | ((long)this.readRawByte() & 0xFFL) << 24 | ((long)this.readRawByte() & 0xFFL) << 32 | ((long)this.readRawByte() & 0xFFL) << 40 | ((long)this.readRawByte() & 0xFFL) << 48 | ((long)this.readRawByte() & 0xFFL) << 56;
    }
    
    public static int decodeZigZag32(final int n) {
        return n >>> 1 ^ -(n & 0x1);
    }
    
    public static long decodeZigZag64(final long n) {
        return n >>> 1 ^ -(n & 0x1L);
    }
    
    public CodedInput(final byte[] buffer, final int bufferPos, final int n, final boolean decodeNestedMessageAsGroup) {
        this.packedLimit = 0;
        this.currentLimit = Integer.MAX_VALUE;
        this.sizeLimit = 67108864;
        this.buffer = buffer;
        this.bufferSize = bufferPos + n;
        this.bufferPos = bufferPos;
        this.totalBytesRetired = -bufferPos;
        this.input = null;
        this.decodeNestedMessageAsGroup = decodeNestedMessageAsGroup;
    }
    
    public CodedInput(final InputStream inputStream, final boolean b) {
        this(inputStream, new byte[4096], 0, 0, b);
    }
    
    public CodedInput(final InputStream inputStream, final byte[] array, final boolean b) {
        this(inputStream, array, 0, 0, b);
    }
    
    public CodedInput(final InputStream input, final byte[] buffer, final int bufferPos, final int bufferSize, final boolean decodeNestedMessageAsGroup) {
        this.packedLimit = 0;
        this.currentLimit = Integer.MAX_VALUE;
        this.sizeLimit = 67108864;
        this.buffer = buffer;
        this.bufferSize = bufferSize;
        this.bufferPos = bufferPos;
        this.totalBytesRetired = -bufferPos;
        this.input = input;
        this.decodeNestedMessageAsGroup = decodeNestedMessageAsGroup;
    }
    
    public int setSizeLimit(final int n) {
        if (n < 0) {
            throw new IllegalArgumentException("Size limit cannot be negative: " + n);
        }
        final int sizeLimit = this.sizeLimit;
        this.sizeLimit = n;
        return sizeLimit;
    }
    
    public void resetSizeCounter() {
        this.totalBytesRetired = -this.bufferPos;
    }
    
    public void reset() {
        this.bufferSize = 0;
        this.bufferPos = 0;
        this.bufferSizeAfterLimit = 0;
        this.currentLimit = Integer.MAX_VALUE;
        this.lastTag = 0;
        this.packedLimit = 0;
        this.sizeLimit = 67108864;
        this.resetSizeCounter();
    }
    
    public int pushLimit(int currentLimit) {
        if (currentLimit < 0) {
            throw ProtobufException.negativeSize();
        }
        currentLimit += this.totalBytesRetired + this.bufferPos;
        final int currentLimit2 = this.currentLimit;
        if (currentLimit > currentLimit2) {
            throw ProtobufException.truncatedMessage();
        }
        this.currentLimit = currentLimit;
        this.recomputeBufferSizeAfterLimit();
        return currentLimit2;
    }
    
    private void recomputeBufferSizeAfterLimit() {
        this.bufferSize += this.bufferSizeAfterLimit;
        final int n = this.totalBytesRetired + this.bufferSize;
        if (n > this.currentLimit) {
            this.bufferSizeAfterLimit = n - this.currentLimit;
            this.bufferSize -= this.bufferSizeAfterLimit;
        }
        else {
            this.bufferSizeAfterLimit = 0;
        }
    }
    
    public void popLimit(final int currentLimit) {
        this.currentLimit = currentLimit;
        this.recomputeBufferSizeAfterLimit();
    }
    
    public int getBytesUntilLimit() {
        if (this.currentLimit == Integer.MAX_VALUE) {
            return -1;
        }
        return this.currentLimit - (this.totalBytesRetired + this.bufferPos);
    }
    
    public boolean isCurrentFieldPacked() {
        return this.packedLimit != 0 && this.packedLimit != this.getTotalBytesRead();
    }
    
    public boolean isAtEnd() {
        return this.bufferPos == this.bufferSize && !this.refillBuffer(false);
    }
    
    public int getTotalBytesRead() {
        return this.totalBytesRetired + this.bufferPos;
    }
    
    private boolean refillBuffer(final boolean b) {
        if (this.bufferPos < this.bufferSize) {
            throw new IllegalStateException("refillBuffer() called when buffer wasn't empty.");
        }
        if (this.totalBytesRetired + this.bufferSize == this.currentLimit) {
            if (b) {
                throw ProtobufException.truncatedMessage();
            }
            return false;
        }
        else {
            this.totalBytesRetired += this.bufferSize;
            this.bufferPos = 0;
            this.bufferSize = ((this.input == null) ? -1 : this.input.read(this.buffer));
            if (this.bufferSize == 0 || this.bufferSize < -1) {
                throw new IllegalStateException("InputStream#read(byte[]) returned invalid result: " + this.bufferSize + "\nThe InputStream implementation is buggy.");
            }
            if (this.bufferSize == -1) {
                this.bufferSize = 0;
                if (b) {
                    throw ProtobufException.truncatedMessage();
                }
                return false;
            }
            else {
                this.recomputeBufferSizeAfterLimit();
                final int n = this.totalBytesRetired + this.bufferSize + this.bufferSizeAfterLimit;
                if (n > this.sizeLimit || n < 0) {
                    throw ProtobufException.sizeLimitExceeded();
                }
                return true;
            }
        }
    }
    
    public byte readRawByte() {
        if (this.bufferPos == this.bufferSize) {
            this.refillBuffer(true);
        }
        return this.buffer[this.bufferPos++];
    }
    
    public byte[] readRawBytes(final int n) {
        if (n < 0) {
            throw ProtobufException.negativeSize();
        }
        if (this.totalBytesRetired + this.bufferPos + n > this.currentLimit) {
            this.skipRawBytes(this.currentLimit - this.totalBytesRetired - this.bufferPos);
            throw ProtobufException.truncatedMessage();
        }
        if (n <= this.bufferSize - this.bufferPos) {
            final byte[] array = new byte[n];
            System.arraycopy(this.buffer, this.bufferPos, array, 0, n);
            this.bufferPos += n;
            return array;
        }
        if (n < this.buffer.length) {
            final byte[] array2 = new byte[n];
            int n2 = this.bufferSize - this.bufferPos;
            System.arraycopy(this.buffer, this.bufferPos, array2, 0, n2);
            this.bufferPos = this.bufferSize;
            this.refillBuffer(true);
            while (n - n2 > this.bufferSize) {
                System.arraycopy(this.buffer, 0, array2, n2, this.bufferSize);
                n2 += this.bufferSize;
                this.bufferPos = this.bufferSize;
                this.refillBuffer(true);
            }
            System.arraycopy(this.buffer, 0, array2, n2, n - n2);
            this.bufferPos = n - n2;
            return array2;
        }
        final int bufferPos = this.bufferPos;
        final int bufferSize = this.bufferSize;
        this.totalBytesRetired += this.bufferSize;
        this.bufferPos = 0;
        this.bufferSize = 0;
        int i = n - (bufferSize - bufferPos);
        final ArrayList list = new ArrayList();
        while (i > 0) {
            final byte[] b = new byte[Math.min(i, this.buffer.length)];
            int n3;
            for (int j = 0; j < b.length; j += n3) {
                n3 = ((this.input == null) ? -1 : this.input.read(b, j, b.length - j));
                if (n3 == -1) {
                    throw ProtobufException.truncatedMessage();
                }
                this.totalBytesRetired += n3;
            }
            i -= b.length;
            list.add(b);
        }
        final byte[] array3 = new byte[n];
        int n4 = bufferSize - bufferPos;
        System.arraycopy(this.buffer, bufferPos, array3, 0, n4);
        for (final byte[] array4 : list) {
            System.arraycopy(array4, 0, array3, n4, array4.length);
            n4 += array4.length;
        }
        return array3;
    }
    
    public void skipRawBytes(final int n) {
        if (n < 0) {
            throw ProtobufException.negativeSize();
        }
        if (this.totalBytesRetired + this.bufferPos + n > this.currentLimit) {
            this.skipRawBytes(this.currentLimit - this.totalBytesRetired - this.bufferPos);
            throw ProtobufException.truncatedMessage();
        }
        if (n <= this.bufferSize - this.bufferPos) {
            this.bufferPos += n;
        }
        else {
            int n2 = this.bufferSize - this.bufferPos;
            this.bufferPos = this.bufferSize;
            this.refillBuffer(true);
            while (n - n2 > this.bufferSize) {
                n2 += this.bufferSize;
                this.bufferPos = this.bufferSize;
                this.refillBuffer(true);
            }
            this.bufferPos = n - n2;
        }
    }
    
    @Override
    public <T> int readFieldNumber(final Schema<T> schema) {
        if (this.isAtEnd()) {
            return this.lastTag = 0;
        }
        if (this.isCurrentFieldPacked()) {
            if (this.packedLimit < this.getTotalBytesRead()) {
                throw ProtobufException.misreportedSize();
            }
            return this.lastTag >>> 3;
        }
        else {
            this.packedLimit = 0;
            final int rawVarint32 = this.readRawVarint32();
            final int n = rawVarint32 >>> 3;
            if (n == 0) {
                if (this.decodeNestedMessageAsGroup && 0x7 == (rawVarint32 & 0x7)) {
                    return this.lastTag = 0;
                }
                throw ProtobufException.invalidTag();
            }
            else {
                if (this.decodeNestedMessageAsGroup && 0x4 == (rawVarint32 & 0x7)) {
                    return this.lastTag = 0;
                }
                this.lastTag = rawVarint32;
                return n;
            }
        }
    }
    
    private void checkIfPackedField() {
        if (this.packedLimit == 0 && WireFormat.getTagWireType(this.lastTag) == 2) {
            final int rawVarint32 = this.readRawVarint32();
            if (rawVarint32 < 0) {
                throw ProtobufException.negativeSize();
            }
            this.packedLimit = this.getTotalBytesRead() + rawVarint32;
        }
    }
    
    @Override
    public byte[] readByteArray() {
        final int rawVarint32 = this.readRawVarint32();
        if (rawVarint32 <= this.bufferSize - this.bufferPos && rawVarint32 > 0) {
            final byte[] array = new byte[rawVarint32];
            System.arraycopy(this.buffer, this.bufferPos, array, 0, rawVarint32);
            this.bufferPos += rawVarint32;
            return array;
        }
        return this.readRawBytes(rawVarint32);
    }
    
    @Override
    public <T> void handleUnknownField(final int n, final Schema<T> schema) {
        this.skipField(this.lastTag);
    }
    
    @Override
    public void transferByteRangeTo(final Output output, final boolean b, final int n, final boolean b2) {
        final int rawVarint32 = this.readRawVarint32();
        if (rawVarint32 <= this.bufferSize - this.bufferPos && rawVarint32 > 0) {
            output.writeByteRange(b, n, this.buffer, this.bufferPos, rawVarint32, b2);
            this.bufferPos += rawVarint32;
        }
        else {
            output.writeByteRange(b, n, this.readRawBytes(rawVarint32), 0, rawVarint32, b2);
        }
    }
    
    public int getLastTag() {
        return this.lastTag;
    }
    
    @Override
    public ByteBuffer readByteBuffer() {
        return ByteBuffer.wrap(this.readByteArray());
    }
}
