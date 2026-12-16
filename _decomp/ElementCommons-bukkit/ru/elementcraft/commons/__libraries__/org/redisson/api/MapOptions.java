// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

import java.time.Duration;
import ru.elementcraft.commons.__libraries__.org.redisson.api.map.RetryableMapWriterAsync;
import ru.elementcraft.commons.__libraries__.org.redisson.api.map.RetryableMapWriter;
import ru.elementcraft.commons.__libraries__.org.redisson.api.map.MapLoaderAsync;
import ru.elementcraft.commons.__libraries__.org.redisson.api.map.MapWriterAsync;
import ru.elementcraft.commons.__libraries__.org.redisson.api.map.MapWriter;
import ru.elementcraft.commons.__libraries__.org.redisson.api.map.MapLoader;

@Deprecated
public class MapOptions<K, V>
{
    private MapLoader<K, V> loader;
    private MapWriter<K, V> writer;
    private MapWriterAsync<K, V> writerAsync;
    private MapLoaderAsync<K, V> loaderAsync;
    private WriteMode writeMode;
    private int writeBehindBatchSize;
    private int writeBehindDelay;
    private int writerRetryAttempts;
    private long writerRetryInterval;
    
    protected MapOptions() {
        this.writeMode = WriteMode.WRITE_THROUGH;
        this.writeBehindBatchSize = 50;
        this.writeBehindDelay = 1000;
        this.writerRetryAttempts = 0;
        this.writerRetryInterval = 100L;
    }
    
    protected MapOptions(final MapOptions<K, V> copy) {
        this.writeMode = WriteMode.WRITE_THROUGH;
        this.writeBehindBatchSize = 50;
        this.writeBehindDelay = 1000;
        this.writerRetryAttempts = 0;
        this.writerRetryInterval = 100L;
    }
    
    public static <K, V> MapOptions<K, V> defaults() {
        return new MapOptions<K, V>();
    }
    
    public MapOptions<K, V> writer(final MapWriter<K, V> writer) {
        if (writer != null) {
            this.writer = new RetryableMapWriter<K, V>(this, writer);
        }
        return this;
    }
    
    public MapWriter<K, V> getWriter() {
        return this.writer;
    }
    
    public MapOptions<K, V> writerAsync(final MapWriterAsync<K, V> writer) {
        if (writer != null) {
            this.writerAsync = new RetryableMapWriterAsync<K, V>(this, writer);
        }
        return this;
    }
    
    public MapWriterAsync<K, V> getWriterAsync() {
        return this.writerAsync;
    }
    
    public MapOptions<K, V> writeBehindBatchSize(final int writeBehindBatchSize) {
        this.writeBehindBatchSize = writeBehindBatchSize;
        return this;
    }
    
    public int getWriteBehindBatchSize() {
        return this.writeBehindBatchSize;
    }
    
    public MapOptions<K, V> writeBehindDelay(final int writeBehindDelay) {
        this.writeBehindDelay = writeBehindDelay;
        return this;
    }
    
    public int getWriteBehindDelay() {
        return this.writeBehindDelay;
    }
    
    public MapOptions<K, V> writeMode(final WriteMode writeMode) {
        this.writeMode = writeMode;
        return this;
    }
    
    public WriteMode getWriteMode() {
        return this.writeMode;
    }
    
    public int getWriterRetryAttempts() {
        return this.writerRetryAttempts;
    }
    
    public MapOptions<K, V> writerRetryAttempts(final int writerRetryAttempts) {
        if (writerRetryAttempts <= 0) {
            throw new IllegalArgumentException("writerRetryAttempts must be bigger than 0");
        }
        this.writerRetryAttempts = writerRetryAttempts;
        return this;
    }
    
    public long getWriterRetryInterval() {
        return this.writerRetryInterval;
    }
    
    public MapOptions<K, V> writerRetryInterval(final Duration writerRetryInterval) {
        if (writerRetryInterval.isNegative()) {
            throw new IllegalArgumentException("writerRetryInterval must be positive");
        }
        this.writerRetryInterval = writerRetryInterval.toMillis();
        return this;
    }
    
    public MapOptions<K, V> loader(final MapLoader<K, V> loader) {
        this.loader = loader;
        return this;
    }
    
    public MapLoader<K, V> getLoader() {
        return this.loader;
    }
    
    public MapOptions<K, V> loaderAsync(final MapLoaderAsync<K, V> loaderAsync) {
        this.loaderAsync = loaderAsync;
        return this;
    }
    
    public MapLoaderAsync<K, V> getLoaderAsync() {
        return this.loaderAsync;
    }
    
    public enum WriteMode
    {
        WRITE_BEHIND, 
        WRITE_THROUGH;
    }
}
