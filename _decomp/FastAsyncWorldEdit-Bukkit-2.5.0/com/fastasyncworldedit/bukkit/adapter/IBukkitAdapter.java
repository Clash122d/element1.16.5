// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.bukkit.adapter;

import java.util.Objects;
import com.fastasyncworldedit.core.util.TaskManager;
import java.util.List;
import org.bukkit.BlockChangeDelegate;
import com.sk89q.worldedit.bukkit.EditSessionBlockChangeDelegate;
import com.sk89q.worldedit.bukkit.BukkitAdapter;
import org.bukkit.TreeType;
import com.sk89q.worldedit.EditSession;
import com.sk89q.worldedit.util.TreeGenerator;
import com.sk89q.worldedit.NotABlockException;
import com.sk89q.worldedit.world.entity.EntityTypes;
import com.sk89q.worldedit.world.gamemode.GameModes;
import org.bukkit.GameMode;
import com.sk89q.worldedit.world.biome.BiomeTypes;
import org.bukkit.block.Biome;
import com.sk89q.worldedit.world.biome.BiomeType;
import com.sk89q.worldedit.bukkit.BukkitPlayer;
import org.bukkit.entity.Player;
import com.fastasyncworldedit.bukkit.util.BukkitItemStack;
import com.sk89q.worldedit.blocks.BaseItemStack;
import org.bukkit.inventory.ItemStack;
import com.sk89q.worldedit.world.block.BlockStateHolder;
import com.sk89q.worldedit.world.block.BlockState;
import org.bukkit.block.data.BlockData;
import com.sk89q.worldedit.world.item.ItemTypes;
import com.sk89q.worldedit.world.block.BlockTypes;
import com.sk89q.worldedit.world.entity.EntityType;
import com.sk89q.worldedit.world.block.BlockType;
import java.util.Locale;
import org.bukkit.Material;
import com.sk89q.worldedit.world.item.ItemType;
import com.sk89q.worldedit.bukkit.BukkitEntity;
import org.bukkit.entity.Entity;
import com.sk89q.worldedit.math.BlockVector3;
import org.bukkit.Location;
import com.sk89q.worldedit.math.Vector3;
import org.bukkit.Bukkit;
import com.google.common.base.Preconditions;
import com.sk89q.worldedit.bukkit.WorldEditPlugin;
import com.sk89q.worldedit.bukkit.BukkitWorld;
import com.sk89q.worldedit.world.World;

public interface IBukkitAdapter
{
    default BukkitWorld asBukkitWorld(final World world) {
        if (world instanceof final BukkitWorld bukkitWorld2) {
            return bukkitWorld2;
        }
        final BukkitWorld bukkitWorld = WorldEditPlugin.getInstance().getInternalPlatform().matchWorld(world);
        if (bukkitWorld == null) {
            throw new RuntimeException("World '" + world.getName() + "' has no matching version in Bukkit");
        }
        return bukkitWorld;
    }
    
    default org.bukkit.World adapt(final World world) {
        Preconditions.checkNotNull((Object)world);
        if (world instanceof final BukkitWorld bukkitWorld) {
            return bukkitWorld.getWorld();
        }
        final org.bukkit.World match = Bukkit.getServer().getWorld(world.getName());
        if (match != null) {
            return match;
        }
        throw new IllegalArgumentException("Can't find a Bukkit world for " + world);
    }
    
    default Location adapt(final org.bukkit.World world, final Vector3 position) {
        Preconditions.checkNotNull((Object)world);
        Preconditions.checkNotNull((Object)position);
        return new Location(world, position.getX(), position.getY(), position.getZ());
    }
    
    default Location adapt(final org.bukkit.World world, final BlockVector3 position) {
        return this.adapt(world, position.toVector3());
    }
    
    default Location adapt(final org.bukkit.World world, final com.sk89q.worldedit.util.Location location) {
        Preconditions.checkNotNull((Object)world);
        Preconditions.checkNotNull((Object)location);
        return new Location(world, location.getX(), location.getY(), location.getZ(), location.getYaw(), location.getPitch());
    }
    
    default Vector3 asVector(final Location location) {
        Preconditions.checkNotNull((Object)location);
        return Vector3.at(location.getX(), location.getY(), location.getZ());
    }
    
    default BlockVector3 asBlockVector(final Location location) {
        Preconditions.checkNotNull((Object)location);
        return BlockVector3.at(location.getX(), location.getY(), location.getZ());
    }
    
    default com.sk89q.worldedit.entity.Entity adapt(final Entity entity) {
        Preconditions.checkNotNull((Object)entity);
        return new BukkitEntity(entity);
    }
    
