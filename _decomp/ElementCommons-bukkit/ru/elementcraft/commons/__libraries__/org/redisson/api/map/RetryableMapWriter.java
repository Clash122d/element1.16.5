// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api.map;

import org.slf4j.LoggerFactory;
import java.util.Collection;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.redisson.api.MapOptions;
import org.slf4j.Logger;

public class RetryableMapWriter<K, V> implements MapWriter<K, V>
{
    private static final Logger log;
    private final MapOptions<K, V> options;
    private final MapWriter<K, V> mapWriter;
    
    public RetryableMapWriter(final MapOptions<K, V> options, final MapWriter<K, V> mapWriter) {
        this.options = options;
        this.mapWriter = mapWriter;
    }
    
    @Override
    public void write(final Map<K, V> addedMap) {
        int leftAddAttempts = Math.max(1, this.options.getWriterRetryAttempts());
        while (leftAddAttempts > 0) {
            try {
                this.mapWriter.write(addedMap);
            }
            catch (final Exception exception) {
                if (--leftAddAttempts == 0) {
                    throw exception;
                }
                RetryableMapWriter.log.warn("Unable to add keys: {}, will retry after {}ms", new Object[] { addedMap, this.options.getWriterRetryInterval(), exception });
                try {
                    Thread.sleep(this.options.getWriterRetryInterval());
                }
                catch (final InterruptedException ex) {}
                continue;
            }
            break;
        }
    }
    
    @Override
    public void delete(final Collection<K> keys) {
        int leftDeleteAttempts = Math.max(1, this.options.getWriterRetryAttempts());
        while (leftDeleteAttempts > 0) {
            try {
                this.mapWriter.delete(keys);
            }
            catch (final Exception exception) {
                if (--leftDeleteAttempts == 0) {
                    throw exception;
                }
                RetryableMapWriter.log.warn("Unable to delete keys: {}, will retry after {}ms", new Object[] { keys, this.options.getWriterRetryInterval(), exception });
                try {
                    Thread.sleep(this.options.getWriterRetryInterval());
                }
                catch (final InterruptedException ex) {}
                continue;
            }
            break;
        }
    }
    
    static {
        log = LoggerFactory.getLogger((Class)RetryableMapWriter.class);
    }
}
