// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Single;
import java.nio.ByteBuffer;

public interface RBinaryStreamRx extends RBucketRx<byte[]>
{
    long position();
    
    void position(final long p0);
    
    Single<Integer> read(final ByteBuffer p0);
    
    Single<Integer> write(final ByteBuffer p0);
}
