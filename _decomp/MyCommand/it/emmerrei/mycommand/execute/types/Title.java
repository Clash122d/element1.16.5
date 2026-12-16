// 
// Decompiled by Procyon v0.6.0
// 

package it.emmerrei.mycommand.execute.types;

import org.bukkit.plugin.Plugin;
import java.util.Iterator;
import org.bukkit.Bukkit;
import it.emmerrei.mycommand.Main;
import org.bukkit.configuration.file.FileConfiguration;
import it.emmerrei.mycommand.utilities.ReplaceVariables;
import it.emmerrei.mycommand.MyCommand;
import org.bukkit.entity.Player;
import java.util.HashMap;
import java.util.logging.Logger;

public class Title
{
    static Logger log;
    static HashMap<String, Integer> tasks_id_titleEffects;
    static HashMap<String, HashMap<String, Integer>> effect1_position;
    
    static {
        Title.log = Logger.getLogger("Minecraft");
        Title.tasks_id_titleEffects = new HashMap<String, Integer>();
        Title.effect1_position = new HashMap<String, HashMap<String, Integer>>();
    }
    
    public static void sendTitle(final Player player, final MyCommand command, final String HowToSend) {
        String line1 = "";
        String line2 = "";
        if (command.getText().size() > 1) {
            line1 = command.getText().get(0);
            line2 = command.getText().get(1);
        }
        else if (command.getText().size() > 0) {
            line1 = command.getText().get(0);
        }
        line1 = ReplaceVariables.Replace(player, line1, "", ReplaceVariables.ReplaceExceptions.NORMAL_MODE, 0, true);
        line2 = ReplaceVariables.Replace(player, line2, "", ReplaceVariables.ReplaceExceptions.NORMAL_MODE, 0, true);
        int fade_in = 1;
        int stay = 5;
        int fade_out = 1;
        int effect_type = 0;
        if (Main.instance.commands_Configuration.get(command.getFileName()).isSet(String.valueOf(command.getName()) + ".title.fadein")) {
            fade_in = Main.instance.commands_Configuration.get(command.getFileName()).getInt(String.valueOf(command.getName()) + ".title.fadein");
        }
        if (Main.instance.commands_Configuration.get(command.getFileName()).isSet(String.valueOf(command.getName()) + ".title.fadeout")) {
            fade_out = Main.instance.commands_Configuration.get(command.getFileName()).getInt(String.valueOf(command.getName()) + ".title.fadeout");
        }
        if (Main.instance.commands_Configuration.get(command.getFileName()).isSet(String.valueOf(command.getName()) + ".title.stay")) {
            stay = Main.instance.commands_Configuration.get(command.getFileName()).getInt(String.valueOf(command.getName()) + ".title.stay");
        }
        if (Main.instance.commands_Configuration.get(command.getFileName()).isSet(String.valueOf(command.getName()) + ".title.effect_type")) {
            effect_type = Main.instance.commands_Configuration.get(command.getFileName()).getInt(String.valueOf(command.getName()) + ".title.effect_type");
        }
        if (HowToSend.equalsIgnoreCase("broadcast")) {
            if (effect_type == 1) {
                UpdateEffect1(player.getName(), String.valueOf(line1) + "<subtitle>" + line2, "BROADCAST");
            }
            else {
                for (final Player OnlinePlayers : Bukkit.getServer().getOnlinePlayers()) {
                    OnlinePlayers.sendTitle(line1, line2, fade_in * 20, stay * 20, fade_out * 20);
                }
            }
        }
        else if (effect_type == 1) {
            UpdateEffect1(player.getName(), String.valueOf(line1) + "<subtitle>" + line2, "SIGLE");
        }
        else {
            player.sendTitle(line1, line2, fade_in * 20, stay * 20, fade_out * 20);
        }
    }
    
    public static void UpdateEffect1(final String player_name, final String Title, final String Mode) {
        if (Title.tasks_id_titleEffects.containsKey(player_name)) {
            final int task_id = Title.tasks_id_titleEffects.get(player_name);
            if (task_id != 0) {
                Main.instance.getServer().getScheduler().cancelTask(task_id);
            }
            Title.tasks_id_titleEffects.remove(player_name);
        }
        if (Title.effect1_position.containsKey(player_name)) {
            Title.effect1_position.remove(player_name);
        }
        Title.tasks_id_titleEffects.put(player_name, Main.instance.getServer().getScheduler().scheduleSyncRepeatingTask((Plugin)Main.instance, (Runnable)new Runnable() {
            @Override
            public void run() {
                final Player player = Bukkit.getPlayer(player_name);
                if (player == null) {
                    Main.instance.getServer().getScheduler().cancelTask((int)Title.tasks_id_titleEffects.get(player_name));
                }
                else {
                    int effect_current_position = 0;
                    if (Title.effect1_position.containsKey(player_name)) {
                        if (Title.effect1_position.get(player_name).containsKey(Title)) {
                            effect_current_position = (int)Title.effect1_position.get(player_name).get(Title);
                        }
                    }
                    else {
                        Title.effect1_position.put(player_name, new HashMap<String, Integer>());
                    }
                    String Title_to_send = Title.split("<subtitle>")[0];
                    String Subtitle_to_send = Title.split("<subtitle>")[1];
                    if (effect_current_position < Title_to_send.length()) {
                        Title_to_send = Title_to_send.substring(0, effect_current_position);
                        Title_to_send.replaceAll("§", "");
                        if (Title_to_send.length() == 1 && Title_to_send.contains("§")) {
                            Title_to_send = Title_to_send.replaceAll("§", "");
                        }
                        if (Title_to_send.endsWith("§")) {
                            Title_to_send = Title_to_send.substring(0, Title_to_send.length() - 1);
                        }
                    }
                    if (effect_current_position < Subtitle_to_send.length()) {
                        Subtitle_to_send = Subtitle_to_send.substring(0, effect_current_position);
                        if (Subtitle_to_send.length() == 1 && Subtitle_to_send.contains("§")) {
                            Subtitle_to_send = Subtitle_to_send.replaceAll("§", "");
                        }
                        if (Subtitle_to_send.endsWith("§")) {
                            Subtitle_to_send = Subtitle_to_send.substring(0, Subtitle_to_send.length() - 1);
                        }
                    }
                    ++effect_current_position;
                    Title.effect1_position.get(player_name).put(Title, effect_current_position);
                    if (Mode.equalsIgnoreCase("BROADCAST")) {
                        for (final Player OnlinePlayer : Bukkit.getServer().getOnlinePlayers()) {
                            OnlinePlayer.sendTitle(Title_to_send, Subtitle_to_send, 0, 10, 0);
                        }
                    }
                    else {
                        player.sendTitle(Title_to_send, Subtitle_to_send, 0, 10, 0);
                    }
                    if (effect_current_position + 1 > Title.length()) {
                        Main.instance.getServer().getScheduler().cancelTask((int)Title.tasks_id_titleEffects.get(player_name));
                    }
                }
            }
        }, 0L, 5L));
    }
}
