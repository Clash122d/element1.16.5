// 
// Decompiled by Procyon v0.6.0
// 

package ia.sh.io.protostuff;

import java.nio.ByteBuffer;
import java.io.DataOutput;
import java.io.OutputStream;

public final class ProtobufOutput extends WriteSession implements Output
{
    public static final int LITTLE_ENDIAN_32_SIZE = 4;
    public static final int LITTLE_ENDIAN_64_SIZE = 8;
    
    public ProtobufOutput(final LinkedBuffer linkedBuffer) {
        super(linkedBuffer);
    }
    
    public ProtobufOutput(final LinkedBuffer linkedBuffer, final int n) {
        super(linkedBuffer, n);
    }
    
    @Override
    public ProtobufOutput clear() {
        super.clear();
        return this;
    }
    
    @Override
    public void writeInt32(final int n, final int n2, final boolean b) {
        if (n2 < 0) {
            this.tail = writeTagAndRawVarInt64(WireFormat.makeTag(n, 0), n2, this, this.tail);
        }
        else {
            this.tail = writeTagAndRawVarInt32(WireFormat.makeTag(n, 0), n2, this, this.tail);
        }
    }
    
    @Override
    public void writeUInt32(final int n, final int n2, final boolean b) {
        this.tail = writeTagAndRawVarInt32(WireFormat.makeTag(n, 0), n2, this, this.tail);
    }
    
    @Override
    public void writeSInt32(final int n, final int n2, final boolean b) {
        this.tail = writeTagAndRawVarInt32(WireFormat.makeTag(n, 0), encodeZigZag32(n2), this, this.tail);
    }
    
    @Override
    public void writeFixed32(final int n, final int n2, final boolean b) {
        this.tail = writeTagAndRawLittleEndian32(WireFormat.makeTag(n, 5), n2, this, this.tail);
    }
    
    @Override
    public void writeSFixed32(final int n, final int n2, final boolean b) {
        this.tail = writeTagAndRawLittleEndian32(WireFormat.makeTag(n, 5), n2, this, this.tail);
    }
    
    @Override
    public void writeInt64(final int n, final long n2, final boolean b) {
        this.tail = writeTagAndRawVarInt64(WireFormat.makeTag(n, 0), n2, this, this.tail);
    }
    
    @Override
    public void writeUInt64(final int n, final long n2, final boolean b) {
        this.tail = writeTagAndRawVarInt64(WireFormat.makeTag(n, 0), n2, this, this.tail);
    }
    
    @Override
    public void writeSInt64(final int n, final long n2, final boolean b) {
        this.tail = writeTagAndRawVarInt64(WireFormat.makeTag(n, 0), encodeZigZag64(n2), this, this.tail);
    }
    
    @Override
    public void writeFixed64(final int n, final long n2, final boolean b) {
        this.tail = writeTagAndRawLittleEndian64(WireFormat.makeTag(n, 1), n2, this, this.tail);
    }
    
    @Override
    public void writeSFixed64(final int n, final long n2, final boolean b) {
        this.tail = writeTagAndRawLittleEndian64(WireFormat.makeTag(n, 1), n2, this, this.tail);
    }
    
    @Override
    public void writeFloat(final int n, final float n2, final boolean b) {
        this.tail = writeTagAndRawLittleEndian32(WireFormat.makeTag(n, 5), Float.floatToRawIntBits(n2), this, this.tail);
    }
    
    @Override
    public void writeDouble(final int n, final double n2, final boolean b) {
        this.tail = writeTagAndRawLittleEndian64(WireFormat.makeTag(n, 1), Double.doubleToRawLongBits(n2), this, this.tail);
    }
    
    @Override
    public void writeBool(final int n, final boolean b, final boolean b2) {
        this.tail = writeTagAndRawVarInt32(WireFormat.makeTag(n, 0), b ? 1 : 0, this, this.tail);
    }
    
    @Override
    public void writeEnum(final int n, final int n2, final boolean b) {
        this.writeInt32(n, n2, b);
    }
    
