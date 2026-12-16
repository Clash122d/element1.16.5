// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.config.reference;

import me.lucko.helper.config.objectmapping.ObjectMappingException;
import com.google.common.reflect.TypeToken;
import java.util.function.Function;
import me.lucko.helper.config.reactive.Publisher;
import java.util.Objects;
import java.io.IOException;
import java.util.concurrent.Executor;
import java.util.Map;
import me.lucko.helper.config.reactive.Processor;
import me.lucko.helper.config.loader.ConfigurationLoader;
import me.lucko.helper.config.ConfigurationNode;

class ManualConfigurationReference<N extends ConfigurationNode> implements ConfigurationReference<N>
{
    protected volatile N node;
    private final ConfigurationLoader<? extends N> loader;
    protected final Processor.TransactionalIso<N> updateListener;
    protected final Processor.Iso<Map.Entry<ErrorPhase, Throwable>> errorListener;
    
    ManualConfigurationReference(final ConfigurationLoader<? extends N> loader, final Executor taskExecutor) {
        this.loader = loader;
        this.updateListener = Processor.createTransactional(taskExecutor);
        (this.errorListener = Processor.create(taskExecutor)).setFallbackHandler(it -> {
            System.out.println("Unhandled error while performing a " + it.getKey() + " for a configuration reference: " + it.getValue());
            it.getValue().printStackTrace();
        });
    }
    
    @Override
    public void load() throws IOException {
        synchronized (this.loader) {
            this.updateListener.submit(this.node = (N)this.loader.load());
        }
    }
    
    @Override
    public void save() throws IOException {
        this.save(this.node);
    }
    
    @Override
    public void save(final N newNode) throws IOException {
        synchronized (this.loader) {
            this.loader.save(this.node = Objects.requireNonNull(newNode));
        }
    }
    
    @Override
    public Publisher<N> saveAsync() {
        return Publisher.execute(() -> {
            this.save();
            return this.getNode();
        }, this.updateListener.getExecutor());
    }
    
    @Override
    public Publisher<N> updateAsync(final Function<N, ? extends N> updater) {
        return Publisher.execute(() -> {
            final N newNode = updater.apply(this.getNode());
            this.save(newNode);
            return newNode;
        }, this.updateListener.getExecutor());
    }
    
    @Override
    public N getNode() {
        return this.node;
    }
    
    @Override
    public ConfigurationLoader<? extends N> getLoader() {
        return this.loader;
    }
    
    @Override
    public N get(final Object... path) {
        return (N)this.getNode().getNode(path);
    }
    
    @Override
    public <T> ValueReference<T> referenceTo(final TypeToken<T> type, final Object[] path, final T def) throws ObjectMappingException {
        return new ValueReferenceImpl<T>(this, path, type, def);
    }
    
    @Override
    public <T> ValueReference<T> referenceTo(final Class<T> type, final Object[] path, final T def) throws ObjectMappingException {
        return new ValueReferenceImpl<T>(this, path, type, def);
    }
    
    @Override
    public Publisher<N> updates() {
        return this.updateListener;
    }
    
    @Override
    public Publisher<Map.Entry<ErrorPhase, Throwable>> errors() {
        return this.errorListener;
    }
    
    @Override
    public void close() {
        this.updateListener.onClose();
    }
}
