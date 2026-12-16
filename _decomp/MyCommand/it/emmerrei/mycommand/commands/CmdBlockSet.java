// 
// Decompiled by Procyon v0.6.0
// 

package it.emmerrei.mycommand.commands;

import org.bukkit.block.Block;
import java.util.List;
import org.bukkit.Location;
import java.util.Iterator;
import it.emmerrei.mycommand.execute.types.RawText;
import it.emmerrei.mycommand.utilities.ReplaceVariables;
import java.util.Set;
import java.io.IOException;
import java.util.ArrayList;
import org.bukkit.entity.ItemFrame;
import it.emmerrei.mycommand.utilities.Language;
import org.bukkit.entity.Entity;
import it.emmerrei.mycommand.utilities.GetTargetEntity;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import java.util.logging.Logger;
import it.emmerrei.mycommand.Main;
import org.bukkit.command.CommandExecutor;

public class CmdBlockSet implements CommandExecutor
{
    Main plugin;
    Logger log;
    
    public CmdBlockSet(final Main plugin) {
        this.log = Logger.getLogger("Minecraft");
        this.plugin = plugin;
    }
    
    public boolean onCommand(final CommandSender sender, final Command command, final String label, final String[] args) {
        Player player = null;
        if (sender instanceof Player) {
            player = (Player)sender;
        }
        if (command.getName().equalsIgnoreCase("mycmd-blockset")) {
            if (!this.plugin.checkPermissions(player, "mycommand.block.set")) {
                return false;
            }
            if (args.length > 0) {
                if (args[0].equalsIgnoreCase("blocklist")) {
                    sender.sendMessage("§b(You can edit this list in the config.yml)");
                    sender.sendMessage("§bLeft click interaction:");
                    String leftc = "§e";
                    for (final Material m : this.plugin.InteractItemsLeftClick) {
                        leftc = String.valueOf(leftc) + m.name().toLowerCase() + "§6,§e ";
                    }
                    sender.sendMessage(leftc);
                    sender.sendMessage("§aRight click interaction:");
                    String rightm = "§e";
                    for (final Material i : this.plugin.InteractItemsRightClick) {
                        rightm = String.valueOf(rightm) + i.name().toLowerCase() + "§6,§e ";
                    }
                    sender.sendMessage(rightm);
                    sender.sendMessage("§dPhysical interaction:");
                    String leftm = "§e";
                    for (final Material j : this.plugin.InteractItemsPhysical) {
                        leftm = String.valueOf(leftm) + j.name().toLowerCase() + "§6,§e ";
                    }
                    sender.sendMessage(leftm);
                    return true;
                }
                if (player == null) {
                    sender.sendMessage("[MyCmd] You can't run this command from the console.");
                    return false;
                }
                if (args[0].equalsIgnoreCase("itemframe")) {
                    if (args.length > 1) {
                        player.teleport(player.getLocation().add(0.0, 1.0, 0.0));
                        final Entity target_ent = GetTargetEntity.getTargetEntity((Entity)player);
                        if (target_ent == null) {
                            sender.sendMessage(String.valueOf(Language.CHAT_PREFIX) + "§cNothing found. ItemFrame's must contain something to be recognized.");
                            return false;
                        }
                        if (target_ent instanceof ItemFrame) {
                            final ItemFrame item = (ItemFrame)target_ent;
                            final Location loc_if = item.getLocation();
                            final String x_if = Integer.toString(loc_if.getBlockX());
                            final String y_if = Integer.toString(loc_if.getBlockY());
                            final String z_if = Integer.toString(loc_if.getBlockZ());
                            final String world_if = loc_if.getWorld().getName();
                            player.sendMessage(String.valueOf(Language.CHAT_PREFIX) + "§2Editing Item Frame at §eX: " + x_if + " Y: " + y_if + " Z: " + z_if);
                            if (args[1].equalsIgnoreCase("create")) {
                                if (!this.plugin.blockdatabase.isSet("item_frame." + world_if + ".x" + x_if + "y" + y_if + "z" + z_if)) {
                                    this.plugin.blockdatabase.set("item_frame." + world_if + ".x" + x_if + "y" + y_if + "z" + z_if, (Object)new ArrayList());
                                    this.plugin.blockdatabase.set("item_frame." + world_if + ".x" + x_if + "y" + y_if + "z" + z_if + ".launchby", (Object)"player");
                                    try {
                                        this.plugin.blockdatabase.save(this.plugin.blockFile);
                                    }
                                    catch (final IOException ex) {}
                                    sender.sendMessage(String.valueOf(Language.CHAT_PREFIX) + "§aItem Frame successfully created.");
                                }
                                else {
                                    sender.sendMessage(String.valueOf(Language.CHAT_PREFIX) + "§cThis item frame already exist. You can now add command(s) to it.");
                                }
                                return true;
                            }
                            if (args[1].equalsIgnoreCase("add") || args[1].equalsIgnoreCase("remove")) {
                                if (args.length <= 2) {
                                    sender.sendMessage(String.valueOf(Language.CHAT_PREFIX) + "§dUse §b/mycmd-blockset itemframe §3add|remove §b<§3command§b>");
                                    return false;
                                }
                                if (!this.plugin.blockdatabase.isSet("item_frame." + world_if + ".x" + x_if + "y" + y_if + "z" + z_if)) {
                                    sender.sendMessage(String.valueOf(Language.CHAT_PREFIX) + "§cNothing found here.");
                                    sender.sendMessage(String.valueOf(Language.CHAT_PREFIX) + "§dSet up the target block first, using the following command : §b/mycmd-blockset itemframe create");
                                    return false;
                                }
                                String comandodainserire = "";
                                for (int n = 2; n < args.length; ++n) {
                                    comandodainserire = String.valueOf(comandodainserire) + args[n] + " ";
                                }
                                comandodainserire = comandodainserire.trim();
                                final List<String> loadlist = this.plugin.blockdatabase.getStringList("item_frame." + world_if + ".x" + x_if + "y" + y_if + "z" + z_if + ".command");
                                if (args[1].equalsIgnoreCase("remove")) {
                                    loadlist.remove(comandodainserire);
                                }
                                else {
                                    loadlist.add(comandodainserire);
                                }
                                this.plugin.blockdatabase.set("item_frame." + world_if + ".x" + x_if + "y" + y_if + "z" + z_if + ".command", (Object)loadlist);
                                try {
                                    this.plugin.blockdatabase.save(this.plugin.blockFile);
                                }
                                catch (final IOException ex2) {}
                                sender.sendMessage(String.valueOf(Language.CHAT_PREFIX) + "§aDone.");
                                return true;
                            }
                            else {
                                if (!args[1].equalsIgnoreCase("check")) {
                                    player.sendMessage("§bSub-Command not valid. create|add");
                                    return true;
                                }
                                if (!this.plugin.blockdatabase.isSet("item_frame." + world_if + ".x" + x_if + "y" + y_if + "z" + z_if)) {
                                    sender.sendMessage(String.valueOf(Language.CHAT_PREFIX) + "§cNothing found here.");
                                    sender.sendMessage(String.valueOf(Language.CHAT_PREFIX) + "§dSet up the target block first, using the following command : §b/mycmd-blockset itemframe create");
                                    return false;
                                }
                                final List<String> loadlist2 = this.plugin.blockdatabase.getStringList("item_frame." + world_if + ".x" + x_if + "y" + y_if + "z" + z_if + ".command");
                                sender.sendMessage("| §bContent :");
                                if (loadlist2.isEmpty()) {
                                    sender.sendMessage("| Empty.");
                                }
                                else {
                                    for (final String s : loadlist2) {
                                        sender.sendMessage("| §b- §7" + s);
                                    }
                                }
                                return true;
                            }
                        }
                    }
                    else {
                        sender.sendMessage(this.plugin.MYCMD_HEAD_TITLE);
                        if (!Main.ITEMFRAME_LISTENER) {
                            player.sendMessage("§cTurn on the ITEMFRAME_LISTENER in config.yml to run commands through Itemframes!");
                        }
                        sender.sendMessage("| §9Look the ItemFrame filled with an Item and type:");
                        sender.sendMessage("| §b/mycmd-blockset §3itemframe create");
                        sender.sendMessage("| §9Then add and remove commands from it with :");
                        sender.sendMessage("| §b/mycmd-blockset §3itemframe add /command");
                        sender.sendMessage("| §b/mycmd-blockset §3itemframe add remove");
                        sender.sendMessage("| §b/mycmd-blockset §3itemframe check");
                    }
                    return false;
                }
                if (args[0].equalsIgnoreCase("manageblocks")) {
                    if (args.length <= 1 || (!args[1].equalsIgnoreCase("add") && !args[1].equalsIgnoreCase("remove")) || args.length <= 2 || (!args[2].equalsIgnoreCase("left") && !args[2].equalsIgnoreCase("right") && !args[2].equalsIgnoreCase("physical"))) {
                        sender.sendMessage("§3BlockSet §8> §bAdd the block in the hand to the list.");
                        sender.sendMessage("| §b/mycmd-blockset §3manageblocks add|remove left|right|physical");
                        sender.sendMessage("| §b/mycmd-blockset §3blocklist §d§o(Show all usable block(s))");
                        return true;
                    }
                    final Material mat = player.getItemInHand().getType();
                    if (mat.equals((Object)Material.AIR)) {
                        sender.sendMessage("§cHold the item you want to add in your hands, and retry.");
                        return false;
                    }
                    if (args[2].equalsIgnoreCase("left")) {
                        final List<String> newlist = new ArrayList<String>();
                        if (args[1].equalsIgnoreCase("add")) {
                            if (!this.plugin.InteractItemsLeftClick.contains(mat)) {
                                this.plugin.InteractItemsLeftClick.add(mat);
                                for (final Material i : this.plugin.InteractItemsLeftClick) {
                                    newlist.add(i.name());
                                }
                                this.plugin.config.set("BLOCKS.MATERIAL.LEFT_CLICK_INTERACTION", (Object)newlist);
                                try {
                                    this.plugin.config.save(this.plugin.configFile);
                                    sender.sendMessage("§e+§b " + mat.name() + " §3added to the leftclick interaction");
                                }
                                catch (final IOException ex3) {}
                            }
                            else {
                                sender.sendMessage("§aThis block is already in the list!");
                            }
                        }
                        else if (args[1].equalsIgnoreCase("remove")) {
                            if (this.plugin.InteractItemsLeftClick.contains(mat)) {
                                this.plugin.InteractItemsLeftClick.remove(mat);
                                for (final Material i : this.plugin.InteractItemsLeftClick) {
                                    newlist.add(i.name());
                                }
                                this.plugin.config.set("BLOCKS.MATERIAL.LEFT_CLICK_INTERACTION", (Object)newlist);
                                try {
                                    this.plugin.config.save(this.plugin.configFile);
                                    sender.sendMessage("§4-§b " + mat.name() + " §3removed from the leftclick interaction");
                                }
                                catch (final IOException ex4) {}
                            }
                            else {
                                sender.sendMessage("§cThis block isn't present in the leftclick interaction");
                            }
                        }
                        return true;
                    }
                    if (args[2].equalsIgnoreCase("right")) {
                        final List<String> newlist = new ArrayList<String>();
                        if (args[1].equalsIgnoreCase("add")) {
                            if (!this.plugin.InteractItemsRightClick.contains(mat)) {
                                this.plugin.InteractItemsRightClick.add(mat);
                                for (final Material i : this.plugin.InteractItemsRightClick) {
                                    newlist.add(i.name());
                                }
                                this.plugin.config.set("BLOCKS.MATERIAL.RIGHT_CLICK_INTERACTION", (Object)newlist);
                                try {
                                    this.plugin.config.save(this.plugin.configFile);
                                    sender.sendMessage("§e+§b " + mat.name() + " §3added to the rightclick interaction");
                                }
                                catch (final IOException ex5) {}
                            }
                            else {
                                sender.sendMessage("§aThis block is already in the list!");
                            }
                        }
                        else if (args[1].equalsIgnoreCase("remove")) {
                            if (this.plugin.InteractItemsRightClick.contains(mat)) {
                                this.plugin.InteractItemsRightClick.remove(mat);
                                for (final Material i : this.plugin.InteractItemsRightClick) {
                                    newlist.add(i.name());
                                }
                                this.plugin.config.set("BLOCKS.MATERIAL.RIGHT_CLICK_INTERACTION", (Object)newlist);
                                try {
                                    this.plugin.config.save(this.plugin.configFile);
                                    sender.sendMessage("§4-§b " + mat.name() + " §3removed from the rightclick interaction");
                                }
                                catch (final IOException ex6) {}
                            }
                            else {
                                sender.sendMessage("§cThis block isn't present in the rightclick interaction");
                            }
                        }
                        return true;
                    }
                    if (args[2].equalsIgnoreCase("physical")) {
                        final List<String> newlist = new ArrayList<String>();
                        if (args[1].equalsIgnoreCase("add")) {
                            if (!this.plugin.InteractItemsPhysical.contains(mat)) {
                                this.plugin.InteractItemsPhysical.add(mat);
                                for (final Material i : this.plugin.InteractItemsPhysical) {
                                    newlist.add(i.name());
                                }
                                this.plugin.config.set("BLOCKS.MATERIAL.PHYSICAL_INTERACTION", (Object)newlist);
                                try {
                                    this.plugin.config.save(this.plugin.configFile);
                                    sender.sendMessage("§e+§b " + mat.name() + " §3added to the physical interaction");
                                }
                                catch (final IOException ex7) {}
                            }
                            else {
                                sender.sendMessage("§aThis block is already in the list!");
                            }
                        }
                        else if (args[1].equalsIgnoreCase("remove")) {
                            if (this.plugin.InteractItemsPhysical.contains(mat)) {
                                this.plugin.InteractItemsPhysical.remove(mat);
                                for (final Material i : this.plugin.InteractItemsPhysical) {
                                    newlist.add(i.name());
                                }
                                this.plugin.config.set("BLOCKS.MATERIAL.PHYSICAL_INTERACTION", (Object)newlist);
                                try {
                                    this.plugin.config.save(this.plugin.configFile);
                                    sender.sendMessage("§4-§b " + mat.name() + " §3removed from the physical interaction");
                                }
                                catch (final IOException ex8) {}
                            }
                            else {
                                sender.sendMessage("§cThis block isn't present in the physical interaction");
                            }
                        }
                        return true;
                    }
                    return true;
                }
                else {
                    final Block block = player.getTargetBlock((Set)null, 300);
                    if (this.plugin.InteractItemsPhysical.contains(block.getType()) || this.plugin.InteractItemsRightClick.contains(block.getType()) || this.plugin.InteractItemsLeftClick.contains(block.getType())) {
                        final Location loc = block.getLocation();
                        final String x = Integer.toString(loc.getBlockX());
                        final String y = Integer.toString(loc.getBlockY());
                        final String z = Integer.toString(loc.getBlockZ());
                        final String world = block.getLocation().getWorld().getName();
                        if (args[0].equalsIgnoreCase("create")) {
                            if (!this.plugin.blockdatabase.isSet("block." + world + ".x" + x + "y" + y + "z" + z)) {
                                this.plugin.blockdatabase.set("block." + world + ".x" + x + "y" + y + "z" + z, (Object)new ArrayList());
                                this.plugin.blockdatabase.set("block." + world + ".x" + x + "y" + y + "z" + z + ".launchby", (Object)"player");
                                try {
                                    this.plugin.blockdatabase.save(this.plugin.blockFile);
                                }
                                catch (final IOException ex9) {}
                                sender.sendMessage(String.valueOf(Language.CHAT_PREFIX) + "§aSuccessfully created.");
                            }
                            else {
                                sender.sendMessage(String.valueOf(Language.CHAT_PREFIX) + "§cThis block is already created. You can now add command(s) to it.");
                            }
                        }
                        if (args[0].equalsIgnoreCase("switch")) {
                            if (player != null && !player.isOp()) {
                                sender.sendMessage(String.valueOf(Language.CHAT_PREFIX) + Language.NO_PERMISSIONS);
                                return false;
                            }
                            if (!this.plugin.blockdatabase.isSet("block." + world + ".x" + x + "y" + y + "z" + z)) {
                                sender.sendMessage(String.valueOf(Language.CHAT_PREFIX) + "§cNothing found here.");
                                sender.sendMessage(String.valueOf(Language.CHAT_PREFIX) + "§dCreate the block first, using §b/mycmd-blockset create §dcommand!");
                                return false;
                            }
                            if (this.plugin.blockdatabase.getString("block." + world + ".x" + x + "y" + y + "z" + z + ".launchby").equalsIgnoreCase("player")) {
                                this.plugin.blockdatabase.set("block." + world + ".x" + x + "y" + y + "z" + z + ".launchby", (Object)"console");
                                try {
                                    this.plugin.blockdatabase.save(this.plugin.blockFile);
                                }
                                catch (final IOException ex10) {}
                                sender.sendMessage(String.valueOf(Language.CHAT_PREFIX) + "§dThe command(s) of this block now are preformed by the §aconsole");
                                return true;
                            }
                            if (this.plugin.blockdatabase.getString("block." + world + ".x" + x + "y" + y + "z" + z + ".launchby").equalsIgnoreCase("console")) {
                                this.plugin.blockdatabase.set("block." + world + ".x" + x + "y" + y + "z" + z + ".launchby", (Object)"player");
                                try {
                                    this.plugin.blockdatabase.save(this.plugin.blockFile);
                                }
                                catch (final IOException ex11) {}
                                sender.sendMessage(String.valueOf(Language.CHAT_PREFIX) + "§dThe command(s) of this block now are preformed from the §aplayer");
                                return true;
                            }
                            this.plugin.blockdatabase.set("block." + world + ".x" + x + "y" + y + "z" + z + ".launchby", (Object)"console");
                            try {
                                this.plugin.blockdatabase.save(this.plugin.blockFile);
                            }
                            catch (final IOException ex12) {}
                            sender.sendMessage(String.valueOf(Language.CHAT_PREFIX) + "§dThe command(s) of this block now are preformed by the §aconsole");
                            return true;
                        }
                        else if (args[0].equalsIgnoreCase("cancelevent")) {
                            if (!this.plugin.blockdatabase.isSet("block." + world + ".x" + x + "y" + y + "z" + z)) {
                                sender.sendMessage(String.valueOf(Language.CHAT_PREFIX) + "§cNothing found here.");
                                sender.sendMessage(String.valueOf(Language.CHAT_PREFIX) + "§dCreate the block first, using §b/mycmd-blockset create §dcommand!");
                                return false;
                            }
                            if (!this.plugin.blockdatabase.isSet("block." + world + ".x" + x + "y" + y + "z" + z + ".cancel_event")) {
                                this.plugin.blockdatabase.set("block." + world + ".x" + x + "y" + y + "z" + z + ".cancel_event", (Object)true);
                                try {
                                    this.plugin.blockdatabase.save(this.plugin.blockFile);
                                }
                                catch (final IOException ex13) {}
                                sender.sendMessage(String.valueOf(Language.CHAT_PREFIX) + "§dEvents from this block are now disabled!");
                                return true;
                            }
                            if (this.plugin.blockdatabase.getBoolean("block." + world + ".x" + x + "y" + y + "z" + z + ".cancel_event")) {
                                this.plugin.blockdatabase.set("block." + world + ".x" + x + "y" + y + "z" + z + ".cancel_event", (Object)false);
                                try {
                                    this.plugin.blockdatabase.save(this.plugin.blockFile);
                                }
                                catch (final IOException ex14) {}
                                sender.sendMessage(String.valueOf(Language.CHAT_PREFIX) + "§dEvents from this block are now enabled!");
                                return true;
                            }
                            this.plugin.blockdatabase.set("block." + world + ".x" + x + "y" + y + "z" + z + ".cancel_event", (Object)true);
                            try {
                                this.plugin.blockdatabase.save(this.plugin.blockFile);
                            }
                            catch (final IOException ex15) {}
                            sender.sendMessage(String.valueOf(Language.CHAT_PREFIX) + "§dEvents from this block are now disabled!");
                            return true;
                        }
                        else {
                            if (args[0].equalsIgnoreCase("delete")) {
                                if (this.plugin.blockdatabase.isSet("block." + world + ".x" + x + "y" + y + "z" + z)) {
                                    this.plugin.blockdatabase.set("block." + world + ".x" + x + "y" + y + "z" + z, (Object)null);
                                    try {
                                        this.plugin.blockdatabase.save(this.plugin.blockFile);
                                    }
                                    catch (final IOException ex16) {}
                                    sender.sendMessage(String.valueOf(Language.CHAT_PREFIX) + "§aSuccessfully removed.");
                                }
                                else {
                                    sender.sendMessage(String.valueOf(Language.CHAT_PREFIX) + "§cNothing found here.");
                                }
                            }
                            if (args[0].equalsIgnoreCase("add")) {
                                if (args.length <= 1) {
                                    sender.sendMessage(String.valueOf(Language.CHAT_PREFIX) + "§dUse §b/mycmd-blockset §3add §b<§3command§b>");
                                    return false;
                                }
                                if (!this.plugin.blockdatabase.isSet("block." + world + ".x" + x + "y" + y + "z" + z)) {
                                    sender.sendMessage(String.valueOf(Language.CHAT_PREFIX) + "§cNothing found here.");
                                    sender.sendMessage(String.valueOf(Language.CHAT_PREFIX) + "§dSet up the target block first, using the following command : §b/mycmd-blockset create");
                                    return false;
                                }
                                if (this.plugin.blockdatabase.isSet("block." + world + ".x" + x + "y" + y + "z" + z + ".launchby") && this.plugin.blockdatabase.getString("block." + world + ".x" + x + "y" + y + "z" + z + ".launchby").equalsIgnoreCase("console") && !player.isOp()) {
                                    sender.sendMessage(String.valueOf(Language.CHAT_PREFIX) + Language.NO_PERMISSIONS);
                                    return false;
                                }
                                String comandodainserire2 = "";
                                for (int n2 = 1; n2 < args.length; ++n2) {
                                    comandodainserire2 = String.valueOf(comandodainserire2) + args[n2] + " ";
                                }
                                comandodainserire2 = comandodainserire2.trim();
                                final List<String> loadlist2 = this.plugin.blockdatabase.getStringList("block." + world + ".x" + x + "y" + y + "z" + z + ".command");
                                loadlist2.add(comandodainserire2);
                                this.plugin.blockdatabase.set("block." + world + ".x" + x + "y" + y + "z" + z + ".command", (Object)loadlist2);
                                try {
                                    this.plugin.blockdatabase.save(this.plugin.blockFile);
                                }
                                catch (final IOException ex17) {}
                                sender.sendMessage(String.valueOf(Language.CHAT_PREFIX) + "§aCommand added.");
                            }
                            if (args[0].equalsIgnoreCase("addleftclick")) {
                                if (args.length <= 1) {
                                    sender.sendMessage(String.valueOf(Language.CHAT_PREFIX) + "§dUse §b/mycmd-blockset §3addleftclick §b<§3command§b>");
                                    return false;
                                }
                                if (!this.plugin.blockdatabase.isSet("block." + world + ".x" + x + "y" + y + "z" + z)) {
                                    sender.sendMessage(String.valueOf(Language.CHAT_PREFIX) + "§cNothing found here.");
                                    sender.sendMessage(String.valueOf(Language.CHAT_PREFIX) + "§dSet up the target block first, using the following command : §b/mycmd-blockset create");
                                    return false;
                                }
                                if (this.plugin.blockdatabase.isSet("block." + world + ".x" + x + "y" + y + "z" + z + ".launchby") && this.plugin.blockdatabase.getString("block." + world + ".x" + x + "y" + y + "z" + z + ".launchby").equalsIgnoreCase("console") && !player.isOp()) {
                                    sender.sendMessage(String.valueOf(Language.CHAT_PREFIX) + Language.NO_PERMISSIONS);
                                    return false;
                                }
                                String comandodainserire2 = "";
                                for (int n2 = 1; n2 < args.length; ++n2) {
                                    comandodainserire2 = String.valueOf(comandodainserire2) + args[n2] + " ";
                                }
                                comandodainserire2 = comandodainserire2.trim();
                                final List<String> loadlist2 = this.plugin.blockdatabase.getStringList("block." + world + ".x" + x + "y" + y + "z" + z + ".command_left_click");
                                loadlist2.add(comandodainserire2);
                                this.plugin.blockdatabase.set("block." + world + ".x" + x + "y" + y + "z" + z + ".command_left_click", (Object)loadlist2);
                                try {
                                    this.plugin.blockdatabase.save(this.plugin.blockFile);
                                }
                                catch (final IOException ex18) {}
                                sender.sendMessage(String.valueOf(Language.CHAT_PREFIX) + "§aCommand added.");
                            }
                            if (args[0].equalsIgnoreCase("remove")) {
                                if (args.length <= 1) {
                                    sender.sendMessage(String.valueOf(Language.CHAT_PREFIX) + "§dTry with §b/mycmd-blockset remove <command>");
                                    return false;
                                }
                                if (!this.plugin.blockdatabase.isSet("block." + world + ".x" + x + "y" + y + "z" + z)) {
                                    sender.sendMessage(String.valueOf(Language.CHAT_PREFIX) + "§cNothing found here.");
                                    sender.sendMessage(String.valueOf(Language.CHAT_PREFIX) + "§dSet up the target block first, using the following command : §b/mycmd-blockset create");
                                    return false;
                                }
                                String comandorimuovere = "";
                                for (int n2 = 1; n2 < args.length; ++n2) {
                                    comandorimuovere = String.valueOf(comandorimuovere) + args[n2] + " ";
                                }
                                comandorimuovere = comandorimuovere.trim();
                                final List<String> loadlist2 = this.plugin.blockdatabase.getStringList("block." + world + ".x" + x + "y" + y + "z" + z + ".command");
                                loadlist2.remove(comandorimuovere);
                                this.plugin.blockdatabase.set("block." + world + ".x" + x + "y" + y + "z" + z + ".command", (Object)loadlist2);
                                try {
                                    this.plugin.blockdatabase.save(this.plugin.blockFile);
                                }
                                catch (final IOException ex19) {}
                                sender.sendMessage(String.valueOf(Language.CHAT_PREFIX) + "§eCommand removed.");
                            }
                            if (args[0].equalsIgnoreCase("check")) {
                                sender.sendMessage(this.plugin.MYCMD_HEAD_TITLE);
                                if (!this.plugin.blockdatabase.isSet("block." + world + ".x" + x + "y" + y + "z" + z + ".command")) {
                                    sender.sendMessage("§cNothing found here.");
                                    return false;
                                }
                                sender.sendMessage("§9Performed by : §3" + this.plugin.blockdatabase.getString("block." + world + ".x" + x + "y" + y + "z" + z + ".launchby").toString());
                                sender.sendMessage("§9Coordinates : §3X:§b " + x + " §3Y:§b " + y + " §3Z:§b " + z);
                                sender.sendMessage("§5Commands for the §dRightClick §5and §dPhysical §5interaction");
                                if (this.plugin.blockdatabase.isSet("block." + world + ".x" + x + "y" + y + "z" + z + ".command")) {
                                    for (final String s2 : this.plugin.blockdatabase.getStringList("block." + world + ".x" + x + "y" + y + "z" + z + ".command")) {
                                        sender.sendMessage("§9 - §3" + s2);
                                    }
                                }
                                else {
                                    sender.sendMessage("§9List is empty");
                                }
                                sender.sendMessage("§5Commands for the §dLeftClick §5interaction");
                                if (this.plugin.blockdatabase.isSet("block." + world + ".x" + x + "y" + y + "z" + z + ".command_left_click")) {
                                    for (final String s2 : this.plugin.blockdatabase.getStringList("block." + world + ".x" + x + "y" + y + "z" + z + ".command_left_click")) {
                                        sender.sendMessage("§9 - §3" + s2);
                                    }
                                }
                                else {
                                    sender.sendMessage("§9List is empty");
                                }
                            }
                        }
                    }
                    else {
                        sender.sendMessage(String.valueOf(Language.CHAT_PREFIX) + "§dTarget block not recognised. Check with the command §5'/mycmd-blockset blocklist' §dif the block you're looking for is present");
                    }
                }
            }
            else {
                sender.sendMessage(this.plugin.MYCMD_HEAD_TITLE);
                if (Main.RUNNING_ON_SPIGOT && player != null) {
                    RawText.sendRaw(player, "$RUN_COMMAND$| §b/mycmd-blockset §3check    §d§o(Get info from target block);&0[&e*&0]$random_colorClick to execute;/mycmd-blockset check", ReplaceVariables.ReplaceExceptions.ONLY_COLORCODE, true, true);
                    RawText.sendRaw(player, "$RUN_COMMAND$| §b/mycmd-blockset §3create   §d§o(Create new on target block);&0[&e*&0]$random_colorClick to execute;/mycmd-blockset create", ReplaceVariables.ReplaceExceptions.ONLY_COLORCODE, true, true);
                    RawText.sendRaw(player, "$RUN_COMMAND$| §b/mycmd-blockset §3delete   §d§o(Delete all on target block);&0[&e*&0]$random_colorClick to execute;/mycmd-blockset delete", ReplaceVariables.ReplaceExceptions.ONLY_COLORCODE, true, true);
                    RawText.sendRaw(player, "| §b/mycmd-blockset §3add      §d§o(Add command(s) on target block);&0[&e*&0]$random_colorAdd a command for the right click interaction and physical. Click to suggest;/mycmd-blockset add ", ReplaceVariables.ReplaceExceptions.ONLY_COLORCODE, true, true);
                    RawText.sendRaw(player, "| §b/mycmd-blockset §3addleftclick §d§o(Add cmd(s) on target block);&0[&e*&0]$random_colorAdd a command for the left click interaction only. Click to suggest;/mycmd-blockset addleftclick ", ReplaceVariables.ReplaceExceptions.ONLY_COLORCODE, true, true);
                    RawText.sendRaw(player, "| §b/mycmd-blockset §3remove  §d§o(Remove command(s) on target b.);&0[&e*&0]$random_colorClick to suggest;/mycmd-blockset remove ", ReplaceVariables.ReplaceExceptions.ONLY_COLORCODE, true, true);
                    RawText.sendRaw(player, "$RUN_COMMAND$| §b/mycmd-blockset §3switch   §d§o(Switch type from Player/Console);&0[&e*&0]$random_colorClick to execute;/mycmd-blockset switch", ReplaceVariables.ReplaceExceptions.ONLY_COLORCODE, true, true);
                    RawText.sendRaw(player, "$RUN_COMMAND$| §b/mycmd-blockset §3cancelevent   §d§o(On/Off Events);&0[&e*&0]$random_colorClick to execute;/mycmd-blockset cancelevent", ReplaceVariables.ReplaceExceptions.ONLY_COLORCODE, true, true);
                    RawText.sendRaw(player, "$RUN_COMMAND$| §b/mycmd-blockset §3blocklist §d§o(Show all usable block(s));&0[&e*&0]$random_colorClick to execute;/mycmd-blockset blocklist", ReplaceVariables.ReplaceExceptions.ONLY_COLORCODE, true, true);
                    RawText.sendRaw(player, "$RUN_COMMAND$| §b/mycmd-blockset §3manageblocks add|remove left|right|physical;&0[&e*&0]$random_colorAdd or remove the usable blocks;/mycmd-blockset manageblocks", ReplaceVariables.ReplaceExceptions.ONLY_COLORCODE, true, true);
                    RawText.sendRaw(player, "$RUN_COMMAND$| §e/mycmd-blockset §6itemframe §dRun commands through ItemFrames;&0[&e*&0]§6Run commands through ItemFrames;/mycmd-blockset itemframe", ReplaceVariables.ReplaceExceptions.ONLY_COLORCODE, true, true);
                }
                else {
                    sender.sendMessage("| §b/mycmd-blockset §3check    §d§o(Get info from target block)");
                    sender.sendMessage("| §b/mycmd-blockset §3create   §d§o(Create new on target block)");
                    sender.sendMessage("| §b/mycmd-blockset §3delete   §d§o(Delete all on target block)");
                    sender.sendMessage("| §b/mycmd-blockset §3add      §d§o(Add command(s) on target block)");
                    sender.sendMessage("| §b/mycmd-blockset §3addleftclick §d§o(Add command(s) on target block)");
                    sender.sendMessage("| §b/mycmd-blockset §3remove  §d§o(Remove command(s) on target b.)");
                    sender.sendMessage("| §b/mycmd-blockset §3switch   §d§o(Switch type from Player/Console)");
                    sender.sendMessage("| §b/mycmd-blockset §3cancelevent  §d§o(On/Off Events)");
                    sender.sendMessage("| §b/mycmd-blockset §3blocklist §d§o(Show all usable block(s))");
                    sender.sendMessage("| §b/mycmd-blockset §3manageblocks add|remove left|right|physical");
                    sender.sendMessage("| §e/mycmd-blockset §6itemframe §dRun commands through ItemFrames");
                }
            }
        }
        return false;
    }
}
