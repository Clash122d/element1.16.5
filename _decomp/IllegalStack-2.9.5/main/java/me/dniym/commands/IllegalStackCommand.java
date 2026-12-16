// 
// Decompiled by Procyon v0.6.0
// 

package main.java.me.dniym.commands;

import org.jetbrains.annotations.Nullable;
import java.util.ArrayList;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.bukkit.plugin.Plugin;
import java.util.Iterator;
import java.util.HashSet;
import main.java.me.dniym.utils.SpigotMethods;
import org.bukkit.World;
import main.java.me.dniym.enums.Msg;
import main.java.me.dniym.listeners.fListener;
import main.java.me.dniym.utils.Scheduler;
import org.bukkit.Location;
import main.java.me.dniym.enums.Protections;
import org.bukkit.entity.Player;
import main.java.me.dniym.IllegalStack;
import org.bukkit.ChatColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.command.TabCompleter;
import org.bukkit.command.CommandExecutor;

public class IllegalStackCommand implements CommandExecutor, TabCompleter
{
    public boolean onCommand(final CommandSender sender, final Command command, final String label, final String[] args) {
        if (args.length == 1 && args[0].equalsIgnoreCase("reload")) {
            if (!this.hasPerm(sender, "illegalstack.admin")) {
                return true;
            }
            sender.sendMessage(ChatColor.GREEN + "[IllegalStack] - All configuration settings have been reloaded.");
            IllegalStack.ReloadConfig(true);
            return true;
        }
        else {
            if (args.length >= 1) {
                if (args[0].toLowerCase().startsWith("ver")) {
                    if (!this.hasPerm(sender, "illegalstack.admin")) {
                        return true;
                    }
                    final String ver = IllegalStack.getPlugin().getDescription().getVersion();
                    sender.sendMessage(ChatColor.AQUA + "-----===== Illegal Stack (" + ver + ") =====-----");
                    sender.sendMessage(ChatColor.GOLD + " Detected Server Version: " + IllegalStack.getVersion() + (IllegalStack.isSpigot() ? "" : "Spigot"));
                    return true;
                }
                else {
                    if (args[0].toLowerCase().startsWith("fix")) {
                        if (sender instanceof Player) {
                            if (sender.hasPermission("IllegalStack.fixCommand")) {
                                Protections.fixEnchants((Player)sender);
                            }
                            else {
                                sender.sendMessage("You don't have permission to force fix enchantment levels on an item.");
                            }
                        }
                        else {
                            sender.sendMessage("This command can only be used in game by a player.");
                        }
                        return true;
                    }
                    if (args[0].toLowerCase().startsWith("prot")) {
                        if (!this.hasPerm(sender, "illegalstack.admin")) {
                            return true;
                        }
                        sender.sendMessage(ChatColor.AQUA + "-----===== Illegal Stack Protections =====-----");
                        sender.sendMessage(ChatColor.GOLD + " Detected Server Version: " + IllegalStack.getVersion() + (IllegalStack.isSpigot() ? "" : "Spigot"));
                        sender.sendMessage(ChatColor.AQUA + "-   Version Specific Protections   -");
                        int parentId = 0;
                        int catId = 0;
                        if (args.length >= 2) {
                            try {
                                catId = Integer.parseInt(args[1].trim());
                            }
                            catch (final NumberFormatException ex) {}
                        }
                        if (args.length == 3) {
                            try {
                                parentId = Integer.parseInt(args[2].trim());
                            }
                            catch (final NumberFormatException ex2) {}
                        }
                        for (final Protections p : Protections.values()) {
                            if (p.getCommand().isEmpty()) {
                                if (p.isVersionSpecific(IllegalStack.getVersion()) && p.isRelevantToVersion(IllegalStack.getVersion()) && p.getCatId() != 2) {
                                    this.sendProtection(sender, p, parentId, catId);
                                }
                            }
                        }
                        this.sendCategory(sender, "Multi-Version Protections", catId == 1, 1);
                        if (catId == 1) {
                            for (final Protections p : Protections.values()) {
                                if (p.getCommand().isEmpty()) {
                                    if (p.getCatId() != 2) {
                                        if (p.isRelevantToVersion(IllegalStack.getVersion()) && !p.isVersionSpecific(IllegalStack.getVersion())) {
                                            this.sendProtection(sender, p, parentId, catId);
                                        }
                                    }
                                }
                            }
                        }
                        this.sendCategory(sender, "Misc / User Requested Features", catId == 2, 2);
                        if (catId == 2) {
                            for (final Protections p : Protections.values()) {
                                if (p.getCommand().isEmpty()) {
                                    if (p.isRelevantToVersion(IllegalStack.getVersion()) && p.getCatId() == catId) {
                                        this.sendProtection(sender, p, parentId, catId);
                                    }
                                }
                            }
                        }
                        return true;
                    }
                }
            }
            if (args.length != 1 || !args[0].equalsIgnoreCase("enchantwhitelistmode") || !(sender instanceof Player)) {
                if (args.length >= 2) {
                    if (args[0].equalsIgnoreCase("teleport")) {
                        if (!this.hasPerm(sender, "illegalstack.notify")) {
                            return true;
                        }
                        if (!(sender instanceof Player)) {
                            sender.sendMessage("This command can only be used by players.");
                            return true;
                        }
                        if (args.length >= 4) {
                            final World w = IllegalStack.getPlugin().getServer().getWorld(args[4]);
                            final Location loc = new Location(w, (double)Integer.parseInt(args[1]), (double)Integer.parseInt(args[2]), (double)Integer.parseInt(args[3]));
                            if (Scheduler.FOLIA) {
                                ((Player)sender).teleportAsync(loc);
                            }
                            else {
                                ((Player)sender).teleport(loc);
                            }
                            return true;
                        }
                    }
                    if (args[0].equalsIgnoreCase("toggle")) {
                        if (!this.hasPerm(sender, "illegalstack.admin")) {
                            return true;
                        }
                        final Protections p2 = Protections.getProtection(args[1]);
                        if (p2 != null) {
                            p2.toggleProtection();
                            String status = "ON";
                            if (!p2.isEnabled()) {
                                status = "OFF";
                            }
                            fListener.getLog().append2(Msg.StaffProtectionToggleMsg.getValue(p2, sender.getName(), status));
                            this.refreshCommands(sender);
                            return true;
                        }
                    }
                }
                if (args.length >= 4) {
                    if (!this.hasPerm(sender, "illegalstack.admin")) {
                        return true;
                    }
                    if (args[0].equalsIgnoreCase("value")) {
                        final Protections pro = Protections.getProtection(args[2]);
                        if (pro == null) {
                            sender.sendMessage(Msg.StaffInvalidProtectionMsg.getValue());
                            final StringBuilder prots = new StringBuilder();
                            for (final Protections p : Protections.values()) {
                                if (p.isList()) {
                                    prots.append(p.name()).append(", ");
                                }
                            }
                            sender.sendMessage(ChatColor.GRAY + prots.toString());
                            return true;
                        }
                        if (args[1].equalsIgnoreCase("remove")) {
                            StringBuilder val = new StringBuilder(args[3].trim());
                            if (args.length >= 4) {
                                val = new StringBuilder();
                                for (int i = 3; i < args.length; ++i) {
                                    val.append(args[i]).append(" ");
                                }
                                val = new StringBuilder(val.toString().trim());
                            }
                            pro.remTxtSet(val.toString(), sender);
                            return true;
                        }
                        if (args[1].equalsIgnoreCase("add")) {
                            if (pro.validate(args[3].trim(), sender)) {
                                sender.sendMessage(Msg.StaffOptionUpdated.getValue());
                            }
                            return true;
                        }
                    }
                }
                if (args.length > 0) {
                    if (args[0].equalsIgnoreCase("toggle")) {
                        if (!this.hasPerm(sender, "illegalstack.admin")) {
                            return true;
                        }
                        sender.sendMessage(ChatColor.AQUA + "-----===== Available Protection Toggles =====-----");
                        final StringBuilder prots2 = new StringBuilder();
                        for (final Protections p3 : Protections.values()) {
                            if (p3.getParentId() == 0) {
                                prots2.append(p3.name()).append(", ");
                            }
                        }
                        sender.sendMessage(ChatColor.GRAY + prots2.toString());
                        sender.sendMessage(ChatColor.GOLD + "/istack toggle <protection>" + ChatColor.GRAY + " - Toggles a protection on/off");
                        return true;
                    }
                    else if (args[0].equalsIgnoreCase("value")) {
                        if (!this.hasPerm(sender, "illegalstack.admin")) {
                            return true;
                        }
                        if (args.length > 3 && args[1].equalsIgnoreCase("add")) {
                            final Protections pro = Protections.getProtection(args[2]);
                            if (pro != Protections.ItemNamesToRemove && pro != Protections.ItemLoresToRemove) {
                                sender.sendMessage(Msg.StaffSingleWordsOnly.getValue());
                                return true;
                            }
                            final StringBuilder text = new StringBuilder();
                            for (int i = 3; i < args.length; ++i) {
                                text.append(args[i]).append(" ");
                            }
                            if (pro.validate(text.toString().trim(), sender)) {
                                sender.sendMessage(Msg.StaffStringUpdated.getValue(text.toString()));
                            }
                            return true;
                        }
                        else {
                            if (args.length > 3 && args[1].equalsIgnoreCase("set")) {
                                final Protections pro = Protections.getProtection(args[2]);
                                final StringBuilder text = new StringBuilder();
                                for (int i = 3; i < args.length; ++i) {
                                    text.append(args[i]).append(" ");
                                }
                                if (pro.validate(text.toString(), sender)) {
                                    sender.sendMessage(Msg.StaffOptionUpdated.getValue());
                                }
                                return true;
                            }
                            sender.sendMessage(ChatColor.AQUA + "-----===== Available Protection Options =====-----");
                            sender.sendMessage(ChatColor.GOLD + "/istack values < set | remove > <protection>" + ChatColor.GRAY + " - Add/Remove a value from a protection's list");
                        }
                    }
                }
                sender.sendMessage(ChatColor.AQUA + "Illegal Stack - Available Commands");
                sender.sendMessage(ChatColor.GOLD + "/istack protections" + ChatColor.GRAY + " Shows Protection Status'");
                sender.sendMessage(ChatColor.GOLD + "/istack toggle <protection>" + ChatColor.GRAY + " - Toggles a protection on/off");
                sender.sendMessage(ChatColor.GOLD + "/istack reload" + ChatColor.GRAY + " - Reloads config from config.yml");
                return true;
            }
            final Player plr = (Player)sender;
            if (!fListener.getInstance().getItemWatcher().remove(plr)) {
                fListener.getInstance().getItemWatcher().add(plr);
                plr.sendMessage(Msg.StaffEnchantBypass.getValue());
                return true;
            }
            plr.sendMessage(Msg.StaffEnchantBypassCancel.getValue());
            return true;
        }
    }
    
