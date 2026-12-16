// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.metadata.type;

import java.util.Map;
import me.lucko.helper.metadata.MetadataKey;
import java.util.Optional;
import me.lucko.helper.metadata.MetadataMap;
import javax.annotation.Nonnull;
import org.bukkit.block.Block;
import me.lucko.helper.serialize.BlockPosition;
import me.lucko.helper.metadata.MetadataRegistry;

public interface BlockMetadataRegistry extends MetadataRegistry<BlockPosition>
{
    @Nonnull
    MetadataMap provide(@Nonnull final Block p0);
    
    @Nonnull
    Optional<MetadataMap> get(@Nonnull final Block p0);
    
    @Nonnull
     <K> Map<BlockPosition, K> getAllWithKey(@Nonnull final MetadataKey<K> p0);
}