    @Override
    public void writeString(final int n, final CharSequence charSequence, final boolean b) {
        this.tail = StringSerializer.writeUTF8VarDelimited(charSequence, this, writeRawVarInt32(WireFormat.makeTag(n, 2), this, this.tail));
    }
    
    @Override
    public void writeBytes(final int n, final ByteString byteString, final boolean b) {
        this.writeByteArray(n, byteString.getBytes(), b);
    }
    
    @Override
    public void writeByteArray(final int n, final byte[] array, final boolean b) {
        this.tail = writeTagAndByteArray(WireFormat.makeTag(n, 2), array, 0, array.length, this, this.tail);
    }
    
    @Override
    public void writeByteRange(final boolean b, final int n, final byte[] array, final int n2, final int n3, final boolean b2) {
        this.tail = writeTagAndByteArray(WireFormat.makeTag(n, 2), array, n2, n3, this, this.tail);
    }
    
    @Override
    public <T> void writeObject(final int n, final T t, final Schema<T> schema, final boolean b) {
        LinkedBuffer tail;
        if (n < 16 && this.tail.offset != this.tail.buffer.length) {
            tail = this.tail;
            ++this.size;
            tail.buffer[tail.offset++] = (byte)WireFormat.makeTag(n, 2);
        }
        else {
            tail = (this.tail = writeRawVarInt32(WireFormat.makeTag(n, 2), this, this.tail));
        }
        final int offset = this.tail.offset;
        final int size = this.size;
        if (offset == tail.buffer.length) {
            final LinkedBuffer linkedBuffer = new LinkedBuffer(this.nextBufferSize);
            this.tail = linkedBuffer;
            schema.writeTo(this, t);
            final int n2 = this.size - size;
            final byte[] array = new byte[computeRawVarint32Size(n2)];
            writeRawVarInt32(n2, array, 0);
            this.size += array.length;
            new LinkedBuffer(array, 0, array.length, tail).next = linkedBuffer;
            return;
        }
        final LinkedBuffer linkedBuffer2 = tail;
        ++linkedBuffer2.offset;
        ++this.size;
        schema.writeTo(this, t);
        final int n3 = this.size - size - 1;
        if (n3 < 128) {
            tail.buffer[offset] = (byte)n3;
            return;
        }
        final LinkedBuffer linkedBuffer3 = new LinkedBuffer(tail.buffer, offset + 1, tail.offset);
        if (tail == this.tail) {
            this.tail = linkedBuffer3;
        }
        else {
            linkedBuffer3.next = tail.next;
        }
        tail.offset = offset;
        final byte[] array2 = new byte[computeRawVarint32Size(n3)];
        writeRawVarInt32(n3, array2, 0);
        this.size += array2.length - 1;
        new LinkedBuffer(array2, 0, array2.length, tail).next = linkedBuffer3;
    }
    
    public static LinkedBuffer writeRawVarInt32(int n, final WriteSession writeSession, LinkedBuffer linkedBuffer) {
        final int computeRawVarint32Size = computeRawVarint32Size(n);
        if (linkedBuffer.offset + computeRawVarint32Size > linkedBuffer.buffer.length) {
            linkedBuffer = new LinkedBuffer(writeSession.nextBufferSize, linkedBuffer);
        }
        final byte[] buffer = linkedBuffer.buffer;
        int offset = linkedBuffer.offset;
        final LinkedBuffer linkedBuffer2 = linkedBuffer;
        linkedBuffer2.offset += computeRawVarint32Size;
        writeSession.size += computeRawVarint32Size;
        if (computeRawVarint32Size == 1) {
            buffer[offset] = (byte)n;
        }
        else {
            for (int i = 0; i < computeRawVarint32Size - 1; ++i, n >>>= 7) {
                buffer[offset++] = (byte)((n & 0x7F) | 0x80);
            }
            buffer[offset] = (byte)n;
        }
        return linkedBuffer;
    }
    
