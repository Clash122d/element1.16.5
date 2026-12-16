// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

import ru.elementcraft.commons.__libraries__.reactor.core.publisher.Mono;
import java.nio.ByteBuffer;

public interface RBinaryStreamReactive extends RBucketReactive<byte[]>
{
    long position();
    
    void position(final long p0);
    
    Mono<Integer> read(final ByteBuffer p0);
    
    Mono<Integer> write(final ByteBuffer p0);
}
