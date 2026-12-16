// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.protection.regions;

import java.util.logging.Level;
import com.sk89q.worldguard.protection.managers.migration.UUIDMigration;
import java.util.Iterator;
import com.sk89q.worldedit.extension.platform.Capability;
import com.sk89q.worldedit.WorldEdit;
import com.sk89q.worldguard.protection.managers.migration.MigrationException;
import com.google.common.base.Preconditions;
import com.sk89q.worldguard.protection.managers.migration.Migration;
import java.util.Set;
import java.util.Collections;
import java.util.List;
import javax.annotation.Nullable;
import com.sk89q.worldguard.protection.managers.RegionManager;
import com.sk89q.worldedit.world.World;
import com.sk89q.worldguard.protection.managers.storage.RegionDriver;
import com.sk89q.worldguard.config.ConfigurationManager;
import com.sk89q.worldguard.WorldGuard;
import com.sk89q.worldguard.protection.managers.RegionContainerImpl;

public abstract class RegionContainer
{
    protected final Object lock;
    protected final QueryCache cache;
    protected RegionContainerImpl container;
    
    public RegionContainer() {
        this.lock = new Object();
        this.cache = new QueryCache();
    }
    
    public void initialize() {
        final ConfigurationManager config = WorldGuard.getInstance().getPlatform().getGlobalStateManager();
        this.container = new RegionContainerImpl(config.selectedRegionStoreDriver, WorldGuard.getInstance().getFlagRegistry());
        this.loadWorlds();
        this.autoMigrate();
    }
    
    public void unload() {
        synchronized (this.lock) {
            this.container.unloadAll();
        }
    }
    
    public RegionDriver getDriver() {
        return this.container.getDriver();
    }
    
    public void reload() {
        synchronized (this.lock) {
            this.unload();
            this.loadWorlds();
        }
    }
    
    @Nullable
    public RegionManager get(final World world) {
        return this.container.get(world.getName());
    }
    
    public List<RegionManager> getLoaded() {
        return Collections.unmodifiableList((List<? extends RegionManager>)this.container.getLoaded());
    }
    
    public Set<RegionManager> getSaveFailures() {
        return this.container.getSaveFailures();
    }
    
    public RegionQuery createQuery() {
        return new RegionQuery(this.cache);
    }
    
    public void migrate(final Migration migration) throws MigrationException {
        Preconditions.checkNotNull((Object)migration);
        synchronized (this.lock) {
            try {
                WorldGuard.logger.info("Unloading and saving region data that is currently loaded...");
                this.unload();
                migration.migrate();
            }
            finally {
                WorldGuard.logger.info("Loading region data for loaded worlds...");
                this.loadWorlds();
            }
        }
    }
    
    protected void loadWorlds() {
        WorldGuard.logger.info("Loading region data...");
        synchronized (this.lock) {
            for (final World world : WorldEdit.getInstance().getPlatformManager().queryCapability(Capability.GAME_HOOKS).getWorlds()) {
                this.load(world);
            }
        }
    }
    
    public void unload(final World world) {
        Preconditions.checkNotNull((Object)world);
        synchronized (this.lock) {
            this.container.unload(world.getName());
        }
    }
    
    protected void autoMigrate() {
        final ConfigurationManager config = WorldGuard.getInstance().getPlatform().getGlobalStateManager();
        if (config.migrateRegionsToUuid) {
            final RegionDriver driver = this.getDriver();
            final UUIDMigration migrator = new UUIDMigration(driver, WorldGuard.getInstance().getProfileService(), WorldGuard.getInstance().getFlagRegistry());
            migrator.setKeepUnresolvedNames(config.keepUnresolvedNames);
            try {
                this.migrate(migrator);
                WorldGuard.logger.info("Regions saved after UUID migration! This won't happen again unless you change the relevant configuration option in WorldGuard's config.");
                config.disableUuidMigration();
            }
            catch (final MigrationException e) {
                WorldGuard.logger.log(Level.WARNING, "Failed to execute the migration", e);
            }
        }
    }
    
    @Nullable
    protected abstract RegionManager load(final World p0);
}
