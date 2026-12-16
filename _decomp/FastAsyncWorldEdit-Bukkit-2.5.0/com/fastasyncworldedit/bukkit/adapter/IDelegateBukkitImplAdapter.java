// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.bukkit.adapter;

import org.bukkit.GameMode;
import org.bukkit.block.Biome;
import com.sk89q.worldedit.world.biome.BiomeType;
import com.sk89q.worldedit.bukkit.BukkitPlayer;
import com.sk89q.worldedit.world.block.BlockStateHolder;
import com.sk89q.worldedit.world.entity.EntityType;
import org.bukkit.Material;
import com.sk89q.worldedit.world.item.ItemType;
import com.sk89q.worldedit.math.Vector3;
import com.sk89q.worldedit.bukkit.BukkitWorld;
import com.fastasyncworldedit.core.queue.implementation.packet.ChunkPacket;
import org.bukkit.WorldCreator;
import com.sk89q.worldedit.util.nbt.BinaryTag;
import com.sk89q.jnbt.Tag;
import com.sk89q.worldedit.world.registry.BlockMaterial;
import java.util.OptionalInt;
import org.bukkit.block.data.BlockData;
import org.bukkit.inventory.ItemStack;
import com.sk89q.worldedit.blocks.BaseItemStack;
import com.sk89q.worldedit.util.Direction;
import com.sk89q.worldedit.blocks.BaseItem;
import org.bukkit.World;
import com.sk89q.worldedit.util.nbt.CompoundBinaryTag;
import com.sk89q.worldedit.math.BlockVector3;
import org.bukkit.entity.Player;
import com.sk89q.worldedit.registry.state.Property;
import java.util.Map;
import com.sk89q.worldedit.world.block.BlockType;
import com.sk89q.worldedit.entity.BaseEntity;
import org.bukkit.entity.Entity;
import com.sk89q.worldedit.world.block.BlockState;
import org.bukkit.Location;
import javax.annotation.Nullable;
import com.sk89q.worldedit.world.DataFixer;
import com.sk89q.worldedit.bukkit.adapter.BukkitImplAdapter;

public interface IDelegateBukkitImplAdapter<T> extends BukkitImplAdapter<T>
{
    BukkitImplAdapter<T> getParent();
    
    @Nullable
    default DataFixer getDataFixer() {
        return this.getParent().getDataFixer();
    }
    
    default boolean supportsWatchdog() {
        return this.getParent().supportsWatchdog();
    }
    
    default void tickWatchdog() {
        this.getParent().tickWatchdog();
    }
    
    default BlockState getBlock(final Location location) {
        return this.getParent().getBlock(location);
    }
    
    @Nullable
    default BaseEntity getEntity(final Entity entity) {
        return this.getParent().getEntity(entity);
    }
    
    @Nullable
    default Entity createEntity(final Location location, final BaseEntity state) {
        return this.getParent().createEntity(location, state);
    }
    
    default Map<String, ? extends Property<?>> getProperties(final BlockType blockType) {
        return this.getParent().getProperties(blockType);
    }
    
    default void sendFakeNBT(final Player player, final BlockVector3 pos, final CompoundBinaryTag nbtData) {
        this.getParent().sendFakeNBT(player, pos, nbtData);
    }
    
    default void sendFakeOP(final Player player) {
        this.getParent().sendFakeOP(player);
    }
    
    default boolean simulateItemUse(final World world, final BlockVector3 position, final BaseItem item, final Direction face) {
        return this.getParent().simulateItemUse(world, position, item, face);
    }
    
    default ItemStack adapt(final BaseItemStack item) {
        return this.getParent().adapt(item);
    }
    
    default BaseItemStack adapt(final ItemStack itemStack) {
        return this.getParent().adapt(itemStack);
    }
    
    default OptionalInt getInternalBlockStateId(final BlockData data) {
        return this.getParent().getInternalBlockStateId(data);
    }
    
