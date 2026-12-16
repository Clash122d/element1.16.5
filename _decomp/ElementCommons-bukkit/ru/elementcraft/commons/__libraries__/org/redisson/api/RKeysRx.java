// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Maybe;
import ru.elementcraft.commons.__libraries__.org.redisson.api.options.KeysScanOptions;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Flowable;
import java.util.concurrent.TimeUnit;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Completable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Single;

public interface RKeysRx
{
    Single<Boolean> move(final String p0, final int p1);
    
    Completable migrate(final String p0, final String p1, final int p2, final int p3, final long p4);
    
    Completable copy(final String p0, final String p1, final int p2, final int p3, final long p4);
    
    Single<Boolean> expire(final String p0, final long p1, final TimeUnit p2);
    
    Single<Boolean> expireAt(final String p0, final long p1);
    
    Single<Boolean> clearExpire(final String p0);
    
    Single<Boolean> renamenx(final String p0, final String p1);
    
    Completable rename(final String p0, final String p1);
    
    Single<Long> remainTimeToLive(final String p0);
    
    Single<Long> touch(final String... p0);
    
    Single<Long> countExists(final String... p0);
    
    Single<RType> getType(final String p0);
    
    Flowable<String> getKeys();
    
    Flowable<String> getKeys(final KeysScanOptions p0);
    
    @Deprecated
    Flowable<String> getKeys(final int p0);
    
    @Deprecated
    Flowable<String> getKeysByPattern(final String p0);
    
    @Deprecated
    Flowable<String> getKeysByPattern(final String p0, final int p1);
    
    Single<Integer> getSlot(final String p0);
    
    Maybe<String> randomKey();
    
    Single<Long> deleteByPattern(final String p0);
    
    Single<Long> unlinkByPattern(final String p0);
    
    Single<Long> delete(final String... p0);
    
    Single<Long> unlink(final String... p0);
    
    Single<Long> count();
    
    Completable flushdb();
    
    Completable swapdb(final int p0, final int p1);
    
    Completable flushall();
    
    Completable flushdbParallel();
    
    Completable flushallParallel();
    
    Single<Integer> addListener(final ObjectListener p0);
    
    Completable removeListener(final int p0);
}
