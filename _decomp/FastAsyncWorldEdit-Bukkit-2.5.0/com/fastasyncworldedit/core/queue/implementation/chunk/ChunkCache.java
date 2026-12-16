// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.queue.implementation.chunk;

import com.sk89q.worldedit.bukkit.fastutil.objects.ObjectIterator;
import com.sk89q.worldedit.bukkit.fastutil.longs.Long2ObjectMap;
import com.fastasyncworldedit.core.util.MathMan;
import java.lang.ref.WeakReference;
import com.sk89q.worldedit.bukkit.fastutil.longs.Long2ObjectLinkedOpenHashMap;
import com.fastasyncworldedit.core.queue.IChunkCache;
import com.fastasyncworldedit.core.queue.Trimable;

public class ChunkCache<T extends Trimable> implements IChunkCache<T>
{
    protected final Long2ObjectLinkedOpenHashMap<WeakReference<T>> getCache;
    private final IChunkCache<T> delegate;
    
    public ChunkCache(final IChunkCache<T> delegate) {
        this.getCache = new Long2ObjectLinkedOpenHashMap<WeakReference<T>>();
        this.delegate = delegate;
    }
    
    @Override
    public synchronized T get(final int x, final int z) {
        final long pair = MathMan.pairInt(x, z);
        final WeakReference<T> ref = this.getCache.get(pair);
        if (ref != null) {
            final T blocks = ref.get();
            if (blocks != null) {
                return blocks;
            }
        }
        final T blocks = this.newChunk(x, z);
        this.getCache.put(pair, new WeakReference<T>(blocks));
        return blocks;
    }
    
    public T newChunk(final int chunkX, final int chunkZ) {
        return this.delegate.get(chunkX, chunkZ);
    }
    
    @Override
    public synchronized boolean trim(final boolean aggressive) {
        if (this.getCache.isEmpty()) {
            return true;
        }
        boolean result = true;
        final ObjectIterator<Long2ObjectMap.Entry<WeakReference<T>>> iter = this.getCache.long2ObjectEntrySet().fastIterator();
        while (iter.hasNext()) {
            final Long2ObjectMap.Entry<WeakReference<T>> entry = iter.next();
            final WeakReference<T> value = entry.getValue();
            final T igb = value.get();
            if (igb == null) {
                iter.remove();
            }
            else {
                result = false;
                if (!aggressive) {
                    return false;
                }
                synchronized (igb) {
                    igb.trim(true);
                }
            }
        }
        return result;
    }
}
