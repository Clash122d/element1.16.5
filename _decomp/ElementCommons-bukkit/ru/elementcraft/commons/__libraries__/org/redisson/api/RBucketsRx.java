// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Completable;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Single;

public interface RBucketsRx
{
     <V> Single<Map<String, V>> get(final String... p0);
    
    Single<Boolean> trySet(final Map<String, ?> p0);
    
    Completable set(final Map<String, ?> p0);
}
