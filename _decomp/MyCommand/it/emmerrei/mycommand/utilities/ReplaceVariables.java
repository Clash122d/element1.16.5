// 
// Decompiled by Procyon v0.6.0
// 

package it.emmerrei.mycommand.utilities;

import java.util.Random;
import org.bukkit.ChatColor;
import org.bukkit.configuration.file.FileConfiguration;
import it.emmerrei.mycommand.sql.SQLClass;
import org.bukkit.inventory.ItemStack;
import java.util.Iterator;
import org.bukkit.block.Block;
import java.util.HashMap;
import it.emmerrei.mycommand.listener.PluginMessageEvent;
import it.emmerrei.mycommand.execute.types.BungeeCord;
import org.bukkit.OfflinePlayer;
import it.emmerrei.mycommand.execute.CheckWGRegion;
import org.bukkit.scoreboard.Team;
import org.bukkit.Material;
import java.text.DecimalFormat;
import org.bukkit.Location;
import java.util.Set;
import org.bukkit.Bukkit;
import it.emmerrei.mycommand.listener.ConsoleListener;
import me.clip.placeholderapi.PlaceholderAPI;
import org.bukkit.entity.Player;
import it.emmerrei.mycommand.Main;
import java.util.ArrayList;
import java.util.logging.Logger;

public class ReplaceVariables
{
    static Logger log;
    public static boolean REPLACE_ARGS_WITH_NOTHING_IF_EMPTY;
    
    static {
        ReplaceVariables.log = Logger.getLogger("Minecraft");
        ReplaceVariables.REPLACE_ARGS_WITH_NOTHING_IF_EMPTY = true;
    }
    
    public static String ReplaceArgs(String toReplace, final String CommandTypedinChat, final int lunghezza_comando) {
        if (CommandTypedinChat != null) {
            final ArrayList<String> AllArgumentsTyped = new ArrayList<String>();
            int index1 = 0;
            String[] split;
            for (int length = (split = CommandTypedinChat.split(" ")).length, j = 0; j < length; ++j) {
                final String s = split[j];
                if (lunghezza_comando > 0 && lunghezza_comando > index1) {
                    ++index1;
                }
                else {
                    AllArgumentsTyped.add(s);
                }
            }
            for (int i = Main.MAX_ARGUMENTS; i > 0; --i) {
                if (toReplace.contains("$arg" + i)) {
                    if (AllArgumentsTyped.size() > i) {
                        toReplace = toReplace.replace("$arg" + i, AllArgumentsTyped.get(i));
                    }
                    else if (ReplaceVariables.REPLACE_ARGS_WITH_NOTHING_IF_EMPTY) {
                        toReplace = toReplace.replace("$arg" + i, "");
                    }
                }
            }
            if (toReplace.contains("$multiargs") && CommandTypedinChat.split(" ").length > 1 + lunghezza_comando) {
                final String cmd = CommandTypedinChat.split(" ")[0];
                String cmdp = CommandTypedinChat.replaceFirst(cmd, "");
                cmdp = cmdp.replaceFirst(" ", "");
                toReplace = toReplace.replace("$multiargs", cmdp);
            }
        }
        return toReplace;
    }
    
