// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

import ru.elementcraft.commons.__libraries__.org.redisson.api.options.KeysScanOptions;
import ru.elementcraft.commons.__libraries__.reactor.core.publisher.Flux;
import java.util.concurrent.TimeUnit;
import ru.elementcraft.commons.__libraries__.reactor.core.publisher.Mono;

public interface RKeysReactive
{
    Mono<Boolean> move(final String p0, final int p1);
    
    Mono<Void> migrate(final String p0, final String p1, final int p2, final int p3, final long p4);
    
    Mono<Void> copy(final String p0, final String p1, final int p2, final int p3, final long p4);
    
    Mono<Boolean> expire(final String p0, final long p1, final TimeUnit p2);
    
    Mono<Boolean> expireAt(final String p0, final long p1);
    
    Mono<Boolean> clearExpire(final String p0);
    
    Mono<Boolean> renamenx(final String p0, final String p1);
    
    Mono<Void> rename(final String p0, final String p1);
    
    Mono<Long> remainTimeToLive(final String p0);
    
    Mono<Long> touch(final String... p0);
    
    Mono<Long> countExists(final String... p0);
    
    Mono<RType> getType(final String p0);
    
    Flux<String> getKeys();
    
    Flux<String> getKeys(final KeysScanOptions p0);
    
    @Deprecated
    Flux<String> getKeys(final int p0);
    
    @Deprecated
    Flux<String> getKeysByPattern(final String p0);
    
    @Deprecated
    Flux<String> getKeysByPattern(final String p0, final int p1);
    
    Mono<Integer> getSlot(final String p0);
    
    Mono<String> randomKey();
    
    Mono<Long> deleteByPattern(final String p0);
    
    Mono<Long> unlinkByPattern(final String p0);
    
    Mono<Long> delete(final String... p0);
    
    Mono<Long> unlink(final String... p0);
    
    Mono<Long> count();
    
    Mono<Void> flushdb();
    
    Mono<Void> swapdb(final int p0, final int p1);
    
    Mono<Void> flushall();
    
    Mono<Void> flushdbParallel();
    
    Mono<Void> flushallParallel();
    
    Mono<Integer> addListener(final ObjectListener p0);
    
    Mono<Void> removeListener(final int p0);
}
