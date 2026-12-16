// 
// Decompiled by Procyon v0.6.0
// 

package it.emmerrei.mycommand.commands.mycmd;

import it.emmerrei.mycommand.MyCommand;
import java.util.Iterator;
import it.emmerrei.mycommand.utilities.MerchantShop;
import it.emmerrei.mycommand.utilities.anvilgui.CreateAndOpen;
import it.emmerrei.mycommand.execute.types.MakeIconMenu;
import it.emmerrei.mycommand.utilities.enums.CommandsType;
import it.emmerrei.mycommand.execute.types.Book;
import it.emmerrei.mycommand.utilities.GetCustomHead;
import org.bukkit.inventory.ItemStack;
import org.bukkit.Material;
import it.emmerrei.mycommand.CommandRegister;
import java.util.ArrayList;
import java.util.List;
import it.emmerrei.mycommand.utilities.CustomLogger;
import java.io.IOException;
import org.bukkit.Bukkit;
import it.emmerrei.mycommand.utilities.Language;
import org.bukkit.entity.Player;
import it.emmerrei.mycommand.LoadCommands;
import it.emmerrei.mycommand.Main;
import org.bukkit.command.CommandSender;
import org.bukkit.Location;
import java.util.HashMap;

public class MiscFeatures
{
    public static HashMap<String, Location> PlayerPreviousLocation;
    
    static {
        MiscFeatures.PlayerPreviousLocation = new HashMap<String, Location>();
    }
    
    public static boolean Status(final CommandSender sender, final String[] args) {
        if (args.length == 2 && args[1].equalsIgnoreCase("2")) {
            sender.sendMessage("§eMyCommand Status. §cPage 2.");
        }
        else {
            sender.sendMessage(Main.instance.MYCMD_HEAD_TITLE);
            final Runtime runtime = Runtime.getRuntime();
            final long freemem = runtime.freeMemory() / 1048576L;
            final long maxmem = runtime.maxMemory() / 1048576L;
            final long usedmem = maxmem - freemem;
            final float percent = usedmem / (float)maxmem * 100.0f;
            sender.sendMessage("§b Server Version§9: §3" + Main.version);
            sender.sendMessage("§b Arch: §3" + System.getProperty("os.arch") + " §bOS: §3" + System.getProperty("os.name") + " §bVer. §3" + System.getProperty("os.version") + " §bCPU Count: §3" + runtime.availableProcessors());
            sender.sendMessage("§b RAM Usage: §3§9" + (int)usedmem + "MB §3/§9" + (int)maxmem + "MB §8(§b" + (int)Math.floor(percent) + "§3%§8)");
            sender.sendMessage("§b Custom MyCommand commands§9: §3" + LoadCommands.Plugin_Commands.size());
            final String[] Listeners = Main.instance.config.getConfigurationSection("LISTENERS").getKeys(false).toArray(new String[0]);
            String ltext = "";
            String[] array;
            for (int length = (array = Listeners).length, i = 0; i < length; ++i) {
                final String l = array[i];
                if (Main.instance.config.getBoolean("LISTENERS." + l)) {
                    ltext = String.valueOf(ltext) + "§a" + l + " §8, ";
                }
                else {
                    ltext = String.valueOf(ltext) + "§c" + l + " §8, ";
                }
            }
            sender.sendMessage("§b Active Listeners§9: " + ltext);
        }
        return true;
    }
    
