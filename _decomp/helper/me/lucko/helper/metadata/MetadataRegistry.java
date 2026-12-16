// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.metadata;

import java.util.Optional;
import javax.annotation.Nonnull;

public interface MetadataRegistry<T>
{
    @Nonnull
    MetadataMap provide(@Nonnull final T p0);
    
    @Nonnull
    Optional<MetadataMap> get(@Nonnull final T p0);
    
    void remove(@Nonnull final T p0);
    
    void cleanup();
}
