// 
// Decompiled by Procyon v0.6.0
// 

package it.emmerrei.mycommand.commands;

import it.emmerrei.mycommand.execute.types.RawText;
import it.emmerrei.mycommand.utilities.ReplaceVariables;
import org.bukkit.Bukkit;
import org.bukkit.inventory.meta.ItemMeta;
import java.util.Iterator;
import org.bukkit.inventory.ItemStack;
import java.io.IOException;
import it.emmerrei.mycommand.utilities.Language;
import java.util.List;
import it.emmerrei.mycommand.itemset.ItemSetClass;
import java.util.ArrayList;
import it.emmerrei.mycommand.itemset.LoadItems;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import java.util.logging.Logger;
import it.emmerrei.mycommand.Main;
import org.bukkit.command.CommandExecutor;

public class CmdItemSet implements CommandExecutor
{
    Main plugin;
    static Logger log;
    
    static {
        CmdItemSet.log = Logger.getLogger("Minecraft");
    }
    
    public CmdItemSet(final Main plugin) {
        this.plugin = plugin;
    }
    
    public boolean onCommand(final CommandSender sender, final Command command, final String label, final String[] args) {
        Player player = null;
        if (sender instanceof Player) {
            player = (Player)sender;
        }
        if (!command.getName().equalsIgnoreCase("mycmd-itemset")) {
            return false;
        }
        if (player == null) {
            sender.sendMessage("You can't run this command from the console.");
            return false;
        }
        if (!this.plugin.checkPermissions(player, "mycommand.item.set")) {
            return false;
        }
        if ((args.length == 1 && args[0].equalsIgnoreCase("add")) || (args.length == 1 && args[0].equalsIgnoreCase("remove"))) {
            Material Strumento = Material.AIR;
            if (Main.FIX_FOR_VERY_OLDS_VERSION) {
                Strumento = player.getItemInHand().getType();
            }
            else {
                Strumento = player.getInventory().getItemInMainHand().getType();
            }
            if (Strumento == Material.AIR) {
                sender.sendMessage("§cYou can't use the AIR as a Item");
                sender.sendMessage("§b/mycmd-itemset help");
                return false;
            }
            if (!LoadItems.CheckIfContainsThisMaterial(Strumento)) {
                LoadItems.ItemSetItems.add(new ItemSetClass(Strumento, null, new ArrayList<String>(), null, null));
                sender.sendMessage(String.valueOf(Language.CHAT_PREFIX) + "ItemCommand : §aAdded  ( " + Strumento + " )");
                if (!Main.ITEMSET_ENABLED) {
                    sender.sendMessage(String.valueOf(Language.CHAT_PREFIX) + "§cRemember to activate the itemset function first!");
                    sender.sendMessage(String.valueOf(Language.CHAT_PREFIX) + "§cType §d/mycmd-itemset on");
                }
            }
            else {
                LoadItems.RemoveASpecificMaterial(Strumento);
                sender.sendMessage(String.valueOf(Language.CHAT_PREFIX) + "ItemCommand : §cRemoved (" + Strumento + " )");
            }
            return true;
        }
        else {
            if ((args.length == 1 && args[0].equalsIgnoreCase("on")) || (args.length == 1 && args[0].equalsIgnoreCase("off"))) {
                if (args[0].equalsIgnoreCase("on")) {
                    if (!Main.ITEMSET_ENABLED) {
                        Main.ITEMSET_ENABLED = true;
                        sender.sendMessage(String.valueOf(Language.CHAT_PREFIX) + "It's now : §aActive");
                    }
                    else {
                        sender.sendMessage(String.valueOf(Language.CHAT_PREFIX) + "It's already §aon");
                    }
                }
                else if (args[0].equalsIgnoreCase("off")) {
                    Main.ITEMSET_ENABLED = false;
                    sender.sendMessage("§6" + Language.CHAT_PREFIX + "It's now : §cDeactived");
                }
                return false;
            }
            if (args.length == 1 && args[0].equalsIgnoreCase("help")) {
                this.ShowItemSetHelp(player);
                return false;
            }
            if ((args.length > 0 && args[0].equalsIgnoreCase("save")) || (args.length > 0 && args[0].equalsIgnoreCase("load")) || (args.length > 0 && args[0].equalsIgnoreCase("remove")) || (args.length > 0 && args[0].equalsIgnoreCase("list"))) {
                sender.sendMessage(this.plugin.MYCMD_HEAD_TITLE);
                if (args[0].equalsIgnoreCase("load")) {
                    if (args.length > 1) {
                        LoadItems.Load(args[1], player);
                        return true;
                    }
                    sender.sendMessage(String.valueOf(Language.CHAT_PREFIX) + "§dTry with §b/mycmd-itemset load <name>");
                    return true;
                }
                else if (args[0].equalsIgnoreCase("save")) {
                    if (args.length <= 1) {
                        sender.sendMessage(String.valueOf(Language.CHAT_PREFIX) + "§b/mycmd-itemset save <name>");
                        return true;
                    }
                    final String[] items = this.plugin.itemsetconfig.getConfigurationSection("itemset").getKeys(false).toArray(new String[0]);
                    final List<String> list = new ArrayList<String>();
                    String[] array;
                    for (int length = (array = items).length, i = 0; i < length; ++i) {
                        final String s = array[i];
                        list.add(s);
                    }
                    if (list.contains(args[1])) {
                        sender.sendMessage(String.valueOf(Language.CHAT_PREFIX) + "§cThis set already exist! Try another name or remove the old set with remove function.");
                        return false;
                    }
                    if (!LoadItems.ItemSetItems.isEmpty()) {
                        for (final ItemSetClass currentitem : LoadItems.ItemSetItems) {
                            if (currentitem.getName() != null) {
                                this.plugin.itemsetconfig.set("itemset." + args[1] + "." + currentitem.getItem().name() + ".name", (Object)currentitem.getName());
                            }
                            if (!currentitem.getLore().isEmpty()) {
                                this.plugin.itemsetconfig.set("itemset." + args[1] + "." + currentitem.getItem().name() + ".lore", (Object)currentitem.getLore());
                            }
                            if (currentitem.geton_RightClick() != null) {
                                this.plugin.itemsetconfig.set("itemset." + args[1] + "." + currentitem.getItem().name() + ".on_rightclick", (Object)currentitem.geton_RightClick());
                            }
                            if (currentitem.geton_LeftClick() != null) {
                                this.plugin.itemsetconfig.set("itemset." + args[1] + "." + currentitem.getItem().name() + ".on_leftclick", (Object)currentitem.geton_LeftClick());
                            }
                        }
                        try {
                            this.plugin.itemsetconfig.save(this.plugin.itemsetconfigFile);
                        }
                        catch (final IOException ex) {}
                        sender.sendMessage(String.valueOf(Language.CHAT_PREFIX) + "§aSaved!");
                    }
                    else {
                        sender.sendMessage(String.valueOf(Language.CHAT_PREFIX) + "§bThere are no item configurated!");
                    }
                    return true;
                }
                else {
                    if (args[0].equalsIgnoreCase("remove")) {
                        if (args.length <= 1) {
                            sender.sendMessage("§6" + Language.CHAT_PREFIX + "  §b/mycmd-itemset remove <name>");
                            return true;
                        }
                        final String[] items = this.plugin.itemsetconfig.getConfigurationSection("itemset").getKeys(false).toArray(new String[0]);
                        final List<String> list = new ArrayList<String>();
                        String[] array2;
                        for (int length2 = (array2 = items).length, j = 0; j < length2; ++j) {
                            final String s = array2[j];
                            list.add(s);
                        }
                        if (!list.contains(args[1])) {
                            sender.sendMessage("§6" + Language.CHAT_PREFIX + "  §bSet not found!");
                            return false;
                        }
                        this.plugin.itemsetconfig.set("itemset." + args[1], (Object)null);
                        try {
                            this.plugin.itemsetconfig.save(this.plugin.itemsetconfigFile);
                        }
                        catch (final IOException ex2) {}
                        sender.sendMessage("§6" + Language.CHAT_PREFIX + "  §bRemoved!");
                    }
                    if (args[0].equalsIgnoreCase("list")) {
                        final String[] items = this.plugin.itemsetconfig.getConfigurationSection("itemset").getKeys(false).toArray(new String[0]);
                        final List<String> list = new ArrayList<String>();
                        String[] array3;
                        for (int length3 = (array3 = items).length, k = 0; k < length3; ++k) {
                            final String s = array3[k];
                            list.add(s);
                        }
                        sender.sendMessage(String.valueOf(Language.CHAT_PREFIX) + "§bSaved set(s) : §d" + list.toString());
                        return true;
                    }
                    return true;
                }
            }
            else {
                if (args.length == 1 && args[0].equalsIgnoreCase("reset")) {
                    LoadItems.ItemSetItems.clear();
                    sender.sendMessage(String.valueOf(Language.CHAT_PREFIX) + "§bReset Complete.");
                    return true;
                }
                if (args.length == 1 && args[0].equalsIgnoreCase("info")) {
                    for (final String s2 : LoadItems.Debug()) {
                        player.sendMessage(s2);
                    }
                    return true;
                }
                if (args.length > 0) {
                    if (args.length <= 1) {
                        sender.sendMessage(String.valueOf(Language.CHAT_PREFIX) + "§cMissed some arguments. /mycmd-itemset <right,left,name,lore> <data>");
                        return false;
                    }
                    if (args[0].equalsIgnoreCase("right") || args[0].equalsIgnoreCase("left") || args[0].equalsIgnoreCase("name") || args[0].equalsIgnoreCase("lore")) {
                        Material Strumento = Material.AIR;
                        int amount = 1;
                        if (Main.FIX_FOR_VERY_OLDS_VERSION) {
                            Strumento = player.getItemInHand().getType();
                            amount = player.getItemInHand().getAmount();
                        }
                        else {
                            Strumento = player.getInventory().getItemInMainHand().getType();
                            amount = player.getInventory().getItemInMainHand().getAmount();
                        }
                        if (LoadItems.CheckIfContainsThisMaterial(Strumento)) {
                            final ItemSetClass ItemsetItem = LoadItems.ReturnItemSetClassByItem(Strumento);
                            String message = args[1];
                            for (int x = 2; x < args.length; ++x) {
                                message = String.valueOf(message) + " " + args[x];
                            }
                            if (args[0].equalsIgnoreCase("right")) {
                                ItemsetItem.setOn_RightClick(message);
                                sender.sendMessage(String.valueOf(Language.CHAT_PREFIX) + "§eRight click message changed!");
                                sender.sendMessage(String.valueOf(Language.CHAT_PREFIX) + "§eNew content : §6" + message);
                            }
                            else if (args[0].equalsIgnoreCase("left")) {
                                ItemsetItem.setOn_LeftClick(message);
                                sender.sendMessage(String.valueOf(Language.CHAT_PREFIX) + "§eLeft click message changed!");
                                sender.sendMessage(String.valueOf(Language.CHAT_PREFIX) + "§eNew content : §6" + message);
                            }
                            else if (args[0].equalsIgnoreCase("name")) {
                                final ItemStack InHand = new ItemStack(Strumento, amount);
                                final ItemMeta meta = InHand.getItemMeta();
                                final String name = message.replaceAll("&", "§");
                                ItemsetItem.setName(name);
                                meta.setDisplayName(name);
                                InHand.setItemMeta(meta);
                                player.getInventory().setItemInMainHand(InHand);
                                sender.sendMessage(String.valueOf(Language.CHAT_PREFIX) + "§eItem display name changed!");
                                sender.sendMessage(String.valueOf(Language.CHAT_PREFIX) + "§eNew name : §6" + message);
                            }
                            else if (args[0].equalsIgnoreCase("lore")) {
                                final ArrayList<String> lores = new ArrayList<String>();
                                String[] split;
                                for (int length4 = (split = message.split(";")).length, l = 0; l < length4; ++l) {
                                    String s3 = split[l];
                                    s3 = s3.replaceAll("&", "§");
                                    lores.add(s3);
                                }
                                final ItemStack InHand2 = new ItemStack(Strumento, amount);
                                final ItemMeta meta2 = InHand2.getItemMeta();
                                meta2.setLore((List)lores);
                                InHand2.setItemMeta(meta2);
                                player.getInventory().setItemInMainHand(InHand2);
                                sender.sendMessage(String.valueOf(Language.CHAT_PREFIX) + "§eItem lores changed!");
                                sender.sendMessage(String.valueOf(Language.CHAT_PREFIX) + "§eNew lore : §6" + message);
                                ItemsetItem.setLore(lores);
                            }
                            return true;
                        }
                        sender.sendMessage(String.valueOf(Language.CHAT_PREFIX) + "§cAdd this item to the list first. /mycmd-itemset add");
                        return false;
                    }
                }
                this.ShowItemSetHelp(player);
                return false;
            }
        }
    }
    
