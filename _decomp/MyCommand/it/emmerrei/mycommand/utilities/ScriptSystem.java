// 
// Decompiled by Procyon v0.6.0
// 

package it.emmerrei.mycommand.utilities;

import java.util.HashMap;
import it.emmerrei.mycommand.listener.ConsoleListener;
import org.bukkit.command.CommandSender;
import org.bukkit.configuration.file.FileConfiguration;
import java.io.File;
import it.emmerrei.mycommand.sql.SQLClass;
import org.bukkit.Bukkit;
import java.io.IOException;
import java.util.List;
import java.util.Iterator;
import java.util.ArrayList;
import it.emmerrei.mycommand.Main;
import org.bukkit.entity.Player;
import java.util.logging.Logger;

public class ScriptSystem
{
    static Logger log;
    public static int round_double_digits;
    
    static {
        ScriptSystem.log = Logger.getLogger("Minecraft");
        ScriptSystem.round_double_digits = 2;
    }
    
    public static double roundDoubleValue(double value, final int places) {
        if (places < 0) {
            throw new IllegalArgumentException();
        }
        final long factor = (long)Math.pow(10.0, places);
        value *= factor;
        final long tmp = Math.round(value);
        return tmp / (double)factor;
    }
    
    public static boolean CheckScript(String cmdline, final Player player, final String CommandTypedinChat, final int lunghezza) {
        String PLAYER_NAME_OR_UUID = "";
        if (Main.USE_UUID_FOR_PLAYERDATA) {
            PLAYER_NAME_OR_UUID = String.valueOf(player.getUniqueId());
        }
        else {
            PLAYER_NAME_OR_UUID = player.getName();
        }
        cmdline = cmdline.replace("$Script$", "");
        try {
            if (cmdline.startsWith("%else%")) {
                return true;
            }
            if (cmdline.startsWith("%if%") || cmdline.startsWith("%elseif%") || cmdline.startsWith("%while%")) {
                if (cmdline.startsWith("%while%")) {
                    cmdline = cmdline.replace("%while%", "");
                }
                else if (cmdline.startsWith("%elseif%")) {
                    cmdline = cmdline.replace("%elseif%", "");
                }
                else {
                    cmdline = cmdline.replace("%if%", "");
                }
                cmdline = ReplaceVariables.Replace(player, cmdline, CommandTypedinChat, ReplaceVariables.ReplaceExceptions.NORMAL_MODE, lunghezza, true);
                final ArrayList<String> ORstatments = new ArrayList<String>();
                if (cmdline.split("<or>").length > 1) {
                    String[] split;
                    for (int length = (split = cmdline.split("<or>")).length, i = 0; i < length; ++i) {
                        final String s = split[i];
                        ORstatments.add(s);
                    }
                }
                else {
                    ORstatments.add(cmdline);
                }
                for (final String orString : ORstatments) {
                    final ArrayList<String> ANDstatments = new ArrayList<String>();
                    int AND_TRUE_RESULTS = 0;
                    if (orString.split("<and>").length > 1) {
                        String[] split2;
                        for (int length2 = (split2 = orString.split("<and>")).length, j = 0; j < length2; ++j) {
                            final String s2 = split2[j];
                            ANDstatments.add(s2);
                        }
                    }
                    else {
                        ANDstatments.add(orString);
                    }
                    for (final String st : ANDstatments) {
                        if (st.contains(".contains=")) {
                            if (st.split(".contains=").length <= 1) {
                                continue;
                            }
                            if ((st.split(".contains=")[0].startsWith("[") && st.split(".contains=")[0].endsWith("]")) || st.split(".contains=")[0].contains("<next_one>")) {
                                String content = "";
                                final List<String> list = new ArrayList<String>();
                                if (st.split(".contains=")[0].contains("<next_one>")) {
                                    String[] split3;
                                    for (int length3 = (split3 = st.split(".contains=")[0].split("<next_one>")).length, k = 0; k < length3; ++k) {
                                        final String s3 = split3[k];
                                        list.add(s3);
                                    }
                                }
                                else {
                                    content = st.split(".contains=")[0].replace("[", "").replace("]", "");
                                    String[] split4;
                                    for (int length4 = (split4 = content.split(", ")).length, l = 0; l < length4; ++l) {
                                        final String s3 = split4[l];
                                        list.add(s3);
                                    }
                                }
                                if (!list.contains(st.split(".contains=")[1])) {
                                    continue;
                                }
                                ++AND_TRUE_RESULTS;
                            }
                            else {
                                if (!st.split(".contains=")[0].contains(st.split(".contains=")[1])) {
                                    continue;
                                }
                                ++AND_TRUE_RESULTS;
                            }
                        }
                        else if (st.contains(".notcontains=")) {
                            if (st.split(".notcontains=").length <= 1) {
                                continue;
                            }
                            if ((st.split(".notcontains=")[0].startsWith("[") && st.split(".notcontains=")[0].endsWith("]")) || st.split(".notcontains=")[0].contains("<next_one>")) {
                                String content = "";
                                final List<String> list = new ArrayList<String>();
                                if (st.split(".notcontains=")[0].contains("<next_one>")) {
                                    String[] split5;
                                    for (int length5 = (split5 = st.split(".notcontains=")[0].split("<next_one>")).length, n = 0; n < length5; ++n) {
                                        final String s3 = split5[n];
                                        list.add(s3);
                                    }
                                }
                                else {
                                    content = st.split(".notcontains=")[0].replace("[", "").replace("]", "");
                                    String[] split6;
                                    for (int length6 = (split6 = content.split(", ")).length, n2 = 0; n2 < length6; ++n2) {
                                        final String s3 = split6[n2];
                                        list.add(s3);
                                    }
                                }
                                if (list.contains(st.split(".notcontains=")[1])) {
                                    continue;
                                }
                                ++AND_TRUE_RESULTS;
                            }
                            else {
                                if (st.split(".notcontains=")[0].contains(st.split(".notcontains=")[1])) {
                                    continue;
                                }
                                ++AND_TRUE_RESULTS;
                            }
                        }
                        else if (st.contains("HasPermission==")) {
                            final String permission = st.split("HasPermission==")[1];
                            if (!Main.instance.checkPermissions(player, permission)) {
                                continue;
                            }
                            ++AND_TRUE_RESULTS;
                        }
                        else if (st.contains("HasNotPermission==")) {
                            final String permission = st.split("HasNotPermission==")[1];
                            if (Main.instance.checkPermissions(player, permission)) {
                                continue;
                            }
                            ++AND_TRUE_RESULTS;
                        }
                        else if (st.contains(".args.length>")) {
                            final String a = st.split(".args.length>")[0];
                            int b = 0;
                            try {
                                b = Integer.valueOf(st.split(".args.length>")[1]);
                            }
                            catch (final Exception ex) {}
                            if (a.split(" ").length <= b) {
                                continue;
                            }
                            ++AND_TRUE_RESULTS;
                        }
                        else if (st.contains(".string.length>")) {
                            final String a = st.split(".string.length>")[0];
                            int b = 0;
                            try {
                                b = Integer.valueOf(st.split(".string.length>")[1]);
                            }
                            catch (final Exception ex2) {}
                            if (a.length() <= b) {
                                continue;
                            }
                            ++AND_TRUE_RESULTS;
                        }
                        else if (st.contains(".string.length<")) {
                            final String a = st.split(".string.length<")[0];
                            int b = 0;
                            try {
                                b = Integer.valueOf(st.split(".string.length<")[1]);
                            }
                            catch (final Exception ex3) {}
                            if (a.length() >= b) {
                                continue;
                            }
                            ++AND_TRUE_RESULTS;
                        }
                        else if (st.contains(".isanumber")) {
                            try {
                                if (st.split(".isanumber").length <= 0) {
                                    continue;
                                }
                                final int checkifisanumber = Integer.valueOf(st.split(".isanumber")[0]);
                                ++AND_TRUE_RESULTS;
                            }
                            catch (final NumberFormatException ex4) {}
                        }
                        else if (st.contains("<=")) {
                            Double v1 = 0.0;
                            Double v2 = 0.0;
                            try {
                                v1 = Double.valueOf(st.split("<=")[0]);
                            }
                            catch (final NumberFormatException e) {
                                v1 = 0.0;
                            }
                            try {
                                v2 = Double.valueOf(st.split("<=")[1]);
                            }
                            catch (final NumberFormatException e) {
                                v2 = 0.0;
                            }
                            if (v1 > v2) {
                                continue;
                            }
                            ++AND_TRUE_RESULTS;
                        }
                        else if (st.contains(">=")) {
                            Double v1 = 0.0;
                            Double v2 = 0.0;
                            try {
                                v1 = Double.valueOf(st.split(">=")[0]);
                            }
                            catch (final NumberFormatException e) {
                                v1 = 0.0;
                            }
                            try {
                                v2 = Double.valueOf(st.split(">=")[1]);
                            }
                            catch (final NumberFormatException e) {
                                v2 = 0.0;
                            }
                            if (v1 < v2) {
                                continue;
                            }
                            ++AND_TRUE_RESULTS;
                        }
                        else if (st.contains(">")) {
                            Double v1 = 0.0;
                            Double v2 = 0.0;
                            try {
                                v1 = Double.valueOf(st.split(">")[0]);
                            }
                            catch (final NumberFormatException e) {
                                v1 = 0.0;
                            }
                            try {
                                v2 = Double.valueOf(st.split(">")[1]);
                            }
                            catch (final NumberFormatException e) {
                                v2 = 0.0;
                            }
                            if (v1 <= v2) {
                                continue;
                            }
                            ++AND_TRUE_RESULTS;
                        }
                        else if (st.contains("<")) {
                            Double v1 = 0.0;
                            Double v2 = 0.0;
                            try {
                                v1 = Double.valueOf(st.split("<")[0]);
                            }
                            catch (final NumberFormatException e) {
                                v1 = 0.0;
                            }
                            try {
                                v2 = Double.valueOf(st.split("<")[1]);
                            }
                            catch (final NumberFormatException e) {
                                v2 = 0.0;
                            }
                            if (v1 >= v2) {
                                continue;
                            }
                            ++AND_TRUE_RESULTS;
                        }
                        else if (st.contains("==")) {
                            try {
                                if (!st.split("==")[0].equalsIgnoreCase(st.split("==")[1])) {
                                    continue;
                                }
                                ++AND_TRUE_RESULTS;
                            }
                            catch (final Exception ex5) {}
                        }
                        else {
                            if (!st.contains("!=")) {
                                continue;
                            }
                            try {
                                if (st.split("!=")[0].equalsIgnoreCase(st.split("!=")[1])) {
                                    continue;
                                }
                                ++AND_TRUE_RESULTS;
                            }
                            catch (final Exception ex6) {}
                        }
                    }
                    if (AND_TRUE_RESULTS >= ANDstatments.size()) {
                        return true;
                    }
                }
                return false;
            }
        }
        catch (final NumberFormatException e2) {
            ScriptSystem.log.info("[MyCmd] An error occurred while executing %if%/%while% syntax. NumberFormatException");
            return false;
        }
        if (cmdline.startsWith("%PlayerData%") || cmdline.startsWith("%PlayerDataFor%")) {
            return CheckPlayerData(cmdline, player, CommandTypedinChat, lunghezza, PLAYER_NAME_OR_UUID);
        }
        if (cmdline.startsWith("%Variable%")) {
            return CheckVariables(cmdline, player, CommandTypedinChat, lunghezza);
        }
        if (cmdline.startsWith("AddPermission=")) {
            cmdline = cmdline.replace("AddPermission=", "");
            if (Main.USE_VAULT) {
                Main.permission.playerAdd(player, cmdline);
            }
            else {
                ScriptSystem.log.info("[Mycmd] AddPermission== need Vault for works.");
            }
            return true;
        }
        if (cmdline.startsWith("RemovePermission=")) {
            cmdline = cmdline.replace("RemovePermission=", "");
            if (Main.USE_VAULT) {
                Main.permission.playerRemove(player, cmdline);
            }
            else {
                ScriptSystem.log.info("[Mycmd] RemovePermission= need Vault for works.");
            }
            return true;
        }
        return false;
    }
    
