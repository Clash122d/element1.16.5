// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.metadata.type;

import java.util.Map;
import me.lucko.helper.metadata.MetadataKey;
import java.util.Optional;
import me.lucko.helper.metadata.MetadataMap;
import javax.annotation.Nonnull;
import org.bukkit.entity.Entity;
import java.util.UUID;
import me.lucko.helper.metadata.MetadataRegistry;

public interface EntityMetadataRegistry extends MetadataRegistry<UUID>
{
    @Nonnull
    MetadataMap provide(@Nonnull final Entity p0);
    
    @Nonnull
    Optional<MetadataMap> get(@Nonnull final Entity p0);
    
    @Nonnull
     <K> Map<Entity, K> getAllWithKey(@Nonnull final MetadataKey<K> p0);
}
