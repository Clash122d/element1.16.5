// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.commands;

import org.bukkit.inventory.InventoryHolder;
import com.earth2me.essentials.User;
import org.bukkit.Server;

public class Commanddisposal extends EssentialsCommand
{
    public Commanddisposal() {
        super("disposal");
    }
    
    @Override
    protected void run(final Server server, final User user, final String commandLabel, final String[] args) throws Exception {
        user.sendTl("openingDisposal", new Object[0]);
        user.getBase().openInventory(this.ess.getServer().createInventory((InventoryHolder)user.getBase(), 36, user.playerTl("disposal", new Object[0])));
    }
}
