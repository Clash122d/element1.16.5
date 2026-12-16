// 
// Decompiled by Procyon v0.6.0
// 

package fr.k0bus.creativemanager.commands.cm.data;

import fr.k0bus.creativemanager.CreativeManager;
import fr.k0bus.creativemanager.commands.SubCommands;

public class DataSubCommands extends SubCommands
{
    public DataSubCommands(final CreativeManager instance) {
        super(instance, "creativemanager.admin", false);
        this.registerCommands("purge", new DataPurgeSubCommands(this.getPlugin()));
    }
}
