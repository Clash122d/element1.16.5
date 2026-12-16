// 
// Decompiled by Procyon v0.6.0
// 

package fr.k0bus.creativemanager.commands.cm;

import fr.k0bus.creativemanager.CreativeManager;
import fr.k0bus.creativemanager.commands.SubCommands;

public class CreativeManagerCommands extends SubCommands
{
    public CreativeManagerCommands(final CreativeManager instance) {
        super(instance);
        this.registerCommands("reload", new ReloadSubCommands(this.getPlugin()));
        this.registerCommands("settings", new SettingsSubCommands(this.getPlugin()));
        this.registerCommands("infos", new InfosSubCommands(this.getPlugin()));
        this.setDefaultSubCmd("infos");
    }
}