    public static String Replace(Player player, String s, final String CommandTypedinChat, final ReplaceExceptions Exceptions, final int lunghezza_comando, final boolean replace_hex) {
        if (s.startsWith("$NoReplace")) {
            s = s.replace("$NoReplace", "");
            return s;
        }
        if (Exceptions.equals(ReplaceExceptions.NO_REPLACE)) {
            return s;
        }
        if (Exceptions.equals(ReplaceExceptions.ONLY_PLACEHOLDER_API)) {
            if (Main.USE_PLACE_HOLDER_API) {
                s = PlaceholderAPI.setPlaceholders(player, s);
            }
            return s;
        }
        if (Exceptions.equals(ReplaceExceptions.ONLY_COLORCODE)) {
            s = ReplaceColors(s, replace_hex);
            return s;
        }
        if (player == null) {
            s = ConsoleListener.ReplaceVariablesForConsole(s, CommandTypedinChat, lunghezza_comando, Exceptions);
            return s;
        }
        try {
            s = ReplaceArgs(s, CommandTypedinChat, lunghezza_comando);
            if (Exceptions.equals(ReplaceExceptions.ONLY_ARGUMENTS)) {
                if (s.contains("$player")) {
                    s = s.replace("$player", player.getName());
                }
                return s;
            }
            if (s.startsWith("$GetPlayerByName")) {
                String NewPlayerName = player.getName();
                try {
                    if (s.split("%").length > 1) {
                        NewPlayerName = s.split("%")[1];
                        s = s.replace("$GetPlayerByName%" + NewPlayerName + "%", "");
                        if (Bukkit.getOnlinePlayers().contains(Bukkit.getPlayer(NewPlayerName))) {
                            player = Bukkit.getPlayer(NewPlayerName);
                        }
                        else {
                            player.sendMessage(String.valueOf(Language.CHAT_PREFIX) + "§bThe player : §7" + NewPlayerName + " §bis offline. The following values are going to get replaced as : §7" + player.getName());
                        }
                    }
                }
                catch (final NumberFormatException e) {
                    ReplaceVariables.log.info("[Mycmd] An error occurred on $GetPlayerByName");
                }
            }
            if (!Exceptions.equals(ReplaceExceptions.NO_CUSTOM_VARIABLES)) {
                s = ReplaceCustomVariables(s);
            }
            if (s.contains("$player")) {
                s = s.replace("$player", player.getName());
            }
            if (s.contains("$nearestplayer")) {
                s = s.replace("$nearestplayer", Misc.getNearbyPlayer(player));
            }
            if (s.contains("$space")) {
                s = s.replace("$space", " ");
            }
            if (s.contains("$loc")) {
                s = s.replace("$locX", String.valueOf(player.getLocation().getBlockX()));
                s = s.replace("$locY", String.valueOf(player.getLocation().getBlockY()));
                s = s.replace("$locZ", String.valueOf(player.getLocation().getBlockZ()));
                if (s.contains("$loc_highestY")) {
                    s = s.replace("$loc_highestY", String.valueOf(player.getWorld().getHighestBlockYAt(player.getLocation())));
                }
                if (s.contains("$loc_yaw")) {
                    s = s.replace("$loc_yaw", String.valueOf(player.getLocation().getYaw()));
                }
                if (s.contains("$loc_pitch")) {
                    s = s.replace("$loc_pitch", String.valueOf(player.getLocation().getPitch()));
                }
                if (s.contains("$loc_direction")) {
                    s = s.replace("$loc_direction", returnDirection(player.getLocation().getYaw()));
                }
                if (s.contains("$location")) {
                    s = s.replace("$location", String.valueOf(player.getLocation().getWorld().getName()) + ":" + player.getLocation().getBlockX() + ":" + player.getLocation().getBlockY() + ":" + player.getLocation().getBlockZ());
                }
            }
            if (s.contains("$target_")) {
                final Block block = player.getTargetBlock((Set)null, 300);
                if (s.contains("$target_X")) {
                    s = s.replace("$target_X", String.valueOf(block.getLocation().getBlockX()));
                }
                if (s.contains("$target_Y")) {
                    s = s.replace("$target_Y", String.valueOf(block.getLocation().getBlockY()));
                }
                if (s.contains("$target_Z")) {
                    s = s.replace("$target_Z", String.valueOf(block.getLocation().getBlockZ()));
                }
            }
            if (s.contains("$distanceto")) {
                while (s.contains("$distanceto")) {
                    try {
                        if (s.split("%").length <= 1) {
                            break;
                        }
                        final String line = s.split("%")[1];
                        int x = 0;
                        int y = 0;
                        int z = 0;
                        if (line.split(",").length > 2) {
                            x = Integer.valueOf(line.split(",")[0]);
                            y = Integer.valueOf(line.split(",")[1]);
                            z = Integer.valueOf(line.split(",")[2]);
                        }
                        final Location target_loc = new Location(player.getLocation().getWorld(), (double)x, (double)y, (double)z);
                        final Double distance = player.getLocation().distance(target_loc);
                        final DecimalFormat df = new DecimalFormat("#.#");
                        s = s.replace("$distanceto%" + line + "%", String.valueOf(df.format(distance)));
                        if (!s.contains("$distanceto%" + line)) {
                            continue;
                        }
                        s = s.replace("$distanceto%" + line, String.valueOf(df.format(distance)));
                    }
                    catch (final NumberFormatException e2) {
                        ReplaceVariables.log.info("[Mycmd] An error occurred trying to get the numbers for $distanceto%x,y,z%");
                        break;
                    }
                }
            }
            if (s.contains("$uuid")) {
                s = s.replace("$uuid", String.valueOf(player.getUniqueId()));
            }
            if (s.contains("$getbedlocation")) {
                if (player.getBedSpawnLocation() != null) {
                    final int y2 = player.getBedSpawnLocation().getBlockY() + 1;
                    s = s.replace("$getbedlocation", String.valueOf(player.getBedSpawnLocation().getWorld().getName()) + ":" + player.getBedSpawnLocation().getBlockX() + ":" + y2 + ":" + player.getBedSpawnLocation().getBlockZ());
                }
                else {
                    s = s.replace("$getbedlocation", "not found");
                }
            }
            if (s.contains("$getdisplayname")) {
                s = s.replace("$getdisplayname", player.getDisplayName());
            }
            if (s.contains("$getcustomname")) {
                s = s.replace("$getcustomname", player.getCustomName());
            }
            if (s.contains("$getplayerlistname")) {
                s = s.replace("$getplayerlistname", player.getPlayerListName());
            }
            if (s.contains("$canpickupitems")) {
                s = s.replace("$canpickupitems", String.valueOf(player.getCanPickupItems()));
            }
            if (s.contains("$getmaxhealth")) {
                s = s.replace("$getmaxhealth", String.valueOf(player.getMaxHealth()));
            }
            if (s.contains("$getallowflight")) {
                s = s.replace("$getallowflight", String.valueOf(player.getAllowFlight()));
            }
            if (s.contains("$gettotalexperience")) {
                s = s.replace("$gettotalexperience", String.valueOf(player.getTotalExperience()));
            }
            if (s.contains("$getexpcooldown")) {
                s = s.replace("$getexpcooldown", String.valueOf(player.getExpCooldown()));
            }
            if (s.contains("$getexptolevel")) {
                s = s.replace("$getexptolevel", String.valueOf(player.getExpToLevel()));
            }
            if (s.contains("$getaddress")) {
                s = s.replace("$getaddress", String.valueOf(player.getAddress()));
            }
            if (s.contains("$get_ip")) {
                s = s.replace("$get_ip", String.valueOf(player.getAddress().getHostName()));
            }
            if (s.contains("$world_time")) {
                s = s.replace("$world_time", String.valueOf(player.getWorld().getTime()));
            }
            if (s.contains("$world")) {
                s = s.replace("$world", player.getWorld().getName());
            }
            if (s.contains("$biome")) {
                s = s.replace("$biome", String.valueOf(player.getWorld().getBiome(player.getLocation().getBlockX(), player.getLocation().getBlockZ())));
            }
            if (s.contains("$food")) {
                s = s.replace("$food", String.valueOf(player.getPlayer().getFoodLevel()));
            }
            if (s.contains("$exp")) {
                s = s.replace("$exp", String.valueOf(player.getPlayer().getTotalExperience()));
            }
            if (s.contains("$gamemode")) {
                s = s.replace("$gamemode", player.getPlayer().getGameMode().name());
            }
            if (s.contains("$level")) {
                s = s.replace("$level", String.valueOf(player.getPlayer().getLevel()));
            }
            if (Main.FIX_FOR_VERY_OLDS_VERSION) {
                if (s.contains("$iteminhand")) {
                    s = s.replace("$iteminhand", player.getPlayer().getItemInHand().getData().getItemType().name());
                }
                if (s.contains("$amount_iteminhand")) {
                    try {
                        s = s.replace("$amount_iteminhand", String.valueOf(player.getItemInHand().getAmount()));
                    }
                    catch (final Exception ex) {}
                }
                if (s.contains("$name_iteminhand")) {
                    String name = "No custom name";
                    if (player.getPlayer().getInventory().getItemInHand().getType() != Material.AIR && player.getPlayer().getInventory().getItemInHand().getItemMeta().hasDisplayName()) {
                        name = player.getPlayer().getInventory().getItemInHand().getItemMeta().getDisplayName();
                    }
                    s = s.replace("$name_iteminhand", name);
                }
            }
            else {
                if (s.contains("$iteminhand")) {
                    s = s.replace("$iteminhand", player.getPlayer().getInventory().getItemInMainHand().getType().name());
                }
                if (s.contains("$amount_iteminhand")) {
                    try {
                        s = s.replace("$amount_iteminhand", String.valueOf(player.getPlayer().getInventory().getItemInMainHand().getAmount()));
                    }
                    catch (final Exception ex2) {}
                }
                if (s.contains("$name_iteminhand")) {
                    String name = "No custom name";
                    if (player.getPlayer().getInventory().getItemInMainHand().getType() != Material.AIR && player.getPlayer().getInventory().getItemInMainHand().getItemMeta().hasDisplayName()) {
                        name = player.getPlayer().getInventory().getItemInMainHand().getItemMeta().getDisplayName();
                    }
                    s = s.replace("$name_iteminhand", name);
                }
                if (s.contains("$iteminoffhand")) {
                    s = s.replace("$iteminoffhand", player.getPlayer().getInventory().getItemInOffHand().getData().getItemType().name());
                }
                if (s.contains("$itemiddata")) {
                    s = s.replace("$itemiddata", String.valueOf(player.getPlayer().getInventory().getItemInMainHand().getData().getData()));
                }
                if (s.contains("$itemcustommodeldata")) {
                    if (player.getPlayer().getInventory().getItemInMainHand().hasItemMeta()) {
                        if (player.getPlayer().getInventory().getItemInMainHand().getItemMeta().hasCustomModelData()) {
                            s = s.replace("$itemcustommodeldata", String.valueOf(player.getPlayer().getInventory().getItemInMainHand().getItemMeta().getCustomModelData()));
                        }
                        else {
                            s = s.replace("$itemcustommodeldata", "NoData");
                        }
                    }
                    else {
                        s = s.replace("$itemcustommodeldata", "NoData");
                    }
                }
            }
            if (s.contains("$targetblockname")) {
                final Block block = player.getTargetBlock((Set)null, 300);
                s = s.replace("$targetblockname", block.getType().name());
            }
            if (s.contains("$teams")) {
                String teams = "";
                for (final Team t : Bukkit.getServer().getScoreboardManager().getMainScoreboard().getTeams()) {
                    if (t.getEntries().contains(player.getName())) {
                        teams = String.valueOf(teams) + t.getName() + ", ";
                    }
                }
                s = s.replace("$teams", teams);
            }
            if (s.contains("$tags")) {
                String tags = "";
                for (final String tag : player.getScoreboardTags()) {
                    tags = String.valueOf(tags) + tag + ", ";
                }
                s = s.replace("$tags", tags);
            }
            if (s.contains("$killer") && player.getKiller() instanceof Player) {
                s = s.replace("$killer", player.getKiller().getName());
            }
            if (s.contains("$wgregionname") && CheckWGRegion.getWorldGuard() != null) {
                s = s.replace("$wgregionname", CheckWGRegion.GetRegionName(player));
            }
            if (s.contains("$wgisowner") && CheckWGRegion.getWorldGuard() != null) {
                s = s.replace("$wgisowner", String.valueOf(CheckWGRegion.isOwner(player)));
            }
            if (s.contains("$wgismember") && CheckWGRegion.getWorldGuard() != null) {
                s = s.replace("$wgismember", String.valueOf(CheckWGRegion.isMember(player)));
            }
            if (s.contains("$mycmdregionname")) {
                s = s.replace("$mycmdregionname", CustomRegion.findRegionName(player));
            }
            if (s.contains("$health")) {
                try {
                    s = s.replace("$health", String.valueOf(player.getPlayer().getHealth()));
                }
                catch (final Exception ex3) {}
            }
            if (s.contains("$lastdamage")) {
                try {
                    s = s.replace("$lastdamage", String.valueOf(player.getLastDamage()));
                }
                catch (final Exception ex4) {}
            }
            if (s.contains("$iditeminhand")) {
                try {
                    s = s.replace("$iditeminhand", "0");
                }
                catch (final Exception ex5) {}
            }
            if (s.contains("$hasemptyinventory")) {
                ItemStack[] contents;
                for (int length = (contents = player.getInventory().getContents()).length, j = 0; j < length; ++j) {
                    final ItemStack item = contents[j];
                    if (item != null) {
                        s = s.replace("$hasemptyinventory", "false");
                        break;
                    }
                }
                s = s.replace("$hasemptyinventory", "true");
            }
            if (s.contains("$inventorysize")) {
                try {
                    int size = 0;
                    ItemStack[] contents2;
                    for (int length2 = (contents2 = player.getInventory().getContents()).length, k = 0; k < length2; ++k) {
                        final ItemStack item2 = contents2[k];
                        if (item2 != null) {
                            ++size;
                        }
                    }
                    s = s.replace("$inventorysize", String.valueOf(size));
                }
                catch (final Exception ex6) {}
            }
            if (!Exceptions.equals(ReplaceExceptions.NO_COLORCODE)) {
                s = ReplaceColors(s, replace_hex);
            }
            s = ReplaceinCommon(s);
            if (Main.USE_VAULT) {
                if (s.contains("$money")) {
                    s = s.replace("$money", String.valueOf(Main.instance.economy.getBalance((OfflinePlayer)player)));
                }
                if (s.contains("$balance")) {
                    s = s.replace("$balance", String.valueOf(Main.instance.economy.getBalance((OfflinePlayer)player)));
                }
                if (s.contains("$chatprefix")) {
                    s = s.replace("$chatprefix", Main.chat.getPlayerPrefix(player));
                }
                if (s.contains("$chatsuffix")) {
                    s = s.replace("$chatsuffix", Main.chat.getPlayerSuffix(player));
                }
                if (s.contains("$primarygroup")) {
                    s = s.replace("$primarygroup", Main.chat.getPrimaryGroup(player));
                }
            }
            if (Main.PLUGIN_MESSAGE_LISTENER) {
                if (s.contains("$BCPlayerCount")) {
                    try {
                        if (s.split("%").length > 1) {
                            final String servername = s.split("%")[1];
                            BungeeCord.MessagingChannel(player, "PlayerCount", servername);
                            if (PluginMessageEvent.LatestPlayerCount.containsKey(servername)) {
                                s = s.replace("$BCPlayerCount%" + servername + "%", String.valueOf(PluginMessageEvent.LatestPlayerCount.get(servername)));
                            }
                            else {
                                s = s.replace("$BCPlayerCount%" + servername + "%", "0");
                            }
                        }
                    }
                    catch (final NumberFormatException e2) {
                        ReplaceVariables.log.info("[Mycmd] An error occurred on replacing $BCPlayerCount%..%");
                    }
                }
                if (s.contains("$BCPlayerList")) {
                    try {
                        if (s.split("%").length > 1) {
                            final String servername = s.split("%")[1];
                            BungeeCord.MessagingChannel(player, "PlayerList", servername);
                            if (PluginMessageEvent.LatestPlayerCount.containsKey(servername)) {
                                String list = "";
                                String[] array;
                                for (int length3 = (array = PluginMessageEvent.LatestPlayerList.get(servername)).length, l = 0; l < length3; ++l) {
                                    final String plist = array[l];
                                    list = String.valueOf(list) + plist + ", ";
                                }
                                s = s.replace("$BCPlayerList%" + servername + "%", list);
                            }
                            else {
                                s = s.replace("$BCPlayerList%" + servername + "%", "...");
                            }
                        }
                    }
                    catch (final NumberFormatException e2) {
                        ReplaceVariables.log.info("[Mycmd] An error occurred on replacing $BCPlayerList%..%");
                    }
                }
                if (s.contains("$BCPlaceHolder")) {
                    try {
                        if (s.split("%").length > 2) {
                            final String server_name = s.split("%")[1];
                            final String placeholder = s.split("%")[2];
                            final String message_to_bungee = "requestplaceholder<split>" + Main.THIS_SERVER_BUNGEE_NAME + "<split>" + server_name + "<split>" + placeholder;
                            PluginMessageEvent.instance.send(player, message_to_bungee);
                            if (PluginMessageEvent.ServerRequestedPlaceHolders.containsKey(server_name)) {
                                if (PluginMessageEvent.ServerRequestedPlaceHolders.get(server_name).containsKey(placeholder)) {
                                    final String ph = (String)PluginMessageEvent.ServerRequestedPlaceHolders.get(server_name).get(placeholder);
                                    s = s.replace("$BCPlaceHolder%" + server_name + "%" + placeholder + "%", ph);
                                }
                                else {
                                    s = s.replace("$BCPlaceHolder%" + server_name + "%" + placeholder + "%", "Offline");
                                }
                            }
                            else {
                                s = s.replace("$BCPlaceHolder%" + server_name + "%" + placeholder + "%", "Offline");
                            }
                        }
                    }
                    catch (final NumberFormatException e2) {
                        ReplaceVariables.log.info("[Mycmd] An error occurred on replacing $BCPlaceHolder%..%..%");
                    }
                }
            }
            if (s.contains("$PlayerData") || s.contains("$PlayerDataFor")) {
                s = ReplacePlayerData(s, player);
            }
            if (Main.USE_PLACE_HOLDER_API && !Exceptions.equals(ReplaceExceptions.NO_PLACEHOLDER_API) && !Exceptions.equals(ReplaceExceptions.NO_COLORCODE)) {
                try {
                    s = PlaceholderAPI.setPlaceholders(player, s);
                }
                catch (final Exception ex7) {}
            }
            if (s.contains("$split_text")) {
                while (s.contains("$split_text")) {
                    String text = "";
                    String character = "";
                    try {
                        if (s.split("%").length <= 1) {
                            break;
                        }
                        final String line2 = s.split("%")[1];
                        int index = 0;
                        text = line2.split("<s>")[0];
                        if (line2.split("<s>").length > 1) {
                            character = line2.split("<s>")[1];
                            index = Integer.valueOf(line2.split("<s>")[2]);
                        }
                        final String output = text.split(character)[index];
                        s = s.replace("$split_text%" + line2 + "%", output);
                        if (!s.contains("$split_text%" + line2)) {
                            continue;
                        }
                        s = s.replace("$split_text%" + line2, output);
                    }
                    catch (final NumberFormatException e3) {
                        ReplaceVariables.log.info("[Mycmd] An error occurred trying to get the numbers for $split_text% text , char , index %");
                        break;
                    }
                }
            }
            if (s.contains("$arg")) {
                for (int i = 1; s.contains("$arg" + i) && i < 10; s = s.replace("$arg" + i, ""), ++i) {}
            }
            if (s.contains("$multiargs")) {
                s = s.replace("$multiargs", "");
            }
        }
        catch (final Exception e4) {
            ReplaceVariables.log.info("[Mycmd] Replace variables have generated an error " + e4);
        }
        return s;
    }
    
