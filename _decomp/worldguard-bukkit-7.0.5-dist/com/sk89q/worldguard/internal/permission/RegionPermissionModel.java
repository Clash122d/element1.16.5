// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.internal.permission;

import com.sk89q.worldedit.entity.Player;
import javax.annotation.Nullable;
import com.sk89q.worldguard.protection.flags.Flag;
import com.sk89q.worldguard.protection.regions.ProtectedRegion;
import com.sk89q.worldguard.WorldGuard;
import com.sk89q.worldguard.LocalPlayer;
import com.sk89q.worldedit.world.World;
import com.sk89q.worldedit.extension.platform.Actor;

public class RegionPermissionModel extends AbstractPermissionModel
{
    public RegionPermissionModel(final Actor sender) {
        super(sender);
    }
    
    @Deprecated
    public boolean mayIgnoreRegionProtection(final World world) {
        if (this.getSender() instanceof LocalPlayer) {
            return WorldGuard.getInstance().getPlatform().getSessionManager().hasBypass((LocalPlayer)this.getSender(), world);
        }
        return this.hasPluginPermission("region.bypass." + world.getName());
    }
    
    public boolean mayForceLoadRegions() {
        return this.hasPluginPermission("region.load");
    }
    
    public boolean mayForceSaveRegions() {
        return this.hasPluginPermission("region.save");
    }
    
    public boolean mayMigrateRegionStore() {
        return this.hasPluginPermission("region.migratedb");
    }
    
    public boolean mayMigrateRegionNames() {
        return this.hasPluginPermission("region.migrateuuid");
    }
    
    public boolean mayDefine() {
        return this.hasPluginPermission("region.define");
    }
    
    public boolean mayRedefine(final ProtectedRegion region) {
        return this.hasPatternPermission("redefine", region);
    }
    
    public boolean mayClaim() {
        return this.hasPluginPermission("region.claim");
    }
    
    public boolean mayClaimRegionsUnbounded() {
        return this.hasPluginPermission("region.unlimited");
    }
    
    public boolean mayDelete(final ProtectedRegion region) {
        return this.hasPatternPermission("remove", region);
    }
    
    public boolean maySetPriority(final ProtectedRegion region) {
        return this.hasPatternPermission("setpriority", region);
    }
    
    public boolean maySetParent(final ProtectedRegion child, final ProtectedRegion parent) {
        return this.hasPatternPermission("setparent", child) && (parent == null || this.hasPatternPermission("setparent", parent));
    }
    
    public boolean maySelect(final ProtectedRegion region) {
        return this.hasPatternPermission("select", region);
    }
    
    public boolean mayLookup(final ProtectedRegion region) {
        return this.hasPatternPermission("info", region);
    }
    
    public boolean mayTeleportTo(final ProtectedRegion region) {
        return this.hasPatternPermission("teleport", region);
    }
    
    public boolean mayOverrideLocationFlagBounds(final ProtectedRegion region) {
        return this.hasPatternPermission("locationoverride", region);
    }
    
    public boolean mayList() {
        return this.hasPluginPermission("region.list");
    }
    
    public boolean mayList(final String targetPlayer) {
        if (targetPlayer == null) {
            return this.mayList();
        }
        if (targetPlayer.equalsIgnoreCase(this.getSender().getName())) {
            return this.hasPluginPermission("region.list.own");
        }
        return this.mayList();
    }
    
    public boolean maySetFlag(final ProtectedRegion region) {
        return this.hasPatternPermission("flag.regions", region);
    }
    
    public boolean maySetFlag(final ProtectedRegion region, final Flag<?> flag) {
        return this.hasPatternPermission("flag.flags." + flag.getName().toLowerCase(), region);
    }
    
    public boolean maySetFlag(final ProtectedRegion region, final Flag<?> flag, @Nullable final String value) {
        String sanitizedValue;
        if (value != null) {
            sanitizedValue = value.trim().toLowerCase().replaceAll("[^a-z0-9]", "");
            if (sanitizedValue.length() > 20) {
                sanitizedValue = sanitizedValue.substring(0, 20);
            }
        }
        else {
            sanitizedValue = "unset";
        }
        return this.hasPatternPermission("flag.flags." + flag.getName().toLowerCase() + "." + sanitizedValue, region);
    }
    
    public boolean mayAddMembers(final ProtectedRegion region) {
        return this.hasPatternPermission("addmember", region);
    }
    
    public boolean mayAddOwners(final ProtectedRegion region) {
        return this.hasPatternPermission("addowner", region);
    }
    
    public boolean mayRemoveMembers(final ProtectedRegion region) {
        return this.hasPatternPermission("removemember", region);
    }
    
    public boolean mayRemoveOwners(final ProtectedRegion region) {
        return this.hasPatternPermission("removeowner", region);
    }
    
    private boolean hasPatternPermission(final String perm, final ProtectedRegion region) {
        if (!(this.getSender() instanceof Player)) {
            return true;
        }
        final String idLower = region.getId().toLowerCase();
        if (region.isOwner((LocalPlayer)this.getSender())) {
            return this.hasPluginPermission("region." + perm + ".own." + idLower) || this.hasPluginPermission("region." + perm + ".member." + idLower);
        }
        if (region.isMember((LocalPlayer)this.getSender())) {
            return this.hasPluginPermission("region." + perm + ".member." + idLower);
        }
        final String effectivePerm = "region." + perm + "." + idLower;
        return this.hasPluginPermission(effectivePerm);
    }
}
