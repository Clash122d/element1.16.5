// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

import java.util.BitSet;
import ru.elementcraft.commons.__libraries__.reactor.core.publisher.Mono;

public interface RBitSetReactive extends RExpirableReactive
{
    Mono<Long> getSigned(final int p0, final long p1);
    
    Mono<Long> setSigned(final int p0, final long p1, final long p2);
    
    Mono<Long> incrementAndGetSigned(final int p0, final long p1, final long p2);
    
    Mono<Long> getUnsigned(final int p0, final long p1);
    
    Mono<Long> setUnsigned(final int p0, final long p1, final long p2);
    
    Mono<Long> incrementAndGetUnsigned(final int p0, final long p1, final long p2);
    
    Mono<Byte> getByte(final long p0);
    
    Mono<Byte> setByte(final long p0, final byte p1);
    
    Mono<Byte> incrementAndGetByte(final long p0, final byte p1);
    
    Mono<Short> getShort(final long p0);
    
    Mono<Short> setShort(final long p0, final short p1);
    
    Mono<Short> incrementAndGetShort(final long p0, final short p1);
    
    Mono<Integer> getInteger(final long p0);
    
    Mono<Integer> setInteger(final long p0, final int p1);
    
    Mono<Integer> incrementAndGetInteger(final long p0, final int p1);
    
    Mono<Long> getLong(final long p0);
    
    Mono<Long> setLong(final long p0, final long p1);
    
    Mono<Long> incrementAndGetLong(final long p0, final long p1);
    
    Mono<byte[]> toByteArray();
    
    Mono<Long> length();
    
    Mono<Void> set(final long p0, final long p1, final boolean p2);
    
    Mono<Void> clear(final long p0, final long p1);
    
    Mono<Void> set(final BitSet p0);
    
    Mono<Void> not();
    
    Mono<Void> set(final long p0, final long p1);
    
    Mono<Long> size();
    
    Mono<Boolean> get(final long p0);
    
    Mono<boolean[]> get(final long... p0);
    
    Mono<Boolean> set(final long p0);
    
    Mono<Boolean> set(final long p0, final boolean p1);
    
    Mono<Long> cardinality();
    
    Mono<Boolean> clear(final long p0);
    
    Mono<Void> clear();
    
    Mono<Void> or(final String... p0);
    
    Mono<Void> and(final String... p0);
    
    Mono<Void> xor(final String... p0);
}
