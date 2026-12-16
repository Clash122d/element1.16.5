// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.protection.managers.storage;

import com.sk89q.worldguard.protection.managers.RegionDifference;
import com.sk89q.worldguard.protection.regions.ProtectedRegion;
import java.util.Set;
import com.sk89q.worldguard.protection.flags.registry.FlagRegistry;

public interface RegionDatabase
{
    String getName();
    
    Set<ProtectedRegion> loadAll(final FlagRegistry p0) throws StorageException;
    
    void saveAll(final Set<ProtectedRegion> p0) throws StorageException;
    
    void saveChanges(final RegionDifference p0) throws DifferenceSaveException, StorageException;
}
