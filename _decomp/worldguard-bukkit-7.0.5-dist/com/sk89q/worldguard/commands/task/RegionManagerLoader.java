// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.commands.task;

import com.sk89q.worldguard.protection.managers.storage.StorageException;
import java.util.Iterator;
import java.util.Arrays;
import com.google.common.base.Preconditions;
import com.sk89q.worldguard.protection.managers.RegionManager;
import java.util.Collection;
import java.util.concurrent.Callable;

public class RegionManagerLoader implements Callable<Collection<RegionManager>>
{
    private final Collection<RegionManager> managers;
    
    public RegionManagerLoader(final Collection<RegionManager> managers) {
        Preconditions.checkNotNull((Object)managers);
        this.managers = managers;
    }
    
    public RegionManagerLoader(final RegionManager... manager) {
        this(Arrays.asList(manager));
    }
    
    @Override
    public Collection<RegionManager> call() throws StorageException {
        for (final RegionManager manager : this.managers) {
            manager.load();
        }
        return this.managers;
    }
}
