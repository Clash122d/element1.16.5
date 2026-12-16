// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

import ru.elementcraft.commons.__libraries__.org.redisson.api.options.KeysScanOptions;
import java.util.concurrent.TimeUnit;

public interface RKeysAsync
{
    RFuture<Boolean> moveAsync(final String p0, final int p1);
    
    RFuture<Void> migrateAsync(final String p0, final String p1, final int p2, final int p3, final long p4);
    
    RFuture<Void> copyAsync(final String p0, final String p1, final int p2, final int p3, final long p4);
    
    RFuture<Boolean> expireAsync(final String p0, final long p1, final TimeUnit p2);
    
    RFuture<Boolean> expireAtAsync(final String p0, final long p1);
    
    RFuture<Boolean> clearExpireAsync(final String p0);
    
    RFuture<Boolean> renamenxAsync(final String p0, final String p1);
    
    RFuture<Void> renameAsync(final String p0, final String p1);
    
    RFuture<Long> remainTimeToLiveAsync(final String p0);
    
    RFuture<Long> touchAsync(final String... p0);
    
    RFuture<Long> countExistsAsync(final String... p0);
    
    AsyncIterator<String> getKeysAsync();
    
    AsyncIterator<String> getKeysAsync(final KeysScanOptions p0);
    
    RFuture<RType> getTypeAsync(final String p0);
    
    RFuture<Integer> getSlotAsync(final String p0);
    
    RFuture<String> randomKeyAsync();
    
    RFuture<Long> deleteByPatternAsync(final String p0);
    
    RFuture<Long> unlinkByPatternAsync(final String p0);
    
    RFuture<Long> deleteAsync(final RObject... p0);
    
    RFuture<Long> deleteAsync(final String... p0);
    
    RFuture<Long> unlinkAsync(final String... p0);
    
    RFuture<Long> countAsync();
    
    RFuture<Void> swapdbAsync(final int p0, final int p1);
    
    RFuture<Void> flushdbAsync();
    
    RFuture<Void> flushallAsync();
    
    RFuture<Void> flushdbParallelAsync();
    
    RFuture<Void> flushallParallelAsync();
    
    RFuture<Integer> addListenerAsync(final ObjectListener p0);
    
    RFuture<Void> removeListenerAsync(final int p0);
}
