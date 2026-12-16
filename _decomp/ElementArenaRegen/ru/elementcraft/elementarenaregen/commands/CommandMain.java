// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementarenaregen.commands;

import org.bukkit.command.CommandSender;
import java.util.Collections;
import java.util.List;
import ru.elementcraft.elementarenaregen.managers.ConfigManager;

public class CommandMain extends CommandNodeBukkit
{
    public CommandMain(final ConfigManager configManager) {
        super(configManager, null, "root", "elementarenaregen.command");
    }
    
    @Override
    public List<String> getDescription() {
        return Collections.singletonList(this.configManager.getMessage("command_main"));
    }
    
    @Override
    public void onExecute(final CommandSender sender, final String[] args) {
        this.sendHelp(sender);
    }
}
