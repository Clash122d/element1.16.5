// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.metadata;

import org.bukkit.World;
import org.bukkit.block.Block;
import me.lucko.helper.serialize.BlockPosition;
import org.bukkit.Bukkit;
import org.bukkit.entity.Entity;
import me.lucko.helper.utils.Players;
import com.google.common.collect.ImmutableMap;
import java.util.Map;
import java.util.Optional;
import java.util.Objects;
import javax.annotation.Nonnull;
import org.bukkit.entity.Player;
import java.util.UUID;
import me.lucko.helper.metadata.type.WorldMetadataRegistry;
import me.lucko.helper.metadata.type.BlockMetadataRegistry;
import me.lucko.helper.metadata.type.EntityMetadataRegistry;
import me.lucko.helper.metadata.type.PlayerMetadataRegistry;

final class StandardMetadataRegistries
{
    public static final PlayerMetadataRegistry PLAYER;
    public static final EntityMetadataRegistry ENTITY;
    public static final BlockMetadataRegistry BLOCK;
    public static final WorldMetadataRegistry WORLD;
    private static final MetadataRegistry<?>[] VALUES;
    
    public static MetadataRegistry<?>[] values() {
        return StandardMetadataRegistries.VALUES;
    }
    
    private StandardMetadataRegistries() {
        throw new UnsupportedOperationException("This class cannot be instantiated");
    }
    
    static {
        PLAYER = new PlayerRegistry();
        ENTITY = new EntityRegistry();
        BLOCK = new BlockRegistry();
        WORLD = new WorldRegistry();
        VALUES = new MetadataRegistry[] { StandardMetadataRegistries.PLAYER, StandardMetadataRegistries.ENTITY, StandardMetadataRegistries.BLOCK, StandardMetadataRegistries.WORLD };
    }
    
    private static final class PlayerRegistry extends AbstractMetadataRegistry<UUID> implements PlayerMetadataRegistry
    {
        @Nonnull
        @Override
        public MetadataMap provide(@Nonnull final Player player) {
            Objects.requireNonNull(player, "player");
            return this.provide(player.getUniqueId());
        }
        
        @Nonnull
        @Override
        public Optional<MetadataMap> get(@Nonnull final Player player) {
            Objects.requireNonNull(player, "player");
            return this.get(player.getUniqueId());
        }
        
        @Nonnull
        @Override
        public <K> Map<Player, K> getAllWithKey(@Nonnull final MetadataKey<K> key) {
            Objects.requireNonNull(key, "key");
            final ImmutableMap.Builder<Player, K> ret = (ImmutableMap.Builder<Player, K>)ImmutableMap.builder();
            this.cache.asMap().forEach((uuid, map) -> map.get((MetadataKey<Object>)key).ifPresent(t -> {
                final Player player = Players.getNullable(uuid);
                if (player != null) {
                    ret.put((Object)player, t);
                }
            }));
            return (Map<Player, K>)ret.build();
        }
    }
    
    private static final class EntityRegistry extends AbstractMetadataRegistry<UUID> implements EntityMetadataRegistry
    {
        @Nonnull
        @Override
        public MetadataMap provide(@Nonnull final Entity entity) {
            Objects.requireNonNull(entity, "entity");
            return this.provide(entity.getUniqueId());
        }
        
        @Nonnull
        @Override
        public Optional<MetadataMap> get(@Nonnull final Entity entity) {
            Objects.requireNonNull(entity, "entity");
            return this.get(entity.getUniqueId());
        }
        
        @Nonnull
        @Override
        public <K> Map<Entity, K> getAllWithKey(@Nonnull final MetadataKey<K> key) {
            Objects.requireNonNull(key, "key");
            final ImmutableMap.Builder<Entity, K> ret = (ImmutableMap.Builder<Entity, K>)ImmutableMap.builder();
            this.cache.asMap().forEach((uuid, map) -> map.get((MetadataKey<Object>)key).ifPresent(t -> {
                final Entity entity = Bukkit.getEntity(uuid);
                if (entity != null) {
                    ret.put((Object)entity, t);
                }
            }));
            return (Map<Entity, K>)ret.build();
        }
    }
    
    private static final class BlockRegistry extends AbstractMetadataRegistry<BlockPosition> implements BlockMetadataRegistry
    {
        @Nonnull
        @Override
        public MetadataMap provide(@Nonnull final Block block) {
            Objects.requireNonNull(block, "block");
            return this.provide(BlockPosition.of(block));
        }
        
        @Nonnull
        @Override
        public Optional<MetadataMap> get(@Nonnull final Block block) {
            Objects.requireNonNull(block, "block");
            return this.get(BlockPosition.of(block));
        }
        
        @Nonnull
        @Override
        public <K> Map<BlockPosition, K> getAllWithKey(@Nonnull final MetadataKey<K> key) {
            Objects.requireNonNull(key, "key");
            final ImmutableMap.Builder<BlockPosition, K> ret = (ImmutableMap.Builder<BlockPosition, K>)ImmutableMap.builder();
            this.cache.asMap().forEach((pos, map) -> map.get((MetadataKey<Object>)key).ifPresent(t -> ret.put((Object)pos, t)));
            return (Map<BlockPosition, K>)ret.build();
        }
    }
    
    private static final class WorldRegistry extends AbstractMetadataRegistry<UUID> implements WorldMetadataRegistry
    {
        @Nonnull
        @Override
        public MetadataMap provide(@Nonnull final World world) {
            Objects.requireNonNull(world, "world");
            return this.provide(world.getUID());
        }
        
        @Nonnull
        @Override
        public Optional<MetadataMap> get(@Nonnull final World world) {
            Objects.requireNonNull(world, "world");
            return this.get(world.getUID());
        }
        
        @Nonnull
        @Override
        public <K> Map<World, K> getAllWithKey(@Nonnull final MetadataKey<K> key) {
            Objects.requireNonNull(key, "key");
            final ImmutableMap.Builder<World, K> ret = (ImmutableMap.Builder<World, K>)ImmutableMap.builder();
            this.cache.asMap().forEach((uuid, map) -> map.get((MetadataKey<Object>)key).ifPresent(t -> {
                final World world = Bukkit.getWorld(uuid);
                if (world != null) {
                    ret.put((Object)world, t);
                }
            }));
            return (Map<World, K>)ret.build();
        }
    }
}
