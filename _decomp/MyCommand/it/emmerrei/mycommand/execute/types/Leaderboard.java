// 
// Decompiled by Procyon v0.6.0
// 

package it.emmerrei.mycommand.execute.types;

import org.bukkit.OfflinePlayer;
import java.util.Iterator;
import java.util.List;
import it.emmerrei.mycommand.utilities.PlayerDataUtilities;
import it.emmerrei.mycommand.utilities.ReplaceVariables;
import org.bukkit.Bukkit;
import java.util.UUID;
import it.emmerrei.mycommand.utilities.Language;
import org.bukkit.entity.Player;
import it.emmerrei.mycommand.sql.SQLClass;
import it.emmerrei.mycommand.Main;
import org.bukkit.configuration.file.FileConfiguration;
import java.util.ArrayList;
import java.util.HashMap;
import org.bukkit.command.CommandSender;
import it.emmerrei.mycommand.MyCommand;
import java.util.logging.Logger;

public class Leaderboard
{
    static Logger log;
    
    static {
        Leaderboard.log = Logger.getLogger("Minecraft");
    }
    
    public static void Show_Leaderboard(final MyCommand command, final CommandSender sender) {
        String value_to_look_for = "index";
        String leaderboard_text = "§3$index: §9$username §3- §9$points";
        int leaderboard_size = 10;
        final HashMap<String, Double> Classifica = new HashMap<String, Double>();
        final ArrayList<String> Output = new ArrayList<String>();
        if (Main.instance.commands_Configuration.get(command.getFileName()).isSet(String.valueOf(command.getName()) + ".playerdata_value")) {
            value_to_look_for = Main.instance.commands_Configuration.get(command.getFileName()).getString(String.valueOf(command.getName()) + ".playerdata_value");
        }
        if (Main.instance.commands_Configuration.get(command.getFileName()).isSet(String.valueOf(command.getName()) + ".leaderboard_text")) {
            leaderboard_text = Main.instance.commands_Configuration.get(command.getFileName()).getString(String.valueOf(command.getName()) + ".leaderboard_text");
        }
        if (Main.instance.commands_Configuration.get(command.getFileName()).isSet(String.valueOf(command.getName()) + ".scoreboard_size")) {
            leaderboard_size = Main.instance.commands_Configuration.get(command.getFileName()).getInt(String.valueOf(command.getName()) + ".scoreboard_size");
        }
        if (leaderboard_size > 100) {
            leaderboard_size = 100;
        }
        if (SQLClass.SQL_USE) {
            final List<String> SQLOutput = SQLClass.GetSqlTopPlayerData(leaderboard_size, value_to_look_for);
            Player p = null;
            if (sender instanceof Player) {
                p = (Player)sender;
            }
            int index = 1;
            if (!SQLOutput.isEmpty()) {
                for (final String s : SQLOutput) {
                    if (s.equalsIgnoreCase(Language.PLAYERDATA_ERROR_MESSAGE)) {
                        sender.sendMessage("§cNothing found under this variable name");
                    }
                    else {
                        final String player_name = s.split(":")[0];
                        Double d = 0.0;
                        try {
                            d = Double.valueOf(s.split(":")[2]);
                        }
                        catch (final NumberFormatException ex) {}
                        OfflinePlayer off_p = null;
                        if (Main.USE_UUID_FOR_PLAYERDATA) {
                            off_p = Bukkit.getOfflinePlayer(UUID.fromString(player_name));
                        }
                        else {
                            off_p = Bukkit.getOfflinePlayer(player_name);
                        }
                        String out_line = leaderboard_text.replace("$index", String.valueOf(index));
                        if (off_p.getName() == null) {
                            out_line = out_line.replace("$username", player_name);
                        }
                        else {
                            out_line = out_line.replace("$username", off_p.getName());
                        }
                        out_line = out_line.replace("$points", String.valueOf(d));
                        out_line = ReplaceVariables.Replace(p, out_line, "", ReplaceVariables.ReplaceExceptions.NORMAL_MODE, 0, true);
                        sender.sendMessage(out_line);
                    }
                    ++index;
                }
            }
        }
        else {
            PlayerDataUtilities.loadAllPlayerDataFiles();
            for (final String file_name : PlayerDataUtilities.all_FileConfiguration.keySet()) {
                final FileConfiguration PlayerDataConfigurationFile = PlayerDataUtilities.all_FileConfiguration.get(file_name);
                final String[] FlatFile_Players = PlayerDataConfigurationFile.getConfigurationSection("").getKeys(false).toArray(new String[0]);
                String[] array;
                for (int length = (array = FlatFile_Players).length, k = 0; k < length; ++k) {
                    final String id = array[k];
                    if (!id.equalsIgnoreCase("CONSOLE")) {
                        if (PlayerDataConfigurationFile.isSet(String.valueOf(id) + "." + value_to_look_for)) {
                            OfflinePlayer off_p2 = null;
                            if (Main.USE_UUID_FOR_PLAYERDATA) {
                                off_p2 = Bukkit.getOfflinePlayer(UUID.fromString(id));
                            }
                            else {
                                off_p2 = Bukkit.getOfflinePlayer(id);
                            }
                            Double d2 = 0.0;
                            try {
                                d2 = Double.valueOf(PlayerDataConfigurationFile.getString(String.valueOf(id) + "." + value_to_look_for));
                                if (off_p2.getName() == null) {
                                    boolean done = false;
                                    int i = 1;
                                    while (!done) {
                                        if (!Classifica.containsKey("Unknown_" + i)) {
                                            Classifica.put("Unknown_" + i, d2);
                                            done = true;
                                        }
                                        ++i;
                                    }
                                }
                                else {
                                    Classifica.put(off_p2.getName(), d2);
                                }
                            }
                            catch (final Exception ex2) {}
                        }
                    }
                }
            }
            int j = 1;
            while (!Classifica.isEmpty()) {
                Double highest_value = 0.0;
                String highest_id = "";
                for (final String p_name : Classifica.keySet()) {
                    if (Classifica.get(p_name) >= highest_value) {
                        highest_value = Classifica.get(p_name);
                        highest_id = p_name;
                    }
                }
                String out_line2 = leaderboard_text.replace("$index", String.valueOf(j));
                out_line2 = out_line2.replace("$username", highest_id);
                out_line2 = out_line2.replace("$points", String.valueOf(highest_value));
                Output.add(out_line2);
                Classifica.remove(highest_id);
                if (++j > leaderboard_size) {
                    break;
                }
            }
        }
        Player p2 = null;
        if (sender instanceof Player) {
            p2 = (Player)sender;
        }
        for (String line : Output) {
            line = ReplaceVariables.Replace(p2, line, "", ReplaceVariables.ReplaceExceptions.NORMAL_MODE, 0, true);
            sender.sendMessage(line);
        }
    }
}
