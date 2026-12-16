// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.internal.io;

import com.sk89q.jnbt.Tag;
import java.io.IOException;
import com.sk89q.jnbt.NBTOutputStream;
import java.io.OutputStream;
import java.io.DataOutputStream;

public class FaweOutputStream extends DataOutputStream
{
    private final OutputStream parent;
    private NBTOutputStream nbtOut;
    
    public FaweOutputStream(final OutputStream parent) {
        super(parent);
        this.parent = parent;
    }
    
    public OutputStream getParent() {
        return this.parent;
    }
    
    public void write(final int b, final int amount) throws IOException {
        for (int i = 0; i < amount; ++i) {
            this.write(b);
        }
    }
    
    public void writeShort(final short s) throws IOException {
        this.write((byte)(s >>> 8));
        this.write((byte)s);
    }
    
    public void writeMedium(final int m) throws IOException {
        this.write((byte)(m >>> 16));
        this.write((byte)(m >>> 8));
        this.write((byte)m);
    }
    
    public void writeVarInt(int i) throws IOException {
        while ((i & 0xFFFFFF80) != 0x0) {
            this.writeByte((i & 0x7F) | 0x80);
            i >>>= 7;
        }
        this.writeByte(i);
    }
    
    public void write(final long[] data) throws IOException {
        this.writeVarInt(data.length);
        for (final long datum : data) {
            this.writeLong(datum);
        }
    }
    
    public void writeNBT(final String name, final Tag tag) throws IOException {
        if (this.nbtOut == null) {
            this.nbtOut = new NBTOutputStream(this.parent);
        }
        this.nbtOut.writeNamedTag(name, tag);
    }
    
    public void writePrimitive(final Object value) throws IOException {
        final Class<?> clazz = value.getClass();
        if (clazz == Long.TYPE || clazz == Long.class) {
            this.writeLong((long)value);
        }
        else if (clazz == Double.TYPE || clazz == Double.class) {
            this.writeDouble((double)value);
        }
        else if (clazz == Float.TYPE || clazz == Float.class) {
            this.writeFloat((float)value);
        }
        else if (clazz == Integer.TYPE || clazz == Integer.class) {
            this.writeInt((int)value);
        }
        else if (clazz == Short.TYPE || clazz == Short.class) {
            this.writeShort((short)value);
        }
        else if (clazz == Character.TYPE || clazz == Character.class) {
            this.writeChar((char)value);
        }
        else if (clazz == Byte.TYPE || clazz == Byte.class) {
            this.writeByte((byte)value);
        }
        else {
            if (clazz != Boolean.TYPE && clazz != Boolean.class) {
                throw new UnsupportedOperationException("Unknown class " + clazz);
            }
            this.writeBoolean((boolean)value);
        }
    }
    
    @Override
    public void close() throws IOException {
        if (this.nbtOut != null) {
            this.nbtOut.close();
        }
        this.parent.close();
    }
}
