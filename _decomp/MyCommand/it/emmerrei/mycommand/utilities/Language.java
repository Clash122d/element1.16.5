// 
// Decompiled by Procyon v0.6.0
// 

package it.emmerrei.mycommand.utilities;

import it.emmerrei.mycommand.Main;
import java.util.logging.Logger;

public class Language
{
    static Logger log;
    public static String CHAT_PREFIX;
    public static String ECONOMY_COST;
    public static String ECONOMY_NO_MONEY;
    public static String DEBUG_EXECUTE;
    public static String COMMAND_ARGS_LINE1;
    public static String COMMAND_ARGS_LINE2;
    public static String ITEM_NOSET;
    public static String NO_PERMISSIONS;
    public static String SIGN_REMOVED;
    public static String SIGN_EMPTY;
    public static String SIGN_CREATED;
    public static String BLOCK_REMOVED;
    public static String BLOCK_DELAY;
    public static String NPCS_DELAY;
    public static String NPCS_NO_COMMAND;
    public static String HOLOGRAM_DELAY;
    public static String INTERACTION_DELAY;
    public static String WARMUP1;
    public static String WARMUP2;
    public static String WARMUP3;
    public static String COOLDOWN1;
    public static String COOLDOWN2;
    public static String RUN_AS_CONSOLE_MESSAGE;
    public static String DENY_CONSOLE_EXECUTION;
    public static String PLAYERDATA_ERROR_MESSAGE;
    public static String CHARACTERS_NOT_ALLOWED;
    public static String TIME_DAYS;
    public static String TIME_DAY;
    public static String TIME_SECONDS;
    public static String TIME_SECOND;
    public static String TIME_HOURS;
    public static String TIME_HOUR;
    public static String TIME_MINUTES;
    public static String TIME_MINUTE;
    public static String SKIPPED_EXECUTE_MODE;
    public static String BROADCAST_RADIUS_NOT_FOUND;
    
    static {
        Language.log = Logger.getLogger("Minecraft");
        Language.CHAT_PREFIX = "§7MyCmd§8>§r";
        Language.ECONOMY_COST = " This command cost %s New Balance %s";
        Language.ECONOMY_NO_MONEY = " You need %s$ for run this command.";
        Language.DEBUG_EXECUTE = " Execute: ";
        Language.COMMAND_ARGS_LINE1 = "Not enough arguments... You typed ";
        Language.COMMAND_ARGS_LINE2 = "-> Output command(s) :";
        Language.ITEM_NOSET = " There are no command(s) on this item";
        Language.NO_PERMISSIONS = " &cYou can't do that. Insufficent permissions.";
        Language.SIGN_REMOVED = " Sign removed!.";
        Language.SIGN_EMPTY = "All lines are empty.";
        Language.SIGN_CREATED = "§aSign created! §2Check /mycmd-signset for more options.";
        Language.BLOCK_REMOVED = " Block removed!.";
        Language.BLOCK_DELAY = "You can interact again with this block in %ss";
        Language.NPCS_DELAY = "§cYou must wait %s seconds for re-interact with that";
        Language.NPCS_NO_COMMAND = "§cThis NPC doesn't have command(s) to execute.";
        Language.HOLOGRAM_DELAY = "§cYou can interact again with this hologram in %ss";
        Language.INTERACTION_DELAY = "&cYou must wait %s seconds for re-interact with that";
        Language.WARMUP1 = "§6The command will be performed in §e%s §6seconds";
        Language.WARMUP2 = "§aYou have bypassed the warmup";
        Language.WARMUP3 = "§cYou're already warming up for this command. Wait §4%s§c seconds more";
        Language.COOLDOWN1 = "§cWait $days$hours$minutes$seconds before you can use this command again";
        Language.COOLDOWN2 = "§cYou have bypassed the cooldown on this command";
        Language.RUN_AS_CONSOLE_MESSAGE = "§aCheck the console for the output.";
        Language.DENY_CONSOLE_EXECUTION = "§cYou can't run this command from the console";
        Language.PLAYERDATA_ERROR_MESSAGE = "NoData";
        Language.CHARACTERS_NOT_ALLOWED = "§cYour input contains not allowed characters.";
        Language.TIME_DAYS = "days";
        Language.TIME_DAY = "day";
        Language.TIME_SECONDS = "seconds";
        Language.TIME_SECOND = "second";
        Language.TIME_HOURS = "hours";
        Language.TIME_HOUR = "hour";
        Language.TIME_MINUTES = "minutes";
        Language.TIME_MINUTE = "minute";
        Language.SKIPPED_EXECUTE_MODE = "§eYou've skipped the command execution mode check.";
        Language.BROADCAST_RADIUS_NOT_FOUND = "§cNo one received this message";
    }
    
