// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.commands;

import java.util.Collections;
import java.util.Collection;
import java.util.ArrayList;
import java.util.List;
import java.util.Iterator;
import com.earth2me.essentials.Kit;
import java.util.Locale;
import com.earth2me.essentials.User;
import org.bukkit.Server;

public class Commandshowkit extends EssentialsCommand
{
    public Commandshowkit() {
        super("showkit");
    }
    
    public void run(final Server server, final User user, final String commandLabel, final String[] args) throws Exception {
        if (args.length != 1) {
            throw new NotEnoughArgumentsException();
        }
        for (final String kitName : args[0].toLowerCase(Locale.ENGLISH).split(",")) {
            user.sendTl("kitContains", kitName);
            for (final String s : new Kit(kitName, this.ess).getItems()) {
                user.sendTl("kitItem", s);
            }
        }
    }
    
    @Override
    protected List<String> getTabCompleteOptions(final Server server, final User user, final String commandLabel, final String[] args) {
        if (args.length == 1) {
            return new ArrayList<String>(this.ess.getKits().getKitKeys());
        }
        return Collections.emptyList();
    }
}
