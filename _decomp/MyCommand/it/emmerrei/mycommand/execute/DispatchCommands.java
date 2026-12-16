// 
// Decompiled by Procyon v0.6.0
// 

package it.emmerrei.mycommand.execute;

import it.emmerrei.mycommand.listener.PluginMessageEvent;
import it.emmerrei.mycommand.execute.types.RawText;
import it.emmerrei.mycommand.utilities.CustomLogger;
import it.emmerrei.mycommand.utilities.PlayerOptionsFeatures;
import org.bukkit.plugin.Plugin;
import org.bukkit.configuration.file.FileConfiguration;
import it.emmerrei.mycommand.utilities.ScriptSystem;
import java.util.Iterator;
import it.emmerrei.mycommand.execute.types.TeleportCommand;
import it.emmerrei.mycommand.execute.types.Title;
import it.emmerrei.mycommand.listener.ChatListener;
import org.bukkit.command.CommandSender;
import it.emmerrei.mycommand.execute.types.Leaderboard;
import it.emmerrei.mycommand.execute.types.BlockPattern;
import it.emmerrei.mycommand.execute.types.AliasType;
import it.emmerrei.mycommand.execute.types.Tasks;
import it.emmerrei.mycommand.execute.types.BungeeCord;
import it.emmerrei.mycommand.execute.types.Book;
import it.emmerrei.mycommand.execute.types.ScoreBoard;
import it.emmerrei.mycommand.utilities.MerchantShop;
import it.emmerrei.mycommand.signmenu.SendSignMenu;
import it.emmerrei.mycommand.utilities.anvilgui.CreateAndOpen;
import it.emmerrei.mycommand.execute.types.MakeIconMenu;
import it.emmerrei.mycommand.execute.types.ExpBar;
import it.emmerrei.mycommand.execute.types.BarAPIFeatures;
import it.emmerrei.mycommand.utilities.JavaHttpURLConnection;
import it.emmerrei.mycommand.utilities.HolographicFeatures;
import org.bukkit.Bukkit;
import it.emmerrei.mycommand.execute.types.DispatchText;
import it.emmerrei.mycommand.Main;
import java.util.HashMap;
import it.emmerrei.mycommand.execute.types.WarmupsAndCooldowns;
import it.emmerrei.mycommand.utilities.enums.CommandsType;
import it.emmerrei.mycommand.utilities.Language;
import it.emmerrei.mycommand.utilities.ReplaceVariables;
import it.emmerrei.mycommand.utilities.enums.CommandExecutionMode;
import it.emmerrei.mycommand.utilities.CustomRegion;
import java.util.List;
import it.emmerrei.mycommand.MyCommand;
import org.bukkit.entity.Player;
import java.util.ArrayList;
import java.util.logging.Logger;

public class DispatchCommands
{
    static Logger log;
    public static ArrayList<Player> OppedPlayers;
    
    static {
        DispatchCommands.log = Logger.getLogger("Minecraft");
        DispatchCommands.OppedPlayers = new ArrayList<Player>();
    }
    
