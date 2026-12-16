// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.protection;

import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import com.sk89q.worldguard.LocalPlayer;
import com.sk89q.worldguard.protection.flags.MapFlag;
import java.util.Collection;
import com.sk89q.worldguard.protection.flags.Flag;
import com.sk89q.worldguard.protection.flags.StateFlag;
import com.sk89q.worldguard.protection.association.RegionAssociable;
import com.google.common.base.Preconditions;
import com.sk89q.worldguard.protection.util.NormativeOrders;
import javax.annotation.Nullable;
import java.util.Set;
import com.sk89q.worldguard.protection.regions.ProtectedRegion;
import java.util.List;

public class RegionResultSet extends AbstractRegionSet
{
    private final List<ProtectedRegion> applicable;
    private final FlagValueCalculator flagValueCalculator;
    @Nullable
    private Set<ProtectedRegion> regionSet;
    
    public RegionResultSet(final List<ProtectedRegion> applicable, @Nullable final ProtectedRegion globalRegion) {
        this(applicable, globalRegion, false);
    }
    
    public RegionResultSet(final Set<ProtectedRegion> applicable, @Nullable final ProtectedRegion globalRegion) {
        this(NormativeOrders.fromSet(applicable), globalRegion, true);
        this.regionSet = applicable;
    }
    
    public RegionResultSet(final List<ProtectedRegion> applicable, @Nullable final ProtectedRegion globalRegion, final boolean sorted) {
        Preconditions.checkNotNull((Object)applicable);
        if (!sorted) {
            NormativeOrders.sort(applicable);
        }
        this.applicable = applicable;
        this.flagValueCalculator = new FlagValueCalculator(applicable, globalRegion);
    }
    
    @Override
    public boolean isVirtual() {
        return false;
    }
    
    @Nullable
    @Override
    public StateFlag.State queryState(@Nullable final RegionAssociable subject, final StateFlag... flags) {
        return this.flagValueCalculator.queryState(subject, flags);
    }
    
    @Nullable
    @Override
    public <V> V queryValue(@Nullable final RegionAssociable subject, final Flag<V> flag) {
        return this.flagValueCalculator.queryValue(subject, flag);
    }
    
    @Override
    public <V> Collection<V> queryAllValues(@Nullable final RegionAssociable subject, final Flag<V> flag) {
        return this.flagValueCalculator.queryAllValues(subject, flag);
    }
    
    @Nullable
    @Override
    public <V, K> V queryMapValue(@Nullable final RegionAssociable subject, final MapFlag<K, V> flag, final K key) {
        return this.flagValueCalculator.queryMapValue(subject, flag, key, null);
    }
    
    @Nullable
    @Override
    public <V, K> V queryMapValue(@Nullable final RegionAssociable subject, final MapFlag<K, V> flag, final K key, final Flag<V> fallback) {
        return this.flagValueCalculator.queryMapValue(subject, flag, key, fallback);
    }
    
    @Override
    public boolean isOwnerOfAll(final LocalPlayer player) {
        Preconditions.checkNotNull((Object)player);
        for (final ProtectedRegion region : this.applicable) {
            if (!region.isOwner(player)) {
                return false;
            }
        }
        return true;
    }
    
    @Override
    public boolean isMemberOfAll(final LocalPlayer player) {
        Preconditions.checkNotNull((Object)player);
        for (final ProtectedRegion region : this.applicable) {
            if (!region.isMember(player)) {
                return false;
            }
        }
        return true;
    }
    
    @Override
    public int size() {
        return this.applicable.size();
    }
    
    @Override
    public Set<ProtectedRegion> getRegions() {
        if (this.regionSet != null) {
            return this.regionSet;
        }
        return this.regionSet = Collections.unmodifiableSet((Set<? extends ProtectedRegion>)new HashSet<ProtectedRegion>(this.applicable));
    }
    
    @Override
    public Iterator<ProtectedRegion> iterator() {
        return this.applicable.iterator();
    }
    
    public static RegionResultSet fromSortedList(final List<ProtectedRegion> regions, @Nullable final ProtectedRegion globalRegion) {
        return new RegionResultSet(regions, globalRegion, true);
    }
}
