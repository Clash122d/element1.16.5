// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api.map;

import ru.elementcraft.commons.__libraries__.org.redisson.api.AsyncIterator;
import java.util.concurrent.CompletionStage;

public interface MapLoaderAsync<K, V>
{
    CompletionStage<V> load(final K p0);
    
    AsyncIterator<K> loadAllKeys();
}
