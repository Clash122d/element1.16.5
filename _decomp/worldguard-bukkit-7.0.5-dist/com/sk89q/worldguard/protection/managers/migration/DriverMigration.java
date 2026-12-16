// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.protection.managers.migration;

import com.sk89q.worldguard.protection.regions.ProtectedRegion;
import java.util.Set;
import com.sk89q.worldguard.protection.managers.storage.StorageException;
import com.sk89q.worldguard.protection.managers.storage.RegionDatabase;
import com.google.common.base.Preconditions;
import com.sk89q.worldguard.protection.flags.registry.FlagRegistry;
import com.sk89q.worldguard.protection.managers.storage.RegionDriver;
import java.util.logging.Logger;

public class DriverMigration extends AbstractMigration
{
    private static final Logger log;
    private final RegionDriver target;
    private final FlagRegistry flagRegistry;
    
    public DriverMigration(final RegionDriver driver, final RegionDriver target, final FlagRegistry flagRegistry) {
        super(driver);
        Preconditions.checkNotNull((Object)target);
        Preconditions.checkNotNull((Object)flagRegistry, (Object)"flagRegistry");
        this.target = target;
        this.flagRegistry = flagRegistry;
    }
    
    @Override
    protected void migrate(final RegionDatabase store) throws MigrationException {
        DriverMigration.log.info("Loading the regions for '" + store.getName() + "' with the old driver...");
        Set<ProtectedRegion> regions;
        try {
            regions = store.loadAll(this.flagRegistry);
        }
        catch (final StorageException e) {
            throw new MigrationException("Failed to load region data for the world '" + store.getName() + "'", e);
        }
        this.write(store.getName(), regions);
    }
    
    private void write(final String name, final Set<ProtectedRegion> regions) throws MigrationException {
        DriverMigration.log.info("Saving the data for '" + name + "' with the new driver...");
        final RegionDatabase store = this.target.get(name);
        try {
            store.saveAll(regions);
        }
        catch (final StorageException e) {
            throw new MigrationException("Failed to save region data for '" + store.getName() + "' to the new driver", e);
        }
    }
    
    @Override
    protected void postMigration() {
    }
    
    static {
        log = Logger.getLogger(DriverMigration.class.getCanonicalName());
    }
}
