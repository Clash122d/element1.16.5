// 
// Decompiled by Procyon v0.6.0
// 

package me.jet315.antiafkpro.commands;

import me.jet315.antiafkpro.utils.Utils;
import org.bukkit.command.CommandSender;
import me.jet315.antiafkpro.JetsAntiAFKPro;

public class ReloadCommand extends CommandExecutor
{
    private JetsAntiAFKPro instance;
    
    public ReloadCommand(final JetsAntiAFKPro instance) {
        this.instance = instance;
        this.setCommand("reload");
        this.setPermission("jetsantiafkpro.admin.reload");
        this.setLength(1);
        this.setBoth();
        this.setUsage("/playtime reload");
    }
    
    @Override
    public void execute(final CommandSender commandSender, final String[] array) {
        final long currentTimeMillis = System.currentTimeMillis();
        this.instance.reloadConfiguration();
        commandSender.sendMessage(Utils.translateColorCodes("&aReload Complete: &6" + (System.currentTimeMillis() - currentTimeMillis) + "ms"));
    }
}
