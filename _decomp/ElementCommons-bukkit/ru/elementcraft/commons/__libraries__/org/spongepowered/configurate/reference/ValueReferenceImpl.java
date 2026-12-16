// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.reference;

import java.util.concurrent.Executor;
import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.reactive.Disposable;
import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.reactive.Subscriber;
import java.util.function.Function;
import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.ConfigurateException;
import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.ConfigurationNode;
import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.reactive.TransactionFailedException;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.util.UnmodifiableCollections;
import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.serialize.SerializationException;
import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.serialize.TypeSerializer;
import ru.elementcraft.commons.__libraries__.io.leangen.geantyref.TypeToken;
import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.NodePath;
import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.reactive.Publisher;
import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.ScopedConfigurationNode;

class ValueReferenceImpl<T, N extends ScopedConfigurationNode<N>> implements ValueReference<T, N>, Publisher<T>
{
    private final ManualConfigurationReference<N> root;
    private final NodePath path;
    private final TypeToken<T> type;
    private final TypeSerializer<T> serializer;
    private final Cached<T> deserialized;
    
    ValueReferenceImpl(final ManualConfigurationReference<N> root, final NodePath path, final TypeToken<T> type, final T def) throws SerializationException {
        this.root = root;
        this.path = path;
        this.type = type;
        final TypeSerializer<T> serializer = root.node().options().serializers().get(type);
        if (serializer == null) {
            throw new SerializationException(this.path, type.getType(), "Unsupported type" + type);
        }
        this.serializer = serializer;
        this.deserialized = (Cached<T>)root.updateListener.map(n -> {
            try {
                return this.deserializedValueFrom((N)n, def);
            }
            catch (final SerializationException e) {
                root.errorListener.submit((Map.Entry<ConfigurationReference.ErrorPhase, Throwable>)UnmodifiableCollections.immutableMapEntry(ConfigurationReference.ErrorPhase.VALUE, e));
                throw new TransactionFailedException(e);
            }
        }).cache(this.deserializedValueFrom(root.node(), def));
    }
    
    ValueReferenceImpl(final ManualConfigurationReference<N> root, final NodePath path, final Class<T> type, final T def) throws SerializationException {
        this(root, path, (TypeToken<Object>)TypeToken.get(type), def);
    }
    
    private T deserializedValueFrom(final N parent, final T defaultVal) throws SerializationException {
        final N node = parent.node((Iterable<?>)this.path);
        if (!node.virtual()) {
            return this.serializer.deserialize(this.type.getType(), node);
        }
        final T defaultOrEmpty = (defaultVal == null) ? this.serializer.emptyValue(this.type.getType(), node.options()) : defaultVal;
        if (node.options().shouldCopyDefaults()) {
            this.serializer.serialize(this.type.getType(), defaultOrEmpty, node);
        }
        return defaultOrEmpty;
    }
    
    @Override
    public T get() {
        return this.deserialized.get();
    }
    
    @Override
    public boolean set(final T value) {
        try {
            this.serializer.serialize(this.type.getType(), value, this.node());
            this.deserialized.submit(value);
            return true;
        }
        catch (final SerializationException e) {
            this.root.errorListener.submit((Map.Entry<ConfigurationReference.ErrorPhase, Throwable>)UnmodifiableCollections.immutableMapEntry(ConfigurationReference.ErrorPhase.SAVING, e));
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
        catch (final ConfigurateException e) {
            this.root.errorListener.submit((Map.Entry<ConfigurationReference.ErrorPhase, Throwable>)UnmodifiableCollections.immutableMapEntry(ConfigurationReference.ErrorPhase.SAVING, e));
        }
        return false;
    }
    
    @Override
    public Publisher<Boolean> setAndSaveAsync(final T value) {
        return Publisher.execute(() -> {
            this.serializer.serialize(this.type.getType(), (T)value, this.node());
            this.deserialized.submit((T)value);
            this.root.save();
            return Boolean.valueOf(true);
        }, this.root.updates().executor());
    }
    
    @Override
    public boolean update(final Function<T, ? extends T> action) {
        try {
            return this.set(action.apply(this.get()));
        }
        catch (final Exception t) {
            this.root.errorListener.submit((Map.Entry<ConfigurationReference.ErrorPhase, Throwable>)UnmodifiableCollections.immutableMapEntry(ConfigurationReference.ErrorPhase.VALUE, t));
            return false;
        }
    }
    
    @Override
    public Publisher<Boolean> updateAsync(final Function<T, ? extends T> action) {
        return Publisher.execute(() -> {
            final T orig = this.get();
            final T updated = action.apply(orig);
            this.serializer.serialize(this.type.getType(), updated, this.node());
            this.deserialized.submit(updated);
            this.root.save();
            return Boolean.valueOf(true);
        }, this.root.updates().executor());
    }
    
    @Override
    public N node() {
        return this.root.node().node((Iterable<?>)this.path);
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
    public Executor executor() {
        return this.deserialized.executor();
    }
}
