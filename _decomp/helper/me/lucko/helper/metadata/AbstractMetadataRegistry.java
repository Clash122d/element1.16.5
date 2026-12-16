// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.metadata;

import java.util.function.Predicate;
import java.util.Optional;
import java.util.Objects;
import com.google.common.cache.CacheBuilder;
import javax.annotation.Nonnull;
import com.google.common.cache.LoadingCache;
import com.google.common.cache.CacheLoader;

public class AbstractMetadataRegistry<T> implements MetadataRegistry<T>
{
    private static final CacheLoader<?, MetadataMap> LOADER;
    @Nonnull
    protected final LoadingCache<T, MetadataMap> cache;
    
    public AbstractMetadataRegistry() {
        this.cache = (LoadingCache<T, MetadataMap>)CacheBuilder.newBuilder().build((CacheLoader)getLoader());
    }
    
    private static <T> CacheLoader<T, MetadataMap> getLoader() {
        return (CacheLoader<T, MetadataMap>)AbstractMetadataRegistry.LOADER;
    }
    
    @Nonnull
    @Override
    public MetadataMap provide(@Nonnull final T id) {
        Objects.requireNonNull(id, "id");
        return (MetadataMap)this.cache.getUnchecked((Object)id);
    }
    
    @Nonnull
    @Override
    public Optional<MetadataMap> get(@Nonnull final T id) {
        Objects.requireNonNull(id, "id");
        return Optional.ofNullable(this.cache.getIfPresent((Object)id));
    }
    
    @Override
    public void remove(@Nonnull final T id) {
        final MetadataMap map = (MetadataMap)this.cache.asMap().remove(id);
        if (map != null) {
            map.clear();
        }
    }
    
    @Override
    public void cleanup() {
        this.cache.asMap().values().removeIf(MetadataMap::isEmpty);
    }
    
    static {
        LOADER = new Loader<Object>();
    }
    
    private static final class Loader<T> extends CacheLoader<T, MetadataMap>
    {
        public MetadataMap load(@Nonnull final T key) {
            return MetadataMap.create();
        }
    }
}
