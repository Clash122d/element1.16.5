// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Completable;
import ru.elementcraft.commons.__libraries__.org.redisson.codec.JsonCodec;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Single;

public interface RJsonBucketsRx
{
     <V> Single<Map<String, V>> get(final String... p0);
    
     <V> Single<Map<String, V>> get(final JsonCodec p0, final String p1, final String... p2);
    
    Completable set(final Map<String, ?> p0);
    
    Completable set(final JsonCodec p0, final String p1, final Map<String, ?> p2);
}