    public static String ReplacePlayerData(String s, final Player player) {
        if (s.contains("$PlayerDataFor")) {
            int loop = 0;
            while (s.contains("$PlayerDataFor")) {
                ++loop;
                try {
                    if (s.split("%").length <= 2) {
                        break;
                    }
                    final String NewPlayerName = s.split("%")[1];
                    final String Var = s.split("%")[2];
                    if (loop > 100) {
                        break;
                    }
                    String PLAYER_NAME_OR_UUID = NewPlayerName;
                    if (!NewPlayerName.equalsIgnoreCase("CONSOLE") && Main.USE_UUID_FOR_PLAYERDATA) {
                        PLAYER_NAME_OR_UUID = String.valueOf(Bukkit.getOfflinePlayer(NewPlayerName).getUniqueId());
                    }
                    if (SQLClass.SQL_USE) {
                        final String result = SQLClass.getPlayerDataSingleContent(PLAYER_NAME_OR_UUID, Var);
                        if (!Main.instance.checkPermissions(player, "mycommand.placeholders.playerdatafor." + Var)) {
                            s = s.replace("$PlayerDataFor%" + NewPlayerName + "%" + Var + "%", "NoPerm");
                            if (!s.contains("$PlayerDataFor%" + Var)) {
                                continue;
                            }
                            s = s.replace("$PlayerDataFor%" + NewPlayerName + "%" + Var, "NoPerm");
                        }
                        else {
                            s = s.replace("$PlayerDataFor%" + NewPlayerName + "%" + Var + "%", result);
                            if (!s.contains("$PlayerDataFor%" + Var)) {
                                continue;
                            }
                            s = s.replace("$PlayerDataFor%" + NewPlayerName + "%" + Var, result);
                        }
                    }
                    else if (!Main.instance.checkPermissions(player, "mycommand.placeholders.playerdatafor." + Var)) {
                        s = s.replace("$PlayerDataFor%" + NewPlayerName + "%" + Var + "%", "NoPerm");
                        if (!s.contains("$PlayerDataFor%" + Var)) {
                            continue;
                        }
                        s = s.replace("$PlayerDataFor%" + NewPlayerName + "%" + Var, "NoPerm");
                    }
                    else {
                        final FileConfiguration PlayerDataConfigurationFile = PlayerDataUtilities.getPlayerDataFilebyPlayer(PLAYER_NAME_OR_UUID, false);
                        if (PlayerDataConfigurationFile != null) {
                            if (PlayerDataConfigurationFile.isSet(String.valueOf(PLAYER_NAME_OR_UUID) + "." + Var)) {
                                final String result2 = PlayerDataConfigurationFile.getString(String.valueOf(PLAYER_NAME_OR_UUID) + "." + Var);
                                s = s.replace("$PlayerDataFor%" + NewPlayerName + "%" + Var + "%", result2);
                                if (!s.contains("$PlayerDataFor%" + Var)) {
                                    continue;
                                }
                                s = s.replace("$PlayerDataFor%" + NewPlayerName + "%" + Var, result2);
                            }
                            else {
                                s = s.replace("$PlayerDataFor%" + NewPlayerName + "%" + Var + "%", Language.PLAYERDATA_ERROR_MESSAGE);
                                if (!s.contains("$PlayerDataFor%" + NewPlayerName + "%" + Var)) {
                                    continue;
                                }
                                s = s.replace("$PlayerDataFor%" + NewPlayerName + "%" + Var, Language.PLAYERDATA_ERROR_MESSAGE);
                            }
                        }
                        else {
                            s = s.replace("$PlayerDataFor%" + NewPlayerName + "%" + Var + "%", Language.PLAYERDATA_ERROR_MESSAGE);
                            if (!s.contains("$PlayerDataFor%" + NewPlayerName + "%" + Var)) {
                                continue;
                            }
                            s = s.replace("$PlayerDataFor%" + NewPlayerName + "%" + Var, Language.PLAYERDATA_ERROR_MESSAGE);
                        }
                    }
                }
                catch (final NumberFormatException e) {
                    ReplaceVariables.log.info("[Mycmd] An error occurred on replacing $PlayerData%..%");
                    break;
                }
            }
        }
        if (s.contains("$PlayerData")) {
            int loop = 0;
            while (s.contains("$PlayerData")) {
                ++loop;
                try {
                    if (s.split("%").length <= 1) {
                        break;
                    }
                    final String Var2 = s.split("\\%")[1];
                    if (loop > 100) {
                        break;
                    }
                    String PLAYER_NAME_OR_UUID2 = "";
                    if (player == null) {
                        PLAYER_NAME_OR_UUID2 = "CONSOLE";
                    }
                    else if (Main.USE_UUID_FOR_PLAYERDATA) {
                        PLAYER_NAME_OR_UUID2 = String.valueOf(player.getUniqueId());
                    }
                    else {
                        PLAYER_NAME_OR_UUID2 = player.getName();
                    }
                    if (SQLClass.SQL_USE) {
                        final String result3 = SQLClass.getPlayerDataSingleContent(PLAYER_NAME_OR_UUID2, Var2);
                        s = s.replace("$PlayerData%" + Var2 + "%", result3);
                        if (!s.contains("$PlayerData%" + Var2)) {
                            continue;
                        }
                        s = s.replace("$PlayerData%" + Var2, result3);
                    }
                    else {
                        final FileConfiguration PlayerDataConfigurationFile2 = PlayerDataUtilities.getPlayerDataFilebyPlayer(PLAYER_NAME_OR_UUID2, false);
                        if (PlayerDataConfigurationFile2 != null) {
                            if (PlayerDataConfigurationFile2.isSet(String.valueOf(PLAYER_NAME_OR_UUID2) + "." + Var2)) {
                                final String result = PlayerDataConfigurationFile2.getString(String.valueOf(PLAYER_NAME_OR_UUID2) + "." + Var2);
                                s = s.replace("$PlayerData%" + Var2 + "%", result);
                                if (!s.contains("$PlayerData%" + Var2)) {
                                    continue;
                                }
                                s = s.replace("$PlayerData%" + Var2, result);
                            }
                            else {
                                s = s.replace("$PlayerData%" + Var2 + "%", Language.PLAYERDATA_ERROR_MESSAGE);
                                if (!s.contains("$PlayerData%" + Var2)) {
                                    continue;
                                }
                                s = s.replace("$PlayerData%" + Var2, Language.PLAYERDATA_ERROR_MESSAGE);
                            }
                        }
                        else {
                            s = s.replace("$PlayerData%" + Var2 + "%", Language.PLAYERDATA_ERROR_MESSAGE);
                            if (!s.contains("$PlayerData%" + Var2)) {
                                continue;
                            }
                            s = s.replace("$PlayerData%" + Var2, Language.PLAYERDATA_ERROR_MESSAGE);
                        }
                    }
                }
                catch (final NumberFormatException e) {
                    ReplaceVariables.log.info("[Mycmd] An error occurred on replacing $PlayerData%..%");
                    break;
                }
            }
        }
        return s;
    }
    