    public static boolean CheckVariables(String cmdline, final Player player, final String CommandTypedinChat, final int lunghezza) {
        if (!cmdline.startsWith("%Variable%")) {
            return false;
        }
        cmdline = cmdline.replace("%Variable%", "");
        cmdline = ReplaceVariables.Replace(player, cmdline, CommandTypedinChat, ReplaceVariables.ReplaceExceptions.NO_CUSTOM_VARIABLES, lunghezza, true);
        if (cmdline.contains("=")) {
            String v1 = "";
            String v2 = "";
            if (cmdline.split("=").length > 0) {
                try {
                    v1 = cmdline.split("=")[0];
                }
                catch (final Exception e2) {
                    v1 = "";
                }
                try {
                    v2 = cmdline.split("=")[1];
                }
                catch (final Exception e2) {
                    v2 = "";
                }
                try {
                    Double trynumber = 0.0;
                    trynumber = Double.valueOf(v2);
                    if (trynumber % 1.0 == 0.0) {
                        Main.instance.othersdb.set("variables." + v1, (Object)trynumber.longValue());
                    }
                    else {
                        trynumber = roundDoubleValue(trynumber, ScriptSystem.round_double_digits);
                        Main.instance.othersdb.set("variables." + v1, (Object)trynumber);
                    }
                }
                catch (final NumberFormatException e3) {
                    Main.instance.othersdb.set("variables." + v1, (Object)v2);
                }
                try {
                    Main.instance.othersdb.save(Main.instance.othersFile);
                    return true;
                }
                catch (final IOException e4) {
                    return false;
                }
            }
            return false;
        }
        if (cmdline.contains("+")) {
            Double v3 = 0.0;
            Double v4 = 0.0;
            if (cmdline.split("\\+").length > 0) {
                try {
                    if (Main.instance.othersdb.isSet("variables." + cmdline.split("\\+")[0])) {
                        try {
                            v3 = Main.instance.othersdb.getDouble("variables." + cmdline.split("\\+")[0]);
                        }
                        catch (final Exception ex) {}
                    }
                    try {
                        v4 = Double.valueOf(cmdline.split("\\+")[1]);
                    }
                    catch (final Exception ex2) {}
                    v3 += v4;
                    if (v3 % 1.0 == 0.0) {
                        Main.instance.othersdb.set("variables." + cmdline.split("\\+")[0], (Object)v3.longValue());
                    }
                    else {
                        v3 = roundDoubleValue(v3, ScriptSystem.round_double_digits);
                        Main.instance.othersdb.set("variables." + cmdline.split("\\+")[0], (Object)v3);
                    }
                    try {
                        Main.instance.othersdb.save(Main.instance.othersFile);
                        return true;
                    }
                    catch (final IOException e4) {
                        return false;
                    }
                }
                catch (final Exception e5) {
                    return false;
                }
            }
            return false;
        }
        if (cmdline.contains("-")) {
            Double v3 = 0.0;
            Double v4 = 0.0;
            if (cmdline.split("\\-").length > 0) {
                try {
                    if (Main.instance.othersdb.isSet("variables." + cmdline.split("\\-")[0])) {
                        try {
                            v3 = Main.instance.othersdb.getDouble("variables." + cmdline.split("\\-")[0]);
                        }
                        catch (final Exception ex3) {}
                    }
                    try {
                        v4 = Double.valueOf(cmdline.split("\\-")[1]);
                    }
                    catch (final Exception ex4) {}
                    v3 -= v4;
                    if (v3 < 0.0) {
                        v3 = 0.0;
                    }
                    if (v3 % 1.0 == 0.0) {
                        Main.instance.othersdb.set("variables." + cmdline.split("\\-")[0], (Object)v3.longValue());
                    }
                    else {
                        v3 = roundDoubleValue(v3, ScriptSystem.round_double_digits);
                        Main.instance.othersdb.set("variables." + cmdline.split("\\-")[0], (Object)v3);
                    }
                    try {
                        Main.instance.othersdb.save(Main.instance.othersFile);
                        return true;
                    }
                    catch (final IOException e4) {
                        return false;
                    }
                }
                catch (final Exception e5) {
                    ScriptSystem.log.info("[MyCMD] Error: " + e5);
                    return false;
                }
            }
            return false;
        }
        return false;
    }
    