    default Material adapt(final ItemType itemType) {
        Preconditions.checkNotNull((Object)itemType);
        if (!itemType.getId().startsWith("minecraft:")) {
            throw new IllegalArgumentException("Bukkit only supports Minecraft items");
        }
        return Material.getMaterial(itemType.getId().substring(10).toUpperCase(Locale.ROOT));
    }
    
    default Material adapt(final BlockType blockType) {
        Preconditions.checkNotNull((Object)blockType);
        if (!blockType.getId().startsWith("minecraft:")) {
            throw new IllegalArgumentException("Bukkit only supports Minecraft blocks");
        }
        final String id = blockType.getId().substring(10).toUpperCase(Locale.ROOT);
        return Material.getMaterial(id);
    }
    
    default org.bukkit.entity.EntityType adapt(final EntityType entityType) {
        if (!entityType.getId().startsWith("minecraft:")) {
            throw new IllegalArgumentException("Bukkit only supports vanilla entities");
        }
        return org.bukkit.entity.EntityType.fromName(entityType.getId().substring(10).toLowerCase(Locale.ROOT));
    }
    
    default BlockType asBlockType(final Material material) {
        Preconditions.checkNotNull((Object)material);
        if (!material.isBlock()) {
            throw new IllegalArgumentException(material.getKey() + " is not a block!") {
                @Override
                public synchronized Throwable fillInStackTrace() {
                    return this;
                }
            };
        }
        return BlockTypes.get(material.getKey().toString());
    }
    
    default ItemType asItemType(final Material material) {
        return ItemTypes.get(material.getKey().toString());
    }
    
    default BlockState adapt(final BlockData blockData) {
        final String id = blockData.getAsString();
        return BlockState.get(id);
    }
    
    default <B extends BlockStateHolder<B>> BlockData adapt(final B block) {
        return Bukkit.createBlockData(block.getAsString());
    }
    
    default BaseItemStack adapt(final ItemStack itemStack) {
        Preconditions.checkNotNull((Object)itemStack);
        return new BukkitItemStack(itemStack);
    }
    
    default ItemStack adapt(final BaseItemStack item) {
        Preconditions.checkNotNull((Object)item);
        if (item instanceof final BukkitItemStack bukkitItemStack) {
            return bukkitItemStack.getBukkitItemStack();
        }
        return new ItemStack(this.adapt(item.getType()), item.getAmount());
    }
    
    default BukkitPlayer adapt(final Player player) {
        return WorldEditPlugin.getInstance().wrapPlayer(player);
    }
    
    default Player adapt(final com.sk89q.worldedit.entity.Player player) {
        return ((BukkitPlayer)player).getPlayer();
    }
    
    default Biome adapt(final BiomeType biomeType) {
        if (!biomeType.getId().startsWith("minecraft:")) {
            throw new IllegalArgumentException("Bukkit only supports vanilla biomes");
        }
        try {
            return Biome.valueOf(biomeType.getId().substring(10).toUpperCase(Locale.ROOT));
        }
        catch (final IllegalArgumentException e) {
            return null;
        }
    }
    
    default BiomeType adapt(final Biome biome) {
        return BiomeTypes.get(biome.name().toLowerCase(Locale.ROOT));
    }
    
    default boolean equals(final BlockType blockType, final Material type) {
        return blockType == this.asItemType(type).getBlockType();
    }
    
    default World adapt(final org.bukkit.World world) {
        Preconditions.checkNotNull((Object)world);
        return new BukkitWorld(world);
    }
    
    default com.sk89q.worldedit.world.gamemode.GameMode adapt(final GameMode gameMode) {
        Preconditions.checkNotNull((Object)gameMode);
        return GameModes.get(gameMode.name().toLowerCase(Locale.ROOT));
    }
    
    default EntityType adapt(final org.bukkit.entity.EntityType entityType) {
        return EntityTypes.get(entityType.getName().toLowerCase(Locale.ROOT));
    }
    
    default BlockState asBlockState(final ItemStack itemStack) {
        Preconditions.checkNotNull((Object)itemStack);
        if (itemStack.getType().isBlock()) {
            return this.adapt(itemStack.getType().createBlockData());
        }
        throw new NotABlockException();
    }
    
    default boolean generateTree(final TreeGenerator.TreeType type, final EditSession editSession, BlockVector3 pt, final org.bukkit.World world) {
        final TreeType bukkitType = BukkitWorld.toBukkitTreeType(type);
        if (bukkitType == TreeType.CHORUS_PLANT) {
            pt = pt.add(0, 1, 0);
        }
        return type != null && world.generateTree(BukkitAdapter.adapt(world, pt), bukkitType, (BlockChangeDelegate)new EditSessionBlockChangeDelegate(editSession));
    }
    
    default List<Entity> getEntities(final org.bukkit.World world) {
        final TaskManager taskManager = TaskManager.taskManager();
        Objects.requireNonNull(world);
        return taskManager.sync(world::getEntities);
    }
}
