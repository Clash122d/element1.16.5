// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.blib.nms.v1_20_2.block.replacer;

import org.bukkit.event.Event;
import org.bukkit.event.block.BlockPhysicsEvent;
import net.minecraft.world.level.GeneratorAccess;
import net.minecraft.server.level.FullChunkStatus;
import net.minecraft.world.level.chunk.Chunk;
import net.minecraft.world.level.block.state.IBlockData;
import net.minecraft.server.level.WorldServer;
import net.minecraft.core.BaseBlockPosition;
import net.minecraft.core.BlockPosition;
import org.bukkit.craftbukkit.v1_20_R2.block.CraftBlockState;
import java.util.Objects;
import org.bukkit.craftbukkit.v1_20_R2.block.data.CraftBlockData;
import org.bukkit.craftbukkit.v1_20_R2.CraftWorld;
import org.bukkit.block.Block;
import org.bukkit.World;
import org.by1337.blib.block.replacer.ReplaceTask;
import org.bukkit.block.data.BlockData;
import org.by1337.blib.geom.Vec3i;
import org.by1337.blib.block.replacer.BlockReplacer;

public class BlockReplacerV1_20_2 implements BlockReplacer
{
    @Override
    public Block replace(final Vec3i pos0, final BlockData data, final ReplaceTask task, final World world, final int flag) {
        final WorldServer nmsWorld = ((CraftWorld)world).getHandle();
        final BlockPosition pos = this.toNMS(pos0);
        if (nmsWorld.r(pos)) {
            return null;
        }
        if (nmsWorld.captureTreeGeneration) {
            return null;
        }
        final Block bukkitBlock = world.getBlockAt(pos0.getX(), pos0.getY(), pos0.getZ());
        final IBlockData oldBlock = nmsWorld.a_(pos);
        final IBlockData state = ((CraftBlockData)data).getState();
        if (Objects.equals(oldBlock, state)) {
            return bukkitBlock;
        }
        if (oldBlock.t() && state.b() != oldBlock.b()) {
            nmsWorld.n(pos);
        }
        final Chunk chunk = nmsWorld.l(pos);
        boolean captured = false;
        if (nmsWorld.captureBlockStates && !nmsWorld.capturedBlockStates.containsKey(pos)) {
            final CraftBlockState blockstate = (CraftBlockState)nmsWorld.getWorld().getBlockAt(pos.u(), pos.v(), pos.w()).getState();
            blockstate.setFlag(flag);
            nmsWorld.capturedBlockStates.put(pos.i(), blockstate);
            captured = true;
        }
        final IBlockData iblockdata1 = chunk.setBlockState(pos, state, (flag & 0x40) != 0x0, (flag & 0x400) == 0x0);
        nmsWorld.chunkPacketBlockController.onBlockChange((net.minecraft.world.level.World)nmsWorld, pos, state, iblockdata1, flag, task.getUpdateLimit());
        if (iblockdata1 == null) {
            if (nmsWorld.captureBlockStates && captured) {
                nmsWorld.capturedBlockStates.remove(pos);
            }
            return null;
        }
        final IBlockData iblockdata2 = nmsWorld.a_(pos);
        if (!nmsWorld.captureBlockStates) {
            try {
                this.notifyAndUpdatePhysics(pos, chunk, iblockdata1, state, iblockdata2, flag, task.getUpdateLimit(), (net.minecraft.world.level.World)nmsWorld);
            }
            catch (final StackOverflowError var11) {
                net.minecraft.world.level.World.lastPhysicsProblem = new BlockPosition((BaseBlockPosition)pos);
            }
        }
        return bukkitBlock;
    }
    
    public void notifyAndUpdatePhysics(final BlockPosition blockposition, final Chunk chunk, final IBlockData oldBlock, final IBlockData newBlock, final IBlockData actualBlock, final int flags, final int updateLimit, final net.minecraft.world.level.World level) {
        if (actualBlock == newBlock) {
            if (oldBlock != actualBlock) {
                level.b(blockposition, oldBlock, actualBlock);
            }
            if ((flags & 0x2) != 0x0 && (!level.B || (flags & 0x4) == 0x0) && (level.B || chunk == null || chunk.D().a(FullChunkStatus.b))) {
                ((WorldServer)level).k().a(blockposition);
            }
            if ((flags & 0x1) != 0x0) {
                level.b(blockposition, oldBlock.b());
                if (!level.B && newBlock.n()) {
                    level.c(blockposition, newBlock.b());
                }
            }
            if ((flags & 0x10) == 0x0 && updateLimit > 0) {
                final int k = flags & 0xFFFFFFFE;
                oldBlock.b((GeneratorAccess)level, blockposition, k, updateLimit - 1);
                final CraftWorld world = level.getWorld();
                boolean cancelledUpdates = false;
                if (((WorldServer)level).hasPhysicsEvent) {
                    final BlockPhysicsEvent event = new BlockPhysicsEvent(world.getBlockAt(blockposition.u(), blockposition.v(), blockposition.w()), (BlockData)CraftBlockData.fromData(newBlock));
                    level.getCraftServer().getPluginManager().callEvent((Event)event);
                    cancelledUpdates = event.isCancelled();
                }
                if (!cancelledUpdates) {
                    newBlock.a((GeneratorAccess)level, blockposition, k, updateLimit - 1);
                    newBlock.b((GeneratorAccess)level, blockposition, k, updateLimit - 1);
                }
            }
            if (!level.preventPoiUpdated) {
                level.a(blockposition, oldBlock, actualBlock);
            }
        }
    }
    
    private BlockPosition toNMS(final Vec3i pos) {
        return new BlockPosition(pos.getX(), pos.getY(), pos.getZ());
    }
}
