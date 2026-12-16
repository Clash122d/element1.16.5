// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api.options;

import ru.elementcraft.commons.__libraries__.org.redisson.api.map.RetryableMapWriterAsync;
import ru.elementcraft.commons.__libraries__.org.redisson.api.map.RetryableMapWriter;
import java.time.Duration;
import ru.elementcraft.commons.__libraries__.org.redisson.api.MapOptions;
import ru.elementcraft.commons.__libraries__.org.redisson.api.map.MapLoaderAsync;
import ru.elementcraft.commons.__libraries__.org.redisson.api.map.MapLoader;
import ru.elementcraft.commons.__libraries__.org.redisson.api.map.WriteMode;
import ru.elementcraft.commons.__libraries__.org.redisson.api.map.MapWriterAsync;
import ru.elementcraft.commons.__libraries__.org.redisson.api.map.MapWriter;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.Codec;

class BaseMapOptions<T extends ExMapOptions<T, K, V>, K, V> extends BaseOptions<T, Codec> implements ExMapOptions<T, K, V>
{
    private int writeRetryAttempts;
    private MapWriter<K, V> writer;
    private MapWriterAsync<K, V> writerAsync;
    private int writeBehindBatchSize;
    private int writeBehindDelay;
    private WriteMode writeMode;
    private long writeRetryInterval;
    private MapLoader<K, V> loader;
    private MapLoaderAsync<K, V> loaderAsync;
    
    BaseMapOptions() {
        this.writeRetryAttempts = 0;
    }
    
    @Override
    public T writer(final MapWriter<K, V> writer) {
        if (writer != null) {
            final MapOptions<K, V> options = MapOptions.defaults().writerRetryInterval(Duration.ofMillis(this.getWriteRetryInterval()));
            if (this.getWriteRetryAttempts() > 0) {
                options.writerRetryAttempts(this.getWriteRetryAttempts());
            }
            this.writer = new RetryableMapWriter<K, V>(options, writer);
        }
        return (T)this;
    }
    
    public MapWriter<K, V> getWriter() {
        return this.writer;
    }
    
    @Override
    public T writerAsync(final MapWriterAsync<K, V> writer) {
        if (writer != null) {
            final MapOptions<K, V> options = MapOptions.defaults().writerRetryInterval(Duration.ofMillis(this.getWriteRetryInterval()));
            if (this.getWriteRetryAttempts() > 0) {
                options.writerRetryAttempts(this.getWriteRetryAttempts());
            }
            this.writerAsync = new RetryableMapWriterAsync<K, V>(options, writer);
        }
        return (T)this;
    }
    
    public MapWriterAsync<K, V> getWriterAsync() {
        return this.writerAsync;
    }
    
    @Override
    public T writeBehindBatchSize(final int writeBehindBatchSize) {
        this.writeBehindBatchSize = writeBehindBatchSize;
        return (T)this;
    }
    
    public int getWriteBehindBatchSize() {
        return this.writeBehindBatchSize;
    }
    
    @Override
    public T writeBehindDelay(final int writeBehindDelay) {
        this.writeBehindDelay = writeBehindDelay;
        return (T)this;
    }
    
    public int getWriteBehindDelay() {
        return this.writeBehindDelay;
    }
    
    @Override
    public T writeMode(final WriteMode writeMode) {
        this.writeMode = writeMode;
        return (T)this;
    }
    
    public WriteMode getWriteMode() {
        return this.writeMode;
    }
    
    public int getWriteRetryAttempts() {
        return this.writeRetryAttempts;
    }
    
    @Override
    public T writeRetryAttempts(final int writerRetryAttempts) {
        if (writerRetryAttempts <= 0) {
            throw new IllegalArgumentException("writerRetryAttempts must be bigger than 0");
        }
        this.writeRetryAttempts = writerRetryAttempts;
        return (T)this;
    }
    
    public long getWriteRetryInterval() {
        return this.writeRetryInterval;
    }
    
    @Override
    public T writeRetryInterval(final Duration writerRetryInterval) {
        if (writerRetryInterval.isNegative()) {
            throw new IllegalArgumentException("writerRetryInterval must be positive");
        }
        this.writeRetryInterval = writerRetryInterval.toMillis();
        return (T)this;
    }
    
    @Override
    public T loader(final MapLoader<K, V> loader) {
        this.loader = loader;
        return (T)this;
    }
    
    public MapLoader<K, V> getLoader() {
        return this.loader;
    }
    
    @Override
    public T loaderAsync(final MapLoaderAsync<K, V> loaderAsync) {
        this.loaderAsync = loaderAsync;
        return (T)this;
    }
    
    public MapLoaderAsync<K, V> getLoaderAsync() {
        return this.loaderAsync;
    }
}
