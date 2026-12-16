// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.util;

import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.Iterator;
import com.fastasyncworldedit.core.configuration.Settings;
import java.util.Queue;
import java.util.concurrent.atomic.AtomicBoolean;

public class MemUtil
{
    private static final AtomicBoolean memory;
    private static final Queue<Runnable> memoryLimitedTasks;
    private static final Queue<Runnable> memoryPlentifulTasks;
    
    public static boolean isMemoryFree() {
        return !MemUtil.memory.get();
    }
    
    public static boolean isMemoryLimited() {
        return MemUtil.memory.get();
    }
    
    public static boolean isMemoryLimitedSlow() {
        if (MemUtil.memory.get()) {
            System.gc();
            System.gc();
            calculateMemory();
            return MemUtil.memory.get();
        }
        return false;
    }
    
    public static long getUsedBytes() {
        return Runtime.getRuntime().totalMemory() - Runtime.getRuntime().freeMemory();
    }
    
    public static long getFreeBytes() {
        return Runtime.getRuntime().maxMemory() - getUsedBytes();
    }
    
    public static int calculateMemory() {
        final long heapSize = Runtime.getRuntime().totalMemory();
        final long heapMaxSize = Runtime.getRuntime().maxMemory();
        if (heapSize < heapMaxSize) {
            return Integer.MAX_VALUE;
        }
        final long heapFreeSize = Runtime.getRuntime().freeMemory();
        final int size = (int)(heapFreeSize * 100L / heapMaxSize);
        if (size > 100 - Settings.settings().MAX_MEMORY_PERCENT) {
            memoryPlentifulTask();
            return Integer.MAX_VALUE;
        }
        return size;
    }
    
    public static void addMemoryLimitedTask(final Runnable run) {
        if (run != null) {
            MemUtil.memoryLimitedTasks.add(run);
        }
    }
    
    public static void addMemoryPlentifulTask(final Runnable run) {
        if (run != null) {
            MemUtil.memoryPlentifulTasks.add(run);
        }
    }
    
    public static void memoryLimitedTask() {
        System.gc();
        System.gc();
        for (final Runnable task : MemUtil.memoryLimitedTasks) {
            task.run();
        }
        MemUtil.memory.set(true);
    }
    
    public static void memoryPlentifulTask() {
        for (final Runnable task : MemUtil.memoryPlentifulTasks) {
            task.run();
        }
        MemUtil.memory.set(false);
    }
    
    static {
        memory = new AtomicBoolean(false);
        memoryLimitedTasks = new ConcurrentLinkedQueue<Runnable>();
        memoryPlentifulTasks = new ConcurrentLinkedQueue<Runnable>();
    }
}