    public static boolean CustomLocations(final CommandSender sender, final String[] args) {
        Player player = null;
        if (sender instanceof Player) {
            player = (Player)sender;
        }
        if (!Main.instance.checkPermissions(player, "mycommand.locations")) {
            sender.sendMessage(Language.NO_PERMISSIONS);
            return false;
        }
        if (args.length > 1) {
            if (args[1].equalsIgnoreCase("list")) {
                if (Main.instance.othersdb.isSet("locations")) {
                    final String[] Stored_Locations = Main.instance.othersdb.getConfigurationSection("locations").getKeys(false).toArray(new String[0]);
                    String[] array;
                    for (int length = (array = Stored_Locations).length, i = 0; i < length; ++i) {
                        final String loc_name = array[i];
                        final String sloc = Main.instance.othersdb.getString("locations." + loc_name);
                        if (Bukkit.getWorld(sloc.split(";")[0]) != null) {
                            final Location loc = new Location(Bukkit.getWorld(sloc.split(";")[0]), (double)Double.valueOf(sloc.split(";")[1]), (double)Double.valueOf(sloc.split(";")[2]), (double)Double.valueOf(sloc.split(";")[3]), (float)Float.valueOf(sloc.split(";")[4]), (float)Float.valueOf(sloc.split(";")[5]));
                            final String text = "§6(§e" + loc.getBlockX() + "§6, §e" + loc.getBlockY() + "§6, §e" + loc.getBlockZ() + "§6) worldname : (§e" + loc.getWorld().getName() + "§6)";
                            sender.sendMessage("| §8ID: §7" + loc_name + " §8Coord... §7" + text);
                        }
                        else {
                            sender.sendMessage("| §8ID: §7" + loc_name + " §cNot available.. Is world loaded?");
                        }
                    }
                }
                else {
                    player.sendMessage(String.valueOf(Language.CHAT_PREFIX) + "§cNo locations exist yet. Create a new one.");
                }
                return true;
            }
            if (args[1].equalsIgnoreCase("tp")) {
                if (args.length > 2) {
                    if (Main.instance.othersdb.isSet("locations." + args[2])) {
                        final String sloc2 = Main.instance.othersdb.getString("locations." + args[2]);
                        if (Bukkit.getWorld(sloc2.split(";")[0]) != null) {
                            final Location loc2 = new Location(Bukkit.getWorld(sloc2.split(";")[0]), (double)Double.valueOf(sloc2.split(";")[1]), (double)Double.valueOf(sloc2.split(";")[2]), (double)Double.valueOf(sloc2.split(";")[3]), (float)Float.valueOf(sloc2.split(";")[4]), (float)Float.valueOf(sloc2.split(";")[5]));
                            final String text2 = "§6(§e" + loc2.getBlockX() + "§6, §e" + loc2.getBlockY() + "§6, §e" + loc2.getBlockZ() + "§6) worldname : (§e" + loc2.getWorld().getName() + "§6)";
                            MiscFeatures.PlayerPreviousLocation.put(player.getName(), player.getLocation());
                            player.teleport(loc2);
                            player.sendMessage("§bTeleported to " + text2);
                        }
                        else {
                            sender.sendMessage("§cLocation not available.. Is world loaded?");
                        }
                    }
                    else {
                        sender.sendMessage("§cNo location is saved with that name.");
                    }
                }
                else {
                    sender.sendMessage("§3/§bmycmd locations §3tp <name>");
                }
                return true;
            }
            if (args[1].equalsIgnoreCase("create")) {
                if (args.length <= 2) {
                    sender.sendMessage("| §3/§bmycmd locations §3create <name>");
                    return true;
                }
                if (Main.instance.othersdb.isSet("locations." + args[2])) {
                    sender.sendMessage(String.valueOf(Language.CHAT_PREFIX) + "§cAnother location with this name already exist!");
                    return false;
                }
                final String newloc = String.valueOf(player.getLocation().getWorld().getName()) + ";" + player.getLocation().getX() + ";" + player.getLocation().getY() + ";" + player.getLocation().getZ() + ";" + player.getLocation().getYaw() + ";" + player.getLocation().getPitch();
                Main.instance.othersdb.set("locations." + args[2], (Object)newloc);
                try {
                    Main.instance.othersdb.save(Main.instance.othersFile);
                    sender.sendMessage(String.valueOf(Language.CHAT_PREFIX) + "§2Location " + args[2] + " created successfully.");
                }
                catch (final IOException ex) {}
                return true;
            }
            else if (args[1].equalsIgnoreCase("delete")) {
                if (args.length <= 2) {
                    sender.sendMessage("| §3/§bmycmd locations §3delete <name>");
                    return true;
                }
                if (!Main.instance.othersdb.isSet("locations." + args[2])) {
                    sender.sendMessage(String.valueOf(Language.CHAT_PREFIX) + "§cNo location with this name is found in the database.");
                    return false;
                }
                Main.instance.othersdb.set("locations." + args[2], (Object)null);
                try {
                    Main.instance.othersdb.save(Main.instance.othersFile);
                    sender.sendMessage(String.valueOf(Language.CHAT_PREFIX) + "§2Location " + args[2] + " deleted.");
                }
                catch (final IOException ex2) {}
                return true;
            }
            else {
                if (args[1].equalsIgnoreCase("changeworld")) {
                    if (args.length > 2) {
                        if (Bukkit.getWorld(args[2]) != null) {
                            sender.sendMessage("§aTeleporting to §2" + args[2] + " §aspawn.");
                            MiscFeatures.PlayerPreviousLocation.put(player.getName(), player.getLocation());
                            player.teleport(Bukkit.getWorld(args[2]).getSpawnLocation());
                        }
                        else {
                            sender.sendMessage("§cThis world doesn't exist!");
                        }
                    }
                    else {
                        sender.sendMessage("| §b/mycmd locations changeworld <world_name>");
                    }
                    return true;
                }
                if (args[1].equalsIgnoreCase("spawn")) {
                    MiscFeatures.PlayerPreviousLocation.put(player.getName(), player.getLocation());
                    player.teleport(player.getWorld().getSpawnLocation());
                    return true;
                }
                if (args[1].equalsIgnoreCase("setspawn")) {
                    player.getWorld().setSpawnLocation(player.getLocation());
                    sender.sendMessage("§aCurrent world spawn set to player position.");
                    return true;
                }
                if (args[1].equalsIgnoreCase("back")) {
                    if (MiscFeatures.PlayerPreviousLocation.containsKey(player.getName())) {
                        final Location previousloc = player.getLocation();
                        player.teleport((Location)MiscFeatures.PlayerPreviousLocation.get(player.getName()));
                        MiscFeatures.PlayerPreviousLocation.put(player.getName(), previousloc);
                    }
                    else {
                        sender.sendMessage("§cNo old entry is available to teleport");
                    }
                    return true;
                }
                sender.sendMessage("§cSub-Command not found. /mycmd locations.");
            }
        }
        else {
            sender.sendMessage("> §5§lMyCommand Custom locations.");
            sender.sendMessage("| §b/mycmd locations create <name>");
            sender.sendMessage("| §b/mycmd locations delete <name>");
            sender.sendMessage("| §b/mycmd locations tp <name>");
            sender.sendMessage("| §b/mycmd locations changeworld <name>");
            sender.sendMessage("| §b/mycmd locations spawn");
            sender.sendMessage("| §b/mycmd locations setspawn");
            sender.sendMessage("| §b/mycmd locations back");
            sender.sendMessage("| §b/mycmd locations list");
        }
        return false;
    }
    
