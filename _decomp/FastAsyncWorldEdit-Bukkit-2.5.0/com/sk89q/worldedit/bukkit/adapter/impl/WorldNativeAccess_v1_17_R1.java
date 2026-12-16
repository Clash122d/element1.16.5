// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.bukkit.adapter.impl;

import org.bukkit.craftbukkit.v1_17_R1.CraftWorld;
import org.bukkit.event.Event;
import org.bukkit.block.data.BlockData;
import org.bukkit.event.block.BlockPhysicsEvent;
import net.minecraft.server.level.ChunkProviderServer;
import net.minecraft.server.level.PlayerChunk;
import net.minecraft.nbt.NBTBase;
import net.minecraft.world.level.block.entity.TileEntity;
import net.minecraft.nbt.NBTTagCompound;
import com.sk89q.worldedit.util.nbt.BinaryTag;
import com.sk89q.worldedit.util.nbt.CompoundBinaryTag;
import net.minecraft.world.level.GeneratorAccess;
import javax.annotation.Nullable;
import com.sk89q.worldedit.util.SideEffect;
import com.sk89q.worldedit.world.block.BlockStateHolder;
import com.sk89q.worldedit.bukkit.BukkitAdapter;
import org.bukkit.craftbukkit.v1_17_R1.block.data.CraftBlockData;
import net.minecraft.world.level.block.Block;
import com.sk89q.worldedit.internal.block.BlockStateIdAccess;
import com.sk89q.worldedit.world.block.BlockState;
import java.util.Objects;
import com.sk89q.worldedit.util.SideEffectSet;
import net.minecraft.world.level.World;
import java.lang.ref.WeakReference;
import net.minecraft.core.EnumDirection;
import net.minecraft.core.BlockPosition;
import net.minecraft.world.level.block.state.IBlockData;
import net.minecraft.world.level.chunk.Chunk;
import com.sk89q.worldedit.internal.wna.WorldNativeAccess;

public class WorldNativeAccess_v1_17_R1 implements WorldNativeAccess<Chunk, IBlockData, BlockPosition>
{
    private static final int UPDATE = 1;
    private static final int NOTIFY = 2;
    private static final EnumDirection[] NEIGHBOUR_ORDER;
    private final Spigot_v1_17_R1 adapter;
    private final WeakReference<World> world;
    private SideEffectSet sideEffectSet;
    
    public WorldNativeAccess_v1_17_R1(final Spigot_v1_17_R1 adapter, final WeakReference<World> world) {
        this.adapter = adapter;
        this.world = world;
    }
    
    private World getWorld() {
        return Objects.requireNonNull(this.world.get(), "The reference to the world was lost");
    }
    
    @Override
    public void setCurrentSideEffectSet(final SideEffectSet sideEffectSet) {
        this.sideEffectSet = sideEffectSet;
    }
    
    @Override
    public Chunk getChunk(final int x, final int z) {
        return this.getWorld().getChunkAt(x, z);
    }
    
    @Override
    public IBlockData toNative(final BlockState state) {
        final int stateId = BlockStateIdAccess.getBlockStateId(state);
        return BlockStateIdAccess.isValidInternalId(stateId) ? Block.getByCombinedId(stateId) : ((CraftBlockData)BukkitAdapter.adapt(state)).getState();
    }
    
    @Override
    public IBlockData getBlockState(final Chunk chunk, final BlockPosition position) {
        return chunk.getType(position);
    }
    
    @Nullable
    @Override
    public IBlockData setBlockState(final Chunk chunk, final BlockPosition position, final IBlockData state) {
        return chunk.setType(position, state, false, this.sideEffectSet.shouldApply(SideEffect.UPDATE));
    }
    
    @Override
    public IBlockData getValidBlockForPosition(final IBlockData block, final BlockPosition position) {
        return Block.b(block, (GeneratorAccess)this.getWorld(), position);
    }
    
    @Override
    public BlockPosition getPosition(final int x, final int y, final int z) {
        return new BlockPosition(x, y, z);
    }
    
    @Override
    public void updateLightingForBlock(final BlockPosition position) {
        this.getWorld().getChunkProvider().getLightEngine().a(position);
    }
    
    @Override
    public boolean updateTileEntity(final BlockPosition position, final CompoundBinaryTag tag) {
        final TileEntity tileEntity = this.getWorld().getTileEntity(position);
        if (tileEntity == null) {
            return false;
        }
        final NBTBase nativeTag = this.adapter.fromNativeBinary((BinaryTag)tag);
        Spigot_v1_17_R1.readTagIntoTileEntity((NBTTagCompound)nativeTag, tileEntity);
        return true;
    }
    
    @Override
    public void notifyBlockUpdate(final Chunk chunk, final BlockPosition position, final IBlockData oldState, final IBlockData newState) {
        if (chunk.getSections()[this.world.get().getSectionIndex(position.getY())] != null) {
            this.getWorld().notify(position, oldState, newState, 3);
        }
    }
    
    @Override
    public boolean isChunkTicking(final Chunk chunk) {
        return chunk.getState().isAtLeast(PlayerChunk.State.c);
    }
    
    @Override
    public void markBlockChanged(final Chunk chunk, final BlockPosition position) {
        if (chunk.getSections()[this.world.get().getSectionIndex(position.getY())] != null) {
            ((ChunkProviderServer)this.getWorld().getChunkProvider()).flagDirty(position);
        }
    }
    
    @Override
    public void notifyNeighbors(final BlockPosition pos, final IBlockData oldState, final IBlockData newState) {
        final World world = this.getWorld();
        if (this.sideEffectSet.shouldApply(SideEffect.EVENTS)) {
            world.update(pos, oldState.getBlock());
        }
        else {
            for (final EnumDirection direction : WorldNativeAccess_v1_17_R1.NEIGHBOUR_ORDER) {
                final BlockPosition shifted = pos.shift(direction);
                world.getType(shifted).doPhysics(world, shifted, oldState.getBlock(), pos, false);
            }
        }
        if (newState.isComplexRedstone()) {
            world.updateAdjacentComparators(pos, newState.getBlock());
        }
    }
    
    @Override
    public void updateNeighbors(final BlockPosition pos, final IBlockData oldState, final IBlockData newState, final int recursionLimit) {
        final World world = this.getWorld();
        oldState.b((GeneratorAccess)world, pos, 2, recursionLimit);
        if (this.sideEffectSet.shouldApply(SideEffect.EVENTS)) {
            final CraftWorld craftWorld = world.getWorld();
            if (craftWorld != null) {
                final BlockPhysicsEvent event = new BlockPhysicsEvent(craftWorld.getBlockAt(pos.getX(), pos.getY(), pos.getZ()), (BlockData)CraftBlockData.fromData(newState));
                world.getCraftServer().getPluginManager().callEvent((Event)event);
                if (event.isCancelled()) {
                    return;
                }
            }
        }
        newState.a((GeneratorAccess)world, pos, 2, recursionLimit);
        newState.b((GeneratorAccess)world, pos, 2, recursionLimit);
    }
    
    @Override
    public void onBlockStateChange(final BlockPosition pos, final IBlockData oldState, final IBlockData newState) {
        this.getWorld().a(pos, oldState, newState);
    }
    
    @Override
    public void flush() {
    }
    
    static {
        NEIGHBOUR_ORDER = new EnumDirection[] { EnumDirection.e, EnumDirection.f, EnumDirection.a, EnumDirection.b, EnumDirection.c, EnumDirection.d };
    }
}
