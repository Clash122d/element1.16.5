// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.blib.nms.v1_16_5.block.replacer;

import org.bukkit.event.Event;
import org.bukkit.event.block.BlockPhysicsEvent;
import net.minecraft.server.v1_16_R3.GeneratorAccess;
import net.minecraft.server.v1_16_R3.MCUtil;
import net.minecraft.server.v1_16_R3.PlayerChunk;
import net.minecraft.server.v1_16_R3.Chunk;
import net.minecraft.server.v1_16_R3.IBlockData;
import net.minecraft.server.v1_16_R3.WorldServer;
import net.minecraft.server.v1_16_R3.BaseBlockPosition;
import net.minecraft.server.v1_16_R3.BlockPosition;
import net.minecraft.server.v1_16_R3.IBlockAccess;
import org.bukkit.craftbukkit.v1_16_R3.block.CraftBlockState;
import net.minecraft.server.v1_16_R3.BlockTileEntity;
import java.util.Objects;
import org.bukkit.craftbukkit.v1_16_R3.block.data.CraftBlockData;
import org.bukkit.craftbukkit.v1_16_R3.CraftWorld;
import org.bukkit.block.Block;
import org.bukkit.World;
import org.by1337.blib.block.replacer.ReplaceTask;
import org.bukkit.block.data.BlockData;
import org.by1337.blib.geom.Vec3i;
import org.by1337.blib.block.replacer.BlockReplacer;

public class BlockReplacerV165 implements BlockReplacer
{
    @Override
    public Block replace(final Vec3i pos, final BlockData data, final ReplaceTask task, final World world, final int flag) {
        final WorldServer nmsWorld = ((CraftWorld)world).getHandle();
        final BlockPosition blockPos = this.toNMS(pos);
        if (net.minecraft.server.v1_16_R3.World.isOutsideWorld(blockPos)) {
            return null;
        }
        final Block bukkitBlock = world.getBlockAt(pos.getX(), pos.getY(), pos.getZ());
        final IBlockData oldBlock = nmsWorld.getType(blockPos);
        final IBlockData blockData = ((CraftBlockData)data).getState();
        if (Objects.equals(oldBlock, blockData)) {
            return bukkitBlock;
        }
        if (!blockData.isAir() && blockData.getBlock() instanceof BlockTileEntity && blockData.getBlock() != oldBlock.getBlock()) {
            nmsWorld.removeTileEntity(blockPos);
        }
        if (nmsWorld.captureTreeGeneration) {
            return bukkitBlock;
        }
        final Chunk chunk = nmsWorld.getChunkAtWorldCoords(blockPos);
        boolean captured = false;
        if (nmsWorld.captureBlockStates && !nmsWorld.capturedBlockStates.containsKey(blockPos)) {
            final CraftBlockState blockstate = (CraftBlockState)nmsWorld.getWorld().getBlockAt(blockPos.getX(), blockPos.getY(), blockPos.getZ()).getState();
            blockstate.setFlag(flag);
            nmsWorld.capturedBlockStates.put(blockPos.immutableCopy(), blockstate);
            captured = true;
        }
        final IBlockData newBlock = chunk.setType(blockPos, blockData, (flag & 0x40) != 0x0, (flag & 0x400) == 0x0);
        nmsWorld.chunkPacketBlockController.onBlockChange((net.minecraft.server.v1_16_R3.World)nmsWorld, blockPos, blockData, newBlock, flag);
        if (newBlock == null) {
            if (nmsWorld.captureBlockStates && captured) {
                nmsWorld.capturedBlockStates.remove(blockPos);
            }
            return null;
        }
        final IBlockData iblockdata2 = nmsWorld.getType(blockPos);
        if ((flag & 0x80) == 0x0 && iblockdata2 != newBlock && (iblockdata2.b((IBlockAccess)nmsWorld, blockPos) != newBlock.b((IBlockAccess)nmsWorld, blockPos) || iblockdata2.f() != newBlock.f() || iblockdata2.e() || newBlock.e())) {
            nmsWorld.getChunkProvider().getLightEngine().a(blockPos);
        }
        if (!nmsWorld.captureBlockStates) {
            try {
                this.notifyAndUpdatePhysics(blockPos, chunk, newBlock, blockData, iblockdata2, flag, task.getUpdateLimit(), (net.minecraft.server.v1_16_R3.World)nmsWorld);
            }
            catch (final StackOverflowError var11) {
                net.minecraft.server.v1_16_R3.World.lastPhysicsProblem = new BlockPosition((BaseBlockPosition)blockPos);
            }
        }
        return bukkitBlock;
    }
    
    public void notifyAndUpdatePhysics(final BlockPosition blockposition, final Chunk chunk, final IBlockData oldBlock, final IBlockData newBlock, final IBlockData actualBlock, final int flags, final int limit, final net.minecraft.server.v1_16_R3.World level) {
        if (actualBlock == newBlock) {
            if (oldBlock != actualBlock) {
                level.b(blockposition, oldBlock, actualBlock);
            }
            if ((flags & 0x2) != 0x0 && (!level.isClientSide || (flags & 0x4) == 0x0) && (level.isClientSide || chunk == null || (chunk.getState() != null && chunk.getState().isAtLeast(PlayerChunk.State.TICKING)))) {
                ((WorldServer)level).getChunkProvider().flagDirty(blockposition);
            }
            else if ((flags & 0x2) != 0x0 && (!level.isClientSide || (flags & 0x4) == 0x0) && (level.isClientSide || chunk == null || ((WorldServer)level).getChunkProvider().playerChunkMap.playerViewDistanceBroadcastMap.getObjectsInRange(MCUtil.getCoordinateKey(blockposition)) != null)) {
                ((WorldServer)level).getChunkProvider().flagDirty(blockposition);
            }
            if ((flags & 0x1) != 0x0) {
                level.update(blockposition, oldBlock.getBlock());
                if (!level.isClientSide && newBlock.isComplexRedstone()) {
                    level.updateAdjacentComparators(blockposition, newBlock.getBlock());
                }
            }
            if ((flags & 0x10) == 0x0 && limit > 0) {
                final int k = flags & 0xFFFFFFFE;
                oldBlock.b((GeneratorAccess)level, blockposition, k, limit - 1);
                final CraftWorld world = level.getWorld();
                if (world != null && ((WorldServer)level).hasPhysicsEvent) {
                    final BlockPhysicsEvent event = new BlockPhysicsEvent(world.getBlockAt(blockposition.getX(), blockposition.getY(), blockposition.getZ()), (BlockData)CraftBlockData.fromData(newBlock));
                    level.getServer().getPluginManager().callEvent((Event)event);
                    if (event.isCancelled()) {
                        return;
                    }
                }
                newBlock.a((GeneratorAccess)level, blockposition, k, limit - 1);
                newBlock.b((GeneratorAccess)level, blockposition, k, limit - 1);
            }
            level.a(blockposition, oldBlock, actualBlock);
        }
    }
    
    private BlockPosition toNMS(final Vec3i pos) {
        return new BlockPosition(pos.getX(), pos.getY(), pos.getZ());
    }
}
