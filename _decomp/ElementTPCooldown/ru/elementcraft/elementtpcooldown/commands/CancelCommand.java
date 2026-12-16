// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementtpcooldown.commands;

import lombok.Generated;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.ChatColor;
import org.bukkit.entity.Player;
import java.util.Collection;
import java.util.Arrays;
import java.util.ArrayList;
import java.util.List;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import ru.elementcraft.elementtpcooldown.model.CooldownLogic;
import ru.elementcraft.elementtpcooldown.ElementTPCooldown;
import org.bukkit.command.TabCompleter;
import org.bukkit.command.CommandExecutor;

public class CancelCommand implements CommandExecutor, TabCompleter
{
    private final ElementTPCooldown plugin;
    private final CooldownLogic cooldownLogic;
    
    public List<String> onTabComplete(final CommandSender sender, final Command command, final String alias, final String[] args) {
        final List<String> completions = new ArrayList<String>();
        if (alias.equalsIgnoreCase("tpcooldowns")) {
            if (args.length == 1) {
                completions.add("info");
                completions.add("reload");
                completions.add("newcommand");
            }
            else if (args[0].equalsIgnoreCase("newcommand")) {
                if (args.length == 2) {
                    completions.add("\u041a\u043e\u043c\u0430\u043d\u0434\u0430 \u043d\u0430 \u043a\u043e\u0442\u043e\u0440\u0443\u044e \u0432\u044b \u0445\u043e\u0442\u0438\u0442\u0435 \u0434\u043e\u0431\u0430\u0432\u0438\u0442\u044c \u043a\u0443\u043b\u0434\u0430\u0443\u043d");
                }
                else if (args.length == 3) {
                    completions.addAll(Arrays.asList("default", "special"));
                }
            }
        }
        return completions;
    }
    
