// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.commands;

import java.util.concurrent.CompletableFuture;
import org.bukkit.event.player.PlayerTeleportEvent;
import com.earth2me.essentials.Trade;
import com.earth2me.essentials.IEssentials;
import com.earth2me.essentials.utils.LocationUtil;
import org.bukkit.Location;
import net.ess3.provider.WorldInfoProvider;
import com.earth2me.essentials.User;
import org.bukkit.Server;

public class Commandbottom extends EssentialsCommand
{
    public Commandbottom() {
        super("bottom");
    }
    
    public void run(final Server server, final User user, final String commandLabel, final String[] args) throws Exception {
        final int bottomX = user.getLocation().getBlockX();
        final int bottomZ = user.getLocation().getBlockZ();
        final float pitch = user.getLocation().getPitch();
        final float yaw = user.getLocation().getYaw();
        final Location unsafe = new Location(user.getWorld(), (double)bottomX, (double)this.ess.provider(WorldInfoProvider.class).getMinHeight(user.getWorld()), (double)bottomZ, yaw, pitch);
        final Location safe = LocationUtil.getSafeDestination(this.ess, unsafe);
        final CompletableFuture<Boolean> future = this.getNewExceptionFuture(user.getSource(), commandLabel);
        future.thenAccept(success -> {
            if (success) {
                user.sendTl("teleportBottom", safe.getWorld().getName(), safe.getBlockX(), safe.getBlockY(), safe.getBlockZ());
            }
            return;
        });
        user.getAsyncTeleport().teleport(safe, new Trade(this.getName(), this.ess), PlayerTeleportEvent.TeleportCause.COMMAND, future);
    }
}
