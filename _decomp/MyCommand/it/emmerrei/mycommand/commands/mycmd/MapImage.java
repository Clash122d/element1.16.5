// 
// Decompiled by Procyon v0.6.0
// 

package it.emmerrei.mycommand.commands.mycmd;

import java.io.IOException;
import it.emmerrei.mycommand.utilities.ImageOnMaps;
import it.emmerrei.mycommand.Main;
import it.emmerrei.mycommand.utilities.Language;
import org.bukkit.entity.Player;
import org.bukkit.command.CommandSender;

public class MapImage
{
    static String Title;
    
    static {
        MapImage.Title = "> §e§lMyCommand Images on a Map Utility.";
    }
    
    public static boolean RunMapImageCommand(final CommandSender sender, final String[] args) {
        Player player = null;
        if (sender instanceof Player) {
            player = (Player)sender;
        }
        if (player == null) {
            sender.sendMessage(String.valueOf(Language.CHAT_PREFIX) + Language.DENY_CONSOLE_EXECUTION);
            return false;
        }
        if (!Main.instance.checkPermissions(player, "mycommand.mapimage")) {
            sender.sendMessage(Language.NO_PERMISSIONS);
            return false;
        }
        if (args.length > 1) {
            if (!args[1].equalsIgnoreCase("update")) {
                sender.sendMessage(MapImage.Title);
            }
            if (args[1].equalsIgnoreCase("new")) {
                if (args.length > 2) {
                    ImageOnMaps.CreateNewMap(player, args[2]);
                }
                else {
                    sender.sendMessage("§3/§bmycmd mapimage new <filename>");
                }
            }
            else if (args[1].equalsIgnoreCase("list")) {
                if (Main.instance.othersdb.isSet("maps")) {
                    final String[] Maps = Main.instance.othersdb.getConfigurationSection("maps").getKeys(false).toArray(new String[0]);
                    sender.sendMessage("| §5Images stored in the config (id) :");
                    String[] array;
                    for (int length = (array = Maps).length, i = 0; i < length; ++i) {
                        final String map_id = array[i];
                        sender.sendMessage("| §8ID: §7" + map_id + " §8FileName: §7" + Main.instance.othersdb.getString("maps." + map_id));
                    }
                }
                else {
                    player.sendMessage(String.valueOf(Language.CHAT_PREFIX) + "§cNo map is set-up yet. Create a new one.");
                }
            }
            else if (args[1].equalsIgnoreCase("remove")) {
                if (args.length > 2) {
                    if (Main.instance.othersdb.isSet("maps." + args[2])) {
                        Main.instance.othersdb.set("maps." + args[2], (Object)null);
                        try {
                            Main.instance.othersdb.save(Main.instance.othersFile);
                            sender.sendMessage("| §aRemoved from the config.");
                        }
                        catch (final IOException e) {
                            e.printStackTrace();
                        }
                    }
                    else {
                        sender.sendMessage("| §cNothing found in the config file with that id.");
                    }
                }
                else {
                    sender.sendMessage("| §3/§bmycmd mapimage remove <id>");
                }
            }
            else if (args[1].equalsIgnoreCase("get")) {
                if (args.length > 2) {
                    try {
                        final int id = Integer.valueOf(args[2]);
                        ImageOnMaps.GetMap(player, id);
                    }
                    catch (final NumberFormatException e2) {
                        sender.sendMessage("| §cThe map id must be a number.");
                    }
                }
                else {
                    sender.sendMessage("| §3/§bmycmd mapimage get <id>");
                }
            }
            else if (args[1].equalsIgnoreCase("update")) {
                if (args.length > 3) {
                    try {
                        final int id = Integer.valueOf(args[2]);
                        ImageOnMaps.SetorUpdateMap(sender, id, args[3], false);
                    }
                    catch (final NumberFormatException e2) {
                        sender.sendMessage("| §cThe map id must be a number.");
                    }
                }
                else {
                    sender.sendMessage("| §3/§bmycmd mapimage update <id> <filename>");
                }
            }
            else if (args[1].equalsIgnoreCase("set")) {
                if (args.length > 3) {
                    try {
                        final int id = Integer.valueOf(args[2]);
                        ImageOnMaps.SetorUpdateMap(sender, id, args[3], true);
                    }
                    catch (final NumberFormatException e2) {
                        sender.sendMessage("| §cThe map id must be a number.");
                    }
                }
                else {
                    sender.sendMessage("| §3/§bmycmd mapimage set <id> <filename>");
                }
            }
        }
        else {
            sender.sendMessage(MapImage.Title);
            sender.sendMessage("| §5Create custom map to be used in itemframes and such.");
            sender.sendMessage("| §3/§bmycmd mapimage §3list §dShow existing maps");
            sender.sendMessage("| §3/§bmycmd mapimage §3new <filename> §dCreate a new map");
            sender.sendMessage("| §3/§bmycmd mapimage §3get <id> §dGet an existing map");
            sender.sendMessage("| §3/§bmycmd mapimage §3remove <id> §dRemove a map from config");
            sender.sendMessage("| §3/§bmycmd mapimage §3set <id> <filename> §dEdit and save");
            sender.sendMessage("| §3/§bmycmd mapimage §3update <id> <filename> §dChange without saving.");
            sender.sendMessage("| §cImages need to be located in /MyCommand/images/ folder");
            sender.sendMessage("| §eImages stored in the config will be automatically loaded on server startup.");
        }
        return false;
    }
}
