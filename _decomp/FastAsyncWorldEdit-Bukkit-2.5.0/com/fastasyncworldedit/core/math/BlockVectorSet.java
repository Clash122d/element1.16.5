// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.math;

import java.util.Objects;
import java.util.Collection;
import javax.annotation.Nonnull;
import java.util.NoSuchElementException;
import com.sk89q.worldedit.bukkit.fastutil.objects.ObjectIterator;
import java.util.Collections;
import java.util.Iterator;
import com.fastasyncworldedit.core.util.MathMan;
import com.sk89q.worldedit.bukkit.fastutil.objects.ObjectBidirectionalIterator;
import com.sk89q.worldedit.bukkit.fastutil.longs.Long2ObjectMap;
import com.sk89q.worldedit.bukkit.fastutil.longs.Long2ObjectLinkedOpenHashMap;
import com.fastasyncworldedit.core.util.collection.BlockVector3Set;
import com.sk89q.worldedit.math.BlockVector3;
import java.util.AbstractCollection;

public class BlockVectorSet extends AbstractCollection<BlockVector3> implements BlockVector3Set
{
    private final Long2ObjectLinkedOpenHashMap<LocalBlockVectorSet> localSets;
    
    public BlockVectorSet() {
        this.localSets = new Long2ObjectLinkedOpenHashMap<LocalBlockVectorSet>(4);
    }
    
    @Override
    public int size() {
        int size = 0;
        for (final Long2ObjectMap.Entry<LocalBlockVectorSet> entry : this.localSets.long2ObjectEntrySet()) {
            size += entry.getValue().size();
        }
        return size;
    }
    
    public BlockVector3 get(final int index) {
        int count = 0;
        for (final Long2ObjectMap.Entry<LocalBlockVectorSet> entry : this.localSets.long2ObjectEntrySet()) {
            final LocalBlockVectorSet set = entry.getValue();
            final int size = set.size();
            final int newSize = count + size;
            if (newSize > index) {
                final int localIndex = index - count;
                final MutableBlockVector3 pos = set.getIndex(localIndex);
                if (pos != null) {
                    final long triple = entry.getLongKey();
                    final int cx = (int)MathMan.untripleWorldCoordX(triple);
                    final int cy = (int)MathMan.untripleWorldCoordY(triple);
                    final int cz = (int)MathMan.untripleWorldCoordZ(triple);
                    pos.mutX((cx << 11) + pos.getBlockX());
                    pos.mutY((cy << 9) + pos.getBlockY());
                    pos.mutZ((cz << 11) + pos.getBlockZ());
                    return pos.toImmutable();
                }
            }
            count += newSize;
        }
        return null;
    }
    
    @Override
    public boolean isEmpty() {
        for (final Long2ObjectMap.Entry<LocalBlockVectorSet> entry : this.localSets.long2ObjectEntrySet()) {
            if (!entry.getValue().isEmpty()) {
                return false;
            }
        }
        return true;
    }
    
    @Override
    public boolean contains(final int x, final int y, final int z) {
        final int indexedY = y + 128 >> 9;
        final long triple = MathMan.tripleWorldCoord(x >> 11, indexedY, z >> 11);
        final LocalBlockVectorSet localMap = this.localSets.get(triple);
        return localMap != null && localMap.contains(x & 0x7FF, (y + 128 & 0x1FF) - 128, z & 0x7FF);
    }
    
    @Override
    public boolean contains(final Object o) {
        if (o instanceof final BlockVector3 v) {
            return this.contains(v.getBlockX(), v.getBlockY(), v.getBlockZ());
        }
        return false;
    }
    
