// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.blib.block.replacer;

import org.bukkit.Location;
import org.by1337.blib.block.replacer.type.impl.WeBlockStateBlock;
import com.sk89q.worldedit.world.block.BlockState;
import org.by1337.blib.block.replacer.type.impl.BlockDataBlock;
import org.bukkit.block.data.BlockData;
import org.by1337.blib.block.replacer.type.impl.MaterialBlock;
import org.bukkit.Material;
import org.by1337.blib.geom.IntAABB;
import org.jetbrains.annotations.Nullable;
import java.util.Collections;
import org.by1337.blib.BLib;
import org.bukkit.World;
import java.util.ArrayList;
import java.util.function.Consumer;
import org.bukkit.block.Block;
import java.util.function.Predicate;
import java.util.concurrent.CompletableFuture;
import java.util.Iterator;
import org.by1337.blib.block.replacer.type.ReplaceBlock;
import org.by1337.blib.geom.Vec3i;
import org.by1337.blib.util.Pair;
import java.util.List;

public class BlockReplaceTask implements ReplaceTask
{
    private List<Pair<Vec3i, ReplaceBlock>> blockList;
    private Iterator<Pair<Vec3i, ReplaceBlock>> iterator;
    private CompletableFuture<BlockReplaceTask> future;
    private Predicate<Block> filter;
    private Consumer<Block> blockPreReplaceCallBack;
    private Consumer<Block> blockPostReplaceCallBack;
    private int flag;
    private int maxReplacesInTick;
    private int updateLimit;
    private BlockReplacer defaultBlockReplacer;
    
    public BlockReplaceTask() {
        this.blockList = new ArrayList<Pair<Vec3i, ReplaceBlock>>();
        this.flag = 3;
        this.maxReplacesInTick = -1;
        this.updateLimit = 512;
    }
    
    public CompletableFuture<BlockReplaceTask> start(final World world) {
        return this.start(world, this.flag);
    }
    
    public CompletableFuture<BlockReplaceTask> start(final World world, final int flags) {
        return this.start(world, flags, this.updateLimit);
    }
    
    public CompletableFuture<BlockReplaceTask> start(final World world, final int flags, final int updateLimit) {
        return this.start(world, flags, updateLimit, BLib.getApi().getPooledBlockReplacer());
    }
    
    public CompletableFuture<BlockReplaceTask> start(final World world, final int flags, final int updateLimit, final PooledBlockReplacer pooledBlockReplacer) {
        this.flag = flags;
        this.updateLimit = updateLimit;
        this.iterator = this.blockList.iterator();
        this.blockList = Collections.unmodifiableList((List<? extends Pair<Vec3i, ReplaceBlock>>)this.blockList);
        this.future = new CompletableFuture<BlockReplaceTask>();
        pooledBlockReplacer.startTask(this, world);
        return this.future;
    }
    
    @Nullable
    @Override
    public Pair<Vec3i, ReplaceBlock> next() {
        if (this.iterator == null) {
            throw new IllegalStateException("Isn't started!");
        }
        if (!this.iterator.hasNext()) {
            return null;
        }
        return this.iterator.next();
    }
    
    @Override
    public boolean isEnd() {
        return !this.iterator.hasNext();
    }
    
    @Override
    public int getFlag() {
        return this.flag;
    }
    
