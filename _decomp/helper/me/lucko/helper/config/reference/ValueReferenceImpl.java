// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.config.reference;

import java.util.concurrent.Executor;
import me.lucko.helper.config.reactive.Disposable;
import me.lucko.helper.config.reactive.Subscriber;
import java.util.function.Function;
import java.io.IOException;
import me.lucko.helper.config.ConfigurationNode;
import me.lucko.helper.config.reactive.TransactionFailedException;
import com.google.common.collect.Maps;
import me.lucko.helper.config.objectmapping.ObjectMappingException;
import java.util.Arrays;
import me.lucko.helper.config.objectmapping.serialize.TypeSerializer;
import com.google.common.reflect.TypeToken;
import me.lucko.helper.config.reactive.Publisher;

class ValueReferenceImpl<T> implements ValueReference<T>, Publisher<T>
{
    private final ManualConfigurationReference<?> root;
    private final Object[] path;
    private final TypeToken<T> type;
    private final TypeSerializer<T> serializer;
    private final Cached<T> deserialized;
    
    ValueReferenceImpl(final ManualConfigurationReference<?> root, final Object[] path, final TypeToken<T> type, final T def) throws ObjectMappingException {
        this.root = root;
        this.path = Arrays.copyOf(path, path.length);
        this.type = type;
        this.serializer = ((ConfigurationNode)root.getNode()).getOptions().getSerializers().get(type);
        if (this.serializer == null) {
            throw new ObjectMappingException("Unsupported type" + type);
        }
        this.deserialized = (Cached<T>)root.updateListener.map(n -> {
            try {
                return this.deserializedValueFrom(n, def);
            }
            catch (final ObjectMappingException e) {
                root.errorListener.submit(Maps.immutableEntry((Object)ConfigurationReference.ErrorPhase.VALUE, (Object)e));
                throw new TransactionFailedException(e);
            }
        }).cache(this.deserializedValueFrom((ConfigurationNode)root.getNode(), def));
    }
    
    ValueReferenceImpl(final ManualConfigurationReference<?> root, final Object[] path, final Class<T> type, final T def) throws ObjectMappingException {
        this(root, path, (com.google.common.reflect.TypeToken<Object>)TypeToken.of((Class)type), def);
    }
    
    private T deserializedValueFrom(final ConfigurationNode parent, final T defaultVal) throws ObjectMappingException {
        final ConfigurationNode node = parent.getNode(this.path);
        final T possible = this.serializer.deserialize(this.type, node);
        if (possible != null) {
            return possible;
        }
        if (defaultVal != null && node.getOptions().shouldCopyDefaults()) {
            this.serializer.serialize(this.type, defaultVal, node);
        }
        return defaultVal;
    }
    
    @Override
    public T get() {
        return this.deserialized.get();
    }
    
    @Override
    public boolean set(final T value) {
        try {
            this.serializer.serialize(this.type, value, this.getNode());
            this.deserialized.submit(value);
            return true;
        }
        catch (final ObjectMappingException e) {
            this.root.errorListener.submit(Maps.immutableEntry((Object)ConfigurationReference.ErrorPhase.SAVING, (Object)e));
            return false;
        }
    }
    
    @Override
    public boolean setAndSave(final T value) {
        try {
            if (this.set(value)) {
                this.root.save();
                return true;
            }
        }
        catch (final IOException e) {
            this.root.errorListener.submit(Maps.immutableEntry((Object)ConfigurationReference.ErrorPhase.SAVING, (Object)e));
        }
        return false;
    }
    
    @Override
    public Publisher<Boolean> setAndSaveAsync(final T value) {
        return Publisher.execute(() -> {
            this.serializer.serialize(this.type, (T)value, this.getNode());
            this.deserialized.submit((T)value);
            this.root.save();
            return Boolean.valueOf(true);
        }, this.root.updates().getExecutor());
    }
    
    @Override
    public boolean update(final Function<T, ? extends T> action) {
        try {
            return this.set(action.apply(this.get()));
        }
        catch (final Throwable t) {
            this.root.errorListener.submit(Maps.immutableEntry((Object)ConfigurationReference.ErrorPhase.VALUE, (Object)t));
            return false;
        }
    }
    
    @Override
    public Publisher<Boolean> updateAsync(final Function<T, ? extends T> action) {
        return Publisher.execute(() -> {
            final T orig = this.get();
            final T updated = action.apply(orig);
            this.serializer.serialize(this.type, updated, this.getNode());
            this.deserialized.submit(updated);
            this.root.save();
            return Boolean.valueOf(true);
        }, this.root.updates().getExecutor());
    }
    
    @Override
    public ConfigurationNode getNode() {
        return ((ConfigurationNode)this.root.getNode()).getNode(this.path);
    }
    
    @Override
    public Disposable subscribe(final Subscriber<? super T> subscriber) {
        return this.deserialized.subscribe(subscriber);
    }
    
    @Override
    public boolean hasSubscribers() {
        return this.deserialized.hasSubscribers();
    }
    
    @Override
    public Executor getExecutor() {
        return this.deserialized.getExecutor();
    }
}
