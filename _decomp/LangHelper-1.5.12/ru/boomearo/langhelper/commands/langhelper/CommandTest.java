// 
// Decompiled by Procyon v0.6.0
// 

package ru.boomearo.langhelper.commands.langhelper;

import java.util.List;
import org.bukkit.command.CommandSender;
import ru.boomearo.langhelper.commands.CommandNode;
import ru.boomearo.langhelper.versions.DefaultTranslateManager;
import ru.boomearo.langhelper.managers.ConfigManager;
import ru.boomearo.langhelper.LangHelper;
import ru.boomearo.langhelper.commands.CommandNodeBukkit;

public class CommandTest extends CommandNodeBukkit
{
    public CommandTest(final LangHelper plugin, final ConfigManager configManager, final DefaultTranslateManager defaultTranslateManager, final CommandNodeBukkit root) {
        super(plugin, configManager, root, "test", "langhelper.command.test");
        this.addNode(new CommandTestAll(plugin, configManager, defaultTranslateManager, root));
        this.addNode(new CommandTestBiome(plugin, configManager, defaultTranslateManager, root));
        this.addNode(new CommandTestEnchant(plugin, configManager, defaultTranslateManager, root));
        this.addNode(new CommandTestEnchantLevel(plugin, configManager, defaultTranslateManager, root));
        this.addNode(new CommandTestEntity(plugin, configManager, defaultTranslateManager, root));
        this.addNode(new CommandTestItem(plugin, configManager, defaultTranslateManager, root));
        this.addNode(new CommandTestPotionEffect(plugin, configManager, defaultTranslateManager, root));
    }
    
    @Override
    public List<String> getDescription(final CommandSender sender) {
        return List.of("/langhelper test §8-§6 test translations");
    }
    
    @Override
    public void onExecute(final CommandSender sender, final String[] args) {
        this.sendHelp(sender);
    }
}
