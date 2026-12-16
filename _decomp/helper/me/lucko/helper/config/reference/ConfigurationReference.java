// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.config.reference;

import java.util.Map;
import me.lucko.helper.config.objectmapping.ObjectMappingException;
import com.google.common.reflect.TypeToken;
import me.lucko.helper.config.reactive.Publisher;
import java.nio.file.WatchEvent;
import me.lucko.helper.config.reactive.Subscriber;
import java.nio.file.Path;
import java.util.function.Function;
import java.io.IOException;
import java.util.concurrent.Executor;
import java.util.concurrent.ForkJoinPool;
import me.lucko.helper.config.loader.ConfigurationLoader;
import me.lucko.helper.config.ConfigurationNode;

public interface ConfigurationReference<N extends ConfigurationNode> extends AutoCloseable
{
    default <N extends ConfigurationNode> ConfigurationReference<N> createFixed(final ConfigurationLoader<? extends N> loader) throws IOException {
        final ConfigurationReference<N> ret = new ManualConfigurationReference<N>(loader, ForkJoinPool.commonPool());
        ret.load();
        return ret;
    }
    
    default <T extends ConfigurationNode> ConfigurationReference<T> createWatching(final Function<Path, ConfigurationLoader<? extends T>> loaderCreator, final Path file, final WatchServiceListener listener) throws IOException {
        final WatchingConfigurationReference<T> ret = new WatchingConfigurationReference<T>(loaderCreator.apply(file), listener.taskExecutor);
        ret.load();
        ret.setDisposable(listener.listenToFile(file, ret));
        return ret;
    }
    
    void load() throws IOException;
    
    void save() throws IOException;
    
    void save(final N newNode) throws IOException;
    
    Publisher<N> saveAsync();
    
    Publisher<N> updateAsync(final Function<N, ? extends N> updater);
    
    N getNode();
    
    ConfigurationLoader<? extends N> getLoader();
    
    N get(final Object... path);
    
    default void set(final Object[] path, final Object value) {
        this.getNode().getNode(path).setValue(value);
    }
    
    default <T> void set(final Object[] path, final TypeToken<T> type, final T value) throws ObjectMappingException {
        this.getNode().getNode(path).setValue(type, value);
    }
    
    default <T> ValueReference<T> referenceTo(final TypeToken<T> type, final Object... path) throws ObjectMappingException {
        return this.referenceTo(type, path, (T)null);
    }
    
    default <T> ValueReference<T> referenceTo(final Class<T> type, final Object... path) throws ObjectMappingException {
        return this.referenceTo(type, path, (T)null);
    }
    
     <T> ValueReference<T> referenceTo(final TypeToken<T> type, final Object[] path, final T defaultValue) throws ObjectMappingException;
    
     <T> ValueReference<T> referenceTo(final Class<T> type, final Object[] path, final T defaultValue) throws ObjectMappingException;
    
    Publisher<N> updates();
    
    Publisher<Map.Entry<ErrorPhase, Throwable>> errors();
    
    void close();
    
    public enum ErrorPhase
    {
        LOADING, 
        SAVING, 
        UNKNOWN, 
        VALUE;
    }
}
