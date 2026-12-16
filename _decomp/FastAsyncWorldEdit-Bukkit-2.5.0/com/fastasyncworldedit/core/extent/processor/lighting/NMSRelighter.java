// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.extent.processor.lighting;

import com.fastasyncworldedit.core.math.BlockVectorSet;
import java.util.Arrays;
import java.util.List;
import java.util.Collections;
import java.util.ArrayList;
import com.fastasyncworldedit.core.Fawe;
import com.fastasyncworldedit.core.util.task.RunnableVal;
import com.fastasyncworldedit.core.util.TaskManager;
import com.sk89q.worldedit.world.registry.BlockMaterial;
import com.sk89q.worldedit.util.Direction;
import com.sk89q.worldedit.world.block.BlockState;
import java.util.Queue;
import com.sk89q.worldedit.registry.state.Property;
import java.util.Locale;
import com.sk89q.worldedit.world.block.BlockTypes;
import java.util.HashMap;
import java.util.ArrayDeque;
import java.util.Iterator;
import com.fastasyncworldedit.core.queue.implementation.chunk.ChunkHolder;
import com.fastasyncworldedit.core.util.MathMan;
import com.fastasyncworldedit.core.configuration.Settings;
import com.sk89q.worldedit.bukkit.fastutil.longs.Long2ObjectOpenHashMap;
import java.util.concurrent.locks.ReentrantLock;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.Map;
import com.fastasyncworldedit.core.queue.IQueueChunk;
import com.fastasyncworldedit.core.queue.IQueueExtent;
import com.fastasyncworldedit.core.math.MutableBlockVector3;
import com.sk89q.worldedit.registry.state.EnumProperty;
import com.sk89q.worldedit.registry.state.DirectionalProperty;

public class NMSRelighter implements Relighter
{
    private static final int DISPATCH_SIZE = 64;
    private static final DirectionalProperty stairDirection;
    private static final EnumProperty stairHalf;
    private static final EnumProperty stairShape;
    private static final EnumProperty slabHalf;
    public final MutableBlockVector3 mutableBlockPos;
    private final IQueueExtent<IQueueChunk> queue;
    private final Map<Long, RelightSkyEntry> skyToRelight;
    private final Object present;
    private final Map<Long, Integer> chunksToSend;
    private final ConcurrentLinkedQueue<RelightSkyEntry> extendSkyToRelight;
    private final Map<Long, long[][][]> lightQueue;
    private final AtomicBoolean lightLock;
    private final ConcurrentHashMap<Long, long[][][]> concurrentLightQueue;
    private final RelightMode relightMode;
    private final int maxY;
    private final int minY;
    private final ReentrantLock lightingLock;
    private final AtomicBoolean finished;
    private boolean removeFirst;
    
    public NMSRelighter(final IQueueExtent<IQueueChunk> queue) {
        this(queue, null);
    }
    
    public NMSRelighter(final IQueueExtent<IQueueChunk> queue, final RelightMode relightMode) {
        this.mutableBlockPos = new MutableBlockVector3(0, 0, 0);
        this.present = new Object();
        this.extendSkyToRelight = new ConcurrentLinkedQueue<RelightSkyEntry>();
        this.lightLock = new AtomicBoolean(false);
        this.finished = new AtomicBoolean(false);
        this.queue = queue;
        this.skyToRelight = new Long2ObjectOpenHashMap<RelightSkyEntry>(12);
        this.lightQueue = new Long2ObjectOpenHashMap<long[][][]>(12);
        this.chunksToSend = new Long2ObjectOpenHashMap<Integer>(12);
        this.concurrentLightQueue = new ConcurrentHashMap<Long, long[][][]>(12);
        this.maxY = queue.getMaxY();
        this.minY = queue.getMinY();
        this.relightMode = ((relightMode != null) ? relightMode : RelightMode.valueOf(Settings.settings().LIGHTING.MODE));
        this.lightingLock = new ReentrantLock();
    }
    
    @Override
    public boolean isEmpty() {
        return this.skyToRelight.isEmpty() && this.lightQueue.isEmpty() && this.extendSkyToRelight.isEmpty() && this.concurrentLightQueue.isEmpty();
    }
    
    @Override
    public ReentrantLock getLock() {
        return this.lightingLock;
    }
    
    @Override
    public boolean isFinished() {
        return this.finished.get();
    }
    
    @Override
    public synchronized void removeAndRelight(final boolean sky) {
        this.removeFirst = true;
        this.fixLightingSafe(sky);
        this.removeFirst = false;
    }
    
    private void set(final int x, int y, final int z, final long[][][] map) {
        long[][] m1 = map[z];
        if (m1 == null) {
            final long[][] array = new long[16][];
            map[z] = array;
            m1 = array;
        }
        long[] m2 = m1[x];
        if (m2 == null) {
            final long[][] array2 = m1;
            final long[] array3 = new long[4];
            array2[x] = array3;
            m2 = array3;
        }
        y -= this.minY;
        final long[] array4 = m2;
        final int n = y >> 6;
        array4[n] |= 1L << y;
    }
    
    @Override
    public void addLightUpdate(final int x, final int y, final int z) {
        final long index = MathMan.pairInt(x >> 4, z >> 4);
        if (this.lightLock.compareAndSet(false, true)) {
            synchronized (this.lightQueue) {
                try {
                    long[][][] currentMap = this.lightQueue.get(index);
                    if (currentMap == null) {
                        currentMap = new long[16][][];
                        this.lightQueue.put(index, currentMap);
                    }
                    this.set(x & 0xF, y, z & 0xF, currentMap);
                    this.lightQueue.putAll(this.concurrentLightQueue);
                    this.concurrentLightQueue.clear();
                }
                finally {
                    this.lightLock.set(false);
                }
            }
        }
        else {
            long[][][] currentMap2 = this.concurrentLightQueue.get(index);
            if (currentMap2 == null) {
                currentMap2 = new long[16][][];
                this.concurrentLightQueue.put(index, currentMap2);
            }
            this.set(x & 0xF, y, z & 0xF, currentMap2);
        }
    }
    
    @Override
    public synchronized void clear() {
        this.extendSkyToRelight.clear();
        this.skyToRelight.clear();
        this.chunksToSend.clear();
        this.lightQueue.clear();
    }
    
