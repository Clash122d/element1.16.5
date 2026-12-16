// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.bukkit.adapter.ext.fawe;

import org.bukkit.craftbukkit.v1_17_R1.CraftWorld;
import org.bukkit.event.Event;
import org.bukkit.block.data.BlockData;
import org.bukkit.event.block.BlockPhysicsEvent;
import net.minecraft.world.level.World;
import net.minecraft.server.level.PlayerChunk;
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
import net.minecraft.server.level.WorldServer;
import java.lang.ref.WeakReference;
import net.minecraft.core.BlockPosition;
import net.minecraft.world.level.block.state.IBlockData;
import net.minecraft.world.level.chunk.Chunk;
import com.sk89q.worldedit.internal.wna.WorldNativeAccess;

public class PaperweightWorldNativeAccess implements WorldNativeAccess<Chunk, IBlockData, BlockPosition>
{
    private static final int UPDATE = 1;
    private static final int NOTIFY = 2;
    private final PaperweightAdapter adapter;
    private final WeakReference<WorldServer> world;
    private SideEffectSet sideEffectSet;
    
    public PaperweightWorldNativeAccess(final PaperweightAdapter adapter, final WeakReference<WorldServer> world) {
        this.adapter = adapter;
        this.world = world;
    }
    
    private WorldServer getWorld() {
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
        return false;
    }
    
    @Override
    public void notifyBlockUpdate(final Chunk chunk, final BlockPosition position, final IBlockData oldState, final IBlockData newState) {
        if (chunk.getSections()[this.getWorld().getSectionIndex(position.getY())] != null) {
            this.getWorld().notify(position, oldState, newState, 3);
        }
    }
    
    @Override
    public boolean isChunkTicking(final Chunk chunk) {
        return chunk.getState().isAtLeast(PlayerChunk.State.c);
    }
    
    @Override
    public void markBlockChanged(final Chunk chunk, final BlockPosition position) {
        if (chunk.getSections()[this.getWorld().getSectionIndex(position.getY())] != null) {
            this.getWorld().getChunkProvider().flagDirty(position);
        }
    }
    
    @Override
    public void notifyNeighbors(final BlockPosition pos, final IBlockData oldState, final IBlockData newState) {
        final WorldServer world = this.getWorld();
        if (this.sideEffectSet.shouldApply(SideEffect.EVENTS)) {
            world.applyPhysics(pos, oldState.getBlock());
        }
        else {
            final Block block = oldState.getBlock();
            this.fireNeighborChanged(pos, world, block, pos.west());
            this.fireNeighborChanged(pos, world, block, pos.east());
            this.fireNeighborChanged(pos, world, block, pos.down());
            this.fireNeighborChanged(pos, world, block, pos.up());
            this.fireNeighborChanged(pos, world, block, pos.north());
            this.fireNeighborChanged(pos, world, block, pos.south());
        }
        if (newState.isComplexRedstone()) {
            world.updateAdjacentComparators(pos, newState.getBlock());
        }
    }
    
    private void fireNeighborChanged(final BlockPosition pos, final WorldServer world, final Block block, final BlockPosition neighborPos) {
        world.getType(neighborPos).doPhysics((World)world, neighborPos, block, pos, false);
    }
    
    @Override
    public void updateNeighbors(final BlockPosition pos, final IBlockData oldState, final IBlockData newState, final int recursionLimit) {
        final WorldServer world = this.getWorld();
        oldState.b((GeneratorAccess)world, pos, 2, recursionLimit);
        if (this.sideEffectSet.shouldApply(SideEffect.EVENTS)) {
            final CraftWorld craftWorld = world.getWorld();
            final BlockPhysicsEvent event = new BlockPhysicsEvent(craftWorld.getBlockAt(pos.getX(), pos.getY(), pos.getZ()), (BlockData)CraftBlockData.fromData(newState));
            world.getCraftServer().getPluginManager().callEvent((Event)event);
            if (event.isCancelled()) {
                return;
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
}
