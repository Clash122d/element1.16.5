// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.protection.flags;

import com.sk89q.worldguard.protection.ApplicableRegionSet;
import javax.annotation.Nullable;
import com.sk89q.worldguard.LocalPlayer;
import com.sk89q.worldguard.protection.regions.ProtectedRegion;

public class RegionGroupFlag extends EnumFlag<RegionGroup>
{
    private RegionGroup def;
    
    public RegionGroupFlag(final String name, final RegionGroup def) {
        super(name, RegionGroup.class, null);
        this.def = def;
    }
    
    @Override
    public RegionGroup getDefault() {
        return this.def;
    }
    
    @Override
    public RegionGroup detectValue(String input) {
        input = input.trim();
        if (input.equalsIgnoreCase("members") || input.equalsIgnoreCase("member")) {
            return RegionGroup.MEMBERS;
        }
        if (input.equalsIgnoreCase("owners") || input.equalsIgnoreCase("owner")) {
            return RegionGroup.OWNERS;
        }
        if (input.equalsIgnoreCase("nonowners") || input.equalsIgnoreCase("nonowner")) {
            return RegionGroup.NON_OWNERS;
        }
        if (input.equalsIgnoreCase("nonmembers") || input.equalsIgnoreCase("nonmember")) {
            return RegionGroup.NON_MEMBERS;
        }
        if (input.equalsIgnoreCase("everyone") || input.equalsIgnoreCase("anyone") || input.equalsIgnoreCase("all")) {
            return RegionGroup.ALL;
        }
        if (input.equalsIgnoreCase("none") || input.equalsIgnoreCase("noone") || input.equalsIgnoreCase("deny")) {
            return RegionGroup.NONE;
        }
        return null;
    }
    
    public static boolean isMember(final ProtectedRegion region, final RegionGroup group, @Nullable final LocalPlayer player) {
        if (group == null || group == RegionGroup.ALL) {
            return true;
        }
        if (group == RegionGroup.OWNERS) {
            return player != null && region.isOwner(player);
        }
        if (group == RegionGroup.MEMBERS) {
            return player != null && region.isMember(player);
        }
        if (group == RegionGroup.NON_OWNERS) {
            return player == null || !region.isOwner(player);
        }
        return group == RegionGroup.NON_MEMBERS && (player == null || !region.isMember(player));
    }
    
    public static boolean isMember(final ApplicableRegionSet set, @Nullable final RegionGroup group, final LocalPlayer player) {
        if (group == null || group == RegionGroup.ALL) {
            return true;
        }
        if (group == RegionGroup.OWNERS) {
            return set.isOwnerOfAll(player);
        }
        if (group == RegionGroup.MEMBERS) {
            return set.isMemberOfAll(player);
        }
        if (group == RegionGroup.NON_OWNERS) {
            return !set.isOwnerOfAll(player);
        }
        return group == RegionGroup.NON_MEMBERS && !set.isMemberOfAll(player);
    }
}