    public static boolean ShowPlaceHolders(final CommandSender sender, final String[] args) {
        if (args.length == 2 && args[1].equalsIgnoreCase("2")) {
            sender.sendMessage("§eMyCommand PlaceHolders. §cPage 2.");
            sender.sendMessage(" §b$arg1 , $arg2 ... $arg9 , $multiargs");
            sender.sendMessage(" §b$money §7, §b$balance §6(Require Vault Plugin)");
            sender.sendMessage(" §b$wgregionname §6(require WorldGuard)§b §7, $chatprefix §7, $chatsuffix §7, $primarygroup §6(Requires Vault and a Chat pl.)");
            sender.sendMessage(" §b$NoReplace §6(At the start of a line to not replace anything)");
            sender.sendMessage(" §b$BCPlayerCount%servername% , $BCPlayerList%servername% §6(Bungeecord)");
            sender.sendMessage(" §b$GetPlayerByName%playername% §6(Switch the player from where get the information)");
            sender.sendMessage(" §b$GetRandomStringFromList%string1;string2;...3% §6( Return with only one string from the list)");
            sender.sendMessage("§cfor more placeholders visit the MyCommand bukkit page.");
        }
        else {
            sender.sendMessage("§eMyCommand PlaceHolders. §cPage 1.");
            sender.sendMessage("§bColors : §6Use &1 to &9 and &a to &f. §dOr $random_color");
            sender.sendMessage(" §b$player §7, §e$uuid §7, §b$world §7, §e$gamemode §7, §b$biome");
            sender.sendMessage(" §b$health §7, §e$food §7, §b$exp §7, §e$level");
            sender.sendMessage(" §b$locX v, §e$locY §7, §b$locZ §7, §e$loc_highestY §7, §e$loc_pitch §7, §b$loc_yaw §7, §e$loc_direction");
            sender.sendMessage(" §b§e$iteminhand §7, §b$amount_iteminhand §7, §e$name_iteminhand §7, §b$iteminoffhand §7, §c$targetblockname §7, §e$getaddress §7, §b$getdisplayname §7, §e$getplayerlistname §7, §b$canpickupitems §7, §e$getmaxhealth §7, §b$getallowflight §7, §e$gettotalexperience §7, §b$getexptolevel §7, §b$inventorysize");
            sender.sendMessage(" §b$rnd6 §7, §e$rnd64 §7, §b$rnd100 §7, §e$randomnumber%n% §7, §b$randomplayer");
            sender.sendMessage(" §e$time §7, §b$todaydate §7, §e$online §7, §b$ponline §7, §e$server-name §7, §b$server-motd §7, §e$oplist");
            sender.sendMessage(" §b$PlayerData%Variable% §7or §b$PlayerDataFor%PlayerName%VarName%");
            sender.sendMessage("§e/mycmd placeholders 2 §6(Page 2)");
        }
        return true;
    }
    
