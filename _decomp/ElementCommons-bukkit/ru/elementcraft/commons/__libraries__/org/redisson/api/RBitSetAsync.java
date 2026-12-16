// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

import java.util.BitSet;

public interface RBitSetAsync extends RExpirableAsync
{
    RFuture<Long> getSignedAsync(final int p0, final long p1);
    
    RFuture<Long> setSignedAsync(final int p0, final long p1, final long p2);
    
    RFuture<Long> incrementAndGetSignedAsync(final int p0, final long p1, final long p2);
    
    RFuture<Long> getUnsignedAsync(final int p0, final long p1);
    
    RFuture<Long> setUnsignedAsync(final int p0, final long p1, final long p2);
    
    RFuture<Long> incrementAndGetUnsignedAsync(final int p0, final long p1, final long p2);
    
    RFuture<Byte> getByteAsync(final long p0);
    
    RFuture<Byte> setByteAsync(final long p0, final byte p1);
    
    RFuture<Byte> incrementAndGetByteAsync(final long p0, final byte p1);
    
    RFuture<Short> getShortAsync(final long p0);
    
    RFuture<Short> setShortAsync(final long p0, final short p1);
    
    RFuture<Short> incrementAndGetShortAsync(final long p0, final short p1);
    
    RFuture<Integer> getIntegerAsync(final long p0);
    
    RFuture<Integer> setIntegerAsync(final long p0, final int p1);
    
    RFuture<Integer> incrementAndGetIntegerAsync(final long p0, final int p1);
    
    RFuture<Long> getLongAsync(final long p0);
    
    RFuture<Long> setLongAsync(final long p0, final long p1);
    
    RFuture<Long> incrementAndGetLongAsync(final long p0, final long p1);
    
    RFuture<byte[]> toByteArrayAsync();
    
    RFuture<Long> lengthAsync();
    
    RFuture<Void> setAsync(final long p0, final long p1, final boolean p2);
    
    RFuture<Void> clearAsync(final long p0, final long p1);
    
    RFuture<Void> setAsync(final BitSet p0);
    
    RFuture<Void> notAsync();
    
    RFuture<Void> setAsync(final long p0, final long p1);
    
    RFuture<Long> sizeAsync();
    
    RFuture<Boolean> getAsync(final long p0);
    
    RFuture<boolean[]> getAsync(final long... p0);
    
    RFuture<Boolean> setAsync(final long p0);
    
    RFuture<Boolean> setAsync(final long p0, final boolean p1);
    
    RFuture<Void> setAsync(final long[] p0, final boolean p1);
    
    RFuture<Long> cardinalityAsync();
    
    RFuture<Boolean> clearAsync(final long p0);
    
    RFuture<Void> clearAsync();
    
    RFuture<Void> orAsync(final String... p0);
    
    RFuture<Void> andAsync(final String... p0);
    
    RFuture<Void> xorAsync(final String... p0);
}
