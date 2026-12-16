// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.blib.block.replacer;

import org.bukkit.Location;
import java.util.Iterator;
import org.by1337.blib.block.replacer.type.impl.WeBlockStateBlock;
import com.sk89q.worldedit.world.block.BlockState;
import org.by1337.blib.block.replacer.type.impl.BlockDataBlock;
import org.bukkit.block.data.BlockData;
import org.by1337.blib.block.replacer.type.impl.MaterialBlock;
import org.bukkit.Material;
import org.by1337.blib.geom.IntAABB;
import org.jetbrains.annotations.Nullable;
import org.by1337.blib.BLib;
import org.bukkit.World;
import java.util.function.Consumer;
import org.bukkit.block.Block;
import java.util.function.Predicate;
import org.by1337.blib.block.replacer.type.ReplaceBlock;
import org.by1337.blib.geom.Vec3i;
import org.by1337.blib.util.Pair;
import org.by1337.blib.util.collection.LockableList;

public class BlockReplaceStream implements ReplaceTask
{
    private LockableList<Pair<Vec3i, ReplaceBlock>> blockList;
    private boolean cancel;
    private int flag;
    private int maxReplacesInTick;
    private int updateLimit;
    private Predicate<Block> filter;
    private Consumer<Block> blockPreReplaceCallBack;
    private Consumer<Block> blockPostReplaceCallBack;
    
    public BlockReplaceStream() {
        this.blockList = LockableList.createThreadSaveList();
        this.flag = 3;
        this.maxReplacesInTick = -1;
        this.updateLimit = 512;
    }
    
    public void start(final World world) {
        this.start(world, this.flag);
    }
    
    public void start(final World world, final int flags) {
        this.start(world, flags, this.updateLimit);
    }
    
    public void start(final World world, final int flags, final int updateLimit) {
        this.start(world, flags, updateLimit, BLib.getApi().getPooledBlockReplacer());
    }
    
    public void start(final World world, final int flags, final int updateLimit, final PooledBlockReplacer pooledBlockReplacer) {
        this.flag = flags;
        this.updateLimit = updateLimit;
        pooledBlockReplacer.startTask(this, world);
    }
    
    @Nullable
    @Override
    public Pair<Vec3i, ReplaceBlock> next() {
        if (this.blockList.isEmpty()) {
            return null;
        }
        this.blockList.lock();
        try {
            final Pair<Vec3i, ReplaceBlock> pair = this.blockList.get(0);
            this.blockList.remove(pair);
            return pair;
        }
        finally {
            this.blockList.unlock();
        }
    }
    
    @Nullable
    @Override
    public Predicate<Block> getFilter() {
        return this.filter;
    }
    
    @Nullable
    @Override
    public Consumer<Block> getBlockPreReplaceCallBack() {
        return this.blockPreReplaceCallBack;
    }
    
    @Override
    public int getMaxReplacesInTick() {
        return this.maxReplacesInTick;
    }
    
    @Override
    public boolean isEnd() {
        return this.cancel && this.blockList.isEmpty();
    }
    
    @Override
    public int getFlag() {
        return this.flag;
    }
    
    @Override
    public int getUpdateLimit() {
        return this.updateLimit;
    }
    
    public boolean isCancel() {
        return this.cancel;
    }
    
    public void setCancel(final boolean cancel) {
        this.cancel = cancel;
    }
    
    public void setFlag(final int flag) {
        this.flag = flag;
    }
    
    public void setMaxReplacesInTick(final int maxReplacesInTick) {
        this.maxReplacesInTick = maxReplacesInTick;
    }
    
    public void setUpdateLimit(final int updateLimit) {
        this.updateLimit = updateLimit;
    }
    
    public void setFilter(final Predicate<Block> filter) {
        this.filter = filter;
    }
    
    public void setBlockBreakCallBack(final Consumer<Block> blockBreakCallBack) {
        this.setBlockPreReplaceCallBack(blockBreakCallBack);
    }
    
    @Nullable
    @Override
    public Consumer<Block> getBlockPostReplaceCallBack() {
        return this.blockPostReplaceCallBack;
    }
    
    @Override
    public void setBlockPostReplaceCallBack(final Consumer<Block> blockPreReplaceCallBack) {
        this.blockPostReplaceCallBack = blockPreReplaceCallBack;
    }
    
    @Override
    public void setBlockPreReplaceCallBack(final Consumer<Block> blockPreReplaceCallBack) {
        this.blockPreReplaceCallBack = blockPreReplaceCallBack;
    }
    
    public BlockReplaceStream addToRemove(final IntAABB aabb) {
        return this.addToReplace(aabb, Material.AIR);
    }
    
    public BlockReplaceStream addToReplace(final IntAABB aabb, final Material to) {
        return this.addToReplace(aabb, new MaterialBlock(to));
    }
    
