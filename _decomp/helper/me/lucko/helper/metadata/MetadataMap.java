// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.metadata;

import com.google.common.collect.ImmutableMap;
import java.util.function.Supplier;
import javax.annotation.Nullable;
import java.util.function.Consumer;
import java.util.Optional;
import javax.annotation.Nonnull;

public interface MetadataMap
{
    @Nonnull
    default MetadataMap create() {
        return new MetadataMapImpl();
    }
    
     <T> void put(@Nonnull final MetadataKey<T> p0, @Nonnull final T p1);
    
     <T> void put(@Nonnull final MetadataKey<T> p0, @Nonnull final TransientValue<T> p1);
    
     <T> void forcePut(@Nonnull final MetadataKey<T> p0, @Nonnull final T p1);
    
     <T> void forcePut(@Nonnull final MetadataKey<T> p0, @Nonnull final TransientValue<T> p1);
    
     <T> boolean putIfAbsent(@Nonnull final MetadataKey<T> p0, @Nonnull final T p1);
    
     <T> boolean putIfAbsent(@Nonnull final MetadataKey<T> p0, @Nonnull final TransientValue<T> p1);
    
    @Nonnull
     <T> Optional<T> get(@Nonnull final MetadataKey<T> p0);
    
     <T> boolean ifPresent(@Nonnull final MetadataKey<T> p0, @Nonnull final Consumer<? super T> p1);
    
    @Nullable
     <T> T getOrNull(@Nonnull final MetadataKey<T> p0);
    
    @Nonnull
     <T> T getOrDefault(@Nonnull final MetadataKey<T> p0, @Nullable final T p1);
    
    @Nonnull
     <T> T getOrPut(@Nonnull final MetadataKey<T> p0, @Nonnull final Supplier<? extends T> p1);
    
    @Nonnull
     <T> T getOrPutExpiring(@Nonnull final MetadataKey<T> p0, @Nonnull final Supplier<? extends TransientValue<T>> p1);
    
    boolean has(@Nonnull final MetadataKey<?> p0);
    
    boolean remove(@Nonnull final MetadataKey<?> p0);
    
    void clear();
    
    @Nonnull
    ImmutableMap<MetadataKey<?>, Object> asMap();
    
    boolean isEmpty();
    
    void cleanup();
}
