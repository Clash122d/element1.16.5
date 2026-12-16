// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.protection.managers.index;

import java.util.function.Function;
import java.util.Collections;
import com.sk89q.worldguard.protection.managers.RegionDifference;
import com.sk89q.worldedit.math.BlockVector3;
import java.util.function.Predicate;
import javax.annotation.Nullable;
import com.sk89q.worldguard.protection.managers.RemovalStrategy;
import com.sk89q.worldedit.math.BlockVector2;
import java.util.Iterator;
import java.util.Collection;
import com.sk89q.worldguard.util.Normal;
import com.google.common.base.Preconditions;
import java.util.HashSet;
import java.util.concurrent.ConcurrentHashMap;
import java.util.Set;
import com.sk89q.worldguard.protection.regions.ProtectedRegion;
import java.util.concurrent.ConcurrentMap;

public class HashMapIndex extends AbstractRegionIndex implements ConcurrentRegionIndex
{
    private final ConcurrentMap<String, ProtectedRegion> regions;
    private Set<ProtectedRegion> removed;
    private final Object lock;
    
    public HashMapIndex() {
        this.regions = new ConcurrentHashMap<String, ProtectedRegion>();
        this.removed = new HashSet<ProtectedRegion>();
        this.lock = new Object();
    }
    
    protected void rebuildIndex() {
    }
    
    private void performAdd(final ProtectedRegion region) {
        Preconditions.checkNotNull((Object)region);
        region.setDirty(true);
        synchronized (this.lock) {
            final String normalId = Normal.normalize(region.getId());
            final ProtectedRegion existing = this.regions.get(normalId);
            if (existing != null && !existing.getId().equals(region.getId())) {
                this.removed.add(existing);
            }
            this.regions.put(normalId, region);
            this.removed.remove(region);
            final ProtectedRegion parent = region.getParent();
            if (parent != null) {
                this.performAdd(parent);
            }
        }
    }
    
    @Override
    public void addAll(final Collection<ProtectedRegion> regions) {
        Preconditions.checkNotNull((Object)regions);
        synchronized (this.lock) {
            for (final ProtectedRegion region : regions) {
                this.performAdd(region);
            }
            this.rebuildIndex();
        }
    }
    
    @Override
    public void bias(final BlockVector2 chunkPosition) {
    }
    
    @Override
    public void biasAll(final Collection<BlockVector2> chunkPositions) {
    }
    
    @Override
    public void forget(final BlockVector2 chunkPosition) {
    }
    
    @Override
    public void forgetAll() {
    }
    
    @Override
    public void add(final ProtectedRegion region) {
        synchronized (this.lock) {
            this.performAdd(region);
            this.rebuildIndex();
        }
    }
    
    @Override
    public Set<ProtectedRegion> remove(final String id, final RemovalStrategy strategy) {
        Preconditions.checkNotNull((Object)id);
        Preconditions.checkNotNull((Object)strategy);
        final Set<ProtectedRegion> removedSet = new HashSet<ProtectedRegion>();
        synchronized (this.lock) {
            final ProtectedRegion removed = this.regions.remove(Normal.normalize(id));
            if (removed != null) {
                removedSet.add(removed);
                while (true) {
                    final int lastSize = removedSet.size();
                    final Iterator<ProtectedRegion> it = this.regions.values().iterator();
                    while (it.hasNext()) {
                        final ProtectedRegion current = it.next();
                        final ProtectedRegion parent = current.getParent();
                        if (parent != null && removedSet.contains(parent)) {
                            switch (strategy) {
                                case REMOVE_CHILDREN: {
                                    removedSet.add(current);
                                    it.remove();
                                    continue;
                                }
                                case UNSET_PARENT_IN_CHILDREN: {
                                    current.clearParent();
                                    continue;
                                }
                            }
                        }
                    }
                    if (strategy == RemovalStrategy.UNSET_PARENT_IN_CHILDREN) {
                        break;
                    }
                    if (removedSet.size() == lastSize) {
                        break;
                    }
                }
            }
            this.removed.addAll(removedSet);
            this.rebuildIndex();
        }
        return removedSet;
    }
    
    @Override
    public boolean contains(final String id) {
        return this.regions.containsKey(Normal.normalize(id));
    }
    
    @Nullable
    @Override
    public ProtectedRegion get(final String id) {
        return this.regions.get(Normal.normalize(id));
    }
    
    @Override
    public void apply(final Predicate<ProtectedRegion> consumer) {
        for (final ProtectedRegion region : this.regions.values()) {
            if (!consumer.test(region)) {
                break;
            }
        }
    }
    
    @Override
    public void applyContaining(final BlockVector3 position, final Predicate<ProtectedRegion> consumer) {
        this.apply(region -> !region.contains(position) || consumer.test(region));
    }
    
    @Override
    public void applyIntersecting(final ProtectedRegion region, final Predicate<ProtectedRegion> consumer) {
        for (final ProtectedRegion found : region.getIntersectingRegions(this.regions.values())) {
            if (!consumer.test(found)) {
                break;
            }
        }
    }
    
    @Override
    public int size() {
        return this.regions.size();
    }
    
    @Override
    public RegionDifference getAndClearDifference() {
        synchronized (this.lock) {
            final Set<ProtectedRegion> changed = new HashSet<ProtectedRegion>();
            final Set<ProtectedRegion> removed = this.removed;
            for (final ProtectedRegion region : this.regions.values()) {
                if (region.isDirty()) {
                    changed.add(region);
                    region.setDirty(false);
                }
            }
            this.removed = new HashSet<ProtectedRegion>();
            return new RegionDifference(changed, removed);
        }
    }
    
    @Override
    public void setDirty(final RegionDifference difference) {
        synchronized (this.lock) {
            for (final ProtectedRegion changed : difference.getChanged()) {
                changed.setDirty(true);
            }
            this.removed.addAll(difference.getRemoved());
        }
    }
    
    @Override
    public Collection<ProtectedRegion> values() {
        return Collections.unmodifiableCollection(this.regions.values());
    }
    
    @Override
    public boolean isDirty() {
        synchronized (this.lock) {
            if (!this.removed.isEmpty()) {
                return true;
            }
            for (final ProtectedRegion region : this.regions.values()) {
                if (region.isDirty()) {
                    return true;
                }
            }
        }
        return false;
    }
    
    @Override
    public void setDirty(final boolean dirty) {
        synchronized (this.lock) {
            if (!dirty) {
                this.removed.clear();
            }
            for (final ProtectedRegion region : this.regions.values()) {
                region.setDirty(dirty);
            }
        }
    }
    
    public static final class Factory implements Function<String, HashMapIndex>
    {
        @Override
        public HashMapIndex apply(final String name) {
            return new HashMapIndex();
        }
    }
}
