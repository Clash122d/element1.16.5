// 
// Decompiled by Procyon v0.6.0
// 

package ru.boomearo.langhelper.commands.langhelper;

import java.util.List;
import org.bukkit.command.CommandSender;
import ru.boomearo.langhelper.managers.ConfigManager;
import ru.boomearo.langhelper.LangHelper;
import ru.boomearo.langhelper.versions.DefaultTranslateManager;
import ru.boomearo.langhelper.commands.CommandNodeBukkit;

public class CommandReload extends CommandNodeBukkit
{
    private final DefaultTranslateManager defaultTranslateManager;
    
    public CommandReload(final LangHelper plugin, final ConfigManager configManager, final DefaultTranslateManager defaultTranslateManager, final CommandNodeBukkit root) {
        super(plugin, configManager, root, "reload", "langhelper.command.reload");
        this.defaultTranslateManager = defaultTranslateManager;
    }
    
    @Override
    public List<String> getDescription(final CommandSender sender) {
        return List.of("/langhelper reload §8-§6 reload configuration");
    }
    
    @Override
    public void onExecute(final CommandSender sender, final String[] args) {
        if (args.length != 0) {
            this.sendCurrentHelp(sender);
            return;
        }
        this.configManager.load();
        this.defaultTranslateManager.reloadLanguages();
        sender.sendMessage("Configuration successfully reloaded!");
    }
}
