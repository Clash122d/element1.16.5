// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.spawn;

import java.util.Collections;
import java.util.List;
import com.earth2me.essentials.CommandSource;
import com.earth2me.essentials.User;
import org.bukkit.Server;
import com.earth2me.essentials.commands.EssentialsCommand;

public class Commandsetspawn extends EssentialsCommand
{
    public Commandsetspawn() {
        super("setspawn");
    }
    
    public void run(final Server server, final User user, final String commandLabel, final String[] args) {
        final String group = (args.length > 0) ? getFinalArg(args, 0) : "default";
        ((SpawnStorage)this.module).setSpawn(user.getLocation(), group);
        user.sendTl("spawnSet", new Object[] { group });
    }
    
    protected List<String> getTabCompleteOptions(final Server server, final CommandSource sender, final String commandLabel, final String[] args) {
        return Collections.emptyList();
    }
}
