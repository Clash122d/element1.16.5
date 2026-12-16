// 
// Decompiled by Procyon v0.6.0
// 

package me.jet315.antiafkpro.commands;

import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Function;
import java.util.Collection;
import java.util.ArrayList;
import java.util.List;
import java.util.Iterator;
import me.jet315.antiafkpro.manager.AFKPlayer;
import org.bukkit.inventory.Inventory;
import org.bukkit.command.ConsoleCommandSender;
import org.bukkit.ChatColor;
import me.clip.placeholderapi.PlaceholderAPI;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import java.util.HashMap;
import java.util.Map;
import me.jet315.antiafkpro.database.DataController;
import me.jet315.antiafkpro.manager.PlayerController;
import me.jet315.antiafkpro.gui.GUIController;
import me.jet315.antiafkpro.properties.Messages;
import me.jet315.antiafkpro.properties.Properties;
import me.jet315.antiafkpro.JetsAntiAFKPro;
import org.bukkit.command.TabCompleter;
import org.bukkit.command.CommandExecutor;

public class CommandHandler implements CommandExecutor, TabCompleter
{
    private JetsAntiAFKPro plugin;
    private Properties properties;
    private Messages messages;
    private GUIController guiController;
    private PlayerController playerController;
    private DataController dataController;
    private Map<String, me.jet315.antiafkpro.commands.CommandExecutor> commands;
    
    public CommandHandler(final JetsAntiAFKPro plugin, final Properties properties, final Messages messages, final GUIController guiController, final PlayerController playerController, final DataController dataController) {
        this.commands = new HashMap<String, me.jet315.antiafkpro.commands.CommandExecutor>();
        this.plugin = plugin;
        this.properties = properties;
        this.messages = messages;
        this.guiController = guiController;
        this.playerController = playerController;
        this.dataController = dataController;
    }
    
    public void enable() {
        this.commands.put("reload", new ReloadCommand(this.plugin));
        this.commands.put("about", new AboutCommand(this.plugin));
        this.commands.put("playtime", new PlayTimeCommand(this.plugin, this.dataController, this.playerController, this.messages, this.properties));
        this.commands.put("set", new SetPlayTimeCommand(this.plugin, this.playerController, this.dataController, this.messages));
        this.commands.put("top", new TopTenCommand(this.plugin, this.messages));
        this.commands.put("info", new InfoPlayerCommand(this.playerController, this.messages));
        this.commands.put("add", new PlayTimeAddCommand(this.playerController, this.messages));
    }
    
