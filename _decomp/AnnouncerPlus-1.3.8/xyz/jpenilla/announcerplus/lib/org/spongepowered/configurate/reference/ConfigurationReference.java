// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.spongepowered.configurate.reference;

import java.util.Map;
import xyz.jpenilla.announcerplus.lib.org.spongepowered.configurate.NodePath;
import xyz.jpenilla.announcerplus.lib.io.leangen.geantyref.TypeToken;
import xyz.jpenilla.announcerplus.lib.org.spongepowered.configurate.serialize.SerializationException;
import xyz.jpenilla.announcerplus.lib.org.spongepowered.configurate.reactive.Publisher;
import java.nio.file.WatchEvent;
import xyz.jpenilla.announcerplus.lib.org.spongepowered.configurate.reactive.Subscriber;
import java.nio.file.Path;
import java.util.function.Function;
import xyz.jpenilla.announcerplus.lib.org.spongepowered.configurate.ConfigurateException;
import java.util.concurrent.Executor;
import java.util.concurrent.ForkJoinPool;
import xyz.jpenilla.announcerplus.lib.org.spongepowered.configurate.ScopedConfigurationNode;
import xyz.jpenilla.announcerplus.lib.org.spongepowered.configurate.loader.ConfigurationLoader;
import xyz.jpenilla.announcerplus.lib.org.spongepowered.configurate.ConfigurationNode;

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
