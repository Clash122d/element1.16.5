// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

import java.util.concurrent.TimeUnit;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Completable;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.Codec;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Single;

public interface RObjectRx
{
    Single<Long> getIdleTime();
    
    Single<Integer> getReferenceCount();
    
    Single<Integer> getAccessFrequency();
    
    Single<ObjectEncoding> getInternalEncoding();
    
    String getName();
    
    Codec getCodec();
    
    Single<Long> sizeInMemory();
    
    Completable restore(final byte[] p0);
    
    Completable restore(final byte[] p0, final long p1, final TimeUnit p2);
    
    Completable restoreAndReplace(final byte[] p0);
    
    Completable restoreAndReplace(final byte[] p0, final long p1, final TimeUnit p2);
    
    Single<byte[]> dump();
    
    Single<Boolean> touch();
    
    Single<Boolean> unlink();
    
    Completable copy(final String p0, final int p1, final int p2, final long p3);
    
    Single<Boolean> copy(final String p0);
    
    Single<Boolean> copy(final String p0, final int p1);
    
    Single<Boolean> copyAndReplace(final String p0);
    
    Single<Boolean> copyAndReplace(final String p0, final int p1);
    
    Completable migrate(final String p0, final int p1, final int p2, final long p3);
    
    Single<Boolean> move(final int p0);
    
    Single<Boolean> delete();
    
    Completable rename(final String p0);
    
    Single<Boolean> renamenx(final String p0);
    
    Single<Boolean> isExists();
    
    Single<Integer> addListener(final ObjectListener p0);
    
    Completable removeListener(final int p0);
}