    public static String ReplaceColors(String s, final boolean replace_hex) {
        try {
            s = ChatColor.translateAlternateColorCodes('&', s);
            if (s.contains("$random_color")) {
                String rndcolor = "§0";
                final int rnd = (int)(16.0 * Math.random());
                switch (rnd) {
                    case 1: {
                        rndcolor = "§1";
                        break;
                    }
                    case 2: {
                        rndcolor = "§2";
                        break;
                    }
                    case 3: {
                        rndcolor = "§3";
                        break;
                    }
                    case 4: {
                        rndcolor = "§4";
                        break;
                    }
                    case 5: {
                        rndcolor = "§5";
                        break;
                    }
                    case 6: {
                        rndcolor = "§6";
                        break;
                    }
                    case 7: {
                        rndcolor = "§7";
                        break;
                    }
                    case 8: {
                        rndcolor = "§8";
                        break;
                    }
                    case 9: {
                        rndcolor = "§9";
                        break;
                    }
                    case 10: {
                        rndcolor = "§a";
                        break;
                    }
                    case 11: {
                        rndcolor = "§b";
                        break;
                    }
                    case 12: {
                        rndcolor = "§c";
                        break;
                    }
                    case 13: {
                        rndcolor = "§d";
                        break;
                    }
                    case 14: {
                        rndcolor = "§e";
                        break;
                    }
                    case 15: {
                        rndcolor = "§f";
                        break;
                    }
                }
                s = s.replace("$random_color", rndcolor);
            }
            if (s.contains("$rainbow_color")) {
                s = s.replace("$rainbow_color", "");
                String rainbowed_message = "";
                boolean replace = true;
                for (int i = 0; i < s.length(); ++i) {
                    final char current_char = s.charAt(i);
                    if (Character.toString(current_char).equalsIgnoreCase("$")) {
                        replace = false;
                    }
                    else if (Character.toString(current_char).equalsIgnoreCase(" ")) {
                        rainbowed_message = String.valueOf(rainbowed_message) + " " + current_char;
                        replace = true;
                        continue;
                    }
                    if (replace) {
                        String rndcolor2 = "§0";
                        final int rnd2 = (int)(16.0 * Math.random());
                        if (rnd2 == 1) {
                            rndcolor2 = "§1";
                        }
                        if (rnd2 == 2) {
                            rndcolor2 = "§2";
                        }
                        if (rnd2 == 3) {
                            rndcolor2 = "§3";
                        }
                        if (rnd2 == 4) {
                            rndcolor2 = "§4";
                        }
                        if (rnd2 == 5) {
                            rndcolor2 = "§5";
                        }
                        if (rnd2 == 6) {
                            rndcolor2 = "§6";
                        }
                        if (rnd2 == 7) {
                            rndcolor2 = "§7";
                        }
                        if (rnd2 == 8) {
                            rndcolor2 = "§8";
                        }
                        if (rnd2 == 9) {
                            rndcolor2 = "§9";
                        }
                        if (rnd2 == 10) {
                            rndcolor2 = "§a";
                        }
                        if (rnd2 == 11) {
                            rndcolor2 = "§b";
                        }
                        if (rnd2 == 12) {
                            rndcolor2 = "§c";
                        }
                        if (rnd2 == 13) {
                            rndcolor2 = "§d";
                        }
                        if (rnd2 == 14) {
                            rndcolor2 = "§e";
                        }
                        if (rnd2 == 15) {
                            rndcolor2 = "§f";
                        }
                        rainbowed_message = String.valueOf(rainbowed_message) + rndcolor2 + current_char;
                    }
                }
                s = rainbowed_message;
            }
            if (s.contains("$hex") && Main.RUNNING_ON_SPIGOT && Main.SUPPORTS_HEX_COLORS && replace_hex) {
                s = ReplaceHexColours.Replace(s);
            }
        }
        catch (final Exception ex) {}
        return s;
    }
    
