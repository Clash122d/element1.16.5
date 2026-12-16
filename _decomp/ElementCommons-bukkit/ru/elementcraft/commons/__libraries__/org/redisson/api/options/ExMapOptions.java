// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api.options;

import ru.elementcraft.commons.__libraries__.org.redisson.api.map.MapLoaderAsync;
import ru.elementcraft.commons.__libraries__.org.redisson.api.map.MapLoader;
import java.time.Duration;
import ru.elementcraft.commons.__libraries__.org.redisson.api.map.WriteMode;
import ru.elementcraft.commons.__libraries__.org.redisson.api.map.MapWriterAsync;
import ru.elementcraft.commons.__libraries__.org.redisson.api.map.MapWriter;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.Codec;

public interface ExMapOptions<T extends ExMapOptions<T, K, V>, K, V> extends CodecOptions<T, Codec>
{
    T writer(final MapWriter<K, V> p0);
    
    T writerAsync(final MapWriterAsync<K, V> p0);
    
    T writeBehindBatchSize(final int p0);
    
    T writeBehindDelay(final int p0);
    
    T writeMode(final WriteMode p0);
    
    T writeRetryAttempts(final int p0);
    
    T writeRetryInterval(final Duration p0);
    
    T loader(final MapLoader<K, V> p0);
    
    T loaderAsync(final MapLoaderAsync<K, V> p0);
}
