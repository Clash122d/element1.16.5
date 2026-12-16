// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.commands;

import java.util.Collections;
import java.util.Collection;
import java.util.ArrayList;
import java.util.List;
import net.ess3.api.TranslatableException;
import com.earth2me.essentials.CommandSource;
import org.bukkit.Server;

public class Commanddeljail extends EssentialsCommand
{
    public Commanddeljail() {
        super("deljail");
    }
    
    @Override
    protected void run(final Server server, final CommandSource sender, final String commandLabel, final String[] args) throws Exception {
        if (args.length == 0) {
            throw new NotEnoughArgumentsException();
        }
        if (this.ess.getJails().getJail(args[0]) == null) {
            throw new TranslatableException("jailNotExist", new Object[0]);
        }
        this.ess.getJails().removeJail(args[0]);
        sender.sendTl("deleteJail", args[0]);
    }
    
    @Override
    protected List<String> getTabCompleteOptions(final Server server, final CommandSource sender, final String commandLabel, final String[] args) {
        if (args.length == 1) {
            try {
                return new ArrayList<String>(this.ess.getJails().getList());
            }
            catch (final Exception e) {
                return Collections.emptyList();
            }
        }
        return Collections.emptyList();
    }
}
