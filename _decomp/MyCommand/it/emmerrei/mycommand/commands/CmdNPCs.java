// 
// Decompiled by Procyon v0.6.0
// 

package it.emmerrei.mycommand.commands;

import java.util.Collection;
import java.util.Iterator;
import org.bukkit.block.Block;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.Entity;
import org.bukkit.Location;
import org.bukkit.Bukkit;
import org.bukkit.entity.memory.MemoryKey;
import org.bukkit.inventory.ItemStack;
import org.bukkit.Material;
import org.bukkit.entity.Villager;
import it.emmerrei.mycommand.utilities.ReplaceVariables;
import it.emmerrei.mycommand.npcs.NPCsEntity;
import java.io.IOException;
import it.emmerrei.mycommand.npcs.NPCsSpawn;
import java.util.Set;
import it.emmerrei.mycommand.utilities.Language;
import org.bukkit.entity.Player;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import java.util.logging.Logger;
import it.emmerrei.mycommand.Main;
import org.bukkit.command.CommandExecutor;

public class CmdNPCs implements CommandExecutor
{
    Main plugin;
    static Logger log;
    
    static {
        CmdNPCs.log = Logger.getLogger("Minecraft");
    }
    
    public CmdNPCs(final Main plugin) {
        this.plugin = plugin;
    }
    
