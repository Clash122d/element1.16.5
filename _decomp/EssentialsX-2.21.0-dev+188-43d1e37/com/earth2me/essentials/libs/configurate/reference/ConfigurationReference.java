// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.libs.configurate.reference;

import java.util.Map;
import com.earth2me.essentials.libs.configurate.NodePath;
import com.earth2me.essentials.libs.geantyref.TypeToken;
import com.earth2me.essentials.libs.configurate.serialize.SerializationException;
import com.earth2me.essentials.libs.configurate.reactive.Publisher;
import java.nio.file.WatchEvent;
import com.earth2me.essentials.libs.configurate.reactive.Subscriber;
import java.nio.file.Path;
import java.util.function.Function;
import com.earth2me.essentials.libs.configurate.ConfigurateException;
import java.util.concurrent.Executor;
import java.util.concurrent.ForkJoinPool;
import com.earth2me.essentials.libs.configurate.ScopedConfigurationNode;
import com.earth2me.essentials.libs.configurate.loader.ConfigurationLoader;
import com.earth2me.essentials.libs.configurate.ConfigurationNode;

public interface ConfigurationReference<N extends ConfigurationNode> extends AutoCloseable
{
    default <N extends ScopedConfigurationNode<N>> ConfigurationReference<N> fixed(final ConfigurationLoader<? extends N> loader) throws ConfigurateException {
        final ConfigurationReference<N> ret = new ManualConfigurationReference<N>(loader, ForkJoinPool.commonPool());
        ret.load();
        return ret;
    }
    
    default <T extends ScopedConfigurationNode<T>> ConfigurationReference<T> watching(final Function<Path, ConfigurationLoader<? extends T>> loaderCreator, final Path file, final WatchServiceListener listener) throws ConfigurateException {
        final WatchingConfigurationReference<T> ret = new WatchingConfigurationReference<T>(loaderCreator.apply(file), listener.taskExecutor);
        ret.load();
        ret.disposable(listener.listenToFile(file, ret));
        return ret;
    }
    
    void load() throws ConfigurateException;
    
    void save() throws ConfigurateException;
    
    void save(final ConfigurationNode newNode) throws ConfigurateException;
    
    Publisher<N> saveAsync();
    
    Publisher<N> updateAsync(final Function<N, ? extends N> updater);
    
    N node();
    
    ConfigurationLoader<? extends N> loader();
    
    N get(final Object... path);
    
    N get(final Iterable<?> path);
    
    default void set(final Object[] path, final Object value) throws SerializationException {
        this.node().node(path).set(value);
    }
    
    default <T> void set(final Object[] path, final Class<T> type, final T value) throws SerializationException {
        this.node().node(path).set(type, value);
    }
    
    default <T> void set(final Object[] path, final TypeToken<T> type, final T value) throws SerializationException {
        this.node().node(path).set(type, value);
    }
    
    default void set(final NodePath path, final Object value) throws SerializationException {
        this.node().node(path).set(value);
    }
    
    default <T> void set(final NodePath path, final Class<T> type, final T value) throws SerializationException {
        this.node().node(path).set(type, value);
    }
    
    default <T> void set(final NodePath path, final TypeToken<T> type, final T value) throws SerializationException {
        this.node().node(path).set(type, value);
    }
    
    default <T> ValueReference<T, N> referenceTo(final TypeToken<T> type, final Object... path) throws SerializationException {
        return this.referenceTo(type, NodePath.of(path));
    }
    
    default <T> ValueReference<T, N> referenceTo(final Class<T> type, final Object... path) throws SerializationException {
        return this.referenceTo(type, NodePath.of(path));
    }
    
    default <T> ValueReference<T, N> referenceTo(final TypeToken<T> type, final NodePath path) throws SerializationException {
        return this.referenceTo(type, path, (T)null);
    }
    
    default <T> ValueReference<T, N> referenceTo(final Class<T> type, final NodePath path) throws SerializationException {
        return this.referenceTo(type, path, (T)null);
    }
    
     <T> ValueReference<T, N> referenceTo(final TypeToken<T> type, final NodePath path, final T defaultValue) throws SerializationException;
    
     <T> ValueReference<T, N> referenceTo(final Class<T> type, final NodePath path, final T defaultValue) throws SerializationException;
    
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
