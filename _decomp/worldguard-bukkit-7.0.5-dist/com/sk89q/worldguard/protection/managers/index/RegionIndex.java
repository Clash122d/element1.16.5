// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.protection.managers.index;

import com.sk89q.worldguard.protection.managers.RegionDifference;
import com.sk89q.worldedit.math.BlockVector3;
import java.util.function.Predicate;
import javax.annotation.Nullable;
import java.util.Set;
import com.sk89q.worldguard.protection.managers.RemovalStrategy;
import com.sk89q.worldguard.protection.regions.ProtectedRegion;
import java.util.Collection;
import com.sk89q.worldedit.math.BlockVector2;
import com.sk89q.worldguard.util.ChangeTracked;

public interface RegionIndex extends ChangeTracked
{
    void bias(final BlockVector2 p0);
    
    void biasAll(final Collection<BlockVector2> p0);
    
    void forget(final BlockVector2 p0);
    
    void forgetAll();
    
    void add(final ProtectedRegion p0);
    
    void addAll(final Collection<ProtectedRegion> p0);
    
    Set<ProtectedRegion> remove(final String p0, final RemovalStrategy p1);
    
    boolean contains(final String p0);
    
    @Nullable
    ProtectedRegion get(final String p0);
    
    void apply(final Predicate<ProtectedRegion> p0);
    
    void applyContaining(final BlockVector3 p0, final Predicate<ProtectedRegion> p1);
    
    void applyIntersecting(final ProtectedRegion p0, final Predicate<ProtectedRegion> p1);
    
    int size();
    
    RegionDifference getAndClearDifference();
    
    void setDirty(final RegionDifference p0);
    
    Collection<ProtectedRegion> values();
}
