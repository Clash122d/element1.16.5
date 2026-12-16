// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.bukkit.adapter.impl.fawe;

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

public class FAWEWorldNativeAccess_1_17_R1 implements WorldNativeAccess<Chunk, IBlockData, BlockPosition>
{
    private static final int UPDATE = 1;
    private static final int NOTIFY = 2;
    private static final EnumDirection[] NEIGHBOUR_ORDER;
    private final FAWE_Spigot_v1_17_R1 adapter;
    private final WeakReference<World> world;
    private final AtomicInteger lastTick;
    private final Set<CachedChange> cachedChanges;
    private final Set<IntPair> cachedChunksToSend;
    private SideEffectSet sideEffectSet;
    
    public FAWEWorldNativeAccess_1_17_R1(final FAWE_Spigot_v1_17_R1 adapter, final WeakReference<World> world) {
        this.cachedChanges = new HashSet<CachedChange>();
        this.cachedChunksToSend = new HashSet<IntPair>();
        this.adapter = adapter;
        this.world = world;
        this.lastTick = new AtomicInteger(MinecraftServer.currentTick);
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
        final int stateId = this.adapter.ordinalToIbdID(state.getOrdinalChar());
        return BlockStateIdAccess.isValidInternalId(stateId) ? Block.getByCombinedId(stateId) : ((CraftBlockData)BukkitAdapter.adapt(state)).getState();
    }
    
    @Override
    public IBlockData getBlockState(final Chunk chunk, final BlockPosition position) {
        return chunk.getType(position);
    }
    
    @Nullable
    @Override
    public synchronized IBlockData setBlockState(final Chunk chunk, final BlockPosition position, final IBlockData state) {
        final int currentTick = MinecraftServer.currentTick;
        if (Fawe.isMainThread()) {
            return chunk.setType(position, state, this.sideEffectSet != null && this.sideEffectSet.shouldApply(SideEffect.UPDATE));
        }
        this.cachedChanges.add(new CachedChange(chunk, position, state));
        this.cachedChunksToSend.add(new IntPair(chunk.bukkitChunk.getX(), chunk.bukkitChunk.getZ()));
        final boolean nextTick = this.lastTick.get() > currentTick;
        if (nextTick || this.cachedChanges.size() >= 1024) {
            if (nextTick) {
                this.lastTick.set(currentTick);
            }
            this.flushAsync(nextTick);
        }
        return state;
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
        final NBTBase nativeTag = this.adapter.fromNativeBinary(tag);
        tileEntity.load((NBTTagCompound)nativeTag);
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
        return chunk.getState().isAtLeast(PlayerChunk.State.d);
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
            for (final EnumDirection direction : FAWEWorldNativeAccess_1_17_R1.NEIGHBOUR_ORDER) {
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
        newState.a(world, pos, 2, recursionLimit);
        newState.b((GeneratorAccess)world, pos, 2, recursionLimit);
    }
    
    @Override
    public void onBlockStateChange(final BlockPosition pos, final IBlockData oldState, final IBlockData newState) {
        this.getWorld().a(pos, oldState, newState);
    }
    
    private synchronized void flushAsync(final boolean sendChunks) {
        final Set<CachedChange> changes = Collections.unmodifiableSet((Set<? extends CachedChange>)new HashSet<CachedChange>(this.cachedChanges));
        this.cachedChanges.clear();
        Set<IntPair> toSend;
        if (sendChunks) {
            toSend = Collections.unmodifiableSet((Set<? extends IntPair>)new HashSet<IntPair>(this.cachedChunksToSend));
            this.cachedChunksToSend.clear();
        }
        else {
            toSend = Collections.emptySet();
        }
        final RunnableVal<Object> r = new RunnableVal<Object>() {
            @Override
            public void run(final Object value) {
                changes.forEach(cc -> cc.chunk.setType(cc.position, cc.blockData, FAWEWorldNativeAccess_1_17_R1.this.sideEffectSet != null && FAWEWorldNativeAccess_1_17_R1.this.sideEffectSet.shouldApply(SideEffect.UPDATE)));
                if (!sendChunks) {
                    return;
                }
                for (final IntPair chunk : toSend) {
                    BukkitAdapter_1_17.sendChunk(FAWEWorldNativeAccess_1_17_R1.this.getWorld().getWorld().getHandle(), chunk.x(), chunk.z(), false);
                }
            }
        };
        TaskManager.taskManager().async(() -> TaskManager.taskManager().sync((RunnableVal<Object>)r));
    }
    
    @Override
    public synchronized void flush() {
        final RunnableVal<Object> r = new RunnableVal<Object>() {
            @Override
            public void run(final Object value) {
                FAWEWorldNativeAccess_1_17_R1.this.cachedChanges.forEach(cc -> cc.chunk.setType(cc.position, cc.blockData, FAWEWorldNativeAccess_1_17_R1.this.sideEffectSet != null && FAWEWorldNativeAccess_1_17_R1.this.sideEffectSet.shouldApply(SideEffect.UPDATE)));
                for (final IntPair chunk : FAWEWorldNativeAccess_1_17_R1.this.cachedChunksToSend) {
                    BukkitAdapter_1_17.sendChunk(FAWEWorldNativeAccess_1_17_R1.this.getWorld().getWorld().getHandle(), chunk.x(), chunk.z(), false);
                }
            }
        };
        if (Fawe.isMainThread()) {
            r.run();
        }
        else {
            TaskManager.taskManager().sync(r);
        }
        this.cachedChanges.clear();
        this.cachedChunksToSend.clear();
    }
    
    static {
        NEIGHBOUR_ORDER = new EnumDirection[] { EnumDirection.f, EnumDirection.e, EnumDirection.a, EnumDirection.b, EnumDirection.c, EnumDirection.d };
    }
    
    record CachedChange(Chunk chunk, BlockPosition position, IBlockData blockData) {}
}
