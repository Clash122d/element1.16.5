// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.queue.implementation;

import com.fastasyncworldedit.core.queue.IQueueChunk;
import com.fastasyncworldedit.core.queue.IQueueExtent;
import com.fastasyncworldedit.core.util.MathMan;
import com.fastasyncworldedit.core.Fawe;
import com.sk89q.worldedit.world.World;
import java.util.concurrent.ConcurrentLinkedQueue;
import com.sk89q.worldedit.bukkit.fastutil.longs.Long2ObjectLinkedOpenHashMap;
import com.sk89q.worldedit.util.Direction;

public class Flood
{
    private final int maxBranch;
    private final int maxDepth;
    private final Direction[] directions;
    private final Long2ObjectLinkedOpenHashMap<long[][]> chunkVisits;
    private final Long2ObjectLinkedOpenHashMap<int[][]> chunkQueues;
    private int[] queue;
    private long[] visit;
    private final int[][] queues;
    private final long[][] visits;
    private int chunkX;
    private int chunkYLayer;
    private int chunkZ;
    private final ConcurrentLinkedQueue<int[]> queuePool;
    private final int minSectionPosition;
    private final int maxSectionPosition;
    private final int sectionCount;
    
    public Flood(final int maxBranch, final int maxDepth, final Direction[] directions, final int minSectionPosition, final int maxSectionPosition) {
        this.queuePool = new ConcurrentLinkedQueue<int[]>();
        this.maxBranch = maxBranch;
        this.maxDepth = maxDepth;
        this.directions = directions;
        this.minSectionPosition = minSectionPosition;
        this.maxSectionPosition = maxSectionPosition;
        this.sectionCount = maxSectionPosition - minSectionPosition + 1;
        this.queues = new int[27][];
        this.visits = new long[27][];
        this.chunkVisits = new Long2ObjectLinkedOpenHashMap<long[][]>();
        this.chunkQueues = new Long2ObjectLinkedOpenHashMap<int[][]>();
    }
    
    public synchronized void run(final World world) {
        final QueueHandler queueHandler = Fawe.instance().getQueueHandler();
        final IQueueExtent<IQueueChunk> fq = queueHandler.getQueue(world);
        while (!this.chunkQueues.isEmpty()) {
            final long firstKey = this.chunkQueues.firstLongKey();
            final int x = MathMan.unpairIntX(firstKey);
            final int z = MathMan.unpairIntY(firstKey);
            final int[][] array = this.chunkQueues.get(firstKey);
        }
    }
    
    private void init(final int chunkX, final int chunkYLayer, final int chunkZ) {
        this.chunkX = chunkX;
        this.chunkYLayer = chunkYLayer;
        this.chunkZ = chunkZ;
    }
    
    public void start(final int x, final int y, final int z) {
        this.push(x, y, z, 0);
    }
    
    private void push(final int x, final int y, final int z, final int depth) {
        final int chunkX = x >> 4;
        final int chunkZ = z >> 4;
        final long pair = MathMan.pairInt(chunkX, chunkZ);
        final int layer = (y >> 4) - this.minSectionPosition;
        final int[] section = this.getOrCreateQueue(pair, layer);
        final int val = (x & 0xF) + ((z & 0xF) << 4) + ((y & 0xF) << 8) + (depth << 12);
        this.push(section, val);
    }
    
    private int[] getOrCreateQueue(final long pair, final int layer) {
        int[][] arrs = this.chunkQueues.get(pair);
        if (arrs == null) {
            this.chunkQueues.put(pair, arrs = new int[this.sectionCount][]);
        }
        int[] section = arrs[layer];
        if (section == null) {
            section = (arrs[layer] = this.newQueue());
        }
        return section;
    }
    
    private int[] newQueue() {
        final int[] arr = this.queuePool.poll();
        if (arr != null) {
            arr[1] = (arr[0] = 2);
            return arr;
        }
        return new int[4096];
    }
    
    public int poll() {
        final int index = this.queue[0];
        if (index == this.queue[1]) {
            return -1;
        }
        this.queue[0] = index + 1;
        return this.queue[index];
    }
    
    private void push(final int[] queue, final int val) {
        final int indexStart = queue[0];
        final int indexEnd = queue[1];
        this.push(indexStart, indexEnd, queue, val);
    }
    
    private void push(int indexStart, int indexEnd, final int[] queue, final int val) {
        if (indexStart > 2) {
            queue[0] = --indexStart;
            queue[indexStart] = val;
        }
        else {
            queue[indexEnd] = val;
            queue[0] = ++indexEnd;
        }
    }
    
    public Direction[] getDirections() {
        return this.directions;
    }
    
    public int getMaxBranch() {
        return this.maxBranch;
    }
    
    public int getMaxDepth() {
        return this.maxDepth;
    }
    
    public void apply(final int x, final int y, final int z, final int depth) {
        for (int i = 0, j = 0; i < this.directions.length && j < this.maxBranch; ++i) {
            final Direction dir = this.directions[i];
            final int ty = y + dir.getBlockY();
            final int tx = x + dir.getBlockX();
            final int tz = z + dir.getBlockZ();
            final int or = tx | ty | tz;
            long[] visit;
            int[] queue;
            int index;
            if (or > 15 || or < 0) {
                visit = this.visit;
                queue = this.queue;
                index = tx + (tz << 4) + (ty << 8);
            }
            else {
                final int nextX = tx >> 4;
                final int nextY = ty >> 4;
                final int nextZ = tz >> 4;
                final int sectionIndex = nextX + nextZ * 3 + nextZ * 9 + 13;
                visit = this.visits[sectionIndex];
                queue = this.queues[sectionIndex];
                if (visit == null || queue == null) {
                    final long pair = MathMan.pairInt(this.chunkX + nextX, this.chunkZ + nextZ);
                    final int layer = this.chunkYLayer + nextY;
                    if (layer < this.minSectionPosition) {
                        continue;
                    }
                    if (layer > this.maxSectionPosition) {
                        continue;
                    }
                    queue = (this.queues[sectionIndex] = this.getOrCreateQueue(pair, layer));
                }
                index = (tx & 0xF) + ((tz & 0xF) << 4) + ((ty & 0xF) << 8);
            }
            if (!this.getAndSet(visit, index)) {
                ++j;
                this.push(queue, index + (depth << 12));
            }
        }
    }
    
    public void set(final long[] bits, final int i) {
        final int n = i >> 6;
        bits[n] |= 1L << (i & 0x3F);
    }
    
    public final boolean getAndSet(final long[] bits, final int i) {
        final int index = i >> 6;
        final long offset = 1L << (i & 0x3F);
        final long val = bits[index];
        if ((val & offset) != 0x0L) {
            return true;
        }
        final int n = index;
        bits[n] |= offset;
        return false;
    }
    
    public boolean get(final long[] bits, final int i) {
        return (bits[i >> 6] & 1L << (i & 0x3F)) != 0x0L;
    }
}
