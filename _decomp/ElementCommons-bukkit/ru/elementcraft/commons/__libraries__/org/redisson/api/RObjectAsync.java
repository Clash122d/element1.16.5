// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

import java.util.concurrent.TimeUnit;

public interface RObjectAsync
{
    RFuture<Long> getIdleTimeAsync();
    
    RFuture<Integer> getReferenceCountAsync();
    
    RFuture<Integer> getAccessFrequencyAsync();
    
    RFuture<ObjectEncoding> getInternalEncodingAsync();
    
    RFuture<Long> sizeInMemoryAsync();
    
    RFuture<Void> restoreAsync(final byte[] p0);
    
    RFuture<Void> restoreAsync(final byte[] p0, final long p1, final TimeUnit p2);
    
    RFuture<Void> restoreAndReplaceAsync(final byte[] p0);
    
    RFuture<Void> restoreAndReplaceAsync(final byte[] p0, final long p1, final TimeUnit p2);
    
    RFuture<byte[]> dumpAsync();
    
    RFuture<Boolean> touchAsync();
    
    RFuture<Void> migrateAsync(final String p0, final int p1, final int p2, final long p3);
    
    RFuture<Void> copyAsync(final String p0, final int p1, final int p2, final long p3);
    
    RFuture<Boolean> copyAsync(final String p0);
    
    RFuture<Boolean> copyAsync(final String p0, final int p1);
    
    RFuture<Boolean> copyAndReplaceAsync(final String p0);
    
    RFuture<Boolean> copyAndReplaceAsync(final String p0, final int p1);
    
    RFuture<Boolean> moveAsync(final int p0);
    
    RFuture<Boolean> deleteAsync();
    
    RFuture<Boolean> unlinkAsync();
    
    RFuture<Void> renameAsync(final String p0);
    
    RFuture<Boolean> renamenxAsync(final String p0);
    
    RFuture<Boolean> isExistsAsync();
    
    RFuture<Integer> addListenerAsync(final ObjectListener p0);
    
    RFuture<Void> removeListenerAsync(final int p0);
}
