// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.metadata;

import me.lucko.helper.serialize.BlockPosition;
import java.util.Map;
import java.util.Optional;
import org.bukkit.World;
import org.bukkit.block.Block;
import org.bukkit.entity.Entity;
import java.util.UUID;
import org.bukkit.entity.Player;
import java.util.Objects;
import javax.annotation.Nonnull;
import me.lucko.helper.metadata.type.WorldMetadataRegistry;
import me.lucko.helper.metadata.type.BlockMetadataRegistry;
import me.lucko.helper.metadata.type.EntityMetadataRegistry;
import me.lucko.helper.metadata.type.PlayerMetadataRegistry;
import java.util.concurrent.TimeUnit;
import me.lucko.helper.Schedulers;
import me.lucko.helper.Events;
import org.bukkit.event.EventPriority;
import org.bukkit.event.player.PlayerQuitEvent;
import java.util.concurrent.atomic.AtomicBoolean;

public final class Metadata
{
    private static final AtomicBoolean SETUP;
    
    private static void ensureSetup() {
        if (Metadata.SETUP.get()) {
            return;
        }
        if (!Metadata.SETUP.getAndSet(true)) {
            Events.subscribe(PlayerQuitEvent.class, EventPriority.MONITOR).handler(e -> StandardMetadataRegistries.PLAYER.remove(e.getPlayer().getUniqueId()));
            Schedulers.builder().async().afterAndEvery(1L, TimeUnit.MINUTES).run(() -> {
                StandardMetadataRegistries.values();
                final MetadataRegistry[] array;
                int i = 0;
                for (int length = array.length; i < length; ++i) {
                    final MetadataRegistry registry = array[i];
                    registry.cleanup();
                }
            });
        }
    }
    
    public static PlayerMetadataRegistry players() {
        ensureSetup();
        return StandardMetadataRegistries.PLAYER;
    }
    
    public static EntityMetadataRegistry entities() {
        ensureSetup();
        return StandardMetadataRegistries.ENTITY;
    }
    
    public static BlockMetadataRegistry blocks() {
        ensureSetup();
        return StandardMetadataRegistries.BLOCK;
    }
    
    public static WorldMetadataRegistry worlds() {
        ensureSetup();
        return StandardMetadataRegistries.WORLD;
    }
    
    @Nonnull
    public static MetadataMap provide(@Nonnull final Object obj) {
        Objects.requireNonNull(obj, "obj");
        if (obj instanceof Player) {
            return provideForPlayer((Player)obj);
        }
        if (obj instanceof UUID) {
            return provideForPlayer((UUID)obj);
        }
        if (obj instanceof Entity) {
            return provideForEntity((Entity)obj);
        }
        if (obj instanceof Block) {
            return provideForBlock((Block)obj);
        }
        if (obj instanceof World) {
            return provideForWorld((World)obj);
        }
        throw new IllegalArgumentException("Unknown object type: " + obj.getClass());
    }
    
    @Nonnull
    public static Optional<MetadataMap> get(@Nonnull final Object obj) {
        Objects.requireNonNull(obj, "obj");
        if (obj instanceof Player) {
            return getForPlayer((Player)obj);
        }
        if (obj instanceof UUID) {
            return getForPlayer((UUID)obj);
        }
        if (obj instanceof Entity) {
            return getForEntity((Entity)obj);
        }
        if (obj instanceof Block) {
            return getForBlock((Block)obj);
        }
        if (obj instanceof World) {
            return getForWorld((World)obj);
        }
        throw new IllegalArgumentException("Unknown object type: " + obj.getClass());
    }
    
    @Nonnull
    public static MetadataMap provideForPlayer(@Nonnull final UUID uuid) {
        return players().provide(uuid);
    }
    
    @Nonnull
    public static MetadataMap provideForPlayer(@Nonnull final Player player) {
        return players().provide(player);
    }
    
    @Nonnull
    public static Optional<MetadataMap> getForPlayer(@Nonnull final UUID uuid) {
        return players().get(uuid);
    }
    
    @Nonnull
    public static Optional<MetadataMap> getForPlayer(@Nonnull final Player player) {
        return players().get(player);
    }
    
    @Nonnull
    public static <T> Map<Player, T> lookupPlayersWithKey(@Nonnull final MetadataKey<T> key) {
        return players().getAllWithKey(key);
    }
    
    @Nonnull
    public static MetadataMap provideForEntity(@Nonnull final UUID uuid) {
        return entities().provide(uuid);
    }
    
    @Nonnull
    public static MetadataMap provideForEntity(@Nonnull final Entity entity) {
        return entities().provide(entity);
    }
    
    @Nonnull
    public static Optional<MetadataMap> getForEntity(@Nonnull final UUID uuid) {
        return entities().get(uuid);
    }
    
    @Nonnull
    public static Optional<MetadataMap> getForEntity(@Nonnull final Entity entity) {
        return entities().get(entity);
    }
    
    @Nonnull
    public static <T> Map<Entity, T> lookupEntitiesWithKey(@Nonnull final MetadataKey<T> key) {
        return entities().getAllWithKey(key);
    }
    
    @Nonnull
    public static MetadataMap provideForBlock(@Nonnull final BlockPosition block) {
        return blocks().provide(block);
    }
    
    @Nonnull
    public static MetadataMap provideForBlock(@Nonnull final Block block) {
        return blocks().provide(block);
    }
    
    @Nonnull
    public static Optional<MetadataMap> getForBlock(@Nonnull final BlockPosition block) {
        return blocks().get(block);
    }
    
    @Nonnull
    public static Optional<MetadataMap> getForBlock(@Nonnull final Block block) {
        return blocks().get(block);
    }
    
    @Nonnull
    public static <T> Map<BlockPosition, T> lookupBlocksWithKey(@Nonnull final MetadataKey<T> key) {
        return blocks().getAllWithKey(key);
    }
    
    @Nonnull
    public static MetadataMap provideForWorld(@Nonnull final UUID uid) {
        return worlds().provide(uid);
    }
    
    @Nonnull
    public static MetadataMap provideForWorld(@Nonnull final World world) {
        return worlds().provide(world);
    }
    
    @Nonnull
    public static Optional<MetadataMap> getForWorld(@Nonnull final UUID uid) {
        return worlds().get(uid);
    }
    
    @Nonnull
    public static Optional<MetadataMap> getForWorld(@Nonnull final World world) {
        return worlds().get(world);
    }
    
    @Nonnull
    public static <T> Map<World, T> lookupWorldsWithKey(@Nonnull final MetadataKey<T> key) {
        return worlds().getAllWithKey(key);
    }
    
    private Metadata() {
        throw new UnsupportedOperationException("This class cannot be instantiated");
    }
    
    static {
        SETUP = new AtomicBoolean(false);
    }
}
