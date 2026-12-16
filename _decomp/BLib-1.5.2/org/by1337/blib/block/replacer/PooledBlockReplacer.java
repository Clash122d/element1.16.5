// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.blib.block.replacer;

import org.by1337.blib.util.collection.CyclicIterator;
import org.jetbrains.annotations.Nullable;
import java.util.function.Consumer;
import java.util.function.Predicate;
import org.bukkit.block.Block;
import org.by1337.blib.util.Pair;
import java.util.Iterator;
import org.by1337.blib.block.replacer.type.ReplaceBlock;
import org.by1337.blib.geom.Vec3i;
import java.util.ArrayList;
import java.util.List;
import org.bukkit.Bukkit;
import java.util.HashMap;
import org.bukkit.scheduler.BukkitTask;
import org.bukkit.World;
import java.util.Map;
import org.by1337.blib.chat.util.Message;
import org.bukkit.plugin.Plugin;

public class PooledBlockReplacer
{
    private final Plugin plugin;
    private final long maxTimeOut;
    private final BlockReplacer blockReplacer;
    private final Message message;
    private final Map<World, WorldReplacer> worldReplacerMap;
    private BukkitTask task;
    
    public PooledBlockReplacer(final Plugin plugin, final long maxTimeOut, final BlockReplacer blockReplacer, final Message message) {
        this.worldReplacerMap = new HashMap<World, WorldReplacer>();
        this.plugin = plugin;
        this.maxTimeOut = maxTimeOut;
        this.blockReplacer = blockReplacer;
        this.message = message;
    }
    
    private void tick() {
        this.worldReplacerMap.values().forEach(WorldReplacer::tick);
    }
    
    public void startTask(final ReplaceTask task, final World world) {
        if (!Bukkit.isPrimaryThread()) {
            Bukkit.getScheduler().runTask(this.plugin, () -> this.startTask(task, world));
            return;
        }
        this.worldReplacerMap.computeIfAbsent(world, k -> new WorldReplacer(world)).addTask(task);
    }
    
    public void enable() {
        if (this.task != null) {
            throw new UnsupportedOperationException("Already started!");
        }
        this.task = this.plugin.getServer().getScheduler().runTaskTimer(this.plugin, this::tick, 0L, 1L);
    }
    
    public void close() {
        if (this.task == null) {
            throw new UnsupportedOperationException("Isn't started!");
        }
        this.task.cancel();
        this.task = null;
        this.worldReplacerMap.values().forEach(WorldReplacer::close);
        this.worldReplacerMap.clear();
    }
    
    private class WorldReplacer
    {
        private final List<ReplaceTaskInfo> taskList;
        private final World world;
        private int warns;
        private long timeOverflow;
        
        private WorldReplacer(final World world) {
            this.taskList = new ArrayList<ReplaceTaskInfo>();
            this.warns = 0;
            this.timeOverflow = 0L;
            this.world = world;
        }
        
        private void close() {
            for (final ReplaceTaskInfo info : this.taskList) {
                Pair<Vec3i, ReplaceBlock> pair;
                while ((pair = info.task.next()) != null) {
                    final Block bukkitBlock = this.world.getBlockAt(pair.getLeft().getX(), pair.getLeft().getY(), pair.getLeft().getZ());
                    final Predicate<Block> filter = info.task.getFilter();
                    if (filter != null && filter.test(bukkitBlock)) {
                        continue;
                    }
                    this.acceptIfNotNull(info.task.getBlockPreReplaceCallBack(), bukkitBlock);
                    final Block res = PooledBlockReplacer.this.blockReplacer.replace(pair.getLeft(), pair.getRight(), info.task, this.world);
                    this.acceptIfNotNull(info.task.getBlockPostReplaceCallBack(), res);
                }
            }
        }
        
        private <T> void acceptIfNotNull(@Nullable final Consumer<T> consumer, @Nullable final T val) {
            if (consumer == null || val == null) {
                return;
            }
            consumer.accept(val);
        }
        
        private void tick() {
            if (!this.taskList.isEmpty()) {
                final long time = System.currentTimeMillis() + PooledBlockReplacer.this.maxTimeOut;
                if (this.warns >= 5) {
                    PooledBlockReplacer.this.message.warning("Skipped %s+ ticks! Server is overload? Time %s. World %s", this.warns, this.timeOverflow, this.world.getName());
                }
                int limitForTask = 6000 / this.taskList.size();
                limitForTask = Math.max(limitForTask, 1);
                final CyclicIterator<ReplaceTaskInfo> iterator = new CyclicIterator<ReplaceTaskInfo>(this.taskList);
            Label_0591:
                while (iterator.hasNext()) {
                    final ReplaceTaskInfo info = iterator.next();
                    if (info.task.isEnd()) {
                        iterator.remove();
                        final ReplaceTask task2 = info.task;
                        if (!(task2 instanceof BlockReplaceTask)) {
                            continue;
                        }
                        final BlockReplaceTask task0 = (BlockReplaceTask)task2;
                        task0.getFuture().completeAsync(() -> task0);
                    }
                    else {
                        if (!info.doSkip) {
                            int currentLimit = limitForTask;
                            if (info.task.getMaxReplacesInTick() != -1) {
                                currentLimit = info.task.getMaxReplacesInTick();
                            }
                            while (currentLimit > 0) {
                                final Pair<Vec3i, ReplaceBlock> pair = info.task.next();
                                if (pair == null) {
                                    break;
                                }
                                final Block bukkitBlock = this.world.getBlockAt(pair.getLeft().getX(), pair.getLeft().getY(), pair.getLeft().getZ());
                                final Predicate<Block> filter = info.task.getFilter();
                                if (filter != null && filter.test(bukkitBlock)) {
                                    continue;
                                }
                                this.acceptIfNotNull(info.task.getBlockPreReplaceCallBack(), bukkitBlock);
                                BlockReplacer replacer;
                                if (info.task.getCustomBlockReplacer() != null) {
                                    replacer = info.task.getCustomBlockReplacer();
                                }
                                else {
                                    replacer = PooledBlockReplacer.this.blockReplacer;
                                }
                                final Block res = replacer.replace(pair.getLeft(), pair.getRight(), info.task, this.world);
                                this.acceptIfNotNull(info.task.getBlockPostReplaceCallBack(), res);
                                --currentLimit;
                                final long time2 = System.currentTimeMillis() - time;
                                if (time2 > 0L) {
                                    this.timeOverflow += time2;
                                    ++this.warns;
                                    break Label_0591;
                                }
                                this.warns = 0;
                                this.timeOverflow = 0L;
                            }
                            if (currentLimit <= 0 && info.task.getMaxReplacesInTick() != -1) {
                                info.doSkip = true;
                            }
                            if (info.task instanceof BlockReplaceStream) {
                                info.doSkip = true;
                            }
                        }
                        boolean allDoSkip = true;
                        for (final ReplaceTaskInfo taskInfo : this.taskList) {
                            if (!taskInfo.doSkip) {
                                allDoSkip = false;
                                break;
                            }
                        }
                        if (allDoSkip) {
                            break;
                        }
                        continue;
                    }
                }
                for (final ReplaceTaskInfo taskInfo2 : this.taskList) {
                    taskInfo2.doSkip = false;
                }
            }
        }
        
        public void addTask(final ReplaceTask task) {
            this.taskList.add(new ReplaceTaskInfo(task));
        }
        
        private static class ReplaceTaskInfo
        {
            final ReplaceTask task;
            boolean doSkip;
            
            private ReplaceTaskInfo(final ReplaceTask task) {
                this.task = task;
            }
        }
    }
}
