// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

import java.util.BitSet;

public interface RBitSet extends RExpirable, RBitSetAsync
{
    long getSigned(final int p0, final long p1);
    
    long setSigned(final int p0, final long p1, final long p2);
    
    long incrementAndGetSigned(final int p0, final long p1, final long p2);
    
    long getUnsigned(final int p0, final long p1);
    
    long setUnsigned(final int p0, final long p1, final long p2);
    
    long incrementAndGetUnsigned(final int p0, final long p1, final long p2);
    
    byte getByte(final long p0);
    
    byte setByte(final long p0, final byte p1);
    
    byte incrementAndGetByte(final long p0, final byte p1);
    
    short getShort(final long p0);
    
    short setShort(final long p0, final short p1);
    
    short incrementAndGetShort(final long p0, final short p1);
    
    int getInteger(final long p0);
    
    int setInteger(final long p0, final int p1);
    
    int incrementAndGetInteger(final long p0, final int p1);
    
    long getLong(final long p0);
    
    long setLong(final long p0, final long p1);
    
    long incrementAndGetLong(final long p0, final long p1);
    
    long length();
    
    void set(final long p0, final long p1, final boolean p2);
    
    void clear(final long p0, final long p1);
    
    void set(final BitSet p0);
    
    void set(final long[] p0, final boolean p1);
    
    void not();
    
    void set(final long p0, final long p1);
    
    long size();
    
    boolean get(final long p0);
    
    boolean[] get(final long... p0);
    
    boolean set(final long p0);
    
    boolean set(final long p0, final boolean p1);
    
    byte[] toByteArray();
    
    long cardinality();
    
    boolean clear(final long p0);
    
    void clear();
    
    BitSet asBitSet();
    
    void or(final String... p0);
    
    void and(final String... p0);
    
    void xor(final String... p0);
}
