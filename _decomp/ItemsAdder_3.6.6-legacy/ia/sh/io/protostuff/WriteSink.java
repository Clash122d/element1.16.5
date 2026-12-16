// 
// Decompiled by Procyon v0.6.0
// 

package ia.sh.io.protostuff;

public enum WriteSink
{
    BUFFERED("BUFFERED", 0) {
        WriteSink$1(final String s, final int n) {
        }
        
        @Override
        public LinkedBuffer drain(final WriteSession writeSession, final LinkedBuffer linkedBuffer) {
            return new LinkedBuffer(writeSession.nextBufferSize, linkedBuffer);
        }
        
        @Override
        public LinkedBuffer writeByteArrayB64(final byte[] array, final int n, final int n2, final WriteSession writeSession, final LinkedBuffer linkedBuffer) {
            return B64Code.encode(array, n, n2, writeSession, linkedBuffer);
        }
        
        @Override
        public LinkedBuffer writeByteArray(final byte[] array, final int n, final int n2, final WriteSession writeSession, LinkedBuffer linkedBuffer) {
            if (n2 == 0) {
                return linkedBuffer;
            }
            writeSession.size += n2;
            final int n3 = linkedBuffer.buffer.length - linkedBuffer.offset;
            if (n2 <= n3) {
                System.arraycopy(array, n, linkedBuffer.buffer, linkedBuffer.offset, n2);
                final LinkedBuffer linkedBuffer2 = linkedBuffer;
                linkedBuffer2.offset += n2;
                return linkedBuffer;
            }
            if (n3 + writeSession.nextBufferSize >= n2) {
                System.arraycopy(array, n, linkedBuffer.buffer, linkedBuffer.offset, n3);
                final LinkedBuffer linkedBuffer3 = linkedBuffer;
                linkedBuffer3.offset += n3;
                linkedBuffer = new LinkedBuffer(writeSession.nextBufferSize, linkedBuffer);
                final int n4 = n2 - n3;
                System.arraycopy(array, n + n3, linkedBuffer.buffer, 0, n4);
                final LinkedBuffer linkedBuffer4 = linkedBuffer;
                linkedBuffer4.offset += n4;
                return linkedBuffer;
            }
            if (n3 == 0) {
                return new LinkedBuffer(writeSession.nextBufferSize, new LinkedBuffer(array, n, n + n2, linkedBuffer));
            }
            return new LinkedBuffer(linkedBuffer, new LinkedBuffer(array, n, n + n2, linkedBuffer));
        }
        
        @Override
        public LinkedBuffer writeByte(final byte b, final WriteSession writeSession, LinkedBuffer linkedBuffer) {
            ++writeSession.size;
            if (linkedBuffer.offset == linkedBuffer.buffer.length) {
                linkedBuffer = new LinkedBuffer(writeSession.nextBufferSize, linkedBuffer);
            }
            linkedBuffer.buffer[linkedBuffer.offset++] = b;
            return linkedBuffer;
        }
        
        @Override
        public LinkedBuffer writeInt16(final int n, final WriteSession writeSession, LinkedBuffer linkedBuffer) {
            writeSession.size += 2;
            if (linkedBuffer.offset + 2 > linkedBuffer.buffer.length) {
                linkedBuffer = new LinkedBuffer(writeSession.nextBufferSize, linkedBuffer);
            }
            IntSerializer.writeInt16(n, linkedBuffer.buffer, linkedBuffer.offset);
            final LinkedBuffer linkedBuffer2 = linkedBuffer;
            linkedBuffer2.offset += 2;
            return linkedBuffer;
        }
        
        @Override
        public LinkedBuffer writeInt16LE(final int n, final WriteSession writeSession, LinkedBuffer linkedBuffer) {
            writeSession.size += 2;
            if (linkedBuffer.offset + 2 > linkedBuffer.buffer.length) {
                linkedBuffer = new LinkedBuffer(writeSession.nextBufferSize, linkedBuffer);
            }
            IntSerializer.writeInt16LE(n, linkedBuffer.buffer, linkedBuffer.offset);
            final LinkedBuffer linkedBuffer2 = linkedBuffer;
            linkedBuffer2.offset += 2;
            return linkedBuffer;
        }
        
        @Override
        public LinkedBuffer writeInt32(final int n, final WriteSession writeSession, LinkedBuffer linkedBuffer) {
            writeSession.size += 4;
            if (linkedBuffer.offset + 4 > linkedBuffer.buffer.length) {
                linkedBuffer = new LinkedBuffer(writeSession.nextBufferSize, linkedBuffer);
            }
            IntSerializer.writeInt32(n, linkedBuffer.buffer, linkedBuffer.offset);
            final LinkedBuffer linkedBuffer2 = linkedBuffer;
            linkedBuffer2.offset += 4;
            return linkedBuffer;
        }
        
        @Override
        public LinkedBuffer writeInt64(final long n, final WriteSession writeSession, LinkedBuffer linkedBuffer) {
            writeSession.size += 8;
            if (linkedBuffer.offset + 8 > linkedBuffer.buffer.length) {
                linkedBuffer = new LinkedBuffer(writeSession.nextBufferSize, linkedBuffer);
            }
            IntSerializer.writeInt64(n, linkedBuffer.buffer, linkedBuffer.offset);
            final LinkedBuffer linkedBuffer2 = linkedBuffer;
            linkedBuffer2.offset += 8;
            return linkedBuffer;
        }
        
        @Override
        public LinkedBuffer writeInt32LE(final int n, final WriteSession writeSession, LinkedBuffer linkedBuffer) {
            writeSession.size += 4;
            if (linkedBuffer.offset + 4 > linkedBuffer.buffer.length) {
                linkedBuffer = new LinkedBuffer(writeSession.nextBufferSize, linkedBuffer);
            }
            IntSerializer.writeInt32LE(n, linkedBuffer.buffer, linkedBuffer.offset);
            final LinkedBuffer linkedBuffer2 = linkedBuffer;
            linkedBuffer2.offset += 4;
            return linkedBuffer;
        }
        
        @Override
        public LinkedBuffer writeInt64LE(final long n, final WriteSession writeSession, LinkedBuffer linkedBuffer) {
            writeSession.size += 8;
            if (linkedBuffer.offset + 8 > linkedBuffer.buffer.length) {
                linkedBuffer = new LinkedBuffer(writeSession.nextBufferSize, linkedBuffer);
            }
            IntSerializer.writeInt64LE(n, linkedBuffer.buffer, linkedBuffer.offset);
            final LinkedBuffer linkedBuffer2 = linkedBuffer;
            linkedBuffer2.offset += 8;
            return linkedBuffer;
        }
        
        @Override
        public LinkedBuffer writeVarInt32(int n, final WriteSession writeSession, LinkedBuffer linkedBuffer) {
            while (true) {
                ++writeSession.size;
                if (linkedBuffer.offset == linkedBuffer.buffer.length) {
                    linkedBuffer = new LinkedBuffer(writeSession.nextBufferSize, linkedBuffer);
                }
                if ((n & 0xFFFFFF80) == 0x0) {
                    break;
                }
                linkedBuffer.buffer[linkedBuffer.offset++] = (byte)((n & 0x7F) | 0x80);
                n >>>= 7;
            }
            linkedBuffer.buffer[linkedBuffer.offset++] = (byte)n;
            return linkedBuffer;
        }
        
        @Override
        public LinkedBuffer writeVarInt64(long n, final WriteSession writeSession, LinkedBuffer linkedBuffer) {
            while (true) {
                ++writeSession.size;
                if (linkedBuffer.offset == linkedBuffer.buffer.length) {
                    linkedBuffer = new LinkedBuffer(writeSession.nextBufferSize, linkedBuffer);
                }
                if ((n & 0xFFFFFFFFFFFFFF80L) == 0x0L) {
                    break;
                }
                linkedBuffer.buffer[linkedBuffer.offset++] = (byte)(((int)n & 0x7F) | 0x80);
                n >>>= 7;
            }
            linkedBuffer.buffer[linkedBuffer.offset++] = (byte)n;
            return linkedBuffer;
        }
        
        @Override
        public LinkedBuffer writeStrFromInt(final int n, final WriteSession writeSession, final LinkedBuffer linkedBuffer) {
            return StringSerializer.writeInt(n, writeSession, linkedBuffer);
        }
        
        @Override
        public LinkedBuffer writeStrFromLong(final long n, final WriteSession writeSession, final LinkedBuffer linkedBuffer) {
            return StringSerializer.writeLong(n, writeSession, linkedBuffer);
        }
        
        @Override
        public LinkedBuffer writeStrFromFloat(final float n, final WriteSession writeSession, final LinkedBuffer linkedBuffer) {
            return StringSerializer.writeFloat(n, writeSession, linkedBuffer);
        }
        
        @Override
        public LinkedBuffer writeStrFromDouble(final double n, final WriteSession writeSession, final LinkedBuffer linkedBuffer) {
            return StringSerializer.writeDouble(n, writeSession, linkedBuffer);
        }
        
        @Override
        public LinkedBuffer writeStrAscii(final CharSequence charSequence, final WriteSession writeSession, final LinkedBuffer linkedBuffer) {
            return StringSerializer.writeAscii(charSequence, writeSession, linkedBuffer);
        }
        
        @Override
        public LinkedBuffer writeStrUTF8(final CharSequence charSequence, final WriteSession writeSession, final LinkedBuffer linkedBuffer) {
            return StringSerializer.writeUTF8(charSequence, writeSession, linkedBuffer);
        }
        
        @Override
        public LinkedBuffer writeStrUTF8VarDelimited(final CharSequence charSequence, final WriteSession writeSession, final LinkedBuffer linkedBuffer) {
            return StringSerializer.writeUTF8VarDelimited(charSequence, writeSession, linkedBuffer);
        }
        
        @Override
        public LinkedBuffer writeStrUTF8FixedDelimited(final CharSequence charSequence, final boolean b, final WriteSession writeSession, final LinkedBuffer linkedBuffer) {
            return StringSerializer.writeUTF8FixedDelimited(charSequence, b, writeSession, linkedBuffer);
        }
    }, 
    STREAMED("STREAMED", 1) {
        WriteSink$2(final String s, final int n) {
        }
        
        @Override
        public LinkedBuffer drain(final WriteSession writeSession, final LinkedBuffer linkedBuffer) {
            linkedBuffer.offset = writeSession.flush(linkedBuffer.buffer, linkedBuffer.start, linkedBuffer.offset - linkedBuffer.start);
            return linkedBuffer;
        }
        
        @Override
        public LinkedBuffer writeByteArrayB64(final byte[] array, final int n, final int n2, final WriteSession writeSession, final LinkedBuffer linkedBuffer) {
            return B64Code.sencode(array, n, n2, writeSession, linkedBuffer);
        }
        
        @Override
        public LinkedBuffer writeByteArray(final byte[] array, final int n, final int n2, final WriteSession writeSession, final LinkedBuffer linkedBuffer) {
            if (n2 == 0) {
                return linkedBuffer;
            }
            writeSession.size += n2;
            if (linkedBuffer.offset + n2 > linkedBuffer.buffer.length) {
                linkedBuffer.offset = writeSession.flush(linkedBuffer.buffer, linkedBuffer.start, linkedBuffer.offset - linkedBuffer.start, array, n, n2);
                return linkedBuffer;
            }
            System.arraycopy(array, n, linkedBuffer.buffer, linkedBuffer.offset, n2);
            linkedBuffer.offset += n2;
            return linkedBuffer;
        }
        
        @Override
        public LinkedBuffer writeByte(final byte b, final WriteSession writeSession, final LinkedBuffer linkedBuffer) {
            ++writeSession.size;
            if (linkedBuffer.offset == linkedBuffer.buffer.length) {
                linkedBuffer.offset = writeSession.flush(linkedBuffer.buffer, linkedBuffer.start, linkedBuffer.offset - linkedBuffer.start);
            }
            linkedBuffer.buffer[linkedBuffer.offset++] = b;
            return linkedBuffer;
        }
        
        @Override
        public LinkedBuffer writeInt16(final int n, final WriteSession writeSession, final LinkedBuffer linkedBuffer) {
            writeSession.size += 2;
            if (linkedBuffer.offset + 2 > linkedBuffer.buffer.length) {
                linkedBuffer.offset = writeSession.flush(linkedBuffer.buffer, linkedBuffer.start, linkedBuffer.offset - linkedBuffer.start);
            }
            IntSerializer.writeInt16(n, linkedBuffer.buffer, linkedBuffer.offset);
            linkedBuffer.offset += 2;
            return linkedBuffer;
        }
        
        @Override
        public LinkedBuffer writeInt16LE(final int n, final WriteSession writeSession, final LinkedBuffer linkedBuffer) {
            writeSession.size += 2;
            if (linkedBuffer.offset + 2 > linkedBuffer.buffer.length) {
                linkedBuffer.offset = writeSession.flush(linkedBuffer.buffer, linkedBuffer.start, linkedBuffer.offset - linkedBuffer.start);
            }
            IntSerializer.writeInt16LE(n, linkedBuffer.buffer, linkedBuffer.offset);
            linkedBuffer.offset += 2;
            return linkedBuffer;
        }
        
        @Override
        public LinkedBuffer writeInt32(final int n, final WriteSession writeSession, final LinkedBuffer linkedBuffer) {
            writeSession.size += 4;
            if (linkedBuffer.offset + 4 > linkedBuffer.buffer.length) {
                linkedBuffer.offset = writeSession.flush(linkedBuffer.buffer, linkedBuffer.start, linkedBuffer.offset - linkedBuffer.start);
            }
            IntSerializer.writeInt32(n, linkedBuffer.buffer, linkedBuffer.offset);
            linkedBuffer.offset += 4;
            return linkedBuffer;
        }
        
        @Override
        public LinkedBuffer writeInt64(final long n, final WriteSession writeSession, final LinkedBuffer linkedBuffer) {
            writeSession.size += 8;
            if (linkedBuffer.offset + 8 > linkedBuffer.buffer.length) {
                linkedBuffer.offset = writeSession.flush(linkedBuffer.buffer, linkedBuffer.start, linkedBuffer.offset - linkedBuffer.start);
            }
            IntSerializer.writeInt64(n, linkedBuffer.buffer, linkedBuffer.offset);
            linkedBuffer.offset += 8;
            return linkedBuffer;
        }
        
        @Override
        public LinkedBuffer writeInt32LE(final int n, final WriteSession writeSession, final LinkedBuffer linkedBuffer) {
            writeSession.size += 4;
            if (linkedBuffer.offset + 4 > linkedBuffer.buffer.length) {
                linkedBuffer.offset = writeSession.flush(linkedBuffer.buffer, linkedBuffer.start, linkedBuffer.offset - linkedBuffer.start);
            }
            IntSerializer.writeInt32LE(n, linkedBuffer.buffer, linkedBuffer.offset);
            linkedBuffer.offset += 4;
            return linkedBuffer;
        }
        
        @Override
        public LinkedBuffer writeInt64LE(final long n, final WriteSession writeSession, final LinkedBuffer linkedBuffer) {
            writeSession.size += 8;
            if (linkedBuffer.offset + 8 > linkedBuffer.buffer.length) {
                linkedBuffer.offset = writeSession.flush(linkedBuffer.buffer, linkedBuffer.start, linkedBuffer.offset - linkedBuffer.start);
            }
            IntSerializer.writeInt64LE(n, linkedBuffer.buffer, linkedBuffer.offset);
            linkedBuffer.offset += 8;
            return linkedBuffer;
        }
        
        @Override
        public LinkedBuffer writeVarInt32(int n, final WriteSession writeSession, final LinkedBuffer linkedBuffer) {
            while (true) {
                ++writeSession.size;
                if (linkedBuffer.offset == linkedBuffer.buffer.length) {
                    linkedBuffer.offset = writeSession.flush(linkedBuffer.buffer, linkedBuffer.start, linkedBuffer.offset - linkedBuffer.start);
                }
                if ((n & 0xFFFFFF80) == 0x0) {
                    break;
                }
                linkedBuffer.buffer[linkedBuffer.offset++] = (byte)((n & 0x7F) | 0x80);
                n >>>= 7;
            }
            linkedBuffer.buffer[linkedBuffer.offset++] = (byte)n;
            return linkedBuffer;
        }
        
        @Override
        public LinkedBuffer writeVarInt64(long n, final WriteSession writeSession, final LinkedBuffer linkedBuffer) {
            while (true) {
                ++writeSession.size;
                if (linkedBuffer.offset == linkedBuffer.buffer.length) {
                    linkedBuffer.offset = writeSession.flush(linkedBuffer.buffer, linkedBuffer.start, linkedBuffer.offset - linkedBuffer.start);
                }
                if ((n & 0xFFFFFFFFFFFFFF80L) == 0x0L) {
                    break;
                }
                linkedBuffer.buffer[linkedBuffer.offset++] = (byte)(((int)n & 0x7F) | 0x80);
                n >>>= 7;
            }
            linkedBuffer.buffer[linkedBuffer.offset++] = (byte)n;
            return linkedBuffer;
        }
        
        @Override
        public LinkedBuffer writeStrFromInt(final int n, final WriteSession writeSession, final LinkedBuffer linkedBuffer) {
            return StreamedStringSerializer.writeInt(n, writeSession, linkedBuffer);
        }
        
        @Override
        public LinkedBuffer writeStrFromLong(final long n, final WriteSession writeSession, final LinkedBuffer linkedBuffer) {
            return StreamedStringSerializer.writeLong(n, writeSession, linkedBuffer);
        }
        
        @Override
        public LinkedBuffer writeStrFromFloat(final float n, final WriteSession writeSession, final LinkedBuffer linkedBuffer) {
            return StreamedStringSerializer.writeFloat(n, writeSession, linkedBuffer);
        }
        
        @Override
        public LinkedBuffer writeStrFromDouble(final double n, final WriteSession writeSession, final LinkedBuffer linkedBuffer) {
            return StreamedStringSerializer.writeDouble(n, writeSession, linkedBuffer);
        }
        
        @Override
        public LinkedBuffer writeStrAscii(final CharSequence charSequence, final WriteSession writeSession, final LinkedBuffer linkedBuffer) {
            return StreamedStringSerializer.writeAscii(charSequence, writeSession, linkedBuffer);
        }
        
        @Override
        public LinkedBuffer writeStrUTF8(final CharSequence charSequence, final WriteSession writeSession, final LinkedBuffer linkedBuffer) {
            return StreamedStringSerializer.writeUTF8(charSequence, writeSession, linkedBuffer);
        }
        
        @Override
        public LinkedBuffer writeStrUTF8VarDelimited(final CharSequence charSequence, final WriteSession writeSession, final LinkedBuffer linkedBuffer) {
            return StreamedStringSerializer.writeUTF8VarDelimited(charSequence, writeSession, linkedBuffer);
        }
        
        @Override
        public LinkedBuffer writeStrUTF8FixedDelimited(final CharSequence charSequence, final boolean b, final WriteSession writeSession, final LinkedBuffer linkedBuffer) {
            return StreamedStringSerializer.writeUTF8FixedDelimited(charSequence, b, writeSession, linkedBuffer);
        }
    };
    
