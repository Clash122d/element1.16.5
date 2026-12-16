// 
// Decompiled by Procyon v0.6.0
// 

package it.emmerrei.mycommand.commands.mycmd;

import java.util.Iterator;
import org.bukkit.plugin.Plugin;
import org.bukkit.event.Listener;
import it.emmerrei.mycommand.listener.SelectionMode;
import java.io.IOException;
import it.emmerrei.mycommand.Main;
import it.emmerrei.mycommand.utilities.Cuboid;
import it.emmerrei.mycommand.utilities.CustomRegion;
import it.emmerrei.mycommand.utilities.Language;
import org.bukkit.entity.Player;
import org.bukkit.command.CommandSender;
import org.bukkit.Location;
import java.util.HashMap;
import java.util.logging.Logger;

public class MyCmdRegions
{
    static Logger log;
    public static HashMap<String, Location> Region_pos1;
    public static HashMap<String, Location> Region_pos2;
    private static boolean listener_registered;
    
    static {
        MyCmdRegions.log = Logger.getLogger("Minecraft");
        MyCmdRegions.Region_pos1 = new HashMap<String, Location>();
        MyCmdRegions.Region_pos2 = new HashMap<String, Location>();
        MyCmdRegions.listener_registered = false;
    }
    
    public static boolean runCommand(final CommandSender sender, final String[] args) {
        Player player = null;
        if (sender instanceof Player) {
            player = (Player)sender;
        }
        if (player == null) {
            sender.sendMessage(String.valueOf(Language.CHAT_PREFIX) + Language.DENY_CONSOLE_EXECUTION);
            return false;
        }
        sender.sendMessage("> §5§lMyCommand Custom Cuboid regions.");
        if (args.length > 1) {
            if (args[1].equalsIgnoreCase("list")) {
                if (!CustomRegion.mycmdRegions.isEmpty()) {
                    for (final String region : CustomRegion.mycmdRegions.keySet()) {
                        final String boundaries = "§6(§e" + CustomRegion.mycmdRegions.get(region).getPoint1().getBlockX() + "§6, §e" + CustomRegion.mycmdRegions.get(region).getPoint1().getBlockY() + "§6, §e" + CustomRegion.mycmdRegions.get(region).getPoint1().getBlockZ() + "§6) to (§e" + CustomRegion.mycmdRegions.get(region).getPoint2().getBlockX() + "§6, §e" + CustomRegion.mycmdRegions.get(region).getPoint2().getBlockY() + "§6, §e" + CustomRegion.mycmdRegions.get(region).getPoint2().getBlockZ() + "§6) §8World: §7" + CustomRegion.mycmdRegions.get(region).getPoint1().getWorld().getName();
                        sender.sendMessage("| §8ID: §7" + region + " §8Bounds: §7" + boundaries);
                    }
                }
                else {
                    player.sendMessage(String.valueOf(Language.CHAT_PREFIX) + "§cNo region exist yet. Create a new one.");
                }
                return true;
            }
            if (args[1].equalsIgnoreCase("check")) {
                final String regions = CustomRegion.findRegionName(player);
                if (regions.equalsIgnoreCase("")) {
                    player.sendMessage(String.valueOf(Language.CHAT_PREFIX) + "§cYou're not in a mycmd region");
                }
                else {
                    player.sendMessage(String.valueOf(Language.CHAT_PREFIX) + "§aYou're currently inside those regions : §2" + regions);
                }
                return true;
            }
            if (args[1].equalsIgnoreCase("pos1") || args[1].equalsIgnoreCase("pos2")) {
                if (args[1].equalsIgnoreCase("pos1")) {
                    MyCmdRegions.Region_pos1.put(player.getName(), player.getLocation());
                }
                else {
                    MyCmdRegions.Region_pos2.put(player.getName(), player.getLocation());
                }
                sender.sendMessage(String.valueOf(Language.CHAT_PREFIX) + "§2" + args[1] + " set up to X:§a " + player.getLocation().getBlockX() + " §2Y:§a " + player.getLocation().getBlockY() + " §2Z:§a " + player.getLocation().getBlockZ());
                if (MyCmdRegions.Region_pos1.containsKey(player.getName()) && MyCmdRegions.Region_pos2.containsKey(player.getName())) {
                    sender.sendMessage(String.valueOf(Language.CHAT_PREFIX) + "§2Both position are set up!");
                    sender.sendMessage(String.valueOf(Language.CHAT_PREFIX) + "§2Type §a/mycmd region create <name> §2to create a new region");
                }
                return true;
            }
            if (args[1].equalsIgnoreCase("create")) {
                if (!MyCmdRegions.Region_pos1.containsKey(player.getName()) || !MyCmdRegions.Region_pos2.containsKey(player.getName())) {
                    sender.sendMessage(String.valueOf(Language.CHAT_PREFIX) + "§cYou need to setup the 2 cuboid point with §4/mycmd region pos1 §cand §4/mycmd region pos2");
                    return false;
                }
                if (MyCmdRegions.Region_pos1.get(player.getName()).getWorld().getName() != MyCmdRegions.Region_pos2.get(player.getName()).getWorld().getName()) {
                    sender.sendMessage(String.valueOf(Language.CHAT_PREFIX) + "§cSomething went wrong! Pos1 and Pos2 are located in 2 different worlds!");
                    return false;
                }
                if (args.length <= 2) {
                    sender.sendMessage("| §3/§bmycmd region §3create <name>");
                    return true;
                }
                if (Main.instance.othersdb.isSet("region." + args[2])) {
                    sender.sendMessage(String.valueOf(Language.CHAT_PREFIX) + "§cAnother region with this name already exist!");
                    return false;
                }
                final String s_region = String.valueOf(MyCmdRegions.Region_pos1.get(player.getName()).getWorld().getName()) + ":" + MyCmdRegions.Region_pos1.get(player.getName()).getBlockX() + ":" + MyCmdRegions.Region_pos1.get(player.getName()).getBlockY() + ":" + MyCmdRegions.Region_pos1.get(player.getName()).getBlockZ() + ":" + MyCmdRegions.Region_pos2.get(player.getName()).getBlockX() + ":" + MyCmdRegions.Region_pos2.get(player.getName()).getBlockY() + ":" + MyCmdRegions.Region_pos2.get(player.getName()).getBlockZ();
                Main.instance.othersdb.set("region." + args[2], (Object)s_region);
                try {
                    Main.instance.othersdb.save(Main.instance.othersFile);
                    sender.sendMessage(String.valueOf(Language.CHAT_PREFIX) + "§2Region " + args[2] + " created successfully.");
                }
                catch (final IOException ex) {}
                CustomRegion.loadRegionsFromDb();
                return true;
            }
            else if (args[1].equalsIgnoreCase("delete")) {
                if (args.length <= 2) {
                    sender.sendMessage("| §3/§bmycmd region §3delete <name>");
                    return true;
                }
                if (!Main.instance.othersdb.isSet("region." + args[2])) {
                    sender.sendMessage(String.valueOf(Language.CHAT_PREFIX) + "§cNo region with this name is found in the database.");
                    return false;
                }
                Main.instance.othersdb.set("region." + args[2], (Object)null);
                try {
                    Main.instance.othersdb.save(Main.instance.othersFile);
                    sender.sendMessage(String.valueOf(Language.CHAT_PREFIX) + "§2Region " + args[2] + " deleted.");
                }
                catch (final IOException ex2) {}
                return true;
            }
            else {
                if (args[1].equalsIgnoreCase("reload")) {
                    CustomRegion.loadRegionsFromDb();
                    sender.sendMessage("§aRegions reloaded.");
                    return true;
                }
                if (args[1].equalsIgnoreCase("tpto")) {
                    if (args.length > 2) {
                        if (CustomRegion.mycmdRegions.containsKey(args[2])) {
                            final Location loc = CustomRegion.mycmdRegions.get(args[2]).getCenter();
                            loc.setY((double)loc.getWorld().getHighestBlockYAt(loc));
                            MiscFeatures.PlayerPreviousLocation.put(player.getName(), player.getLocation());
                            player.teleport(loc);
                            player.sendMessage("§bTeleported to " + args[2]);
                        }
                        else {
                            sender.sendMessage("§cThis region name doesn't exist");
                        }
                    }
                    else {
                        sender.sendMessage("§3/§bmycmd region §3tpto <name>");
                    }
                    return true;
                }
                if (args[1].equalsIgnoreCase("sm")) {
                    if (!MyCmdRegions.listener_registered) {
                        final SelectionMode SMListener = new SelectionMode();
                        Main.instance.getServer().getPluginManager().registerEvents((Listener)SMListener, (Plugin)Main.instance);
                        MyCmdRegions.log.info("[MyCmd] Selection mode listener registered.");
                        MyCmdRegions.listener_registered = true;
                    }
                    if (SelectionMode.players_in_selection_mode.contains(player.getName())) {
                        SelectionMode.players_in_selection_mode.remove(player.getName());
                        sender.sendMessage("§cSelection Mode - Deactivated");
                    }
                    else {
                        SelectionMode.players_in_selection_mode.add(player.getName());
                        sender.sendMessage("§aSelection Mode - Activated");
                        sender.sendMessage("§aLeft Click = Pos1 §2Right Click = Pos2");
                    }
                    return true;
                }
                sender.sendMessage("§cSub-Command not found. /mycmd region.");
            }
        }
        else {
            sender.sendMessage("| §d Create them to use later in a command. PH $mycmdregionname");
            sender.sendMessage("| §3/§bmycmd region §3sm §dTurn On-Off the Selection mode.");
            sender.sendMessage("| §3/§bmycmd region §3list §dShow existing regions");
            sender.sendMessage("| §3/§bmycmd region §3check §dCheck if you're in a region");
            sender.sendMessage("| §3/§bmycmd region §3pos1 §dSet up point 1");
            sender.sendMessage("| §3/§bmycmd region §3pos2 §dSet up point 2");
            sender.sendMessage("| §3/§bmycmd region §3create <name> §dCreate a new region");
            sender.sendMessage("| §3/§bmycmd region §3delete <name> §dDelete a region");
            sender.sendMessage("| §3/§bmycmd region §3tpto <name> §dTeleport at the center");
            sender.sendMessage("| §3/§bmycmd region §3reload §dReload the regions");
        }
        return false;
    }
}
