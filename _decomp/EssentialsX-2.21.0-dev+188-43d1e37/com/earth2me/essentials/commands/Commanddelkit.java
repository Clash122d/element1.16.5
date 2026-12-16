// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.commands;

import java.util.Collections;
import com.google.common.collect.Lists;
import java.util.List;
import com.earth2me.essentials.Kit;
import com.earth2me.essentials.User;
import com.earth2me.essentials.CommandSource;
import org.bukkit.Server;

public class Commanddelkit extends EssentialsCommand
{
    public Commanddelkit() {
        super("delkit");
    }
    
    public void run(final Server server, final CommandSource sender, final String commandLabel, final String[] args) throws Exception {
        if (args.length == 0) {
            final String kitList = this.ess.getKits().listKits(this.ess, null);
            sender.sendTl((kitList.length() > 0) ? "kits" : "noKits", kitList);
            throw new NoChargeException();
        }
        final String kitName = this.ess.getKits().matchKit(args[0]);
        final Kit kit = new Kit(kitName, this.ess);
        if (sender.getPlayer() != null) {
            kit.checkPerms(this.ess.getUser(sender.getPlayer()));
        }
        this.ess.getKits().removeKit(kitName);
        sender.sendTl("deleteKit", kitName);
    }
    
    @Override
    protected List<String> getTabCompleteOptions(final Server server, final CommandSource sender, final String commandLabel, final String[] args) {
        if (args.length == 1) {
            return Lists.newArrayList((Iterable)this.ess.getKits().getKitKeys());
        }
        return Collections.emptyList();
    }
}
