// 
// Decompiled by Procyon v0.6.0
// 

package it.emmerrei.mycommand.commands;

import java.util.List;
import java.util.Iterator;
import java.util.HashMap;
import it.emmerrei.mycommand.execute.types.RawText;
import it.emmerrei.mycommand.utilities.ReplaceVariables;
import org.bukkit.configuration.file.FileConfiguration;
import it.emmerrei.mycommand.utilities.ScriptSystem;
import java.io.IOException;
import java.io.File;
import java.util.ArrayList;
import org.bukkit.Bukkit;
import it.emmerrei.mycommand.sql.SQLClass;
import it.emmerrei.mycommand.utilities.Language;
import it.emmerrei.mycommand.utilities.PlayerDataUtilities;
import org.bukkit.entity.Player;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import java.util.logging.Logger;
import it.emmerrei.mycommand.Main;
import org.bukkit.command.CommandExecutor;

public class CmdPlayerData implements CommandExecutor
{
    Main plugin;
    Logger log;
    
    public CmdPlayerData(final Main plugin) {
        this.log = Logger.getLogger("Minecraft");
        this.plugin = plugin;
    }
    
    public boolean onCommand(final CommandSender sender, final Command command, final String label, final String[] args) {
        Player player = null;
        if (sender instanceof Player) {
            player = (Player)sender;
        }
        if (command.getName().equalsIgnoreCase("mycmd-playerdata")) {
            if (!this.plugin.checkPermissions(player, "mycommand.playerdata")) {
                return false;
            }
            if (args.length > 0) {
                boolean silent_output = false;
                if (args[0].contains("_silent")) {
                    args[0] = args[0].replace("_silent", "");
                    silent_output = true;
                }
                if (args[0].equalsIgnoreCase("convert_to_new_flat_style")) {
                    final long time = System.currentTimeMillis();
                    PlayerDataUtilities.ConvertOldFileToNewStyle();
                    sender.sendMessage(String.valueOf(Language.CHAT_PREFIX) + "§aConverted in §8(§7" + (System.currentTimeMillis() - time) + "ms§8)");
                    return true;
                }
                if (args[0].equalsIgnoreCase("convert_flatfile_to_mysql")) {
                    if (SQLClass.SQL_USE) {
                        sender.sendMessage(String.valueOf(Language.CHAT_PREFIX) + "§aConverting.... check the console for status");
                        PlayerDataUtilities.ConvertPerFileFlatFiletoMySQL();
                    }
                    else {
                        sender.sendMessage(String.valueOf(Language.CHAT_PREFIX) + "Can't use this. No MySQL database is set-up.");
                    }
                    return true;
                }
                if (args[0].equalsIgnoreCase("check")) {
                    if (args.length <= 1) {
                        sender.sendMessage(String.valueOf(Language.CHAT_PREFIX) + "§3Use §b/mycmd-playerdata §3check §b<§3player_name§b>");
                        return false;
                    }
                    String PLAYER_NAME_OR_UUID = "";
                    if (Main.USE_UUID_FOR_PLAYERDATA) {
                        if (args[1].equalsIgnoreCase("CONSOLE")) {
                            PLAYER_NAME_OR_UUID = "CONSOLE";
                        }
                        else {
                            PLAYER_NAME_OR_UUID = String.valueOf(Bukkit.getOfflinePlayer(args[1]).getUniqueId());
                        }
                    }
                    else {
                        PLAYER_NAME_OR_UUID = args[1];
                    }
                    if (SQLClass.SQL_USE) {
                        final String fPLAYER_NAME_OR_UUID = PLAYER_NAME_OR_UUID;
                        final HashMap<String, String> variables = SQLClass.getAllPlayerDataOfASingleUser(fPLAYER_NAME_OR_UUID);
                        if (variables != null) {
                            sender.sendMessage("§b*-----------* §e" + args[1] + " §6database §b*-----------*");
                            if (!fPLAYER_NAME_OR_UUID.equalsIgnoreCase("CONSOLE")) {
                                sender.sendMessage("§b| §6UUID : §e" + Bukkit.getOfflinePlayer(args[1]).getUniqueId());
                            }
                            for (final String s : variables.keySet()) {
                                if (variables.get(s).contains("<next_one>")) {
                                    sender.sendMessage("§b| §6" + s + " :");
                                    String[] split;
                                    for (int length = (split = variables.get(s).split("<next_one>")).length, i = 0; i < length; ++i) {
                                        final String line = split[i];
                                        sender.sendMessage("§b| §6 - §3" + line);
                                    }
                                }
                                else {
                                    sender.sendMessage("§b| §6" + s + " : §e" + variables.get(s));
                                }
                            }
                        }
                        else {
                            sender.sendMessage(String.valueOf(Language.CHAT_PREFIX) + "§cNo data found with this player name");
                        }
                        return true;
                    }
                    final FileConfiguration PlayerDataConfigurationFile = PlayerDataUtilities.getPlayerDataFilebyPlayer(PLAYER_NAME_OR_UUID, false);
                    if (PlayerDataConfigurationFile == null) {
                        sender.sendMessage(String.valueOf(Language.CHAT_PREFIX) + "§cNo data stored is found with this player name");
                        return false;
                    }
                    sender.sendMessage("§b*-----------* §e" + args[1] + " §6database §b*-----------*");
                    if (!PLAYER_NAME_OR_UUID.equalsIgnoreCase("CONSOLE")) {
                        sender.sendMessage("§b| §6UUID : §e" + Bukkit.getOfflinePlayer(args[1]).getUniqueId());
                    }
                    final String[] PlayerValues = PlayerDataConfigurationFile.getConfigurationSection(PLAYER_NAME_OR_UUID).getKeys(true).toArray(new String[0]);
                    if (PlayerValues != null) {
                        String[] array2;
                        for (int length2 = (array2 = PlayerValues).length, j = 0; j < length2; ++j) {
                            final String s = array2[j];
                            if (!PlayerDataConfigurationFile.isConfigurationSection(String.valueOf(PLAYER_NAME_OR_UUID) + "." + s)) {
                                if (PlayerDataConfigurationFile.isList(String.valueOf(PLAYER_NAME_OR_UUID) + "." + s)) {
                                    final List<String> content = PlayerDataConfigurationFile.getStringList(String.valueOf(PLAYER_NAME_OR_UUID) + "." + s);
                                    sender.sendMessage("§b| §6" + s + " :");
                                    for (final String line2 : content) {
                                        sender.sendMessage("§b| §6 - §3" + line2);
                                    }
                                }
                                else {
                                    sender.sendMessage("§b| §6" + s + " : §e" + PlayerDataConfigurationFile.getString(String.valueOf(PLAYER_NAME_OR_UUID) + "." + s));
                                }
                            }
                        }
                    }
                    else {
                        sender.sendMessage("§b| §c" + Language.PLAYERDATA_ERROR_MESSAGE);
                    }
                    return true;
                }
                else if (args[0].equalsIgnoreCase("list")) {
                    if (args.length < 5) {
                        sender.sendMessage("§b/mycmd-playerdata §3list <§3add§b/§3remove> §b<§3p_name§b> <var> <value>");
                        return false;
                    }
                    if (!args[1].equalsIgnoreCase("add") && !args[1].equalsIgnoreCase("remove")) {
                        return false;
                    }
                    String PLAYER_NAME_OR_UUID = "";
                    if (Main.USE_UUID_FOR_PLAYERDATA) {
                        if (args[2].equalsIgnoreCase("CONSOLE")) {
                            PLAYER_NAME_OR_UUID = "CONSOLE";
                        }
                        else {
                            PLAYER_NAME_OR_UUID = String.valueOf(Bukkit.getOfflinePlayer(args[2]).getUniqueId());
                        }
                    }
                    else {
                        PLAYER_NAME_OR_UUID = args[2];
                    }
                    List<String> content_list = new ArrayList<String>();
                    String content_to_add = args[4];
                    for (int x = 5; x < args.length; ++x) {
                        content_to_add = String.valueOf(content_to_add) + " " + args[x];
                    }
                    if (content_to_add.contains("<next_one>")) {
                        sender.sendMessage(String.valueOf(Language.CHAT_PREFIX) + "§cSomething went wrong");
                        return false;
                    }
                    if (SQLClass.SQL_USE) {
                        if (SQLClass.getPlayerDataSingleContent(PLAYER_NAME_OR_UUID, args[3]) == Language.PLAYERDATA_ERROR_MESSAGE) {
                            content_list.add(content_to_add);
                            final String toarray = String.valueOf(content_to_add) + "<next_one>";
                            SQLClass.setPlayerDataContent(PLAYER_NAME_OR_UUID, args[3], toarray);
                        }
                        else {
                            final String array = SQLClass.getPlayerDataSingleContent(PLAYER_NAME_OR_UUID, args[3]);
                            String[] split2;
                            for (int length3 = (split2 = array.split("<next_one>")).length, k = 0; k < length3; ++k) {
                                final String s2 = split2[k];
                                content_list.add(s2);
                            }
                            if (args[1].equalsIgnoreCase("add")) {
                                content_list.add(content_to_add);
                            }
                            else {
                                if (!args[1].equalsIgnoreCase("remove")) {
                                    sender.sendMessage(String.valueOf(Language.CHAT_PREFIX) + "§cSomething went wrong");
                                    return false;
                                }
                                content_list.remove(content_to_add);
                            }
                            String toarray2 = "";
                            for (final String s3 : content_list) {
                                toarray2 = String.valueOf(toarray2) + s3 + "<next_one>";
                            }
                            SQLClass.setPlayerDataContent(PLAYER_NAME_OR_UUID, args[3], toarray2);
                        }
                    }
                    else {
                        final FileConfiguration PlayerDataConfigurationFile2 = PlayerDataUtilities.getPlayerDataFilebyPlayer(PLAYER_NAME_OR_UUID, true);
                        if (!PlayerDataConfigurationFile2.isSet(String.valueOf(PLAYER_NAME_OR_UUID) + "." + args[3])) {
                            content_list.add(content_to_add);
                            PlayerDataConfigurationFile2.set(String.valueOf(PLAYER_NAME_OR_UUID) + "." + args[3], (Object)content_list);
                        }
                        else {
                            content_list = PlayerDataConfigurationFile2.getStringList(String.valueOf(PLAYER_NAME_OR_UUID) + "." + args[3]);
                            if (args[1].equalsIgnoreCase("add")) {
                                content_list.add(content_to_add);
                                PlayerDataConfigurationFile2.set(String.valueOf(PLAYER_NAME_OR_UUID) + "." + args[3], (Object)content_list);
                            }
                            else {
                                if (!args[1].equalsIgnoreCase("remove")) {
                                    sender.sendMessage(String.valueOf(Language.CHAT_PREFIX) + "§cSomething went wrong");
                                    return false;
                                }
                                content_list.remove(content_to_add);
                                PlayerDataConfigurationFile2.set(String.valueOf(PLAYER_NAME_OR_UUID) + "." + args[3], (Object)content_list);
                            }
                        }
                        try {
                            final File PlayerDataFile = new File(this.plugin.getDataFolder() + "/playerdata/", String.valueOf(PLAYER_NAME_OR_UUID) + ".yml");
                            PlayerDataConfigurationFile2.save(PlayerDataFile);
                        }
                        catch (final IOException ex) {}
                    }
                    if (!silent_output) {
                        sender.sendMessage(String.valueOf(Language.CHAT_PREFIX) + "§eEdit Complete. §6Info : ");
                        sender.sendMessage(String.valueOf(Language.CHAT_PREFIX) + "§b" + PLAYER_NAME_OR_UUID + "§3:");
                        sender.sendMessage(String.valueOf(Language.CHAT_PREFIX) + "  §3" + args[3] + "§9: ");
                        for (final String s4 : content_list) {
                            sender.sendMessage(String.valueOf(Language.CHAT_PREFIX) + "  §3 - §9" + s4);
                        }
                    }
                    return true;
                }
                else if (args[0].equalsIgnoreCase("add") || args[0].equalsIgnoreCase("remove") || args[0].equalsIgnoreCase("multiply") || args[0].equalsIgnoreCase("divide")) {
                    if (args.length > 3) {
                        Double value = 0.0;
                        try {
                            value = Double.valueOf(args[3]);
                        }
                        catch (final NumberFormatException e) {
                            sender.sendMessage(String.valueOf(Language.CHAT_PREFIX) + "The value must be a number.");
                            return false;
                        }
                        String PLAYER_NAME_OR_UUID2 = "";
                        if (Main.USE_UUID_FOR_PLAYERDATA) {
                            if (args[1].equalsIgnoreCase("CONSOLE")) {
                                PLAYER_NAME_OR_UUID2 = "CONSOLE";
                            }
                            else {
                                PLAYER_NAME_OR_UUID2 = String.valueOf(Bukkit.getOfflinePlayer(args[1]).getUniqueId());
                            }
                        }
                        else {
                            PLAYER_NAME_OR_UUID2 = args[1];
                        }
                        if (SQLClass.SQL_USE) {
                            if (SQLClass.getPlayerDataSingleContent(PLAYER_NAME_OR_UUID2, args[2]) == Language.PLAYERDATA_ERROR_MESSAGE) {
                                if (value % 1.0 == 0.0) {
                                    SQLClass.setPlayerDataContent(PLAYER_NAME_OR_UUID2, args[2], String.valueOf(value.longValue()));
                                }
                                else {
                                    value = ScriptSystem.roundDoubleValue(value, ScriptSystem.round_double_digits);
                                    SQLClass.setPlayerDataContent(PLAYER_NAME_OR_UUID2, args[2], String.valueOf(value));
                                }
                            }
                            else {
                                Double oldvalue = 0.0;
                                try {
                                    oldvalue = Double.valueOf(SQLClass.getPlayerDataSingleContent(PLAYER_NAME_OR_UUID2, args[2]));
                                }
                                catch (final NumberFormatException e2) {
                                    sender.sendMessage(String.valueOf(Language.CHAT_PREFIX) + "§cStored data isn't a number.");
                                    return false;
                                }
                                if (args[0].equalsIgnoreCase("add") || args[0].equalsIgnoreCase("multiply") || args[0].equalsIgnoreCase("divide")) {
                                    if (args[0].equalsIgnoreCase("multiply")) {
                                        value *= oldvalue;
                                    }
                                    else if (args[0].equalsIgnoreCase("divide")) {
                                        value = oldvalue / value;
                                    }
                                    else {
                                        value += oldvalue;
                                    }
                                    if (value % 1.0 == 0.0) {
                                        SQLClass.setPlayerDataContent(PLAYER_NAME_OR_UUID2, args[2], String.valueOf(value.longValue()));
                                    }
                                    else {
                                        value = ScriptSystem.roundDoubleValue(value, ScriptSystem.round_double_digits);
                                        SQLClass.setPlayerDataContent(PLAYER_NAME_OR_UUID2, args[2], String.valueOf(value));
                                    }
                                }
                                else {
                                    if (!args[0].equalsIgnoreCase("remove")) {
                                        sender.sendMessage(String.valueOf(Language.CHAT_PREFIX) + "§cSomething went wrong");
                                        return false;
                                    }
                                    if (oldvalue <= 0.0) {
                                        value = 0.0;
                                    }
                                    else {
                                        value = oldvalue - value;
                                        if (value < 0.0) {
                                            value = 0.0;
                                        }
                                    }
                                    if (value % 1.0 == 0.0) {
                                        SQLClass.setPlayerDataContent(PLAYER_NAME_OR_UUID2, args[2], String.valueOf(value.longValue()));
                                    }
                                    else {
                                        value = ScriptSystem.roundDoubleValue(value, ScriptSystem.round_double_digits);
                                        SQLClass.setPlayerDataContent(PLAYER_NAME_OR_UUID2, args[2], String.valueOf(value));
                                    }
                                }
                            }
                        }
                        else {
                            final FileConfiguration PlayerDataConfigurationFile3 = PlayerDataUtilities.getPlayerDataFilebyPlayer(PLAYER_NAME_OR_UUID2, true);
                            if (!PlayerDataConfigurationFile3.isSet(String.valueOf(PLAYER_NAME_OR_UUID2) + "." + args[2])) {
                                if (args[0].equalsIgnoreCase("add")) {
                                    PlayerDataConfigurationFile3.set(String.valueOf(PLAYER_NAME_OR_UUID2) + "." + args[2], (Object)value);
                                }
                                else {
                                    PlayerDataConfigurationFile3.set(String.valueOf(PLAYER_NAME_OR_UUID2) + "." + args[2], (Object)0);
                                }
                            }
                            else {
                                Double oldvalue2 = 0.0;
                                try {
                                    oldvalue2 = PlayerDataConfigurationFile3.getDouble(String.valueOf(PLAYER_NAME_OR_UUID2) + "." + args[2]);
                                }
                                catch (final Exception e3) {
                                    sender.sendMessage(String.valueOf(Language.CHAT_PREFIX) + "§cStored data isn't a number.");
                                    return false;
                                }
                                if (args[0].equalsIgnoreCase("add") || args[0].equalsIgnoreCase("multiply") || args[0].equalsIgnoreCase("divide")) {
                                    if (args[0].equalsIgnoreCase("multiply")) {
                                        value *= oldvalue2;
                                    }
                                    else if (args[0].equalsIgnoreCase("divide")) {
                                        value = oldvalue2 / value;
                                    }
                                    else {
                                        value += oldvalue2;
                                    }
                                    if (value % 1.0 == 0.0) {
                                        PlayerDataConfigurationFile3.set(String.valueOf(PLAYER_NAME_OR_UUID2) + "." + args[2], (Object)value.longValue());
                                    }
                                    else {
                                        value = ScriptSystem.roundDoubleValue(value, ScriptSystem.round_double_digits);
                                        PlayerDataConfigurationFile3.set(String.valueOf(PLAYER_NAME_OR_UUID2) + "." + args[2], (Object)value);
                                    }
                                }
                                else {
                                    if (!args[0].equalsIgnoreCase("remove")) {
                                        sender.sendMessage(String.valueOf(Language.CHAT_PREFIX) + "§cSomething went wrong");
                                        return false;
                                    }
                                    if (oldvalue2 <= 0.0) {
                                        value = 0.0;
                                    }
                                    else {
                                        value = oldvalue2 - value;
                                        if (value < 0.0) {
                                            value = 0.0;
                                        }
                                    }
                                    if (value % 1.0 == 0.0) {
                                        PlayerDataConfigurationFile3.set(String.valueOf(PLAYER_NAME_OR_UUID2) + "." + args[2], (Object)value.longValue());
                                    }
                                    else {
                                        value = ScriptSystem.roundDoubleValue(value, ScriptSystem.round_double_digits);
                                        PlayerDataConfigurationFile3.set(String.valueOf(PLAYER_NAME_OR_UUID2) + "." + args[2], (Object)value);
                                    }
                                }
                            }
                            try {
                                final File PlayerDataFile2 = new File(this.plugin.getDataFolder() + "/playerdata/", String.valueOf(PLAYER_NAME_OR_UUID2) + ".yml");
                                PlayerDataConfigurationFile3.save(PlayerDataFile2);
                            }
                            catch (final IOException ex2) {}
                        }
                        if (!silent_output) {
                            sender.sendMessage(String.valueOf(Language.CHAT_PREFIX) + "§eEdit Complete. §6Info : ");
                            sender.sendMessage(String.valueOf(Language.CHAT_PREFIX) + "§b" + PLAYER_NAME_OR_UUID2 + "§3:");
                            sender.sendMessage(String.valueOf(Language.CHAT_PREFIX) + "  §3" + args[2] + "§9: " + value);
                        }
                        return true;
                    }
                    sender.sendMessage("§dUse this command for add or remove operation (+/-)");
                    sender.sendMessage("| §b/mycmd-playerdata §3add §b<§3player_name§b> <§3var_name§b> <§dn§b>");
                    sender.sendMessage("| §b/mycmd-playerdata §3remove §b<§3player_name§b> <§3var_name> §b<§dn*§b>");
                    sender.sendMessage("| §b/mycmd-playerdata §3multiply§b/§3divide §b<§3player_name§b> <§3var_name> §b<§dn*§b>");
                    sender.sendMessage("§b> §dn* §e must be an number.");
                    return false;
                }
                else if (args[0].equalsIgnoreCase("removevariable")) {
                    if (args.length <= 2) {
                        sender.sendMessage("| §cINFO : You can't restore the variable after this operation");
                        sender.sendMessage("| §b/mycmd-playerdata §3removevariable §b<§3player_name§b> §b<§3variable_name§b>");
                        return false;
                    }
                    String PLAYER_NAME_OR_UUID = "";
                    if (Main.USE_UUID_FOR_PLAYERDATA) {
                        if (args[1].equalsIgnoreCase("CONSOLE")) {
                            PLAYER_NAME_OR_UUID = "CONSOLE";
                        }
                        else {
                            PLAYER_NAME_OR_UUID = String.valueOf(Bukkit.getOfflinePlayer(args[1]).getUniqueId());
                        }
                    }
                    else {
                        PLAYER_NAME_OR_UUID = args[1];
                    }
                    if (SQLClass.SQL_USE) {
                        if (!SQLClass.getPlayerDataSingleContent(PLAYER_NAME_OR_UUID, args[2]).equalsIgnoreCase(Language.PLAYERDATA_ERROR_MESSAGE)) {
                            SQLClass.removePlayerDataContent(PLAYER_NAME_OR_UUID, args[2]);
                            sender.sendMessage(String.valueOf(Language.CHAT_PREFIX) + "§eEdit Complete.");
                            sender.sendMessage(String.valueOf(Language.CHAT_PREFIX) + "§aRemoved the variable : §2" + args[2] + "§a for §2" + args[1]);
                            return true;
                        }
                        sender.sendMessage(String.valueOf(Language.CHAT_PREFIX) + "§cNothing found with this name : §d" + args[2]);
                        return false;
                    }
                    else {
                        final FileConfiguration PlayerDataConfigurationFile = PlayerDataUtilities.getPlayerDataFilebyPlayer(PLAYER_NAME_OR_UUID, false);
                        if (PlayerDataConfigurationFile.isSet(String.valueOf(PLAYER_NAME_OR_UUID) + "." + args[2])) {
                            PlayerDataConfigurationFile.set(String.valueOf(PLAYER_NAME_OR_UUID) + "." + args[2], (Object)null);
                            try {
                                final File PlayerDataFile3 = new File(this.plugin.getDataFolder() + "/playerdata/", String.valueOf(PLAYER_NAME_OR_UUID) + ".yml");
                                PlayerDataConfigurationFile.save(PlayerDataFile3);
                            }
                            catch (final IOException ex3) {}
                            sender.sendMessage(String.valueOf(Language.CHAT_PREFIX) + "§eEdit Complete.");
                            sender.sendMessage(String.valueOf(Language.CHAT_PREFIX) + "§aRemoved the variable : §2" + args[2] + "§a for §2" + args[1]);
                            return true;
                        }
                        sender.sendMessage(String.valueOf(Language.CHAT_PREFIX) + "§cNothing found with this name : §d" + args[2]);
                        return false;
                    }
                }
                else if (args[0].equalsIgnoreCase("set")) {
                    if (args.length <= 3) {
                        sender.sendMessage("| §dSave a new string data or integer/double.");
                        sender.sendMessage("| §dUse §b/mycmd-playerdata §3set §b<§3playername§b> <§3var_name§b> <§3value§b>");
                        return false;
                    }
                    if (!args[1].equalsIgnoreCase("allaccounts")) {
                        String PLAYER_NAME_OR_UUID = "";
                        if (Main.USE_UUID_FOR_PLAYERDATA) {
                            if (args[1].equalsIgnoreCase("CONSOLE")) {
                                PLAYER_NAME_OR_UUID = "CONSOLE";
                            }
                            else {
                                PLAYER_NAME_OR_UUID = String.valueOf(Bukkit.getOfflinePlayer(args[1]).getUniqueId());
                            }
                        }
                        else {
                            PLAYER_NAME_OR_UUID = args[1];
                        }
                        Double value2 = 0.0;
                        String msg = args[3];
                        FileConfiguration PlayerDataConfigurationFile4 = null;
                        if (!SQLClass.SQL_USE) {
                            PlayerDataConfigurationFile4 = PlayerDataUtilities.getPlayerDataFilebyPlayer(PLAYER_NAME_OR_UUID, true);
                        }
                        try {
                            value2 = Double.valueOf(args[3]);
                            if (value2 % 1.0 == 0.0) {
                                if (SQLClass.SQL_USE) {
                                    SQLClass.setPlayerDataContent(PLAYER_NAME_OR_UUID, args[2], String.valueOf(value2.longValue()));
                                }
                                else {
                                    PlayerDataConfigurationFile4.set(String.valueOf(PLAYER_NAME_OR_UUID) + "." + args[2], (Object)value2.longValue());
                                }
                            }
                            else if (SQLClass.SQL_USE) {
                                SQLClass.setPlayerDataContent(PLAYER_NAME_OR_UUID, args[2], String.valueOf(value2));
                            }
                            else {
                                value2 = ScriptSystem.roundDoubleValue(value2, ScriptSystem.round_double_digits);
                                PlayerDataConfigurationFile4.set(String.valueOf(PLAYER_NAME_OR_UUID) + "." + args[2], (Object)value2);
                            }
                        }
                        catch (final NumberFormatException e4) {
                            for (int x2 = 4; x2 < args.length; ++x2) {
                                msg = String.valueOf(msg) + " " + args[x2];
                            }
                            if (SQLClass.SQL_USE) {
                                SQLClass.setPlayerDataContent(PLAYER_NAME_OR_UUID, args[2], msg);
                            }
                            else {
                                PlayerDataConfigurationFile4.set(String.valueOf(PLAYER_NAME_OR_UUID) + "." + args[2], (Object)msg);
                            }
                        }
                        if (!SQLClass.SQL_USE) {
                            try {
                                final File PlayerDataFile4 = new File(this.plugin.getDataFolder() + "/playerdata/", String.valueOf(PLAYER_NAME_OR_UUID) + ".yml");
                                PlayerDataConfigurationFile4.save(PlayerDataFile4);
                            }
                            catch (final IOException ex4) {}
                        }
                        if (!silent_output) {
                            sender.sendMessage(String.valueOf(Language.CHAT_PREFIX) + "§eEdit Complete. §6Info : ");
                            sender.sendMessage(String.valueOf(Language.CHAT_PREFIX) + "§b" + PLAYER_NAME_OR_UUID + " §3:");
                            sender.sendMessage(String.valueOf(Language.CHAT_PREFIX) + "  §3" + args[2] + "§9: " + msg);
                        }
                        return true;
                    }
                    final long time = System.currentTimeMillis();
                    if (SQLClass.SQL_USE) {
                        Double value3 = 0.0;
                        String msg2 = args[3];
                        try {
                            value3 = Double.valueOf(args[3]);
                            if (value3 % 1.0 == 0.0) {
                                SQLClass.setPlayerDataContentToAllAccountAtOnce(String.valueOf(value3.longValue()), args[2]);
                            }
                            else {
                                value3 = ScriptSystem.roundDoubleValue(value3, ScriptSystem.round_double_digits);
                                SQLClass.setPlayerDataContentToAllAccountAtOnce(String.valueOf(value3), args[2]);
                            }
                        }
                        catch (final NumberFormatException e4) {
                            for (int x2 = 4; x2 < args.length; ++x2) {
                                msg2 = String.valueOf(msg2) + " " + args[x2];
                            }
                            SQLClass.setPlayerDataContentToAllAccountAtOnce(msg2, args[2]);
                        }
                        if (!silent_output) {
                            sender.sendMessage(String.valueOf(Language.CHAT_PREFIX) + "§eMultiEdit Complete. §6Info : ");
                            sender.sendMessage(String.valueOf(Language.CHAT_PREFIX) + "§bmultiple accounts edited in §7" + (System.currentTimeMillis() - time) + "ms.");
                            sender.sendMessage(String.valueOf(Language.CHAT_PREFIX) + "  §3" + args[2] + "§9: " + msg2);
                        }
                        return true;
                    }
                    PlayerDataUtilities.loadAllPlayerDataFiles();
                    Double value3 = 0.0;
                    String msg2 = args[3];
                    int count_edited_files = 0;
                    for (final String file_name : PlayerDataUtilities.all_FileConfiguration.keySet()) {
                        final FileConfiguration PlayerDataConfigurationFile5 = PlayerDataUtilities.all_FileConfiguration.get(file_name);
                        final String PLAYER_NAME_OR_UUID3 = file_name.replace(".yml", "");
                        try {
                            value3 = Double.valueOf(args[3]);
                            if (value3 % 1.0 == 0.0) {
                                PlayerDataConfigurationFile5.set(String.valueOf(PLAYER_NAME_OR_UUID3) + "." + args[2], (Object)value3.longValue());
                            }
                            else {
                                value3 = ScriptSystem.roundDoubleValue(value3, ScriptSystem.round_double_digits);
                                PlayerDataConfigurationFile5.set(String.valueOf(PLAYER_NAME_OR_UUID3) + "." + args[2], (Object)value3);
                            }
                        }
                        catch (final NumberFormatException e5) {
                            for (int x3 = 4; x3 < args.length; ++x3) {
                                msg2 = String.valueOf(msg2) + " " + args[x3];
                            }
                            PlayerDataConfigurationFile5.set(String.valueOf(PLAYER_NAME_OR_UUID3) + "." + args[2], (Object)msg2);
                        }
                        try {
                            final File PlayerDataFile5 = new File(this.plugin.getDataFolder() + "/playerdata/", file_name);
                            PlayerDataConfigurationFile5.save(PlayerDataFile5);
                            ++count_edited_files;
                        }
                        catch (final IOException ex5) {}
                    }
                    if (!silent_output) {
                        sender.sendMessage(String.valueOf(Language.CHAT_PREFIX) + "§eMultiEdit Complete. §6Info : ");
                        sender.sendMessage(String.valueOf(Language.CHAT_PREFIX) + "§b" + count_edited_files + " files edited in §7" + (System.currentTimeMillis() - time) + "ms.");
                        sender.sendMessage(String.valueOf(Language.CHAT_PREFIX) + "  §3" + args[2] + "§9: " + msg2);
                    }
                    sender.sendMessage("| §dUse §b/mycmd-playerdata §3set §callaccounts <§3var_name§b> <§3value§b>");
                    return true;
                }
                else if (args[0].equalsIgnoreCase("deleteaccount")) {
                    if (args.length <= 1) {
                        sender.sendMessage("§dDelete §cALL §dinformation for one user.");
                        sender.sendMessage("| §c/mycmd-playerdata deleteaccount <player_name>");
                        sender.sendMessage("| §cWarning : You can't restore the account back after this operation");
                        return false;
                    }
                    String PLAYER_NAME_OR_UUID = "";
                    if (Main.USE_UUID_FOR_PLAYERDATA) {
                        if (args[1].equalsIgnoreCase("CONSOLE")) {
                            PLAYER_NAME_OR_UUID = "CONSOLE";
                        }
                        else {
                            PLAYER_NAME_OR_UUID = String.valueOf(Bukkit.getOfflinePlayer(args[1]).getUniqueId());
                        }
                    }
                    else {
                        PLAYER_NAME_OR_UUID = args[1];
                    }
                    if (SQLClass.SQL_USE) {
                        SQLClass.deleteALLPlayerDataContent(PLAYER_NAME_OR_UUID);
                        sender.sendMessage(String.valueOf(Language.CHAT_PREFIX) + "§cALL DATAS FOR " + PLAYER_NAME_OR_UUID + " REMOVED.");
                        return true;
                    }
                    final FileConfiguration PlayerDataConfigurationFile = PlayerDataUtilities.getPlayerDataFilebyPlayer(PLAYER_NAME_OR_UUID, false);
                    if (PlayerDataConfigurationFile != null) {
                        PlayerDataConfigurationFile.set(PLAYER_NAME_OR_UUID, (Object)null);
                        final File PlayerDataFile3 = new File(this.plugin.getDataFolder() + "/playerdata/", String.valueOf(PLAYER_NAME_OR_UUID) + ".yml");
                        PlayerDataFile3.delete();
                        sender.sendMessage(String.valueOf(Language.CHAT_PREFIX) + "§cALL DATAS FOR " + PLAYER_NAME_OR_UUID + " REMOVED.");
                        return true;
                    }
                    sender.sendMessage(String.valueOf(Language.CHAT_PREFIX) + "§cNo data stored with this name");
                    return false;
                }
                else {
                    if (args[0].equalsIgnoreCase("info")) {
                        sender.sendMessage("| Example : §b/mycmd-playerdata §3set playername credits 50");
                        sender.sendMessage("| --------> §b/mycmd-playerdata §3add playername credits 10");
                        sender.sendMessage("| Or      : §b/mycmd-playerdata §3set playername rank Newbie");
                        sender.sendMessage("| Use the dot '.' in the variable name to create a section in the config file.");
                        return true;
                    }
                    sender.sendMessage("§cSub-command not recognized.");
                }
            }
            else {
                sender.sendMessage(this.plugin.MYCMD_HEAD_TITLE);
                String FForMySQL = " §6(§eFlatFile§6)";
                if (SQLClass.SQL_USE) {
                    FForMySQL = "§6(§bMySQL§6)";
                }
                sender.sendMessage("> §eSave custom datas and personalize your commands" + FForMySQL);
                if (Main.USE_MYCOMMAND_AS_ECONOMY_PLUGIN) {
                    sender.sendMessage("§8[§e!§8] §6MyCommand is being used as Economy Plugin §e/mycmd economy");
                }
                if (Main.RUNNING_ON_SPIGOT && player != null) {
                    RawText.sendRaw(player, "| §3/§bmycmd-playerdata §3check §b<§3player_name§b>;&0[&e*&0]$random_colorClick to suggest;/mycmd-playerdata check ", ReplaceVariables.ReplaceExceptions.ONLY_COLORCODE, true, true);
                    RawText.sendRaw(player, "| §3/§bmycmd-playerdata §3set;&0[&e*&0]$random_colorClick to suggest;/mycmd-playerdata set ", ReplaceVariables.ReplaceExceptions.ONLY_COLORCODE, true, true);
                    RawText.sendRaw(player, "| §3/§bmycmd-playerdata <§3add§b/§3remove§b/§3multiply§b/§3divide>;&0[&e*&0]$random_colorClick to suggest;/mycmd-playerdata add ", ReplaceVariables.ReplaceExceptions.ONLY_COLORCODE, true, true);
                    RawText.sendRaw(player, "| §3/§bmycmd-playerdata §3removevariable;&0[&e*&0]$random_colorClick to suggest;/mycmd-playerdata removevariable ", ReplaceVariables.ReplaceExceptions.ONLY_COLORCODE, true, true);
                    RawText.sendRaw(player, "| §3/§bmycmd-playerdata §3deleteaccount;&0[&e*&0]$random_colorClick to suggest;/mycmd-playerdata deleteaccount ", ReplaceVariables.ReplaceExceptions.ONLY_COLORCODE, true, true);
                }
                else {
                    sender.sendMessage("| §3/§bmycmd-playerdata §3check §b<§3player_name§b>");
                    sender.sendMessage("| §3/§bmycmd-playerdata §3set");
                    sender.sendMessage("| §3/§bmycmd-playerdata <§3add§b/§3remove§b/§3multiply§b/§3divide§b>");
                    sender.sendMessage("| §3/§bmycmd-playerdata §3removevariable");
                    sender.sendMessage("| §3/§bmycmd-playerdata §3deleteaccount");
                }
                sender.sendMessage("| §3/§bmycmd-pl...a §3list <§3add§b/§3remove> §b<§3p_name§b> <var> <value>");
                sender.sendMessage("| §3/§bmycmd-pl...a §3set §callaccounts §dEdit all existent players!");
                sender.sendMessage("| §3/§bmycmd-playerdata §3info");
            }
        }
        return false;
    }
}
