// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.commands;

import java.util.Collections;
import java.util.List;
import org.bukkit.entity.Player;
import org.bukkit.event.entity.EntityDamageEvent;
import net.ess3.provider.DamageEventProvider;
import com.earth2me.essentials.User;
import com.earth2me.essentials.CommandSource;
import org.bukkit.Server;

public class Commandkill extends EssentialsLoopCommand
{
    public Commandkill() {
        super("kill");
    }
    
    public void run(final Server server, final CommandSource sender, final String commandLabel, final String[] args) throws Exception {
        if (args.length == 0) {
            throw new NotEnoughArgumentsException();
        }
        this.loopOnlinePlayers(server, sender, true, true, args[0], null);
    }
    
    @Override
    protected void updatePlayer(final Server server, final CommandSource sender, final User user, final String[] args) throws PlayerExemptException {
        final Player matchPlayer = user.getBase();
        if (sender.isPlayer() && user.isAuthorized("essentials.kill.exempt") && !this.ess.getUser(sender.getPlayer()).isAuthorized("essentials.kill.force")) {
            throw new PlayerExemptException("killExempt", new Object[] { matchPlayer.getDisplayName() });
        }
        final DamageEventProvider provider = this.ess.provider(DamageEventProvider.class);
        final EntityDamageEvent ede = provider.callDamageEvent(matchPlayer, (sender.isPlayer() && sender.getPlayer().getName().equals(matchPlayer.getName())) ? EntityDamageEvent.DamageCause.SUICIDE : EntityDamageEvent.DamageCause.CUSTOM, 3.4028234663852886E38);
        if (ede.isCancelled() && sender.isPlayer() && !this.ess.getUser(sender.getPlayer()).isAuthorized("essentials.kill.force")) {
            return;
        }
        ede.getEntity().setLastDamageCause(ede);
        matchPlayer.setHealth(0.0);
        sender.sendTl("kill", matchPlayer.getDisplayName());
    }
    
    @Override
    protected List<String> getTabCompleteOptions(final Server server, final CommandSource sender, final String commandLabel, final String[] args) {
        if (args.length == 1) {
            return this.getPlayers(server, sender);
        }
        return Collections.emptyList();
    }
}
