// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

import java.util.BitSet;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Completable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Single;

public interface RBitSetRx extends RExpirableRx
{
    Single<Long> getSigned(final int p0, final long p1);
    
    Single<Long> setSigned(final int p0, final long p1, final long p2);
    
    Single<Long> incrementAndGetSigned(final int p0, final long p1, final long p2);
    
    Single<Long> getUnsigned(final int p0, final long p1);
    
    Single<Long> setUnsigned(final int p0, final long p1, final long p2);
    
    Single<Long> incrementAndGetUnsigned(final int p0, final long p1, final long p2);
    
    Single<Byte> getByte(final long p0);
    
    Single<Byte> setByte(final long p0, final byte p1);
    
    Single<Byte> incrementAndGetByte(final long p0, final byte p1);
    
    Single<Short> getShort(final long p0);
    
    Single<Short> setShort(final long p0, final short p1);
    
    Single<Short> incrementAndGetShort(final long p0, final short p1);
    
    Single<Integer> getInteger(final long p0);
    
    Single<Integer> setInteger(final long p0, final int p1);
    
    Single<Integer> incrementAndGetInteger(final long p0, final int p1);
    
    Single<Long> getLong(final long p0);
    
    Single<Long> setLong(final long p0, final long p1);
    
    Single<Long> incrementAndGetLong(final long p0, final long p1);
    
    Single<byte[]> toByteArray();
    
    Single<Long> length();
    
    Completable set(final long p0, final long p1, final boolean p2);
    
    Completable clear(final long p0, final long p1);
    
    Completable set(final BitSet p0);
    
    Completable not();
    
    Completable set(final long p0, final long p1);
    
    Single<Long> size();
    
    Single<Boolean> get(final long p0);
    
    Single<boolean[]> get(final long... p0);
    
    Single<Boolean> set(final long p0);
    
    Single<Boolean> set(final long p0, final boolean p1);
    
    Single<Long> cardinality();
    
    Single<Boolean> clear(final long p0);
    
    Completable clear();
    
    Completable or(final String... p0);
    
    Completable and(final String... p0);
    
    Completable xor(final String... p0);
}
