// 
// Decompiled by Procyon v0.6.0
// 

package dev.lone.itemsadder.Core.OtherPlugins.ProtectionPlugins;

import org.bukkit.block.Block;
import com.sk89q.worldguard.protection.regions.RegionQuery;
import com.sk89q.worldguard.bukkit.WorldGuardPlugin;
import dev.lone.itemsadder.Core.OtherPlugins.ProtectionPlugins.Plugins.FlagResult;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import com.sk89q.worldedit.bukkit.BukkitAdapter;
import org.bukkit.Location;
import com.sk89q.worldguard.LocalPlayer;
import com.sk89q.worldguard.protection.flags.Flag;
import com.sk89q.worldguard.protection.flags.StateFlag;
import ia.m.R;
import dev.lone.itemsadder.Core.OtherPlugins.ProtectionPlugins.Plugins.Flags;
import com.sk89q.worldguard.WorldGuard;
import com.sk89q.worldguard.protection.flags.registry.FlagRegistry;

public class WorldGuardFlagsManager
{
    private static boolean areFlagsRegistered;
    private static FlagRegistry registry;
    
    public static void registerFlags() {
        try {
            if (!ProtectionPlugins.hasWorldGuard) {
                return;
            }
            if (WorldGuardFlagsManager.areFlagsRegistered) {
                return;
            }
            WorldGuardFlagsManager.areFlagsRegistered = true;
            WorldGuardFlagsManager.registry = WorldGuard.getInstance().getFlagRegistry();
            Flags.FURNITURE_SIT = registerFlag("ia-furniture-sit");
            Flags.MOVE_ITEM_TO_CAMPFIRE = registerFlag("ia-campfire-item-add", false);
            Flags.REMOVE_ITEM_FROM_CAMPFIRE = registerFlag("ia-campfire-item-remove", false);
            Flags.VEHICLE_SIT = registerFlag("ia-vehicle-sit", false);
            Flags.VEHICLE_PLACE = registerFlag("ia-vehicle-place", false);
            Flags.VEHICLE_REMOVE = registerFlag("ia-vehicle-remove", false);
            Flags.VEHICLE_PERSONAL_SIT = registerFlag("ia-vehicle-personal-sit");
            Flags.VEHICLE_PERSONAL_REMOVE = registerFlag("ia-vehicle-personal-remove");
            Flags.TRADE_MACHINES_USE = registerFlag("ia-trade-machine-use");
            Flags.PLACED_BLOCK_INTERACT = registerFlag("ia-placed-block-interact");
            Flags.PLACED_FURNITURE_INTERACT = registerFlag("ia-placed-furniture-interact");
            if (R.dY) {
                Flags.PLACED_ARMORSTAND_INTERACT = registerFlag("ia-placed-armorstand-interact");
                Flags.PLACED_ITEMFRAME_INTERACT = registerFlag("ia-placed-itemframe-interact");
            }
        }
        catch (final IllegalStateException ex) {}
    }
    
    static StateFlag registerFlag(final String s) {
        return registerFlag(s, true);
    }
    
    static StateFlag registerFlag(final String s, final boolean b) {
        final Flag value = WorldGuardFlagsManager.registry.get(s);
        if (value != null && value instanceof StateFlag) {
            return (StateFlag)value;
        }
        final StateFlag stateFlag = new StateFlag(s, b);
        WorldGuardFlagsManager.registry.register((Flag)stateFlag);
        return stateFlag;
    }
    
    public static void setHasWorldGuard(final boolean hasWorldGuard) {
        ProtectionPlugins.hasWorldGuard = hasWorldGuard;
    }
    
    public static boolean hasWorldGuard() {
        return ProtectionPlugins.hasWorldGuard;
    }
    
    public static boolean hasBypass(final LocalPlayer localPlayer, final Location location) {
        return WorldGuard.getInstance().getPlatform().getSessionManager().hasBypass(localPlayer, BukkitAdapter.adapt(location.getWorld()));
    }
    
    public static FlagResult testEntityFlag(final StateFlag stateFlag, final Player player, final Entity entity) {
        final RegionQuery query = WorldGuard.getInstance().getPlatform().getRegionContainer().createQuery();
        final LocalPlayer wrapPlayer = WorldGuardPlugin.inst().wrapPlayer(player);
        final com.sk89q.worldedit.util.Location location = BukkitAdapter.adapt(entity).getLocation();
        if (query.getApplicableRegions(location).getRegions().size() == 0) {
            return FlagResult.NO_REGION;
        }
        if (hasBypass(wrapPlayer, entity.getLocation())) {
            return FlagResult.BYPASS;
        }
        if (query.testState(location, wrapPlayer, new StateFlag[] { stateFlag })) {
            return FlagResult.ALLOW;
        }
        return FlagResult.DENY;
    }
    
    public static FlagResult testBlockFlag(final StateFlag stateFlag, final Player player, final Block block) {
        final RegionQuery query = WorldGuard.getInstance().getPlatform().getRegionContainer().createQuery();
        final LocalPlayer wrapPlayer = WorldGuardPlugin.inst().wrapPlayer(player);
        final com.sk89q.worldedit.util.Location adapt = BukkitAdapter.adapt(block.getLocation());
        if (query.getApplicableRegions(adapt).getRegions().size() == 0) {
            return FlagResult.NO_REGION;
        }
        if (hasBypass(wrapPlayer, block.getLocation())) {
            return FlagResult.BYPASS;
        }
        if (query.testState(adapt, wrapPlayer, new StateFlag[] { stateFlag })) {
            return FlagResult.ALLOW;
        }
        return FlagResult.DENY;
    }
}