    public boolean onCommand(final CommandSender sender, final Command command, final String label, final String[] args) {
        Player player = null;
        if (sender instanceof Player) {
            player = (Player)sender;
        }
        if (command.getName().equalsIgnoreCase("mycmd-npcs")) {
            if (!this.plugin.checkPermissions(player, "mycommand.npcs")) {
                sender.sendMessage(Language.NO_PERMISSIONS);
                return false;
            }
            sender.sendMessage(this.plugin.MYCMD_HEAD_TITLE);
            if (args.length > 0) {
                if (args[0].equalsIgnoreCase("create")) {
                    if (player == null) {
                        sender.sendMessage("§cConsole can't run this command.");
                        return false;
                    }
                    final Block block = player.getTargetBlock((Set)null, 300);
                    final Location loc = block.getLocation();
                    loc.setY(loc.getY() + 1.0);
                    int count;
                    for (count = 1; Main.instance.npcsdatabase.isSet("entities." + count); ++count) {}
                    NPCsSpawn.SpawnNew(loc, 0, count);
                    try {
                        this.plugin.npcsdatabase.save(this.plugin.npcsdatabaseFile);
                        sender.sendMessage("§aEntity ID §7(§e" + count + "§7) §aspawned");
                        sender.sendMessage("§aAdd a command with : §2/mycmd-npcs §7add " + count + " /commandname");
                    }
                    catch (final IOException e) {
                        sender.sendMessage("§cAn error occurred while saving. IOException");
                    }
                }
                else if (args[0].equalsIgnoreCase("add")) {
                    if (args.length > 2) {
                        int ID = 0;
                        try {
                            ID = Integer.valueOf(args[1]);
                        }
                        catch (final NumberFormatException e2) {
                            sender.sendMessage("§cThe ID must be an number!");
                            return false;
                        }
                        boolean found = false;
                        for (final NPCsEntity npc : NPCsSpawn.EntitySpawned) {
                            if (npc.getID().equals(ID)) {
                                String message = args[2];
                                for (int x = 3; x < args.length; ++x) {
                                    message = String.valueOf(message) + " " + args[x];
                                }
                                npc.getCommands().add(message);
                                try {
                                    Main.instance.npcsdatabase.set("entities." + ID + ".commands", (Object)npc.getCommands());
                                    this.plugin.npcsdatabase.save(this.plugin.npcsdatabaseFile);
                                    sender.sendMessage("§aCommand added. : " + message);
                                }
                                catch (final IOException e3) {
                                    sender.sendMessage("§cAn error occurred while saving. IOException");
                                }
                                found = true;
                                break;
                            }
                        }
                        if (!found) {
                            sender.sendMessage("§cNothing found with that ID");
                        }
                    }
                    else {
                        sender.sendMessage("§cNot enough arguments.");
                        sender.sendMessage("§aAdd a command with : §2/mycmd-npcs §7add <ID> </commandname>");
                    }
                }
                else if (args[0].equalsIgnoreCase("remove")) {
                    if (args.length > 2) {
                        int ID = 0;
                        try {
                            ID = Integer.valueOf(args[1]);
                        }
                        catch (final NumberFormatException e2) {
                            sender.sendMessage("§cThe ID must be an number!");
                            return false;
                        }
                        boolean nothingremoved = true;
                        for (final NPCsEntity npc : NPCsSpawn.EntitySpawned) {
                            if (npc.getID().equals(ID)) {
                                String message = args[2];
                                if (message.equalsIgnoreCase("clearall")) {
                                    npc.getCommands().clear();
                                    try {
                                        Main.instance.npcsdatabase.set("entities." + ID + ".commands", (Object)npc.getCommands());
                                        this.plugin.npcsdatabase.save(this.plugin.npcsdatabaseFile);
                                        sender.sendMessage("§aAll the commands removed!");
                                    }
                                    catch (final IOException e4) {
                                        sender.sendMessage("§cAn error occurred while saving. IOException");
                                    }
                                    nothingremoved = false;
                                    break;
                                }
                                for (int x = 3; x < args.length; ++x) {
                                    message = String.valueOf(message) + " " + args[x];
                                }
                                for (final String s : npc.getCommands()) {
                                    if (s.equalsIgnoreCase(message)) {
                                        npc.getCommands().remove(message);
                                        try {
                                            Main.instance.npcsdatabase.set("entities." + ID + ".commands", (Object)npc.getCommands());
                                            this.plugin.npcsdatabase.save(this.plugin.npcsdatabaseFile);
                                            sender.sendMessage("§aCommand removed. : " + message);
                                        }
                                        catch (final IOException e5) {
                                            sender.sendMessage("§cAn error occurred while saving. IOException");
                                        }
                                        nothingremoved = false;
                                        break;
                                    }
                                }
                                break;
                            }
                        }
                        if (nothingremoved) {
                            sender.sendMessage("§aNo command to remove found");
                        }
                    }
                    else {
                        sender.sendMessage("§cNot enough arguments.");
                        sender.sendMessage("§aRemove a command with : §2/mycmd-npcs §7remove <ID> </commandname>");
                        sender.sendMessage("§aOr remove all the commands with : §2/mycmd-npcs §7remove <ID> clearall");
                    }
                }
                else if (args[0].equalsIgnoreCase("delete")) {
                    if (args.length > 1) {
                        int ID = 0;
                        try {
                            ID = Integer.valueOf(args[1]);
                        }
                        catch (final NumberFormatException e2) {
                            sender.sendMessage("§cThe ID must be an number!");
                            return false;
                        }
                        boolean found = false;
                        for (final NPCsEntity npc : NPCsSpawn.EntitySpawned) {
                            if (npc.getID().equals(ID)) {
                                npc.getEntity().remove();
                                try {
                                    Main.instance.npcsdatabase.set("entities." + ID, (Object)null);
                                    this.plugin.npcsdatabase.save(this.plugin.npcsdatabaseFile);
                                    sender.sendMessage("§aNPC ID : §3" + ID + " §adeleted");
                                }
                                catch (final IOException e6) {
                                    sender.sendMessage("§cAn error occurred while saving the updated config. IOException");
                                }
                                npc.getEntity().remove();
                                NPCsSpawn.EntitySpawned.remove(npc);
                                found = true;
                                break;
                            }
                        }
                        if (!found) {
                            sender.sendMessage("§cNothing found with that ID");
                        }
                    }
                    else {
                        sender.sendMessage("§cNot enough arguments.");
                        sender.sendMessage("§aRemove a command with : §2/mycmd-npcs §7delete <ID> ");
                    }
                }
                else if (args[0].equalsIgnoreCase("changename")) {
                    if (args.length > 2) {
                        int ID = 0;
                        try {
                            ID = Integer.valueOf(args[1]);
                        }
                        catch (final NumberFormatException e2) {
                            sender.sendMessage("§cThe ID must be an number!");
                            return false;
                        }
                        boolean found = false;
                        for (final NPCsEntity npc : NPCsSpawn.EntitySpawned) {
                            if (npc.getID().equals(ID)) {
                                String message = args[2];
                                for (int x = 3; x < args.length; ++x) {
                                    message = String.valueOf(message) + " " + args[x];
                                }
                                try {
                                    Main.instance.npcsdatabase.set("entities." + ID + ".customname", (Object)message);
                                    this.plugin.npcsdatabase.save(this.plugin.npcsdatabaseFile);
                                    sender.sendMessage("§aName changed in : §2" + message);
                                    message = ReplaceVariables.Replace(player, message, "", ReplaceVariables.ReplaceExceptions.NORMAL_MODE, 0, true);
                                    npc.getEntity().setCustomName(message);
                                    npc.setCustomName(message);
                                }
                                catch (final IOException e3) {
                                    sender.sendMessage("§cAn error occurred while saving. IOException");
                                }
                                found = true;
                                break;
                            }
                        }
                        if (!found) {
                            sender.sendMessage("§cNothing found with that ID");
                        }
                    }
                    else {
                        sender.sendMessage("§cNot enough arguments.");
                        sender.sendMessage("§aChange name with : §2/mycmd-npcs §7changename <ID> <newname>");
                    }
                }
                else if (args[0].equalsIgnoreCase("movehere")) {
                    if (player == null) {
                        sender.sendMessage("§cConsole can't run this command.");
                        return false;
                    }
                    if (args.length > 1) {
                        int ID = 0;
                        try {
                            ID = Integer.valueOf(args[1]);
                        }
                        catch (final NumberFormatException e2) {
                            sender.sendMessage("§cThe ID must be an number!");
                            return false;
                        }
                        boolean found = false;
                        for (final NPCsEntity npc : NPCsSpawn.EntitySpawned) {
                            if (npc.getID().equals(ID)) {
                                try {
                                    Main.instance.npcsdatabase.set("entities." + ID + ".loc", (Object)(String.valueOf(player.getLocation().getWorld().getName()) + ";" + player.getLocation().getX() + ";" + player.getLocation().getY() + ";" + player.getLocation().getZ() + ";" + player.getEyeLocation().getYaw() + ";" + player.getEyeLocation().getPitch()));
                                    this.plugin.npcsdatabase.save(this.plugin.npcsdatabaseFile);
                                    npc.getEntity().teleport(player.getLocation());
                                    sender.sendMessage("§aNew Location : §2 " + player.getLocation().getWorld().getName() + " §eX: " + player.getLocation().getBlockX() + " Y: " + player.getLocation().getBlockY() + " Z: " + player.getLocation().getBlockZ() + " Yaw: " + player.getEyeLocation().getYaw() + " Pitch: " + player.getEyeLocation().getPitch());
                                }
                                catch (final IOException e6) {
                                    sender.sendMessage("§cAn error occurred while saving. IOException");
                                }
                                found = true;
                                break;
                            }
                        }
                        if (!found) {
                            sender.sendMessage("§cNothing found with that ID");
                        }
                    }
                    else {
                        sender.sendMessage("§cNot enough arguments.");
                        sender.sendMessage("§aChange location of an entity with : §2/mycmd-npcs §7movehere <ID>");
                    }
                }
                else if (args[0].equalsIgnoreCase("check")) {
                    if (args.length > 1) {
                        int ID = 0;
                        try {
                            ID = Integer.valueOf(args[1]);
                        }
                        catch (final NumberFormatException e2) {
                            sender.sendMessage("§cThe ID must be an number!");
                            return false;
                        }
                        boolean found = false;
                        for (final NPCsEntity npc : NPCsSpawn.EntitySpawned) {
                            if (npc.getID().equals(ID)) {
                                final String name = npc.getEntity().getName();
                                final int entity_id = npc.getEntity().getEntityId();
                                final Location l = npc.getEntity().getLocation();
                                final Villager villager = (Villager)npc.getEntity();
                                final String Type = villager.getType().toString();
                                final String Profession = villager.getProfession().toString();
                                final String AI = String.valueOf(villager.hasAI());
                                final String Glowing = String.valueOf(villager.isGlowing());
                                final String collidable = String.valueOf(villager.isCollidable());
                                sender.sendMessage("§b| §6ID : §e" + npc.getID());
                                sender.sendMessage("§b| §6Entity_ID : §e" + entity_id);
                                sender.sendMessage("§b| §6Custom name : §e" + name);
                                sender.sendMessage("§b| §6Type: §e" + Type + " §b| §6Profession: §e" + Profession);
                                sender.sendMessage("§b| §6AI: §e" + AI + " §b| §6Glowing: §e" + Glowing + " §b| §6Collidable: §e" + collidable);
                                sender.sendMessage("§b| §6Execution Mode : §e" + npc.getExecutionMode().toString());
                                sender.sendMessage("§b| §6Location : §e" + l.getWorld().getName() + " §dX: " + l.getBlockX() + " §dY: " + l.getBlockY() + " §dZ: " + l.getBlockZ() + " YA:" + l.getYaw());
                                sender.sendMessage("§b+----- §9Command(s)§b ------ ");
                                if (!npc.getCommands().isEmpty()) {
                                    for (final String s2 : npc.getCommands()) {
                                        sender.sendMessage("§b| §6" + s2);
                                    }
                                }
                                else {
                                    sender.sendMessage("§b| §eEmpty");
                                }
                                found = true;
                                break;
                            }
                        }
                        if (!found) {
                            sender.sendMessage("§cNothing found with that ID");
                        }
                    }
                    else {
                        sender.sendMessage("§cNot enough arguments.");
                        sender.sendMessage("§aCheck an entity with : §2/mycmd-npcs §7check <ID>");
                    }
                }
                else if (args[0].equalsIgnoreCase("tpto")) {
                    if (player == null) {
                        sender.sendMessage("§cConsole can't run this command.");
                        return false;
                    }
                    if (args.length > 1) {
                        int ID = 0;
                        try {
                            ID = Integer.valueOf(args[1]);
                        }
                        catch (final NumberFormatException e2) {
                            sender.sendMessage("§cThe ID must be an number!");
                            return false;
                        }
                        boolean found = false;
                        for (final NPCsEntity npc : NPCsSpawn.EntitySpawned) {
                            if (npc.getID().equals(ID)) {
                                player.teleport(npc.getEntity());
                                sender.sendMessage("§aTeleported to : §b" + npc.getCustomName() + " The NPC ID " + npc.getID());
                                found = true;
                                break;
                            }
                        }
                        if (!found) {
                            sender.sendMessage("§cNothing found with that ID");
                        }
                    }
                    else {
                        sender.sendMessage("§cNot enough arguments.");
                        sender.sendMessage("§aTeleport to an entity with : §2/mycmd-npcs §7tpto <ID>");
                    }
                }
                else if (args[0].equalsIgnoreCase("switch")) {
                    if (player != null && !player.isOp()) {
                        sender.sendMessage(String.valueOf(Language.CHAT_PREFIX) + Language.NO_PERMISSIONS);
                        return false;
                    }
                    if (args.length > 1) {
                        int ID = 0;
                        try {
                            ID = Integer.valueOf(args[1]);
                        }
                        catch (final NumberFormatException e2) {
                            sender.sendMessage("§cThe ID must be an number!");
                            return false;
                        }
                        boolean found = false;
                        for (final NPCsEntity npc : NPCsSpawn.EntitySpawned) {
                            if (npc.getID().equals(ID)) {
                                if (Main.instance.npcsdatabase.isSet("entities." + ID + ".executed_by")) {
                                    if (Main.instance.npcsdatabase.getString("entities." + ID + ".executed_by").equalsIgnoreCase("CONSOLE")) {
                                        Main.instance.npcsdatabase.set("entities." + ID + ".executed_by", (Object)"PLAYER");
                                        npc.setExecutionMode(NPCsSpawn.NPCExecutionMode.PLAYER);
                                    }
                                    else {
                                        Main.instance.npcsdatabase.set("entities." + ID + ".executed_by", (Object)"CONSOLE");
                                        npc.setExecutionMode(NPCsSpawn.NPCExecutionMode.CONSOLE);
                                    }
                                }
                                else {
                                    Main.instance.npcsdatabase.set("entities." + ID + ".executed_by", (Object)"CONSOLE");
                                    npc.setExecutionMode(NPCsSpawn.NPCExecutionMode.CONSOLE);
                                }
                                try {
                                    this.plugin.npcsdatabase.save(this.plugin.npcsdatabaseFile);
                                    sender.sendMessage("§dThe command(s) of this NPC now are executed by the §a" + npc.getExecutionMode().toString());
                                }
                                catch (final IOException e6) {
                                    sender.sendMessage("§cAn error occurred while saving. IOException");
                                }
                                found = true;
                                break;
                            }
                        }
                        if (!found) {
                            sender.sendMessage("§cNothing found with that ID");
                        }
                    }
                    else {
                        sender.sendMessage("§cNot enough arguments.");
                        sender.sendMessage("§aChange the execution mode (from player to console and viceversa) with:");
                        sender.sendMessage("§2/mycmd-npcs §7switch <ID>");
                    }
                }
                else if (args[0].equalsIgnoreCase("equipment")) {
                    if (args.length > 2) {
                        int ID = 0;
                        try {
                            ID = Integer.valueOf(args[1]);
                        }
                        catch (final NumberFormatException e2) {
                            sender.sendMessage("§cThe ID must be an number!");
                            return false;
                        }
                        boolean found = false;
                        for (final NPCsEntity npc : NPCsSpawn.EntitySpawned) {
                            if (npc.getID().equals(ID)) {
                                if (args[2].equalsIgnoreCase("hand") || args[2].equalsIgnoreCase("helmet") || args[2].equalsIgnoreCase("chestplate") || args[2].equalsIgnoreCase("leggings") || args[2].equalsIgnoreCase("boots")) {
                                    if (args.length > 3) {
                                        final Villager villager2 = (Villager)npc.getEntity();
                                        if (Material.getMaterial(args[3]) != null) {
                                            final ItemStack item = new ItemStack(Material.getMaterial(args[3]), 1);
                                            if (args[2].equalsIgnoreCase("hand")) {
                                                villager2.getEquipment().setItemInMainHand(item);
                                                Main.instance.npcsdatabase.set("entities." + ID + ".equipment.hand", (Object)item);
                                            }
                                            else if (args[2].equalsIgnoreCase("helmet")) {
                                                villager2.getEquipment().setHelmet(item);
                                                Main.instance.npcsdatabase.set("entities." + ID + ".equipment.helmet", (Object)item);
                                            }
                                            else if (args[2].equalsIgnoreCase("chestplate")) {
                                                villager2.getEquipment().setChestplate(item);
                                                Main.instance.npcsdatabase.set("entities." + ID + ".equipment.chestplate", (Object)item);
                                            }
                                            else if (args[2].equalsIgnoreCase("leggings")) {
                                                villager2.getEquipment().setLeggings(item);
                                                Main.instance.npcsdatabase.set("entities." + ID + ".equipment.leggings", (Object)item);
                                            }
                                            else if (args[2].equalsIgnoreCase("boots")) {
                                                villager2.getEquipment().setBoots(item);
                                                Main.instance.npcsdatabase.set("entities." + ID + ".equipment.boots", (Object)item);
                                            }
                                            try {
                                                this.plugin.npcsdatabase.save(this.plugin.npcsdatabaseFile);
                                            }
                                            catch (final IOException e3) {
                                                sender.sendMessage("§cAn error occurred while saving. IOException");
                                            }
                                        }
                                        else {
                                            sender.sendMessage("§cMaterial name not valid!");
                                        }
                                    }
                                    else {
                                        sender.sendMessage("§2/mycmd-npcs §7equipment <id> <hand|helmet|chestplate|leggings|boots> <item_name>");
                                    }
                                }
                                else {
                                    sender.sendMessage("§cCommand not recognized! <hand|helmet|chestplate|leggings|boots>. You typed : " + args[2]);
                                }
                                found = true;
                                break;
                            }
                        }
                        if (!found) {
                            sender.sendMessage("§cNothing found with that ID");
                        }
                    }
                    else {
                        sender.sendMessage("§2/mycmd-npcs §7equipment <id> <hand|xyz>");
                    }
                }
                else if (args[0].equalsIgnoreCase("age")) {
                    if (args.length > 2) {
                        int ID = 0;
                        try {
                            ID = Integer.valueOf(args[1]);
                        }
                        catch (final NumberFormatException e2) {
                            sender.sendMessage("§cThe ID must be an number!");
                            return false;
                        }
                        boolean found = false;
                        for (final NPCsEntity npc : NPCsSpawn.EntitySpawned) {
                            if (npc.getID().equals(ID)) {
                                Label_4408: {
                                    if (!args[2].equalsIgnoreCase("adult")) {
                                        if (!args[2].equalsIgnoreCase("baby")) {
                                            sender.sendMessage("§cCommand not recognized! baby or adult. You typed : " + args[2]);
                                            break Label_4408;
                                        }
                                    }
                                    try {
                                        final Villager villager2 = (Villager)npc.getEntity();
                                        if (args[2].equalsIgnoreCase("baby")) {
                                            Main.instance.npcsdatabase.set("entities." + ID + ".age", (Object)"baby");
                                            villager2.setBaby();
                                            villager2.setAgeLock(true);
                                            sender.sendMessage("§dThe NPC " + args[1] + " age is now set to §ababy");
                                        }
                                        else {
                                            Main.instance.npcsdatabase.set("entities." + ID + ".age", (Object)"adult");
                                            villager2.setAdult();
                                            villager2.setAgeLock(true);
                                            sender.sendMessage("§dThe NPC " + args[1] + " age is now set to §aadult");
                                        }
                                        this.plugin.npcsdatabase.save(this.plugin.npcsdatabaseFile);
                                    }
                                    catch (final IOException e6) {
                                        sender.sendMessage("§cAn error occurred while saving. IOException");
                                    }
                                }
                                found = true;
                                break;
                            }
                        }
                        if (!found) {
                            sender.sendMessage("§cNothing found with that ID");
                        }
                    }
                    else {
                        sender.sendMessage("§2/mycmd-npcs §7age <id> <adult/baby>");
                    }
                }
                else if (args[0].equalsIgnoreCase("silent")) {
                    if (args.length > 2) {
                        int ID = 0;
                        try {
                            ID = Integer.valueOf(args[1]);
                        }
                        catch (final NumberFormatException e2) {
                            sender.sendMessage("§cThe ID must be an number!");
                            return false;
                        }
                        boolean found = false;
                        for (final NPCsEntity npc : NPCsSpawn.EntitySpawned) {
                            if (npc.getID().equals(ID)) {
                                Label_4807: {
                                    if (!args[2].equalsIgnoreCase("yes")) {
                                        if (!args[2].equalsIgnoreCase("no")) {
                                            sender.sendMessage("§cCommand not recognized! yes or no. You typed : " + args[2]);
                                            break Label_4807;
                                        }
                                    }
                                    try {
                                        final Villager villager2 = (Villager)npc.getEntity();
                                        if (args[2].equalsIgnoreCase("yes")) {
                                            Main.instance.npcsdatabase.set("entities." + ID + ".silent", (Object)true);
                                            villager2.setSilent(true);
                                            sender.sendMessage("§dThe NPC " + args[1] + " is now §asilent");
                                        }
                                        else {
                                            Main.instance.npcsdatabase.set("entities." + ID + ".silent", (Object)false);
                                            villager2.setSilent(false);
                                            sender.sendMessage("§dThe NPC " + args[1] + " can now makes noises.");
                                        }
                                        this.plugin.npcsdatabase.save(this.plugin.npcsdatabaseFile);
                                    }
                                    catch (final IOException e6) {
                                        sender.sendMessage("§cAn error occurred while saving. IOException");
                                    }
                                }
                                found = true;
                                break;
                            }
                        }
                        if (!found) {
                            sender.sendMessage("§cNothing found with that ID");
                        }
                    }
                    else {
                        sender.sendMessage("§2/mycmd-npcs §7silent <id> <yes/no>");
                    }
                }
                else if (args[0].equalsIgnoreCase("glowing")) {
                    if (args.length > 2) {
                        int ID = 0;
                        try {
                            ID = Integer.valueOf(args[1]);
                        }
                        catch (final NumberFormatException e2) {
                            sender.sendMessage("§cThe ID must be an number!");
                            return false;
                        }
                        boolean found = false;
                        for (final NPCsEntity npc : NPCsSpawn.EntitySpawned) {
                            if (npc.getID().equals(ID)) {
                                Label_5206: {
                                    if (!args[2].equalsIgnoreCase("yes")) {
                                        if (!args[2].equalsIgnoreCase("no")) {
                                            sender.sendMessage("§cCommand not recognized! yes or no. You typed : " + args[2]);
                                            break Label_5206;
                                        }
                                    }
                                    try {
                                        final Villager villager2 = (Villager)npc.getEntity();
                                        if (args[2].equalsIgnoreCase("yes")) {
                                            Main.instance.npcsdatabase.set("entities." + ID + ".glowing", (Object)true);
                                            villager2.setGlowing(true);
                                            sender.sendMessage("§dThe glowing effect for the NPC " + args[1] + " is now §aactive");
                                        }
                                        else {
                                            Main.instance.npcsdatabase.set("entities." + ID + ".glowing", (Object)false);
                                            villager2.setGlowing(false);
                                            sender.sendMessage("§dThe glowing effect for the NPC " + args[1] + " is now §cdisabled");
                                        }
                                        this.plugin.npcsdatabase.save(this.plugin.npcsdatabaseFile);
                                    }
                                    catch (final IOException e6) {
                                        sender.sendMessage("§cAn error occurred while saving. IOException");
                                    }
                                }
                                found = true;
                                break;
                            }
                        }
                        if (!found) {
                            sender.sendMessage("§cNothing found with that ID");
                        }
                    }
                    else {
                        sender.sendMessage("§2/mycmd-npcs §7glowing <id> <yes/no>");
                    }
                }
                else if (args[0].equalsIgnoreCase("collidable")) {
                    if (args.length > 2) {
                        int ID = 0;
                        try {
                            ID = Integer.valueOf(args[1]);
                        }
                        catch (final NumberFormatException e2) {
                            sender.sendMessage("§cThe ID must be an number!");
                            return false;
                        }
                        boolean found = false;
                        for (final NPCsEntity npc : NPCsSpawn.EntitySpawned) {
                            if (npc.getID().equals(ID)) {
                                Label_5605: {
                                    if (!args[2].equalsIgnoreCase("yes")) {
                                        if (!args[2].equalsIgnoreCase("no")) {
                                            sender.sendMessage("§cCommand not recognized! yes or no. You typed : " + args[2]);
                                            break Label_5605;
                                        }
                                    }
                                    try {
                                        final Villager villager2 = (Villager)npc.getEntity();
                                        if (args[2].equalsIgnoreCase("yes")) {
                                            Main.instance.npcsdatabase.set("entities." + ID + ".collidable", (Object)true);
                                            villager2.setCollidable(true);
                                            sender.sendMessage("§dThe collision for the NPC " + args[1] + " are now §aactive");
                                        }
                                        else {
                                            Main.instance.npcsdatabase.set("entities." + ID + ".collidable", (Object)false);
                                            villager2.setCollidable(false);
                                            sender.sendMessage("§dThe collision for the NPC " + args[1] + " are now §cdisabled");
                                        }
                                        this.plugin.npcsdatabase.save(this.plugin.npcsdatabaseFile);
                                    }
                                    catch (final IOException e6) {
                                        sender.sendMessage("§cAn error occurred while saving. IOException");
                                    }
                                }
                                found = true;
                                break;
                            }
                        }
                        if (!found) {
                            sender.sendMessage("§cNothing found with that ID");
                        }
                    }
                    else {
                        sender.sendMessage("§2/mycmd-npcs §7collidable <id> <yes/no>");
                    }
                }
                else if (args[0].equalsIgnoreCase("AI")) {
                    if (args.length > 2) {
                        int ID = 0;
                        try {
                            ID = Integer.valueOf(args[1]);
                        }
                        catch (final NumberFormatException e2) {
                            sender.sendMessage("§cThe ID must be an number!");
                            return false;
                        }
                        boolean found = false;
                        for (final NPCsEntity npc : NPCsSpawn.EntitySpawned) {
                            if (npc.getID().equals(ID)) {
                                Label_6004: {
                                    if (!args[2].equalsIgnoreCase("on")) {
                                        if (!args[2].equalsIgnoreCase("off")) {
                                            sender.sendMessage("§cCommand not recognized! on  or off. You typed : " + args[2]);
                                            break Label_6004;
                                        }
                                    }
                                    try {
                                        final Villager villager2 = (Villager)npc.getEntity();
                                        if (args[2].equalsIgnoreCase("on")) {
                                            Main.instance.npcsdatabase.set("entities." + ID + ".AI", (Object)true);
                                            villager2.setAI(true);
                                            sender.sendMessage("§dThe AI for the NPC " + args[1] + " is now §aactive");
                                        }
                                        else {
                                            Main.instance.npcsdatabase.set("entities." + ID + ".AI", (Object)false);
                                            villager2.setAI(false);
                                            sender.sendMessage("§dThe AI for the NPC " + args[1] + " is now §cremoved.");
                                        }
                                        this.plugin.npcsdatabase.save(this.plugin.npcsdatabaseFile);
                                    }
                                    catch (final IOException e6) {
                                        sender.sendMessage("§cAn error occurred while saving. IOException");
                                    }
                                }
                                found = true;
                                break;
                            }
                        }
                        if (!found) {
                            sender.sendMessage("§cNothing found with that ID");
                        }
                    }
                    else {
                        sender.sendMessage("§2/mycmd-npcs §7AI <id> <on/off>");
                    }
                }
                else if (args[0].equalsIgnoreCase("memories")) {
                    if (args.length > 2) {
                        int ID = 0;
                        try {
                            ID = Integer.valueOf(args[1]);
                        }
                        catch (final NumberFormatException e2) {
                            sender.sendMessage("§cThe ID must be a number!");
                            return false;
                        }
                        boolean found = false;
                        for (final NPCsEntity npc : NPCsSpawn.EntitySpawned) {
                            if (npc.getID().equals(ID)) {
                                final String UpperCaseInput = args[2].toUpperCase();
                                if (UpperCaseInput.equalsIgnoreCase("HOME") || UpperCaseInput.equalsIgnoreCase("MEETING_POINT") || UpperCaseInput.equalsIgnoreCase("JOB_SITE")) {
                                    final Villager villager3 = (Villager)npc.getEntity();
                                    if (UpperCaseInput.equalsIgnoreCase("HOME")) {
                                        villager3.setMemory(MemoryKey.HOME, (Object)player.getLocation());
                                    }
                                    else if (UpperCaseInput.equalsIgnoreCase("MEETING_POINT")) {
                                        villager3.setMemory(MemoryKey.MEETING_POINT, (Object)player.getLocation());
                                    }
                                    else if (UpperCaseInput.equalsIgnoreCase("JOB_SITE")) {
                                        villager3.setMemory(MemoryKey.JOB_SITE, (Object)player.getLocation());
                                    }
                                    sender.sendMessage("§3The location of §bNPC " + UpperCaseInput + " §3is now changed at player position.");
                                }
                                else {
                                    sender.sendMessage("§3/mycmd-npcs memories <id> <loc>");
                                    sender.sendMessage("§3<loc> can be : HOME, MEETING_POINT, JOB_SITE");
                                }
                                found = true;
                                break;
                            }
                        }
                        if (!found) {
                            sender.sendMessage("§cNothing found with that ID");
                        }
                    }
                    else {
                        sender.sendMessage("§3/mycmd-npcs memories <id> <loc>");
                    }
                }
                else if (args[0].equalsIgnoreCase("temptp")) {
                    if (args.length > 2) {
                        int ID = 0;
                        try {
                            ID = Integer.valueOf(args[1]);
                        }
                        catch (final NumberFormatException e2) {
                            sender.sendMessage("§cThe ID must be a number!");
                            return false;
                        }
                        boolean found = false;
                        for (final NPCsEntity npc : NPCsSpawn.EntitySpawned) {
                            if (npc.getID().equals(ID)) {
                                final Villager villager2 = (Villager)npc.getEntity();
                                if (args.length > 5) {
                                    final String world_name = args[2];
                                    int x2 = 0;
                                    int y = 60;
                                    int z = 0;
                                    float yaw = 0.0f;
                                    float pitch = 0.0f;
                                    try {
                                        x2 = Integer.valueOf(args[3]);
                                        y = Integer.valueOf(args[4]);
                                        z = Integer.valueOf(args[5]);
                                        if (args.length > 7) {
                                            yaw = Float.valueOf(args[6]);
                                            pitch = Float.valueOf(args[7]);
                                        }
                                        if (Bukkit.getWorld(world_name) != null) {
                                            final Location loc2 = new Location(Bukkit.getWorld(world_name), (double)x2, (double)y, (double)z, yaw, pitch);
                                            villager2.teleport(loc2);
                                            sender.sendMessage("§aNPC §2" + ID + " §ateleported");
                                        }
                                        else {
                                            sender.sendMessage("§cTarget world doesn't exist.");
                                        }
                                    }
                                    catch (final NumberFormatException e7) {
                                        sender.sendMessage("§cInput coordinates are invalid.");
                                    }
                                }
                                else {
                                    sender.sendMessage("§cNot enough arguments.");
                                    sender.sendMessage("§aTeleport the Villager (No Save) with §2/mycmd-npcs §7temptp <ID> <world> <x> <y> <z> (<yaw> , <pitch>) optional");
                                }
                                found = true;
                                break;
                            }
                        }
                        if (!found) {
                            sender.sendMessage("§cNothing found with that ID");
                        }
                    }
                    else {
                        sender.sendMessage("§cNot enough arguments.");
                        sender.sendMessage("§aTeleport the Villager (No Save) with §2/mycmd-npcs §7temptp <ID> <world> <x> <y> <z> (<yaw> , <pitch>) optional");
                    }
                }
                else if (args[0].equalsIgnoreCase("changetype")) {
                    if (args.length > 2) {
                        int ID = 0;
                        try {
                            ID = Integer.valueOf(args[1]);
                        }
                        catch (final NumberFormatException e2) {
                            sender.sendMessage("§cThe ID must be a number!");
                            return false;
                        }
                        boolean found = false;
                        for (final NPCsEntity npc : NPCsSpawn.EntitySpawned) {
                            if (npc.getID().equals(ID)) {
                                final String UpperCaseInput = args[2].toUpperCase();
                                if (Main.FIX_113) {
                                    sender.sendMessage("§cVillager types aren't supported on older server versions 1.13< . Use professions instead.");
                                    return false;
                                }
                                Label_7080: {
                                    if (!UpperCaseInput.equalsIgnoreCase("DESERT") && !UpperCaseInput.equalsIgnoreCase("JUNGLE") && !UpperCaseInput.equalsIgnoreCase("PLAINS") && !UpperCaseInput.equalsIgnoreCase("SAVANNA") && !UpperCaseInput.equalsIgnoreCase("SNOW") && !UpperCaseInput.equalsIgnoreCase("SWAMP")) {
                                        if (!UpperCaseInput.equalsIgnoreCase("TAIGA")) {
                                            sender.sendMessage("§cVillager Type not recognized!");
                                            sender.sendMessage("§aAccepted type : DESERT, JUNGLE, PLAINS, SAVANNA, SNOW, SWAMP, TAIGA");
                                            break Label_7080;
                                        }
                                    }
                                    try {
                                        Main.instance.npcsdatabase.set("entities." + ID + ".type", (Object)UpperCaseInput);
                                        final Villager villager3 = (Villager)npc.getEntity();
                                        villager3.setVillagerType(Villager.Type.valueOf(UpperCaseInput));
                                        this.plugin.npcsdatabase.save(this.plugin.npcsdatabaseFile);
                                        sender.sendMessage("§dThe Type of this Villager is now changed to §a" + UpperCaseInput);
                                    }
                                    catch (final IOException e4) {
                                        sender.sendMessage("§cAn error occurred while saving. IOException");
                                    }
                                }
                                found = true;
                                break;
                            }
                        }
                        if (!found) {
                            sender.sendMessage("§cNothing found with that ID");
                        }
                    }
                    else {
                        sender.sendMessage("§cNot enough arguments.");
                        sender.sendMessage("§aChange Villager Type with §2/mycmd-npcs §7changetype <ID> <TYPE>");
                        sender.sendMessage("§aAccepted type : DESERT, JUNGLE, PLAINS, SAVANNA, SNOW, SWAMP, TAIGA");
                    }
                }
                else if (args[0].equalsIgnoreCase("changeprofession")) {
                    if (args.length > 2) {
                        int ID = 0;
                        try {
                            ID = Integer.valueOf(args[1]);
                        }
                        catch (final NumberFormatException e2) {
                            sender.sendMessage("§cThe ID must be a number!");
                            return false;
                        }
                        boolean found = false;
                        for (final NPCsEntity npc : NPCsSpawn.EntitySpawned) {
                            if (npc.getID().equals(ID)) {
                                final String UpperCaseInput = args[2].toUpperCase();
                                Label_7579: {
                                    if (!UpperCaseInput.equalsIgnoreCase("ARMORER") && !UpperCaseInput.equalsIgnoreCase("BUTCHER") && !UpperCaseInput.equalsIgnoreCase("CARTOGRAPHER") && !UpperCaseInput.equalsIgnoreCase("CLERIC") && !UpperCaseInput.equalsIgnoreCase("FISHERMAN") && !UpperCaseInput.equalsIgnoreCase("FARMER") && !UpperCaseInput.equalsIgnoreCase("FLETCHER") && !UpperCaseInput.equalsIgnoreCase("LEATHERWORKER") && !UpperCaseInput.equalsIgnoreCase("LIBRARIAN") && !UpperCaseInput.equalsIgnoreCase("MASON") && !UpperCaseInput.equalsIgnoreCase("NITWIT") && !UpperCaseInput.equalsIgnoreCase("NONE") && !UpperCaseInput.equalsIgnoreCase("SHEPHERD") && !UpperCaseInput.equalsIgnoreCase("TOOLSMITH") && !UpperCaseInput.equalsIgnoreCase("WEAPONSMITH") && !UpperCaseInput.equalsIgnoreCase("BLACKSMITH")) {
                                        if (!UpperCaseInput.equalsIgnoreCase("PRIEST")) {
                                            sender.sendMessage("§cProfession not recognized!");
                                            if (Main.FIX_113) {
                                                sender.sendMessage("§aAccepted type : BLACKSMITH, BUTCHER, FARMER, LIBRARIAN, NITWIT, PRIEST");
                                                break Label_7579;
                                            }
                                            sender.sendMessage("§aAccepted type : NONE, ARMORER, BUTCHER, CARTOGRAPHER, CLERIC, FISHERMAN, FARMER, FLETCHER, LEATHERWORKER, LIBRARIAN, MASON, NITWIT, SHEPHERD, TOOLSMITH, WEAPONSMITH");
                                            break Label_7579;
                                        }
                                    }
                                    try {
                                        Main.instance.npcsdatabase.set("entities." + ID + ".profession", (Object)UpperCaseInput);
                                        final Villager villager3 = (Villager)npc.getEntity();
                                        villager3.setProfession(Villager.Profession.valueOf(UpperCaseInput));
                                        this.plugin.npcsdatabase.save(this.plugin.npcsdatabaseFile);
                                        sender.sendMessage("§dThe profession of this Villager is now changed to §a" + UpperCaseInput);
                                    }
                                    catch (final IOException e4) {
                                        sender.sendMessage("§cAn error occurred while saving. IOException");
                                    }
                                }
                                found = true;
                                break;
                            }
                        }
                        if (!found) {
                            sender.sendMessage("§cNothing found with that ID");
                        }
                    }
                    else {
                        sender.sendMessage("§cNot enough arguments.");
                        sender.sendMessage("§aChange Villager Profession with §2/mycmd-npcs §7changeprofession <ID> <PROF>");
                        if (Main.FIX_113) {
                            sender.sendMessage("§aAccepted type : BLACKSMITH, BUTCHER, FARMER, LIBRARIAN, NITWIT, PRIEST");
                        }
                        else {
                            sender.sendMessage("§aAccepted type : NONE, ARMORER, BUTCHER, CARTOGRAPHER, CLERIC, FISHERMAN, FARMER, FLETCHER, LEATHERWORKER, LIBRARIAN, MASON, NITWIT, SHEPHERD, TOOLSMITH, WEAPONSMITH");
                        }
                    }
                }
                else if (args[0].equalsIgnoreCase("entities")) {
                    boolean pageempty = true;
                    int valoreint = 0;
                    int valoreintiniziale = 0;
                    int valoreintfinale = 17;
                    int valorepag = 2;
                    try {
                        if (args.length > 1) {
                            valoreint = Integer.valueOf(args[1]);
                            valoreintfinale = valoreint * 17;
                            valoreintiniziale = valoreintfinale - 17;
                            valorepag = valoreint + 1;
                        }
                    }
                    catch (final NumberFormatException e8) {
                        sender.sendMessage("§cThe page must be a number.");
                        sender.sendMessage("§bExample §d/mycmd-npcs entities 2");
                        return false;
                    }
                    int indice = 0;
                    for (final NPCsEntity npc2 : NPCsSpawn.EntitySpawned) {
                        if (indice >= valoreintiniziale) {
                            if (pageempty) {
                                pageempty = false;
                            }
                            final String name2 = npc2.getEntity().getName();
                            final int entity_id2 = npc2.getEntity().getEntityId();
                            final Location i = npc2.getEntity().getLocation();
                            String NPCID = "";
                            if (npc2.getID() < 10) {
                                NPCID = "0";
                            }
                            sender.sendMessage(String.valueOf(NPCID) + npc2.getID() + " §3|§bEnt_id " + entity_id2 + " §b| " + name2 + " §e| " + i.getWorld().getName() + " §dX: " + i.getBlockX() + " §dY: " + i.getBlockY() + " §dZ: " + i.getBlockZ());
                        }
                        if (++indice > valoreintfinale) {
                            break;
                        }
                    }
                    if (pageempty) {
                        sender.sendMessage("§cNo entities found");
                    }
                    else if (NPCsSpawn.EntitySpawned.size() > 18) {
                        sender.sendMessage("§bType §d/mycmd-npcs entities " + valorepag + " §bfor the next page");
                    }
                }
                else if (args[0].equalsIgnoreCase("respawnall")) {
                    if (args.length > 2 && args[1].equalsIgnoreCase("clear") && player != null) {
                        int radius = 5;
                        try {
                            radius = Integer.valueOf(args[2]);
                        }
                        catch (final NumberFormatException ex) {}
                        final Collection<Entity> nearbyEntites = player.getLocation().getWorld().getNearbyEntities(player.getLocation(), (double)radius, (double)radius, (double)radius);
                        for (final Entity entity : nearbyEntites) {
                            if (entity.getType().equals((Object)EntityType.VILLAGER)) {
                                entity.remove();
                            }
                        }
                    }
                    else {
                        sender.sendMessage("§eRespawning...");
                        NPCsSpawn.Respawn_All();
                        sender.sendMessage("§aComplete");
                    }
                }
                else if (args[0].equalsIgnoreCase("2")) {
                    sender.sendMessage("§b/mycmd-npcs §7age <id> <adult|baby> §e(Change Age)");
                    sender.sendMessage("§b/mycmd-npcs §7respawnall §e(Respawn all the NPCs)");
                    sender.sendMessage("§b+--Permissions: ---------");
                    sender.sendMessage("Interact : mycommand.interact.villager");
                    sender.sendMessage("By default : AI = on, Collidable = false, type = random");
                }
                else {
                    sender.sendMessage("§cSub-command not found");
                }
            }
            else {
                if (!Main.NPCS_LISTENER) {
                    sender.sendMessage("§cREQUIRE config.yml NPCS_LISTENER on true.");
                }
                sender.sendMessage("§b/mycmd-npcs §7create");
                sender.sendMessage("§b/mycmd-npcs §7check <id> §e(Show info)");
                sender.sendMessage("§b/mycmd-npcs §7delete <id> §e(Delete an entity)");
                sender.sendMessage("§b/mycmd-npcs §7add <id> <value> §e(Add command)");
                sender.sendMessage("§b/mycmd-npcs §7remove <id> <value/clearall> §e(Remove command)");
                sender.sendMessage("§b/mycmd-npcs §7changename <id> <name>");
                sender.sendMessage("§b/mycmd-npcs §7changeprofession <id> <newprofession>");
                sender.sendMessage("§b/mycmd-npcs §7changetype <id> <newtype>");
                sender.sendMessage("§b/mycmd-npcs §7AI <id> <on/off>");
                sender.sendMessage("§b/mycmd-npcs §7glowing <id> <on/off>");
                sender.sendMessage("§b/mycmd-npcs §7collidable <id> <yes/no>");
                sender.sendMessage("§b/mycmd-npcs §7movehere <id> §e(Change and save Location)");
                sender.sendMessage("§b/mycmd-npcs §7equipment <id> <hand> §e(Give Item)");
                sender.sendMessage("§b/mycmd-npcs §7silent <id> <on/off> §e(Manage noise)");
                sender.sendMessage("§b/mycmd-npcs §7temptp <id> <wxyz> §e(Move without saving)");
                sender.sendMessage("§b/mycmd-npcs §7switch <id> §e(Execution mode)");
                sender.sendMessage("§b/mycmd-npcs §7tpto <id> §e(Teleports to)");
                sender.sendMessage("§b/mycmd-npcs §7entities <page>§e(Show all created entities)");
                sender.sendMessage("§b/mycmd-npcs §72 §e(Page 2)");
            }
        }
        return false;
    }
}