    public static void ExecuteMyCommandCommands(final Player player, final MyCommand command, final String PlayerTypedCommand, final String EventGetMessage, final int lunghezza) {
        if (!CheckCommandPermissions.Check(player, command)) {
            return;
        }
        if (!CheckRegexFilter.Check(player, command, EventGetMessage, PlayerTypedCommand)) {
            return;
        }
        if (!command.getAllowedWorlds().isEmpty() && !CheckCommandWorld.Check(command, player)) {
            return;
        }
        if (command.getExtraFieldsStringList().containsKey("allowed_mycmd_regions") && !CustomRegion.inAllowedRegionFromList(command.getExtraFieldsStringList().get("allowed_mycmd_regions"), player, command.getErrorMessage())) {
            return;
        }
        if (command.getExtraFieldsStringList().containsKey("blocked_wg_regions") && !CheckWGRegion.isInaBlockedRegion(command.getExtraFieldsStringList().get("blocked_wg_regions"), player, command.getErrorMessage())) {
            return;
        }
        if (command.getExtraFieldsStringList().containsKey("allowed_wg_regions") && !CheckWGRegion.isInAllowedRegion(command.getExtraFieldsStringList().get("allowed_wg_regions"), player, command.getErrorMessage())) {
            return;
        }
        if (!command.getExecuteMode().equals(CommandExecutionMode.NORMAL) && !CheckExecutionMode.Check(command, player)) {
            return;
        }
        ReplaceVariables.ReplaceExceptions PLACEHOLDERS_REPLACE_MODE = ReplaceVariables.ReplaceExceptions.NORMAL_MODE;
        if (command.getExtraFieldsString().containsKey("placeholders_replace_mode")) {
            final String mode = command.getExtraFieldsString().get("placeholders_replace_mode");
            if (mode.equalsIgnoreCase("ONLY_ARGUMENTS")) {
                PLACEHOLDERS_REPLACE_MODE = ReplaceVariables.ReplaceExceptions.ONLY_ARGUMENTS;
            }
            else if (mode.equalsIgnoreCase("NO_COLORCODE")) {
                PLACEHOLDERS_REPLACE_MODE = ReplaceVariables.ReplaceExceptions.NO_COLORCODE;
            }
            else if (mode.equalsIgnoreCase("ONLY_COLORCODE")) {
                PLACEHOLDERS_REPLACE_MODE = ReplaceVariables.ReplaceExceptions.ONLY_COLORCODE;
            }
            else if (mode.equalsIgnoreCase("NO_CUSTOM_VARIABLES")) {
                PLACEHOLDERS_REPLACE_MODE = ReplaceVariables.ReplaceExceptions.NO_CUSTOM_VARIABLES;
            }
            else {
                PLACEHOLDERS_REPLACE_MODE = ReplaceVariables.ReplaceExceptions.NORMAL_MODE;
            }
        }
        boolean send_centered_text = false;
        if (command.getExtraFieldsString().containsKey("text_style") && (command.getExtraFieldsString().get("text_style").equalsIgnoreCase("CENTERED") || command.getExtraFieldsString().get("text_style").equalsIgnoreCase("CENTER"))) {
            send_centered_text = true;
        }
        if (command.getRequiredArgs() > 0 && EventGetMessage.split(" ").length - 1 < lunghezza + command.getRequiredArgs()) {
            if (command.getErrorMessage() != null) {
                String Error = command.getErrorMessage();
                Error = ReplaceVariables.Replace(player, Error, EventGetMessage, PLACEHOLDERS_REPLACE_MODE, lunghezza, true);
                player.sendMessage(Error);
            }
            else {
                player.sendMessage(String.valueOf(Language.COMMAND_ARGS_LINE1) + "§6(§e" + (EventGetMessage.split(" ").length - 1) + "§6/§e" + (lunghezza + command.getRequiredArgs()) + "§6)");
            }
            return;
        }
        if (command.getTypes().contains(CommandsType.WARMUP_AND_COOLDOWN)) {
            if (WarmupsAndCooldowns.CoolDownPlayerlist.containsKey(player.getName()) && WarmupsAndCooldowns.CoolDownPlayerlist.get(player.getName()).containsKey(EventGetMessage.split(" ")[0])) {
                if (command.getExtraFieldsString().containsKey("cooldown-message")) {
                    String cmsg = command.getExtraFieldsString().get("cooldown-message");
                    cmsg = WarmupsAndCooldowns.TranslateTicksintoTime(cmsg, (Long)WarmupsAndCooldowns.CoolDownPlayerlist.get(player.getName()).get(EventGetMessage.split(" ")[0]));
                    cmsg = ReplaceVariables.Replace(player, cmsg, EventGetMessage, ReplaceVariables.ReplaceExceptions.NORMAL_MODE, lunghezza, true);
                    player.sendMessage(cmsg);
                }
                else {
                    final String message = WarmupsAndCooldowns.TranslateTicksintoTime(Language.COOLDOWN1, (Long)WarmupsAndCooldowns.CoolDownPlayerlist.get(player.getName()).get(EventGetMessage.split(" ")[0]));
                    player.sendMessage(message);
                }
                return;
            }
            String SuccessMessage = "null";
            if (command.getExtraFieldsString().containsKey("success-message")) {
                SuccessMessage = command.getExtraFieldsString().get("success-message");
            }
            Long cooldown_sec = command.getDelayinSec() * 2L;
            Long warmup_sec = command.getDelayinSec();
            if (command.getExtraFieldsString().containsKey("cooldown")) {
                try {
                    cooldown_sec = Long.valueOf(command.getExtraFieldsString().get("cooldown")) * 20L;
                }
                catch (final NumberFormatException ex) {}
            }
            if (command.getExtraFieldsString().containsKey("warmup")) {
                try {
                    warmup_sec = Long.valueOf(command.getExtraFieldsString().get("warmup")) * 20L;
                }
                catch (final NumberFormatException ex2) {}
            }
            WarmupsAndCooldowns.SetWarmUp(player, warmup_sec, EventGetMessage, SuccessMessage, true, cooldown_sec, true);
        }
        else {
            if (command.getExtraFieldsString().containsKey("cooldown") && !CheckWarmUps.Players_Can_Execute.containsKey(player.getName())) {
                int cooldown_sec2 = 0;
                try {
                    cooldown_sec2 = Integer.valueOf(command.getExtraFieldsString().get("cooldown"));
                    if (cooldown_sec2 > 0 && !CheckCooldown.Check(player.getName(), command.getName(), cooldown_sec2)) {
                        if (CheckWarmUps.Players_in_warmup.containsKey(player.getName())) {
                            if (CheckWarmUps.Players_in_warmup.get(player.getName()).containsKey(command.getCommand())) {
                                int warmup_sec2 = 0;
                                if (CheckWarmUps.Players_in_warmup.containsKey(player.getName())) {
                                    if (CheckWarmUps.Players_in_warmup.get(player.getName()).containsKey(command.getCommand())) {
                                        warmup_sec2 = (int)CheckWarmUps.Players_in_warmup.get(player.getName()).get(command.getCommand());
                                    }
                                    else {
                                        warmup_sec2 = Integer.valueOf(command.getExtraFieldsString().get("warmup"));
                                    }
                                }
                                else {
                                    warmup_sec2 = Integer.valueOf(command.getExtraFieldsString().get("warmup"));
                                }
                                player.sendMessage(String.format(Language.WARMUP3, warmup_sec2));
                            }
                            else {
                                if (CheckCooldown.Players_in_cooldown.get(player.getName()).containsKey(command.getName())) {
                                    cooldown_sec2 = (int)CheckCooldown.Players_in_cooldown.get(player.getName()).get(command.getName());
                                }
                                if (command.getExtraFieldsString().containsKey("cooldown-message")) {
                                    String cmsg2 = command.getExtraFieldsString().get("cooldown-message");
                                    cmsg2 = WarmupsAndCooldowns.TranslateSecondsintoTime(cmsg2, cooldown_sec2);
                                    cmsg2 = ReplaceVariables.Replace(player, cmsg2, EventGetMessage, ReplaceVariables.ReplaceExceptions.NORMAL_MODE, lunghezza, true);
                                    player.sendMessage(cmsg2);
                                }
                                else {
                                    final String message2 = WarmupsAndCooldowns.TranslateSecondsintoTime(Language.COOLDOWN1, cooldown_sec2);
                                    player.sendMessage(message2);
                                }
                            }
                            return;
                        }
                        if (!Main.instance.checkPermissions(player, "mycommand.bypass.cooldown")) {
                            if (CheckCooldown.Players_in_cooldown.get(player.getName()).containsKey(command.getName())) {
                                cooldown_sec2 = (int)CheckCooldown.Players_in_cooldown.get(player.getName()).get(command.getName());
                            }
                            if (command.getExtraFieldsString().containsKey("cooldown-message")) {
                                String cmsg2 = command.getExtraFieldsString().get("cooldown-message");
                                cmsg2 = WarmupsAndCooldowns.TranslateSecondsintoTime(cmsg2, cooldown_sec2);
                                cmsg2 = ReplaceVariables.Replace(player, cmsg2, EventGetMessage, ReplaceVariables.ReplaceExceptions.NORMAL_MODE, lunghezza, true);
                                player.sendMessage(cmsg2);
                            }
                            else {
                                final String message2 = WarmupsAndCooldowns.TranslateSecondsintoTime(Language.COOLDOWN1, cooldown_sec2);
                                player.sendMessage(message2);
                            }
                            return;
                        }
                        boolean show_message = true;
                        if (command.getExtraFieldsString().containsKey("show_bypass_message")) {
                            show_message = Boolean.valueOf(command.getExtraFieldsString().get("show_bypass_message"));
                        }
                        if (show_message) {
                            player.sendMessage(Language.COOLDOWN2);
                        }
                    }
                }
                catch (final NumberFormatException e) {
                    DispatchCommands.log.severe("[MyCmd] The cooldown field in the command " + command.getName() + " must be a number");
                    return;
                }
            }
            if (command.getExtraFieldsString().containsKey("warmup")) {
                if (Main.instance.checkPermissions(player, "mycommand.bypass.warmup")) {
                    boolean show_message2 = true;
                    if (command.getExtraFieldsString().containsKey("show_bypass_message")) {
                        show_message2 = Boolean.valueOf(command.getExtraFieldsString().get("show_bypass_message"));
                    }
                    if (show_message2) {
                        player.sendMessage(Language.WARMUP2);
                    }
                }
                else {
                    if (!CheckWarmUps.Players_Can_Execute.containsKey(player.getName())) {
                        int warmup_sec3 = 0;
                        try {
                            warmup_sec3 = Integer.valueOf(command.getExtraFieldsString().get("warmup"));
                            if (warmup_sec3 > 0) {
                                if (!CheckWarmUps.Check(player, command.getCommand(), warmup_sec3)) {
                                    player.sendMessage(String.format(Language.WARMUP1, warmup_sec3));
                                }
                                else {
                                    if (CheckWarmUps.Players_in_warmup.containsKey(player.getName()) && CheckWarmUps.Players_in_warmup.get(player.getName()).containsKey(command.getCommand())) {
                                        warmup_sec3 = (int)CheckWarmUps.Players_in_warmup.get(player.getName()).get(command.getCommand());
                                    }
                                    player.sendMessage(String.format(Language.WARMUP3, warmup_sec3));
                                }
                            }
                        }
                        catch (final NumberFormatException e) {
                            DispatchCommands.log.severe("[MyCmd] The warmup field in the command " + command.getName() + " must be a number");
                        }
                        return;
                    }
                    CheckWarmUps.Players_Can_Execute.remove(player.getName());
                }
            }
            if (command.getItemCost() != null && !CheckCommandCost.CheckItemCost(command, player)) {
                return;
            }
            if (Main.USE_VAULT && Main.instance.economy != null && !CheckCommandCost.CheckCost(command, player)) {
                return;
            }
            if (command.getTypes().contains(CommandsType.COOLDOWN) || command.getTypes().contains(CommandsType.WARMUP)) {
                String SuccessMessage = null;
                if (command.getExtraFieldsString().containsKey("success-message")) {
                    SuccessMessage = command.getExtraFieldsString().get("success-message");
                }
                boolean show_message = true;
                if (command.getExtraFieldsString().containsKey("show_bypass_message")) {
                    show_message = Boolean.valueOf(command.getExtraFieldsString().get("show_bypass_message"));
                }
                if (command.getTypes().contains(CommandsType.WARMUP)) {
                    WarmupsAndCooldowns.SetWarmUp(player, command.getDelayinSec(), EventGetMessage, SuccessMessage, false, 0L, show_message);
                }
                else {
                    WarmupsAndCooldowns.SetCooldown(player, command.getDelayinSec(), EventGetMessage, SuccessMessage, true, show_message);
                }
            }
            Label_2198: {
                if (!command.getTypes().contains(CommandsType.TEXT) && !command.getTypes().contains(CommandsType.BROADCAST_TEXT) && !command.getTypes().contains(CommandsType.ACTION_BAR) && !command.getTypes().contains(CommandsType.RAW_TEXT) && !command.getTypes().contains(CommandsType.BROADCAST_ACTION_BAR) && !command.getTypes().contains(CommandsType.BROADCAST_RAW_TEXT)) {
                    if (!command.getTypes().contains(CommandsType.MINI_MESSAGE)) {
                        break Label_2198;
                    }
                }
                try {
                    String BroadcastPermissionNode = null;
                    int broadcast_radius = 0;
                    if (command.getExtraFieldsString().containsKey("broadcast_message_permission_node")) {
                        BroadcastPermissionNode = command.getExtraFieldsString().get("broadcast_message_permission_node");
                    }
                    if (command.getExtraFieldsString().containsKey("broadcast_radius")) {
                        broadcast_radius = Integer.valueOf(command.getExtraFieldsString().get("broadcast_radius"));
                    }
                    DispatchText.PerformTextCommands(player, command.getText(), command.getTypes(), EventGetMessage, command.getDelayinSec(), lunghezza, BroadcastPermissionNode, PLACEHOLDERS_REPLACE_MODE, send_centered_text, broadcast_radius);
                }
                catch (final Exception e2) {
                    DispatchCommands.log.info("[Mycmd] An error occurred on command " + command.getName() + " Err.( " + e2 + " )");
                }
            }
            if (command.getTypes().contains(CommandsType.HOLOGRAPHIC_TEXT) || command.getTypes().contains(CommandsType.BROADCAST_HOLOGRAPHIC_TEXT)) {
                if (command.getTypes().contains(CommandsType.BROADCAST_HOLOGRAPHIC_TEXT)) {
                    for (final Player online_p : Bukkit.getOnlinePlayers()) {
                        HolographicFeatures.Send_Holographic_Text(online_p, command.getText(), command.getDelayinSec());
                    }
                }
                else {
                    HolographicFeatures.Send_Holographic_Text(player, command.getText(), command.getDelayinSec());
                }
            }
            if (command.getTypes().contains(CommandsType.CALL_URL)) {
                boolean get_output = false;
                String save_output_as = null;
                boolean ShowOutputinGame = false;
                String get_json_string = "";
                String get_run_command = "";
                if (command.getExtraFieldsString().containsKey("get_output")) {
                    get_output = Boolean.valueOf(command.getExtraFieldsString().get("get_output"));
                }
                if (command.getExtraFieldsString().containsKey("save_output_as")) {
                    save_output_as = command.getExtraFieldsString().get("save_output_as");
                }
                if (command.getExtraFieldsString().containsKey("show_output_ingame")) {
                    ShowOutputinGame = Boolean.valueOf(command.getExtraFieldsString().get("show_output_ingame"));
                }
                if (command.getExtraFieldsString().containsKey("get_json_string")) {
                    get_json_string = command.getExtraFieldsString().get("get_json_string");
                }
                if (command.getExtraFieldsString().containsKey("get_run_command")) {
                    get_run_command = command.getExtraFieldsString().get("get_run_command");
                }
                if (command.getExtraFieldsString().containsKey("url")) {
                    try {
                        final String url = ReplaceVariables.Replace(player, command.getExtraFieldsString().get("url"), EventGetMessage, ReplaceVariables.ReplaceExceptions.NO_COLORCODE, lunghezza, true);
                        String UserAgent = null;
                        String RequestMethod = "GET";
                        String PostParameters = "";
                        if (command.getExtraFieldsString().containsKey("user_agent")) {
                            UserAgent = command.getExtraFieldsString().get("user_agent");
                        }
                        if (command.getExtraFieldsString().containsKey("http_request_method")) {
                            RequestMethod = command.getExtraFieldsString().get("http_request_method");
                        }
                        if (command.getExtraFieldsString().containsKey("post_parameters")) {
                            PostParameters = command.getExtraFieldsString().get("post_parameters");
                            PostParameters = ReplaceVariables.Replace(player, PostParameters, EventGetMessage, ReplaceVariables.ReplaceExceptions.NO_COLORCODE, lunghezza, true);
                        }
                        JavaHttpURLConnection.main(url, get_output, save_output_as, player, ShowOutputinGame, UserAgent, RequestMethod, PostParameters, get_json_string, get_run_command);
                    }
                    catch (final Exception e3) {
                        DispatchCommands.log.info("[Mycmd] An error occurred on command " + command.getName());
                    }
                }
                else {
                    DispatchCommands.log.info("[Mycmd] An error occurred on command " + command.getName());
                    DispatchCommands.log.info("[Mycmd] Type : CALL_URL - Error : url field empty");
                }
            }
            if (command.getTypes().contains(CommandsType.BAR_API_TEXT) || command.getTypes().contains(CommandsType.BAR_API_BROADCAST_TEXT)) {
                BarAPIFeatures.SendToPlayer(player, command.getText(), command.getTypes(), command.getName(), command.getFileName(), EventGetMessage, lunghezza);
            }
            if (command.getTypes().contains(CommandsType.EXP_BAR)) {
                ExpBar.launch(player, command.getDelayinSec().intValue() / 20);
            }
            if (command.getTypes().contains(CommandsType.ICON_MENU)) {
                try {
                    MakeIconMenu.SendMenu(command.getName(), player, command.getFileName(), EventGetMessage, lunghezza, command.getDelayinSec());
                }
                catch (final Exception e2) {
                    DispatchCommands.log.info("[Mycmd] An error occurred on command " + command.getName() + " Err: ( " + e2 + " )");
                }
            }
            if (command.getTypes().contains(CommandsType.ANVIL_GUI)) {
                CreateAndOpen.CreateGUI(player, command, EventGetMessage, lunghezza);
            }
            if (command.getTypes().contains(CommandsType.SIGN_MENU)) {
                SendSignMenu.send(player, command, EventGetMessage, lunghezza);
            }
            if (command.getTypes().contains(CommandsType.MERCHANT)) {
                MerchantShop.OpenMerchant(player, command, EventGetMessage, lunghezza);
            }
            if (command.getTypes().contains(CommandsType.SCOREBOARD)) {
                try {
                    ScoreBoard.Send(command.getName(), player, command.getFileName(), EventGetMessage, lunghezza);
                }
                catch (final Exception e2) {
                    DispatchCommands.log.info("[Mycmd] An error occurred on command " + command.getName());
                    e2.printStackTrace();
                }
            }
            if (command.getTypes().contains(CommandsType.BOOK) || command.getTypes().contains(CommandsType.RAW_BOOK)) {
                if (Main.BOOK_COMMAND_TYPE_SUPPORTED) {
                    Book.MakeBook(command, player, EventGetMessage, lunghezza, PLACEHOLDERS_REPLACE_MODE);
                }
                else {
                    player.sendMessage(String.valueOf(Language.CHAT_PREFIX) + "§cThe BOOK command type works only on server versions 1.14 and above.");
                }
            }
            Label_3419: {
                if (!command.getTypes().contains(CommandsType.RUN_COMMAND) && !command.getTypes().contains(CommandsType.RUN_COMMAND_RANDOM) && !command.getTypes().contains(CommandsType.RUN_CONSOLE) && !command.getTypes().contains(CommandsType.RUN_CONSOLE_RANDOM)) {
                    if (!command.getTypes().contains(CommandsType.RUN_AS_OPERATOR)) {
                        break Label_3419;
                    }
                }
                try {
                    final HashMap<String, String> tempvariables = new HashMap<String, String>();
                    final HashMap<String, String> extraStringFields = new HashMap<String, String>();
                    final List<String> runcmd = new ArrayList<String>();
                    String BroadcastPermissionNode2 = null;
                    if (command.getExtraFieldsString().containsKey("broadcast_message_permission_node")) {
                        BroadcastPermissionNode2 = command.getExtraFieldsString().get("broadcast_message_permission_node");
                    }
                    if (command.getExtraFieldsString().containsKey("broadcast_radius")) {
                        extraStringFields.put("broadcast_radius", command.getExtraFieldsString().get("broadcast_radius"));
                    }
                    for (final String s : command.getCommandsToRun()) {
                        runcmd.add(s);
                    }
                    PerformMycmdCommands(player, command.getText(), command.getTypes(), PlayerTypedCommand, runcmd, EventGetMessage, command.getDelayinSec(), lunghezza, command.getName(), tempvariables, command.getFileName(), BroadcastPermissionNode2, command.getCost(), PLACEHOLDERS_REPLACE_MODE, send_centered_text, extraStringFields);
                }
                catch (final Exception e2) {
                    DispatchCommands.log.info("[Mycmd] An error occurred on command " + command.getName() + " | Error : ( " + e2 + " )");
                }
            }
            if (command.getTypes().contains(CommandsType.BUNGEE_TP)) {
                if (command.getBungeeServerName() != null) {
                    BungeeCord.connectToBungeeServer(player, command.getBungeeServerName());
                }
                else {
                    DispatchCommands.log.info("[Mycmd] Could not handle bungee Command on mycmd command " + command.getName() + ". The server_name was empty");
                }
            }
            if (command.getTypes().contains(CommandsType.RUN_COMMAND_TASK)) {
                Tasks.Prepare(command, player, PlayerTypedCommand, EventGetMessage, lunghezza, PLACEHOLDERS_REPLACE_MODE, send_centered_text);
            }
            if (command.getTypes().contains(CommandsType.ALIAS)) {
                AliasType.ExecuteAliasForPlayer(command, player, EventGetMessage, lunghezza);
            }
            if (command.getTypes().contains(CommandsType.BLOCK_PATTERN)) {
                BlockPattern.Print(command, player);
            }
            if (command.getTypes().contains(CommandsType.LEADERBOARD)) {
                Leaderboard.Show_Leaderboard(command, (CommandSender)player);
            }
            if (command.getTypes().contains(CommandsType.LIVE_CHAT)) {
                ChatListener.Players_inside_live_command.put(player, command.getName());
                for (String s2 : command.getText()) {
                    s2 = ReplaceVariables.Replace(player, s2, PlayerTypedCommand, ReplaceVariables.ReplaceExceptions.NORMAL_MODE, lunghezza, true);
                    player.sendMessage(s2);
                }
            }
            if (command.getTypes().contains(CommandsType.TITLE) || command.getTypes().contains(CommandsType.BROADCAST_TITLE)) {
                if (command.getTypes().contains(CommandsType.BROADCAST_TITLE)) {
                    Title.sendTitle(player, command, "broadcast");
                }
                else {
                    Title.sendTitle(player, command, "single");
                }
            }
            if (command.getTypes().contains(CommandsType.TELEPORT)) {
                TeleportCommand.Teleport(command, player);
            }
            if (command.getTypes().contains(CommandsType.INVALID_TYPE)) {
                player.sendMessage(String.valueOf(Language.CHAT_PREFIX) + "§cInvalid command type.");
            }
        }
    }
    