    public static LinkedBuffer writeTagAndLinkedBuffer(final int n, final LinkedBuffer next, final WriteSession writeSession, LinkedBuffer writeTagAndRawVarInt32) {
        final int n2 = next.offset - next.start;
        if (n2 == 0) {
            return writeTagAndRawVarInt32(n, n2, writeSession, writeTagAndRawVarInt32);
        }
        writeTagAndRawVarInt32 = writeTagAndRawVarInt32(n, n2, writeSession, writeTagAndRawVarInt32);
        writeTagAndRawVarInt32.next = next;
        return (writeTagAndRawVarInt32.buffer.length - writeTagAndRawVarInt32.offset == 0) ? new LinkedBuffer(writeSession.nextBufferSize, next) : new LinkedBuffer(writeTagAndRawVarInt32, next);
    }
    
    public static LinkedBuffer writeTagAndByteArray(final int n, final byte[] array, final int n2, final int n3, final WriteSession writeSession, LinkedBuffer writeTagAndRawVarInt32) {
        if (n3 == 0) {
            return writeTagAndRawVarInt32(n, n3, writeSession, writeTagAndRawVarInt32);
        }
        writeTagAndRawVarInt32 = writeTagAndRawVarInt32(n, n3, writeSession, writeTagAndRawVarInt32);
        writeSession.size += n3;
        final int n4 = writeTagAndRawVarInt32.buffer.length - writeTagAndRawVarInt32.offset;
        if (n3 <= n4) {
            System.arraycopy(array, n2, writeTagAndRawVarInt32.buffer, writeTagAndRawVarInt32.offset, n3);
            final LinkedBuffer linkedBuffer = writeTagAndRawVarInt32;
            linkedBuffer.offset += n3;
            return writeTagAndRawVarInt32;
        }
        if (n4 + writeSession.nextBufferSize >= n3) {
            System.arraycopy(array, n2, writeTagAndRawVarInt32.buffer, writeTagAndRawVarInt32.offset, n4);
            final LinkedBuffer linkedBuffer2 = writeTagAndRawVarInt32;
            linkedBuffer2.offset += n4;
            writeTagAndRawVarInt32 = new LinkedBuffer(writeSession.nextBufferSize, writeTagAndRawVarInt32);
            final int n5 = n3 - n4;
            System.arraycopy(array, n2 + n4, writeTagAndRawVarInt32.buffer, 0, n5);
            final LinkedBuffer linkedBuffer3 = writeTagAndRawVarInt32;
            linkedBuffer3.offset += n5;
            return writeTagAndRawVarInt32;
        }
        if (n4 == 0) {
            return new LinkedBuffer(writeSession.nextBufferSize, new LinkedBuffer(array, n2, n2 + n3, writeTagAndRawVarInt32));
        }
        return new LinkedBuffer(writeTagAndRawVarInt32, new LinkedBuffer(array, n2, n2 + n3, writeTagAndRawVarInt32));
    }
    
    public static LinkedBuffer writeTagAndRawVarInt32(int n, int n2, final WriteSession writeSession, LinkedBuffer linkedBuffer) {
        final int computeRawVarint32Size = computeRawVarint32Size(n);
        final int computeRawVarint32Size2 = computeRawVarint32Size(n2);
        final int n3 = computeRawVarint32Size + computeRawVarint32Size2;
        if (linkedBuffer.offset + n3 > linkedBuffer.buffer.length) {
            linkedBuffer = new LinkedBuffer(writeSession.nextBufferSize, linkedBuffer);
        }
        final byte[] buffer = linkedBuffer.buffer;
        int offset = linkedBuffer.offset;
        final LinkedBuffer linkedBuffer2 = linkedBuffer;
        linkedBuffer2.offset += n3;
        writeSession.size += n3;
        if (computeRawVarint32Size == 1) {
            buffer[offset++] = (byte)n;
        }
        else {
            for (int i = 0; i < computeRawVarint32Size - 1; ++i, n >>>= 7) {
                buffer[offset++] = (byte)((n & 0x7F) | 0x80);
            }
            buffer[offset++] = (byte)n;
        }
        if (computeRawVarint32Size2 == 1) {
            buffer[offset] = (byte)n2;
        }
        else {
            for (int j = 0; j < computeRawVarint32Size2 - 1; ++j, n2 >>>= 7) {
                buffer[offset++] = (byte)((n2 & 0x7F) | 0x80);
            }
            buffer[offset] = (byte)n2;
        }
        return linkedBuffer;
    }
    
