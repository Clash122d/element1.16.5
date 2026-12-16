// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.protection.managers;

import java.util.Collection;
import java.util.Collections;
import com.google.common.base.Preconditions;
import com.sk89q.worldguard.protection.regions.ProtectedRegion;
import java.util.Set;

public final class RegionDifference
{
    private final Set<ProtectedRegion> changed;
    private final Set<ProtectedRegion> removed;
    
    public RegionDifference(final Set<ProtectedRegion> changed, final Set<ProtectedRegion> removed) {
        Preconditions.checkNotNull((Object)changed);
        Preconditions.checkNotNull((Object)removed);
        this.changed = changed;
        this.removed = removed;
    }
    
    public Set<ProtectedRegion> getChanged() {
        return Collections.unmodifiableSet((Set<? extends ProtectedRegion>)this.changed);
    }
    
    public Set<ProtectedRegion> getRemoved() {
        return Collections.unmodifiableSet((Set<? extends ProtectedRegion>)this.removed);
    }
    
    public boolean containsChanges() {
        return !this.changed.isEmpty() || !this.removed.isEmpty();
    }
    
    public void addAll(final RegionDifference diff) {
        this.changed.addAll(diff.getChanged());
        this.removed.addAll(diff.getRemoved());
    }
}
