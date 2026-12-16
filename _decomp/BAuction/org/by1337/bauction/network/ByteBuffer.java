// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.bauction.network;

import java.util.Iterator;
import java.util.ArrayList;
import java.util.List;
import java.nio.charset.StandardCharsets;
import java.util.UUID;

public class ByteBuffer
{
    private final Buffer buffer;
    
    public ByteBuffer(final byte[] arr) {
        this.buffer = new ReadBuffer(arr);
    }
    
    public ByteBuffer(final Buffer buffer) {
        this.buffer = buffer;
    }
    
    public ByteBuffer() {
        this.buffer = new WriteBuffer();
    }
    
    public void writeByte(final byte b) {
        this.buffer.write(b);
    }
    
    public void writeByte(final int b) {
        this.writeByte((byte)b);
    }
    
    public void writeDouble(final double b) {
        this.writeVarLong(Double.doubleToRawLongBits(b));
    }
    
    public double readDouble() {
        return Double.longBitsToDouble(this.readVarLong());
    }
    
    public long readVarLong() {
        long var1 = 0L;
        int var2 = 0;
        byte var3;
        do {
            var3 = this.readByte();
            var1 |= (long)(var3 & 0x7F) << var2++ * 7;
            if (var2 > 10) {
                throw new RuntimeException("VarLong too big");
            }
        } while ((var3 & 0x80) == 0x80);
        return var1;
    }
    
    public int readVarInt() {
        int var1 = 0;
        int var2 = 0;
        byte var3;
        do {
            var3 = this.readByte();
            var1 |= (var3 & 0x7F) << var2++ * 7;
            if (var2 > 5) {
                throw new RuntimeException("VarInt too big");
            }
        } while ((var3 & 0x80) == 0x80);
        return var1;
    }
    
    public void writeVarLong(long l) {
        while ((l & 0xFFFFFFFFFFFFFF80L) != 0x0L) {
            this.writeByte((int)(l & 0x7FL) | 0x80);
            l >>>= 7;
        }
        this.writeByte((int)l);
    }
    
    public void writeVarInt(int i) {
        while ((i & 0xFFFFFF80) != 0x0) {
            this.writeByte((i & 0x7F) | 0x80);
            i >>>= 7;
        }
        this.writeByte(i);
    }
    
    public void writeUUID(final UUID uuid) {
        this.writeVarLong(uuid.getMostSignificantBits());
        this.writeVarLong(uuid.getLeastSignificantBits());
    }
    
    public UUID readUUID() {
        return new UUID(this.readVarLong(), this.readVarLong());
    }
    
    public void writeShort(final int value) {
        this.buffer.write((byte)(value >>> 8));
        this.buffer.write((byte)value);
    }
    
    public short readShort() {
        final int ch1 = this.readByte();
        final int ch2 = this.readByte();
        return (short)((ch1 << 8) + ch2);
    }
    
    public void writeUtf(final String string) {
        final byte[] bytes = string.getBytes(StandardCharsets.UTF_8);
        this.writeVarInt(bytes.length);
        this.writeBytes(bytes);
    }
    
    public String readUtf() {
        final int len = this.readVarInt();
        final byte[] arr = new byte[len];
        this.readBytes(arr);
        return new String(arr, StandardCharsets.UTF_8);
    }
    
    public void readBytes(final byte[] arr) {
        for (int i = 0; i < arr.length; ++i) {
            arr[i] = this.readByte();
        }
    }
    
    public void writeBytes(final byte[] bytes) {
        for (final byte b : bytes) {
            this.writeByte(b);
        }
    }
    
    public void writeFloat(final float f) {
        this.writeVarInt(Float.floatToRawIntBits(f));
    }
    
    public float readFloat() {
        return Float.intBitsToFloat(this.readVarInt());
    }
    
    public byte readByte() {
        return this.buffer.next();
    }
    
    public byte[] toByteArray() {
        return this.buffer.toByteArray();
    }
    
    public int readableBytes() {
        return this.buffer.readableBytes();
    }
    
    private class WriteBuffer implements Buffer
    {
        private int pos;
        private final List<Byte> bytes;
        
        private WriteBuffer() {
            this.pos = 0;
            this.bytes = new ArrayList<Byte>();
        }
        
        @Override
        public byte next() {
            throw new UnsupportedOperationException();
        }
        
        @Override
        public int pos() {
            return this.pos;
        }
        
        @Override
        public int readableBytes() {
            return this.bytes.size();
        }
        
        @Override
        public byte[] toByteArray() {
            final byte[] arr = new byte[this.bytes.size()];
            int x = 0;
            for (final Byte b : this.bytes) {
                arr[x] = b;
                ++x;
            }
            return arr;
        }
        
        @Override
        public void write(final byte b) {
            this.bytes.add(b);
        }
    }
    
    private class ReadBuffer implements Buffer
    {
        private final byte[] source;
        private int pos;
        
        private ReadBuffer(final byte[] source) {
            this.pos = 0;
            this.source = source;
        }
        
        @Override
        public byte next() {
            return this.source[this.pos++];
        }
        
        @Override
        public int pos() {
            return this.pos;
        }
        
        @Override
        public int readableBytes() {
            return this.source.length - this.pos;
        }
        
        @Override
        public byte[] toByteArray() {
            return this.source;
        }
        
        @Override
        public void write(final byte b) {
            throw new UnsupportedOperationException("only read!");
        }
    }
    
    public interface Buffer
    {
        byte next();
        
        int pos();
        
        int readableBytes();
        
        byte[] toByteArray();
        
        void write(final byte b);
    }
}