    public static boolean WriteLog(final CommandSender sender, final String[] args) {
        if (args.length > 1) {
            String message = args[1];
            for (int x = 2; x < args.length; ++x) {
                message = String.valueOf(message) + " " + args[x];
            }
            CustomLogger.writeLog(message, "mycmd.log");
            sender.sendMessage("§aCheck §2/MyCommand/logs/mycmd.log");
        }
        else {
            sender.sendMessage("§3/§bmycmd log <message>");
        }
        return true;
    }
    
    public static boolean RegisterDebug(final CommandSender sender, final String[] args) {
        if (args.length > 1) {
            final HashMap<Integer, List<String>> TabCompleter = new HashMap<Integer, List<String>>();
            final List<String> Aliases = new ArrayList<String>();
            if (CommandRegister.registerCommand(args[1], "mycommand.debugcmd", "MyCommand Registered Debug", Aliases, TabCompleter, null)) {
                sender.sendMessage("§aCommand Registered!");
            }
            else {
                sender.sendMessage("§cThis command already exist.");
            }
            return true;
        }
        sender.sendMessage("§cThis command register an custom command as a Real Command.With Tab-Complete support.");
        sender.sendMessage("§cFor now the RealCommand it's an empty command.But it's useful for the tab completer.");
        sender.sendMessage("§e - Put registered: true in your commands.yml for register it when the plugin start.");
        sender.sendMessage("§b - /mycmd register <command name> (without slash)");
        return false;
    }
    
