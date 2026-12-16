// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.protection.managers.migration;

import com.sk89q.worldguard.domains.PlayerDomain;
import com.sk89q.worldguard.domains.DefaultDomain;
import java.util.Iterator;
import java.util.TimerTask;
import java.io.IOException;
import com.sk89q.worldguard.util.profile.Profile;
import com.google.common.base.Predicate;
import com.sk89q.worldguard.protection.regions.ProtectedRegion;
import java.util.Collection;
import com.sk89q.worldguard.protection.managers.storage.StorageException;
import java.util.logging.Level;
import com.sk89q.worldguard.protection.managers.storage.RegionDatabase;
import com.google.common.base.Preconditions;
import java.util.HashSet;
import java.util.concurrent.ConcurrentHashMap;
import com.sk89q.worldguard.protection.managers.storage.RegionDriver;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentMap;
import com.sk89q.worldguard.protection.flags.registry.FlagRegistry;
import com.sk89q.worldguard.util.profile.resolver.ProfileService;
import java.util.Timer;
import java.util.logging.Logger;

public class UUIDMigration extends AbstractMigration
{
    private static final Logger log;
    private static final int LOG_DELAY = 5000;
    private final Timer timer;
    private final ProfileService profileService;
    private final FlagRegistry flagRegistry;
    private final ConcurrentMap<String, UUID> resolvedNames;
    private final Set<String> unresolvedNames;
    private boolean keepUnresolvedNames;
    
    public UUIDMigration(final RegionDriver driver, final ProfileService profileService, final FlagRegistry flagRegistry) {
        super(driver);
        this.timer = new Timer("WorldGuard UUID Migration");
        this.resolvedNames = new ConcurrentHashMap<String, UUID>();
        this.unresolvedNames = new HashSet<String>();
        this.keepUnresolvedNames = true;
        Preconditions.checkNotNull((Object)profileService);
        Preconditions.checkNotNull((Object)flagRegistry, (Object)"flagRegistry");
        this.profileService = profileService;
        this.flagRegistry = flagRegistry;
    }
    
    @Override
    protected void migrate(final RegionDatabase store) throws MigrationException {
        UUIDMigration.log.log(Level.INFO, "Migrating regions in '" + store.getName() + "' to convert names -> UUIDs...");
        Set<ProtectedRegion> regions;
        try {
            regions = store.loadAll(this.flagRegistry);
        }
        catch (final StorageException e) {
            throw new MigrationException("Failed to load region data for the world '" + store.getName() + "'", e);
        }
        this.migrate(regions);
        try {
            store.saveAll(regions);
        }
        catch (final StorageException e) {
            throw new MigrationException("Failed to save region data after migration of the world '" + store.getName() + "'", e);
        }
    }
    
    private boolean migrate(final Collection<ProtectedRegion> regions) throws MigrationException {
        final Set<String> names = getNames(regions);
        if (!names.isEmpty()) {
            final TimerTask task = new ResolvedNamesTimerTask();
            try {
                this.timer.schedule(task, 5000L, 5000L);
                UUIDMigration.log.log(Level.INFO, "Resolving " + names.size() + " name(s) into UUIDs... this may take a while.");
                final Set<String> lookupNames = new HashSet<String>(names);
                lookupNames.removeAll(this.resolvedNames.keySet());
                this.profileService.findAllByName(lookupNames, (java.util.function.Predicate<Profile>)new Predicate<Profile>() {
                    public boolean apply(final Profile profile) {
                        UUIDMigration.this.resolvedNames.put(profile.getName().toLowerCase(), profile.getUniqueId());
                        return true;
                    }
                });
            }
            catch (final IOException e) {
                throw new MigrationException("The name -> UUID service failed", e);
            }
            catch (final InterruptedException e2) {
                throw new MigrationException("The migration was interrupted");
            }
            finally {
                task.cancel();
            }
            UUIDMigration.log.log(Level.INFO, "UUIDs resolved... now migrating all regions to UUIDs where possible...");
            this.convert(regions);
            return true;
        }
        return false;
    }
    
    @Override
    protected void postMigration() {
        if (!this.unresolvedNames.isEmpty()) {
            if (this.keepUnresolvedNames) {
                UUIDMigration.log.log(Level.WARNING, "Some member and owner names do not seem to exist or own Minecraft so they could not be converted into UUIDs. They have been left as names, but the conversion can be re-run with 'keep-names-that-lack-uuids' set to false in the configuration in order to remove these names. Leaving the names means that someone can register with one of these names in the future and become that player.");
            }
            else {
                UUIDMigration.log.log(Level.WARNING, "Some member and owner names do not seem to exist or own Minecraft so they could not be converted into UUIDs. These names have been removed.");
            }
        }
    }
    
    private static Set<String> getNames(final Collection<ProtectedRegion> regions) {
        final Set<String> names = new HashSet<String>();
        for (final ProtectedRegion region : regions) {
            names.addAll(region.getOwners().getPlayers());
            names.addAll(region.getMembers().getPlayers());
        }
        return names;
    }
    
    private void convert(final Collection<ProtectedRegion> regions) {
        for (final ProtectedRegion region : regions) {
            this.convert(region.getOwners());
            this.convert(region.getMembers());
        }
    }
    
    private void convert(final DefaultDomain domain) {
        final PlayerDomain playerDomain = new PlayerDomain();
        for (final UUID uuid : domain.getUniqueIds()) {
            playerDomain.addPlayer(uuid);
        }
        for (final String name : domain.getPlayers()) {
            final UUID uuid2 = this.resolvedNames.get(name.toLowerCase());
            if (uuid2 != null) {
                playerDomain.addPlayer(uuid2);
            }
            else {
                if (this.keepUnresolvedNames) {
                    playerDomain.addPlayer(name);
                }
                this.unresolvedNames.add(name);
            }
        }
        domain.setPlayerDomain(playerDomain);
    }
    
    public boolean getKeepUnresolvedNames() {
        return this.keepUnresolvedNames;
    }
    
    public void setKeepUnresolvedNames(final boolean keepUnresolvedNames) {
        this.keepUnresolvedNames = keepUnresolvedNames;
    }
    
    static {
        log = Logger.getLogger(UUIDMigration.class.getCanonicalName());
    }
    
    private class ResolvedNamesTimerTask extends TimerTask
    {
        @Override
        public void run() {
            UUIDMigration.log.info("UUIDs have been found for " + UUIDMigration.this.resolvedNames.size() + " name(s)...");
        }
    }
}
