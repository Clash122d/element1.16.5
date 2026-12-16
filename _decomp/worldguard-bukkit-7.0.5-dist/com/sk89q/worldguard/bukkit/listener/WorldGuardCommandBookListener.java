// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.bukkit.listener;

import org.bukkit.event.EventHandler;
import java.util.Iterator;
import com.sk89q.worldguard.protection.ApplicableRegionSet;
import com.sk89q.worldguard.LocalPlayer;
import com.sk89q.worldguard.protection.association.RegionAssociable;
import com.sk89q.worldguard.protection.flags.Flags;
import com.sk89q.worldguard.protection.flags.StateFlag;
import com.sk89q.worldguard.protection.regions.ProtectedRegion;
import com.sk89q.worldguard.WorldGuard;
import org.bukkit.entity.Player;
import com.sk89q.commandbook.InfoComponent;
import com.sk89q.worldguard.bukkit.WorldGuardPlugin;
import org.bukkit.event.Listener;

public class WorldGuardCommandBookListener implements Listener
{
    private final WorldGuardPlugin plugin;
    
    public WorldGuardCommandBookListener(final WorldGuardPlugin plugin) {
        this.plugin = plugin;
    }
    
    @EventHandler
    public void onPlayerWhois(final InfoComponent.PlayerWhoisEvent event) {
        if (event.getPlayer() instanceof Player) {
            final Player player = (Player)event.getPlayer();
            final LocalPlayer localPlayer = this.plugin.wrapPlayer(player);
            if (WorldGuard.getInstance().getPlatform().getGlobalStateManager().get(localPlayer.getWorld()).useRegions) {
                final ApplicableRegionSet regions = WorldGuard.getInstance().getPlatform().getRegionContainer().createQuery().getApplicableRegions(localPlayer.getLocation());
                final StringBuilder regionStr = new StringBuilder();
                boolean first = true;
                for (final ProtectedRegion region : regions) {
                    if (!first) {
                        regionStr.append(", ");
                    }
                    if (region.isOwner(localPlayer)) {
                        regionStr.append("+");
                    }
                    else if (region.isMemberOnly(localPlayer)) {
                        regionStr.append("-");
                    }
                    regionStr.append(region.getId());
                    first = false;
                }
                if (regions.size() > 0) {
                    event.addWhoisInformation("\u0422\u0435\u043a\u0443\u0449\u0438\u0435 \u0440\u0435\u0433\u0438\u043e\u043d\u044b", (Object)regionStr);
                }
                event.addWhoisInformation("Can build", (Object)regions.testState(localPlayer, Flags.BUILD));
            }
        }
    }
}
