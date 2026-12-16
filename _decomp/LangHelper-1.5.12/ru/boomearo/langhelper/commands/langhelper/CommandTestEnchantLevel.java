// 
// Decompiled by Procyon v0.6.0
// 

package ru.boomearo.langhelper.commands.langhelper;

import java.util.Collection;
import java.util.Iterator;
import java.util.ArrayList;
import ru.boomearo.langhelper.versions.LangType;
import java.util.Locale;
import java.util.List;
import org.bukkit.command.CommandSender;
import ru.boomearo.langhelper.managers.ConfigManager;
import ru.boomearo.langhelper.LangHelper;
import ru.boomearo.langhelper.versions.DefaultTranslateManager;
import ru.boomearo.langhelper.commands.CommandNodeBukkit;

public class CommandTestEnchantLevel extends CommandNodeBukkit
{
    private final DefaultTranslateManager defaultTranslateManager;
    
    public CommandTestEnchantLevel(final LangHelper plugin, final ConfigManager configManager, final DefaultTranslateManager defaultTranslateManager, final CommandNodeBukkit root) {
        super(plugin, configManager, root, "enchantlevel", "langhelper.command.test.enchantlevel");
        this.defaultTranslateManager = defaultTranslateManager;
    }
    
    @Override
    public List<String> getDescription(final CommandSender sender) {
        return List.of("/langhelper test enchantlevel <language> <level> §8-§6 test enchant level");
    }
    
    @Override
    public void onExecute(final CommandSender sender, final String[] args) {
        if (args.length != 2) {
            this.sendCurrentHelp(sender);
            return;
        }
        LangType laType = null;
        try {
            laType = LangType.valueOf(args[0].toUpperCase(Locale.ROOT));
        }
        catch (final Exception ex) {}
        if (laType == null) {
            sender.sendMessage("Invalid language!");
            return;
        }
        Integer enType = null;
        try {
            enType = Integer.parseInt(args[1]);
        }
        catch (final Exception ex2) {}
        if (enType == null) {
            sender.sendMessage("Invalid number!");
            return;
        }
        sender.sendMessage("Enchantment level: " + this.defaultTranslateManager.getEnchantmentLevelName(enType, laType));
    }
    
    @Override
    public List<String> onSuggest(final CommandSender sender, final String[] args) {
        if (args.length == 1) {
            final List<String> matches = new ArrayList<String>();
            final String search = args[0].toLowerCase(Locale.ROOT);
            for (final LangType lt : this.defaultTranslateManager.getAllTranslateLang()) {
                if (lt.name().toLowerCase(Locale.ROOT).startsWith(search)) {
                    matches.add(lt.name());
                }
            }
            return matches;
        }
        if (args.length == 2) {
            final List<String> matches = new ArrayList<String>();
            final String search = args[1].toLowerCase(Locale.ROOT);
            for (int i = 0; i <= 10; ++i) {
                final String value = "" + i;
                if (value.toLowerCase(Locale.ROOT).startsWith(search)) {
                    matches.add(value);
                }
            }
            return matches;
        }
        return List.of();
    }
}