    public boolean onCommand(final CommandSender commandSender, final Command command, final String s, String[] array) {
        if (!command.getName().equalsIgnoreCase("antiafkpro")) {
            return false;
        }
        if (array.length == 0) {
            if (commandSender instanceof Player) {
                if (!commandSender.hasPermission("jetsantiafkpro.menu")) {
                    commandSender.sendMessage(this.messages.getNoPermission().replaceAll("%PREFIX%", this.properties.getPluginPrefix()));
                    return false;
                }
                if (this.properties.isUseInventory()) {
                    final Inventory timeInventory = this.guiController.getTimeInventory((Player)commandSender);
                    if (timeInventory != null) {
                        ((Player)commandSender).openInventory(timeInventory);
                    }
                    else {
                        commandSender.sendMessage(this.messages.getFailedToLoadStats());
                    }
                }
                else {
                    final AFKPlayer afkPlayer = this.playerController.getAFKPlayer((Player)commandSender);
                    if (afkPlayer != null) {
                        final int[] playtime = afkPlayer.getPlaytime(true);
                        final String value = String.valueOf(playtime[0]);
                        final String value2 = String.valueOf(playtime[1]);
                        final String value3 = String.valueOf(playtime[2]);
                        final String value4 = String.valueOf(playtime[3]);
                        final String value5 = String.valueOf(afkPlayer.getSecondsPlayed());
                        final Iterator<String> iterator = this.messages.getPlaytimeMessage().iterator();
                        while (iterator.hasNext()) {
                            String s2 = iterator.next().replaceAll("%TIME_PLAYED_DAYS%", value).replaceAll("%TIME_PLAYED_HOURS%", value2).replaceAll("%TIME_PLAYED_MINUTES%", value3).replaceAll("%TIME_PLAYED_SECONDS%", value4).replaceAll("%TIME_PLAYED_SECONDS_UNFORMATTED%", value5);
                            if (Bukkit.getPluginManager().getPlugin("PlaceholderAPI") != null) {
                                s2 = PlaceholderAPI.setPlaceholders(afkPlayer.getPlayer(), s2);
                            }
                            commandSender.sendMessage(s2);
                        }
                    }
                    else {
                        commandSender.sendMessage(this.messages.getFailedToLoadStats());
                    }
                }
            }
            else {
                commandSender.sendMessage(this.properties.getPluginPrefix() + ChatColor.RED + "This command is for players only. Check other players time using /afk <player>");
            }
            return false;
        }
        final String lowerCase = array[0].toLowerCase();
        if (array.length == 1 && !this.commands.containsKey(lowerCase)) {
            array = new String[] { "playtime", lowerCase };
        }
        if (!this.properties.isStorePlayerTime() && array[0].equalsIgnoreCase("playtime")) {
            commandSender.sendMessage(this.messages.getFailedToLoadStats());
            return true;
        }
        if (!this.commands.containsKey(array[0].toLowerCase())) {
            return false;
        }
        final me.jet315.antiafkpro.commands.CommandExecutor commandExecutor = this.commands.get(array[0].toLowerCase());
        if (commandExecutor.getPermission() != null && !commandSender.hasPermission(commandExecutor.getPermission())) {
            commandSender.sendMessage(this.messages.getNoPermission().replaceAll("%PREFIX%", this.properties.getPluginPrefix()));
            return true;
        }
        if (!commandExecutor.isBoth()) {
            if (commandExecutor.isConsole() && commandSender instanceof Player) {
                commandSender.sendMessage(ChatColor.RED + "Only console can use that command!");
                return true;
            }
            if (commandExecutor.isPlayer() && commandSender instanceof ConsoleCommandSender) {
                commandSender.sendMessage(ChatColor.RED + "Only players can use that command!");
                return true;
            }
        }
        if (commandExecutor.getLength() > array.length && !commandExecutor.getCommand().equalsIgnoreCase("add") && (!commandExecutor.getCommand().equalsIgnoreCase("set") || array.length < 2)) {
            commandSender.sendMessage(commandExecutor.getUsage());
            return true;
        }
        commandExecutor.execute(commandSender, array);
        return true;
    }
    
    public Map<String, me.jet315.antiafkpro.commands.CommandExecutor> getCommands() {
        return this.commands;
    }
    
    public List<String> onTabComplete(final CommandSender commandSender, final Command command, final String s, final String[] array) {
        final ArrayList list = new ArrayList();
        if (array.length <= 1) {
            for (final me.jet315.antiafkpro.commands.CommandExecutor commandExecutor : this.commands.values()) {
                if (commandExecutor.getPermission() != null && commandSender.hasPermission(commandExecutor.getPermission())) {
                    list.add(commandExecutor.getCommand());
                }
                else {
                    if (commandExecutor.getPermission() != null) {
                        continue;
                    }
                    list.add(commandExecutor.getCommand());
                }
            }
        }
        else {
            final String s2 = array[0];
            if (this.commands.get(s2.toLowerCase()) != null) {
                final String[] split = this.commands.get(s2.toLowerCase()).getUsage().split(" ");
                if (split.length > array.length) {
                    final String s3 = split[array.length];
                    if (s3.equalsIgnoreCase("<player>")) {
                        list.addAll(Bukkit.getOnlinePlayers().stream().map((Function<? super Object, ?>)Player::getName).collect((Collector<? super Object, ?, List<Object>>)Collectors.toList()));
                    }
                    else {
                        list.add(s3);
                    }
                }
            }
        }
        return list;
    }
}