    default OptionalInt getInternalBlockStateId(final BlockState state) {
        return this.getParent().getInternalBlockStateId(state);
    }
    
    default BlockMaterial getMaterial(final BlockType blockType) {
        return this.getParent().getMaterial(blockType);
    }
    
    default BlockMaterial getMaterial(final BlockState blockState) {
        return this.getParent().getMaterial(blockState);
    }
    
    default Tag toNative(final T foreign) {
        return this.getParent().toNative(foreign);
    }
    
    default BinaryTag toNativeBinary(final T foreign) {
        return this.getParent().toNativeBinary(foreign);
    }
    
    default T fromNative(final Tag foreign) {
        return this.getParent().fromNative(foreign);
    }
    
    default T fromNativeBinary(final BinaryTag foreign) {
        return this.getParent().fromNativeBinary(foreign);
    }
    
    @Nullable
    default World createWorld(final WorldCreator creator) {
        return this.getParent().createWorld(creator);
    }
    
    default void sendFakeChunk(final World world, final Player player, final ChunkPacket packet) {
        this.getParent().sendFakeChunk(world, player, packet);
    }
    
    default BukkitWorld asBukkitWorld(final com.sk89q.worldedit.world.World world) {
        return this.getParent().asBukkitWorld(world);
    }
    
    default World adapt(final com.sk89q.worldedit.world.World world) {
        return this.getParent().adapt(world);
    }
    
    default Location adapt(final World world, final Vector3 position) {
        return this.getParent().adapt(world, position);
    }
    
    default Location adapt(final World world, final BlockVector3 position) {
        return this.getParent().adapt(world, position);
    }
    
    default Location adapt(final World world, final com.sk89q.worldedit.util.Location location) {
        return this.getParent().adapt(world, location);
    }
    
    default Vector3 asVector(final Location location) {
        return this.getParent().asVector(location);
    }
    
    default BlockVector3 asBlockVector(final Location location) {
        return this.getParent().asBlockVector(location);
    }
    
    default com.sk89q.worldedit.entity.Entity adapt(final Entity entity) {
        return this.getParent().adapt(entity);
    }
    
    default Material adapt(final ItemType itemType) {
        return this.getParent().adapt(itemType);
    }
    
    default Material adapt(final BlockType blockType) {
        return this.getParent().adapt(blockType);
    }
    
    default org.bukkit.entity.EntityType adapt(final EntityType entityType) {
        return this.getParent().adapt(entityType);
    }
    
    default BlockType asBlockType(final Material material) {
        return this.getParent().asBlockType(material);
    }
    
    default ItemType asItemType(final Material material) {
        return this.getParent().asItemType(material);
    }
    
    default BlockState adapt(final BlockData blockData) {
        return this.getParent().adapt(blockData);
    }
    
    default <B extends BlockStateHolder<B>> BlockData adapt(final B block) {
        return this.getParent().adapt(block);
    }
    
    default BukkitPlayer adapt(final Player player) {
        return this.getParent().adapt(player);
    }
    
    default Player adapt(final com.sk89q.worldedit.entity.Player player) {
        return this.getParent().adapt(player);
    }
    
    default Biome adapt(final BiomeType biomeType) {
        return this.getParent().adapt(biomeType);
    }
    
    default BiomeType adapt(final Biome biome) {
        return this.getParent().adapt(biome);
    }
    
    default boolean equals(final BlockType blockType, final Material type) {
        return this.getParent().equals(blockType, type);
    }
    
    default com.sk89q.worldedit.world.World adapt(final World world) {
        return this.getParent().adapt(world);
    }
    
    default com.sk89q.worldedit.world.gamemode.GameMode adapt(final GameMode gameMode) {
        return this.getParent().adapt(gameMode);
    }
    
    default EntityType adapt(final org.bukkit.entity.EntityType entityType) {
        return this.getParent().adapt(entityType);
    }
    
    default BlockState asBlockState(final ItemStack itemStack) {
        return this.getParent().asBlockState(itemStack);
    }
}
