// 
// Decompiled by Procyon v0.6.0
// 

package it.emmerrei.mycommand.listener;

import org.bukkit.configuration.file.FileConfiguration;
import it.emmerrei.mycommand.execute.CheckCooldown;
import java.util.HashMap;
import it.emmerrei.mycommand.execute.types.WarmupsAndCooldowns;
import it.emmerrei.mycommand.utilities.ReplaceVariables;
import org.bukkit.Bukkit;
import it.emmerrei.mycommand.utilities.Language;
import it.emmerrei.mycommand.utilities.PlayerDataUtilities;
import it.emmerrei.mycommand.sql.SQLClass;
import org.bukkit.OfflinePlayer;
import it.emmerrei.mycommand.Main;
import me.clip.placeholderapi.expansion.PlaceholderExpansion;

public class PlaceHolderAPI extends PlaceholderExpansion
{
    static Main plugin;
    
    public boolean persist() {
        return true;
    }
    
    public boolean canRegister() {
        return true;
    }
    
    public String getAuthor() {
        return "emmerrei";
    }
    
    public String getIdentifier() {
        return "mycommand";
    }
    
    public String getPlugin() {
        return null;
    }
    
    public String getVersion() {
        return "1.0.0";
    }
    
    public String onRequest(final OfflinePlayer player, String identifier) {
        if (identifier.startsWith("playerdata_")) {
            String parameter = "";
            if (identifier.split("_").length > 1) {
                parameter = identifier.replace(String.valueOf(identifier.split("_")[0]) + "_", "");
                String PLAYER_NAME_OR_UUID = "";
                if (Main.USE_UUID_FOR_PLAYERDATA) {
                    PLAYER_NAME_OR_UUID = String.valueOf(player.getUniqueId());
                }
                else {
                    PLAYER_NAME_OR_UUID = player.getName();
                }
                if (SQLClass.SQL_USE) {
                    identifier = SQLClass.getPlayerDataSingleContent(PLAYER_NAME_OR_UUID, parameter);
                }
                else {
                    final FileConfiguration PlayerDataConfigurationFile = PlayerDataUtilities.getPlayerDataFilebyPlayer(PLAYER_NAME_OR_UUID, false);
                    if (PlayerDataConfigurationFile != null) {
                        if (PlayerDataConfigurationFile.isSet(String.valueOf(PLAYER_NAME_OR_UUID) + "." + parameter)) {
                            identifier = PlayerDataConfigurationFile.getString(String.valueOf(PLAYER_NAME_OR_UUID) + "." + parameter);
                        }
                        else {
                            identifier = Language.PLAYERDATA_ERROR_MESSAGE;
                        }
                    }
                    else {
                        identifier = Language.PLAYERDATA_ERROR_MESSAGE;
                    }
                }
            }
            else {
                identifier = Language.PLAYERDATA_ERROR_MESSAGE;
            }
            return identifier;
        }
        if (identifier.startsWith("playerdatafor_")) {
            String parameter = "";
            String target_player_name = "";
            if (identifier.split("_").length > 2) {
                if (identifier.contains("[") && identifier.contains("]")) {
                    target_player_name = identifier.substring(identifier.indexOf("[") + 1);
                    target_player_name = target_player_name.substring(0, target_player_name.indexOf("]"));
                    parameter = identifier.replace(String.valueOf(identifier.split("_")[0]) + "_[" + target_player_name + "]_", "");
                }
                else {
                    target_player_name = identifier.split("_")[1];
                    parameter = identifier.replace(String.valueOf(identifier.split("_")[0]) + "_" + identifier.split("_")[1] + "_", "");
                }
                String PLAYER_NAME_OR_UUID2 = "";
                if (Main.USE_UUID_FOR_PLAYERDATA) {
                    PLAYER_NAME_OR_UUID2 = String.valueOf(Bukkit.getOfflinePlayer(target_player_name).getUniqueId());
                }
                else {
                    PLAYER_NAME_OR_UUID2 = String.valueOf(Bukkit.getOfflinePlayer(target_player_name).getName());
                }
                if (SQLClass.SQL_USE) {
                    identifier = SQLClass.getPlayerDataSingleContent(PLAYER_NAME_OR_UUID2, parameter);
                }
                else {
                    final FileConfiguration PlayerDataConfigurationFile2 = PlayerDataUtilities.getPlayerDataFilebyPlayer(PLAYER_NAME_OR_UUID2, false);
                    if (PlayerDataConfigurationFile2 != null) {
                        if (PlayerDataConfigurationFile2.isSet(String.valueOf(PLAYER_NAME_OR_UUID2) + "." + parameter)) {
                            identifier = PlayerDataConfigurationFile2.getString(String.valueOf(PLAYER_NAME_OR_UUID2) + "." + parameter);
                        }
                        else {
                            identifier = Language.PLAYERDATA_ERROR_MESSAGE;
                        }
                    }
                    else {
                        identifier = Language.PLAYERDATA_ERROR_MESSAGE;
                    }
                }
            }
            else {
                identifier = Language.PLAYERDATA_ERROR_MESSAGE;
            }
            return identifier;
        }
        if (identifier.startsWith("variables_")) {
            String parameter = "";
            if (identifier.split("_").length > 1) {
                parameter = identifier.replace(String.valueOf(identifier.split("_")[0]) + "_", "");
                identifier = ReplaceVariables.ReplaceCustomVariables(parameter);
            }
            else {
                identifier = Language.PLAYERDATA_ERROR_MESSAGE;
            }
            return identifier;
        }
        if (!identifier.startsWith("cooldown_")) {
            return null;
        }
        String parameter = "";
        if (identifier.split("_").length <= 1) {
            return "0";
        }
        parameter = identifier.replace(String.valueOf(identifier.split("_")[0]) + "_", "");
        if (WarmupsAndCooldowns.CoolDownPlayerlist.containsKey(player.getName()) && WarmupsAndCooldowns.CoolDownPlayerlist.get(player.getName()).containsKey(parameter)) {
            final Long ticks_remaining = (Long)WarmupsAndCooldowns.CoolDownPlayerlist.get(player.getName()).get(parameter);
            return String.valueOf(ticks_remaining / 20L);
        }
        if (CheckCooldown.Players_in_cooldown.containsKey(player.getName()) && CheckCooldown.Players_in_cooldown.get(player.getName()).containsKey(parameter)) {
            final int cooldown_sec = (int)CheckCooldown.Players_in_cooldown.get(player.getName()).get(parameter);
            return String.valueOf(cooldown_sec);
        }
        return "0";
    }
}