    public static boolean CheckPlayerData(String cmdline, Player player, final String CommandTypedinChat, final int lunghezza, String PLAYER_NAME_OR_UUID) {
        if (!cmdline.startsWith("%PlayerData%") && !cmdline.startsWith("%PlayerDataFor%")) {
            return false;
        }
        if (cmdline.startsWith("%PlayerDataFor%")) {
            String newPlayerName = PLAYER_NAME_OR_UUID;
            if (cmdline.split("%").length <= 1) {
                ScriptSystem.log.info("[MyCmd] Impossible get the playerName in the script line " + cmdline);
                return false;
            }
            newPlayerName = cmdline.split("%")[2];
            cmdline = cmdline.replace("%PlayerDataFor%" + newPlayerName + "%", "");
            newPlayerName = ReplaceVariables.ReplaceArgs(newPlayerName, CommandTypedinChat, lunghezza);
            for (final Player p : Bukkit.getOnlinePlayers()) {
                if (p.getName().equalsIgnoreCase(newPlayerName)) {
                    player = p;
                    break;
                }
            }
            if (Main.USE_UUID_FOR_PLAYERDATA) {
                if (player != null) {
                    PLAYER_NAME_OR_UUID = String.valueOf(player.getUniqueId());
                }
                else {
                    PLAYER_NAME_OR_UUID = String.valueOf(Bukkit.getOfflinePlayer(newPlayerName).getUniqueId());
                }
            }
            else {
                PLAYER_NAME_OR_UUID = newPlayerName;
            }
            cmdline = ReplaceVariables.Replace(player, cmdline, CommandTypedinChat, ReplaceVariables.ReplaceExceptions.NORMAL_MODE, lunghezza, true);
        }
        else {
            cmdline = cmdline.replace("%PlayerData%", "");
            cmdline = ReplaceVariables.Replace(player, cmdline, CommandTypedinChat, ReplaceVariables.ReplaceExceptions.NORMAL_MODE, lunghezza, true);
        }
        if (cmdline.contains(".addlist=") || cmdline.contains(".removelist=")) {
            String v1 = "";
            String v2 = "";
            boolean remove = false;
            if (cmdline.split("=").length > 0) {
                Label_0386: {
                    if (cmdline.contains(".addlist=")) {
                        try {
                            v1 = cmdline.split(".addlist=")[0];
                        }
                        catch (final Exception e3) {
                            return false;
                        }
                        try {
                            v2 = cmdline.split(".addlist=")[1];
                            break Label_0386;
                        }
                        catch (final Exception e4) {
                            return false;
                        }
                    }
                    try {
                        v1 = cmdline.split(".removelist=")[0];
                    }
                    catch (final Exception e3) {
                        return false;
                    }
                    try {
                        v2 = cmdline.split(".removelist=")[1];
                    }
                    catch (final Exception e4) {
                        return false;
                    }
                    remove = true;
                }
                List<String> content_list = new ArrayList<String>();
                if (SQLClass.SQL_USE) {
                    if (SQLClass.getPlayerDataSingleContent(PLAYER_NAME_OR_UUID, v1) == Language.PLAYERDATA_ERROR_MESSAGE) {
                        if (remove) {
                            return true;
                        }
                        content_list.add(v2);
                        final String toarray = String.valueOf(v2) + "<next_one>";
                        SQLClass.setPlayerDataContent(PLAYER_NAME_OR_UUID, v1, toarray);
                    }
                    else {
                        final String array = SQLClass.getPlayerDataSingleContent(PLAYER_NAME_OR_UUID, v1);
                        String[] split;
                        for (int length = (split = array.split("<next_one>")).length, i = 0; i < length; ++i) {
                            final String s = split[i];
                            content_list.add(s);
                        }
                        if (remove) {
                            content_list.remove(v2);
                        }
                        else {
                            content_list.add(v2);
                        }
                        String toarray2 = "";
                        for (final String s2 : content_list) {
                            toarray2 = String.valueOf(toarray2) + s2 + "<next_one>";
                        }
                        SQLClass.setPlayerDataContent(PLAYER_NAME_OR_UUID, v1, toarray2);
                    }
                }
                else {
                    final FileConfiguration PlayerDataConfigurationFile = PlayerDataUtilities.getPlayerDataFilebyPlayer(PLAYER_NAME_OR_UUID, true);
                    if (!PlayerDataConfigurationFile.isSet(String.valueOf(PLAYER_NAME_OR_UUID) + "." + v1)) {
                        if (remove) {
                            content_list.remove(v2);
                        }
                        else {
                            content_list.add(v2);
                        }
                    }
                    else {
                        content_list = PlayerDataConfigurationFile.getStringList(String.valueOf(PLAYER_NAME_OR_UUID) + "." + v1);
                        if (remove) {
                            content_list.remove(v2);
                        }
                        else {
                            content_list.add(v2);
                        }
                    }
                    PlayerDataConfigurationFile.set(String.valueOf(PLAYER_NAME_OR_UUID) + "." + v1, (Object)content_list);
                    try {
                        final File PlayerDataFile = new File(Main.instance.getDataFolder() + "/playerdata/", String.valueOf(PLAYER_NAME_OR_UUID) + ".yml");
                        PlayerDataConfigurationFile.save(PlayerDataFile);
                    }
                    catch (final IOException e5) {
                        return false;
                    }
                }
                return true;
            }
            return false;
        }
        else {
            if (cmdline.contains(".contains=")) {
                List<String> array2 = new ArrayList<String>();
                String v2 = "";
                try {
                    if (SQLClass.SQL_USE) {
                        final String sqlresult_v1 = SQLClass.getPlayerDataSingleContent(PLAYER_NAME_OR_UUID, cmdline.split(".contains=")[0]);
                        if (!sqlresult_v1.equalsIgnoreCase(Language.PLAYERDATA_ERROR_MESSAGE)) {
                            final String array3 = sqlresult_v1;
                            String[] split2;
                            for (int length2 = (split2 = array3.split("<next_one>")).length, j = 0; j < length2; ++j) {
                                final String s3 = split2[j];
                                array2.add(s3);
                            }
                        }
                        final String sqlresult_v2 = SQLClass.getPlayerDataSingleContent(PLAYER_NAME_OR_UUID, cmdline.split(".contains=")[1]);
                        if (!sqlresult_v2.equalsIgnoreCase(Language.PLAYERDATA_ERROR_MESSAGE)) {
                            v2 = sqlresult_v2;
                        }
                        else {
                            v2 = cmdline.split(".contains=")[1];
                        }
                    }
                    else {
                        final FileConfiguration PlayerDataConfigurationFile2 = PlayerDataUtilities.getPlayerDataFilebyPlayer(PLAYER_NAME_OR_UUID, false);
                        if (PlayerDataConfigurationFile2 == null) {
                            return false;
                        }
                        if (PlayerDataConfigurationFile2.isSet(String.valueOf(PLAYER_NAME_OR_UUID) + "." + cmdline.split(".contains=")[0]) && PlayerDataConfigurationFile2.isList(String.valueOf(PLAYER_NAME_OR_UUID) + "." + cmdline.split(".contains=")[0])) {
                            array2 = PlayerDataConfigurationFile2.getStringList(String.valueOf(PLAYER_NAME_OR_UUID) + "." + cmdline.split(".contains=")[0]);
                        }
                        if (PlayerDataConfigurationFile2.isSet(String.valueOf(PLAYER_NAME_OR_UUID) + "." + cmdline.split(".contains=")[1])) {
                            v2 = PlayerDataConfigurationFile2.getString(String.valueOf(PLAYER_NAME_OR_UUID) + "." + cmdline.split(".contains=")[1]);
                        }
                        else {
                            v2 = cmdline.split(".contains=")[1];
                        }
                    }
                    return array2.contains(v2);
                }
                catch (final Exception e6) {
                    return false;
                }
            }
            if (cmdline.contains(">")) {
                Double v3 = 0.0;
                Double v4 = 0.0;
                try {
                    if (SQLClass.SQL_USE) {
                        final String sqlresult_v1 = SQLClass.getPlayerDataSingleContent(PLAYER_NAME_OR_UUID, cmdline.split(">")[0]);
                        if (!sqlresult_v1.equalsIgnoreCase(Language.PLAYERDATA_ERROR_MESSAGE)) {
                            v3 = Double.valueOf(sqlresult_v1);
                        }
                        else {
                            v3 = Double.valueOf(cmdline.split(">")[0]);
                        }
                        final String sqlresult_v2 = SQLClass.getPlayerDataSingleContent(PLAYER_NAME_OR_UUID, cmdline.split(">")[1]);
                        if (!sqlresult_v2.equalsIgnoreCase(Language.PLAYERDATA_ERROR_MESSAGE)) {
                            v4 = Double.valueOf(sqlresult_v2);
                        }
                        else {
                            v4 = Double.valueOf(cmdline.split(">")[1]);
                        }
                    }
                    else {
                        final FileConfiguration PlayerDataConfigurationFile2 = PlayerDataUtilities.getPlayerDataFilebyPlayer(PLAYER_NAME_OR_UUID, false);
                        if (PlayerDataConfigurationFile2 == null) {
                            return false;
                        }
                        if (PlayerDataConfigurationFile2.isSet(String.valueOf(PLAYER_NAME_OR_UUID) + "." + cmdline.split(">")[0])) {
                            v3 = PlayerDataConfigurationFile2.getDouble(String.valueOf(PLAYER_NAME_OR_UUID) + "." + cmdline.split(">")[0]);
                        }
                        else {
                            v3 = Double.valueOf(cmdline.split(">")[0]);
                        }
                        if (PlayerDataConfigurationFile2.isSet(String.valueOf(PLAYER_NAME_OR_UUID) + "." + cmdline.split(">")[1])) {
                            v4 = PlayerDataConfigurationFile2.getDouble(String.valueOf(PLAYER_NAME_OR_UUID) + "." + cmdline.split(">")[1]);
                        }
                        else {
                            v4 = Double.valueOf(cmdline.split(">")[1]);
                        }
                    }
                    return v3 > v4;
                }
                catch (final Exception e6) {
                    return false;
                }
            }
            if (cmdline.contains("<")) {
                Double v3 = 0.0;
                Double v4 = 0.0;
                try {
                    if (SQLClass.SQL_USE) {
                        final String sqlresult_v1 = SQLClass.getPlayerDataSingleContent(PLAYER_NAME_OR_UUID, cmdline.split("<")[0]);
                        if (!sqlresult_v1.equalsIgnoreCase(Language.PLAYERDATA_ERROR_MESSAGE)) {
                            v3 = Double.valueOf(sqlresult_v1);
                        }
                        else {
                            v3 = Double.valueOf(cmdline.split("<")[0]);
                        }
                        final String sqlresult_v2 = SQLClass.getPlayerDataSingleContent(PLAYER_NAME_OR_UUID, cmdline.split("<")[1]);
                        if (!sqlresult_v2.equalsIgnoreCase(Language.PLAYERDATA_ERROR_MESSAGE)) {
                            v4 = Double.valueOf(sqlresult_v2);
                        }
                        else {
                            v4 = Double.valueOf(cmdline.split("<")[1]);
                        }
                    }
                    else {
                        final FileConfiguration PlayerDataConfigurationFile2 = PlayerDataUtilities.getPlayerDataFilebyPlayer(PLAYER_NAME_OR_UUID, false);
                        if (PlayerDataConfigurationFile2 == null) {
                            return false;
                        }
                        if (PlayerDataConfigurationFile2.isSet(String.valueOf(PLAYER_NAME_OR_UUID) + "." + cmdline.split("<")[0])) {
                            v3 = PlayerDataConfigurationFile2.getDouble(String.valueOf(PLAYER_NAME_OR_UUID) + "." + cmdline.split("<")[0]);
                        }
                        else {
                            v3 = Double.valueOf(cmdline.split("<")[0]);
                        }
                        if (PlayerDataConfigurationFile2.isSet(String.valueOf(PLAYER_NAME_OR_UUID) + "." + cmdline.split("<")[1])) {
                            v4 = PlayerDataConfigurationFile2.getDouble(String.valueOf(PLAYER_NAME_OR_UUID) + "." + cmdline.split("<")[1]);
                        }
                        else {
                            v4 = Double.valueOf(cmdline.split("<")[1]);
                        }
                    }
                    return v3 < v4;
                }
                catch (final Exception e6) {
                    return false;
                }
            }
            if (cmdline.contains("==")) {
                String v1 = "";
                String v2 = "";
                try {
                    if (SQLClass.SQL_USE) {
                        final String sqlresult_v1 = SQLClass.getPlayerDataSingleContent(PLAYER_NAME_OR_UUID, cmdline.split("==")[0]);
                        if (!sqlresult_v1.equalsIgnoreCase(Language.PLAYERDATA_ERROR_MESSAGE)) {
                            v1 = sqlresult_v1;
                        }
                        else {
                            v1 = cmdline.split("==")[0];
                        }
                        final String sqlresult_v2 = SQLClass.getPlayerDataSingleContent(PLAYER_NAME_OR_UUID, cmdline.split("==")[1]);
                        if (!sqlresult_v2.equalsIgnoreCase(Language.PLAYERDATA_ERROR_MESSAGE)) {
                            v2 = sqlresult_v2;
                        }
                        else {
                            v2 = cmdline.split("==")[1];
                        }
                    }
                    else {
                        final FileConfiguration PlayerDataConfigurationFile2 = PlayerDataUtilities.getPlayerDataFilebyPlayer(PLAYER_NAME_OR_UUID, false);
                        if (PlayerDataConfigurationFile2 == null) {
                            return false;
                        }
                        if (PlayerDataConfigurationFile2.isSet(String.valueOf(PLAYER_NAME_OR_UUID) + "." + cmdline.split("==")[0])) {
                            v1 = PlayerDataConfigurationFile2.getString(String.valueOf(PLAYER_NAME_OR_UUID) + "." + cmdline.split("==")[0]);
                        }
                        else {
                            v1 = cmdline.split("==")[0];
                        }
                        if (PlayerDataConfigurationFile2.isSet(String.valueOf(PLAYER_NAME_OR_UUID) + "." + cmdline.split("==")[1])) {
                            v2 = PlayerDataConfigurationFile2.getString(String.valueOf(PLAYER_NAME_OR_UUID) + "." + cmdline.split("==")[1]);
                        }
                        else {
                            v2 = cmdline.split("==")[1];
                        }
                    }
                    return v1.equalsIgnoreCase(v2);
                }
                catch (final Exception e6) {
                    return false;
                }
            }
            if (cmdline.contains("!=")) {
                String v1 = "";
                String v2 = "";
                try {
                    if (SQLClass.SQL_USE) {
                        final String sqlresult_v1 = SQLClass.getPlayerDataSingleContent(PLAYER_NAME_OR_UUID, cmdline.split("!=")[0]);
                        if (!sqlresult_v1.equalsIgnoreCase(Language.PLAYERDATA_ERROR_MESSAGE)) {
                            v1 = sqlresult_v1;
                        }
                        else {
                            v1 = cmdline.split("!=")[0];
                        }
                        final String sqlresult_v2 = SQLClass.getPlayerDataSingleContent(PLAYER_NAME_OR_UUID, cmdline.split("!=")[1]);
                        if (!sqlresult_v2.equalsIgnoreCase(Language.PLAYERDATA_ERROR_MESSAGE)) {
                            v2 = sqlresult_v2;
                        }
                        else {
                            v2 = cmdline.split("!=")[1];
                        }
                    }
                    else {
                        final FileConfiguration PlayerDataConfigurationFile2 = PlayerDataUtilities.getPlayerDataFilebyPlayer(PLAYER_NAME_OR_UUID, false);
                        if (PlayerDataConfigurationFile2 == null) {
                            return false;
                        }
                        if (PlayerDataConfigurationFile2.isSet(String.valueOf(PLAYER_NAME_OR_UUID) + "." + cmdline.split("!=")[0])) {
                            v1 = PlayerDataConfigurationFile2.getString(String.valueOf(PLAYER_NAME_OR_UUID) + "." + cmdline.split("!=")[0]);
                        }
                        else {
                            v1 = cmdline.split("!=")[0];
                        }
                        if (PlayerDataConfigurationFile2.isSet(String.valueOf(PLAYER_NAME_OR_UUID) + "." + cmdline.split("!=")[1])) {
                            v2 = PlayerDataConfigurationFile2.getString(String.valueOf(PLAYER_NAME_OR_UUID) + "." + cmdline.split("!=")[1]);
                        }
                        else {
                            v2 = cmdline.split("!=")[1];
                        }
                    }
                    return !v1.equalsIgnoreCase(v2);
                }
                catch (final Exception e6) {
                    return false;
                }
            }
            if (cmdline.contains("=") && !cmdline.contains("list=") && !cmdline.contains(".contains=")) {
                String v1 = "";
                String v2 = "";
                if (cmdline.split("=").length > 0) {
                    try {
                        v1 = cmdline.split("=")[0];
                    }
                    catch (final Exception e7) {
                        return false;
                    }
                    try {
                        v2 = cmdline.split("=")[1];
                    }
                    catch (final Exception e8) {
                        return false;
                    }
                    try {
                        Double trynumber = 0.0;
                        trynumber = Double.valueOf(v2);
                        if (trynumber % 1.0 == 0.0) {
                            if (SQLClass.SQL_USE) {
                                SQLClass.setPlayerDataContent(PLAYER_NAME_OR_UUID, v1, String.valueOf(trynumber.longValue()));
                                return true;
                            }
                            final FileConfiguration PlayerDataConfigurationFile3 = PlayerDataUtilities.getPlayerDataFilebyPlayer(PLAYER_NAME_OR_UUID, true);
                            PlayerDataConfigurationFile3.set(String.valueOf(PLAYER_NAME_OR_UUID) + "." + v1, (Object)trynumber.intValue());
                            try {
                                final File PlayerDataFile2 = new File(Main.instance.getDataFolder() + "/playerdata/", String.valueOf(PLAYER_NAME_OR_UUID) + ".yml");
                                PlayerDataConfigurationFile3.save(PlayerDataFile2);
                                return true;
                            }
                            catch (final IOException e9) {
                                return false;
                            }
                        }
                        trynumber = roundDoubleValue(trynumber, ScriptSystem.round_double_digits);
                        if (SQLClass.SQL_USE) {
                            SQLClass.setPlayerDataContent(PLAYER_NAME_OR_UUID, v1, String.valueOf(trynumber));
                        }
                        else {
                            final FileConfiguration PlayerDataConfigurationFile3 = PlayerDataUtilities.getPlayerDataFilebyPlayer(PLAYER_NAME_OR_UUID, true);
                            PlayerDataConfigurationFile3.set(String.valueOf(PLAYER_NAME_OR_UUID) + "." + v1, (Object)trynumber);
                            try {
                                final File PlayerDataFile2 = new File(Main.instance.getDataFolder() + "/playerdata/", String.valueOf(PLAYER_NAME_OR_UUID) + ".yml");
                                PlayerDataConfigurationFile3.save(PlayerDataFile2);
                            }
                            catch (final IOException e9) {
                                return false;
                            }
                        }
                    }
                    catch (final NumberFormatException e10) {
                        if (SQLClass.SQL_USE) {
                            SQLClass.setPlayerDataContent(PLAYER_NAME_OR_UUID, v1, v2);
                        }
                        else {
                            final FileConfiguration PlayerDataConfigurationFile3 = PlayerDataUtilities.getPlayerDataFilebyPlayer(PLAYER_NAME_OR_UUID, true);
                            PlayerDataConfigurationFile3.set(String.valueOf(PLAYER_NAME_OR_UUID) + "." + v1, (Object)v2);
                            try {
                                final File PlayerDataFile2 = new File(Main.instance.getDataFolder() + "/playerdata/", String.valueOf(PLAYER_NAME_OR_UUID) + ".yml");
                                PlayerDataConfigurationFile3.save(PlayerDataFile2);
                            }
                            catch (final IOException e9) {
                                return false;
                            }
                        }
                    }
                    return true;
                }
                return false;
            }
            else {
                if (cmdline.contains("-") || cmdline.contains("+") || cmdline.contains("*") || cmdline.contains("/")) {
                    Double v3 = 0.0;
                    Double v4 = 0.0;
                    String Operation_to_do = "\\+";
                    if (cmdline.contains("+")) {
                        Operation_to_do = "\\+";
                    }
                    else if (cmdline.contains("-")) {
                        Operation_to_do = "\\-";
                    }
                    else if (cmdline.contains("*")) {
                        Operation_to_do = "\\*";
                    }
                    else if (cmdline.contains("/")) {
                        Operation_to_do = "/";
                    }
                    if (cmdline.split(Operation_to_do).length > 0) {
                        try {
                            if (SQLClass.SQL_USE) {
                                final String temp_v1 = SQLClass.getPlayerDataSingleContent(PLAYER_NAME_OR_UUID, cmdline.split(Operation_to_do)[0]);
                                if (temp_v1 != Language.PLAYERDATA_ERROR_MESSAGE) {
                                    try {
                                        v3 = Double.valueOf(temp_v1);
                                    }
                                    catch (final Exception ex) {}
                                }
                                else {
                                    try {
                                        v3 = Double.valueOf(cmdline.split(Operation_to_do)[0]);
                                    }
                                    catch (final Exception ex2) {}
                                }
                                final String temp_v2 = SQLClass.getPlayerDataSingleContent(PLAYER_NAME_OR_UUID, cmdline.split(Operation_to_do)[1]);
                                if (temp_v2 != Language.PLAYERDATA_ERROR_MESSAGE) {
                                    try {
                                        v4 = Double.valueOf(temp_v2);
                                    }
                                    catch (final Exception ex3) {}
                                }
                                else {
                                    try {
                                        v4 = Double.valueOf(cmdline.split(Operation_to_do)[1]);
                                    }
                                    catch (final Exception ex4) {}
                                }
                            }
                            else {
                                final FileConfiguration PlayerDataConfigurationFile3 = PlayerDataUtilities.getPlayerDataFilebyPlayer(PLAYER_NAME_OR_UUID, true);
                                if (PlayerDataConfigurationFile3.isSet(String.valueOf(PLAYER_NAME_OR_UUID) + "." + cmdline.split(Operation_to_do)[0])) {
                                    v3 = PlayerDataConfigurationFile3.getDouble(String.valueOf(PLAYER_NAME_OR_UUID) + "." + cmdline.split(Operation_to_do)[0]);
                                }
                                else {
                                    try {
                                        v3 = Double.valueOf(cmdline.split(Operation_to_do)[0]);
                                    }
                                    catch (final Exception ex5) {}
                                }
                                if (PlayerDataConfigurationFile3.isSet(String.valueOf(PLAYER_NAME_OR_UUID) + "." + cmdline.split(Operation_to_do)[1])) {
                                    v4 = PlayerDataConfigurationFile3.getDouble(String.valueOf(PLAYER_NAME_OR_UUID) + "." + cmdline.split(Operation_to_do)[1]);
                                }
                                else {
                                    try {
                                        v4 = Double.valueOf(cmdline.split(Operation_to_do)[1]);
                                    }
                                    catch (final Exception ex6) {}
                                }
                            }
                            if (Operation_to_do.equals("\\+")) {
                                v3 += v4;
                            }
                            else if (Operation_to_do.equals("\\-")) {
                                v3 -= v4;
                                if (v3 < 0.0) {
                                    v3 = 0.0;
                                }
                            }
                            else if (Operation_to_do.equals("\\*")) {
                                v3 *= v4;
                            }
                            else if (Operation_to_do.equals("/")) {
                                v3 /= v4;
                            }
                            if (SQLClass.SQL_USE) {
                                if (v3 % 1.0 == 0.0) {
                                    SQLClass.setPlayerDataContent(PLAYER_NAME_OR_UUID, cmdline.split(Operation_to_do)[0], String.valueOf(v3.longValue()));
                                }
                                else {
                                    v3 = roundDoubleValue(v3, ScriptSystem.round_double_digits);
                                    SQLClass.setPlayerDataContent(PLAYER_NAME_OR_UUID, cmdline.split(Operation_to_do)[0], String.valueOf(v3));
                                }
                                return true;
                            }
                            final FileConfiguration PlayerDataConfigurationFile3 = PlayerDataUtilities.getPlayerDataFilebyPlayer(PLAYER_NAME_OR_UUID, true);
                            if (v3 % 1.0 == 0.0) {
                                PlayerDataConfigurationFile3.set(String.valueOf(PLAYER_NAME_OR_UUID) + "." + cmdline.split(Operation_to_do)[0], (Object)v3.longValue());
                            }
                            else {
                                v3 = roundDoubleValue(v3, ScriptSystem.round_double_digits);
                                PlayerDataConfigurationFile3.set(String.valueOf(PLAYER_NAME_OR_UUID) + "." + cmdline.split(Operation_to_do)[0], (Object)v3);
                            }
                            try {
                                final File PlayerDataFile2 = new File(Main.instance.getDataFolder() + "/playerdata/", String.valueOf(PLAYER_NAME_OR_UUID) + ".yml");
                                PlayerDataConfigurationFile3.save(PlayerDataFile2);
                                return true;
                            }
                            catch (final IOException e9) {
                                return false;
                            }
                        }
                        catch (final Exception e11) {
                            return false;
                        }
                    }
                    return false;
                }
                return false;
            }
        }
    }
    