    public BlockReplaceStream addToReplace(final IntAABB aabb, final BlockData to) {
        return this.addToReplace(aabb, new BlockDataBlock(to));
    }
    
    public BlockReplaceStream addToReplace(final IntAABB aabb, final BlockState to) {
        return this.addToReplace(aabb, new WeBlockStateBlock(to));
    }
    
    public BlockReplaceStream addToReplace(final IntAABB aabb, final ReplaceBlock replaceBlock) {
        for (final Vec3i vec3i : aabb.getAllPointsInAABB()) {
            this.blockList.add(Pair.of(vec3i, replaceBlock));
        }
        return this;
    }
    
    public BlockReplaceStream addToReplace(final Vec3i pos, final BlockState to) {
        this.blockList.add((Pair<Vec3i, ReplaceBlock>)Pair.of(pos, new WeBlockStateBlock(to)));
        return this;
    }
    
    public BlockReplaceStream addToReplace(final Location pos, final BlockState to) {
        this.blockList.add((Pair<Vec3i, ReplaceBlock>)Pair.of(new Vec3i(pos.getBlockX(), pos.getBlockY(), pos.getBlockZ()), new WeBlockStateBlock(to)));
        return this;
    }
    
    public BlockReplaceStream addToReplace(final Vec3i pos, final ReplaceBlock to) {
        this.blockList.add(Pair.of(pos, to));
        return this;
    }
    
    public BlockReplaceStream addToReplace(final Location pos, final ReplaceBlock to) {
        this.blockList.add(Pair.of(new Vec3i(pos.getBlockX(), pos.getBlockY(), pos.getBlockZ()), to));
        return this;
    }
    
    public BlockReplaceStream addToReplace(final Vec3i pos, final WeBlockStateBlock to) {
        this.blockList.add((Pair<Vec3i, ReplaceBlock>)Pair.of(pos, to));
        return this;
    }
    
    public BlockReplaceStream addToReplace(final Location pos, final WeBlockStateBlock to) {
        this.blockList.add((Pair<Vec3i, ReplaceBlock>)Pair.of(new Vec3i(pos.getBlockX(), pos.getBlockY(), pos.getBlockZ()), to));
        return this;
    }
    
    public BlockReplaceStream addToReplace(final Vec3i pos, final BlockData to) {
        this.blockList.add((Pair<Vec3i, ReplaceBlock>)Pair.of(pos, new BlockDataBlock(to)));
        return this;
    }
    
    public BlockReplaceStream addToReplace(final Location pos, final BlockData to) {
        this.blockList.add((Pair<Vec3i, ReplaceBlock>)Pair.of(new Vec3i(pos.getBlockX(), pos.getBlockY(), pos.getBlockZ()), new BlockDataBlock(to)));
        return this;
    }
    
    public BlockReplaceStream addToReplace(final Vec3i pos, final BlockDataBlock to) {
        this.blockList.add((Pair<Vec3i, ReplaceBlock>)Pair.of(pos, to));
        return this;
    }
    
    public BlockReplaceStream addToReplace(final Location pos, final BlockDataBlock to) {
        this.blockList.add((Pair<Vec3i, ReplaceBlock>)Pair.of(new Vec3i(pos.getBlockX(), pos.getBlockY(), pos.getBlockZ()), to));
        return this;
    }
    
    public BlockReplaceStream addToRemove(final Vec3i pos) {
        this.blockList.add((Pair<Vec3i, ReplaceBlock>)Pair.of(pos, new MaterialBlock(Material.AIR)));
        return this;
    }
    
    public BlockReplaceStream addToRemove(final Location pos) {
        this.blockList.add((Pair<Vec3i, ReplaceBlock>)Pair.of(new Vec3i(pos.getBlockX(), pos.getBlockY(), pos.getBlockZ()), new MaterialBlock(Material.AIR)));
        return this;
    }
    
    public BlockReplaceStream addToReplace(final Vec3i pos, final Material to) {
        this.blockList.add((Pair<Vec3i, ReplaceBlock>)Pair.of(pos, new MaterialBlock(to)));
        return this;
    }
    
    public BlockReplaceStream addToReplace(final Location pos, final Material to) {
        this.blockList.add((Pair<Vec3i, ReplaceBlock>)Pair.of(new Vec3i(pos.getBlockX(), pos.getBlockY(), pos.getBlockZ()), new MaterialBlock(to)));
        return this;
    }
    
    public BlockReplaceStream addToReplace(final Vec3i pos, final MaterialBlock to) {
        this.blockList.add((Pair<Vec3i, ReplaceBlock>)Pair.of(pos, to));
        return this;
    }
    
    public BlockReplaceStream addToReplace(final Location pos, final MaterialBlock to) {
        this.blockList.add((Pair<Vec3i, ReplaceBlock>)Pair.of(new Vec3i(pos.getBlockX(), pos.getBlockY(), pos.getBlockZ()), to));
        return this;
    }
}