    @Override
    public int getUpdateLimit() {
        return this.updateLimit;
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
    
    public void setFilter(final Predicate<Block> filter) {
        this.filter = filter;
    }
    
    public void setBlockBreakCallBack(final Consumer<Block> blockBreakCallBack) {
        this.setBlockPreReplaceCallBack(blockBreakCallBack);
    }
    
    @Override
    public void setBlockPreReplaceCallBack(final Consumer<Block> blockPreReplaceCallBack) {
        this.blockPreReplaceCallBack = blockPreReplaceCallBack;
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
    
    public void setFlag(final int flag) {
        this.flag = flag;
    }
    
    public void setMaxReplacesInTick(final int maxReplacesInTick) {
        this.maxReplacesInTick = maxReplacesInTick;
    }
    
    public void setUpdateLimit(final int updateLimit) {
        this.updateLimit = updateLimit;
    }
    
    public void setDefaultBlockReplacer(final BlockReplacer defaultBlockReplacer) {
        this.defaultBlockReplacer = defaultBlockReplacer;
    }
    
    @Nullable
    @Override
    public BlockReplacer getCustomBlockReplacer() {
        return this.defaultBlockReplacer;
    }
    
    public BlockReplaceTask addToRemove(final IntAABB aabb) {
        return this.addToReplace(aabb, Material.AIR);
    }
    
    public BlockReplaceTask addToReplace(final IntAABB aabb, final Material to) {
        return this.addToReplace(aabb, new MaterialBlock(to));
    }
    
    public BlockReplaceTask addToReplace(final IntAABB aabb, final BlockData to) {
        return this.addToReplace(aabb, new BlockDataBlock(to));
    }
    
    public BlockReplaceTask addToReplace(final IntAABB aabb, final BlockState to) {
        return this.addToReplace(aabb, new WeBlockStateBlock(to));
    }
    
    public BlockReplaceTask addToReplace(final IntAABB aabb, final ReplaceBlock replaceBlock) {
        for (final Vec3i vec3i : aabb.getAllPointsInAABB()) {
            this.blockList.add(Pair.of(vec3i, replaceBlock));
        }
        return this;
    }
    
    public BlockReplaceTask addToReplace(final Vec3i pos, final BlockState to) {
        this.blockList.add((Pair<Vec3i, ReplaceBlock>)Pair.of(pos, new WeBlockStateBlock(to)));
        return this;
    }
    
    public BlockReplaceTask addToReplace(final Location pos, final BlockState to) {
        this.blockList.add((Pair<Vec3i, ReplaceBlock>)Pair.of(new Vec3i(pos.getBlockX(), pos.getBlockY(), pos.getBlockZ()), new WeBlockStateBlock(to)));
        return this;
    }
    
    public BlockReplaceTask addToReplace(final Vec3i pos, final ReplaceBlock to) {
        this.blockList.add(Pair.of(pos, to));
        return this;
    }
    
    public BlockReplaceTask addToReplace(final Location pos, final ReplaceBlock to) {
        this.blockList.add(Pair.of(new Vec3i(pos.getBlockX(), pos.getBlockY(), pos.getBlockZ()), to));
        return this;
    }
    
    public BlockReplaceTask addToReplace(final Vec3i pos, final WeBlockStateBlock to) {
        this.blockList.add((Pair<Vec3i, ReplaceBlock>)Pair.of(pos, to));
        return this;
    }
    
    public BlockReplaceTask addToReplace(final Location pos, final WeBlockStateBlock to) {
        this.blockList.add((Pair<Vec3i, ReplaceBlock>)Pair.of(new Vec3i(pos.getBlockX(), pos.getBlockY(), pos.getBlockZ()), to));
        return this;
    }
    
    public BlockReplaceTask addToReplace(final Vec3i pos, final BlockData to) {
        this.blockList.add((Pair<Vec3i, ReplaceBlock>)Pair.of(pos, new BlockDataBlock(to)));
        return this;
    }
    
    public BlockReplaceTask addToReplace(final Location pos, final BlockData to) {
        this.blockList.add((Pair<Vec3i, ReplaceBlock>)Pair.of(new Vec3i(pos.getBlockX(), pos.getBlockY(), pos.getBlockZ()), new BlockDataBlock(to)));
        return this;
    }
    
    public BlockReplaceTask addToReplace(final Vec3i pos, final BlockDataBlock to) {
        this.blockList.add((Pair<Vec3i, ReplaceBlock>)Pair.of(pos, to));
        return this;
    }
    
    public BlockReplaceTask addToReplace(final Location pos, final BlockDataBlock to) {
        this.blockList.add((Pair<Vec3i, ReplaceBlock>)Pair.of(new Vec3i(pos.getBlockX(), pos.getBlockY(), pos.getBlockZ()), to));
        return this;
    }
    
    public BlockReplaceTask addToRemove(final Vec3i pos) {
        this.blockList.add((Pair<Vec3i, ReplaceBlock>)Pair.of(pos, new MaterialBlock(Material.AIR)));
        return this;
    }
    
    public BlockReplaceTask addToRemove(final Location pos) {
        this.blockList.add((Pair<Vec3i, ReplaceBlock>)Pair.of(new Vec3i(pos.getBlockX(), pos.getBlockY(), pos.getBlockZ()), new MaterialBlock(Material.AIR)));
        return this;
    }
    
    public BlockReplaceTask addToReplace(final Vec3i pos, final Material to) {
        this.blockList.add((Pair<Vec3i, ReplaceBlock>)Pair.of(pos, new MaterialBlock(to)));
        return this;
    }
    
    public BlockReplaceTask addToReplace(final Location pos, final Material to) {
        this.blockList.add((Pair<Vec3i, ReplaceBlock>)Pair.of(new Vec3i(pos.getBlockX(), pos.getBlockY(), pos.getBlockZ()), new MaterialBlock(to)));
        return this;
    }
    
    public BlockReplaceTask addToReplace(final Vec3i pos, final MaterialBlock to) {
        this.blockList.add((Pair<Vec3i, ReplaceBlock>)Pair.of(pos, to));
        return this;
    }
    
    public BlockReplaceTask addToReplace(final Location pos, final MaterialBlock to) {
        this.blockList.add((Pair<Vec3i, ReplaceBlock>)Pair.of(new Vec3i(pos.getBlockX(), pos.getBlockY(), pos.getBlockZ()), to));
        return this;
    }
    
    public CompletableFuture<BlockReplaceTask> getFuture() {
        return this.future;
    }
    
    public List<Pair<Vec3i, ReplaceBlock>> getBlockList() {
        return this.blockList;
    }
}
