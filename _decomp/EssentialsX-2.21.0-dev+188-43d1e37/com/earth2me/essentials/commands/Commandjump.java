// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.commands;

import java.util.Collections;
import com.google.common.collect.Lists;
import java.util.List;
import org.bukkit.Location;
import org.bukkit.event.player.PlayerTeleportEvent;
import net.ess3.api.IUser;
import com.earth2me.essentials.Trade;
import net.ess3.api.TranslatableException;
import org.bukkit.entity.LivingEntity;
import com.earth2me.essentials.utils.LocationUtil;
import com.earth2me.essentials.User;
import org.bukkit.Server;

public class Commandjump extends EssentialsCommand
{
    public Commandjump() {
        super("jump");
    }
    
    public void run(final Server server, final User user, final String commandLabel, final String[] args) throws Exception {
        if (args.length > 0 && args[0].contains("lock") && user.isAuthorized("essentials.jump.lock")) {
            if (user.isFlyClickJump()) {
                user.setRightClickJump(false);
                user.sendTl("jumpEasterDisable", new Object[0]);
            }
            else {
                user.setRightClickJump(true);
                user.sendTl("jumpEasterEnable", new Object[0]);
            }
            return;
        }
        final Location cloc = user.getLocation();
        Location loc;
        try {
            loc = LocationUtil.getTarget((LivingEntity)user.getBase());
            loc.setYaw(cloc.getYaw());
            loc.setPitch(cloc.getPitch());
            loc.setY(loc.getY() + 1.0);
        }
        catch (final NullPointerException ex) {
            throw new TranslatableException(ex, "jumpError", new Object[0]);
        }
        final Trade charge = new Trade(this.getName(), this.ess);
        charge.isAffordableFor(user);
        user.getAsyncTeleport().teleport(loc, charge, PlayerTeleportEvent.TeleportCause.COMMAND, this.getNewExceptionFuture(user.getSource(), commandLabel));
        throw new NoChargeException();
    }
    
    @Override
    protected List<String> getTabCompleteOptions(final Server server, final User user, final String commandLabel, final String[] args) {
        if (args.length == 1 && user.isAuthorized("essentials.jump.lock")) {
            return Lists.newArrayList((Object[])new String[] { "lock", "unlock" });
        }
        return Collections.emptyList();
    }
}
