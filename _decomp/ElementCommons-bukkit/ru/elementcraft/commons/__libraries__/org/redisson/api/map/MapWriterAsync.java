// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api.map;

import java.util.Collection;
import java.util.concurrent.CompletionStage;
import java.util.Map;

public interface MapWriterAsync<K, V>
{
    CompletionStage<Void> write(final Map<K, V> p0);
    
    CompletionStage<Void> delete(final Collection<K> p0);
}
