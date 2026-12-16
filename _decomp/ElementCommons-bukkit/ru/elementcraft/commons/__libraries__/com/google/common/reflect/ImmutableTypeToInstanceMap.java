// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.google.common.reflect;

import java.util.Map;
import ru.elementcraft.commons.__libraries__.com.google.errorprone.annotations.DoNotCall;
import ru.elementcraft.commons.__libraries__.com.google.errorprone.annotations.CanIgnoreReturnValue;
import ru.elementcraft.commons.__libraries__.javax.annotation.CheckForNull;
import ru.elementcraft.commons.__libraries__.com.google.common.collect.ImmutableMap;
import ru.elementcraft.commons.__libraries__.com.google.common.collect.ForwardingMap;

@ElementTypesAreNonnullByDefault
public final class ImmutableTypeToInstanceMap<B> extends ForwardingMap<TypeToken<? extends B>, B> implements TypeToInstanceMap<B>
{
    private final ImmutableMap<TypeToken<? extends B>, B> delegate;
    
    public static <B> ImmutableTypeToInstanceMap<B> of() {
        return new ImmutableTypeToInstanceMap<B>(ImmutableMap.of());
    }
    
    public static <B> Builder<B> builder() {
        return new Builder<B>();
    }
    
    private ImmutableTypeToInstanceMap(final ImmutableMap<TypeToken<? extends B>, B> delegate) {
        this.delegate = delegate;
    }
    
    @CheckForNull
    @Override
    public <T extends B> T getInstance(final TypeToken<T> type) {
        return (T)this.trustedGet((TypeToken<Object>)type.rejectTypeVariables());
    }
    
    @CheckForNull
    @Override
    public <T extends B> T getInstance(final Class<T> type) {
        return this.trustedGet((TypeToken<T>)TypeToken.of((Class<T>)type));
    }
    
    @Deprecated
    @CheckForNull
    @CanIgnoreReturnValue
    @DoNotCall("Always throws UnsupportedOperationException")
    @Override
    public <T extends B> T putInstance(final TypeToken<T> type, final T value) {
        throw new UnsupportedOperationException();
    }
    
    @Deprecated
    @CheckForNull
    @CanIgnoreReturnValue
    @DoNotCall("Always throws UnsupportedOperationException")
    @Override
    public <T extends B> T putInstance(final Class<T> type, final T value) {
        throw new UnsupportedOperationException();
    }
    
    @Deprecated
    @CheckForNull
    @CanIgnoreReturnValue
    @DoNotCall("Always throws UnsupportedOperationException")
    @Override
    public B put(final TypeToken<? extends B> key, final B value) {
        throw new UnsupportedOperationException();
    }
    
    @Deprecated
    @DoNotCall("Always throws UnsupportedOperationException")
    @Override
    public void putAll(final Map<? extends TypeToken<? extends B>, ? extends B> map) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    protected Map<TypeToken<? extends B>, B> delegate() {
        return this.delegate;
    }
    
    @CheckForNull
    private <T extends B> T trustedGet(final TypeToken<T> type) {
        return (T)this.delegate.get(type);
    }
    
    public static final class Builder<B>
    {
        private final ImmutableMap.Builder<TypeToken<? extends B>, B> mapBuilder;
        
        private Builder() {
            this.mapBuilder = ImmutableMap.builder();
        }
        
        @CanIgnoreReturnValue
        public <T extends B> Builder<B> put(final Class<T> key, final T value) {
            this.mapBuilder.put(TypeToken.of((Class<? extends B>)key), value);
            return this;
        }
        
        @CanIgnoreReturnValue
        public <T extends B> Builder<B> put(final TypeToken<T> key, final T value) {
            this.mapBuilder.put((TypeToken<? extends B>)key.rejectTypeVariables(), value);
            return this;
        }
        
        public ImmutableTypeToInstanceMap<B> build() {
            return new ImmutableTypeToInstanceMap<B>(this.mapBuilder.buildOrThrow(), null);
        }
    }
}
