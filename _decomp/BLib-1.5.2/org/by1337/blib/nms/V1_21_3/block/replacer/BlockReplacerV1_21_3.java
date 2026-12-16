// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.blib.nms.V1_21_3.block.replacer;

import org.bukkit.event.Event;
import org.bukkit.event.block.BlockPhysicsEvent;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.server.level.FullChunkStatus;
import net.minecraft.world.level.chunk.LevelChunk;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;
import org.bukkit.craftbukkit.block.CraftBlockState;
import java.util.Objects;
import org.bukkit.craftbukkit.block.data.CraftBlockData;
import org.bukkit.craftbukkit.CraftWorld;
import org.bukkit.block.Block;
import org.bukkit.World;
import org.by1337.blib.block.replacer.ReplaceTask;
import org.bukkit.block.data.BlockData;
import org.by1337.blib.geom.Vec3i;
import org.by1337.blib.block.replacer.BlockReplacer;

public class BlockReplacerV1_21_3 implements BlockReplacer
{
    @Override
    public Block replace(final Vec3i pos0, final BlockData data, final ReplaceTask task, final World world, final int flag) {
        final ServerLevel nmsWorld = ((CraftWorld)world).getHandle();
        final BlockPos pos = this.toNMS(pos0);
        if (nmsWorld.isOutsideBuildHeight(pos)) {
            return null;
        }
        if (nmsWorld.captureTreeGeneration) {
            return null;
        }
        final Block bukkitBlock = world.getBlockAt(pos0.getX(), pos0.getY(), pos0.getZ());
        final BlockState oldBlock = nmsWorld.getBlockState(pos);
        final BlockState state = ((CraftBlockData)data).getState();
        if (Objects.equals(oldBlock, state)) {
            return bukkitBlock;
        }
        final LevelChunk chunk = nmsWorld.getChunkAt(pos);
        boolean captured = false;
        if (nmsWorld.captureBlockStates && !nmsWorld.capturedBlockStates.containsKey(pos)) {
            final CraftBlockState blockstate = (CraftBlockState)nmsWorld.getWorld().getBlockAt(pos.getX(), pos.getY(), pos.getZ()).getState();
            blockstate.setFlag(flag);
            nmsWorld.capturedBlockStates.put(pos.immutable(), blockstate);
            captured = true;
        }
        final BlockState iblockdata1 = chunk.setBlockState(pos, state, (flag & 0x40) != 0x0, (flag & 0x400) == 0x0);
        nmsWorld.chunkPacketBlockController.onBlockChange((Level)nmsWorld, pos, state, iblockdata1, flag, task.getUpdateLimit());
        if (iblockdata1 == null) {
            if (nmsWorld.captureBlockStates && captured) {
                nmsWorld.capturedBlockStates.remove(pos);
            }
            return null;
        }
        final BlockState iblockdata2 = nmsWorld.getBlockState(pos);
        if (!nmsWorld.captureBlockStates) {
            try {
                this.notifyAndUpdatePhysics(pos, chunk, iblockdata1, state, iblockdata2, flag, task.getUpdateLimit(), (Level)nmsWorld);
            }
            catch (final StackOverflowError var11) {
                Level.lastPhysicsProblem = new BlockPos((net.minecraft.core.Vec3i)pos);
            }
        }
        return bukkitBlock;
    }
    
    public void notifyAndUpdatePhysics(final BlockPos blockposition, final LevelChunk chunk, final BlockState oldBlock, final BlockState newBlock, final BlockState actualBlock, final int flags, final int updateLimit, final Level level) {
        if (actualBlock == newBlock) {
            if (oldBlock != actualBlock) {
                level.setBlocksDirty(blockposition, oldBlock, actualBlock);
            }
            if ((flags & 0x2) != 0x0 && (!level.isClientSide || (flags & 0x4) == 0x0) && (level.isClientSide || chunk == null || chunk.getFullStatus().isOrAfter(FullChunkStatus.FULL))) {
                ((ServerLevel)level).getChunkSource().blockChanged(blockposition);
            }
            if ((flags & 0x1) != 0x0) {
                level.blockUpdated(blockposition, oldBlock.getBlock());
                if (!level.isClientSide && newBlock.hasAnalogOutputSignal()) {
                    level.updateNeighbourForOutputSignal(blockposition, newBlock.getBlock());
                }
            }
            if ((flags & 0x10) == 0x0 && updateLimit > 0) {
                final int k = flags & 0xFFFFFFFE;
                oldBlock.updateIndirectNeighbourShapes((LevelAccessor)level, blockposition, k, updateLimit - 1);
                final CraftWorld world = level.getWorld();
                boolean cancelledUpdates = false;
                if (((ServerLevel)level).hasPhysicsEvent) {
                    final BlockPhysicsEvent event = new BlockPhysicsEvent(world.getBlockAt(blockposition.getX(), blockposition.getY(), blockposition.getZ()), (BlockData)CraftBlockData.fromData(newBlock));
                    level.getCraftServer().getPluginManager().callEvent((Event)event);
                    cancelledUpdates = event.isCancelled();
                }
                if (!cancelledUpdates) {
                    newBlock.updateNeighbourShapes((LevelAccessor)level, blockposition, k, updateLimit - 1);
                    newBlock.updateIndirectNeighbourShapes((LevelAccessor)level, blockposition, k, updateLimit - 1);
                }
            }
            if (!level.preventPoiUpdated) {
                level.onBlockStateChange(blockposition, oldBlock, actualBlock);
            }
        }
    }
    
    private BlockPos toNMS(final Vec3i pos) {
        return new BlockPos(pos.getX(), pos.getY(), pos.getZ());
    }
}
