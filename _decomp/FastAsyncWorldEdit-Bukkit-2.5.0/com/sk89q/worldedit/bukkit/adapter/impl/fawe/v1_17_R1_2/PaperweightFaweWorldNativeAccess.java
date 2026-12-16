// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.bukkit.adapter.impl.fawe.v1_17_R1_2;

import com.fastasyncworldedit.core.util.TaskManager;
import java.util.Iterator;
import com.fastasyncworldedit.core.util.task.RunnableVal;
import java.util.Collections;
import java.util.Collection;
import org.bukkit.craftbukkit.v1_17_R1.CraftWorld;
import org.bukkit.event.Event;
import org.bukkit.block.data.BlockData;
import org.bukkit.event.block.BlockPhysicsEvent;
import net.minecraft.server.level.ChunkProviderServer;
import net.minecraft.server.level.PlayerChunk;
import net.minecraft.world.level.block.entity.TileEntity;
import net.minecraft.nbt.NBTTagCompound;
import com.sk89q.worldedit.util.nbt.BinaryTag;
import net.minecraft.nbt.NBTBase;
import com.sk89q.worldedit.util.nbt.CompoundBinaryTag;
import net.minecraft.world.level.GeneratorAccess;
import javax.annotation.Nullable;
import com.sk89q.worldedit.util.SideEffect;
import com.fastasyncworldedit.core.Fawe;
import com.sk89q.worldedit.world.block.BlockStateHolder;
import com.sk89q.worldedit.bukkit.BukkitAdapter;
import org.bukkit.craftbukkit.v1_17_R1.block.data.CraftBlockData;
import net.minecraft.world.level.block.Block;
import com.sk89q.worldedit.internal.block.BlockStateIdAccess;
import com.sk89q.worldedit.world.block.BlockState;
import java.util.Objects;
import net.minecraft.server.MinecraftServer;
import java.util.HashSet;
import com.sk89q.worldedit.util.SideEffectSet;
import com.fastasyncworldedit.core.math.IntPair;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;
import net.minecraft.world.level.World;
import java.lang.ref.WeakReference;
import net.minecraft.core.EnumDirection;
import net.minecraft.core.BlockPosition;
import net.minecraft.world.level.block.state.IBlockData;
import net.minecraft.world.level.chunk.Chunk;
import com.sk89q.worldedit.internal.wna.WorldNativeAccess;

public class PaperweightFaweWorldNativeAccess implements WorldNativeAccess<Chunk, IBlockData, BlockPosition>
{
    private static final int UPDATE = 1;
    private static final int NOTIFY = 2;
    private static final EnumDirection[] NEIGHBOUR_ORDER;
    private final PaperweightFaweAdapter paperweightFaweAdapter;
    private final WeakReference<World> level;
    private final AtomicInteger lastTick;
    private final Set<CachedChange> cachedChanges;
    private final Set<IntPair> cachedChunksToSend;
    private SideEffectSet sideEffectSet;
    
    public PaperweightFaweWorldNativeAccess(final PaperweightFaweAdapter paperweightFaweAdapter, final WeakReference<World> level) {
        this.cachedChanges = new HashSet<CachedChange>();
        this.cachedChunksToSend = new HashSet<IntPair>();
        this.paperweightFaweAdapter = paperweightFaweAdapter;
        this.level = level;
        this.lastTick = new AtomicInteger(MinecraftServer.currentTick);
    }
    
    private World getLevel() {
        return Objects.requireNonNull(this.level.get(), "The reference to the world was lost");
    }
    
    @Override
    public void setCurrentSideEffectSet(final SideEffectSet sideEffectSet) {
        this.sideEffectSet = sideEffectSet;
    }
    
    @Override
    public Chunk getChunk(final int x, final int z) {
        return this.getLevel().getChunkAt(x, z);
    }
    
