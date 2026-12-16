// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.internal.io;

import com.fastasyncworldedit.core.util.IOUtil;
import com.sk89q.jnbt.NamedTag;
import java.io.IOException;
import com.sk89q.jnbt.NBTInputStream;
import java.io.InputStream;
import java.io.DataInputStream;

public class FaweInputStream extends DataInputStream
{
    private final InputStream parent;
    private NBTInputStream nbtIn;
    
    public FaweInputStream(final InputStream parent) {
        super(parent);
        this.parent = parent;
    }
    
    public InputStream getParent() {
        return this.parent;
    }
    
    public int readMedium() throws IOException {
        return (this.read() << 16) + (this.read() << 8) + this.read();
    }
    
    public void skipFully(final int num) throws IOException {
        for (long skipped = this.skip(num); skipped != num; skipped += this.skip(num - skipped)) {}
    }
    
    public NamedTag readNBT() throws IOException {
        if (this.nbtIn == null) {
            this.nbtIn = new NBTInputStream(this.parent);
        }
        return this.nbtIn.readNamedTag();
    }
    
    public Object readPrimitive(final Class<?> clazz) throws IOException {
        if (clazz == Long.TYPE || clazz == Long.class) {
            return this.readLong();
        }
        if (clazz == Double.TYPE || clazz == Double.class) {
            return this.readDouble();
        }
        if (clazz == Float.TYPE || clazz == Float.class) {
            return this.readFloat();
        }
        if (clazz == Integer.TYPE || clazz == Integer.class) {
            return this.readInt();
        }
        if (clazz == Short.TYPE || clazz == Short.class) {
            return this.readShort();
        }
        if (clazz == Character.TYPE || clazz == Character.class) {
            return this.readChar();
        }
        if (clazz == Byte.TYPE || clazz == Byte.class) {
            return this.readByte();
        }
        if (clazz == Boolean.TYPE || clazz == Boolean.class) {
            return this.readBoolean();
        }
        throw new UnsupportedOperationException("Unknown class " + clazz);
    }
    
    public final int readVarInt() throws IOException {
        return IOUtil.readVarInt(this);
    }
    
    @Override
    public void close() throws IOException {
        if (this.nbtIn != null) {
            this.nbtIn.close();
        }
        this.parent.close();
    }
}
