// 
// Decompiled by Procyon v0.6.0
// 

package ru.anime.automine.command;

import java.util.regex.Pattern;
import java.util.Collection;
import java.util.ArrayList;
import java.util.List;
import java.util.Iterator;
import ru.anime.automine.event.ClickBlock;
import org.bukkit.Location;
import java.util.HashMap;
import org.bukkit.entity.Player;
import ru.anime.automine.automine.FullAutoMine;
import ru.anime.automine.automine.TypeMine;
import ru.anime.automine.automine.AutoMine;
import ru.anime.automine.util.Hex;
import ru.anime.automine.Main;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import java.util.UUID;
import java.util.Map;
import org.bukkit.command.TabCompleter;
import org.bukkit.command.CommandExecutor;

public class AutoMineCommand implements CommandExecutor, TabCompleter
{
    public static Map<UUID, String> nameAutoMine;
    
    public boolean onCommand(final CommandSender sender, final Command command, final String label, final String[] args) {
        if (!sender.hasPermission("automine.admin") && !sender.hasPermission("automine.update") && !sender.hasPermission("automine.set") && !sender.hasPermission("automine.create")) {
            return true;
        }
        if (args.length == 0) {
            sender.sendMessage("\u0423\u043a\u0430\u0436\u0438\u0442\u0435 \u0430\u0440\u0433\u0443\u043c\u0435\u043d\u0442");
            return true;
        }
        if (args[0].equals("reload")) {
            Main.getInstance().reload();
            sender.sendMessage(Hex.color("&aPlugin Reload!"));
        }
        if (args[0].equals("set")) {
            if (!sender.hasPermission("automine.admin") && !sender.hasPermission("automine.set")) {
                return true;
            }
            if (args.length < 3) {
                sender.sendMessage("\u0412\u044b \u0434\u043e\u043b\u0436\u043d\u044b \u0443\u043a\u0430\u0437\u0430\u0442\u044c \u043d\u0430\u0437\u0432\u0430\u043d\u0438\u0435 \u0448\u0430\u0445\u0442\u044b!");
                return true;
            }
            final String mineName = args[1];
            for (Map.Entry<String, AutoMine> entry : Main.autoMines.entrySet()) {
                if (mineName.equals(entry.getKey())) {
                    final AutoMine autoMine = entry.getValue();
                    final String permission = "automine.set." + (String)entry.getKey();
                    if (!sender.hasPermission(permission)) {
                        sender.sendMessage("\u0423 \u0432\u0430\u0441 \u043d\u0435\u0442 \u0440\u0430\u0437\u0440\u0435\u0448\u0435\u043d\u0438\u044f \u043d\u0430 \u043e\u0431\u043d\u043e\u0432\u043b\u0435\u043d\u0438\u0435 \u044d\u0442\u043e\u0439 \u0448\u0430\u0445\u0442\u044b.");
                        return true;
                    }
                    final List<TypeMine> typeMines = autoMine.getTypeMine();
                    for (final TypeMine typeMine : typeMines) {
                        if (typeMine.getId().equalsIgnoreCase(args[2])) {
                            autoMine.setPresently(typeMine);
                            autoMine.setTime(autoMine.getTimeUpdate());
                            Main.autoMines.put(entry.getKey(), autoMine);
                            FullAutoMine.fillBlocks(autoMine.getFirstPos(), autoMine.getSecondPos(), autoMine.getWorld(), typeMine);
                            return true;
                        }
                    }
                    return true;
                }
            }
            sender.sendMessage(Hex.color("&c\u0428\u0430\u0445\u0442\u0430 \u0441 \u0443\u043a\u0430\u0437\u0430\u043d\u043d\u044b\u043c \u043d\u0430\u0437\u0432\u0430\u043d\u0438\u0435\u043c \u043d\u0435 \u043d\u0430\u0439\u0434\u0435\u043d\u0430."));
        }
        if (args[0].equals("update")) {
            if (!sender.hasPermission("automine.admin") && !sender.hasPermission("automine.update")) {
                return true;
            }
            if (args.length < 3) {
                sender.sendMessage(Hex.color("&c\u0412\u044b \u0434\u043e\u043b\u0436\u043d\u044b \u0443\u043a\u0430\u0437\u0430\u0442\u044c \u043d\u0430\u0437\u0432\u0430\u043d\u0438\u0435 \u0448\u0430\u0445\u0442\u044b!"));
                return true;
            }
            final String mineName = args[1];
            for (Map.Entry<String, AutoMine> entry : Main.autoMines.entrySet()) {
                if (mineName.equals(entry.getKey())) {
                    final AutoMine autoMine = entry.getValue();
                    final String permission = "automine.update." + (String)entry.getKey();
                    if (!sender.hasPermission(permission)) {
                        sender.sendMessage(Hex.color("&c\u0423 \u0432\u0430\u0441 \u043d\u0435\u0442 \u0440\u0430\u0437\u0440\u0435\u0448\u0435\u043d\u0438\u044f \u043d\u0430 \u043e\u0431\u043d\u043e\u0432\u043b\u0435\u043d\u0438\u0435 \u044d\u0442\u043e\u0439 \u0448\u0430\u0445\u0442\u044b."));
                        return true;
                    }
                    if (args[2].equals("next")) {
                        autoMine.setTime(0);
                        Main.autoMines.put(entry.getKey(), autoMine);
                        return true;
                    }
                    final List<TypeMine> typeMines = autoMine.getTypeMine();
                    for (final TypeMine typeMine : typeMines) {
                        if (typeMine.getId().equalsIgnoreCase(args[2])) {
                            autoMine.setNext(typeMine);
                            Main.autoMines.put(entry.getKey(), autoMine);
                            return true;
                        }
                    }
                    return true;
                }
            }
            sender.sendMessage("\u0428\u0430\u0445\u0442\u0430 \u0441 \u0443\u043a\u0430\u0437\u0430\u043d\u043d\u044b\u043c \u043d\u0430\u0437\u0432\u0430\u043d\u0438\u0435\u043c \u043d\u0435 \u043d\u0430\u0439\u0434\u0435\u043d\u0430.");
        }
        if (args[0].equals("create")) {
            if (!sender.hasPermission("automine.admin") && !sender.hasPermission("automine.create")) {
                return true;
            }
            if (args.length < 2) {
                sender.sendMessage(Hex.color("&c\u0412\u044b \u043d\u0435 \u0443\u043a\u0430\u0437\u0430\u043b\u0438 \u043d\u0430\u0437\u0432\u0430\u043d\u0438\u0435 \u0434\u043b\u044f \u0430\u0432\u0442\u043e-\u0448\u0430\u0445\u0442\u044b!"));
                return true;
            }
            if (checkEnglish(args[1])) {
                final Player player = (Player)sender;
                AutoMineCommand.nameAutoMine.put(player.getUniqueId(), args[1]);
                final Map<String, Location> locationList = new HashMap<String, Location>();
                ClickBlock.playerCreate.put(player.getUniqueId(), locationList);
                sender.sendMessage(Hex.color("&a\u041b\u041a\u041c - \u043f\u0435\u0440\u0432\u0430\u044f \u0442\u043e\u0447\u043a\u0430"));
                sender.sendMessage(Hex.color("&a\u041f\u041a\u041c - \u0432\u0442\u043e\u0440\u0430\u044f \u0442\u043e\u0447\u043a\u0430"));
            }
            else {
                sender.sendMessage(Hex.color("&c\u041d\u0430\u0437\u0432\u0430\u043d\u0438\u0435 \u0434\u043e\u043b\u0436\u043d\u043e \u0441\u043e\u0441\u0442\u043e\u044f\u0442\u044c \u0438\u0437 \u043b\u0430\u0442\u0438\u043d\u0441\u043a\u0438\u0445 \u0431\u0443\u043a\u0432"));
            }
        }
        return false;
    }
    
