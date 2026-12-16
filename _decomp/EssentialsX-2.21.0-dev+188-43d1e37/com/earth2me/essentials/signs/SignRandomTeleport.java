// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.signs;

import org.bukkit.Location;
import net.ess3.api.MaxMoneyException;
import com.earth2me.essentials.ChargeException;
import com.earth2me.essentials.RandomTeleport;
import org.bukkit.event.player.PlayerTeleportEvent;
import java.util.concurrent.CompletableFuture;
import net.ess3.api.IEssentials;
import com.earth2me.essentials.User;

public class SignRandomTeleport extends EssentialsSign
{
    public SignRandomTeleport() {
        super("RandomTeleport");
    }
    
    @Override
    protected boolean onSignInteract(final ISign sign, final User player, final String username, final IEssentials ess) throws SignException, ChargeException, MaxMoneyException {
        final String name = sign.getLine(1);
        final RandomTeleport randomTeleport = ess.getRandomTeleport();
        randomTeleport.getRandomLocation(name).thenAccept(location -> {
            final CompletableFuture<Boolean> future = new CompletableFuture<Boolean>();
            future.thenAccept(success -> {
                if (success) {
                    player.sendTl("tprSuccess", new Object[0]);
                }
                return;
            });
            player.getAsyncTeleport().now(location, false, PlayerTeleportEvent.TeleportCause.COMMAND, future);
            return;
        });
        return true;
    }
}