    public static String ReplaceinCommon(String s) {
        try {
            if (s.contains("$online")) {
                s = s.replace("$online", String.valueOf(Bukkit.getOnlinePlayers().size()));
            }
            if (s.contains("$server-name")) {
                s = s.replace("$server-name", Bukkit.getServer().getName());
            }
            if (s.contains("$server-motd")) {
                s = s.replace("$server-motd", Bukkit.getMotd().toString());
            }
            if (s.contains("$todaydate")) {
                s = s.replace("$todaydate", Scheduler.DateTime(Scheduler.DATE_FORMAT));
            }
            if (s.contains("$time")) {
                s = s.replace("$time", Scheduler.GetTime());
            }
            if (s.contains("$ponline")) {
                String Players = "";
                for (final Player p : Bukkit.getOnlinePlayers()) {
                    Players = String.valueOf(Players) + p.getName() + " , ";
                }
                s = s.replace("$ponline", Players);
            }
            if (s.contains("oplist")) {
                String Players = "";
                for (final OfflinePlayer p2 : Bukkit.getOperators()) {
                    Players = String.valueOf(Players) + p2.getName() + " , ";
                }
                s = s.replace("$oplist", Players);
            }
            if (s.contains("$randomplayer")) {
                final ArrayList<Player> PlayerList = new ArrayList<Player>();
                for (final Player p : Bukkit.getOnlinePlayers()) {
                    PlayerList.add(p);
                }
                final int maxrnd = PlayerList.size();
                final int rnd = (int)(maxrnd * Math.random());
                final Player random = PlayerList.get(rnd);
                s = s.replace("$randomplayer", random.getName());
            }
            if (s.contains("$rnd6")) {
                final int rnd2 = (int)(6.0 * Math.random() + 1.0);
                s = s.replace("$rnd6", String.valueOf(rnd2));
            }
            if (s.contains("$rnd64")) {
                final int rnd2 = (int)(64.0 * Math.random() + 1.0);
                s = s.replace("$rnd64", String.valueOf(rnd2));
            }
            if (s.contains("$rnd100")) {
                final int rnd2 = (int)(100.0 * Math.random() + 1.0);
                s = s.replace("$rnd100", String.valueOf(rnd2));
            }
            if (s.contains("$randomnumber")) {
                while (s.contains("$randomnumber")) {
                    int maxnumber = 0;
                    try {
                        if (s.split("%").length <= 1) {
                            break;
                        }
                        final String line = s.split("%")[1];
                        if (line.contains("<to>")) {
                            if (line.split("<to>").length <= 0) {
                                continue;
                            }
                            final Random r = new Random();
                            final int low = Integer.valueOf(line.split("<to>")[0]);
                            final int high = Integer.valueOf(line.split("<to>")[1]);
                            final int result = r.nextInt(high - low) + low;
                            s = s.replace("$randomnumber%" + low + "<to>" + high + "%", String.valueOf(result));
                        }
                        else {
                            maxnumber = Integer.valueOf(line);
                            final int result2 = (int)(maxnumber * Math.random() + 1.0);
                            s = s.replace("$randomnumber%" + maxnumber + "%", String.valueOf(result2));
                            if (!s.contains("$randomnumber%" + maxnumber)) {
                                continue;
                            }
                            s = s.replace("$randomnumber%" + maxnumber, String.valueOf(result2));
                        }
                    }
                    catch (final NumberFormatException e) {
                        ReplaceVariables.log.info("[Mycmd] An error occurred trying to get the numbers for $randomnumber");
                        break;
                    }
                }
            }
            if (s.contains("$GetRandomStringFromList")) {
                int looptest = 0;
                while (s.contains("$GetRandomStringFromList")) {
                    if (looptest > 30) {
                        ReplaceVariables.log.info("$GetRandomStringFromList generated an infinite loop! (>30 limit)");
                        break;
                    }
                    ++looptest;
                    if (s.split("%").length <= 1) {
                        s = s.replace("$GetRandomStringFromList", "StringError");
                        break;
                    }
                    final String array1 = s.split("%")[1];
                    final String[] list = array1.split(";");
                    final int maxnumber2 = list.length;
                    final int rnd3 = (int)(maxnumber2 * Math.random());
                    final String rndString = list[rnd3];
                    s = s.replace("$GetRandomStringFromList%" + array1 + "%", rndString);
                    if (!s.contains("$GetRandomStringFromList%" + array1)) {
                        continue;
                    }
                    s = s.replace("$GetRandomStringFromList%" + array1, rndString);
                }
            }
            s = CheckPlayerStatus(s);
        }
        catch (final Exception ex) {}
        return s;
    }
    
