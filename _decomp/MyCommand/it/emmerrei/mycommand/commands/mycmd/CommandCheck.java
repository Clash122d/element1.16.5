// 
// Decompiled by Procyon v0.6.0
// 

package it.emmerrei.mycommand.commands.mycmd;

import java.util.Iterator;
import it.emmerrei.mycommand.utilities.enums.CommandExecutionMode;
import java.util.List;
import it.emmerrei.mycommand.utilities.enums.CommandsType;
import it.emmerrei.mycommand.MyCommand;
import it.emmerrei.mycommand.LoadCommands;
import it.emmerrei.mycommand.execute.types.RawText;
import it.emmerrei.mycommand.utilities.ReplaceVariables;
import it.emmerrei.mycommand.Main;
import org.bukkit.entity.Player;
import org.bukkit.command.CommandSender;

public class CommandCheck
{
    public static boolean Run(final CommandSender sender, final String[] args) {
        Player player = null;
        if (sender instanceof Player) {
            player = (Player)sender;
        }
        if (args.length == 1 && args[0].equalsIgnoreCase("check")) {
            sender.sendMessage("§8* §bChecking command §3name§9/§3id §9[§cNO ID§9] §8*");
            sender.sendMessage("|");
            sender.sendMessage("| §eExample of use §6:");
            sender.sendMessage("|");
            if (Main.RUNNING_ON_SPIGOT && player != null) {
                RawText.sendRaw(player, "| §3/§bmycmd check §3<number_id> §9or §3/§bmycmd check §3<command_name>;&0[&e*&0]$random_colorClick to suggest the command.\n&a Click and then press TAB\n&a to show all the avalaible commands.;/mycmd check ", ReplaceVariables.ReplaceExceptions.ONLY_COLORCODE, true, true);
            }
            else {
                sender.sendMessage("| §3/§bmycmd check §3<number_id> §9or §3/§bmycmd check §3<command_name>");
            }
            sender.sendMessage("|");
            sender.sendMessage("| §9become §3/§bmycmd check §31 §9or §3/§bmycmd check §3my_warp");
            sender.sendMessage("|");
            return false;
        }
        String IDName = "";
        for (int x = 1; x < args.length; ++x) {
            if (x == 1) {
                IDName = args[x];
            }
            else {
                IDName = String.valueOf(IDName) + " " + args[x];
            }
        }
        sender.sendMessage("§8* §bChecking command §3name§9/§3id §9[§e" + IDName + "§9] §8*");
        for (final MyCommand mycmd : LoadCommands.Plugin_Commands) {
            int tryint = 0;
            try {
                tryint = Integer.valueOf(IDName);
            }
            catch (final NumberFormatException ex) {}
            if (mycmd.getPosition() == tryint || mycmd.getName().equalsIgnoreCase(IDName)) {
                if (Main.RUNNING_ON_SPIGOT && player != null) {
                    RawText.sendRaw(player, "§b+------------§0[§eClick for edit§0]§b------------;&0[&e*&0]&cClick here for suggest\n&c the command in the chat.\n Then press TAB for suggest the\n lines to edit;/mycmd-edit " + mycmd.getName() + " ", ReplaceVariables.ReplaceExceptions.ONLY_COLORCODE, true, true);
                }
                else {
                    sender.sendMessage("§b+----------------------------------------");
                }
                sender.sendMessage("§b| §rSource §8:§b " + mycmd.getFileName());
                sender.sendMessage("§b| §rID §8:§b " + mycmd.getPosition() + " §8|§r Name §8:§b " + mycmd.getName());
                sender.sendMessage("§b| §rExecute for §8:§b " + mycmd.getExecuteFor().getName());
                if (mycmd.getCommand() == null) {
                    sender.sendMessage("§b| §rCommand §8:§r §4null");
                }
                else if (Main.RUNNING_ON_SPIGOT && player != null) {
                    RawText.sendRaw(player, "§b| §rCommand §8:§b " + mycmd.getCommand() + ";&0[&e*&0]&cClick here for suggest\n&c the command in the chat.;" + mycmd.getCommand(), ReplaceVariables.ReplaceExceptions.ONLY_COLORCODE, true, true);
                }
                else {
                    sender.sendMessage("§b| §rCommand §8:§b " + mycmd.getCommand());
                }
                if (mycmd.hasOverlay()) {
                    sender.sendMessage("§b| §rType(s) §8:§r (" + mycmd.getTypes().size() + ") §d(Overlay active)");
                }
                else {
                    sender.sendMessage("§b| §rType(s) §8:§r (" + mycmd.getTypes().size() + ")");
                }
                for (final CommandsType ct : mycmd.getTypes()) {
                    sender.sendMessage(" §b - §7 " + ct.toString());
                }
                sender.sendMessage("§b| §rText line(s) §8:§r (" + mycmd.getText().size() + ")");
                for (final String s : mycmd.getText()) {
                    sender.sendMessage(" §b - §7 " + s);
                }
                sender.sendMessage("§b| §rCommand(s) to run (Runcmd) §8:§r (" + mycmd.getCommandsToRun().size() + ")");
                for (final String s : mycmd.getCommandsToRun()) {
                    sender.sendMessage(" §b - §7 " + s);
                }
                if (mycmd.getExtraFieldsString().containsKey("require_all_arguments")) {
                    sender.sendMessage("§b| §rRequire all arguments §8:§d " + mycmd.getExtraFieldsString().get("require_all_arguments"));
                }
                if (mycmd.getRequiredArgs() > 0) {
                    sender.sendMessage("§b| §rRequired arguments §8:§d " + mycmd.getRequiredArgs());
                }
                if (mycmd.getExtraFieldsString().containsKey("cooldown")) {
                    sender.sendMessage("§b| §rCooldown §8:§e " + mycmd.getExtraFieldsString().get("cooldown") + " (sec)");
                }
                if (mycmd.getExtraFieldsString().containsKey("warmup")) {
                    sender.sendMessage("§b| §rWarmUp §8:§e " + mycmd.getExtraFieldsString().get("warmup") + " (sec)");
                }
                sender.sendMessage("§b| §rCost         §8:§6 " + mycmd.getCost() + " §e$");
                String SecOrTicks = " §3(Sec)";
                Long delay = mycmd.getDelayinSec();
                if (mycmd.getExtraFieldsString().containsKey("delaytimer_format")) {
                    if (mycmd.getExtraFieldsString().get("delaytimer_format").equalsIgnoreCase("TICKS")) {
                        SecOrTicks = " §9(Ticks)";
                    }
                    else {
                        delay /= 20L;
                    }
                }
                else {
                    delay /= 20L;
                }
                sender.sendMessage("§b| §rDelaytimer   §8:§r " + delay + SecOrTicks);
                if (mycmd.getErrorMessage() == null) {
                    sender.sendMessage("§b| §rError message§8:§r None");
                }
                else {
                    sender.sendMessage("§b| §rError message§8:§d " + mycmd.getErrorMessage());
                }
                if (mycmd.getExtraFieldsString().containsKey("success-message")) {
                    sender.sendMessage("§b| §rSuccess message §8:§d " + mycmd.getExtraFieldsString().get("success-message"));
                }
                if (mycmd.getItemCost() == null) {
                    sender.sendMessage("§b| §rItem cost    §8:§r None");
                }
                else {
                    sender.sendMessage("§b| §rItem cost    §8:§e " + mycmd.getItemCost());
                }
                if (mycmd.getPermissionRequired()) {
                    sender.sendMessage("§b| §rPermission Required §8:§a Yes §8(§d" + mycmd.getPermissionRequired() + "§8)");
                }
                else {
                    sender.sendMessage("§b| §rPermission Required §8:§6 No §8(§d" + mycmd.getPermissionRequired() + "§8)");
                }
                if (mycmd.getPermissionRequired()) {
                    sender.sendMessage("§b| §rPermission Node §8:§r " + mycmd.getPermissionNode());
                    sender.sendMessage("§b| §rPermission Error§8:§r " + mycmd.getPermissionErrorMessage());
                }
                if (mycmd.isRegistered()) {
                    sender.sendMessage("§b| §rRegistered (Real Command) §8:§d true");
                    sender.sendMessage("§b| §rTAB Completions Args §8:§r (" + mycmd.getTabCompletions().size() + ")");
                    for (final int i : mycmd.getTabCompletions().keySet()) {
                        sender.sendMessage("§eLine " + i);
                        for (final String s2 : mycmd.getTabCompletions().get(i)) {
                            sender.sendMessage(" §b - §7 " + s2);
                        }
                    }
                }
                else {
                    sender.sendMessage("§b| §rRegistered (Real Command) §8:§d false");
                }
                if (mycmd.getTypes() == null) {
                    sender.sendMessage("§b| §cWarning : You command type is empty or missing!");
                    return false;
                }
                if (mycmd.getExtraFieldsStringList().containsKey("allowed_wg_regions")) {
                    sender.sendMessage("§b| §rAllowed WG Region §8:§r (" + mycmd.getExtraFieldsStringList().get("allowed_wg_regions").size() + ")");
                    for (final String s3 : mycmd.getExtraFieldsStringList().get("allowed_wg_regions")) {
                        sender.sendMessage(" §b - §7 " + s3);
                    }
                }
                if (mycmd.getExtraFieldsStringList().containsKey("blocked_wg_regions")) {
                    sender.sendMessage("§b| §rBlocked WG Region §8:§r (" + mycmd.getExtraFieldsStringList().get("blocked_wg_regions").size() + ")");
                    for (final String s3 : mycmd.getExtraFieldsStringList().get("blocked_wg_regions")) {
                        sender.sendMessage(" §b - §7 " + s3);
                    }
                }
                if (mycmd.getTypes().contains(CommandsType.CALL_URL)) {
                    if (mycmd.getExtraFieldsString().containsKey("url")) {
                        sender.sendMessage("§b| §rCalled Url §8:§e " + mycmd.getExtraFieldsString().get("url"));
                    }
                    if (mycmd.getExtraFieldsString().containsKey("get_output")) {
                        sender.sendMessage("§b| §rGet Output §8:§d " + mycmd.getExtraFieldsString().get("get_output"));
                    }
                    if (mycmd.getExtraFieldsString().containsKey("show_output_ingame")) {
                        sender.sendMessage("§b| §rShow inGame§8:§d " + mycmd.getExtraFieldsString().get("show_output_ingame"));
                    }
                    if (mycmd.getExtraFieldsString().containsKey("save_output_as")) {
                        sender.sendMessage("§b| §rSave output as§8:§e " + mycmd.getExtraFieldsString().get("save_output_as"));
                    }
                    if (mycmd.getExtraFieldsString().containsKey("user_agent")) {
                        sender.sendMessage("§b| §rUser agent§8:§e " + mycmd.getExtraFieldsString().get("user_agent"));
                    }
                    if (mycmd.getExtraFieldsString().containsKey("http_request_method")) {
                        sender.sendMessage("§b| §rRequest Method§8:§e " + mycmd.getExtraFieldsString().get("http_request_method"));
                    }
                    if (mycmd.getExtraFieldsString().containsKey("post_parameters")) {
                        sender.sendMessage("§b| §rPost Parameters§8:§e " + mycmd.getExtraFieldsString().get("post_parameters"));
                    }
                }
                if (mycmd.getTypes().contains(CommandsType.ICON_MENU)) {
                    sender.sendMessage("§b| §rIconMenu Title §8:§r " + mycmd.getIconmenuTitle());
                    if (mycmd.getExtraFieldsString().containsKey("iconmenu_type")) {
                        sender.sendMessage("§b| §rIconMenu Type §8:§r " + mycmd.getExtraFieldsString().get("iconmenu_type"));
                    }
                    else {
                        sender.sendMessage("§b| §rIconMenu Type §8:§c CHEST (default)");
                    }
                    if (mycmd.getExtraFieldsString().containsKey("iconmenu_mode")) {
                        sender.sendMessage("§b| §rIconMenu Mode §8:§r " + mycmd.getExtraFieldsString().get("iconmenu_mode"));
                    }
                    else {
                        sender.sendMessage("§b| §rIconMenu Type §8:§c NORMAL (default)");
                    }
                    sender.sendMessage("§b| §rIconMenu Size §8:§r " + mycmd.getIconmenuSize());
                    sender.sendMessage("§b| §rIconMenu Command(s) §8:§r (" + mycmd.getIconmenuCommands().size() + ")");
                    for (final String s3 : mycmd.getIconmenuCommands()) {
                        sender.sendMessage(" §b - §7 " + s3);
                    }
                    if (mycmd.getExtraFieldsString().containsKey("iconmenu_autofill")) {
                        sender.sendMessage("§b| §rIconMenu AutoFill Item §8:§r " + mycmd.getExtraFieldsString().get("iconmenu_autofill"));
                    }
                }
                else if (mycmd.getTypes().contains(CommandsType.SCOREBOARD)) {
                    sender.sendMessage("§b| §rScoreBoard Name §8:§r " + mycmd.getScoreboardName());
                    sender.sendMessage("§b| §rScoreBoard Text §8:§r (" + mycmd.getScoreboardText().size() + ")");
                    for (final String s3 : mycmd.getScoreboardText()) {
                        sender.sendMessage(" §b - §7 " + s3);
                    }
                    if (mycmd.getExtraFieldsString().containsKey("scoreboard_refresh_ticks")) {
                        sender.sendMessage("§b| §rscoreboard_refresh_ticks §8:§r " + mycmd.getExtraFieldsString().get("scoreboard_refresh_ticks") + " (ticks)");
                    }
                    else {
                        sender.sendMessage("§b| §rscoreboard_refresh_ticks §8:§c Not found");
                    }
                    if (mycmd.getExtraFieldsString().containsKey("scoreboard_rendertype")) {
                        sender.sendMessage("§b| §rscoreboard_rendertype §8:§r " + mycmd.getExtraFieldsString().get("scoreboard_rendertype"));
                    }
                    else {
                        sender.sendMessage("§b| §rscoreboard_rendertype §8:§c (Default) INTEGER");
                    }
                }
                else if (mycmd.getTypes().contains(CommandsType.BUNGEE_TP)) {
                    sender.sendMessage("§b| §rServer Name §8:§r " + mycmd.getBungeeServerName());
                }
                else if (mycmd.getTypes().contains(CommandsType.ALIAS)) {
                    sender.sendMessage("§b| §rAlias §8:§r " + mycmd.getAlias());
                }
                else if (mycmd.getTypes().contains(CommandsType.BAR_API_TEXT) || mycmd.getTypes().contains(CommandsType.BAR_API_BROADCAST_TEXT)) {
                    sender.sendMessage("§b| §rBarAPI --->");
                    if (mycmd.getExtraFieldsString().containsKey("bar_seconds")) {
                        sender.sendMessage("§b| §rSeconds §8:§r " + mycmd.getExtraFieldsString().get("bar_seconds"));
                    }
                    else {
                        sender.sendMessage("§b| §rSeconds §8:§c Not Found");
                    }
                    if (mycmd.getExtraFieldsString().containsKey("bar_percentage")) {
                        sender.sendMessage("§b| §rPercentage §8:§r " + mycmd.getExtraFieldsString().get("bar_percentage"));
                    }
                    else {
                        sender.sendMessage("§b| §rPercentage §8:§c Not Found");
                    }
                    if (mycmd.getExtraFieldsString().containsKey("bar_color")) {
                        sender.sendMessage("§b| §rBarColor §8:§r " + mycmd.getExtraFieldsString().get("bar_color"));
                    }
                    else {
                        sender.sendMessage("§b| §rBarColor §8:§c Not Found");
                    }
                    if (mycmd.getExtraFieldsString().containsKey("bar_style")) {
                        sender.sendMessage("§b| §rBarStyle §8:§r " + mycmd.getExtraFieldsString().get("bar_style"));
                    }
                    else {
                        sender.sendMessage("§b| §rBarStyle §8:§c Not Found");
                    }
                    if (mycmd.getExtraFieldsString().containsKey("bar_flag")) {
                        sender.sendMessage("§b| §rBarFlag §8:§r " + mycmd.getExtraFieldsString().get("bar_flag"));
                    }
                    else {
                        sender.sendMessage("§b| §rBarFlag §8:§c Not Found");
                    }
                }
                else if (mycmd.getTypes().contains(CommandsType.RUN_COMMAND_TASK)) {
                    if (mycmd.getExtraFieldsString().containsKey("task_run_immediately")) {
                        sender.sendMessage("§b| §rTask Run Immediately §8:§r " + mycmd.getExtraFieldsString().get("task_run_immediately"));
                    }
                    else {
                        sender.sendMessage("§b| §rTask Run Immediately §8:§c true");
                    }
                    if (mycmd.getExtraFieldsString().containsKey("task_run_when_offline")) {
                        sender.sendMessage("§b| §rTask Run When Offline §8:§r " + mycmd.getExtraFieldsString().get("task_run_when_offline"));
                    }
                    else {
                        sender.sendMessage("§b| §rTask Run When Offline §8:§c false");
                    }
                    if (mycmd.getExtraFieldsString().containsKey("task_repeat_every_sec")) {
                        sender.sendMessage("§b| §rTask Repeat every §8:§r " + mycmd.getExtraFieldsString().get("task_repeat_every_sec") + " (sec)");
                    }
                    else {
                        sender.sendMessage("§b| §rTask Repeat every §8:§c 5 (sec)");
                    }
                    if (mycmd.getExtraFieldsString().containsKey("task_run_n_times")) {
                        sender.sendMessage("§b| §rHow many times run the task (-1 = nolimit) §8:§r " + mycmd.getExtraFieldsString().get("task_repeat_every_sec") + " (times)");
                    }
                    else {
                        sender.sendMessage("§b| §rHow many times run the task §8:§c 3 (times)");
                    }
                    if (mycmd.getExtraFieldsString().containsKey("task_show_debug")) {
                        sender.sendMessage("§b| §rShow debug in console §8:§d " + mycmd.getExtraFieldsString().get("task_show_debug"));
                    }
                    else {
                        sender.sendMessage("§b| §rShow debug in console §8:§d true)");
                    }
                }
                else if (mycmd.getTypes().contains(CommandsType.BLOCK_PATTERN)) {
                    if (mycmd.getExtraFieldsStringList().containsKey("pattern")) {
                        sender.sendMessage("§b| §rBlock Pattern Materials§8:§r (" + mycmd.getExtraFieldsStringList().get("pattern_material").size() + ")");
                        for (final String s3 : mycmd.getExtraFieldsStringList().get("pattern_material")) {
                            sender.sendMessage(" §b - §7 " + s3);
                        }
                    }
                    if (mycmd.getExtraFieldsStringList().containsKey("pattern")) {
                        sender.sendMessage("§b| §rPattern §8:§r (" + mycmd.getExtraFieldsStringList().get("pattern").size() + ")");
                        for (final String s3 : mycmd.getExtraFieldsStringList().get("pattern")) {
                            sender.sendMessage(" §b - §7 " + s3);
                        }
                    }
                }
                if (!mycmd.getExecuteMode().equals(CommandExecutionMode.NORMAL)) {
                    sender.sendMessage("§b| §rExecutionMode §8:§d " + mycmd.getExecuteMode());
                }
                if (!mycmd.getAllowedWorlds().isEmpty()) {
                    sender.sendMessage("§b| §rAllowed worlds §8:§r (" + mycmd.getAllowedWorlds().size() + ")");
                    for (final String s3 : mycmd.getAllowedWorlds()) {
                        sender.sendMessage(" §b - §7 " + s3);
                    }
                }
                return true;
            }
        }
        sender.sendMessage(" §cNo command found with this ID.");
        sender.sendMessage("> §9Example of use §3:");
        sender.sendMessage(" §3/§bmycmd check §3<number_id> §9or §3/§bmycmd check §3<command_name>");
        return false;
    }
}