    @Override
    public IBlockData toNative(final BlockState blockState) {
        final int stateId = this.paperweightFaweAdapter.ordinalToIbdID(blockState.getOrdinalChar());
        return BlockStateIdAccess.isValidInternalId(stateId) ? Block.getByCombinedId(stateId) : ((CraftBlockData)BukkitAdapter.adapt(blockState)).getState();
    }
    
    @Override
    public IBlockData getBlockState(final Chunk levelChunk, final BlockPosition blockPos) {
        return levelChunk.getType(blockPos);
    }
    
    @Nullable
    @Override
    public synchronized IBlockData setBlockState(final Chunk levelChunk, final BlockPosition blockPos, final IBlockData blockState) {
        final int currentTick = MinecraftServer.currentTick;
        if (Fawe.isMainThread()) {
            return levelChunk.setType(blockPos, blockState, this.sideEffectSet != null && this.sideEffectSet.shouldApply(SideEffect.UPDATE));
        }
        this.cachedChanges.add(new CachedChange(levelChunk, blockPos, blockState));
        this.cachedChunksToSend.add(new IntPair(levelChunk.bukkitChunk.getX(), levelChunk.bukkitChunk.getZ()));
        final boolean nextTick = this.lastTick.get() > currentTick;
        if (nextTick || this.cachedChanges.size() >= 1024) {
            if (nextTick) {
                this.lastTick.set(currentTick);
            }
            this.flushAsync(nextTick);
        }
        return blockState;
    }
    
    @Override
    public IBlockData getValidBlockForPosition(final IBlockData blockState, final BlockPosition blockPos) {
        return Block.b(blockState, (GeneratorAccess)this.getLevel(), blockPos);
    }
    
    @Override
    public BlockPosition getPosition(final int x, final int y, final int z) {
        return new BlockPosition(x, y, z);
    }
    
    @Override
    public void updateLightingForBlock(final BlockPosition blockPos) {
        this.getLevel().getChunkProvider().getLightEngine().a(blockPos);
    }
    
    @Override
    public boolean updateTileEntity(final BlockPosition blockPos, final CompoundBinaryTag tag) {
        final TileEntity blockEntity = this.getLevel().getTileEntity(blockPos);
        if (blockEntity == null) {
            return false;
        }
        final NBTBase nativeTag = this.paperweightFaweAdapter.fromNativeBinary(tag);
        blockEntity.load((NBTTagCompound)nativeTag);
        return true;
    }
    
    @Override
    public void notifyBlockUpdate(final Chunk levelChunk, final BlockPosition blockPos, final IBlockData oldState, final IBlockData newState) {
        if (levelChunk.getSections()[this.level.get().getSectionIndex(blockPos.getY())] != null) {
            this.getLevel().notify(blockPos, oldState, newState, 3);
        }
    }
    
    @Override
    public boolean isChunkTicking(final Chunk levelChunk) {
        return levelChunk.getState().isAtLeast(PlayerChunk.State.c);
    }
    
    @Override
    public void markBlockChanged(final Chunk levelChunk, final BlockPosition blockPos) {
        if (levelChunk.getSections()[this.level.get().getSectionIndex(blockPos.getY())] != null) {
            ((ChunkProviderServer)this.getLevel().getChunkProvider()).flagDirty(blockPos);
        }
    }
    
    @Override
    public void notifyNeighbors(final BlockPosition blockPos, final IBlockData oldState, final IBlockData newState) {
        final World level = this.getLevel();
        if (this.sideEffectSet.shouldApply(SideEffect.EVENTS)) {
            level.update(blockPos, oldState.getBlock());
        }
        else {
            for (final EnumDirection direction : PaperweightFaweWorldNativeAccess.NEIGHBOUR_ORDER) {
                final BlockPosition shifted = blockPos.shift(direction);
                level.getType(shifted).doPhysics(level, shifted, oldState.getBlock(), blockPos, false);
            }
        }
        if (newState.isComplexRedstone()) {
            level.updateAdjacentComparators(blockPos, newState.getBlock());
        }
    }
    
