// 
// Decompiled by Procyon v0.6.0
// 

package it.emmerrei.mycommand.commands.mycmd;

import java.util.List;
import org.bukkit.inventory.ItemStack;
import org.bukkit.Material;
import java.util.ArrayList;
import java.io.IOException;
import it.emmerrei.mycommand.utilities.ReplaceVariables;
import org.bukkit.entity.ArmorStand;
import it.emmerrei.mycommand.utilities.HolographicFeatures;
import it.emmerrei.mycommand.Main;
import it.emmerrei.mycommand.utilities.Language;
import org.bukkit.entity.Player;
import org.bukkit.command.CommandSender;

public class HolographicCommands
{
    public static boolean Run(final CommandSender sender, final String[] args) {
        Player player = null;
        if (sender instanceof Player) {
            player = (Player)sender;
        }
        if (player == null) {
            sender.sendMessage(String.valueOf(Language.CHAT_PREFIX) + Language.DENY_CONSOLE_EXECUTION);
            return false;
        }
        if (!Main.instance.checkPermissions(player, "mycommand.hologram")) {
            sender.sendMessage(Language.NO_PERMISSIONS);
            return false;
        }
        if (args.length > 1) {
            if (args[1].equalsIgnoreCase("near")) {
                HolographicFeatures.Show_Near_List_Name(player);
            }
            else if (args[1].equalsIgnoreCase("justspawn")) {
                final ArmorStand stand = (ArmorStand)player.getWorld().spawn(player.getLocation(), (Class)ArmorStand.class);
                String m = "";
                for (int x = 2; x < args.length; ++x) {
                    if (x == 2) {
                        m = args[x];
                    }
                    else {
                        m = String.valueOf(m) + " " + args[x];
                    }
                }
                m = ReplaceVariables.Replace(player, m, "", ReplaceVariables.ReplaceExceptions.NORMAL_MODE, 0, true);
                stand.setCustomName(m);
                stand.setCustomNameVisible(true);
                stand.setSmall(true);
                stand.setCanPickupItems(false);
                stand.setGravity(false);
                stand.setVisible(false);
            }
            else {
                if (args[1].equalsIgnoreCase("create")) {
                    if (args.length > 2) {
                        if (!Main.instance.hologram_database.isSet(args[2])) {
                            Main.instance.hologram_database.set(String.valueOf(args[2]) + ".loc", (Object)(String.valueOf(player.getWorld().getName()) + ":" + player.getLocation().getX() + ":" + player.getLocation().getY() + ":" + player.getLocation().getZ()));
                            try {
                                Main.instance.hologram_database.save(Main.instance.hologram_databaseFile);
                                sender.sendMessage("§aCreated with success at the player location");
                            }
                            catch (final IOException e) {
                                e.printStackTrace();
                            }
                        }
                        else {
                            sender.sendMessage("§cThere is already another hologram saved with this name.");
                        }
                    }
                    else {
                        sender.sendMessage("§3/§bmycmd hologram §ecreate <name>");
                    }
                    return false;
                }
                if (args[1].equalsIgnoreCase("movehere")) {
                    if (args.length > 2) {
                        if (Main.instance.hologram_database.isSet(args[2])) {
                            Main.instance.hologram_database.set(String.valueOf(args[2]) + ".loc", (Object)(String.valueOf(player.getWorld().getName()) + ":" + player.getLocation().getX() + ":" + player.getLocation().getY() + ":" + player.getLocation().getZ()));
                            try {
                                Main.instance.hologram_database.save(Main.instance.hologram_databaseFile);
                                sender.sendMessage("§aMoved with success at the player location");
                            }
                            catch (final IOException e) {
                                e.printStackTrace();
                            }
                            HolographicFeatures.removeByName(args[2], false);
                            HolographicFeatures.SpawnHologram(args[2]);
                        }
                        else {
                            sender.sendMessage("§cThere is no hologram saved with this name.");
                        }
                    }
                    else {
                        sender.sendMessage("§3/§bmycmd hologram §emovehere <name>");
                    }
                    return false;
                }
                if (args[1].equalsIgnoreCase("addline")) {
                    if (args.length > 3) {
                        if (Main.instance.hologram_database.isSet(args[2])) {
                            String i = "";
                            for (int x2 = 3; x2 < args.length; ++x2) {
                                if (x2 == 3) {
                                    i = args[x2];
                                }
                                else {
                                    i = String.valueOf(i) + " " + args[x2];
                                }
                            }
                            HolographicFeatures.Add_RemoveOrEditLine(player, args[2], i, 0, "ADD");
                        }
                        else {
                            sender.sendMessage("§cThere is no hologram saved with this name.");
                            sender.sendMessage("§3Create a new one with the command : /§bmycmd hologram §ecreate <name>");
                        }
                    }
                    else {
                        sender.sendMessage("§3/§bmycmd hologram addline <holo-name> §e<text>");
                    }
                }
                else if (args[1].equalsIgnoreCase("editline")) {
                    if (args.length > 4) {
                        if (Main.instance.hologram_database.isSet(args[2])) {
                            int line = 1;
                            try {
                                line = Integer.valueOf(args[3]);
                            }
                            catch (final NumberFormatException e2) {
                                sender.sendMessage("§cInsert a valid line number!");
                                return false;
                            }
                            String m = "";
                            for (int x = 4; x < args.length; ++x) {
                                if (x == 4) {
                                    m = args[x];
                                }
                                else {
                                    m = String.valueOf(m) + " " + args[x];
                                }
                            }
                            HolographicFeatures.Add_RemoveOrEditLine(player, args[2], m, line, "EDIT");
                        }
                        else {
                            sender.sendMessage("§cThere is no hologram saved with this name.");
                            sender.sendMessage("§3Create a new one with the command : /§bmycmd hologram §ecreate <name>");
                        }
                    }
                    else {
                        sender.sendMessage("§3/§bmycmd hologram editline <holo-name> <line> §e<text>");
                    }
                }
                else if (args[1].equalsIgnoreCase("removeline")) {
                    if (args.length > 3) {
                        if (Main.instance.hologram_database.isSet(args[2])) {
                            int line = 1;
                            try {
                                line = Integer.valueOf(args[3]);
                            }
                            catch (final NumberFormatException e2) {
                                sender.sendMessage("§cInsert a valid line number!");
                                return false;
                            }
                            HolographicFeatures.Add_RemoveOrEditLine(player, args[2], "", line, "REMOVE");
                        }
                        else {
                            sender.sendMessage("§cThere is no hologram saved with this name.");
                            sender.sendMessage("§3Create a new one with the command : /§bmycmd hologram §ecreate <name>");
                        }
                    }
                    else {
                        sender.sendMessage("§3/§bmycmd hologram removeline <holo-name> <line>");
                    }
                }
                else if (args[1].equalsIgnoreCase("delete")) {
                    if (args.length > 2) {
                        if (Main.instance.hologram_database.isSet(args[2])) {
                            Main.instance.hologram_database.set(args[2], (Object)null);
                            HolographicFeatures.removeByName(args[2], false);
                            try {
                                Main.instance.hologram_database.save(Main.instance.hologram_databaseFile);
                                sender.sendMessage("§eRemoved with success");
                            }
                            catch (final IOException e) {
                                e.printStackTrace();
                            }
                        }
                        else {
                            sender.sendMessage("§cThere is already another hologram saved with this name.");
                        }
                    }
                    else {
                        sender.sendMessage("§3/§bmycmd hologram §edelete <name>");
                    }
                }
                else if (!args[1].equalsIgnoreCase("reload")) {
                    if (args[1].equalsIgnoreCase("makevisible")) {
                        HolographicFeatures.Make_Near_Stand_Visible(player);
                    }
                    else if (args[1].equalsIgnoreCase("addcommand")) {
                        if (args.length > 3) {
                            if (Main.instance.hologram_database.isSet(args[2])) {
                                if (!Main.HOLOGRAM_LISTENER) {
                                    sender.sendMessage("§c§oThe HOLOGRAM listener is OFF.");
                                    sender.sendMessage("§cPut LISTENERS.HOLOGRAM_LISTENER: true in the config.yml");
                                }
                                if (Main.instance.hologram_database.isSet(String.valueOf(args[2]) + ".run_mode")) {
                                    final String mode = Main.instance.hologram_database.getString(String.valueOf(args[2]) + ".run_mode");
                                    if (mode.equalsIgnoreCase("CONSOLE") && !player.isOp()) {
                                        sender.sendMessage(String.valueOf(Language.CHAT_PREFIX) + Language.NO_PERMISSIONS);
                                        return false;
                                    }
                                }
                                List<String> commands = new ArrayList<String>();
                                if (Main.instance.hologram_database.isSet(String.valueOf(args[2]) + ".commands")) {
                                    commands = Main.instance.hologram_database.getStringList(String.valueOf(args[2]) + ".commands");
                                }
                                String m = "";
                                for (int x = 3; x < args.length; ++x) {
                                    if (x == 3) {
                                        m = args[x];
                                    }
                                    else {
                                        m = String.valueOf(m) + " " + args[x];
                                    }
                                }
                                commands.add(m);
                                Main.instance.hologram_database.set(String.valueOf(args[2]) + ".commands", (Object)commands);
                                try {
                                    Main.instance.hologram_database.save(Main.instance.hologram_databaseFile);
                                    sender.sendMessage("§aCommand added with success");
                                }
                                catch (final IOException e3) {
                                    e3.printStackTrace();
                                }
                            }
                            else {
                                sender.sendMessage("§cThere is no hologram saved with this name.");
                                sender.sendMessage("§3Create a new one with the command : /§bmycmd hologram §ecreate <name>");
                            }
                        }
                        else {
                            sender.sendMessage("§3/§bmycmd hologram addcommand <holo-name> §e<command>");
                        }
                    }
                    else if (args[1].equalsIgnoreCase("deletecommands")) {
                        if (args.length > 2) {
                            if (Main.instance.hologram_database.isSet(args[2])) {
                                Main.instance.hologram_database.set(String.valueOf(args[2]) + ".commands", (Object)null);
                                try {
                                    Main.instance.hologram_database.save(Main.instance.hologram_databaseFile);
                                    sender.sendMessage("§cRemoved all the commands from this hologram.");
                                }
                                catch (final IOException e) {
                                    e.printStackTrace();
                                }
                            }
                            else {
                                sender.sendMessage("§cThere is no hologram saved with this name.");
                            }
                        }
                        else {
                            sender.sendMessage("§3/§bmycmd hologram deletecommands <holo-name> §e<command>");
                        }
                    }
                    else if (args[1].equalsIgnoreCase("switch")) {
                        if (args.length > 2) {
                            if (Main.instance.hologram_database.isSet(args[2])) {
                                if (!player.isOp()) {
                                    sender.sendMessage(String.valueOf(Language.CHAT_PREFIX) + Language.NO_PERMISSIONS);
                                    return false;
                                }
                                String mode = "PLAYER";
                                if (Main.instance.hologram_database.isSet(String.valueOf(args[2]) + ".run_mode")) {
                                    mode = Main.instance.hologram_database.getString(String.valueOf(args[2]) + ".run_mode");
                                    if (mode.equalsIgnoreCase("CONSOLE")) {
                                        mode = "PLAYER";
                                        Main.instance.hologram_database.set(String.valueOf(args[2]) + ".run_mode", (Object)mode);
                                    }
                                    else {
                                        mode = "CONSOLE";
                                        Main.instance.hologram_database.set(String.valueOf(args[2]) + ".run_mode", (Object)mode);
                                    }
                                }
                                else {
                                    mode = "CONSOLE";
                                    Main.instance.hologram_database.set(String.valueOf(args[2]) + ".run_mode", (Object)mode);
                                }
                                try {
                                    Main.instance.hologram_database.save(Main.instance.hologram_databaseFile);
                                    sender.sendMessage("§3The commands in this hologram are now performed from the §b" + mode);
                                }
                                catch (final IOException e4) {
                                    e4.printStackTrace();
                                }
                            }
                            else {
                                sender.sendMessage("§cThere is no hologram saved with this name.");
                            }
                        }
                        else {
                            sender.sendMessage("§3/§bmycmd hologram switch <holo-name>");
                        }
                    }
                    else if (args[1].equalsIgnoreCase("floatingitem")) {
                        if (args.length > 3) {
                            if (Main.instance.hologram_database.isSet(args[2])) {
                                final String material_name = args[3];
                                if (material_name.equalsIgnoreCase("remove")) {
                                    try {
                                        Main.instance.hologram_database.set(String.valueOf(args[2]) + ".floating_item", (Object)null);
                                        Main.instance.hologram_database.save(Main.instance.hologram_databaseFile);
                                        HolographicFeatures.removeByName(args[2], false);
                                        HolographicFeatures.SpawnHologram(args[2]);
                                        sender.sendMessage("§aItem removed with success");
                                    }
                                    catch (final IOException e4) {
                                        e4.printStackTrace();
                                    }
                                    return true;
                                }
                                try {
                                    final ItemStack is = new ItemStack(Material.getMaterial(material_name), 1);
                                    try {
                                        Main.instance.hologram_database.set(String.valueOf(args[2]) + ".floating_item", (Object)is);
                                        Main.instance.hologram_database.save(Main.instance.hologram_databaseFile);
                                        HolographicFeatures.removeByName(args[2], false);
                                        HolographicFeatures.SpawnHologram(args[2]);
                                        sender.sendMessage("§aItem added with success");
                                    }
                                    catch (final IOException e5) {
                                        e5.printStackTrace();
                                    }
                                    return true;
                                }
                                catch (final Exception e6) {
                                    sender.sendMessage("§cThe material name typed is invalid.");
                                    return false;
                                }
                            }
                            sender.sendMessage("§cThere is no hologram saved with this name.");
                            sender.sendMessage("§3Create a new one with the command : /§bmycmd hologram §ecreate <name>");
                        }
                        else {
                            sender.sendMessage("§3/§bmycmd hologram floatingitem <holo-name> §e<material_name>");
                        }
                    }
                }
            }
        }
        else {
            sender.sendMessage("> §eMyCommand Holographic Menu");
            sender.sendMessage("§bCreate new commands by type: HOLOGRAPHIC_TEXT, and put your text in the 'text' field' -> §3/mycmd-edit");
            sender.sendMessage("| §3/§bmycmd hologram §ecreate <name>");
            sender.sendMessage("| §3/§bmycmd hologram §edelete <name>");
            sender.sendMessage("| §3/§bmycmd hologram addline §e<holo_name> <text>");
            sender.sendMessage("| §3/§bmycmd hologram removeline §e<holo_name> <n>");
            sender.sendMessage("| §3/§bmycmd hologram editline §e<holo_name> <n> <text>");
            sender.sendMessage("| §3/§bmycmd hologram movehere §e<holo_name>");
            sender.sendMessage("| §3/§bmycmd hologram floatingitem §e<holo-name> <item | remove>");
            sender.sendMessage("| §3/§bmycmd hologram §enear §d(Show near created holograms)");
            sender.sendMessage("| §3/§bmycmd hologram §emakevisible §d(Show/Hide)");
            sender.sendMessage("| §3/§bmycmd hologram addcommand §e<holo_name> <command>");
            sender.sendMessage("| §3/§bmycmd hologram deletecommands §e<holo_name>");
            sender.sendMessage("| §3/§bmycmd hologram switch §e<holo_name> §d(Change execution mode)");
            sender.sendMessage("| §3/§bmycmd-reload §eholograms §d(Respawn holograms)");
        }
        return true;
    }
}
