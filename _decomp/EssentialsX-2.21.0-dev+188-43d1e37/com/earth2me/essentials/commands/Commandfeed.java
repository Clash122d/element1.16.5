// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.commands;

import java.util.Collections;
import java.util.List;
import org.bukkit.event.Event;
import org.bukkit.entity.HumanEntity;
import org.bukkit.event.entity.FoodLevelChangeEvent;
import org.bukkit.entity.Player;
import com.earth2me.essentials.CommandSource;
import com.earth2me.essentials.User;
import org.bukkit.Server;

public class Commandfeed extends EssentialsLoopCommand
{
    public Commandfeed() {
        super("feed");
    }
    
    @Override
    protected void run(final Server server, final User user, final String commandLabel, final String[] args) throws Exception {
        if (!user.isAuthorized("essentials.feed.cooldown.bypass")) {
            user.healCooldown();
        }
        if (args.length > 0 && user.isAuthorized("essentials.feed.others")) {
            this.loopOnlinePlayers(server, user.getSource(), true, true, args[0], null);
            return;
        }
        this.feedPlayer(user.getBase());
        user.sendTl("feed", new Object[0]);
    }
    
    @Override
    protected void run(final Server server, final CommandSource sender, final String commandLabel, final String[] args) throws Exception {
        if (args.length < 1) {
            throw new NotEnoughArgumentsException();
        }
        this.loopOnlinePlayers(server, sender, true, true, args[0], null);
    }
    
    @Override
    protected void updatePlayer(final Server server, final CommandSource sender, final User player, final String[] args) throws PlayerExemptException {
        try {
            this.feedPlayer(player.getBase());
            sender.sendTl("feedOther", player.getDisplayName());
        }
        catch (final QuietAbortException ex) {}
    }
    
    private void feedPlayer(final Player player) throws QuietAbortException {
        final int amount = 30;
        final FoodLevelChangeEvent flce = new FoodLevelChangeEvent((HumanEntity)player, 30);
        this.ess.getServer().getPluginManager().callEvent((Event)flce);
        if (flce.isCancelled()) {
            throw new QuietAbortException();
        }
        player.setFoodLevel(Math.min(flce.getFoodLevel(), 20));
        player.setSaturation(10.0f);
        player.setExhaustion(0.0f);
    }
    
    @Override
    protected List<String> getTabCompleteOptions(final Server server, final CommandSource sender, final String commandLabel, final String[] args) {
        if (args.length == 1 && sender.isAuthorized("essentials.feed.others")) {
            return this.getPlayers(server, sender);
        }
        return Collections.emptyList();
    }
}