    public static LinkedBuffer writeTagAndRawVarInt64(int n, long n2, final WriteSession writeSession, LinkedBuffer linkedBuffer) {
        final int computeRawVarint32Size = computeRawVarint32Size(n);
        final int computeRawVarint64Size = computeRawVarint64Size(n2);
        final int n3 = computeRawVarint32Size + computeRawVarint64Size;
        if (linkedBuffer.offset + n3 > linkedBuffer.buffer.length) {
            linkedBuffer = new LinkedBuffer(writeSession.nextBufferSize, linkedBuffer);
        }
        final byte[] buffer = linkedBuffer.buffer;
        int offset = linkedBuffer.offset;
        final LinkedBuffer linkedBuffer2 = linkedBuffer;
        linkedBuffer2.offset += n3;
        writeSession.size += n3;
        if (computeRawVarint32Size == 1) {
            buffer[offset++] = (byte)n;
        }
        else {
            for (int i = 0; i < computeRawVarint32Size - 1; ++i, n >>>= 7) {
                buffer[offset++] = (byte)((n & 0x7F) | 0x80);
            }
            buffer[offset++] = (byte)n;
        }
        if (computeRawVarint64Size == 1) {
            buffer[offset] = (byte)n2;
        }
        else {
            for (int j = 0; j < computeRawVarint64Size - 1; ++j, n2 >>>= 7) {
                buffer[offset++] = (byte)(((int)n2 & 0x7F) | 0x80);
            }
            buffer[offset] = (byte)n2;
        }
        return linkedBuffer;
    }
    
    public static LinkedBuffer writeTagAndRawLittleEndian32(int n, final int n2, final WriteSession writeSession, LinkedBuffer linkedBuffer) {
        final int computeRawVarint32Size = computeRawVarint32Size(n);
        final int n3 = computeRawVarint32Size + 4;
        if (linkedBuffer.offset + n3 > linkedBuffer.buffer.length) {
            linkedBuffer = new LinkedBuffer(writeSession.nextBufferSize, linkedBuffer);
        }
        final byte[] buffer = linkedBuffer.buffer;
        int offset = linkedBuffer.offset;
        final LinkedBuffer linkedBuffer2 = linkedBuffer;
        linkedBuffer2.offset += n3;
        writeSession.size += n3;
        if (computeRawVarint32Size == 1) {
            buffer[offset++] = (byte)n;
        }
        else {
            for (int i = 0; i < computeRawVarint32Size - 1; ++i, n >>>= 7) {
                buffer[offset++] = (byte)((n & 0x7F) | 0x80);
            }
            buffer[offset++] = (byte)n;
        }
        writeRawLittleEndian32(n2, buffer, offset);
        return linkedBuffer;
    }
    
    public static LinkedBuffer writeTagAndRawLittleEndian64(int n, final long n2, final WriteSession writeSession, LinkedBuffer linkedBuffer) {
        final int computeRawVarint32Size = computeRawVarint32Size(n);
        final int n3 = computeRawVarint32Size + 8;
        if (linkedBuffer.offset + n3 > linkedBuffer.buffer.length) {
            linkedBuffer = new LinkedBuffer(writeSession.nextBufferSize, linkedBuffer);
        }
        final byte[] buffer = linkedBuffer.buffer;
        int offset = linkedBuffer.offset;
        final LinkedBuffer linkedBuffer2 = linkedBuffer;
        linkedBuffer2.offset += n3;
        writeSession.size += n3;
        if (computeRawVarint32Size == 1) {
            buffer[offset++] = (byte)n;
        }
        else {
            for (int i = 0; i < computeRawVarint32Size - 1; ++i, n >>>= 7) {
                buffer[offset++] = (byte)((n & 0x7F) | 0x80);
            }
            buffer[offset++] = (byte)n;
        }
        writeRawLittleEndian64(n2, buffer, offset);
        return linkedBuffer;
    }
    