    public static boolean GetTexturedHead(final CommandSender sender, final String[] args) {
        Player player = null;
        if (sender instanceof Player) {
            player = (Player)sender;
        }
        if (player == null) {
            sender.sendMessage("§cYou can't run this command from the console");
            return false;
        }
        if (args.length > 1) {
            sender.sendMessage("Requesting");
            ItemStack head = new ItemStack(Material.AIR, 1);
            if (Main.FIX_FOR_OLD_VERSION_ITEMNAMES) {
                head = new ItemStack(Material.getMaterial("SKULL_ITEM"), 1);
            }
            else {
                head = new ItemStack(Material.PLAYER_HEAD, 1);
            }
            player.getInventory().addItem(new ItemStack[] { GetCustomHead.createSkull(head, args[1]) });
        }
        else {
            sender.sendMessage("§b/mycmd givehead <texture_value>");
        }
        return true;
    }
    
    public static boolean BooksFromCommand(final CommandSender sender, final String[] args) {
        Player player = null;
        if (sender instanceof Player) {
            player = (Player)sender;
        }
        if (player == null) {
            sender.sendMessage("§cYou can't run this command from the console");
            return false;
        }
        if (!Main.instance.checkPermissions(player, "mycommand.book")) {
            sender.sendMessage(Language.NO_PERMISSIONS);
            return false;
        }
        if (args.length > 1) {
            if (args.length > 3) {
                if (args[1].equalsIgnoreCase("create")) {
                    Book.CreateABookFromACommand(player, args[2], args[3]);
                }
                else {
                    sender.sendMessage("§b/mycmd books create <command_name> <text|runcmd>");
                }
            }
            else if (args.length > 1) {
                if (args[1].equalsIgnoreCase("run")) {
                    Book.RunBookInHandTextAsCommands(player);
                }
                else {
                    sender.sendMessage("§b/mycmd books <run|create>");
                }
            }
            else {
                sender.sendMessage("§b/mycmd books <run|create>");
            }
        }
        else {
            sender.sendMessage("§b/mycmd books create <command_name> <text|runcmd>");
            sender.sendMessage("§b/mycmd books run");
        }
        return true;
    }
    
    public static boolean OpenIconMenues(final CommandSender sender, final String[] args) {
        if (args.length > 2) {
            final String playername = args[1];
            Player targetPlayer = null;
            for (final Player p : Bukkit.getOnlinePlayers()) {
                if (p.getName().equalsIgnoreCase(playername)) {
                    targetPlayer = p;
                    break;
                }
            }
            if (targetPlayer == null) {
                sender.sendMessage(String.valueOf(Language.CHAT_PREFIX) + "§cNo player found with this name : " + playername);
                return false;
            }
            final String cmd_name = args[2];
            final MyCommand mycmd = LoadCommands.returnCommandByName(cmd_name);
            if (mycmd != null) {
                String message = "";
                if (args.length > 3) {
                    message = " " + args[3];
                    for (int x = 4; x < args.length; ++x) {
                        message = String.valueOf(message) + " " + args[x];
                    }
                }
                if (mycmd.getTypes().contains(CommandsType.ICON_MENU)) {
                    MakeIconMenu.SendMenu(mycmd.getName(), targetPlayer, mycmd.getFileName(), message, 0, mycmd.getDelayinSec());
                }
                else if (mycmd.getTypes().contains(CommandsType.ANVIL_GUI)) {
                    CreateAndOpen.CreateGUI(targetPlayer, mycmd, message, 0);
                }
                else if (mycmd.getTypes().contains(CommandsType.MERCHANT)) {
                    MerchantShop.OpenMerchant(targetPlayer, mycmd, message, 0);
                }
                else {
                    sender.sendMessage("§cThe target command must be ICONMENU , ANVIL_GUI or MERCHANT");
                }
            }
            else {
                sender.sendMessage("§cNo command found with this name : " + cmd_name);
            }
        }
        else {
            sender.sendMessage("§3/§bmycmd opengui <player> <command_name> <args>");
        }
        return false;
    }
}