    public static void PerformMycmdCommands(final Player player, final List<String> testo, final List<CommandsType> Types, final String PlayerTypedCommand, final List<String> runcmd, String EventGetMessage, Long delaytimer, final int lunghezza, final String NomeComando, HashMap<String, String> tempvariables, final String ConfigFileName, final String BMessagePermissionNode, Double CommandCost, final ReplaceVariables.ReplaceExceptions PLACEHOLDERS_REPLACE_MODE, final boolean centered_text, final HashMap<String, String> extraStringFields) throws Exception {
        if (runcmd == null) {
            player.sendMessage(String.valueOf(Language.CHAT_PREFIX) + "§cThe command list (runcmd), is null.");
            return;
        }
        if (Types.contains(CommandsType.RUN_COMMAND_RANDOM) || Types.contains(CommandsType.RUN_CONSOLE_RANDOM)) {
            final int maxrnd = runcmd.size();
            final int rnd = (int)(maxrnd * Math.random());
            final String comandorandom = runcmd.get(rnd);
            final List<String> ListWithOnlyAnRandomChoosenCommand = new ArrayList<String>();
            ListWithOnlyAnRandomChoosenCommand.add(comandorandom);
            final List<CommandsType> ConsoleOrPlayer = new ArrayList<CommandsType>();
            if (Types.contains(CommandsType.RUN_CONSOLE_RANDOM)) {
                ConsoleOrPlayer.add(CommandsType.RUN_CONSOLE);
            }
            else {
                ConsoleOrPlayer.add(CommandsType.RUN_COMMAND);
            }
            PerformMycmdCommands(player, testo, ConsoleOrPlayer, PlayerTypedCommand, ListWithOnlyAnRandomChoosenCommand, EventGetMessage, delaytimer, lunghezza, NomeComando, tempvariables, ConfigFileName, BMessagePermissionNode, CommandCost, PLACEHOLDERS_REPLACE_MODE, centered_text, extraStringFields);
            return;
        }
        final Iterator<String> iterator = runcmd.iterator();
        if (!iterator.hasNext()) {
            return;
        }
        String commandtoexecute = iterator.next();
        if (commandtoexecute.startsWith("$Script$")) {
            final String toCheck = ReplaceVariables.ReplaceTemporaryVariables(commandtoexecute, tempvariables);
            if (commandtoexecute.startsWith("$Script$%if%") || commandtoexecute.startsWith("$Script$%elseif%")) {
                if (ScriptSystem.CheckScript(toCheck, player, EventGetMessage, lunghezza)) {
                    final List<String> newlist = new ArrayList<String>();
                    boolean add = true;
                    boolean firstadded = false;
                    for (final String s : runcmd) {
                        if (!s.equalsIgnoreCase(commandtoexecute) || firstadded) {
                            firstadded = true;
                            if (s.startsWith("$Script$%elseif%") || s.startsWith("$Script$%else%")) {
                                add = false;
                            }
                            if (!add) {
                                continue;
                            }
                            newlist.add(s);
                        }
                    }
                    PerformMycmdCommands(player, testo, Types, PlayerTypedCommand, newlist, EventGetMessage, delaytimer, lunghezza, NomeComando, tempvariables, ConfigFileName, BMessagePermissionNode, CommandCost, PLACEHOLDERS_REPLACE_MODE, centered_text, extraStringFields);
                    return;
                }
                final List<String> newlist = new ArrayList<String>();
                boolean add = false;
                boolean firstadded = false;
                for (final String s : runcmd) {
                    if (s.equalsIgnoreCase(commandtoexecute) && !firstadded) {
                        add = false;
                    }
                    firstadded = true;
                    if ((!s.equalsIgnoreCase(commandtoexecute) && s.startsWith("$Script$%elseif%")) || (!s.equalsIgnoreCase(commandtoexecute) && s.startsWith("$Script$%if%")) || s.startsWith("$Script$%else%")) {
                        add = true;
                    }
                    if (add) {
                        newlist.add(s);
                    }
                }
                if (!newlist.isEmpty()) {
                    PerformMycmdCommands(player, testo, Types, PlayerTypedCommand, newlist, EventGetMessage, delaytimer, lunghezza, NomeComando, tempvariables, ConfigFileName, BMessagePermissionNode, CommandCost, PLACEHOLDERS_REPLACE_MODE, centered_text, extraStringFields);
                }
                else if (Main.instance.commands_Configuration.get(ConfigFileName).isSet(String.valueOf(NomeComando) + ".error-message")) {
                    String Error = Main.instance.commands_Configuration.get(ConfigFileName).getString(String.valueOf(NomeComando) + ".error-message");
                    Error = ReplaceVariables.Replace(player, Error, "", PLACEHOLDERS_REPLACE_MODE, lunghezza, true);
                    player.sendMessage(Error);
                }
                return;
            }
            else if (!ScriptSystem.CheckScript(toCheck, player, EventGetMessage, lunghezza)) {
                final List<String> original = Main.instance.commands_Configuration.get(ConfigFileName).getStringList(String.valueOf(NomeComando) + ".runcmd");
                String tocheck = null;
                for (final String s2 : original) {
                    if (s2.startsWith("$Script$%if%") || s2.startsWith("$Script$%elseif%")) {
                        tocheck = s2;
                        break;
                    }
                }
                if (tocheck != null && ScriptSystem.CheckScript(tocheck, player, PlayerTypedCommand, lunghezza)) {
                    return;
                }
                if (runcmd.contains("$Script$%else%")) {
                    final List<String> newlist2 = new ArrayList<String>();
                    boolean add2 = false;
                    for (final String s3 : runcmd) {
                        if (add2) {
                            newlist2.add(s3);
                        }
                        if (s3.equalsIgnoreCase("$Script$%else%")) {
                            add2 = true;
                        }
                    }
                    PerformMycmdCommands(player, testo, Types, PlayerTypedCommand, newlist2, EventGetMessage, delaytimer, lunghezza, NomeComando, tempvariables, ConfigFileName, BMessagePermissionNode, CommandCost, PLACEHOLDERS_REPLACE_MODE, centered_text, extraStringFields);
                    return;
                }
                if (Main.instance.commands_Configuration.get(ConfigFileName).isSet(String.valueOf(NomeComando) + ".error-message")) {
                    String Error2 = Main.instance.commands_Configuration.get(ConfigFileName).getString(String.valueOf(NomeComando) + ".error-message");
                    Error2 = ReplaceVariables.Replace(player, Error2, EventGetMessage, PLACEHOLDERS_REPLACE_MODE, lunghezza, true);
                    player.sendMessage(Error2);
                }
                return;
            }
        }
        if (PlayerTypedCommand.equalsIgnoreCase(commandtoexecute)) {
            player.sendMessage(String.valueOf(Language.CHAT_PREFIX) + "§cLoop Protection! Change the command name or command output.");
            return;
        }
        if (!player.isOp() && Types.contains(CommandsType.RUN_AS_OPERATOR)) {
            DispatchCommands.log.info("[Mycmd] Giving the OP status to " + player.getName());
            player.setOp(true);
            DispatchCommands.OppedPlayers.add(player);
            RemovePlayerFromOpStatus(player);
        }
        if (commandtoexecute.startsWith("$delay$")) {
            if (DispatchCommands.OppedPlayers.contains(player)) {
                DispatchCommands.log.info("[Mycmd] Removed OP status for " + player.getName() + " (Cause : $delay$)");
                player.setOp(false);
                DispatchCommands.OppedPlayers.remove(player);
            }
            runcmd.remove(commandtoexecute);
            commandtoexecute = commandtoexecute.replace("$delay$", "");
            if (commandtoexecute.startsWith("<") && commandtoexecute.contains(">")) {
                try {
                    String delay = commandtoexecute.split("<")[1];
                    delay = delay.split(">")[0];
                    String replaceddelay = ReplaceVariables.Replace(player, delay, EventGetMessage, PLACEHOLDERS_REPLACE_MODE, lunghezza, true);
                    replaceddelay = replaceddelay.replace(">", "");
                    delaytimer = Long.valueOf(replaceddelay);
                    commandtoexecute = commandtoexecute.replace("<" + delay + ">", "");
                }
                catch (final Exception e) {
                    DispatchCommands.log.info("[MyCmd] An error occurred trying to get the long value after $delay$ in the command " + NomeComando + " Err. (" + e + ")" + " Line: " + commandtoexecute);
                }
            }
            final String fcommandtoexecute = commandtoexecute;
            final List<String> RemovedCommand_List = new ArrayList<String>();
            RemovedCommand_List.add(fcommandtoexecute);
            final Player fplayer = player;
            final List<String> ftesto = testo;
            final List<CommandsType> fTypes = Types;
            final String fPlayerTypedCommand = PlayerTypedCommand;
            final List<String> fruncmd = runcmd;
            final String fEventGetMessage = EventGetMessage;
            final Long fdelaytimer = delaytimer;
            final int flunghezza = lunghezza;
            final String fNomeComando = NomeComando;
            final HashMap<String, String> ftempvariables = tempvariables;
            final String fConfigFileName = ConfigFileName;
            final String fBMessagePermissionNode = BMessagePermissionNode;
            final Double fCommandCost = CommandCost;
            Main.instance.getServer().getScheduler().scheduleSyncDelayedTask((Plugin)Main.instance, (Runnable)new Runnable() {
                @Override
                public void run() {
                    try {
                        DispatchCommands.PerformMycmdCommands(fplayer, ftesto, fTypes, fPlayerTypedCommand, RemovedCommand_List, fEventGetMessage, fdelaytimer, flunghezza, fNomeComando, ftempvariables, fConfigFileName, fBMessagePermissionNode, fCommandCost, PLACEHOLDERS_REPLACE_MODE, centered_text, extraStringFields);
                    }
                    catch (final Exception ex) {}
                    try {
                        DispatchCommands.PerformMycmdCommands(fplayer, ftesto, fTypes, fPlayerTypedCommand, fruncmd, fEventGetMessage, fdelaytimer, flunghezza, fNomeComando, ftempvariables, fConfigFileName, fBMessagePermissionNode, fCommandCost, PLACEHOLDERS_REPLACE_MODE, centered_text, extraStringFields);
                    }
                    catch (final Exception ex2) {}
                }
            }, (long)delaytimer);
            return;
        }
        if (commandtoexecute.startsWith("$Script$")) {
            runcmd.remove(commandtoexecute);
            if (!runcmd.isEmpty()) {
                PerformMycmdCommands(player, testo, Types, PlayerTypedCommand, runcmd, EventGetMessage, delaytimer, lunghezza, NomeComando, tempvariables, ConfigFileName, BMessagePermissionNode, CommandCost, PLACEHOLDERS_REPLACE_MODE, centered_text, extraStringFields);
            }
        }
        else if (commandtoexecute.startsWith("$ExpBar%")) {
            int time = 10;
            final String line = ReplaceVariables.Replace(player, commandtoexecute, EventGetMessage, PLACEHOLDERS_REPLACE_MODE, lunghezza, true);
            if (line.split("%").length > 1) {
                try {
                    time = Integer.valueOf(line.split("%")[1]);
                }
                catch (final Exception e2) {
                    DispatchCommands.log.info("[MyCmd] Impossible determinate the time on the line " + line);
                }
            }
            ExpBar.launch(player, time);
            runcmd.remove(commandtoexecute);
            if (!runcmd.isEmpty()) {
                PerformMycmdCommands(player, testo, Types, PlayerTypedCommand, runcmd, EventGetMessage, delaytimer, lunghezza, NomeComando, tempvariables, ConfigFileName, BMessagePermissionNode, CommandCost, PLACEHOLDERS_REPLACE_MODE, centered_text, extraStringFields);
            }
        }
        else if (commandtoexecute.startsWith("%TempVariable%")) {
            tempvariables = ScriptSystem.TempVariable(commandtoexecute, player, EventGetMessage, lunghezza, tempvariables);
            runcmd.remove(commandtoexecute);
            if (!runcmd.isEmpty()) {
                PerformMycmdCommands(player, testo, Types, PlayerTypedCommand, runcmd, EventGetMessage, delaytimer, lunghezza, NomeComando, tempvariables, ConfigFileName, BMessagePermissionNode, CommandCost, PLACEHOLDERS_REPLACE_MODE, centered_text, extraStringFields);
            }
        }
        else if (commandtoexecute.startsWith("%PlayerOptions%") || commandtoexecute.startsWith("%PlayerOptionsFor%")) {
            if (commandtoexecute.startsWith("%PlayerOptionsFor%")) {
                String Value = commandtoexecute.replace("%PlayerOptionsFor%", "");
                Value = ReplaceVariables.Replace(player, Value, EventGetMessage, PLACEHOLDERS_REPLACE_MODE, lunghezza, true);
                final String PlayerName = Value.split("%")[0];
                Value = Value.replaceFirst(String.valueOf(PlayerName) + "%", "");
                final Player NewPlayer = Bukkit.getPlayer(PlayerName);
                if (NewPlayer != null) {
                    try {
                        PlayerOptionsFeatures.Edit(NewPlayer, Value);
                    }
                    catch (final Exception ex) {}
                }
                else {
                    DispatchCommands.log.info("[MyCmd] %PlayerOptionsFor% " + PlayerName + " failed retrieving the player, not online?");
                }
            }
            else {
                String Value = commandtoexecute.replace("%PlayerOptions%", "");
                Value = ReplaceVariables.Replace(player, Value, EventGetMessage, PLACEHOLDERS_REPLACE_MODE, lunghezza, true);
                try {
                    PlayerOptionsFeatures.Edit(player, Value);
                }
                catch (final Exception ex2) {}
            }
            CommandCost = 0.0;
            runcmd.remove(commandtoexecute);
            if (!runcmd.isEmpty()) {
                PerformMycmdCommands(player, testo, Types, PlayerTypedCommand, runcmd, EventGetMessage, delaytimer, lunghezza, NomeComando, tempvariables, ConfigFileName, BMessagePermissionNode, CommandCost, PLACEHOLDERS_REPLACE_MODE, centered_text, extraStringFields);
            }
        }
        else if (commandtoexecute.startsWith("$world=")) {
            String checkworld = commandtoexecute.replace("$world=", "");
            checkworld = checkworld.split("%")[1];
            if (checkworld.equalsIgnoreCase(player.getWorld().getName())) {
                final int i = runcmd.indexOf(commandtoexecute);
                runcmd.set(i, commandtoexecute.split("%")[2]);
            }
            else {
                runcmd.remove(commandtoexecute);
            }
            if (!runcmd.isEmpty()) {
                PerformMycmdCommands(player, testo, Types, PlayerTypedCommand, runcmd, EventGetMessage, delaytimer, lunghezza, NomeComando, tempvariables, ConfigFileName, BMessagePermissionNode, CommandCost, PLACEHOLDERS_REPLACE_MODE, centered_text, extraStringFields);
            }
        }
        else if (commandtoexecute.startsWith("$text$") || commandtoexecute.startsWith("$broadcasttext$") || commandtoexecute.startsWith("$text_to_specific_player%") || commandtoexecute.startsWith("$log$") || commandtoexecute.startsWith("$rawtext$") || commandtoexecute.startsWith("$rawbroadcasttext$") || commandtoexecute.startsWith("$mm$")) {
            final List<String> text = new ArrayList<String>();
            if (commandtoexecute.startsWith("$broadcasttext$")) {
                String textToSend = commandtoexecute.replace("$broadcasttext$", "");
                textToSend = ReplaceVariables.ReplaceTemporaryVariables(textToSend, tempvariables);
                text.add(textToSend);
                final List<CommandsType> nt = new ArrayList<CommandsType>();
                nt.add(CommandsType.BROADCAST_TEXT);
                int broadcast_radius = 0;
                if (extraStringFields.containsKey("broadcast_radius")) {
                    broadcast_radius = Integer.valueOf(extraStringFields.get("broadcast_radius"));
                }
                DispatchText.PerformTextCommands(player, text, nt, EventGetMessage, delaytimer, lunghezza, BMessagePermissionNode, PLACEHOLDERS_REPLACE_MODE, centered_text, broadcast_radius);
            }
            else if (commandtoexecute.startsWith("$text_to_specific_player%")) {
                String textToSend = "";
                String originalText = commandtoexecute;
                boolean replacemultiafter = false;
                if (originalText.contains("$arg1") && originalText.contains("$multiargs")) {
                    originalText = originalText.replace("$multiargs", "$$skip$$");
                    replacemultiafter = true;
                }
                textToSend = ReplaceVariables.ReplaceArgs(originalText, EventGetMessage, lunghezza);
                textToSend = ReplaceVariables.ReplaceTemporaryVariables(textToSend, tempvariables);
                Player newPlayertoSendText = null;
                String NewPlayerName = player.getName();
                try {
                    if (textToSend.split("%").length > 1) {
                        NewPlayerName = textToSend.split("%")[1];
                        textToSend = textToSend.replace("$text_to_specific_player%" + NewPlayerName + "%", "");
                        for (final Player p : Bukkit.getOnlinePlayers()) {
                            if (p.getName().equalsIgnoreCase(NewPlayerName)) {
                                newPlayertoSendText = p;
                                break;
                            }
                        }
                    }
                }
                catch (final Exception e3) {
                    DispatchCommands.log.info("[MyCmd] An error occurred while performing the line $text_to_specific_player% in the command" + NomeComando);
                }
                if (replacemultiafter) {
                    textToSend = textToSend.replace("$$skip$$", "$multiargs");
                    if (EventGetMessage.contains(String.valueOf(NewPlayerName) + " ")) {
                        EventGetMessage = EventGetMessage.replaceFirst(String.valueOf(NewPlayerName) + " ", "");
                    }
                    else {
                        EventGetMessage = EventGetMessage.replaceFirst(NewPlayerName, "");
                    }
                    textToSend = ReplaceVariables.ReplaceArgs(textToSend, EventGetMessage, lunghezza);
                }
                text.add(textToSend);
                if (newPlayertoSendText != null) {
                    DispatchText.PerformTextCommands(newPlayertoSendText, text, Types, EventGetMessage, delaytimer, lunghezza, BMessagePermissionNode, PLACEHOLDERS_REPLACE_MODE, centered_text, 0);
                }
            }
            else if (commandtoexecute.startsWith("$log$")) {
                String log_message = commandtoexecute.replace("$log$", "");
                log_message = ReplaceVariables.Replace(player, log_message, EventGetMessage, PLACEHOLDERS_REPLACE_MODE, lunghezza, true);
                log_message = ReplaceVariables.ReplaceTemporaryVariables(log_message, tempvariables);
                DispatchCommands.log.info(log_message);
                if (Main.instance.commands_Configuration.get(ConfigFileName).isSet(String.valueOf(NomeComando) + ".log_filename")) {
                    final String filename = Main.instance.commands_Configuration.get(ConfigFileName).getString(String.valueOf(NomeComando) + ".log_filename");
                    CustomLogger.writeLog(log_message, filename);
                }
            }
            else if (commandtoexecute.startsWith("$rawtext$")) {
                final List<CommandsType> type = new ArrayList<CommandsType>();
                type.add(CommandsType.RAW_TEXT);
                String raw_text = commandtoexecute.replace("$rawtext$", "");
                raw_text = ReplaceVariables.ReplaceTemporaryVariables(raw_text, tempvariables);
                text.add(raw_text);
                DispatchText.PerformTextCommands(player, text, type, EventGetMessage, delaytimer, lunghezza, BMessagePermissionNode, PLACEHOLDERS_REPLACE_MODE, centered_text, 0);
            }
            else if (commandtoexecute.startsWith("$rawbroadcasttext$")) {
                String b_raw_text = commandtoexecute.replace("$rawbroadcasttext$", "");
                b_raw_text = ReplaceVariables.ReplaceTemporaryVariables(b_raw_text, tempvariables);
                for (final Player b_player : Bukkit.getOnlinePlayers()) {
                    RawText.sendRaw(b_player, b_raw_text, PLACEHOLDERS_REPLACE_MODE, true, true);
                }
            }
            else if (commandtoexecute.startsWith("$mm$")) {
                String minimessage = commandtoexecute.replace("$mm$", "");
                minimessage = ReplaceVariables.ReplaceTemporaryVariables(minimessage, tempvariables);
                final List<CommandsType> type2 = new ArrayList<CommandsType>();
                type2.add(CommandsType.MINI_MESSAGE);
                text.add(minimessage);
                DispatchText.PerformTextCommands(player, text, type2, EventGetMessage, delaytimer, lunghezza, BMessagePermissionNode, PLACEHOLDERS_REPLACE_MODE, centered_text, 0);
            }
            else {
                String textToSend = ReplaceVariables.ReplaceTemporaryVariables(commandtoexecute.replace("$text$", ""), tempvariables);
                textToSend = ReplaceVariables.ReplaceTemporaryVariables(textToSend, tempvariables);
                text.add(textToSend);
                DispatchText.PerformTextCommands(player, text, Types, EventGetMessage, delaytimer, lunghezza, BMessagePermissionNode, PLACEHOLDERS_REPLACE_MODE, centered_text, 0);
            }
            runcmd.remove(commandtoexecute);
            if (!runcmd.isEmpty()) {
                PerformMycmdCommands(player, testo, Types, PlayerTypedCommand, runcmd, EventGetMessage, delaytimer, lunghezza, NomeComando, tempvariables, ConfigFileName, BMessagePermissionNode, CommandCost, PLACEHOLDERS_REPLACE_MODE, centered_text, extraStringFields);
            }
        }
        else if (commandtoexecute.contains("$arg")) {
            int HighestArgsFoundInTheString = 0;
            boolean require_fields = true;
            if (Main.instance.commands_Configuration.get(ConfigFileName).isSet(String.valueOf(NomeComando) + ".require_all_arguments")) {
                require_fields = Main.instance.commands_Configuration.get(ConfigFileName).getBoolean(String.valueOf(NomeComando) + ".require_all_arguments");
            }
            final ArrayList<String> AllArgumentsTyped = new ArrayList<String>();
            String NewCommandToExecute = commandtoexecute;
            int index1 = 0;
            String[] split;
            for (int length = (split = EventGetMessage.split(" ")).length, l = 0; l < length; ++l) {
                final String s3 = split[l];
                if (lunghezza > 0 && lunghezza > index1) {
                    ++index1;
                }
                else {
                    AllArgumentsTyped.add(s3);
                }
            }
            if (NewCommandToExecute.contains("$multiargs")) {
                int highestArgintheStringbeforeMultiargs = 0;
                String[] split2;
                for (int length2 = (split2 = NewCommandToExecute.split(" ")).length, n = 0; n < length2; ++n) {
                    final String s4 = split2[n];
                    for (int j = 1; j < Main.MAX_ARGUMENTS; ++j) {
                        if (s4.contains("$arg" + j)) {
                            highestArgintheStringbeforeMultiargs = j;
                        }
                    }
                }
                String toreplace = "";
                boolean first = true;
                if (AllArgumentsTyped.size() > highestArgintheStringbeforeMultiargs) {
                    for (final String s5 : AllArgumentsTyped) {
                        if (AllArgumentsTyped.indexOf(s5) > highestArgintheStringbeforeMultiargs) {
                            if (first) {
                                toreplace = s5;
                                first = false;
                            }
                            else {
                                toreplace = String.valueOf(toreplace) + " " + s5;
                            }
                        }
                    }
                }
                NewCommandToExecute = NewCommandToExecute.replace("$multiargs", toreplace);
            }
            for (int k = Main.MAX_ARGUMENTS; k > 0; --k) {
                if (NewCommandToExecute.contains("$arg" + k)) {
                    if (AllArgumentsTyped.size() > k) {
                        NewCommandToExecute = NewCommandToExecute.replace("$arg" + k, AllArgumentsTyped.get(k));
                    }
                    if (require_fields && k > HighestArgsFoundInTheString) {
                        HighestArgsFoundInTheString = k;
                    }
                }
            }
            if (EventGetMessage.split(" ").length > lunghezza + HighestArgsFoundInTheString) {
                final String comandodarimuovere = commandtoexecute;
                NewCommandToExecute = ReplaceVariables.Replace(player, NewCommandToExecute, "", PLACEHOLDERS_REPLACE_MODE, lunghezza, true);
                NewCommandToExecute = ReplaceVariables.ReplaceTemporaryVariables(NewCommandToExecute, tempvariables);
                DisplayDebugMessage(player, NewCommandToExecute);
                ExecuteCommands(player, NewCommandToExecute, Types);
                CommandCost = 0.0;
                runcmd.remove(comandodarimuovere);
                if (!runcmd.isEmpty()) {
                    PerformMycmdCommands(player, testo, Types, PlayerTypedCommand, runcmd, EventGetMessage, delaytimer, lunghezza, NomeComando, tempvariables, ConfigFileName, BMessagePermissionNode, CommandCost, PLACEHOLDERS_REPLACE_MODE, centered_text, extraStringFields);
                }
            }
            else {
                if (Main.instance.commands_Configuration.get(ConfigFileName).isSet(String.valueOf(NomeComando) + ".error-message")) {
                    String Error3 = Main.instance.commands_Configuration.get(ConfigFileName).getString(String.valueOf(NomeComando) + ".error-message");
                    Error3 = ReplaceVariables.Replace(player, Error3, "", PLACEHOLDERS_REPLACE_MODE, lunghezza, true);
                    player.sendMessage(Error3);
                }
                else {
                    String infoargs = "";
                    for (int index2 = 1; commandtoexecute.contains("$arg" + index2) && index2 < 100; ++index2) {
                        infoargs = String.valueOf(infoargs) + " $arg" + index2;
                    }
                    player.sendMessage(String.valueOf(Language.COMMAND_ARGS_LINE1) + "§6(§e" + (AllArgumentsTyped.size() - 1) + "§6/§e" + HighestArgsFoundInTheString + "§6)");
                    player.sendMessage(String.valueOf(Language.COMMAND_ARGS_LINE2) + "§6" + runcmd);
                }
                if (CommandCost > 0.0) {
                    CheckCommandCost.Deposit(player, CommandCost);
                }
            }
        }
        else if (commandtoexecute.contains("$multiargs")) {
            if (EventGetMessage.split(" ").length > PlayerTypedCommand.split(" ").length) {
                String arguments = EventGetMessage;
                arguments = arguments.replace(PlayerTypedCommand, "");
                arguments = arguments.replaceFirst(" ", "");
                String NewCommandToExecute2 = commandtoexecute.replace("$multiargs", arguments);
                NewCommandToExecute2 = ReplaceVariables.Replace(player, NewCommandToExecute2, "", PLACEHOLDERS_REPLACE_MODE, lunghezza, true);
                NewCommandToExecute2 = ReplaceVariables.ReplaceTemporaryVariables(NewCommandToExecute2, tempvariables);
                DisplayDebugMessage(player, NewCommandToExecute2);
                ExecuteCommands(player, NewCommandToExecute2, Types);
                CommandCost = 0.0;
                runcmd.remove(commandtoexecute);
                if (!runcmd.isEmpty()) {
                    PerformMycmdCommands(player, testo, Types, PlayerTypedCommand, runcmd, EventGetMessage, delaytimer, lunghezza, NomeComando, tempvariables, ConfigFileName, BMessagePermissionNode, CommandCost, PLACEHOLDERS_REPLACE_MODE, centered_text, extraStringFields);
                }
            }
            else {
                String NewCommandToExecute3 = commandtoexecute.replace("$multiargs", "");
                NewCommandToExecute3 = ReplaceVariables.Replace(player, NewCommandToExecute3, "", PLACEHOLDERS_REPLACE_MODE, lunghezza, true);
                NewCommandToExecute3 = ReplaceVariables.ReplaceTemporaryVariables(NewCommandToExecute3, tempvariables);
                DisplayDebugMessage(player, NewCommandToExecute3);
                ExecuteCommands(player, NewCommandToExecute3, Types);
                CommandCost = 0.0;
                runcmd.remove(commandtoexecute);
                if (!runcmd.isEmpty()) {
                    PerformMycmdCommands(player, testo, Types, PlayerTypedCommand, runcmd, EventGetMessage, delaytimer, lunghezza, NomeComando, tempvariables, ConfigFileName, BMessagePermissionNode, CommandCost, PLACEHOLDERS_REPLACE_MODE, centered_text, extraStringFields);
                }
            }
        }
        else {
            String NewCommandToExecute3 = commandtoexecute;
            NewCommandToExecute3 = ReplaceVariables.Replace(player, NewCommandToExecute3, "", PLACEHOLDERS_REPLACE_MODE, lunghezza, true);
            NewCommandToExecute3 = ReplaceVariables.ReplaceTemporaryVariables(NewCommandToExecute3, tempvariables);
            DisplayDebugMessage(player, NewCommandToExecute3);
            ExecuteCommands(player, NewCommandToExecute3, Types);
            CommandCost = 0.0;
            runcmd.remove(commandtoexecute);
            if (!runcmd.isEmpty()) {
                PerformMycmdCommands(player, testo, Types, PlayerTypedCommand, runcmd, EventGetMessage, delaytimer, lunghezza, NomeComando, tempvariables, ConfigFileName, BMessagePermissionNode, CommandCost, PLACEHOLDERS_REPLACE_MODE, centered_text, extraStringFields);
            }
        }
        if (DispatchCommands.OppedPlayers.contains(player)) {
            DispatchCommands.log.info("[Mycmd] Removed the OP status to " + player.getName());
            player.setOp(false);
            DispatchCommands.OppedPlayers.remove(player);
        }
    }
    
