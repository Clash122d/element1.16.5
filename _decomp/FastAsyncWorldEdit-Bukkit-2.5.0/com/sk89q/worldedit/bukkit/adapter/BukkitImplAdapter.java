// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.bukkit.adapter;

import com.fastasyncworldedit.core.queue.IBatchProcessor;
import java.util.Collections;
import java.util.List;
import com.fastasyncworldedit.bukkit.adapter.NMSRelighterFactory;
import com.fastasyncworldedit.core.extent.processor.lighting.RelighterFactory;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Function;
import org.bukkit.Keyed;
import java.util.Arrays;
import org.bukkit.NamespacedKey;
import org.bukkit.block.Biome;
import com.sk89q.worldedit.world.biome.BiomeType;
import com.fastasyncworldedit.core.queue.IChunkGet;
import com.fastasyncworldedit.core.queue.implementation.packet.ChunkPacket;
import java.util.Objects;
import com.fastasyncworldedit.core.Fawe;
import com.fastasyncworldedit.bukkit.FaweBukkit;
import org.bukkit.WorldCreator;
import com.sk89q.worldedit.util.nbt.BinaryTag;
import com.sk89q.jnbt.AdventureNBTConverter;
import com.sk89q.jnbt.Tag;
import com.sk89q.worldedit.world.registry.BlockMaterial;
import com.sk89q.worldedit.world.RegenOptions;
import com.sk89q.worldedit.extent.Extent;
import com.sk89q.worldedit.regions.Region;
import com.sk89q.worldedit.bukkit.BukkitAdapter;
import java.util.OptionalInt;
import org.bukkit.block.data.BlockData;
import com.sk89q.worldedit.util.SideEffect;
import java.util.Set;
import org.bukkit.inventory.ItemStack;
import com.sk89q.worldedit.util.Direction;
import com.sk89q.worldedit.blocks.BaseItem;
import com.sk89q.worldedit.util.nbt.CompoundBinaryTag;
import com.sk89q.worldedit.math.BlockVector3;
import org.bukkit.entity.Player;
import com.sk89q.worldedit.registry.state.Property;
import java.util.Map;
import com.sk89q.worldedit.blocks.BaseItemStack;
import com.sk89q.worldedit.world.item.ItemType;
import com.sk89q.worldedit.util.formatting.text.Component;
import com.sk89q.worldedit.world.block.BlockType;
import com.sk89q.worldedit.entity.BaseEntity;
import org.bukkit.entity.Entity;
import com.sk89q.worldedit.internal.wna.WorldNativeAccess;
import org.bukkit.World;
import com.sk89q.worldedit.world.block.BaseBlock;
import com.sk89q.worldedit.world.block.BlockState;
import org.bukkit.Location;
import javax.annotation.Nullable;
import com.sk89q.worldedit.world.DataFixer;
import com.fastasyncworldedit.bukkit.adapter.IBukkitAdapter;

public interface BukkitImplAdapter<T> extends IBukkitAdapter
{
    @Nullable
    DataFixer getDataFixer();
    
    default boolean supportsWatchdog() {
        return false;
    }
    
    default void tickWatchdog() {
    }
    
    BlockState getBlock(final Location location);
    
    BaseBlock getFullBlock(final Location location);
    
    WorldNativeAccess<?, ?, ?> createWorldNativeAccess(final World world);
    
    @Nullable
    BaseEntity getEntity(final Entity entity);
    
    @Nullable
    Entity createEntity(final Location location, final BaseEntity state);
    
    Component getRichBlockName(final BlockType blockType);
    
    Component getRichItemName(final ItemType itemType);
    
    Component getRichItemName(final BaseItemStack itemStack);
    
    Map<String, ? extends Property<?>> getProperties(final BlockType blockType);
    
    void sendFakeNBT(final Player player, final BlockVector3 pos, final CompoundBinaryTag nbtData);
    
    void sendFakeOP(final Player player);
    
    default boolean simulateItemUse(final World world, final BlockVector3 position, final BaseItem item, final Direction face) {
        return false;
    }
    
    boolean canPlaceAt(final World world, final BlockVector3 position, final BlockState blockState);
    
    ItemStack adapt(final BaseItemStack item);
    
    BaseItemStack adapt(final ItemStack itemStack);
    
    Set<SideEffect> getSupportedSideEffects();
    
    default OptionalInt getInternalBlockStateId(final BlockData data) {
        return this.getInternalBlockStateId(BukkitAdapter.adapt(data));
    }
    
    default OptionalInt getInternalBlockStateId(final BlockState state) {
        return OptionalInt.empty();
    }
    
    default boolean regenerate(final World world, final Region region, final Extent extent, final RegenOptions options) throws Exception {
        throw new UnsupportedOperationException("This adapter does not support regeneration.");
    }
    
    default boolean clearContainerBlockContents(final World world, final BlockVector3 pt) {
        throw new UnsupportedOperationException("This adapter does not support clearing block contents.");
    }
    
    default BlockMaterial getMaterial(final BlockType blockType) {
        return this.getMaterial(blockType.getDefaultState());
    }
    
    default BlockMaterial getMaterial(final BlockState blockState) {
        return null;
    }
    
    @Deprecated
    default Tag toNative(final T foreign) {
        return AdventureNBTConverter.fromAdventure(this.toNativeBinary(foreign));
    }
    
    default BinaryTag toNativeBinary(final T foreign) {
        return this.toNative(foreign).asBinaryTag();
    }
    
    @Deprecated
    default T fromNative(final Tag foreign) {
        if (foreign == null) {
            return null;
        }
        return this.fromNativeBinary(foreign.asBinaryTag());
    }
    
    default T fromNativeBinary(final BinaryTag foreign) {
        if (foreign == null) {
            return null;
        }
        return this.fromNative(AdventureNBTConverter.fromAdventure(foreign));
    }
    
    @Nullable
    default World createWorld(final WorldCreator creator) {
        final FaweBukkit faweBukkit = Fawe.platform();
        Objects.requireNonNull(creator);
        return faweBukkit.createWorldUnloaded(creator::createWorld);
    }
    
    default void sendFakeChunk(final World world, final Player player, final ChunkPacket packet) {
        throw new UnsupportedOperationException("Cannot send fake chunks");
    }
    
    default IChunkGet get(final World world, final int chunkX, final int chunkZ) {
        throw new UnsupportedOperationException();
    }
    
    default int getInternalBiomeId(final BiomeType biome) {
        return Biome.BADLANDS.ordinal();
    }
    
    default Iterable<NamespacedKey> getRegisteredBiomes() {
        return Arrays.stream(Biome.values()).map((Function<? super Biome, ?>)Keyed::getKey).collect((Collector<? super Object, ?, Iterable<NamespacedKey>>)Collectors.toList());
    }
    
    default RelighterFactory getRelighterFactory() {
        return new NMSRelighterFactory();
    }
    
    default Map<String, List<Property<?>>> getAllProperties() {
        return Collections.emptyMap();
    }
    
    default IBatchProcessor getTickingPostProcessor() {
        return null;
    }
}