    public void ShowItemSetHelp(final Player player) {
        player.sendMessage(this.plugin.MYCMD_HEAD_TITLE);
        if (Bukkit.getVersion().contains("Spigot") && player != null) {
            RawText.sendRaw(player, "$RUN_COMMAND$| §b/mycmd-itemset on/off         §d§o(Active / Deactive);&0[&e*&0]$random_colorClick for execute;/mycmd-itemset on", ReplaceVariables.ReplaceExceptions.ONLY_COLORCODE, true, true);
            RawText.sendRaw(player, "$RUN_COMMAND$| §b/mycmd-itemset add/remove     §d§o(add/remove items);&0[&e*&0]$random_colorClick for execute;/mycmd-itemset add", ReplaceVariables.ReplaceExceptions.ONLY_COLORCODE, true, true);
        }
        else {
            player.sendMessage("| §b/mycmd-itemset on/off         §d§o(Active / Deactive)");
            player.sendMessage("| §b/mycmd-itemset add/remove     §d§o(add/remove items)");
        }
        player.sendMessage("| §b/mycmd-itemset <right,left,name,lore>§d§o(Edit item)");
        player.sendMessage("| §b/mycmd-itemset reset          §d§o(Reset all item(s)");
        player.sendMessage("| §b/mycmd-itemset info           §d§o(Show Active items)");
        player.sendMessage("| §b/mycmd-itemset load <name>    §d§o(Load a predefinite set");
        player.sendMessage("| §b/mycmd-itemset save <name>    §d§o(Save a new predefinite set)");
        player.sendMessage("| §b/mycmd-itemset remove <name>  §d§o(Remove a predefinite set)");
        player.sendMessage("| §b/mycmd-itemset list           §d§o(See all predefinite set(s))");
        player.sendMessage("| §b§oUse the ; for split the commands. Example /cmd1;/cmd2");
        player.sendMessage("| §aActive Items (Name) : §b§o" + LoadItems.ItemSetItems.size());
    }
}