    @Nonnull
    @Override
    public Iterator<BlockVector3> iterator() {
        final ObjectIterator<Long2ObjectMap.Entry<LocalBlockVectorSet>> entries = (ObjectIterator<Long2ObjectMap.Entry<LocalBlockVectorSet>>)this.localSets.long2ObjectEntrySet().iterator();
        if (!entries.hasNext()) {
            return Collections.emptyIterator();
        }
        return new Iterator<BlockVector3>() {
            Long2ObjectMap.Entry<LocalBlockVectorSet> entry = (Long2ObjectMap.Entry)entries.next();
            Iterator<BlockVector3> entryIter = this.entry.getValue().iterator();
            final MutableBlockVector3 mutable = new MutableBlockVector3();
            
            @Override
            public void remove() {
                this.entryIter.remove();
            }
            
            @Override
            public boolean hasNext() {
                return this.entryIter.hasNext() || entries.hasNext();
            }
            
            @Override
            public BlockVector3 next() {
                while (!this.entryIter.hasNext()) {
                    if (!entries.hasNext()) {
                        throw new NoSuchElementException("End of iterator");
                    }
                    this.entry = (Long2ObjectMap.Entry)entries.next();
                    this.entryIter = this.entry.getValue().iterator();
                }
                final BlockVector3 localPos = this.entryIter.next();
                final long triple = this.entry.getLongKey();
                final int cx = (int)MathMan.untripleWorldCoordX(triple);
                final int cy = (int)MathMan.untripleWorldCoordY(triple);
                final int cz = (int)MathMan.untripleWorldCoordZ(triple);
                return this.mutable.setComponents((cx << 11) + localPos.getBlockX(), (cy << 9) + localPos.getBlockY(), (cz << 11) + localPos.getBlockZ());
            }
        };
    }
    
    @Override
    public boolean add(final BlockVector3 vector) {
        return this.add(vector.getBlockX(), vector.getBlockY(), vector.getBlockZ());
    }
    
    @Override
    public boolean add(final int x, final int y, final int z) {
        final int indexedY = y + 128 >> 9;
        final long triple = MathMan.tripleWorldCoord(x >> 11, indexedY, z >> 11);
        LocalBlockVectorSet localMap = this.localSets.get(triple);
        if (localMap == null) {
            localMap = new LocalBlockVectorSet();
            localMap.setOffset(1024, 1024);
            this.localSets.put(triple, localMap);
        }
        return localMap.add(x & 0x7FF, (y + 128 & 0x1FF) - 128, z & 0x7FF);
    }
    
    public boolean remove(final int x, final int y, final int z) {
        final int pair = MathMan.pair((short)(x >> 11), (short)(z >> 11));
        final LocalBlockVectorSet localMap = this.localSets.get(pair);
        if (localMap != null && localMap.remove(x & 0x7FF, y, z & 0x7FF)) {
            if (localMap.isEmpty()) {
                this.localSets.remove(pair);
            }
            return true;
        }
        return false;
    }
    
    @Override
    public boolean remove(final Object o) {
        if (o instanceof final BlockVector3 v) {
            return this.remove(v.getBlockX(), v.getBlockY(), v.getBlockZ());
        }
        return false;
    }
    
    @Override
    public boolean containsAll(final Collection<?> c) {
        for (final Object o : c) {
            if (!this.contains(o)) {
                return false;
            }
        }
        return true;
    }
    
    @Override
    public boolean addAll(final Collection<? extends BlockVector3> c) {
        boolean result = false;
        for (final BlockVector3 v : c) {
            result |= this.add(v);
        }
        return result;
    }
    
    @Override
    public boolean retainAll(@Nonnull final Collection<?> c) {
        Objects.requireNonNull(c);
        boolean modified = false;
        final Iterator<BlockVector3> it = this.iterator();
        while (it.hasNext()) {
            if (!c.contains(it.next())) {
                it.remove();
                modified = true;
            }
        }
        return modified;
    }
    
    @Override
    public boolean removeAll(final Collection<?> c) {
        boolean result = false;
        for (final Object o : c) {
            result |= this.remove(o);
        }
        return result;
    }
    
    @Override
    public void clear() {
        this.localSets.clear();
    }
}
