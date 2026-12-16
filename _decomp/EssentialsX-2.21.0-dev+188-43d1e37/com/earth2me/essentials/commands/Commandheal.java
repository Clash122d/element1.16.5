// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.commands;

import java.util.Collections;
import java.util.List;
import java.util.Iterator;
import org.bukkit.entity.Player;
import org.bukkit.potion.PotionEffect;
import org.bukkit.event.Event;
import org.bukkit.entity.Entity;
import org.bukkit.event.entity.EntityRegainHealthEvent;
import com.earth2me.essentials.CommandSource;
import com.earth2me.essentials.User;
import org.bukkit.Server;

public class Commandheal extends EssentialsLoopCommand
{
    public Commandheal() {
        super("heal");
    }
    
    public void run(final Server server, final User user, final String commandLabel, final String[] args) throws Exception {
        if (!user.isAuthorized("essentials.heal.cooldown.bypass")) {
            user.healCooldown();
        }
        if (args.length > 0 && user.isAuthorized("essentials.heal.others")) {
            this.loopOnlinePlayers(server, user.getSource(), true, true, args[0], null);
            return;
        }
        this.updatePlayer(server, user.getSource(), user, args);
    }
    
    public void run(final Server server, final CommandSource sender, final String commandLabel, final String[] args) throws Exception {
        if (args.length < 1) {
            throw new NotEnoughArgumentsException();
        }
        this.loopOnlinePlayers(server, sender, true, true, args[0], null);
    }
    
    @Override
    protected void updatePlayer(final Server server, final CommandSource sender, final User user, final String[] args) throws PlayerExemptException {
        try {
            final Player player = user.getBase();
            if (player.getHealth() == 0.0) {
                throw new PlayerExemptException("healDead", new Object[0]);
            }
            final double amount = player.getMaxHealth() - player.getHealth();
            final EntityRegainHealthEvent erhe = new EntityRegainHealthEvent((Entity)player, amount, EntityRegainHealthEvent.RegainReason.CUSTOM);
            this.ess.getServer().getPluginManager().callEvent((Event)erhe);
            if (erhe.isCancelled()) {
                throw new QuietAbortException();
            }
            double newAmount = player.getHealth() + erhe.getAmount();
            if (newAmount > player.getMaxHealth()) {
                newAmount = player.getMaxHealth();
            }
            player.setHealth(newAmount);
            player.setFoodLevel(20);
            player.setFireTicks(0);
            user.sendTl("heal", new Object[0]);
            if (this.ess.getSettings().isRemovingEffectsOnHeal()) {
                for (final PotionEffect effect : player.getActivePotionEffects()) {
                    player.removePotionEffect(effect.getType());
                }
            }
            sender.sendTl("healOther", user.getDisplayName());
        }
        catch (final QuietAbortException ex) {}
    }
    
    @Override
    protected List<String> getTabCompleteOptions(final Server server, final CommandSource sender, final String commandLabel, final String[] args) {
        if (args.length == 1 && sender.isAuthorized("essentials.heal.others")) {
            return this.getPlayers(server, sender);
        }
        return Collections.emptyList();
    }
}
