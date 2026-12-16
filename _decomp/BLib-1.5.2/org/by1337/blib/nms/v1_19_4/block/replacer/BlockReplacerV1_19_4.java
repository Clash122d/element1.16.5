// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.blib.nms.v1_19_4.block.replacer;

import org.bukkit.event.Event;
import org.bukkit.event.block.BlockPhysicsEvent;
import net.minecraft.world.level.GeneratorAccess;
import io.papermc.paper.util.MCUtil;
import net.minecraft.server.level.PlayerChunk;
import net.minecraft.world.level.chunk.Chunk;
import net.minecraft.world.level.block.state.IBlockData;
import net.minecraft.server.level.WorldServer;
import net.minecraft.core.BaseBlockPosition;
import net.minecraft.core.BlockPosition;
import net.minecraft.world.level.IBlockAccess;
import org.bukkit.craftbukkit.v1_19_R3.block.CraftBlockState;
import java.util.Objects;
import org.bukkit.craftbukkit.v1_19_R3.block.data.CraftBlockData;
import org.bukkit.craftbukkit.v1_19_R3.CraftWorld;
import org.bukkit.block.Block;
import org.bukkit.World;
import org.by1337.blib.block.replacer.ReplaceTask;
import org.bukkit.block.data.BlockData;
import org.by1337.blib.geom.Vec3i;
import org.by1337.blib.block.replacer.BlockReplacer;

public class BlockReplacerV1_19_4 implements BlockReplacer
{
    @Override
    public Block replace(final Vec3i pos0, final BlockData data, final ReplaceTask task, final World world, final int flag) {
        final WorldServer nmsWorld = ((CraftWorld)world).getHandle();
        final BlockPosition pos = this.toNMS(pos0);
        if (nmsWorld.u(pos)) {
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
        if (oldBlock.q() && oldBlock.b() != state.b()) {
            nmsWorld.n(pos);
        }
        final Chunk chunk = nmsWorld.l(pos);
        boolean captured = false;
        if (nmsWorld.captureBlockStates && !nmsWorld.capturedBlockStates.containsKey(pos)) {
            final CraftBlockState blockstate = (CraftBlockState)world.getBlockAt(pos.u(), pos.v(), pos.w()).getState();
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
        if ((flag & 0x80) == 0x0 && iblockdata2 != iblockdata1 && (iblockdata2.b((IBlockAccess)nmsWorld, pos) != iblockdata1.b((IBlockAccess)nmsWorld, pos) || iblockdata2.g() != iblockdata1.g() || iblockdata2.f() || iblockdata1.f())) {
            nmsWorld.ac().a("queueCheckLight");
            nmsWorld.k().a().a(pos);
            nmsWorld.ac().c();
        }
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
    
    public void notifyAndUpdatePhysics(final BlockPosition blockposition, final Chunk chunk, final IBlockData oldBlock, final IBlockData newBlock, final IBlockData actualBlock, final int i, final int j, final net.minecraft.world.level.World level) {
        if (actualBlock == newBlock) {
            if (oldBlock != actualBlock) {
                level.b(blockposition, oldBlock, actualBlock);
            }
            if ((i & 0x2) != 0x0 && (!level.B || (i & 0x4) == 0x0) && (level.B || chunk == null || chunk.B().a(PlayerChunk.State.c))) {
                ((WorldServer)level).k().a(blockposition);
            }
            else if ((i & 0x2) != 0x0 && (!level.B || (i & 0x4) == 0x0) && (level.B || chunk == null || ((WorldServer)level).k().a.playerChunkManager.broadcastMap.getObjectsInRange(MCUtil.getCoordinateKey(blockposition)) != null)) {
                ((WorldServer)level).k().a(blockposition);
            }
            if ((i & 0x1) != 0x0) {
                level.b(blockposition, oldBlock.b());
                if (!level.B && newBlock.k()) {
                    level.c(blockposition, newBlock.b());
                }
            }
            if ((i & 0x10) == 0x0 && j > 0) {
                final int k = i & 0xFFFFFFFE;
                oldBlock.b((GeneratorAccess)level, blockposition, k, j - 1);
                final CraftWorld world = ((WorldServer)level).getWorld();
                if (((WorldServer)level).hasPhysicsEvent) {
                    final BlockPhysicsEvent event = new BlockPhysicsEvent(world.getBlockAt(blockposition.u(), blockposition.v(), blockposition.w()), (BlockData)CraftBlockData.fromData(newBlock));
                    level.getCraftServer().getPluginManager().callEvent((Event)event);
                    if (event.isCancelled()) {
                        return;
                    }
                }
                newBlock.a((GeneratorAccess)level, blockposition, k, j - 1);
                newBlock.b((GeneratorAccess)level, blockposition, k, j - 1);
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
