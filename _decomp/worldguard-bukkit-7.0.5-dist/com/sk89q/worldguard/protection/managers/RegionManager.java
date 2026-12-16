// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.protection.managers;

import java.util.concurrent.atomic.AtomicInteger;
import com.sk89q.worldguard.protection.managers.index.RegionIndex;
import java.util.concurrent.atomic.AtomicBoolean;
import com.sk89q.worldguard.LocalPlayer;
import java.util.ArrayList;
import java.util.List;
import com.sk89q.worldguard.protection.RegionResultSet;
import java.util.function.Predicate;
import com.sk89q.worldguard.protection.util.RegionCollectionConsumer;
import com.google.common.collect.Sets;
import com.sk89q.worldguard.protection.ApplicableRegionSet;
import com.sk89q.worldedit.math.BlockVector3;
import javax.annotation.Nullable;
import java.util.Collections;
import com.sk89q.worldguard.util.Normal;
import java.util.HashMap;
import java.util.Map;
import com.sk89q.worldedit.math.BlockVector2;
import com.sk89q.worldguard.protection.managers.storage.DifferenceSaveException;
import java.util.HashSet;
import com.sk89q.worldguard.protection.managers.storage.StorageException;
import java.util.Iterator;
import java.util.Set;
import java.util.Collection;
import com.sk89q.worldguard.protection.regions.ProtectedRegion;
import com.google.common.base.Preconditions;
import com.sk89q.worldguard.protection.flags.registry.FlagRegistry;
import com.sk89q.worldguard.protection.managers.index.ConcurrentRegionIndex;
import java.util.function.Function;
import com.sk89q.worldguard.protection.managers.storage.RegionDatabase;

public final class RegionManager
{
    private final RegionDatabase store;
    private final Function<String, ? extends ConcurrentRegionIndex> indexFactory;
    private final FlagRegistry flagRegistry;
    private ConcurrentRegionIndex index;
    
    public RegionManager(final RegionDatabase store, final Function<String, ? extends ConcurrentRegionIndex> indexFactory, final FlagRegistry flagRegistry) {
        Preconditions.checkNotNull((Object)store);
        Preconditions.checkNotNull((Object)indexFactory);
        Preconditions.checkNotNull((Object)flagRegistry, (Object)"flagRegistry");
        this.store = store;
        this.indexFactory = indexFactory;
        this.index = (ConcurrentRegionIndex)indexFactory.apply(store.getName());
        this.flagRegistry = flagRegistry;
    }
    
    public String getName() {
        return this.store.getName();
    }
    
    public void load() throws StorageException {
        final Set<ProtectedRegion> regions = this.store.loadAll(this.flagRegistry);
        for (final ProtectedRegion region : regions) {
            region.setDirty(false);
        }
        this.setRegions(regions);
    }
    
    public void save() throws StorageException {
        this.index.setDirty(false);
        this.store.saveAll(new HashSet<ProtectedRegion>(this.getFilteredValuesCopy()));
    }
    
    public boolean saveChanges() throws StorageException {
        final RegionDifference diff = this.index.getAndClearDifference();
        boolean successful = false;
        try {
            if (diff.containsChanges()) {
                try {
                    this.store.saveChanges(diff);
                }
                catch (final DifferenceSaveException e) {
                    this.save();
                }
                successful = true;
                return true;
            }
            successful = true;
            return false;
        }
        finally {
            if (!successful) {
                this.index.setDirty(diff);
            }
        }
    }
    
    public void loadChunk(final BlockVector2 position) {
        this.index.bias(position);
    }
    
    public void loadChunks(final Collection<BlockVector2> positions) {
        this.index.biasAll(positions);
    }
    
    public void unloadChunk(final BlockVector2 position) {
        this.index.forget(position);
    }
    
    public Map<String, ProtectedRegion> getRegions() {
        final Map<String, ProtectedRegion> map = new HashMap<String, ProtectedRegion>();
        for (final ProtectedRegion region : this.index.values()) {
            map.put(Normal.normalize(region.getId()), region);
        }
        return Collections.unmodifiableMap((Map<? extends String, ? extends ProtectedRegion>)map);
    }
    