    public static boolean CheckConsoleScripts(String cmdline, final CommandSender sender, final String CommandTypedinConsole, final int lunghezza) {
        cmdline = cmdline.replace("$Script$", "");
        try {
            if (cmdline.startsWith("%else%")) {
                return true;
            }
            if (cmdline.startsWith("%if%") || cmdline.startsWith("%elseif%") || cmdline.startsWith("%while%")) {
                if (cmdline.startsWith("%while%")) {
                    cmdline = cmdline.replace("%while%", "");
                }
                else if (cmdline.startsWith("%elseif%")) {
                    cmdline = cmdline.replace("%elseif%", "");
                }
                else {
                    cmdline = cmdline.replace("%if%", "");
                }
                cmdline = ConsoleListener.ReplaceVariablesForConsole(cmdline, CommandTypedinConsole, lunghezza, ReplaceVariables.ReplaceExceptions.NORMAL_MODE);
                final ArrayList<String> ORstatments = new ArrayList<String>();
                if (cmdline.split("<or>").length > 1) {
                    String[] split;
                    for (int length = (split = cmdline.split("<or>")).length, i = 0; i < length; ++i) {
                        final String s = split[i];
                        ORstatments.add(s);
                    }
                }
                else {
                    ORstatments.add(cmdline);
                }
                for (final String orString : ORstatments) {
                    final ArrayList<String> ANDstatments = new ArrayList<String>();
                    int AND_TRUE_RESULTS = 0;
                    if (orString.split("<and>").length > 1) {
                        String[] split2;
                        for (int length2 = (split2 = orString.split("<and>")).length, j = 0; j < length2; ++j) {
                            final String s2 = split2[j];
                            ANDstatments.add(s2);
                        }
                    }
                    else {
                        ANDstatments.add(orString);
                    }
                    for (final String st : ANDstatments) {
                        if (st.contains("HasPermission==")) {
                            ++AND_TRUE_RESULTS;
                        }
                        else if (st.contains(".args.length>")) {
                            final String a = st.split(".args.length>")[0];
                            int b = 0;
                            try {
                                b = Integer.valueOf(st.split(".args.length>")[1]);
                            }
                            catch (final Exception ex) {}
                            if (a.split(" ").length <= b) {
                                continue;
                            }
                            ++AND_TRUE_RESULTS;
                        }
                        else if (st.contains(".string.length>")) {
                            final String a = st.split(".string.length>")[0];
                            int b = 0;
                            try {
                                b = Integer.valueOf(st.split(".string.length>")[1]);
                            }
                            catch (final Exception ex2) {}
                            if (a.length() <= b) {
                                continue;
                            }
                            ++AND_TRUE_RESULTS;
                        }
                        else if (st.contains(".string.length<")) {
                            final String a = st.split(".string.length<")[0];
                            int b = 0;
                            try {
                                b = Integer.valueOf(st.split(".string.length<")[1]);
                            }
                            catch (final Exception ex3) {}
                            if (a.length() >= b) {
                                continue;
                            }
                            ++AND_TRUE_RESULTS;
                        }
                        else if (st.contains("<=")) {
                            Double v1 = 0.0;
                            Double v2 = 0.0;
                            try {
                                v1 = Double.valueOf(st.split("<=")[0]);
                            }
                            catch (final NumberFormatException e) {
                                e.printStackTrace();
                            }
                            try {
                                v2 = Double.valueOf(st.split("<=")[1]);
                            }
                            catch (final NumberFormatException e) {
                                e.printStackTrace();
                            }
                            if (v1 > v2) {
                                continue;
                            }
                            ++AND_TRUE_RESULTS;
                        }
                        else if (st.contains(">=")) {
                            Double v1 = 0.0;
                            Double v2 = 0.0;
                            try {
                                v1 = Double.valueOf(st.split(">=")[0]);
                            }
                            catch (final NumberFormatException e) {
                                v1 = 0.0;
                            }
                            try {
                                v2 = Double.valueOf(st.split(">=")[1]);
                            }
                            catch (final NumberFormatException e) {
                                v2 = 0.0;
                            }
                            if (v1 < v2) {
                                continue;
                            }
                            ++AND_TRUE_RESULTS;
                        }
                        else if (st.contains(">")) {
                            Double v1 = 0.0;
                            Double v2 = 0.0;
                            try {
                                v1 = Double.valueOf(st.split(">")[0]);
                            }
                            catch (final NumberFormatException e) {
                                v1 = 0.0;
                            }
                            try {
                                v2 = Double.valueOf(st.split(">")[1]);
                            }
                            catch (final NumberFormatException e) {
                                v2 = 0.0;
                            }
                            if (v1 <= v2) {
                                continue;
                            }
                            ++AND_TRUE_RESULTS;
                        }
                        else if (st.contains("<")) {
                            Double v1 = 0.0;
                            Double v2 = 0.0;
                            try {
                                v1 = Double.valueOf(st.split("<")[0]);
                            }
                            catch (final NumberFormatException e) {
                                v1 = 0.0;
                            }
                            try {
                                v2 = Double.valueOf(st.split("<")[1]);
                            }
                            catch (final NumberFormatException e) {
                                v2 = 0.0;
                            }
                            if (v1 >= v2) {
                                continue;
                            }
                            ++AND_TRUE_RESULTS;
                        }
                        else if (st.contains("==")) {
                            if (!st.split("==")[0].equalsIgnoreCase(st.split("==")[1])) {
                                continue;
                            }
                            ++AND_TRUE_RESULTS;
                        }
                        else if (st.contains("!=")) {
                            if (st.split("!=")[0].equalsIgnoreCase(st.split("!=")[1])) {
                                continue;
                            }
                            ++AND_TRUE_RESULTS;
                        }
                        else {
                            if (!st.contains(".contains=") || !st.split(".contains=")[0].contains(st.split(".contains=")[1])) {
                                continue;
                            }
                            ++AND_TRUE_RESULTS;
                        }
                    }
                    if (AND_TRUE_RESULTS >= ANDstatments.size()) {
                        return true;
                    }
                }
                return false;
            }
            if (cmdline.startsWith("%PlayerData%") || cmdline.startsWith("%PlayerDataFor%")) {
                return CheckPlayerData(cmdline, null, CommandTypedinConsole, lunghezza, "CONSOLE");
            }
            return cmdline.startsWith("%Variable%") && CheckVariables(cmdline, null, CommandTypedinConsole, lunghezza);
        }
        catch (final Exception e2) {
            e2.printStackTrace();
            return false;
        }
    }
    
