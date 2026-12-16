// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

import java.time.Duration;
import ru.elementcraft.commons.__libraries__.org.redisson.api.map.MapLoaderAsync;
import ru.elementcraft.commons.__libraries__.org.redisson.api.map.MapLoader;
import ru.elementcraft.commons.__libraries__.org.redisson.api.map.MapWriterAsync;
import ru.elementcraft.commons.__libraries__.org.redisson.api.map.MapWriter;

@Deprecated
public class MapCacheOptions<K, V> extends MapOptions<K, V>
{
    private boolean removeEmptyEvictionTask;
    
    public static <K, V> MapCacheOptions<K, V> defaults() {
        return new MapCacheOptions<K, V>();
    }
    
    @Override
    public MapCacheOptions<K, V> writer(final MapWriter<K, V> writer) {
        return (MapCacheOptions)super.writer(writer);
    }
    
    @Override
    public MapCacheOptions<K, V> writerAsync(final MapWriterAsync<K, V> writer) {
        return (MapCacheOptions)super.writerAsync(writer);
    }
    
    @Override
    public MapCacheOptions<K, V> writeBehindBatchSize(final int writeBehindBatchSize) {
        return (MapCacheOptions)super.writeBehindBatchSize(writeBehindBatchSize);
    }
    
    @Override
    public MapCacheOptions<K, V> writeBehindDelay(final int writeBehindDelay) {
        return (MapCacheOptions)super.writeBehindDelay(writeBehindDelay);
    }
    
    @Override
    public MapCacheOptions<K, V> writeMode(final WriteMode writeMode) {
        return (MapCacheOptions)super.writeMode(writeMode);
    }
    
    @Override
    public MapCacheOptions<K, V> loader(final MapLoader<K, V> loader) {
        return (MapCacheOptions)super.loader(loader);
    }
    
    @Override
    public MapCacheOptions<K, V> loaderAsync(final MapLoaderAsync<K, V> loaderAsync) {
        return (MapCacheOptions)super.loaderAsync(loaderAsync);
    }
    
    @Override
    public MapCacheOptions<K, V> writerRetryAttempts(final int writerRetryAttempts) {
        return (MapCacheOptions)super.writerRetryAttempts(writerRetryAttempts);
    }
    
    @Override
    public MapCacheOptions<K, V> writerRetryInterval(final Duration writerRetryInterval) {
        return (MapCacheOptions)super.writerRetryInterval(writerRetryInterval);
    }
    
    public boolean isRemoveEmptyEvictionTask() {
        return this.removeEmptyEvictionTask;
    }
    
    public MapCacheOptions<K, V> removeEmptyEvictionTask() {
        this.removeEmptyEvictionTask = true;
        return this;
    }
}
