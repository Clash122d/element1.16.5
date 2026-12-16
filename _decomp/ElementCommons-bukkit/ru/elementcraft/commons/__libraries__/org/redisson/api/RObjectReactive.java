// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

import java.util.concurrent.TimeUnit;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.Codec;
import ru.elementcraft.commons.__libraries__.reactor.core.publisher.Mono;

public interface RObjectReactive
{
    Mono<Long> getIdleTime();
    
    Mono<Integer> getReferenceCount();
    
    Mono<Integer> getAccessFrequency();
    
    Mono<ObjectEncoding> getInternalEncoding();
    
    String getName();
    
    Codec getCodec();
    
    Mono<Long> sizeInMemory();
    
    Mono<Void> restore(final byte[] p0);
    
    Mono<Void> restore(final byte[] p0, final long p1, final TimeUnit p2);
    
    Mono<Void> restoreAndReplace(final byte[] p0);
    
    Mono<Void> restoreAndReplace(final byte[] p0, final long p1, final TimeUnit p2);
    
    Mono<byte[]> dump();
    
    Mono<Boolean> touch();
    
    Mono<Boolean> unlink();
    
    Mono<Void> copy(final String p0, final int p1, final int p2, final long p3);
    
    Mono<Boolean> copy(final String p0);
    
    Mono<Boolean> copy(final String p0, final int p1);
    
    Mono<Boolean> copyAndReplace(final String p0);
    
    Mono<Boolean> copyAndReplace(final String p0, final int p1);
    
    Mono<Void> migrate(final String p0, final int p1, final int p2, final long p3);
    
    Mono<Boolean> move(final int p0);
    
    Mono<Boolean> delete();
    
    Mono<Void> rename(final String p0);
    
    Mono<Boolean> renamenx(final String p0);
    
    Mono<Boolean> isExists();
    
    Mono<Integer> addListener(final ObjectListener p0);
    
    Mono<Void> removeListener(final int p0);
}
