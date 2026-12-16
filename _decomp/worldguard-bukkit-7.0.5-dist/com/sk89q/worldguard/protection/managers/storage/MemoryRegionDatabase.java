// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.protection.managers.storage;

import com.sk89q.worldguard.protection.managers.RegionDifference;
import java.util.Collection;
import java.util.HashSet;
import com.sk89q.worldguard.protection.flags.registry.FlagRegistry;
import java.util.Collections;
import com.sk89q.worldguard.protection.regions.ProtectedRegion;
import java.util.Set;

public class MemoryRegionDatabase implements RegionDatabase
{
    private Set<ProtectedRegion> regions;
    
    public MemoryRegionDatabase() {
        this.regions = Collections.emptySet();
    }
    
    @Override
    public String getName() {
        return "MEMORY";
    }
    
    @Override
    public Set<ProtectedRegion> loadAll(final FlagRegistry flagRegistry) {
        return this.regions;
    }
    
    @Override
    public void saveAll(final Set<ProtectedRegion> regions) {
        this.regions = Collections.unmodifiableSet((Set<? extends ProtectedRegion>)new HashSet<ProtectedRegion>(regions));
    }
    
    @Override
    public void saveChanges(final RegionDifference difference) throws DifferenceSaveException {
        throw new DifferenceSaveException();
    }
}
