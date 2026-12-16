// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.protection.regions;

import java.util.Collection;
import com.sk89q.worldguard.protection.flags.Flag;
import javax.annotation.Nullable;
import com.sk89q.worldguard.protection.flags.MapFlag;
import com.sk89q.worldguard.protection.association.RegionAssociable;
import com.sk89q.worldguard.protection.flags.Flags;
import com.sk89q.worldguard.protection.flags.StateFlag;
import com.sk89q.worldguard.LocalPlayer;
import com.sk89q.worldguard.protection.managers.RegionManager;
import com.sk89q.worldguard.config.WorldConfiguration;
import com.sk89q.worldguard.protection.FailedLoadRegionSet;
import com.sk89q.worldguard.protection.PermissiveRegionSet;
import com.sk89q.worldedit.world.World;
import com.sk89q.worldguard.protection.ApplicableRegionSet;
import com.sk89q.worldedit.util.Location;
import com.sk89q.worldguard.WorldGuard;
import com.google.common.base.Preconditions;
import com.sk89q.worldguard.config.ConfigurationManager;

public class RegionQuery
{
    private final ConfigurationManager config;
    private final QueryCache cache;
    
    public RegionQuery(final QueryCache cache) {
        Preconditions.checkNotNull((Object)cache);
        this.config = WorldGuard.getInstance().getPlatform().getGlobalStateManager();
        this.cache = cache;
    }
    
    public ApplicableRegionSet getApplicableRegions(final Location location) {
        Preconditions.checkNotNull((Object)location);
        final World world = (World)location.getExtent();
        final WorldConfiguration worldConfig = this.config.get(world);
        if (!worldConfig.useRegions) {
            return PermissiveRegionSet.getInstance();
        }
        final RegionManager manager = WorldGuard.getInstance().getPlatform().getRegionContainer().get((World)location.getExtent());
        if (manager != null) {
            return this.cache.queryContains(manager, location);
        }
        return FailedLoadRegionSet.getInstance();
    }
    
    public boolean testBuild(final Location location, final LocalPlayer player, final StateFlag... flag) {
        if (flag.length == 0) {
            return this.testState(location, player, Flags.BUILD);
        }
        return StateFlag.test(StateFlag.combine(StateFlag.denyToNone(this.queryState(location, player, Flags.BUILD)), this.queryState(location, player, flag)));
    }
    
    public boolean testBuild(final Location location, final RegionAssociable associable, final StateFlag... flag) {
        if (flag.length == 0) {
            return this.testState(location, associable, Flags.BUILD);
        }
        return StateFlag.test(StateFlag.combine(StateFlag.denyToNone(this.queryState(location, associable, Flags.BUILD)), this.queryState(location, associable, flag)));
    }
    
    public <K> boolean testBuild(final Location location, final RegionAssociable associable, final MapFlag<K, StateFlag.State> mapFlag, final K key, @Nullable final StateFlag fallback, final StateFlag... flag) {
        if (mapFlag == null) {
            return this.testBuild(location, associable, flag);
        }
        if (flag.length == 0) {
            return StateFlag.test(StateFlag.combine(StateFlag.denyToNone(this.queryState(location, associable, Flags.BUILD)), this.queryMapValue(location, associable, mapFlag, key, fallback)));
        }
        return StateFlag.test(StateFlag.combine(StateFlag.denyToNone(this.queryState(location, associable, Flags.BUILD)), this.queryMapValue(location, associable, mapFlag, key, fallback), this.queryState(location, associable, flag)));
    }
    
    public boolean testState(final Location location, @Nullable final LocalPlayer player, final StateFlag... flag) {
        return StateFlag.test(this.queryState(location, player, flag));
    }
    
    public boolean testState(final Location location, @Nullable final RegionAssociable associable, final StateFlag... flag) {
        return StateFlag.test(this.queryState(location, associable, flag));
    }
    
    @Nullable
    public StateFlag.State queryState(final Location location, @Nullable final LocalPlayer player, final StateFlag... flags) {
        return this.getApplicableRegions(location).queryState(player, flags);
    }
    
    @Nullable
    public StateFlag.State queryState(final Location location, @Nullable final RegionAssociable associable, final StateFlag... flags) {
        return this.getApplicableRegions(location).queryState(associable, flags);
    }
    
    @Nullable
    public <V> V queryValue(final Location location, @Nullable final LocalPlayer player, final Flag<V> flag) {
        return this.getApplicableRegions(location).queryValue(player, flag);
    }
    
    @Nullable
    public <V> V queryValue(final Location location, @Nullable final RegionAssociable associable, final Flag<V> flag) {
        return this.getApplicableRegions(location).queryValue(associable, flag);
    }
    
    @Nullable
    public <V, K> V queryMapValue(final Location location, @Nullable final RegionAssociable subject, final MapFlag<K, V> flag, final K key) {
        return this.getApplicableRegions(location).queryMapValue(subject, flag, key);
    }
    
    @Nullable
    public <V, K> V queryMapValue(final Location location, @Nullable final RegionAssociable subject, final MapFlag<K, V> flag, final K key, final Flag<V> fallback) {
        return this.getApplicableRegions(location).queryMapValue(subject, flag, key, fallback);
    }
    
    public <V> Collection<V> queryAllValues(final Location location, @Nullable final LocalPlayer player, final Flag<V> flag) {
        return this.getApplicableRegions(location).queryAllValues(player, flag);
    }
    
    public <V> Collection<V> queryAllValues(final Location location, @Nullable final RegionAssociable associable, final Flag<V> flag) {
        return this.getApplicableRegions(location).queryAllValues(associable, flag);
    }
}