    public static String ReplaceTemporaryVariables(String toReplace, final HashMap<String, String> tempvariables) {
        if (!tempvariables.isEmpty()) {
            for (final String s : tempvariables.keySet()) {
                if (toReplace.contains(s)) {
                    toReplace = toReplace.replace(s, tempvariables.get(s));
                }
            }
        }
        return toReplace;
    }
    
    public static String ReplaceCustomVariables(String s) {
        if (Main.instance.othersdb.isSet("variables")) {
            final String[] variablelist = Main.instance.othersdb.getConfigurationSection("variables").getKeys(true).toArray(new String[0]);
            if (variablelist != null) {
                String[] array;
                for (int length = (array = variablelist).length, i = 0; i < length; ++i) {
                    final String variabile = array[i];
                    if (s.contains(variabile) && !Main.instance.othersdb.isConfigurationSection("variables." + variabile)) {
                        s = s.replace(variabile, Main.instance.othersdb.getString("variables." + variabile));
                    }
                }
            }
        }
        return s;
    }
    
    public static String CheckPlayerStatus(String s) {
        if (s.contains("$CheckPlayerStatus")) {
            int loop = 0;
            while (s.contains("$CheckPlayerStatus")) {
                ++loop;
                try {
                    if (s.split("%").length <= 2) {
                        break;
                    }
                    final String NewPlayerName = s.split("%")[1];
                    final String Var = s.split("%")[2];
                    if (loop > 100) {
                        break;
                    }
                    Player player = null;
                    for (final Player p : Bukkit.getOnlinePlayers()) {
                        if (p.getName().equalsIgnoreCase(NewPlayerName)) {
                            player = p;
                            break;
                        }
                    }
                    boolean result = false;
                    if (s.contains("$CheckPlayerStatus%" + NewPlayerName + "%isOnline%")) {
                        if (player != null && player.isOnline()) {
                            result = true;
                        }
                    }
                    else if (s.contains("$CheckPlayerStatus%" + NewPlayerName + "%isOnGround%")) {
                        if (player != null && player.isOnGround()) {
                            result = true;
                        }
                    }
                    else if (s.contains("$CheckPlayerStatus%" + NewPlayerName + "%isDead%")) {
                        if (player != null && player.isDead()) {
                            result = true;
                        }
                    }
                    else if (s.contains("$CheckPlayerStatus%" + NewPlayerName + "%isFlying%")) {
                        if (player != null && player.isFlying()) {
                            result = true;
                        }
                    }
                    else if (s.contains("$CheckPlayerStatus%" + NewPlayerName + "%isSwimming%")) {
                        if (player != null && player.isSwimming()) {
                            result = true;
                        }
                    }
                    else if (s.contains("$CheckPlayerStatus%" + NewPlayerName + "%isSneaking%")) {
                        if (player != null && player.isSneaking()) {
                            result = true;
                        }
                    }
                    else if (s.contains("$CheckPlayerStatus%" + NewPlayerName + "%isInsideVehicle%")) {
                        if (player != null && player.isInsideVehicle()) {
                            result = true;
                        }
                    }
                    else if (s.contains("$CheckPlayerStatus%" + NewPlayerName + "%isSprinting%")) {
                        if (player != null && player.isSprinting()) {
                            result = true;
                        }
                    }
                    else if (s.contains("$CheckPlayerStatus%" + NewPlayerName + "%isSleeping%")) {
                        if (player != null && player.isSleeping()) {
                            result = true;
                        }
                    }
                    else if (s.contains("$CheckPlayerStatus%" + NewPlayerName + "%isOp%")) {
                        if (player != null && player.isOp()) {
                            result = true;
                        }
                    }
                    else if (s.contains("$CheckPlayerStatus%" + NewPlayerName + "%hasPlayedBefore%") && player != null && player.hasPlayedBefore()) {
                        result = true;
                    }
                    s = s.replace("$CheckPlayerStatus%" + NewPlayerName + "%" + Var + "%", String.valueOf(result));
                }
                catch (final NumberFormatException e) {
                    ReplaceVariables.log.info("[Mycmd] An error occurred on replacing $CheckPlayerStatus%..%");
                    break;
                }
            }
        }
        return s;
    }
    