    public List<String> onTabComplete(final CommandSender sender, final Command command, final String alias, final String[] args) {
        final List<String> completions = new ArrayList<String>();
        if (args.length == 1) {
            if (sender.hasPermission("automine.admin") || sender.hasPermission("automine.create")) {
                completions.add("create");
                completions.add("reload");
            }
            if (sender.hasPermission("automine.admin") || sender.hasPermission("automine.update")) {
                completions.add("update");
            }
            if (sender.hasPermission("automine.admin") || sender.hasPermission("automine.set")) {
                completions.add("set");
            }
            return completions;
        }
        if ((args[0].equalsIgnoreCase("update") && sender.hasPermission("automine.update")) || (args[0].equalsIgnoreCase("set") && sender.hasPermission("automine.set"))) {
            if (args.length == 2) {
                completions.addAll(Main.autoMines.keySet());
            }
            if (args.length < 2) {
                return null;
            }
            if (args[1] != null) {
                final List<String> typeMine = new ArrayList<String>();
                for (final Map.Entry<String, AutoMine> entry : Main.autoMines.entrySet()) {
                    if (entry.getKey().equals(args[1])) {
                        final List<TypeMine> auto = entry.getValue().getTypeMine();
                        for (final TypeMine item : auto) {
                            typeMine.add(item.getId());
                        }
                    }
                    if (args.length == 3 && args[0].equalsIgnoreCase("update")) {
                        completions.add("next");
                    }
                    completions.addAll(typeMine);
                }
            }
        }
        final String input = args[args.length - 1].toLowerCase();
        completions.removeIf(option -> !option.toLowerCase().startsWith(input));
        return completions;
    }
    
    private static boolean checkEnglish(final String string) {
        final String regex = "^[a-zA-Z0-9]*";
        return Pattern.matches(regex, string);
    }
    
    static {
        AutoMineCommand.nameAutoMine = new HashMap<UUID, String>();
    }
}