    public static void writeRawVarInt32(int n, final byte[] array, int n2) {
        while ((n & 0xFFFFFF80) != 0x0) {
            array[n2++] = (byte)((n & 0x7F) | 0x80);
            n >>>= 7;
        }
        array[n2] = (byte)n;
    }
    
    public static void writeRawVarInt32Bytes(final OutputStream outputStream, int n) {
        while ((n & 0xFFFFFF80) != 0x0) {
            outputStream.write((n & 0x7F) | 0x80);
            n >>>= 7;
        }
        outputStream.write(n);
    }
    
    public static void writeRawVarInt32Bytes(final DataOutput dataOutput, int n) {
        while ((n & 0xFFFFFF80) != 0x0) {
            dataOutput.write((n & 0x7F) | 0x80);
            n >>>= 7;
        }
        dataOutput.write(n);
    }
    
    public static byte[] getTagAndRawVarInt32Bytes(int n, int n2) {
        final int computeRawVarint32Size = computeRawVarint32Size(n);
        final int computeRawVarint32Size2 = computeRawVarint32Size(n2);
        int n3 = 0;
        final byte[] array = new byte[computeRawVarint32Size + computeRawVarint32Size2];
        if (computeRawVarint32Size == 1) {
            array[n3++] = (byte)n;
        }
        else {
            for (int i = 0; i < computeRawVarint32Size - 1; ++i, n >>>= 7) {
                array[n3++] = (byte)((n & 0x7F) | 0x80);
            }
            array[n3++] = (byte)n;
        }
        if (computeRawVarint32Size2 == 1) {
            array[n3] = (byte)n2;
        }
        else {
            for (int j = 0; j < computeRawVarint32Size2 - 1; ++j, n2 >>>= 7) {
                array[n3++] = (byte)((n2 & 0x7F) | 0x80);
            }
            array[n3] = (byte)n2;
        }
        return array;
    }
    
    public static byte[] getTagAndRawVarInt64Bytes(int n, long n2) {
        final int computeRawVarint32Size = computeRawVarint32Size(n);
        final int computeRawVarint64Size = computeRawVarint64Size(n2);
        int n3 = 0;
        final byte[] array = new byte[computeRawVarint32Size + computeRawVarint64Size];
        if (computeRawVarint32Size == 1) {
            array[n3++] = (byte)n;
        }
        else {
            for (int i = 0; i < computeRawVarint32Size - 1; ++i, n >>>= 7) {
                array[n3++] = (byte)((n & 0x7F) | 0x80);
            }
            array[n3++] = (byte)n;
        }
        if (computeRawVarint64Size == 1) {
            array[n3] = (byte)n2;
        }
        else {
            for (int j = 0; j < computeRawVarint64Size - 1; ++j, n2 >>>= 7) {
                array[n3++] = (byte)(((int)n2 & 0x7F) | 0x80);
            }
            array[n3] = (byte)n2;
        }
        return array;
    }
    
    public static byte[] getTagAndRawLittleEndian32Bytes(int n, final int n2) {
        final int computeRawVarint32Size = computeRawVarint32Size(n);
        int n3 = 0;
        final byte[] array = new byte[computeRawVarint32Size + 4];
        if (computeRawVarint32Size == 1) {
            array[n3++] = (byte)n;
        }
        else {
            for (int i = 0; i < computeRawVarint32Size - 1; ++i, n >>>= 7) {
                array[n3++] = (byte)((n & 0x7F) | 0x80);
            }
            array[n3++] = (byte)n;
        }
        writeRawLittleEndian32(n2, array, n3);
        return array;
    }
    