    public abstract LinkedBuffer drain(final WriteSession p0, final LinkedBuffer p1);
    
    public final LinkedBuffer writeByteArrayB64(final byte[] array, final WriteSession writeSession, final LinkedBuffer linkedBuffer) {
        return this.writeByteArrayB64(array, 0, array.length, writeSession, linkedBuffer);
    }
    
    public abstract LinkedBuffer writeByteArrayB64(final byte[] p0, final int p1, final int p2, final WriteSession p3, final LinkedBuffer p4);
    
    public final LinkedBuffer writeByteArray(final byte[] array, final WriteSession writeSession, final LinkedBuffer linkedBuffer) {
        return this.writeByteArray(array, 0, array.length, writeSession, linkedBuffer);
    }
    
    public abstract LinkedBuffer writeByteArray(final byte[] p0, final int p1, final int p2, final WriteSession p3, final LinkedBuffer p4);
    
    public abstract LinkedBuffer writeByte(final byte p0, final WriteSession p1, final LinkedBuffer p2);
    
    public abstract LinkedBuffer writeInt32(final int p0, final WriteSession p1, final LinkedBuffer p2);
    
    public abstract LinkedBuffer writeInt64(final long p0, final WriteSession p1, final LinkedBuffer p2);
    
    public final LinkedBuffer writeFloat(final float n, final WriteSession writeSession, final LinkedBuffer linkedBuffer) {
        return this.writeInt32(Float.floatToRawIntBits(n), writeSession, linkedBuffer);
    }
    
