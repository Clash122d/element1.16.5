// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.commands.task;

import java.util.Iterator;
import com.sk89q.minecraft.util.commands.CommandException;
import com.google.common.base.Preconditions;
import javax.annotation.Nullable;
import com.sk89q.worldguard.protection.managers.RemovalStrategy;
import com.sk89q.worldguard.protection.managers.RegionManager;
import com.sk89q.worldguard.protection.regions.ProtectedRegion;
import java.util.Set;
import java.util.concurrent.Callable;

public class RegionRemover implements Callable<Set<ProtectedRegion>>
{
    private final RegionManager manager;
    private final ProtectedRegion region;
    @Nullable
    private RemovalStrategy removalStrategy;
    
    public RegionRemover(final RegionManager manager, final ProtectedRegion region) {
        Preconditions.checkNotNull((Object)manager);
        Preconditions.checkNotNull((Object)region);
        this.manager = manager;
        this.region = region;
    }
    
    @Nullable
    public RemovalStrategy getRemovalStrategy() {
        return this.removalStrategy;
    }
    
    public void setRemovalStrategy(@Nullable final RemovalStrategy removalStrategy) {
        this.removalStrategy = removalStrategy;
    }
    
    @Override
    public Set<ProtectedRegion> call() throws Exception {
        if (this.removalStrategy == null) {
            for (final ProtectedRegion test : this.manager.getRegions().values()) {
                final ProtectedRegion parent = test.getParent();
                if (parent != null && parent.equals(this.region)) {
                    throw new CommandException("The region '" + this.region.getId() + "' has child regions. Use -f to force removal of children or -u to unset the parent value of these children.");
                }
            }
            return this.manager.removeRegion(this.region.getId(), RemovalStrategy.UNSET_PARENT_IN_CHILDREN);
        }
        return this.manager.removeRegion(this.region.getId(), this.removalStrategy);
    }
}
