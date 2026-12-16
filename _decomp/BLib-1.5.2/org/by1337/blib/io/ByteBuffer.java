// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.blib.io;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;
import java.util.Iterator;
import java.util.function.BiConsumer;
import java.util.Collection;
import java.nio.charset.StandardCharsets;
import java.util.UUID;
import org.by1337.blib.nbt.NbtByteBuffer;

public class ByteBuffer implements NbtByteBuffer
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
    
    @Override
    public void writeByte(final byte b) {
        this.buffer.write(b);
    }
    
    @Override
    public void writeByte(final int b) {
        this.writeByte((byte)b);
    }
    
    @Override
    public void writeDouble(final double b) {
        this.writeVarLong(Double.doubleToRawLongBits(b));
    }
    
    @Override
    public double readDouble() {
        return Double.longBitsToDouble(this.readVarLong());
    }
    
    @Override
    public long readVarLong() {
        long value = 0L;
        int shift = 0;
        byte b;
        do {
            b = this.readByte();
            value |= (long)(b & 0x7F) << shift++ * 7;
            if (shift > 10) {
                throw new RuntimeException("VarLong too big");
            }
        } while ((b & 0x80) == 0x80);
        return value;
    }
    
    @Override
    public int readVarInt() {
        int value = 0;
        int shift = 0;
        byte b;
        do {
            b = this.readByte();
            value |= (b & 0x7F) << shift++ * 7;
            if (shift > 5) {
                throw new RuntimeException("VarInt too big");
            }
        } while ((b & 0x80) == 0x80);
        return value;
    }
    
    @Override
    public void writeVarLong(long l) {
        while ((l & 0xFFFFFFFFFFFFFF80L) != 0x0L) {
            this.writeByte((int)(l & 0x7FL) | 0x80);
            l >>>= 7;
        }
        this.writeByte((int)l);
    }
    
    @Override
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
    
    @Override
    public void writeShort(final int value) {
        this.buffer.write((byte)(value >>> 8));
        this.buffer.write((byte)value);
    }
    
    @Override
    public short readShort() {
        final int ch1 = this.readByte();
        final int ch2 = this.readByte();
        return (short)((ch1 << 8) + ch2);
    }
    
    @Override
    public void writeUtf(final String string) {
        final byte[] bytes = string.getBytes(StandardCharsets.UTF_8);
        this.writeVarInt(bytes.length);
        this.writeBytes(bytes);
    }
    
    @Override
    public String readUtf() {
        final int len = this.readVarInt();
        final byte[] arr = new byte[len];
        this.readBytes(arr);
        return new String(arr, StandardCharsets.UTF_8);
    }
    
    public void writeBoolean(final boolean b) {
        this.writeByte(b ? 1 : 0);
    }
    
    public boolean readBoolean() {
        return this.readByte() == 1;
    }
    
    public <T> void writeList(final Collection<T> list, final BiConsumer<ByteBuffer, T> consumer) {
        this.writeVarInt(list.size());
        for (final T t : list) {
            consumer.accept(this, t);
        }
    }
    
    public <T> List<T> readList(final Function<ByteBuffer, T> function) {
        final int size = this.readVarInt();
        final List<T> list = new ArrayList<T>(size);
        for (int i = 0; i < size; ++i) {
            list.add(function.apply(this));
        }
        return list;
    }
    
    public void writeStringList(final Collection<String> list) {
        this.writeList(list, ByteBuffer::writeUtf);
    }
    
    public List<String> readStringList() {
        return this.readList(ByteBuffer::readUtf);
    }
    
    @Override
    public void readBytes(final byte[] arr) {
        for (int i = 0; i < arr.length; ++i) {
            arr[i] = this.readByte();
        }
    }
    
    @Override
    public void writeBytes(final byte[] bytes) {
        for (final byte b : bytes) {
            this.writeByte(b);
        }
    }
    
    @Override
    public void writeFloat(final float f) {
        this.writeVarInt(Float.floatToRawIntBits(f));
    }
    
    @Override
    public float readFloat() {
        return Float.intBitsToFloat(this.readVarInt());
    }
    
    @Override
    public byte readByte() {
        return this.buffer.next();
    }
    
    @Override
    public byte[] toByteArray() {
        return this.buffer.toByteArray();
    }
    
    public int readableBytes() {
        return this.buffer.readableBytes();
    }
    
    private static class WriteBuffer implements Buffer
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
    
    private static class ReadBuffer implements Buffer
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
        
        void write(final byte p0);
    }
}
