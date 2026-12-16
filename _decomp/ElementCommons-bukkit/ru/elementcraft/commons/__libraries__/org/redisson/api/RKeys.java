// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

import java.util.stream.Stream;
import ru.elementcraft.commons.__libraries__.org.redisson.api.options.KeysScanOptions;
import java.util.concurrent.TimeUnit;

public interface RKeys extends RKeysAsync
{
    @Deprecated
    Iterable<String> getKeysWithLimit(final int p0);
    
    @Deprecated
    Iterable<String> getKeysWithLimit(final String p0, final int p1);
    
    boolean move(final String p0, final int p1);
    
    void migrate(final String p0, final String p1, final int p2, final int p3, final long p4);
    
    void copy(final String p0, final String p1, final int p2, final int p3, final long p4);
    
    boolean expire(final String p0, final long p1, final TimeUnit p2);
    
    boolean expireAt(final String p0, final long p1);
    
    boolean clearExpire(final String p0);
    
    boolean renamenx(final String p0, final String p1);
    
    void rename(final String p0, final String p1);
    
    long remainTimeToLive(final String p0);
    
    long touch(final String... p0);
    
    long countExists(final String... p0);
    
    RType getType(final String p0);
    
    int getSlot(final String p0);
    
    @Deprecated
    Iterable<String> getKeysByPattern(final String p0);
    
    @Deprecated
    Iterable<String> getKeysByPattern(final String p0, final int p1);
    
    Iterable<String> getKeys();
    
    Iterable<String> getKeys(final KeysScanOptions p0);
    
    @Deprecated
    Iterable<String> getKeys(final int p0);
    
    @Deprecated
    Stream<String> getKeysStreamByPattern(final String p0);
    
    @Deprecated
    Stream<String> getKeysStreamByPattern(final String p0, final int p1);
    
    Stream<String> getKeysStream();
    
    Stream<String> getKeysStream(final KeysScanOptions p0);
    
    @Deprecated
    Stream<String> getKeysStream(final int p0);
    
    String randomKey();
    
    long deleteByPattern(final String p0);
    
    long unlinkByPattern(final String p0);
    
    long delete(final RObject... p0);
    
    long delete(final String... p0);
    
    long unlink(final String... p0);
    
    long count();
    
    void swapdb(final int p0, final int p1);
    
    void flushdb();
    
    void flushdbParallel();
    
    void flushall();
    
    void flushallParallel();
    
    int addListener(final ObjectListener p0);
    
    void removeListener(final int p0);
}
