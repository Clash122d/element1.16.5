// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementstatsfortop.commands;

import org.bukkit.plugin.java.JavaPlugin;
import ru.elementcraft.elementstatsfortop.ElementStatsForTop;
import org.bukkit.command.CommandSender;
import java.util.Collections;
import java.util.List;
import ru.elementcraft.elementstatsfortop.managers.ConfigManager;

public class CommandReload extends CommandNodeBukkit
{
    public CommandReload(final ConfigManager configManager, final CommandNodeBukkit root) {
        super(configManager, root, "reload", "elementstatsfortop.command.reload");
    }
    
    @Override
    public List<String> getDescription() {
        return Collections.singletonList(this.configManager.getMessage("command_reload"));
    }
    
    @Override
    public void onExecute(final CommandSender sender, final String[] args) {
        if (args.length != 0) {
            this.sendCurrentHelp(sender);
            return;
        }
        this.configManager.load(ElementStatsForTop.getInstance());
        sender.sendMessage(this.configManager.getMessage("configuration_reloaded"));
    }
}
