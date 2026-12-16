// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementstatsfortop.commands;

import org.bukkit.command.CommandSender;
import java.util.Collections;
import java.util.List;
import ru.elementcraft.elementstatsfortop.managers.ConfigManager;
import ru.elementcraft.elementstatsfortop.managers.StatisticsManager;

public class CommandSave extends CommandNodeBukkit
{
    private final StatisticsManager statisticsManager;
    
    public CommandSave(final ConfigManager configManager, final CommandNodeBukkit root, final StatisticsManager statisticsManager) {
        super(configManager, root, "save", "elementstatsfortop.command.save");
        this.statisticsManager = statisticsManager;
    }
    
    @Override
    public List<String> getDescription() {
        return Collections.singletonList(this.configManager.getMessage("command_save"));
    }
    
    @Override
    public void onExecute(final CommandSender sender, final String[] args) {
        if (args.length != 0) {
            this.sendCurrentHelp(sender);
            return;
        }
        this.statisticsManager.save();
        sender.sendMessage(this.configManager.getMessage("players_saved"));
    }
}
