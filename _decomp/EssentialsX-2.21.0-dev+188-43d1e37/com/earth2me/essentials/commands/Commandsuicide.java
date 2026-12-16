// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.commands;

import java.util.Collections;
import java.util.List;
import com.earth2me.essentials.IUser;
import org.bukkit.event.entity.EntityDamageEvent;
import net.ess3.provider.DamageEventProvider;
import com.earth2me.essentials.User;
import org.bukkit.Server;

public class Commandsuicide extends EssentialsCommand
{
    public Commandsuicide() {
        super("suicide");
    }
    
    public void run(final Server server, final User user, final String commandLabel, final String[] args) throws Exception {
        final DamageEventProvider provider = this.ess.provider(DamageEventProvider.class);
        final EntityDamageEvent ede = provider.callDamageEvent(user.getBase(), EntityDamageEvent.DamageCause.SUICIDE, 3.4028234663852886E38);
        ede.getEntity().setLastDamageCause(ede);
        user.getBase().setHealth(0.0);
        user.sendTl("suicideMessage", new Object[0]);
        user.setDisplayNick();
        this.ess.broadcastTl(user, "suicideSuccess", new Object[] { user.getDisplayName() });
    }
    
    @Override
    protected List<String> getTabCompleteOptions(final Server server, final User user, final String commandLabel, final String[] args) {
        return Collections.emptyList();
    }
}