    public boolean onCommand(final CommandSender sender, final Command command, final String label, final String[] args) {
        if (label.equalsIgnoreCase("tpcooldown_cancel")) {
            if (sender instanceof final Player player) {
                if (this.cooldownLogic.cancelAllCommands(player)) {
                    final String cancelMessage = this.plugin.getConfig().getString("messages.teleport-is-cancel", "");
                    sender.sendMessage(ChatColor.translateAlternateColorCodes('&', cancelMessage));
                }
                return true;
            }
            sender.sendMessage("\u041a\u043e\u043c\u0430\u043d\u0434\u0430 \u0434\u043e\u0441\u0442\u0443\u043f\u043d\u0430 \u0442\u043e\u043b\u044c\u043a\u043e \u0434\u043b\u044f \u0438\u0433\u0440\u043e\u043a\u043e\u0432.");
            return true;
        }
        else {
            if (!sender.hasPermission("tpcooldown.admin")) {
                final String noPermissionMessage = this.plugin.getConfig().getString("messages.no-permission");
                sender.sendMessage(ChatColor.translateAlternateColorCodes('&', noPermissionMessage));
                return true;
            }
            if (!label.equalsIgnoreCase("tpcooldowns")) {
                return false;
            }
            if (args.length == 0) {
                final String useTabMessage = this.plugin.getConfig().getString("messages.use-tab-completer");
                sender.sendMessage(ChatColor.translateAlternateColorCodes('&', useTabMessage));
                return true;
            }
            if (args[0].equalsIgnoreCase("info")) {
                final String infoMessage = """
                                           &f
                                           &c\u2022 &cNeoCooldown &fMade By &5NeoDev &f| Version: &c1.6
                                           &f
                                             &f\u0414\u043e\u0441\u0442\u0443\u043f\u043d\u044b\u0435 \u043a\u043e\u043c\u0430\u043d\u0434\u044b:
                                           &c\u2022 &c/tpcooldowns info &f- \u041f\u0440\u043e\u0441\u043c\u043e\u0442\u0440\u0435\u0442\u044c \u0438\u043d\u0444\u043e\u0440\u043c\u0430\u0446\u0438\u044e \u043e \u043f\u043b\u0430\u0433\u0438\u043d\u0435
                                           &c\u2022 &c/tpcooldowns reload - &f\u041f\u0435\u0440\u0435\u0437\u0430\u0433\u0440\u0443\u0437\u0438\u0442\u044c \u043f\u043b\u0430\u0433\u0438\u043d
                                           &c\u2022 &c/tpcooldowns newcommand - &f\u0414\u043e\u0431\u0430\u0432\u0438\u0442\u044c \u043a\u0443\u043b\u0434\u0430\u0443\u043d \u043d\u0430 \u043a\u043e\u043c\u0430\u043d\u0434\u0443
                                           &f
                                           &f  \u0414\u043e\u0441\u0442\u0443\u043f\u043d\u044b\u0435 \u041f\u0435\u0440\u043c\u0438\u0448\u0435\u043d\u044b:
                                           &c\u2022 &cneocooldown.admin &f- \u041f\u0440\u0430\u0432\u0430 \u043d\u0430 \u0432\u0441\u0435 \u043a\u043e\u043c\u0430\u043d\u0434\u044b \u043f\u043b\u0430\u0433\u0438\u043d\u0430 +\u043f\u0440\u043e\u043f\u0443\u0441\u043a \u043a\u0443\u043b\u0434\u0430\u0443\u043d\u0430
                                           &f""";
                sender.sendMessage(ChatColor.translateAlternateColorCodes('&', infoMessage));
                return true;
            }
            if (args[0].equalsIgnoreCase("reload")) {
                this.plugin.reloadPlugin();
                final String reloadMessage = this.plugin.getConfig().getString("messages.reload");
                sender.sendMessage(ChatColor.translateAlternateColorCodes('&', reloadMessage));
                return true;
            }
            if (!args[0].equalsIgnoreCase("newcommand")) {
                return false;
            }
            if (args.length != 3) {
                sender.sendMessage(String.valueOf(ChatColor.RED) + "\u0418\u0441\u043f\u043e\u043b\u044c\u0437\u0443\u0439\u0442\u0435: /tpcooldowns newcommand <\u043a\u043e\u043c\u0430\u043d\u0434\u0430> <\u0433\u0440\u0443\u043f\u043f\u0430>");
                return true;
            }
            final String newCommand = args[1];
            final String group = args[2];
            final FileConfiguration config = this.plugin.getConfig();
            if (config.isConfigurationSection("command-groups." + group)) {
                final List<String> commandsCooldown = config.getStringList("command-groups." + group + ".commands-cooldown");
                commandsCooldown.add(newCommand);
                config.set("command-groups." + group + ".commands-cooldown", (Object)commandsCooldown);
                this.plugin.saveConfig();
                final String saveReloadMessage = this.plugin.getConfig().getString("messages.save-reload", "&c\u2022 &f\u041f\u0435\u0440\u0435\u0437\u0430\u0433\u0440\u0443\u0437\u0438\u0442\u0435 \u043f\u043b\u0430\u0433\u0438\u043d \u0434\u043b\u044f \u0441\u043e\u0445\u0440\u0430\u043d\u0435\u043d\u0438\u044f \u043a\u043e\u043c\u0430\u043d\u0434\u044b");
                sender.sendMessage(ChatColor.translateAlternateColorCodes('&', saveReloadMessage));
            }
            else {
                sender.sendMessage(String.valueOf(ChatColor.RED) + "\u0413\u0440\u0443\u043f\u043f\u0430 " + group + " \u041d\u0435 \u043d\u0430\u0439\u0434\u0435\u043d\u0430.");
            }
            return true;
        }
    }
    
    @Generated
    public CancelCommand(final ElementTPCooldown plugin, final CooldownLogic cooldownLogic) {
        this.plugin = plugin;
        this.cooldownLogic = cooldownLogic;
    }
}