    public static void Load() {
        try {
            Language.CHAT_PREFIX = Main.instance.languageconfig.getString("LANGUAGE.PREFIX").replace("&", "§");
            Language.ECONOMY_COST = Main.instance.languageconfig.getString("LANGUAGE.ECONOMY_COST").replace("&", "§");
            Language.ECONOMY_NO_MONEY = Main.instance.languageconfig.getString("LANGUAGE.ECONOMY_NO_MONEY").replace("&", "§");
            Language.DEBUG_EXECUTE = Main.instance.languageconfig.getString("LANGUAGE.DEBUG_EXECUTE").replace("&", "§");
            Language.COMMAND_ARGS_LINE1 = Main.instance.languageconfig.getString("LANGUAGE.COMMAND_ARGS_LINE1").replace("&", "§");
            Language.COMMAND_ARGS_LINE2 = Main.instance.languageconfig.getString("LANGUAGE.COMMAND_ARGS_LINE2").replace("&", "§");
            Language.ITEM_NOSET = Main.instance.languageconfig.getString("LANGUAGE.ITEM_NOSET").replace("&", "§");
            Language.NO_PERMISSIONS = Main.instance.languageconfig.getString("LANGUAGE.NO_PERMISSIONS").replace("&", "§");
            Language.SIGN_REMOVED = Main.instance.languageconfig.getString("LANGUAGE.SIGN_REMOVED").replace("&", "§");
            Language.SIGN_EMPTY = Main.instance.languageconfig.getString("LANGUAGE.SIGN_EMPTY").replace("&", "§");
            if (Main.instance.languageconfig.isSet("LANGUAGE.SIGN_CREATED")) {
                Language.SIGN_CREATED = Main.instance.languageconfig.getString("LANGUAGE.SIGN_CREATED").replace("&", "§");
            }
            Language.BLOCK_REMOVED = Main.instance.languageconfig.getString("LANGUAGE.BLOCK_REMOVED").replace("&", "§");
            Language.BLOCK_DELAY = Main.instance.languageconfig.getString("LANGUAGE.BLOCK_DELAY").replace("&", "§");
            if (Main.instance.languageconfig.isSet("LANGUAGE.NPCS_DELAY")) {
                Language.NPCS_DELAY = Main.instance.languageconfig.getString("LANGUAGE.NPCS_DELAY").replace("&", "§");
            }
            if (Main.instance.languageconfig.isSet("LANGUAGE.NPCS_NO_COMMAND")) {
                Language.NPCS_NO_COMMAND = Main.instance.languageconfig.getString("LANGUAGE.NPCS_NO_COMMAND").replace("&", "§");
            }
            if (Main.instance.languageconfig.isSet("LANGUAGE.INTERACTION_DELAY")) {
                Language.INTERACTION_DELAY = Main.instance.languageconfig.getString("LANGUAGE.INTERACTION_DELAY").replace("&", "§");
            }
            if (Main.instance.languageconfig.isSet("LANGUAGE.HOLOGRAM_DELAY")) {
                Language.HOLOGRAM_DELAY = Main.instance.languageconfig.getString("LANGUAGE.HOLOGRAM_DELAY").replace("&", "§");
            }
            Language.WARMUP1 = Main.instance.languageconfig.getString("LANGUAGE.WARMUP1").replace("&", "§");
            Language.WARMUP2 = Main.instance.languageconfig.getString("LANGUAGE.WARMUP2").replace("&", "§");
            Language.WARMUP3 = Main.instance.languageconfig.getString("LANGUAGE.WARMUP3").replace("&", "§");
            Language.COOLDOWN1 = Main.instance.languageconfig.getString("LANGUAGE.COOLDOWN1").replace("&", "§");
            Language.COOLDOWN2 = Main.instance.languageconfig.getString("LANGUAGE.COOLDOWN2").replace("&", "§");
            if (Main.instance.languageconfig.isSet("LANGUAGE.RUN_AS_CONSOLE_MESSAGE")) {
                Language.RUN_AS_CONSOLE_MESSAGE = Main.instance.languageconfig.getString("LANGUAGE.RUN_AS_CONSOLE_MESSAGE").replace("&", "§");
            }
            if (Main.instance.languageconfig.isSet("LANGUAGE.PLAYERDATA_ERROR_MESSAGE")) {
                Language.PLAYERDATA_ERROR_MESSAGE = Main.instance.languageconfig.getString("LANGUAGE.PLAYERDATA_ERROR_MESSAGE").replace("&", "§");
            }
            if (Main.instance.languageconfig.isSet("LANGUAGE.CHARACTERS_NOT_ALLOWED")) {
                Language.CHARACTERS_NOT_ALLOWED = Main.instance.languageconfig.getString("LANGUAGE.CHARACTERS_NOT_ALLOWED").replace("&", "§");
            }
            if (Main.instance.languageconfig.isSet("LANGUAGE.TIME_DAYS")) {
                Language.TIME_DAYS = Main.instance.languageconfig.getString("LANGUAGE.TIME_DAYS").replace("&", "§");
            }
            if (Main.instance.languageconfig.isSet("LANGUAGE.TIME_DAY")) {
                Language.TIME_DAY = Main.instance.languageconfig.getString("LANGUAGE.TIME_DAY").replace("&", "§");
            }
            if (Main.instance.languageconfig.isSet("LANGUAGE.TIME_SECONDS")) {
                Language.TIME_SECONDS = Main.instance.languageconfig.getString("LANGUAGE.TIME_SECONDS").replace("&", "§");
            }
            if (Main.instance.languageconfig.isSet("LANGUAGE.TIME_SECOND")) {
                Language.TIME_SECOND = Main.instance.languageconfig.getString("LANGUAGE.TIME_SECOND").replace("&", "§");
            }
            if (Main.instance.languageconfig.isSet("LANGUAGE.TIME_HOURS")) {
                Language.TIME_HOURS = Main.instance.languageconfig.getString("LANGUAGE.TIME_HOURS").replace("&", "§");
            }
            if (Main.instance.languageconfig.isSet("LANGUAGE.TIME_HOUR")) {
                Language.TIME_HOUR = Main.instance.languageconfig.getString("LANGUAGE.TIME_HOUR").replace("&", "§");
            }
            if (Main.instance.languageconfig.isSet("LANGUAGE.TIME_MINUTES")) {
                Language.TIME_MINUTES = Main.instance.languageconfig.getString("LANGUAGE.TIME_MINUTES").replace("&", "§");
            }
            if (Main.instance.languageconfig.isSet("LANGUAGE.TIME_MINUTE")) {
                Language.TIME_MINUTE = Main.instance.languageconfig.getString("LANGUAGE.TIME_MINUTE").replace("&", "§");
            }
            if (Main.instance.languageconfig.isSet("LANGUAGE.DENY_CONSOLE_EXECUTION")) {
                Language.DENY_CONSOLE_EXECUTION = Main.instance.languageconfig.getString("LANGUAGE.DENY_CONSOLE_EXECUTION").replace("&", "§");
            }
            if (Main.instance.languageconfig.isSet("LANGUAGE.SKIPPED_EXECUTE_MODE")) {
                Language.SKIPPED_EXECUTE_MODE = Main.instance.languageconfig.getString("LANGUAGE.SKIPPED_EXECUTE_MODE").replace("&", "§");
            }
            if (Main.instance.languageconfig.isSet("LANGUAGE.BROADCAST_RADIUS_NOT_FOUND")) {
                Language.BROADCAST_RADIUS_NOT_FOUND = Main.instance.languageconfig.getString("LANGUAGE.BROADCAST_RADIUS_NOT_FOUND").replace("&", "§");
            }
        }
        catch (final Exception e) {
            Language.log.info("= An error occurred while initializing the language.yml file");
        }
    }
}
