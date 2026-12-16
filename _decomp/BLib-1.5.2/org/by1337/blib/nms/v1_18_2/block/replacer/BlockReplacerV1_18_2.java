// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.blib.nms.v1_18_2.block.replacer;

import org.bukkit.event.Event;
import org.bukkit.event.block.BlockPhysicsEvent;
import net.minecraft.world.level.GeneratorAccess;
import net.minecraft.server.level.PlayerChunk;
import net.minecraft.world.level.chunk.Chunk;
import net.minecraft.world.level.block.state.IBlockData;
import net.minecraft.server.level.WorldServer;
import net.minecraft.core.BaseBlockPosition;
import net.minecraft.core.BlockPosition;
import net.minecraft.world.level.IBlockAccess;
import org.bukkit.craftbukkit.v1_18_R2.block.CapturedBlockState;
import java.util.Objects;
import org.bukkit.craftbukkit.v1_18_R2.block.data.CraftBlockData;
import org.bukkit.craftbukkit.v1_18_R2.CraftWorld;
import org.bukkit.block.Block;
import org.bukkit.World;
import org.by1337.blib.block.replacer.ReplaceTask;
import org.bukkit.block.data.BlockData;
import org.by1337.blib.geom.Vec3i;
import org.by1337.blib.block.replacer.BlockReplacer;

public class BlockReplacerV1_18_2 implements BlockReplacer
{
    @Override
    public Block replace(final Vec3i pos0, final BlockData data, final ReplaceTask task, final World world, final int flag) {
        final WorldServer nmsWorld = ((CraftWorld)world).getHandle();
        final BlockPosition blockposition = this.toNMS(pos0);
        if (nmsWorld.u(blockposition)) {
            return null;
        }
        if (nmsWorld.captureTreeGeneration) {
            return null;
        }
        final Block bukkitBlock = world.getBlockAt(pos0.getX(), pos0.getY(), pos0.getZ());
        final IBlockData oldBlock = nmsWorld.a_(blockposition);
        final IBlockData iblockdata = ((CraftBlockData)data).getState();
        if (Objects.equals(oldBlock, iblockdata)) {
            return bukkitBlock;
        }
        if (oldBlock.n() && oldBlock.b() != iblockdata.b()) {
            nmsWorld.m(blockposition);
        }
        final Chunk chunk = nmsWorld.l(blockposition);
        final net.minecraft.world.level.block.Block block = iblockdata.b();
        boolean captured = false;
        if (nmsWorld.captureBlockStates && !nmsWorld.capturedBlockStates.containsKey(blockposition)) {
            final CapturedBlockState blockstate = CapturedBlockState.getBlockState((net.minecraft.world.level.World)nmsWorld, blockposition, flag);
            nmsWorld.capturedBlockStates.put(blockposition.h(), blockstate);
            captured = true;
        }
        final IBlockData iblockdata2 = chunk.setBlockState(blockposition, iblockdata, (flag & 0x40) != 0x0, (flag & 0x400) == 0x0);
        if (iblockdata2 == null) {
            if (nmsWorld.captureBlockStates && captured) {
                nmsWorld.capturedBlockStates.remove(blockposition);
            }
            return null;
        }
        final IBlockData iblockdata3 = nmsWorld.a_(blockposition);
        if ((flag & 0x80) == 0x0 && iblockdata3 != iblockdata2 && (iblockdata3.b((IBlockAccess)nmsWorld, blockposition) != iblockdata2.b((IBlockAccess)nmsWorld, blockposition) || iblockdata3.f() != iblockdata2.f() || iblockdata3.e() || iblockdata2.e())) {
            nmsWorld.ab().a("queueCheckLight");
            nmsWorld.k().a().a(blockposition);
            nmsWorld.ab().c();
        }
        if (!nmsWorld.captureBlockStates) {
            try {
                this.notifyAndUpdatePhysics(blockposition, chunk, iblockdata2, iblockdata, iblockdata3, flag, task.getUpdateLimit(), (net.minecraft.world.level.World)nmsWorld);
            }
            catch (final StackOverflowError var11) {
                net.minecraft.world.level.World.lastPhysicsProblem = new BlockPosition((BaseBlockPosition)blockposition);
            }
        }
        return bukkitBlock;
    }
    
    public void notifyAndUpdatePhysics(final BlockPosition blockposition, final Chunk chunk, final IBlockData oldBlock, final IBlockData newBlock, final IBlockData actualBlock, final int i, final int j, final net.minecraft.world.level.World level) {
        if (actualBlock == newBlock) {
            if (oldBlock != actualBlock) {
                level.b(blockposition, oldBlock, actualBlock);
            }
            if ((i & 0x2) != 0x0 && (!level.x || (i & 0x4) == 0x0) && (level.x || chunk == null || (chunk.B() != null && chunk.B().a(PlayerChunk.State.c)))) {
                ((WorldServer)level).k().a(blockposition);
            }
            if ((i & 0x1) != 0x0) {
                level.a(blockposition, oldBlock.b());
                if (!level.x && newBlock.j()) {
                    level.c(blockposition, newBlock.b());
                }
            }
            if ((i & 0x10) == 0x0 && j > 0) {
                final int k = i & 0xFFFFFFFE;
                oldBlock.b((GeneratorAccess)level, blockposition, k, j - 1);
                final CraftWorld world = level.getWorld();
                if (world != null) {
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
