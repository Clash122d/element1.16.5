// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.commands;

import com.earth2me.essentials.CommandSource;
import org.bukkit.inventory.ItemStack;
import com.earth2me.essentials.IEssentials;
import com.earth2me.essentials.utils.FloatUtil;
import com.earth2me.essentials.User;
import org.bukkit.Server;

public class Commandsetworth extends EssentialsCommand
{
    public Commandsetworth() {
        super("setworth");
    }
    
    public void run(final Server server, final User user, final String commandLabel, final String[] args) throws Exception {
        if (args.length < 1) {
            throw new NotEnoughArgumentsException();
        }
        ItemStack stack;
        String price;
        if (args.length == 1) {
            stack = user.getItemInHand();
            price = args[0];
        }
        else {
            stack = this.ess.getItemDb().get(args[0]);
            price = args[1];
        }
        this.ess.getWorth().setPrice(this.ess, stack, FloatUtil.parseDouble(price));
        user.sendTl("worthSet", new Object[0]);
    }
    
    public void run(final Server server, final CommandSource sender, final String commandLabel, final String[] args) throws Exception {
        if (args.length < 2) {
            throw new NotEnoughArgumentsException();
        }
        this.ess.getWorth().setPrice(this.ess, this.ess.getItemDb().get(args[0]), FloatUtil.parseDouble(args[1]));
        sender.sendTl("worthSet", new Object[0]);
    }
}