    @Override
    public void updateNeighbors(final BlockPosition blockPos, final IBlockData oldState, final IBlockData newState, final int recursionLimit) {
        final World level = this.getLevel();
        oldState.b((GeneratorAccess)level, blockPos, 2, recursionLimit);
        if (this.sideEffectSet.shouldApply(SideEffect.EVENTS)) {
            final CraftWorld craftWorld = level.getWorld();
            if (craftWorld != null) {
                final BlockPhysicsEvent event = new BlockPhysicsEvent(craftWorld.getBlockAt(blockPos.getX(), blockPos.getY(), blockPos.getZ()), (BlockData)CraftBlockData.fromData(newState));
                level.getCraftServer().getPluginManager().callEvent((Event)event);
                if (event.isCancelled()) {
                    return;
                }
            }
        }
        newState.a(level, blockPos, 2, recursionLimit);
        newState.b((GeneratorAccess)level, blockPos, 2, recursionLimit);
    }
    
    @Override
    public void onBlockStateChange(final BlockPosition blockPos, final IBlockData oldState, final IBlockData newState) {
        this.getLevel().a(blockPos, oldState, newState);
    }
    
    private synchronized void flushAsync(final boolean sendChunks) {
        final Set<CachedChange> changes = Set.copyOf((Collection<? extends CachedChange>)this.cachedChanges);
        this.cachedChanges.clear();
        Set<IntPair> toSend;
        if (sendChunks) {
            toSend = Set.copyOf((Collection<? extends IntPair>)this.cachedChunksToSend);
            this.cachedChunksToSend.clear();
        }
        else {
            toSend = Collections.emptySet();
        }
        final RunnableVal<Object> runnableVal = new RunnableVal<Object>() {
            @Override
            public void run(final Object value) {
                changes.forEach(cc -> cc.levelChunk.setType(cc.blockPos, cc.blockState, PaperweightFaweWorldNativeAccess.this.sideEffectSet != null && PaperweightFaweWorldNativeAccess.this.sideEffectSet.shouldApply(SideEffect.UPDATE)));
                if (!sendChunks) {
                    return;
                }
                for (final IntPair chunk : toSend) {
                    PaperweightPlatformAdapter.sendChunk(PaperweightFaweWorldNativeAccess.this.getLevel().getWorld().getHandle(), chunk.x(), chunk.z(), false);
                }
            }
        };
        TaskManager.taskManager().async(() -> TaskManager.taskManager().sync((RunnableVal<Object>)runnableVal));
    }
    
    @Override
    public synchronized void flush() {
        final RunnableVal<Object> runnableVal = new RunnableVal<Object>() {
            @Override
            public void run(final Object value) {
                PaperweightFaweWorldNativeAccess.this.cachedChanges.forEach(cc -> cc.levelChunk.setType(cc.blockPos, cc.blockState, PaperweightFaweWorldNativeAccess.this.sideEffectSet != null && PaperweightFaweWorldNativeAccess.this.sideEffectSet.shouldApply(SideEffect.UPDATE)));
                for (final IntPair chunk : PaperweightFaweWorldNativeAccess.this.cachedChunksToSend) {
                    PaperweightPlatformAdapter.sendChunk(PaperweightFaweWorldNativeAccess.this.getLevel().getWorld().getHandle(), chunk.x(), chunk.z(), false);
                }
            }
        };
        if (Fawe.isMainThread()) {
            runnableVal.run();
        }
        else {
            TaskManager.taskManager().sync(runnableVal);
        }
        this.cachedChanges.clear();
        this.cachedChunksToSend.clear();
    }
    
    static {
        NEIGHBOUR_ORDER = new EnumDirection[] { EnumDirection.f, EnumDirection.e, EnumDirection.a, EnumDirection.b, EnumDirection.c, EnumDirection.d };
    }
    
    record CachedChange(Chunk levelChunk, BlockPosition blockPos, IBlockData blockState) {}
}