    public static String returnDirection(final Float yaw) {
        double dir = (yaw - 90.0f) % 360.0f;
        if (dir < 0.0) {
            dir += 360.0;
        }
        if (dir >= 0.0 && dir < 22.5) {
            return "West";
        }
        if (dir >= 22.5 && dir < 67.5) {
            return "North West";
        }
        if (dir >= 67.5 && dir < 112.5) {
            return "North";
        }
        if (dir >= 112.5 && dir < 157.5) {
            return "North East";
        }
        if (dir >= 157.5 && dir < 202.5) {
            return "East";
        }
        if (dir >= 202.5 && dir < 247.5) {
            return "South East";
        }
        if (dir >= 247.5 && dir < 292.5) {
            return "South";
        }
        if (dir >= 292.5 && dir < 337.5) {
            return "South West";
        }
        if (dir >= 337.5 && dir < 360.0) {
            return "West";
        }
        return "Nowhere";
    }
    
    public enum ReplaceExceptions
    {
        NO_REPLACE("NO_REPLACE", 0), 
        NO_COLORCODE("NO_COLORCODE", 1), 
        NO_PLACEHOLDER_API("NO_PLACEHOLDER_API", 2), 
        ONLY_COLORCODE("ONLY_COLORCODE", 3), 
        NORMAL_MODE("NORMAL_MODE", 4), 
        ONLY_ARGUMENTS("ONLY_ARGUMENTS", 5), 
        ONLY_PLACEHOLDER_API("ONLY_PLACEHOLDER_API", 6), 
        NO_CUSTOM_VARIABLES("NO_CUSTOM_VARIABLES", 7);
        
        private ReplaceExceptions(final String name, final int ordinal) {
        }
    }
}
