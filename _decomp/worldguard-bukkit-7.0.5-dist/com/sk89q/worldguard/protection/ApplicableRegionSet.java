// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.protection;

import java.util.Set;
import com.sk89q.worldguard.LocalPlayer;
import java.util.Collection;
import com.sk89q.worldguard.protection.flags.MapFlag;
import com.sk89q.worldguard.protection.flags.Flag;
import com.sk89q.worldguard.protection.flags.StateFlag;
import javax.annotation.Nullable;
import com.sk89q.worldguard.protection.association.RegionAssociable;
import com.sk89q.worldguard.protection.regions.ProtectedRegion;

public interface ApplicableRegionSet extends Iterable<ProtectedRegion>
{
    boolean isVirtual();
    
    boolean testState(@Nullable final RegionAssociable p0, final StateFlag... p1);
    
    @Nullable
    StateFlag.State queryState(@Nullable final RegionAssociable p0, final StateFlag... p1);
    
    @Nullable
     <V> V queryValue(@Nullable final RegionAssociable p0, final Flag<V> p1);
    
    @Nullable
     <V, K> V queryMapValue(@Nullable final RegionAssociable p0, final MapFlag<K, V> p1, final K p2);
    
    @Nullable
     <V, K> V queryMapValue(@Nullable final RegionAssociable p0, final MapFlag<K, V> p1, final K p2, @Nullable final Flag<V> p3);
    
     <V> Collection<V> queryAllValues(@Nullable final RegionAssociable p0, final Flag<V> p1);
    
    boolean isOwnerOfAll(final LocalPlayer p0);
    
    boolean isMemberOfAll(final LocalPlayer p0);
    
    int size();
    
    Set<ProtectedRegion> getRegions();
}