    public final LinkedBuffer writeDouble(final double n, final WriteSession writeSession, final LinkedBuffer linkedBuffer) {
        return this.writeInt64(Double.doubleToRawLongBits(n), writeSession, linkedBuffer);
    }
    
    public abstract LinkedBuffer writeInt16(final int p0, final WriteSession p1, final LinkedBuffer p2);
    
    public abstract LinkedBuffer writeInt16LE(final int p0, final WriteSession p1, final LinkedBuffer p2);
    
    public abstract LinkedBuffer writeInt32LE(final int p0, final WriteSession p1, final LinkedBuffer p2);
    
    public abstract LinkedBuffer writeInt64LE(final long p0, final WriteSession p1, final LinkedBuffer p2);
    
    public final LinkedBuffer writeFloatLE(final float n, final WriteSession writeSession, final LinkedBuffer linkedBuffer) {
        return this.writeInt32LE(Float.floatToRawIntBits(n), writeSession, linkedBuffer);
    }
    
    public final LinkedBuffer writeDoubleLE(final double n, final WriteSession writeSession, final LinkedBuffer linkedBuffer) {
        return this.writeInt64LE(Double.doubleToRawLongBits(n), writeSession, linkedBuffer);
    }
    
    public abstract LinkedBuffer writeVarInt32(final int p0, final WriteSession p1, final LinkedBuffer p2);
    
    public abstract LinkedBuffer writeVarInt64(final long p0, final WriteSession p1, final LinkedBuffer p2);
    
    public abstract LinkedBuffer writeStrFromInt(final int p0, final WriteSession p1, final LinkedBuffer p2);
    
    public abstract LinkedBuffer writeStrFromLong(final long p0, final WriteSession p1, final LinkedBuffer p2);
    
    public abstract LinkedBuffer writeStrFromFloat(final float p0, final WriteSession p1, final LinkedBuffer p2);
    
    public abstract LinkedBuffer writeStrFromDouble(final double p0, final WriteSession p1, final LinkedBuffer p2);
    
    public abstract LinkedBuffer writeStrAscii(final CharSequence p0, final WriteSession p1, final LinkedBuffer p2);
    
    public abstract LinkedBuffer writeStrUTF8(final CharSequence p0, final WriteSession p1, final LinkedBuffer p2);
    
    public abstract LinkedBuffer writeStrUTF8VarDelimited(final CharSequence p0, final WriteSession p1, final LinkedBuffer p2);
    
    public abstract LinkedBuffer writeStrUTF8FixedDelimited(final CharSequence p0, final boolean p1, final WriteSession p2, final LinkedBuffer p3);
}