    public static HashMap<String, String> TempVariable(String cmdline, final Player player, final String CommandTypedinChat, final int lunghezza, final HashMap<String, String> tempvariables) {
        final String cmdlineNoReplace;
        cmdline = (cmdlineNoReplace = cmdline.replaceFirst("%TempVariable%", ""));
        cmdline = ReplaceVariables.Replace(player, cmdline, CommandTypedinChat, ReplaceVariables.ReplaceExceptions.NORMAL_MODE, lunghezza, true);
        if (cmdline.contains("=")) {
            if (cmdline.split("=").length > 0) {
                final String v1 = cmdline.split("=")[0];
                String v2 = cmdline.split("=")[1];
                if (v2.startsWith("[Replace]")) {
                    v2 = cmdlineNoReplace.split("=")[1];
                    v2 = v2.replace("[Replace]", "");
                    v2 = ReplaceVariables.Replace(player, v2, CommandTypedinChat, ReplaceVariables.ReplaceExceptions.NO_PLACEHOLDER_API, lunghezza, true);
                    v2 = ReplaceVariables.ReplaceTemporaryVariables(v2, tempvariables);
                    v2 = ReplaceVariables.Replace(player, v2, CommandTypedinChat, ReplaceVariables.ReplaceExceptions.ONLY_PLACEHOLDER_API, lunghezza, true);
                    tempvariables.put(v1, v2);
                }
                else if (v2.startsWith("[TempVarFirst]")) {
                    v2 = cmdlineNoReplace.split("=")[1];
                    v2 = v2.replace("[TempVarFirst]", "");
                    v2 = ReplaceVariables.ReplaceTemporaryVariables(v2, tempvariables);
                    v2 = ReplaceVariables.Replace(player, v2, CommandTypedinChat, ReplaceVariables.ReplaceExceptions.NORMAL_MODE, lunghezza, true);
                    tempvariables.put(v1, v2);
                }
                else if (tempvariables.containsKey(v2)) {
                    tempvariables.put(v1, tempvariables.get(v2));
                }
                else {
                    tempvariables.put(v1, v2);
                }
            }
        }
        else if (cmdline.contains("-") || cmdline.contains("+") || cmdline.contains("*") || cmdline.contains("/")) {
            String Operation_to_do = "\\+";
            if (cmdline.contains("+")) {
                Operation_to_do = "\\+";
            }
            else if (cmdline.contains("-")) {
                Operation_to_do = "\\-";
            }
            else if (cmdline.contains("*")) {
                Operation_to_do = "\\*";
            }
            else if (cmdline.contains("/")) {
                Operation_to_do = "/";
            }
            if (cmdline.split(Operation_to_do).length > 0) {
                final String sv1 = cmdline.split(Operation_to_do)[0];
                final String sv2 = cmdline.split(Operation_to_do)[1];
                Double v3 = 0.0;
                Double v4 = 0.0;
                if (tempvariables.containsKey(sv1)) {
                    try {
                        v3 = Double.valueOf(tempvariables.get(sv1));
                    }
                    catch (final NumberFormatException e) {
                        v3 = 0.0;
                        ScriptSystem.log.info("[MyCmd] Var1 in TempVariable at the line " + cmdline + " can't be get as a number");
                    }
                }
                if (tempvariables.containsKey(sv2)) {
                    try {
                        v4 = Double.valueOf(tempvariables.get(sv2));
                    }
                    catch (final NumberFormatException e) {
                        v4 = 0.0;
                    }
                }
                else {
                    try {
                        v4 = Double.valueOf(cmdline.split(Operation_to_do)[1]);
                    }
                    catch (final NumberFormatException e) {
                        v4 = 0.0;
                        ScriptSystem.log.info("[MyCmd] Var2 in TempVariable at the line " + cmdline + " can't be get as a number");
                    }
                }
                try {
                    String toSave = "";
                    if (Operation_to_do.equals("\\+")) {
                        v4 += v3;
                    }
                    else if (Operation_to_do.equals("\\-")) {
                        v4 = v3 - v4;
                        if (v4 < 0.0) {
                            v4 = 0.0;
                        }
                    }
                    else if (Operation_to_do.equals("\\*")) {
                        v4 *= v3;
                    }
                    else if (Operation_to_do.equals("/")) {
                        v4 = v3 / v4;
                    }
                    if (v4 % 1.0 == 0.0) {
                        toSave = String.valueOf(v4.longValue());
                    }
                    else {
                        toSave = String.valueOf(v4);
                    }
                    tempvariables.put(sv1, toSave);
                }
                catch (final NumberFormatException e) {
                    ScriptSystem.log.info("[MyCmd] One TempVariable in the line " + cmdline + " can't be get as a number");
                }
            }
        }
        else if (cmdline.contains(".tolowercase")) {
            final String v1 = cmdline.split(".tolowercase")[0];
            String content = "";
            if (tempvariables.containsKey(v1)) {
                content = tempvariables.get(v1).toLowerCase();
            }
            tempvariables.put(v1, content);
        }
        return tempvariables;
    }
}
