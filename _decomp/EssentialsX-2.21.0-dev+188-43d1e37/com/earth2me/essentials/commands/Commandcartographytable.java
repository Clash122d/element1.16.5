// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.commands;

import net.ess3.provider.ContainerProvider;
import com.earth2me.essentials.User;
import org.bukkit.Server;

public class Commandcartographytable extends EssentialsCommand
{
    public Commandcartographytable() {
        super("cartographytable");
    }
    
    public void run(final Server server, final User user, final String commandLabel, final String[] args) throws Exception {
        final ContainerProvider containerProvider = this.ess.provider(ContainerProvider.class);
        if (containerProvider == null) {
            user.sendTl("unsupportedBrand", new Object[0]);
            return;
        }
        containerProvider.openCartographyTable(user.getBase());
    }
}
