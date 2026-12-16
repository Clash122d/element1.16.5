// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.protection.managers.migration;

import java.util.Iterator;
import com.sk89q.worldguard.protection.managers.storage.StorageException;
import java.util.logging.Level;
import com.sk89q.worldguard.protection.managers.storage.RegionDatabase;
import com.google.common.base.Preconditions;
import com.sk89q.worldguard.protection.managers.storage.RegionDriver;
import java.util.logging.Logger;

abstract class AbstractMigration implements Migration
{
    private static final Logger log;
    private final RegionDriver driver;
    
    public AbstractMigration(final RegionDriver driver) {
        Preconditions.checkNotNull((Object)driver);
        this.driver = driver;
    }
    
    @Override
    public final void migrate() throws MigrationException {
        try {
            for (final RegionDatabase store : this.driver.getAll()) {
                try {
                    this.migrate(store);
                }
                catch (final MigrationException e) {
                    AbstractMigration.log.log(Level.WARNING, "Migration of one world (" + store.getName() + ") failed with an error", e);
                }
            }
            this.postMigration();
        }
        catch (final StorageException e2) {
            throw new MigrationException("Migration failed because the process of getting a list of all the worlds to migrate failed", e2);
        }
    }
    
    protected abstract void migrate(final RegionDatabase p0) throws MigrationException;
    
    protected abstract void postMigration();
    
    static {
        log = Logger.getLogger(AbstractMigration.class.getCanonicalName());
    }
}
