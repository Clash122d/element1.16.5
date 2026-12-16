// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.blib.nbt;

public interface NbtByteBuffer
{
    void writeByte(final byte p0);
    
    void writeByte(final int p0);
    
    void writeDouble(final double p0);
    
    double readDouble();
    
    long readVarLong();
    
    int readVarInt();
    
    void writeVarLong(final long p0);
    
    void writeVarInt(final int p0);
    
    void writeShort(final int p0);
    
    short readShort();
    
    void writeUtf(final String p0);
    
    String readUtf();
    
    void writeFloat(final float p0);
    
    float readFloat();
    
    byte readByte();
    
    byte[] toByteArray();
    
    void readBytes(final byte[] p0);
    
    void writeBytes(final byte[] p0);
}
