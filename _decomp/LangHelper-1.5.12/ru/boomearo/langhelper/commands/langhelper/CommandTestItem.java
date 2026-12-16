// 
// Decompiled by Procyon v0.6.0
// 

package ru.boomearo.langhelper.commands.langhelper;

import java.util.Collection;
import java.util.Iterator;
import java.util.ArrayList;
import org.bukkit.inventory.ItemStack;
import ru.boomearo.langhelper.versions.LangType;
import java.util.Locale;
import org.bukkit.entity.Player;
import java.util.List;
import org.bukkit.command.CommandSender;
import ru.boomearo.langhelper.managers.ConfigManager;
import ru.boomearo.langhelper.LangHelper;
import ru.boomearo.langhelper.versions.DefaultTranslateManager;
import ru.boomearo.langhelper.commands.CommandNodeBukkit;

public class CommandTestItem extends CommandNodeBukkit
{
    private final DefaultTranslateManager defaultTranslateManager;
    
    public CommandTestItem(final LangHelper plugin, final ConfigManager configManager, final DefaultTranslateManager defaultTranslateManager, final CommandNodeBukkit root) {
        super(plugin, configManager, root, "item", "langhelper.command.test.item");
        this.defaultTranslateManager = defaultTranslateManager;
    }
    
    @Override
    public List<String> getDescription(final CommandSender sender) {
        return List.of("/langhelper test item <language> §8-§6 test current holding item");
    }
    
    @Override
    public void onExecute(final CommandSender sender, final String[] args) {
        if (args.length != 1) {
            this.sendCurrentHelp(sender);
            return;
        }
        if (!(sender instanceof Player)) {
            sender.sendMessage("Only for players.");
            return;
        }
        final Player player = (Player)sender;
        LangType type = null;
        try {
            type = LangType.valueOf(args[0].toUpperCase(Locale.ROOT));
        }
        catch (final Exception ex) {}
        if (type == null) {
            sender.sendMessage("Invalid language type!");
            return;
        }
        final ItemStack item = player.getInventory().getItemInMainHand();
        if (item == null) {
            sender.sendMessage("Item is not found!");
            return;
        }
        sender.sendMessage("Item: " + this.defaultTranslateManager.getItemName(item, type));
    }
    
    @Override
    public List<String> onSuggest(final CommandSender sender, final String[] args) {
        if (args.length == 1) {
            final List<String> matches = new ArrayList<String>();
            final String search = args[0].toLowerCase(Locale.ROOT);
            for (final LangType lt : this.defaultTranslateManager.getAllTranslateLang()) {
                if (lt.name().toLowerCase(Locale.ROOT).startsWith(search)) {
                    matches.add(lt.name().toLowerCase(Locale.ROOT));
                }
            }
            return matches;
        }
        return List.of();
    }
}