    @Override
    public boolean addChunk(final int cx, final int cz, final byte[] fix, final int bitmask) {
        final RelightSkyEntry toPut = new RelightSkyEntry(cx, cz, fix, bitmask, this.minY, this.maxY);
        this.extendSkyToRelight.add(toPut);
        return true;
    }
    
    private synchronized Map<Long, RelightSkyEntry> getSkyMap() {
        RelightSkyEntry entry;
        while ((entry = this.extendSkyToRelight.poll()) != null) {
            final long pair = MathMan.pairInt(entry.x, entry.z);
            final RelightSkyEntry existing = this.skyToRelight.put(pair, entry);
            if (existing != null) {
                final RelightSkyEntry relightSkyEntry = entry;
                relightSkyEntry.bitmask |= existing.bitmask;
                if (entry.fix == null) {
                    continue;
                }
                for (int i = 0; i < entry.fix.length; ++i) {
                    final byte[] fix = entry.fix;
                    final int n = i;
                    fix[n] &= existing.fix[i];
                }
            }
        }
        return this.skyToRelight;
    }
    
    @Override
    public synchronized void removeLighting() {
        final Iterator<Map.Entry<Long, RelightSkyEntry>> iter = this.getSkyMap().entrySet().iterator();
        while (iter.hasNext()) {
            final Map.Entry<Long, RelightSkyEntry> entry = iter.next();
            final RelightSkyEntry chunk = entry.getValue();
            final long pair = entry.getKey();
            final Integer existing = this.chunksToSend.get(pair);
            this.chunksToSend.put(pair, chunk.bitmask | ((existing != null) ? existing : 0));
            final ChunkHolder<?> iChunk = this.queue.getOrCreateChunk(chunk.x, chunk.z);
            if (!iChunk.isInit()) {
                iChunk.init(this.queue, chunk.x, chunk.z);
            }
            for (int i = this.minY >> 4; i <= this.maxY >> 4; ++i) {
                iChunk.removeSectionLighting(i, true);
            }
            iter.remove();
        }
    }
    
