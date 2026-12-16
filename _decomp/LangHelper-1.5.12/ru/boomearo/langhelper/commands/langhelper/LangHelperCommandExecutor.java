// 
// Decompiled by Procyon v0.6.0
// 

package ru.boomearo.langhelper.commands.langhelper;

import java.util.Collection;
import java.util.ArrayList;
import java.util.List;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import ru.boomearo.langhelper.commands.CommandNode;
import ru.boomearo.langhelper.versions.DefaultTranslateManager;
import ru.boomearo.langhelper.managers.ConfigManager;
import ru.boomearo.langhelper.LangHelper;
import ru.boomearo.langhelper.commands.CommandNodeBukkit;
import org.bukkit.command.TabCompleter;
import org.bukkit.command.CommandExecutor;

public class LangHelperCommandExecutor implements CommandExecutor, TabCompleter
{
    private final CommandNodeBukkit node;
    
    public LangHelperCommandExecutor(final LangHelper plugin, final ConfigManager mainConfig, final DefaultTranslateManager defaultTranslateManager) {
        final CommandMain root = new CommandMain(plugin, mainConfig);
        root.addNode(new CommandReload(plugin, mainConfig, defaultTranslateManager, root));
        root.addNode(new CommandTest(plugin, mainConfig, defaultTranslateManager, root));
        this.node = root;
    }
    
    public boolean onCommand(final CommandSender sender, final Command command, final String label, final String[] args) {
        ((CommandNode<CommandSender, D>)this.node).execute(sender, args);
        return true;
    }
    
    public List<String> onTabComplete(final CommandSender sender, final Command command, final String label, final String[] args) {
        return new ArrayList<String>(((CommandNode<CommandSender, D>)this.node).suggest(sender, args));
    }
}
