// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.internal.util;

import java.util.concurrent.Executors;
import com.google.common.util.concurrent.ThreadFactoryBuilder;
import com.sk89q.worldedit.math.BitMath;
import java.util.Arrays;
import java.util.Iterator;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.ArrayList;
import java.util.ListIterator;
import java.util.List;
import com.sk89q.worldedit.math.BlockVector3;
import java.util.concurrent.ExecutorService;

public class RegionOptimizedVectorSorter
{
    private static final int CHUNK_Z_SHIFT = 20;
    private static final int CHUNK_X_SHIFT = 25;
    private static final int REGION_Z_SHIFT = 30;
    private static final int REGION_X_SHIFT = 47;
    private static final long REGION_X_MASK;
    private static final long REGION_Z_MASK;
    private static final long CHUNK_X_MASK;
    private static final long CHUNK_Z_MASK;
    private static final int Y_MAX;
    private static final long FLIP_REGION_X_SIGN = Long.MIN_VALUE;
    private static final long FLIP_REGION_Z_SIGN = 70368744177664L;
    private static final int NUMBER_OF_BITS = 64;
    private static final int BITS_PER_SORT = 16;
    private static final int MAX_FOR_BPS = 65536;
    private static final int MASK_FOR_BPS = 65535;
    private static final int NUMBER_OF_SORTS = 4;
    private static final int NUMBER_OF_CORES;
    static int PARALLELISM_THRESHOLD;
    private static final ExecutorService SORT_SVC;
    
    private static long key(final BlockVector3 elem) {
        final long x = elem.getX();
        final long z = elem.getZ();
        return ((x << 38 & RegionOptimizedVectorSorter.REGION_X_MASK) ^ Long.MIN_VALUE) | ((z << 21 & RegionOptimizedVectorSorter.REGION_Z_MASK) ^ 0x400000000000L) | (x << 21 & RegionOptimizedVectorSorter.CHUNK_X_MASK) | (z << 16 & RegionOptimizedVectorSorter.CHUNK_Z_MASK) | (long)(RegionOptimizedVectorSorter.Y_MAX - elem.getY());
    }
    
    public static void sort(final List<BlockVector3> vectors) {
        sort(vectors.size() >= RegionOptimizedVectorSorter.PARALLELISM_THRESHOLD, vectors);
    }
    
    public static void sort(final boolean parallel, final List<BlockVector3> vectors) {
        final int size = vectors.size();
        if (size == 0 || size == 1) {
            return;
        }
        BlockVector3[] source = vectors.toArray(new BlockVector3[0]);
        final BlockVector3[] sorted = new BlockVector3[size];
        source = (parallel ? parallelSort(source, size, sorted) : serialSort(source, size, sorted));
        final ListIterator<BlockVector3> it = vectors.listIterator();
        for (final BlockVector3 blockVector3 : source) {
            it.next();
            it.set(blockVector3);
        }
    }
    
    private static BlockVector3[] parallelSort(BlockVector3[] source, final int size, BlockVector3[] sorted) {
        final int[][] counts = new int[RegionOptimizedVectorSorter.NUMBER_OF_CORES][65536];
        final int[] finalCounts = new int[65536];
        final int[] keys = new int[size];
        final List<Future<int[]>> tasks = new ArrayList<Future<int[]>>(RegionOptimizedVectorSorter.NUMBER_OF_CORES);
        final int kStep = (size + RegionOptimizedVectorSorter.NUMBER_OF_CORES - 1) / RegionOptimizedVectorSorter.NUMBER_OF_CORES;
        for (int p = 0; p < 4; ++p) {
            final BlockVector3[] currentSource = source;
            final int shift = 16 * p;
            for (int c = 0; c < RegionOptimizedVectorSorter.NUMBER_OF_CORES; ++c) {
                final int[] localCounts = counts[c];
                final int kStart = kStep * c;
                final int kEnd = Math.min(kStart + kStep, size);
                tasks.add(RegionOptimizedVectorSorter.SORT_SVC.submit(() -> {
                    for (int j = kStart; j < kEnd; ++j) {
                        final int k = (int)(key(currentSource[j]) >>> shift) & 0xFFFF;
                        keys[j] = k;
                        final int n2;
                        ++localCounts[n2];
                    }
                    return localCounts;
                }));
            }
            for (final Future<int[]> task : tasks) {
                try {
                    task.get();
                }
                catch (final InterruptedException e) {
                    Thread.currentThread().interrupt();
                    throw new IllegalStateException(e);
                }
                catch (final ExecutionException e2) {
                    throw new RuntimeException(e2);
                }
            }
            for (int c = 0; c < RegionOptimizedVectorSorter.NUMBER_OF_CORES; ++c) {
                final int[] localCounts = counts[c];
                for (int i = 0; i < 65536; ++i) {
                    final int[] array = finalCounts;
                    final int n = i;
                    array[n] += localCounts[i];
                    localCounts[i] = 0;
                }
            }
            tasks.clear();
            copyByCounts(size, source, sorted, keys, finalCounts);
            final BlockVector3[] temp = source;
            source = sorted;
            sorted = temp;
        }
        return source;
    }
    
    private static BlockVector3[] serialSort(BlockVector3[] source, final int size, BlockVector3[] sorted) {
        final int[] counts = new int[65536];
        final int[] keys = new int[size];
        for (int p = 0; p < 4; ++p) {
            for (int i = 0; i < size; ++i) {
                final int k = (int)(key(source[i]) >>> 16 * p) & 0xFFFF;
                keys[i] = k;
                final int[] array = counts;
                final int n = k;
                ++array[n];
            }
            copyByCounts(size, source, sorted, keys, counts);
            final BlockVector3[] temp = source;
            source = sorted;
            sorted = temp;
        }
        return source;
    }
    
    private static void copyByCounts(final int size, final BlockVector3[] source, final BlockVector3[] sorted, final int[] keys, final int[] finalCounts) {
        int lastCount = finalCounts[0];
        for (int i = 1; i < 65536; ++i) {
            final int n = i;
            final int n2 = finalCounts[n] + lastCount;
            finalCounts[n] = n2;
            lastCount = n2;
        }
        for (int i = size - 1; i >= 0; --i) {
            final int n3;
            final int key = n3 = keys[i];
            final int n4 = finalCounts[n3] - 1;
            finalCounts[n3] = n4;
            final int count = n4;
            sorted[count] = source[i];
        }
        Arrays.fill(finalCounts, 0);
    }
    
    private RegionOptimizedVectorSorter() {
    }
    
    static {
        REGION_X_MASK = (long)BitMath.mask(17) << 47;
        REGION_Z_MASK = (long)BitMath.mask(17) << 30;
        CHUNK_X_MASK = (long)BitMath.mask(5) << 25;
        CHUNK_Z_MASK = (long)BitMath.mask(5) << 20;
        Y_MAX = BitMath.mask(20);
        NUMBER_OF_CORES = Runtime.getRuntime().availableProcessors();
        if (RegionOptimizedVectorSorter.NUMBER_OF_CORES == 1) {
            RegionOptimizedVectorSorter.PARALLELISM_THRESHOLD = Integer.MAX_VALUE;
        }
        else {
            RegionOptimizedVectorSorter.PARALLELISM_THRESHOLD = 200000;
        }
        SORT_SVC = Executors.newFixedThreadPool(Runtime.getRuntime().availableProcessors(), new ThreadFactoryBuilder().setDaemon(true).setNameFormat("worldedit-sort-svc-%d").build());
    }
}