    public void updateBlockLight(final Map<Long, long[][][]> map) {
        int size = map.size();
        if (size == 0) {
            return;
        }
        final Queue<MutableBlockVector3> lightPropagationQueue = new ArrayDeque<MutableBlockVector3>(32);
        final Queue<Object[]> lightRemovalQueue = new ArrayDeque<Object[]>(32);
        final Map<MutableBlockVector3, Object> visited = new HashMap<MutableBlockVector3, Object>(32);
        final Map<MutableBlockVector3, Object> removalVisited = new HashMap<MutableBlockVector3, Object>(32);
        BlockTypes.STONE.getMaterial();
        final Iterator<Map.Entry<Long, long[][][]>> iter = map.entrySet().iterator();
        while (iter.hasNext() && size-- > 0) {
            final Map.Entry<Long, long[][][]> entry = iter.next();
            final long index = entry.getKey();
            final long[][][] blocks = entry.getValue();
            final int chunkX = MathMan.unpairIntX(index);
            final int chunkZ = MathMan.unpairIntY(index);
            final int bx = chunkX << 4;
            final int bz = chunkZ << 4;
            final ChunkHolder<?> iChunk = this.queue.getOrCreateChunk(chunkX, chunkZ);
            if (!iChunk.isInit()) {
                iChunk.init(this.queue, chunkX, chunkZ);
            }
            for (int lz = 0; lz < blocks.length; ++lz) {
                final long[][] m1 = blocks[lz];
                if (m1 != null) {
                    for (int lx = 0; lx < m1.length; ++lx) {
                        final long[] m2 = m1[lx];
                        if (m2 != null) {
                            for (int i = 0; i < m2.length; ++i) {
                                final int yStart = i << 6;
                                final long value = m2[i];
                                if (value != 0L) {
                                    for (int j = 0; j < 64; ++j) {
                                        if ((value >> j & 0x1L) == 0x1L) {
                                            final int x = lx + bx;
                                            final int y = yStart + j + this.minY;
                                            final int z = lz + bz;
                                            final int oldLevel = iChunk.getEmittedLight(lx, y, lz);
                                            final int newLevel = iChunk.getBrightness(lx, y, lz);
                                            if (oldLevel != newLevel) {
                                                iChunk.setBlockLight(lx, y, lz, newLevel);
                                                final MutableBlockVector3 node = new MutableBlockVector3(x, y, z);
                                                if (newLevel < oldLevel) {
                                                    removalVisited.put(node, this.present);
                                                    lightRemovalQueue.add(new Object[] { node, oldLevel });
                                                }
                                                else {
                                                    visited.put(node, this.present);
                                                    lightPropagationQueue.add(node);
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
            iter.remove();
        }
        while (!lightRemovalQueue.isEmpty()) {
            final Object[] val = lightRemovalQueue.poll();
            final MutableBlockVector3 node2 = (MutableBlockVector3)val[0];
            final int lightLevel = (int)val[1];
            this.computeRemoveBlockLight(node2.getX() - 1, node2.getY(), node2.getZ(), lightLevel, lightRemovalQueue, lightPropagationQueue, removalVisited, visited);
            this.computeRemoveBlockLight(node2.getX() + 1, node2.getY(), node2.getZ(), lightLevel, lightRemovalQueue, lightPropagationQueue, removalVisited, visited);
            if (node2.getY() > this.minY) {
                this.computeRemoveBlockLight(node2.getX(), node2.getY() - 1, node2.getZ(), lightLevel, lightRemovalQueue, lightPropagationQueue, removalVisited, visited);
            }
            if (node2.getY() < this.maxY) {
                this.computeRemoveBlockLight(node2.getX(), node2.getY() + 1, node2.getZ(), lightLevel, lightRemovalQueue, lightPropagationQueue, removalVisited, visited);
            }
            this.computeRemoveBlockLight(node2.getX(), node2.getY(), node2.getZ() - 1, lightLevel, lightRemovalQueue, lightPropagationQueue, removalVisited, visited);
            this.computeRemoveBlockLight(node2.getX(), node2.getY(), node2.getZ() + 1, lightLevel, lightRemovalQueue, lightPropagationQueue, removalVisited, visited);
        }
        while (!lightPropagationQueue.isEmpty()) {
            final MutableBlockVector3 node3 = lightPropagationQueue.poll();
            final ChunkHolder<?> iChunk2 = this.queue.getOrCreateChunk(node3.getX() >> 4, node3.getZ() >> 4);
            if (!iChunk2.isInit()) {
                iChunk2.init(this.queue, node3.getX() >> 4, node3.getZ() >> 4);
            }
            final int lightLevel = iChunk2.getEmittedLight(node3.getX() & 0xF, node3.getY(), node3.getZ() & 0xF);
            final BlockState state = this.queue.getBlock(node3.getX(), node3.getY(), node3.getZ());
            final String id = state.getBlockType().getId().toLowerCase(Locale.ROOT);
            if (lightLevel <= 1) {
                continue;
            }
            if (id.contains("slab")) {
                final boolean top = state.getState((Property<String>)NMSRelighter.slabHalf).equalsIgnoreCase("top");
                this.computeSlab(node3.getX(), node3.getY(), node3.getZ(), lightLevel, lightPropagationQueue, visited, top);
            }
            else if (id.contains("stair")) {
                final boolean top = state.getState((Property<String>)NMSRelighter.stairHalf).equalsIgnoreCase("top");
                final Direction direction = this.getStairDir(state);
                final String shape = this.getStairShape(state);
                this.computeStair(node3.getX(), node3.getY(), node3.getZ(), lightLevel, lightPropagationQueue, visited, top, direction, shape);
            }
            else {
                this.computeNormal(node3.getX(), node3.getY(), node3.getZ(), lightLevel, lightPropagationQueue, visited);
            }
        }
    }
    
    private void computeStair(final int x, final int y, final int z, final int currentLight, final Queue<MutableBlockVector3> queue, final Map<MutableBlockVector3, Object> visited, final boolean top, final Direction direction, final String shape) {
        Label_0508: {
            if (direction != Direction.WEST && (direction != Direction.NORTH || shape.equals("inner_left")) && (direction != Direction.SOUTH || shape.equals("inner_right"))) {
                if (direction != Direction.EAST) {
                    break Label_0508;
                }
                if (!shape.contains("outer")) {
                    break Label_0508;
                }
            }
            final BlockState state = this.queue.getBlock(x + 1, y, z);
            if (this.checkStairEast(state) && this.isStairOrTrueTop(state, top)) {
                if (this.isSlabOrTrueValue(state, top ? "top" : "bottom")) {
                    if (!state.getBlockType().getId().toLowerCase(Locale.ROOT).contains("stair")) {
                        this.computeSpreadBlockLight(x + 1, y, z, currentLight, queue, visited);
                    }
                    else {
                        final Direction otherDir = this.getStairDir(state);
                        final String otherShape = this.getStairShape(state);
                        final boolean b1 = (otherDir == Direction.NORTH && !otherShape.equals("outer_right")) || (otherDir == Direction.EAST && otherShape.equals("inner_left"));
                        final boolean b2 = (otherDir == Direction.SOUTH && !otherShape.equals("outer_left")) || (otherDir == Direction.EAST && otherShape.equals("inner_right"));
                        switch (direction) {
                            case EAST: {
                                if (shape.equals("outer_right") && b1) {
                                    break Label_0508;
                                }
                                if (shape.equals("outer_left") && b2) {
                                    break Label_0508;
                                }
                                break;
                            }
                            case WEST: {
                                if (shape.equals("straight")) {
                                    break;
                                }
                                if (shape.contains("outer")) {
                                    break;
                                }
                                if (shape.equals("inner_left") && b1) {
                                    break Label_0508;
                                }
                                if (shape.equals("inner_right") && b2) {
                                    break Label_0508;
                                }
                                break;
                            }
                            case SOUTH: {
                                if (shape.equals("inner_left") || b1) {
                                    break Label_0508;
                                }
                                if (otherDir == Direction.SOUTH && otherShape.equals("inner_right")) {
                                    break Label_0508;
                                }
                                break;
                            }
                            case NORTH: {
                                if (shape.equals("inner_right") || b2) {
                                    break Label_0508;
                                }
                                if (otherDir == Direction.NORTH && otherShape.equals("inner_left")) {
                                    break Label_0508;
                                }
                                break;
                            }
                        }
                        this.computeSpreadBlockLight(x + 1, y, z, currentLight, queue, visited);
                    }
                }
            }
        }
        Label_1016: {
            if (direction != Direction.EAST && (direction != Direction.SOUTH || shape.equals("inner_left")) && (direction != Direction.NORTH || shape.equals("inner_right"))) {
                if (direction != Direction.WEST) {
                    break Label_1016;
                }
                if (!shape.contains("outer")) {
                    break Label_1016;
                }
            }
            final BlockState state = this.queue.getBlock(x - 1, y, z);
            if (this.checkStairWest(state) && this.isStairOrTrueTop(state, top)) {
                if (this.isSlabOrTrueValue(state, top ? "top" : "bottom")) {
                    if (!state.getBlockType().getId().toLowerCase(Locale.ROOT).contains("stair")) {
                        this.computeSpreadBlockLight(x - 1, y, z, currentLight, queue, visited);
                    }
                    else {
                        final Direction otherDir = this.getStairDir(state);
                        final String otherShape = this.getStairShape(state);
                        final boolean b1 = (otherDir == Direction.SOUTH && !otherShape.equals("outer_right")) || (otherDir == Direction.WEST && otherShape.equals("inner_left"));
                        final boolean b2 = (otherDir == Direction.NORTH && !otherShape.equals("outer_left")) || (otherDir == Direction.WEST && otherShape.equals("inner_right"));
                        switch (direction) {
                            case WEST: {
                                if (shape.equals("outer_right") && b1) {
                                    break Label_1016;
                                }
                                if (shape.equals("outer_left") && b2) {
                                    break Label_1016;
                                }
                                break;
                            }
                            case EAST: {
                                if (shape.equals("straight")) {
                                    break;
                                }
                                if (shape.contains("outer")) {
                                    break;
                                }
                                if (shape.equals("inner_left") && b1) {
                                    break Label_1016;
                                }
                                if (shape.equals("inner_right") && b2) {
                                    break Label_1016;
                                }
                                break;
                            }
                            case NORTH: {
                                if (shape.equals("inner_left") || b1) {
                                    break Label_1016;
                                }
                                if (otherDir == Direction.NORTH && otherShape.equals("inner_right")) {
                                    break Label_1016;
                                }
                                break;
                            }
                            case SOUTH: {
                                if (shape.equals("inner_right") || b2) {
                                    break Label_1016;
                                }
                                if (otherDir == Direction.SOUTH && otherShape.equals("inner_left")) {
                                    break Label_1016;
                                }
                                break;
                            }
                        }
                        this.computeSpreadBlockLight(x - 1, y, z, currentLight, queue, visited);
                    }
                }
            }
        }
        Label_1524: {
            if (direction != Direction.NORTH && (direction != Direction.WEST || shape.equals("inner_left")) && (direction != Direction.EAST || shape.equals("inner_right"))) {
                if (direction != Direction.SOUTH) {
                    break Label_1524;
                }
                if (!shape.contains("outer")) {
                    break Label_1524;
                }
            }
            final BlockState state = this.queue.getBlock(x, y, z + 1);
            if (this.checkStairSouth(state) && this.isStairOrTrueTop(state, top)) {
                if (this.isSlabOrTrueValue(state, top ? "top" : "bottom")) {
                    if (!state.getBlockType().getId().toLowerCase(Locale.ROOT).contains("stair")) {
                        this.computeSpreadBlockLight(x, y, z + 1, currentLight, queue, visited);
                    }
                    else {
                        final Direction otherDir = this.getStairDir(state);
                        final String otherShape = this.getStairShape(state);
                        final boolean b1 = (otherDir == Direction.EAST && !otherShape.equals("outer_right")) || (otherDir == Direction.SOUTH && otherShape.equals("inner_left"));
                        final boolean b2 = (otherDir == Direction.WEST && !otherShape.equals("outer_left")) || (otherDir == Direction.SOUTH && otherShape.equals("inner_right"));
                        switch (direction) {
                            case SOUTH: {
                                if (shape.equals("outer_right") && b1) {
                                    break Label_1524;
                                }
                                if (shape.equals("outer_left") && b2) {
                                    break Label_1524;
                                }
                                break;
                            }
                            case NORTH: {
                                if (shape.equals("straight")) {
                                    break;
                                }
                                if (shape.contains("outer")) {
                                    break;
                                }
                                if (shape.equals("inner_left") && b1) {
                                    break Label_1524;
                                }
                                if (shape.equals("inner_right") && b2) {
                                    break Label_1524;
                                }
                                break;
                            }
                            case WEST: {
                                if (shape.equals("inner_left") || b1) {
                                    break Label_1524;
                                }
                                if (otherDir == Direction.WEST && otherShape.equals("inner_right")) {
                                    break Label_1524;
                                }
                                break;
                            }
                            case EAST: {
                                if (shape.equals("inner_right") || b2) {
                                    break Label_1524;
                                }
                                if (otherDir == Direction.EAST && otherShape.equals("inner_left")) {
                                    break Label_1524;
                                }
                                break;
                            }
                        }
                        this.computeSpreadBlockLight(x, y, z + 1, currentLight, queue, visited);
                    }
                }
            }
        }
        Label_2032: {
            if (direction != Direction.SOUTH && (direction != Direction.EAST || shape.equals("inner_left")) && (direction != Direction.WEST || shape.equals("inner_right"))) {
                if (direction != Direction.NORTH) {
                    break Label_2032;
                }
                if (!shape.contains("outer")) {
                    break Label_2032;
                }
            }
            final BlockState state = this.queue.getBlock(x, y, z - 1);
            if (this.checkStairNorth(state) && this.isStairOrTrueTop(state, top)) {
                if (this.isSlabOrTrueValue(state, top ? "top" : "bottom")) {
                    if (!state.getBlockType().getId().toLowerCase(Locale.ROOT).contains("stair")) {
                        this.computeSpreadBlockLight(x, y, z - 1, currentLight, queue, visited);
                    }
                    else {
                        final Direction otherDir = this.getStairDir(state);
                        final String otherShape = this.getStairShape(state);
                        final boolean b1 = (otherDir == Direction.WEST && !otherShape.equals("outer_right")) || (otherDir == Direction.NORTH && otherShape.equals("inner_left"));
                        final boolean b2 = (otherDir == Direction.EAST && !otherShape.equals("outer_left")) || (otherDir == Direction.NORTH && otherShape.equals("inner_right"));
                        switch (direction) {
                            case NORTH: {
                                if (shape.equals("outer_right") && b1) {
                                    break Label_2032;
                                }
                                if (shape.equals("outer_left") && b2) {
                                    break Label_2032;
                                }
                                break;
                            }
                            case SOUTH: {
                                if (shape.equals("straight")) {
                                    break;
                                }
                                if (shape.contains("outer")) {
                                    break;
                                }
                                if (shape.equals("inner_left") && b1) {
                                    break Label_2032;
                                }
                                if (shape.equals("inner_right") && b2) {
                                    break Label_2032;
                                }
                                break;
                            }
                            case EAST: {
                                if (shape.equals("inner_left") || b1) {
                                    break Label_2032;
                                }
                                if (otherDir == Direction.EAST && otherShape.equals("inner_right")) {
                                    break Label_2032;
                                }
                                break;
                            }
                            case WEST: {
                                if (shape.equals("inner_right") || b2) {
                                    break Label_2032;
                                }
                                if (otherDir == Direction.WEST && otherShape.equals("inner_left")) {
                                    break Label_2032;
                                }
                                break;
                            }
                        }
                        this.computeSpreadBlockLight(x, y, z - 1, currentLight, queue, visited);
                    }
                }
            }
        }
        this.computeUpDown(x, y, z, currentLight, queue, visited, top);
    }
    
    private void computeSlab(final int x, final int y, final int z, final int currentLight, final Queue<MutableBlockVector3> queue, final Map<MutableBlockVector3, Object> visited, final boolean top) {
        BlockState state = this.queue.getBlock(x + 1, y, z);
        if (this.checkStairEast(state) && this.isStairOrTrueTop(state, top) && this.isSlabOrTrueValue(state, top ? "top" : "bottom")) {
            this.computeSpreadBlockLight(x + 1, y, z, currentLight, queue, visited);
        }
        state = this.queue.getBlock(x - 1, y, z);
        if (this.checkStairWest(state) && this.isStairOrTrueTop(state, top) && this.isSlabOrTrueValue(state, top ? "top" : "bottom")) {
            this.computeSpreadBlockLight(x - 1, y, z, currentLight, queue, visited);
        }
        state = this.queue.getBlock(x, y, z + 1);
        if (this.checkStairSouth(state) && this.isStairOrTrueTop(state, top) && this.isSlabOrTrueValue(state, top ? "top" : "bottom")) {
            this.computeSpreadBlockLight(x, y, z + 1, currentLight, queue, visited);
        }
        state = this.queue.getBlock(x, y, z - 1);
        if (this.checkStairNorth(state) && this.isStairOrTrueTop(state, top) && this.isSlabOrTrueValue(state, top ? "top" : "bottom")) {
            this.computeSpreadBlockLight(x, y, z - 1, currentLight, queue, visited);
        }
        this.computeUpDown(x, y, z, currentLight, queue, visited, top);
    }
    
    private void computeUpDown(final int x, final int y, final int z, final int currentLight, final Queue<MutableBlockVector3> queue, final Map<MutableBlockVector3, Object> visited, final boolean top) {
        BlockState state = this.queue.getBlock(x, y - 1, z);
        if (y > 0 && top && this.isSlabOrTrueValue(state, "bottom") && this.isStairOrTrueTop(state, false)) {
            this.computeSpreadBlockLight(x, y - 1, z, currentLight, queue, visited);
        }
        state = this.queue.getBlock(x, y + 1, z);
        if (y < this.maxY && !top && this.isSlabOrTrueValue(state, "top") && this.isStairOrTrueTop(state, true)) {
            this.computeSpreadBlockLight(x, y + 1, z, currentLight, queue, visited);
        }
    }
    
    private void computeNormal(final int x, final int y, final int z, final int currentLight, final Queue<MutableBlockVector3> queue, final Map<MutableBlockVector3, Object> visited) {
        BlockState state = this.queue.getBlock(x + 1, y, z);
        if (this.checkStairEast(state) && (this.isSlabOrTrueValue(state, "top") || this.isSlabOrTrueValue(state, "bottom"))) {
            this.computeSpreadBlockLight(x + 1, y, z, currentLight, queue, visited);
        }
        state = this.queue.getBlock(x - 1, y, z);
        if (this.checkStairWest(state) && (this.isSlabOrTrueValue(state, "top") || this.isSlabOrTrueValue(state, "bottom"))) {
            this.computeSpreadBlockLight(x - 1, y, z, currentLight, queue, visited);
        }
        state = this.queue.getBlock(x, y, z + 1);
        if (this.checkStairSouth(state) && (this.isSlabOrTrueValue(state, "top") || this.isSlabOrTrueValue(state, "bottom"))) {
            this.computeSpreadBlockLight(x, y, z + 1, currentLight, queue, visited);
        }
        state = this.queue.getBlock(x, y, z - 1);
        if (this.checkStairNorth(state) && (this.isSlabOrTrueValue(state, "top") || this.isSlabOrTrueValue(state, "bottom"))) {
            this.computeSpreadBlockLight(x, y, z - 1, currentLight, queue, visited);
        }
        state = this.queue.getBlock(x, y - 1, z);
        if (y > 0 && this.isSlabOrTrueValue(state, "bottom") && this.isStairOrTrueTop(state, false)) {
            this.computeSpreadBlockLight(x, y - 1, z, currentLight, queue, visited);
        }
        state = this.queue.getBlock(x, y + 1, z);
        if (y < this.maxY && this.isSlabOrTrueValue(state, "top") && this.isStairOrTrueTop(state, false)) {
            this.computeSpreadBlockLight(x, y + 1, z, currentLight, queue, visited);
        }
    }
    
    private boolean checkStairNorth(final BlockState state) {
        if (!state.getBlockType().getId().toLowerCase(Locale.ROOT).contains("stair")) {
            return true;
        }
        final Direction direction = this.getStairDir(state);
        final String shape = this.getStairShape(state);
        if (shape.contains("outer") || direction == Direction.NORTH) {
            return true;
        }
        if (direction == Direction.SOUTH) {
            return false;
        }
        if (direction == Direction.WEST) {
            return !shape.equals("inner_left");
        }
        return direction != Direction.EAST || !shape.equals("inner_right");
    }
    
    private boolean checkStairSouth(final BlockState state) {
        if (!state.getBlockType().getId().toLowerCase(Locale.ROOT).contains("stair")) {
            return true;
        }
        final Direction direction = this.getStairDir(state);
        final String shape = this.getStairShape(state);
        if (shape.contains("outer") || direction == Direction.SOUTH) {
            return true;
        }
        if (direction == Direction.NORTH) {
            return false;
        }
        if (direction == Direction.EAST) {
            return !shape.equals("inner_left");
        }
        return direction != Direction.WEST || !shape.equals("inner_right");
    }
    
    private boolean checkStairEast(final BlockState state) {
        if (!state.getBlockType().getId().toLowerCase(Locale.ROOT).contains("stair")) {
            return true;
        }
        final Direction direction = this.getStairDir(state);
        final String shape = this.getStairShape(state);
        if (shape.contains("outer") || direction == Direction.EAST) {
            return true;
        }
        if (direction == Direction.WEST) {
            return false;
        }
        if (direction == Direction.NORTH) {
            return !shape.equals("inner_left");
        }
        return direction != Direction.SOUTH || !shape.equals("inner_right");
    }
    
    private boolean checkStairWest(final BlockState state) {
        if (!state.getBlockType().getId().toLowerCase(Locale.ROOT).contains("stair")) {
            return true;
        }
        final Direction direction = this.getStairDir(state);
        final String shape = this.getStairShape(state);
        if (shape.contains("outer") || direction == Direction.WEST) {
            return true;
        }
        if (direction == Direction.EAST) {
            return false;
        }
        if (direction == Direction.SOUTH) {
            return !shape.equals("inner_left");
        }
        return direction != Direction.NORTH || !shape.equals("inner_right");
    }
    
    private Direction getStairDir(final BlockState state) {
        return state.getState((Property<Direction>)NMSRelighter.stairDirection);
    }
    
    private String getStairShape(final BlockState state) {
        return state.getState((Property<String>)NMSRelighter.stairShape).toLowerCase(Locale.ROOT);
    }
    
    private boolean isStairOrTrueTop(final BlockState state, final boolean top) {
        return !state.getBlockType().getId().contains("stair") || state.getState((Property<String>)NMSRelighter.stairHalf).equals("top") == top;
    }
    
    private boolean isSlabOrTrueValue(final BlockState state, final String value) {
        return !state.getBlockType().getId().contains("slab") || state.getState((Property<String>)NMSRelighter.slabHalf).equals(value);
    }
    
    private void computeRemoveBlockLight(final int x, final int y, final int z, final int currentLight, final Queue<Object[]> queue, final Queue<MutableBlockVector3> spreadQueue, final Map<MutableBlockVector3, Object> visited, final Map<MutableBlockVector3, Object> spreadVisited) {
        final ChunkHolder<?> iChunk = this.queue.getOrCreateChunk(x >> 4, z >> 4);
        if (!iChunk.isInit()) {
            iChunk.init(this.queue, x >> 4, z >> 4);
        }
        final int current = iChunk.getEmittedLight(x & 0xF, y, z & 0xF);
        if (current != 0 && current < currentLight) {
            iChunk.setBlockLight(x, y, z, 0);
            if (current > 1) {
                this.mutableBlockPos.setComponents(x, y, z);
                if (!visited.containsKey(this.mutableBlockPos)) {
                    final MutableBlockVector3 index = new MutableBlockVector3(x, y, z);
                    visited.put(index, this.present);
                    queue.add(new Object[] { index, current });
                }
            }
        }
        else if (current >= currentLight) {
            this.mutableBlockPos.setComponents(x, y, z);
            if (!spreadVisited.containsKey(this.mutableBlockPos)) {
                final MutableBlockVector3 index = new MutableBlockVector3(x, y, z);
                spreadVisited.put(index, this.present);
                spreadQueue.add(index);
            }
        }
    }
    
    private void computeSpreadBlockLight(final int x, final int y, final int z, int currentLight, final Queue<MutableBlockVector3> queue, final Map<MutableBlockVector3, Object> visited) {
        final BlockMaterial material = this.queue.getBlock(x, y, z).getMaterial();
        final boolean solidNeedsLight = (!material.isSolid() || !material.isFullCube()) && material.getLightOpacity() > 0 && material.getLightValue() == 0;
        currentLight = (solidNeedsLight ? (currentLight - 1) : (currentLight - Math.max(1, material.getLightOpacity())));
        if (currentLight > 0) {
            final ChunkHolder<?> iChunk = this.queue.getOrCreateChunk(x >> 4, z >> 4);
            if (!iChunk.isInit()) {
                iChunk.init(this.queue, x >> 4, z >> 4);
            }
            final int current = iChunk.getEmittedLight(x & 0xF, y, z & 0xF);
            if (currentLight > current) {
                iChunk.setBlockLight(x & 0xF, y, z & 0xF, currentLight);
                this.mutableBlockPos.setComponents(x, y, z);
                if (!visited.containsKey(this.mutableBlockPos)) {
                    visited.put(new MutableBlockVector3(x, y, z), this.present);
                    if (currentLight > 1) {
                        queue.add(new MutableBlockVector3(x, y, z));
                    }
                }
            }
        }
    }
    
    @Override
    public void fixLightingSafe(final boolean sky) {
        if (this.isEmpty()) {
            return;
        }
        if (sky) {
            this.fixSkyLighting();
        }
        else {
            synchronized (this) {
                final Map<Long, RelightSkyEntry> map = this.getSkyMap();
                final Iterator<Map.Entry<Long, RelightSkyEntry>> iter = map.entrySet().iterator();
                while (iter.hasNext()) {
                    final Map.Entry<Long, RelightSkyEntry> entry = iter.next();
                    this.chunksToSend.put(entry.getKey(), entry.getValue().bitmask);
                    iter.remove();
                }
            }
        }
        this.fixBlockLighting();
        this.sendChunks();
    }
    
    @Override
    public void fixBlockLighting() {
        synchronized (this.lightQueue) {
            while (!this.lightLock.compareAndSet(false, true)) {
                try {
                    this.lightLock.wait(50L);
                }
                catch (final InterruptedException e) {
                    e.printStackTrace();
                }
            }
            try {
                this.updateBlockLight(this.lightQueue);
            }
            finally {
                this.lightLock.set(false);
            }
        }
    }
    
    @Override
    public synchronized void close() {
        final Iterator<Map.Entry<Long, Integer>> iter = this.chunksToSend.entrySet().iterator();
        while (iter.hasNext()) {
            final Map.Entry<Long, Integer> entry = iter.next();
            final long pair = entry.getKey();
            final int bitMask = entry.getValue();
            final int x = MathMan.unpairIntX(pair);
            final int z = MathMan.unpairIntY(pair);
            final ChunkHolder<?> chunk = this.queue.getOrCreateChunk(x, z);
            chunk.setBitMask(bitMask);
            iter.remove();
        }
        if (Settings.settings().LIGHTING.ASYNC) {
            this.queue.flush();
            this.finished.set(true);
        }
        else {
            TaskManager.taskManager().sync((RunnableVal<Object>)new RunnableVal<Object>() {
                @Override
                public void run(final Object value) {
                    NMSRelighter.this.queue.flush();
                    NMSRelighter.this.finished.set(true);
                }
            });
        }
    }
    
    public void flush() {
        this.close();
    }
    
    public synchronized void sendChunks() {
        final RunnableVal<Object> runnable = new RunnableVal<Object>() {
            @Override
            public void run(final Object value) {
                final Iterator<Map.Entry<Long, Integer>> iter = NMSRelighter.this.chunksToSend.entrySet().iterator();
                while (iter.hasNext()) {
                    final Map.Entry<Long, Integer> entry = iter.next();
                    final long pair = entry.getKey();
                    final int bitMask = entry.getValue();
                    final int x = MathMan.unpairIntX(pair);
                    final int z = MathMan.unpairIntY(pair);
                    final ChunkHolder<?> chunk = NMSRelighter.this.queue.getOrCreateChunk(x, z);
                    chunk.setBitMask(bitMask);
                    chunk.flushLightToGet();
                    Fawe.platform().getPlatformAdapter().sendChunk(chunk.getOrCreateGet(), bitMask, true);
                    iter.remove();
                }
                NMSRelighter.this.finished.set(true);
            }
        };
        if (Settings.settings().LIGHTING.ASYNC) {
            runnable.run();
        }
        else {
            TaskManager.taskManager().sync(runnable);
        }
    }
    
    @Override
    public synchronized void fixSkyLighting() {
        final Map<Long, RelightSkyEntry> map = this.getSkyMap();
        final ArrayList<RelightSkyEntry> chunksList = new ArrayList<RelightSkyEntry>(map.size());
        final Iterator<Map.Entry<Long, RelightSkyEntry>> iter = map.entrySet().iterator();
        while (iter.hasNext()) {
            final Map.Entry<Long, RelightSkyEntry> entry = iter.next();
            this.chunksToSend.put(entry.getKey(), entry.getValue().bitmask);
            chunksList.add(entry.getValue());
            iter.remove();
        }
        Collections.sort(chunksList);
        final int size = chunksList.size();
        if (size > 64) {
            for (int amount = (size + 64 - 1) / 64, i = 0; i < amount; ++i) {
                final int start = i * 64;
                final int end = Math.min(size, start + 64);
                final List<RelightSkyEntry> sub = chunksList.subList(start, end);
                this.fixSkyLighting(sub);
            }
        }
        else {
            this.fixSkyLighting(chunksList);
        }
    }
    
    public void fill(final byte[] mask, final ChunkHolder<?> iChunk, final int y, final byte reason) {
        if (y >= 16) {
            Arrays.fill(mask, (byte)15);
            return;
        }
        switch (reason) {
            case 2: {
                Arrays.fill(mask, (byte)0);
                break;
            }
            case 1: {
                int index = 0;
                for (int z = 0; z < 16; ++z) {
                    for (int x = 0; x < 16; ++x) {
                        mask[index++] = (byte)iChunk.getSkyLight(x, y, z);
                    }
                }
                break;
            }
        }
    }
    
    private void fixSkyLighting(final List<RelightSkyEntry> sorted) {
        final RelightSkyEntry[] chunks = sorted.toArray(new RelightSkyEntry[sorted.size()]);
        final boolean remove = this.removeFirst;
        BlockVectorSet chunkSet = null;
        if (remove) {
            final BlockVectorSet tmpSet = new BlockVectorSet();
            chunkSet = new BlockVectorSet();
            for (final RelightSkyEntry chunk : chunks) {
                tmpSet.add(chunk.x, 0, chunk.z);
            }
            for (final RelightSkyEntry chunk : chunks) {
                final int x = chunk.x;
                final int z = chunk.z;
                if (tmpSet.contains(x + 1, 0, z) && tmpSet.contains(x - 1, 0, z) && tmpSet.contains(x, 0, z + 1) && tmpSet.contains(x, 0, z - 1)) {
                    chunkSet.add(x, 0, z);
                }
            }
        }
        for (int y = this.maxY; y > this.minY; --y) {
            for (final RelightSkyEntry chunk : chunks) {
                final int layer = y - this.minY >> 4;
                final byte[] mask = chunk.mask;
                final int bx = chunk.x << 4;
                final int bz = chunk.z << 4;
                final ChunkHolder<?> iChunk = this.queue.getOrCreateChunk(chunk.x, chunk.z);
                if (chunk.fix[layer] != 0) {
                    if ((y & 0xF) == 0x0 && layer != 0 && chunk.fix[layer - 1] == 0) {
                        this.fill(mask, iChunk, y, chunk.fix[layer]);
                    }
                }
                else {
                    if (!iChunk.isInit()) {
                        iChunk.init(this.queue, chunk.x, chunk.z);
                    }
                    chunk.smooth = false;
                    if (remove && (y & 0xF) == 0xF && chunkSet.contains(chunk.x, 0, chunk.z)) {
                        iChunk.removeSectionLighting(y >> 4, true);
                    }
                    for (int j = 0; j < 256; ++j) {
                        final int x2 = j & 0xF;
                        final int z2 = j >> 4;
                        byte value = mask[j];
                        final BlockState state = iChunk.getBlock(x2, y, z2);
                        final BlockMaterial material = state.getMaterial();
                        final int opacity = material.getLightOpacity();
                        final int brightness = material.getLightValue();
                        if (brightness > 0 && brightness != iChunk.getEmittedLight(x2, y, z2)) {
                            this.addLightUpdate(bx + x2, y, bz + z2);
                        }
                        switch (value) {
                            case 0: {
                                if (opacity > 1) {
                                    iChunk.setSkyLight(x2, y, z2, 0);
                                    continue;
                                }
                                break;
                            }
                            case 1:
                            case 2:
                            case 3:
                            case 4:
                            case 5:
                            case 6:
                            case 7:
                            case 8:
                            case 9:
                            case 10:
                            case 11:
                            case 12:
                            case 13:
                            case 14: {
                                if (opacity >= value) {
                                    mask[j] = 0;
                                    if (!this.isStairOrTrueTop(state, true) || (!this.isSlabOrTrueValue(state, "top") && !this.isSlabOrTrueValue(state, "double"))) {
                                        iChunk.setSkyLight(x2, y, z2, value);
                                        continue;
                                    }
                                    iChunk.setSkyLight(x2, y, z2, 0);
                                    continue;
                                }
                                else {
                                    if (opacity <= 1) {
                                        final byte[] array4 = mask;
                                        final int n2 = j;
                                        --value;
                                        array4[n2] = value;
                                        break;
                                    }
                                    value = (mask[j] = (byte)Math.max(0, value - opacity));
                                    break;
                                }
                                break;
                            }
                            case 15: {
                                if (opacity > 0) {
                                    value -= (byte)opacity;
                                    mask[j] = value;
                                }
                                if (!this.isStairOrTrueTop(state, true) || (!this.isSlabOrTrueValue(state, "top") && !this.isSlabOrTrueValue(state, "double"))) {
                                    iChunk.setSkyLight(x2, y, z2, value + opacity);
                                    continue;
                                }
                                iChunk.setSkyLight(x2, y, z2, value);
                                continue;
                            }
                        }
                        chunk.smooth = true;
                        iChunk.setSkyLight(x2, y, z2, value);
                    }
                }
            }
            for (final RelightSkyEntry chunk : chunks) {
                if (chunk.smooth) {
                    this.smoothSkyLight(chunk, y, true);
                }
            }
            for (int i = chunks.length - 1; i >= 0; --i) {
                final RelightSkyEntry chunk2 = chunks[i];
                if (chunk2.smooth) {
                    this.smoothSkyLight(chunk2, y, false);
                }
            }
        }
    }
    
    public void smoothSkyLight(final RelightSkyEntry chunk, final int y, final boolean direction) {
        final byte[] mask = chunk.mask;
        final ChunkHolder<?> iChunk = this.queue.getOrCreateChunk(chunk.x, chunk.z);
        if (!iChunk.isInit()) {
            iChunk.init(this.queue, chunk.x, chunk.z);
        }
        if (direction) {
            final ChunkHolder<?> iChunkx = this.queue.getOrCreateChunk(chunk.x - 1, chunk.z);
            final ChunkHolder<?> iChunkz = this.queue.getOrCreateChunk(chunk.x, chunk.z - 1);
            if (!iChunkx.isInit()) {
                iChunkx.init(this.queue, chunk.x - 1, chunk.z);
            }
            if (!iChunkz.isInit()) {
                iChunkz.init(this.queue, chunk.x, chunk.z - 1);
            }
            for (int j = 0; j < 256; ++j) {
                final int x = j & 0xF;
                final int z = j >> 4;
                if (mask[j] < 14) {
                    if (mask[j] != 0 || iChunk.getOpacity(x, y, z) <= 1) {
                        byte value = mask[j];
                        if (x != 0 && z != 0) {
                            if ((value = (byte)Math.max(iChunk.getSkyLight(x - 1, y, z) - 1, value)) < 14) {
                                value = (byte)Math.max(iChunk.getSkyLight(x, y, z - 1) - 1, value);
                            }
                            if (value > mask[j]) {
                                iChunk.setSkyLight(x, y, z, mask[j] = value);
                            }
                        }
                        else if (x == 0 && z == 0) {
                            if ((value = (byte)Math.max(iChunkx.getSkyLight(15, y, z) - 1, value)) < 14) {
                                value = (byte)Math.max(iChunkz.getSkyLight(x, y, 15) - 1, value);
                            }
                            if (value > mask[j]) {
                                iChunk.setSkyLight(x, y, z, mask[j] = value);
                            }
                        }
                        else if (x == 0) {
                            if ((value = (byte)Math.max(iChunkx.getSkyLight(15, y, z) - 1, value)) < 14) {
                                value = (byte)Math.max(iChunk.getSkyLight(x, y, z - 1) - 1, value);
                            }
                            if (value > mask[j]) {
                                iChunk.setSkyLight(x, y, z, mask[j] = value);
                            }
                        }
                        else {
                            if ((value = (byte)Math.max(iChunk.getSkyLight(x - 1, y, z) - 1, value)) < 14) {
                                value = (byte)Math.max(iChunkz.getSkyLight(x, y, 15) - 1, value);
                            }
                            if (value > mask[j]) {
                                iChunk.setSkyLight(x, y, z, mask[j] = value);
                            }
                        }
                    }
                }
            }
        }
        else {
            final ChunkHolder<?> iChunkx = this.queue.getOrCreateChunk(chunk.x + 1, chunk.z);
            final ChunkHolder<?> iChunkz = this.queue.getOrCreateChunk(chunk.x, chunk.z + 1);
            if (!iChunkx.isInit()) {
                iChunkx.init(this.queue, chunk.x - 1, chunk.z);
            }
            if (!iChunkz.isInit()) {
                iChunkz.init(this.queue, chunk.x, chunk.z - 1);
            }
            for (int j = 255; j >= 0; --j) {
                final int x = j & 0xF;
                final int z = j >> 4;
                if (mask[j] < 14) {
                    if (mask[j] != 0 || iChunk.getOpacity(x, y, z) <= 1) {
                        byte value = mask[j];
                        if (x != 15 && z != 15) {
                            if ((value = (byte)Math.max(iChunk.getSkyLight(x + 1, y, z) - 1, value)) < 14) {
                                value = (byte)Math.max(iChunk.getSkyLight(x, y, z + 1) - 1, value);
                            }
                            if (value > mask[j]) {
                                iChunk.setSkyLight(x, y, z, mask[j] = value);
                            }
                        }
                        else if (x == 15 && z == 15) {
                            if ((value = (byte)Math.max(iChunkx.getSkyLight(0, y, z) - 1, value)) < 14) {
                                value = (byte)Math.max(iChunkz.getSkyLight(x, y, 0) - 1, value);
                            }
                            if (value > mask[j]) {
                                iChunk.setSkyLight(x, y, z, mask[j] = value);
                            }
                        }
                        else if (x == 15) {
                            if ((value = (byte)Math.max(iChunkx.getSkyLight(0, y, z) - 1, value)) < 14) {
                                value = (byte)Math.max(iChunk.getSkyLight(x, y, z + 1) - 1, value);
                            }
                            if (value > mask[j]) {
                                iChunk.setSkyLight(x, y, z, mask[j] = value);
                            }
                        }
                        else {
                            if ((value = (byte)Math.max(iChunk.getSkyLight(x + 1, y, z) - 1, value)) < 14) {
                                value = (byte)Math.max(iChunkz.getSkyLight(x, y, 0) - 1, value);
                            }
                            if (value > mask[j]) {
                                iChunk.setSkyLight(x, y, z, mask[j] = value);
                            }
                        }
                    }
                }
            }
        }
    }
    
    static {
        stairDirection = (DirectionalProperty)BlockTypes.SANDSTONE_STAIRS.getProperty("facing");
        stairHalf = (EnumProperty)BlockTypes.SANDSTONE_STAIRS.getProperty("half");
        stairShape = (EnumProperty)BlockTypes.SANDSTONE_STAIRS.getProperty("shape");
        slabHalf = (EnumProperty)BlockTypes.SANDSTONE_SLAB.getProperty("type");
    }
    
    private static class RelightSkyEntry implements Comparable<RelightSkyEntry>
    {
        public final int x;
        public final int z;
        public final byte[] mask;
        public final byte[] fix;
        public int bitmask;
        public boolean smooth;
        
        private RelightSkyEntry(final int x, final int z, final byte[] fix, final int bitmask, final int minY, final int maxY) {
            this.x = x;
            this.z = z;
            final byte[] array = new byte[256];
            Arrays.fill(array, (byte)15);
            this.mask = array;
            this.bitmask = bitmask;
            if (fix == null) {
                Arrays.fill(this.fix = new byte[maxY - minY + 1 >> 4], (byte)0);
            }
            else {
                this.fix = fix;
            }
        }
        
        @Override
        public String toString() {
            return this.x + "," + this.z;
        }
        
        @Override
        public int compareTo(final RelightSkyEntry o) {
            if (o.x < this.x) {
                return 1;
            }
            if (o.x > this.x) {
                return -1;
            }
            if (o.z < this.z) {
                return 1;
            }
            if (o.z > this.z) {
                return -1;
            }
            return 0;
        }
    }
}