    public static byte[] getTagAndRawLittleEndian64Bytes(int n, final long n2) {
        final int computeRawVarint32Size = computeRawVarint32Size(n);
        int n3 = 0;
        final byte[] array = new byte[computeRawVarint32Size + 8];
        if (computeRawVarint32Size == 1) {
            array[n3++] = (byte)n;
        }
        else {
            for (int i = 0; i < computeRawVarint32Size - 1; ++i, n >>>= 7) {
                array[n3++] = (byte)((n & 0x7F) | 0x80);
            }
            array[n3++] = (byte)n;
        }
        writeRawLittleEndian64(n2, array, n3);
        return array;
    }
    
    public static int writeRawLittleEndian32(final int n, final byte[] array, int n2) {
        if (array.length - n2 < 4) {
            throw new IllegalArgumentException("buffer capacity not enough.");
        }
        array[n2++] = (byte)(n & 0xFF);
        array[n2++] = (byte)(n >> 8 & 0xFF);
        array[n2++] = (byte)(n >> 16 & 0xFF);
        array[n2] = (byte)(n >> 24 & 0xFF);
        return 4;
    }
    
    public static int writeRawLittleEndian64(final long n, final byte[] array, int n2) {
        if (array.length - n2 < 8) {
            throw new IllegalArgumentException("buffer capacity not enough.");
        }
        array[n2++] = (byte)(n & 0xFFL);
        array[n2++] = (byte)(n >> 8 & 0xFFL);
        array[n2++] = (byte)(n >> 16 & 0xFFL);
        array[n2++] = (byte)(n >> 24 & 0xFFL);
        array[n2++] = (byte)(n >> 32 & 0xFFL);
        array[n2++] = (byte)(n >> 40 & 0xFFL);
        array[n2++] = (byte)(n >> 48 & 0xFFL);
        array[n2] = (byte)(n >> 56 & 0xFFL);
        return 8;
    }
    
    public static byte[] getRawVarInt32Bytes(int n) {
        final int computeRawVarint32Size = computeRawVarint32Size(n);
        if (computeRawVarint32Size == 1) {
            return new byte[] { (byte)n };
        }
        int n2 = 0;
        final byte[] array = new byte[computeRawVarint32Size];
        for (int i = 0; i < computeRawVarint32Size - 1; ++i, n >>>= 7) {
            array[n2++] = (byte)((n & 0x7F) | 0x80);
        }
        array[n2] = (byte)n;
        return array;
    }
    
    public static int computeRawVarint32Size(final int n) {
        if ((n & 0xFFFFFF80) == 0x0) {
            return 1;
        }
        if ((n & 0xFFFFC000) == 0x0) {
            return 2;
        }
        if ((n & 0xFFE00000) == 0x0) {
            return 3;
        }
        if ((n & 0xF0000000) == 0x0) {
            return 4;
        }
        return 5;
    }
    
    public static int computeRawVarint64Size(final long n) {
        if ((n & 0xFFFFFFFFFFFFFF80L) == 0x0L) {
            return 1;
        }
        if ((n & 0xFFFFFFFFFFFFC000L) == 0x0L) {
            return 2;
        }
        if ((n & 0xFFFFFFFFFFE00000L) == 0x0L) {
            return 3;
        }
        if ((n & 0xFFFFFFFFF0000000L) == 0x0L) {
            return 4;
        }
        if ((n & 0xFFFFFFF800000000L) == 0x0L) {
            return 5;
        }
        if ((n & 0xFFFFFC0000000000L) == 0x0L) {
            return 6;
        }
        if ((n & 0xFFFE000000000000L) == 0x0L) {
            return 7;
        }
        if ((n & 0xFF00000000000000L) == 0x0L) {
            return 8;
        }
        if ((n & Long.MIN_VALUE) == 0x0L) {
            return 9;
        }
        return 10;
    }
    
    public static int encodeZigZag32(final int n) {
        return n << 1 ^ n >> 31;
    }
    
    public static long encodeZigZag64(final long n) {
        return n << 1 ^ n >> 63;
    }
    
    @Override
    public void writeBytes(final int n, final ByteBuffer byteBuffer, final boolean b) {
        this.writeByteRange(false, n, byteBuffer.array(), byteBuffer.arrayOffset() + byteBuffer.position(), byteBuffer.remaining(), b);
    }
}