    public void setRegions(final Map<String, ProtectedRegion> regions) {
        Preconditions.checkNotNull((Object)regions);
        this.setRegions(regions.values());
    }
    
    public void setRegions(final Collection<ProtectedRegion> regions) {
        Preconditions.checkNotNull((Object)regions);
        final ConcurrentRegionIndex newIndex = (ConcurrentRegionIndex)this.indexFactory.apply(this.getName());
        newIndex.addAll(regions);
        newIndex.getAndClearDifference();
        this.index = newIndex;
    }
    
    public void addRegion(final ProtectedRegion region) {
        Preconditions.checkNotNull((Object)region);
        this.index.add(region);
    }
    
    public boolean hasRegion(final String id) {
        return this.index.contains(id);
    }
    
    @Nullable
    public ProtectedRegion getRegion(final String id) {
        Preconditions.checkNotNull((Object)id);
        return this.index.get(id);
    }
    
    @Nullable
    @Deprecated
    public ProtectedRegion matchRegion(final String pattern) {
        return this.getRegion(pattern);
    }
    
    @Nullable
    public Set<ProtectedRegion> removeRegion(final String id) {
        return this.removeRegion(id, RemovalStrategy.REMOVE_CHILDREN);
    }
    
    @Nullable
    public Set<ProtectedRegion> removeRegion(final String id, final RemovalStrategy strategy) {
        return this.index.remove(id, strategy);
    }
    
    public ApplicableRegionSet getApplicableRegions(final BlockVector3 position) {
        Preconditions.checkNotNull((Object)position);
        final Set<ProtectedRegion> regions = Sets.newHashSet();
        this.index.applyContaining(position, (Predicate<ProtectedRegion>)new RegionCollectionConsumer(regions, true));
        return new RegionResultSet(regions, this.index.get("__global__"));
    }
    
    public ApplicableRegionSet getApplicableRegions(final ProtectedRegion region) {
        Preconditions.checkNotNull((Object)region);
        final Set<ProtectedRegion> regions = Sets.newHashSet();
        this.index.applyIntersecting(region, (Predicate<ProtectedRegion>)new RegionCollectionConsumer(regions, true));
        return new RegionResultSet(regions, this.index.get("__global__"));
    }
    
    public List<String> getApplicableRegionsIDs(final BlockVector3 position) {
        Preconditions.checkNotNull((Object)position);
        final List<String> names = new ArrayList<String>();
        this.index.applyContaining(position, region -> names.add(region.getId()));
        return names;
    }
    
    public boolean overlapsUnownedRegion(final ProtectedRegion region, final LocalPlayer player) {
        Preconditions.checkNotNull((Object)region);
        Preconditions.checkNotNull((Object)player);
        final RegionIndex index = this.index;
        final AtomicBoolean overlapsUnowned = new AtomicBoolean();
        index.applyIntersecting(region, test -> {
            if (!test.getOwners().contains(player)) {
                overlapsUnowned.set(true);
                return false;
            }
            else {
                return true;
            }
        });
        return overlapsUnowned.get();
    }
    
    public int size() {
        return this.index.size();
    }
    
    public int getRegionCountOfPlayer(final LocalPlayer player) {
        Preconditions.checkNotNull((Object)player);
        final AtomicInteger count = new AtomicInteger();
        this.index.apply(test -> {
            if (test.getOwners().contains(player)) {
                count.incrementAndGet();
            }
            return true;
        });
        return count.get();
    }
    
    private List<ProtectedRegion> getFilteredValuesCopy() {
        final List<ProtectedRegion> filteredValues = new ArrayList<ProtectedRegion>();
        for (final ProtectedRegion region : this.index.values()) {
            if (!region.isTransient()) {
                filteredValues.add(region);
            }
        }
        return filteredValues;
    }
}
