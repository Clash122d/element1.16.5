// 
// Decompiled by Procyon v0.6.0
// 

package ru.boomearo.langhelper.commands.langhelper;

import java.util.List;
import org.bukkit.command.CommandSender;
import ru.boomearo.langhelper.managers.ConfigManager;
import ru.boomearo.langhelper.LangHelper;
import ru.boomearo.langhelper.commands.CommandNodeBukkit;

public class CommandMain extends CommandNodeBukkit
{
    public CommandMain(final LangHelper plugin, final ConfigManager configManager) {
        super(plugin, configManager, null, "root", "langhelper.command");
    }
    
    @Override
    public List<String> getDescription(final CommandSender sender) {
        return List.of("/langhelper §8-§6 current page");
    }
    
    @Override
    public void onExecute(final CommandSender sender, final String[] args) {
        this.sendHelp(sender);
    }
}