    public static void DisplayDebugMessage(final Player player, final String s) {
        if (Main.DEBUG_GAME) {
            if (s.startsWith("$Script$")) {
                player.sendMessage(String.valueOf(Language.CHAT_PREFIX) + "[Script]§a" + s);
            }
            else {
                player.sendMessage(String.valueOf(Language.CHAT_PREFIX) + Language.DEBUG_EXECUTE + "§a" + s);
            }
        }
    }
    
    public static void ExecuteCommands(final Player player, String comando, final List<CommandsType> Types) {
        if (Types.contains(CommandsType.RUN_CONSOLE)) {
            if (comando.startsWith("/")) {
                comando = comando.replaceFirst("/", "");
            }
            if (!comando.startsWith("$Script$")) {
                if (comando.startsWith("%Repeat%") || comando.startsWith("%repeat%")) {
                    if (comando.split("%").length > 3) {
                        int times = 0;
                        try {
                            times = Integer.valueOf(comando.split("%")[2]);
                            for (int i = 0; i < times; ++i) {
                                if (comando.split("%")[3] != null) {
                                    Main.instance.RunCommandsAsConsoleSender(comando.split("%")[3]);
                                }
                            }
                        }
                        catch (final NumberFormatException e) {
                            DispatchCommands.log.info("[MyCmd] Impossible get how many times repeat the command! Try with %Repeat%2%/command");
                        }
                    }
                    else {
                        DispatchCommands.log.info("[MyCmd] Not found how many times repeat the command! Try with %Repeat%2%/command");
                    }
                }
                else if (!comando.equalsIgnoreCase("")) {
                    Main.instance.RunCommandsAsConsoleSender(comando);
                }
            }
        }
        else {
            if (!comando.startsWith("$Script$")) {
                if (!CheckExecutionMode.isRunningAnCommand.contains(player.getName())) {
                    CheckExecutionMode.isRunningAnCommand.add(player.getName());
                }
                if (comando.startsWith("%Repeat%") || comando.startsWith("%repeat%")) {
                    if (comando.split("%").length > 3) {
                        int times = 0;
                        try {
                            times = Integer.valueOf(comando.split("%")[2]);
                            for (int i = 0; i < times; ++i) {
                                if (comando.split("%")[3] != null) {
                                    if (!Main.RUN_COMMANDS_EXECUTING_MODE || comando.startsWith("$PERFORM_COMMAND$")) {
                                        comando = comando.replace("$PERFORM_COMMAND$", "");
                                        if (comando.startsWith("/")) {
                                            comando = comando.replaceFirst("/", "");
                                        }
                                        player.performCommand(comando.split("%")[3]);
                                    }
                                    else {
                                        player.chat(comando.split("%")[3]);
                                    }
                                }
                            }
                        }
                        catch (final NumberFormatException e) {
                            DispatchCommands.log.info("[MyCmd] Impossible get how many times repeat the command! Try with %Repeat%2%/command");
                        }
                    }
                    else {
                        DispatchCommands.log.info("[MyCmd] Not found how many times repeat the command! Try with %Repeat%2%/command");
                    }
                }
                else if (comando.startsWith("$bungeecord_")) {
                    String final_command = "";
                    if (comando.startsWith("$bungeecord_execute$")) {
                        final_command = "execute<split>" + player.getName() + "<split>" + comando.replace("$bungeecord_execute$", "");
                    }
                    else if (comando.startsWith("$bungeecord_runasproxy$")) {
                        final_command = "runasproxy<split>" + player.getName() + "<split>" + comando.replace("$bungeecord_runasproxy$", "");
                    }
                    else if (comando.startsWith("$bungeecord_chat$")) {
                        final_command = "chat<split>" + player.getName() + "<split>" + comando.replace("$bungeecord_chat$", "");
                    }
                    else if (comando.startsWith("$bungeecord_message$")) {
                        final_command = "message<split>" + player.getName() + "<split>" + comando.replace("$bungeecord_message$", "");
                    }
                    else if (comando.startsWith("$bungeecord_broadcast_message$")) {
                        final_command = "broadcast_message<split>" + comando.replace("$bungeecord_broadcast_message$", "");
                    }
                    PluginMessageEvent.instance.send(player, final_command);
                }
                else if (comando.startsWith("$RUN_CONSOLE$")) {
                    comando = comando.replace("$RUN_CONSOLE$", "");
                    if (comando.startsWith("/")) {
                        comando = comando.replaceFirst("/", "");
                    }
                    Main.instance.RunCommandsAsConsoleSender(comando);
                }
                else if (!Main.RUN_COMMANDS_EXECUTING_MODE || comando.startsWith("$PERFORM_COMMAND$")) {
                    comando = comando.replace("$PERFORM_COMMAND$", "");
                    if (comando.startsWith("/")) {
                        comando = comando.replaceFirst("/", "");
                    }
                    player.performCommand(comando);
                }
                else {
                    player.chat(comando);
                }
                if (CheckExecutionMode.isRunningAnCommand.contains(player.getName())) {
                    CheckExecutionMode.isRunningAnCommand.remove(player.getName());
                }
            }
            if (DispatchCommands.OppedPlayers.contains(player)) {
                DispatchCommands.log.info("[Mycmd] Removed the op status to " + player.getName());
                player.setOp(false);
                DispatchCommands.OppedPlayers.remove(player);
            }
        }
    }
    
    public static void RemovePlayerFromOpStatus(final Player p) {
        Main.instance.getServer().getScheduler().scheduleSyncDelayedTask((Plugin)Main.instance, (Runnable)new Runnable() {
            @Override
            public void run() {
                try {
                    DispatchCommands.log.info("[MyCmd][Task] Checking if the player " + p.getName() + " is still OP...");
                    if (p.isOp()) {
                        DispatchCommands.log.severe("[MyCmd] The player " + p.getName() + "still have the operator (OP) status! Something went wrong...? Removing it now.");
                    }
                    p.setOp(false);
                    if (p.isOp()) {
                        DispatchCommands.RemovePlayerFromOpStatus(p);
                    }
                }
                catch (final Exception ex) {}
            }
        }, 20L);
    }
}
