// 
// Decompiled by Procyon v0.6.0
// 

package us.ajg0702.leaderboards.libs.configurate.reference;

import us.ajg0702.leaderboards.libs.configurate.serialize.SerializationException;
import us.ajg0702.leaderboards.libs.configurate.NodePath;
import us.ajg0702.leaderboards.libs.geantyref.TypeToken;
import java.util.function.Function;
import us.ajg0702.leaderboards.libs.configurate.reactive.Publisher;
import java.util.Objects;
import us.ajg0702.leaderboards.libs.configurate.ConfigurationNode;
import us.ajg0702.leaderboards.libs.configurate.ConfigurateException;
import java.util.concurrent.Executor;
import java.util.Map;
import us.ajg0702.leaderboards.libs.configurate.reactive.Processor;
import us.ajg0702.leaderboards.libs.configurate.loader.ConfigurationLoader;
import us.ajg0702.leaderboards.libs.configurate.ScopedConfigurationNode;

class ManualConfigurationReference<N extends ScopedConfigurationNode<N>> implements ConfigurationReference<N>
{
    protected volatile N node;
    private final ConfigurationLoader<? extends N> loader;
    protected final Processor.TransactionalIso<N> updateListener;
    protected final Processor.Iso<Map.Entry<ErrorPhase, Throwable>> errorListener;
    
    ManualConfigurationReference(final ConfigurationLoader<? extends N> loader, final Executor taskExecutor) {
        this.loader = loader;
        this.updateListener = Processor.createTransactional(taskExecutor);
        (this.errorListener = Processor.create(taskExecutor)).fallbackHandler(it -> {
            System.err.println("Unhandled error while performing a " + it.getKey() + " for a configuration reference: " + it.getValue());
            it.getValue().printStackTrace();
        });
    }
    
    @Override
    public final void load() throws ConfigurateException {
        synchronized (this.loader) {
            this.updateListener.submit(this.node = (N)this.loader.load());
        }
    }
    
    @Override
    public final void save() throws ConfigurateException {
        this.save(this.node);
    }
    
    @Override
    public void save(final ConfigurationNode newNode) throws ConfigurateException {
        Objects.requireNonNull(newNode, "newNode");
        synchronized (this.loader) {
            final ConfigurationNode existing = this.node;
            if (existing.getClass().equals(newNode.getClass())) {
                this.node = (N)newNode;
                this.loader.save(this.node);
                if (newNode != existing) {
                    this.updateListener.submit(this.node);
                }
            }
            else {
                this.loader.save(((ScopedConfigurationNode<ConfigurationNode>)this.node).from(newNode));
                this.updateListener.submit(this.node);
            }
        }
    }
    
    @Override
    public final Publisher<N> saveAsync() {
        return Publisher.execute(() -> {
            this.save();
            return this.node();
        }, this.updateListener.executor());
    }
    
    @Override
    public final Publisher<N> updateAsync(final Function<N, ? extends N> updater) {
        return Publisher.execute(() -> {
            final N newNode = updater.apply(this.node());
            this.save(newNode);
            return newNode;
        }, this.updateListener.executor());
    }
    
    @Override
    public final N node() {
        return this.node;
    }
    
    @Override
    public final ConfigurationLoader<? extends N> loader() {
        return this.loader;
    }
    
    @Override
    public final N get(final Object... path) {
        return (N)this.node().node(path);
    }
    
    @Override
    public final N get(final Iterable<?> path) {
        return (N)this.node().node(path);
    }
    
    @Override
    public final <T> ValueReference<T, N> referenceTo(final TypeToken<T> type, final NodePath path, final T def) throws SerializationException {
        return new ValueReferenceImpl<T, N>(this, path, type, def);
    }
    
    @Override
    public final <T> ValueReference<T, N> referenceTo(final Class<T> type, final NodePath path, final T def) throws SerializationException {
        return new ValueReferenceImpl<T, N>(this, path, type, def);
    }
    
    @Override
    public final Publisher<N> updates() {
        return this.updateListener;
    }
    
    @Override
    public final Publisher<Map.Entry<ErrorPhase, Throwable>> errors() {
        return this.errorListener;
    }
    
    @Override
    public void close() {
        this.updateListener.onClose();
    }
}
