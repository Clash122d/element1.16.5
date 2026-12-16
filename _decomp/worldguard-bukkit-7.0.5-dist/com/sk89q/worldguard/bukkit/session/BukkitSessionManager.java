// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.bukkit.session;

import com.sk89q.worldguard.WorldGuard;
import com.sk89q.worldedit.world.World;
import org.bukkit.event.EventHandler;
import com.sk89q.worldguard.bukkit.event.player.ProcessPlayerEvent;
import com.sk89q.worldguard.session.Session;
import java.util.Iterator;
import java.util.Collection;
import com.sk89q.worldguard.LocalPlayer;
import com.sk89q.worldguard.bukkit.BukkitPlayer;
import com.sk89q.worldguard.bukkit.WorldGuardPlugin;
import org.bukkit.entity.Player;
import org.bukkit.Bukkit;
import com.sk89q.worldguard.session.handler.Handler;
import org.bukkit.event.Listener;
import com.sk89q.worldguard.session.AbstractSessionManager;

public class BukkitSessionManager extends AbstractSessionManager implements Runnable, Listener
{
    private boolean useTimings;
    
    @Override
    protected Handler.Factory<? extends Handler> wrapForRegistration(final Handler.Factory<? extends Handler> factory) {
        return this.useTimings ? new TimedHandlerFactory(factory) : factory;
    }
    
    public void resetAllStates() {
        final Collection<? extends Player> players = Bukkit.getServer().getOnlinePlayers();
        for (final Player player : players) {
            final BukkitPlayer bukkitPlayer = new BukkitPlayer(WorldGuardPlugin.inst(), player);
            final Session session = this.getIfPresent(bukkitPlayer);
            if (session != null) {
                session.resetState(bukkitPlayer);
            }
        }
    }
    
    @EventHandler
    public void onPlayerProcess(final ProcessPlayerEvent event) {
        final LocalPlayer player = WorldGuardPlugin.inst().wrapPlayer(event.getPlayer());
        this.get(player).initialize(player);
    }
    
    @Override
    public void run() {
        for (final Player player : Bukkit.getServer().getOnlinePlayers()) {
            final LocalPlayer localPlayer = WorldGuardPlugin.inst().wrapPlayer(player);
            this.get(localPlayer).tick(localPlayer);
        }
    }
    
    @Override
    public boolean hasBypass(final LocalPlayer player, final World world) {
        return (player instanceof BukkitPlayer && ((BukkitPlayer)player).getPlayer().hasMetadata("NPC") && WorldGuard.getInstance().getPlatform().getGlobalStateManager().get(world).fakePlayerBuildOverride) || super.hasBypass(player, world);
    }
    
    public boolean isUsingTimings() {
        return this.useTimings;
    }
    
    public void setUsingTimings(final boolean useTimings) {
        this.useTimings = useTimings;
    }
}
