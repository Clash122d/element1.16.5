// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.blib.core.command;

import java.util.function.Function;
import org.by1337.blib.block.replacer.type.impl.MaterialBlock;
import org.by1337.blib.block.replacer.BlockReplaceTask;
import java.util.Iterator;
import org.by1337.blib.block.replacer.type.impl.BlockDataBlock;
import org.by1337.blib.geom.Vec3i;
import org.by1337.blib.block.replacer.type.ReplaceBlock;
import org.bukkit.World;
import org.by1337.blib.geom.IntAABB;

public class BlockSetAABB
{
    private final IntAABB aabb;
    private final World world;
    private final ReplaceBlock[] blocks;
    
    public BlockSetAABB(final IntAABB aabb, final World world) {
        this.aabb = aabb;
        this.world = world;
        final int volume = aabb.getBlockCount();
        this.blocks = new ReplaceBlock[volume];
        for (final Vec3i vec3i : aabb.getAllPointsInAABB()) {
            final int index = this.toIndex(vec3i);
            this.blocks[index] = new BlockDataBlock(world.getBlockAt(vec3i.getX(), vec3i.getY(), vec3i.getZ()).getBlockData());
        }
    }
    
    public BlockReplaceTask createApplyTask() {
        final BlockReplaceTask task = new BlockReplaceTask();
        for (int i = 0; i < this.blocks.length; ++i) {
            final ReplaceBlock replaceBlock = this.blocks[i];
            task.addToReplace(this.toVec3i(i), replaceBlock);
        }
        return task;
    }
    
    private int toIndex(final Vec3i vec3i) {
        final int x = vec3i.getX() - this.aabb.getMinX();
        final int y = vec3i.getY() - this.aabb.getMinY();
        final int z = vec3i.getZ() - this.aabb.getMinZ();
        final int width = this.aabb.getMaxX() - this.aabb.getMinX() + 1;
        final int height = this.aabb.getMaxY() - this.aabb.getMinY() + 1;
        return x + y * width + z * width * height;
    }
    
    private Vec3i toVec3i(final int index) {
        final int width = this.aabb.getMaxX() - this.aabb.getMinX() + 1;
        final int height = this.aabb.getMaxY() - this.aabb.getMinY() + 1;
        final int x = index % width + this.aabb.getMinX();
        final int y = index / width % height + this.aabb.getMinY();
        final int z = index / (width * height) + this.aabb.getMinZ();
        return new Vec3i(x, y, z);
    }
    
    public ReplaceBlock getBlock(final Vec3i vec3i) {
        final int index = this.toIndex(vec3i);
        if (this.isIn(index)) {
            return this.blocks[index];
        }
        return MaterialBlock.AIR;
    }
    
    public void setBlock(final Vec3i vec3i, final ReplaceBlock block) {
        final int index = this.toIndex(vec3i);
        if (this.isIn(index)) {
            this.blocks[index] = block;
        }
    }
    
    public boolean isIn(final Vec3i vec3i) {
        return this.isIn(this.toIndex(vec3i));
    }
    
    public boolean isIn(final int index) {
        return index >= 0 && index < this.blocks.length;
    }
    
    public void replaceBlocks(final Function<ReplaceBlock, ReplaceBlock> function) {
        for (int i = 0; i < this.blocks.length; ++i) {
            this.blocks[i] = function.apply(this.blocks[i]);
        }
    }
}
