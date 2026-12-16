// 
// Decompiled by Procyon v0.6.0
// 

package fr.k0bus.creativemanager.commands.cm;

import org.bukkit.entity.Player;
import fr.k0bus.creativemanager.gui.settings.ProtectionSettingGui;
import org.bukkit.command.CommandSender;
import fr.k0bus.creativemanager.CreativeManager;
import fr.k0bus.creativemanager.commands.SubCommands;

public class SettingsSubCommands extends SubCommands
{
    public SettingsSubCommands(final CreativeManager instance) {
        super(instance, "creativemanager.admin", true);
    }
    
    @Override
    protected void run(final CommandSender sender, final String[] args) {
        new ProtectionSettingGui(this.plugin).open((Player)sender);
    }
}
