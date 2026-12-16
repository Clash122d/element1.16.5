// 
// Decompiled by Procyon v0.6.0
// 

package ru.cyanoriss.leetrecipes;

import java.util.stream.Collector;
import java.util.stream.Collectors;
import org.jetbrains.annotations.Nullable;
import java.util.Collections;
import org.bukkit.inventory.ItemStack;
import java.util.Iterator;
import net.kyori.adventure.text.event.ClickEvent;
import net.kyori.adventure.text.event.HoverEventSource;
import net.kyori.adventure.text.event.HoverEvent;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.TextComponent;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.command.Command;
import org.jetbrains.annotations.NotNull;
import org.bukkit.command.CommandSender;
import java.util.Arrays;
import java.util.List;
import org.bukkit.command.TabExecutor;

public class LeetRecipesCommand implements TabExecutor
{
    private final LeetRecipes plugin;
    private final List<String> subCommands;
    
    public LeetRecipesCommand(final LeetRecipes plugin) {
        this.subCommands = Arrays.asList("reload", "copy");
        this.plugin = plugin;
    }
    
    private void usage(final CommandSender sender) {
        sender.sendMessage("\u0418\u0441\u043f\u043e\u043b\u044c\u0437\u043e\u0432\u0430\u043d\u0438\u0435:");
        sender.sendMessage("/leetrecipes reload - \u043f\u0435\u0440\u0435\u0437\u0430\u0433\u0440\u0443\u0437\u0438\u0442\u044c \u043a\u043e\u043d\u0444\u0438\u0433");
        sender.sendMessage("/leetrecipes copy - \u0441\u043a\u043e\u043f\u0438\u0440\u043e\u0432\u0430\u0442\u044c \u043f\u0440\u0435\u0434\u043c\u0435\u0442 \u0432 \u0440\u0443\u043a\u0435 \u043a\u0430\u043a \u0441\u0442\u0440\u043e\u043a\u0443");
    }
    
    public boolean onCommand(@NotNull final CommandSender sender, @NotNull final Command command, @NotNull final String label, @NotNull final String[] args) {
        if (!sender.hasPermission("leetrecipes.use")) {
            return true;
        }
        if (args.length == 0) {
            this.usage(sender);
            return true;
        }
        if (args[0].equalsIgnoreCase("reload")) {
            this.plugin.reloadConfig();
            Recipes.unregister();
            for (final String key : this.plugin.getConfig().getConfigurationSection("recipes").getKeys(false)) {
                Recipes.register(this.plugin.getConfig().getConfigurationSection("recipes." + key), key);
            }
            sender.sendMessage("\u041a\u043e\u043d\u0444\u0438\u0433\u0443\u0440\u0430\u0446\u0438\u044f \u043f\u0435\u0440\u0435\u0437\u0430\u0433\u0440\u0443\u0436\u0435\u043d\u0430");
            return true;
        }
        if (!args[0].equalsIgnoreCase("copy")) {
            this.usage(sender);
            return true;
        }
        if (!(sender instanceof Player)) {
            sender.sendMessage("\u042d\u0442\u0430 \u043a\u043e\u043c\u0430\u043d\u0434\u0430 \u0434\u043e\u0441\u0442\u0443\u043f\u043d\u0430 \u0442\u043e\u043b\u044c\u043a\u043e \u0432 \u0438\u0433\u0440\u0435");
            return true;
        }
        final Player player = (Player)sender;
        final ItemStack item = player.getInventory().getItemInMainHand().clone();
        if (item.getType() == Material.AIR) {
            player.sendMessage("\u0412\u043e\u0437\u044c\u043c\u0438\u0442\u0435 \u0432 \u0440\u0443\u043a\u0443 \u043f\u0440\u0435\u0434\u043c\u0435\u0442!");
            return true;
        }
        final String itemToString = item.toString();
        final String message = itemToString.substring(0, Math.min(itemToString.length(), 35)) + "... (\u041d\u0430\u0436\u043c\u0438\u0442\u0435, \u0447\u0442\u043e\u0431\u044b \u0441\u043a\u043e\u043f\u0438\u0440\u043e\u0432\u0430\u0442\u044c)";
        final Component component = ((TextComponent)Component.text(message).hoverEvent((HoverEventSource)HoverEvent.showText((Component)Component.text("\u0421\u043a\u043e\u043f\u0438\u0440\u043e\u0432\u0430\u0442\u044c")))).clickEvent(ClickEvent.copyToClipboard(Items.itemStackToString(item)));
        player.sendMessage(component);
        return true;
    }
    
    @Nullable
    public List<String> onTabComplete(@NotNull final CommandSender sender, @NotNull final Command command, @NotNull final String alias, @NotNull final String[] args) {
        if (args.length == 1 && sender.hasPermission("leetrecipes.use")) {
            return this.filter(this.subCommands, args[0]);
        }
        return Collections.emptyList();
    }
    
    private List<String> filter(final List<String> list, final String input) {
        return list.stream().filter(line -> line.toLowerCase().startsWith(input.toLowerCase())).collect((Collector<? super Object, ?, List<String>>)Collectors.toList());
    }
}
