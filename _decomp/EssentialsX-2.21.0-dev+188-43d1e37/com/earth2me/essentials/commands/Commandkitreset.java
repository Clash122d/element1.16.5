// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.commands;

import java.util.Collections;
import java.util.Collection;
import java.util.ArrayList;
import java.util.List;
import com.earth2me.essentials.CommandSource;
import net.ess3.api.TranslatableException;
import com.earth2me.essentials.User;
import org.bukkit.Server;

public class Commandkitreset extends EssentialsCommand
{
    public Commandkitreset() {
        super("kitreset");
    }
    
    @Override
    protected void run(final Server server, final User user, final String commandLabel, final String[] args) throws Exception {
        if (args.length < 1) {
            throw new NotEnoughArgumentsException();
        }
        final String kitName = args[0];
        if (this.ess.getKits().getKit(kitName) == null) {
            throw new TranslatableException("kitNotFound", new Object[0]);
        }
        User target = user;
        if (args.length > 1 && user.isAuthorized("essentials.kitreset.others")) {
            target = this.getPlayer(server, user, args, 1);
        }
        target.setKitTimestamp(kitName, 0L);
        if (user.equals(target)) {
            user.sendTl("kitReset", kitName);
        }
        else {
            user.sendTl("kitResetOther", kitName, target.getDisplayName());
        }
    }
    
    @Override
    protected void run(final Server server, final CommandSource sender, final String commandLabel, final String[] args) throws Exception {
        if (args.length < 2) {
            throw new NotEnoughArgumentsException();
        }
        final String kitName = args[0];
        if (this.ess.getKits().getKit(kitName) == null) {
            throw new TranslatableException("kitNotFound", new Object[0]);
        }
        final User target = this.getPlayer(server, sender, args, 1);
        target.setKitTimestamp(kitName, 0L);
        sender.sendTl("kitResetOther", kitName, target.getDisplayName());
    }
    
    @Override
    protected List<String> getTabCompleteOptions(final Server server, final CommandSource sender, final String commandLabel, final String[] args) {
        if (args.length == 1) {
            return new ArrayList<String>(this.ess.getKits().getKitKeys());
        }
        if (args.length == 2 && sender.isAuthorized("essentials.kitreset.others")) {
            return this.getPlayers(server, sender);
        }
        return Collections.emptyList();
    }
}