    private boolean hasPerm(final CommandSender sender, final String perm) {
        if (sender.hasPermission(perm)) {
            return true;
        }
        sender.sendMessage(Msg.StaffMsgNoPerm.getValue(perm));
        return false;
    }
    
    private void sendCategory(final CommandSender sender, final String category, final Boolean show, final int catId) {
        Player plr = null;
        if (sender instanceof Player) {
            plr = (Player)sender;
        }
        if (IllegalStack.isSpigot() && plr != null) {
            plr.spigot().sendMessage(SpigotMethods.makeCategoryText(category, show, catId));
        }
    }
    
    private void sendProtection(final CommandSender sender, final Protections p, final int parentId, final int catId) {
        boolean line = false;
        String status = ChatColor.GREEN + " ON";
        Player plr = null;
        if (sender instanceof Player) {
            plr = (Player)sender;
        }
        if (!p.isEnabled()) {
            status = ChatColor.DARK_RED + "OFF";
        }
        if (IllegalStack.isSpigot() && plr != null) {
            boolean hasKids = false;
            final HashSet<Protections> kids = new HashSet<Protections>();
            for (final Protections child : Protections.values()) {
                if (child.getParentId() == p.getProtId()) {
                    hasKids = true;
                    kids.add(child);
                }
            }
            plr.spigot().sendMessage(SpigotMethods.makeParentText(p, status, hasKids, catId));
            for (final Protections child2 : kids) {
                if (parentId != 0 && parentId == p.getProtId()) {
                    plr.spigot().sendMessage(SpigotMethods.makeChildText(child2, catId));
                }
            }
        }
        else {
            if (!p.isList()) {
                sender.sendMessage(ChatColor.GOLD + "[" + status + ChatColor.GOLD + "] " + ChatColor.DARK_AQUA + "" + p.getDisplayName() + "");
            }
            else {
                sender.sendMessage(ChatColor.DARK_GRAY + "[   " + ChatColor.DARK_GRAY + "] " + ChatColor.DARK_AQUA + "" + p.getDisplayName() + " " + p.findValue());
            }
            for (final Protections child2 : Protections.values()) {
                if (child2.getParentId() == p.getProtId()) {
                    sender.sendMessage(ChatColor.AQUA + "-> " + ChatColor.DARK_AQUA + child2.getDisplayName() + " " + ChatColor.GRAY + child2.findValue());
                    line = false;
                }
            }
        }
        if (line) {
            sender.sendMessage(" ");
        }
    }
    
    private void refreshCommands(final CommandSender sender) {
        Scheduler.runTaskLater((Plugin)IllegalStack.getPlugin(), () -> IllegalStack.getPlugin().getServer().dispatchCommand(sender, "istack prot"), 5L);
    }
    
    @Nullable
    public List<String> onTabComplete(@NotNull final CommandSender sender, @NotNull final Command command, @NotNull final String label, @NotNull final String[] args) {
        final List<String> arguments = new ArrayList<String>();
        arguments.add("protections");
        arguments.add("toggle");
        arguments.add("reload");
        final List<String> result = new ArrayList<String>();
        if (args.length == 1) {
            for (final String a : arguments) {
                if (a.toLowerCase().startsWith(args[0].toLowerCase())) {
                    result.add(a);
                }
            }
            return result;
        }
        return null;
    }
}
