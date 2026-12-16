// 
// Decompiled by Procyon v0.6.0
// 

package fr.k0bus.creativemanager.commands.cm;

import fr.k0bus.creativemanager_libs.k0buscore.utils.StringUtils;
import org.bukkit.command.CommandSender;
import fr.k0bus.creativemanager.CreativeManager;
import fr.k0bus.creativemanager.commands.SubCommands;

public class ReloadSubCommands extends SubCommands
{
    public ReloadSubCommands(final CreativeManager instance) {
        super(instance, "creativemanager.admin", false);
    }
    
    @Override
    protected void run(final CommandSender sender, final String[] args) {
        this.plugin.loadConfigManager();
        sender.sendMessage(CreativeManager.TAG + StringUtils.translateColor("&5Configuration reloaded !"));
    }
}
