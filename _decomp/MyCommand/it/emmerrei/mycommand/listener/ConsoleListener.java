// 
// Decompiled by Procyon v0.6.0
// 

package it.emmerrei.mycommand.listener;

import com.google.common.base.Joiner;
import org.bukkit.entity.Entity;
import me.clip.placeholderapi.PlaceholderAPI;
import it.emmerrei.mycommand.execute.types.RawText;
import it.emmerrei.mycommand.utilities.CustomLogger;
import net.kyori.adventure.text.minimessage.MiniMessage;
import org.bukkit.plugin.Plugin;
import org.bukkit.configuration.file.FileConfiguration;
import it.emmerrei.mycommand.utilities.ScriptSystem;
import it.emmerrei.mycommand.execute.types.Tasks;
import it.emmerrei.mycommand.execute.types.AliasType;
import it.emmerrei.mycommand.execute.types.Leaderboard;
import it.emmerrei.mycommand.execute.DispatchCommands;
import it.emmerrei.mycommand.execute.CheckExecutionMode;
import org.bukkit.World;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import it.emmerrei.mycommand.utilities.enums.ExecuteForType;
import it.emmerrei.mycommand.utilities.Language;
import it.emmerrei.mycommand.utilities.ReplaceVariables;
import org.bukkit.event.EventHandler;
import java.util.List;
import org.bukkit.command.CommandSender;
import java.util.Iterator;
import it.emmerrei.mycommand.utilities.enums.CommandsType;
import it.emmerrei.mycommand.MyCommand;
import it.emmerrei.mycommand.LoadCommands;
import java.util.ArrayList;
import org.bukkit.event.server.ServerCommandEvent;
import java.util.logging.Logger;
import it.emmerrei.mycommand.Main;
import org.bukkit.event.Listener;

public class ConsoleListener implements Listener
{
    static Main plugin;
    static Logger log;
    
    static {
        ConsoleListener.log = Logger.getLogger("Minecraft");
    }
    
    public ConsoleListener(final Main plugin) {
        ConsoleListener.plugin = plugin;
    }
    
    @EventHandler
    public void onServerCommand(final ServerCommandEvent event) {
        final String[] args = event.getCommand().split(" ");
        String comando = "";
        try {
            comando = args[0];
        }
        catch (final Exception e2) {
            ConsoleListener.log.info("[MyCmd] Error : No argument(s) found in typed command.");
            return;
        }
        if (!Main.COMMANDS_NAME.containsKey("/" + comando.toLowerCase())) {
            return;
        }
        final ArrayList<String> AllTheCommandWhoStartWithTheSamePiece = new ArrayList<String>();
        for (final String s : Main.COMMANDS_NAME.keySet()) {
            if (s.split(" ")[0].equals("/" + comando.toLowerCase())) {
                AllTheCommandWhoStartWithTheSamePiece.add(s);
            }
        }
        final ArrayList<String> AllTheCommandWhoStartWithTheSamePieceLenghtOrder = new ArrayList<String>();
        int LongerCommandFound = 0;
        for (final String s2 : AllTheCommandWhoStartWithTheSamePiece) {
            if (s2.split(" ").length > LongerCommandFound) {
                LongerCommandFound = s2.split(" ").length;
            }
        }
        while (LongerCommandFound > 0) {
            for (final String s2 : AllTheCommandWhoStartWithTheSamePiece) {
                if (s2.split(" ").length >= LongerCommandFound && !AllTheCommandWhoStartWithTheSamePieceLenghtOrder.contains(s2)) {
                    AllTheCommandWhoStartWithTheSamePieceLenghtOrder.add(s2);
                }
            }
            --LongerCommandFound;
        }
        for (final MyCommand command : LoadCommands.Plugin_Commands) {
            final String comandodaeseguire = command.getCommand();
            comando = "/" + args[0];
            int lunghezza = 0;
            for (int x = 1; x < comandodaeseguire.split(" ").length; ++x) {
                if (event.getCommand().split(" ").length > x) {
                    comando = String.valueOf(comando) + " " + event.getCommand().split(" ")[x];
                    ++lunghezza;
                }
            }
            if (comando.equalsIgnoreCase(comandodaeseguire)) {
                if (command.isRegistered()) {
                    return;
                }
                boolean command_match = true;
                if (AllTheCommandWhoStartWithTheSamePieceLenghtOrder.size() > 1) {
                    String toCheck = "/" + args[0];
                    for (final String s3 : AllTheCommandWhoStartWithTheSamePieceLenghtOrder) {
                        command_match = false;
                        for (int c = 1; c < s3.split(" ").length; ++c) {
                            if (args.length > c) {
                                toCheck = String.valueOf(toCheck) + " " + args[c];
                            }
                        }
                        if (s3.equalsIgnoreCase(toCheck)) {
                            command_match = (Main.COMMANDS_NAME.containsKey(toCheck.toLowerCase()) && Main.COMMANDS_NAME.get(toCheck.toLowerCase()).equalsIgnoreCase(command.getName()));
                            break;
                        }
                        command_match = false;
                        command_match = false;
                        toCheck = "/" + args[0];
                    }
                }
                if (!command_match) {
                    continue;
                }
                final CommandSender sender = event.getSender();
                final List<String> new_runcmd = new ArrayList<String>();
                for (final String toadd : command.getCommandsToRun()) {
                    new_runcmd.add(toadd);
                }
                ExecuteCommandFromConsole(command, sender, args, event.getCommand(), lunghezza, new_runcmd, false);
                if (command.getTypes().contains(CommandsType.ADD_PERMISSION)) {
                    sender.sendMessage("[MyCmd] This command have ADD_PERMISSIONS type");
                }
                else if (command.getTypes().contains(CommandsType.WARMUP) || command.getTypes().contains(CommandsType.COOLDOWN)) {
                    sender.sendMessage("[MyCmd] This command have WARMUP or COOLDOWN type. Bypassed. ");
                }
                else if (command.getTypes().contains(CommandsType.ADD_COST)) {
                    sender.sendMessage("[MyCmd] This command have ADD_COST command type. Bypassed. ");
                }
                else if (!command.hasOverlay()) {
                    event.setCommand("emptycommand");
                }
            }
        }
    }
    
    public static void ExecuteCommandFromConsole(final MyCommand command, final CommandSender sender, final String[] args, final String EventGetCommand, final int lunghezza, final List<String> runcmd, final boolean running_from_task) {
        String argumentstyped = "";
        for (int i = 1; i < args.length; ++i) {
            if (i == 1) {
                argumentstyped = args[i];
            }
            else {
                argumentstyped = String.valueOf(argumentstyped) + " " + args[i];
            }
        }
        if (command.getRequiredArgs() > 0 && args.length - 1 < lunghezza + command.getRequiredArgs()) {
            if (command.getErrorMessage() != null) {
                String Error = command.getErrorMessage();
                Error = ReplaceVariablesForConsole(Error, argumentstyped, lunghezza, ReplaceVariables.ReplaceExceptions.NORMAL_MODE);
                sender.sendMessage(Error);
            }
            else {
                sender.sendMessage(String.valueOf(Language.COMMAND_ARGS_LINE1) + "§6(§e" + (args.length - 1) + "§6/§e" + (lunghezza + command.getRequiredArgs()) + "§6)");
            }
            return;
        }
        if (!command.getExecuteFor().equals(ExecuteForType.SENDER)) {
            final ArrayList<Player> ExecuteForPlayers = new ArrayList<Player>();
            if (command.getExecuteFor().equals(ExecuteForType.ONLINE_PLAYERS)) {
                for (final Player p : Bukkit.getOnlinePlayers()) {
                    ExecuteForPlayers.add(p);
                }
            }
            else if (command.getExecuteFor().equals(ExecuteForType.WORLD_PLAYERS)) {
                for (final Player p : Bukkit.getWorlds().get(0).getPlayers()) {
                    ExecuteForPlayers.add(p);
                }
            }
            CheckExecutionMode.ConsoleIsExecuting = true;
            for (final Player player : ExecuteForPlayers) {
                try {
                    if (!CheckExecutionMode.isRunningAnCommand.contains(player.getName())) {
                        CheckExecutionMode.isRunningAnCommand.add(player.getName());
                    }
                    DispatchCommands.ExecuteMyCommandCommands(player, command, argumentstyped, EventGetCommand, lunghezza);
                    if (!CheckExecutionMode.isRunningAnCommand.contains(player.getName())) {
                        continue;
                    }
                    CheckExecutionMode.isRunningAnCommand.remove(player.getName());
                }
                catch (final Exception ex) {}
            }
            CheckExecutionMode.ConsoleIsExecuting = false;
            return;
        }
        if (command.getTypes().contains(CommandsType.ADD_PERMISSION) || command.getTypes().contains(CommandsType.WARMUP) || command.getTypes().contains(CommandsType.COOLDOWN) || command.getTypes().contains(CommandsType.ADD_COST)) {
            return;
        }
        if (command.getTypes().contains(CommandsType.RUN_COMMAND_RANDOM) || command.getTypes().contains(CommandsType.RUN_AS_OPERATOR) || command.getTypes().contains(CommandsType.ICON_MENU) || command.getTypes().contains(CommandsType.SCOREBOARD) || command.getTypes().contains(CommandsType.EXP_BAR) || command.getTypes().contains(CommandsType.BLOCK_PATTERN) || command.getTypes().contains(CommandsType.MERCHANT) || command.getTypes().contains(CommandsType.LIVE_CHAT)) {
            sender.sendMessage("[MyCmd] This command include an incompatible type with the console");
            return;
        }
        if (command.getTypes().contains(CommandsType.TEXT) || command.getTypes().contains(CommandsType.BROADCAST_TEXT) || command.getTypes().contains(CommandsType.TITLE) || command.getTypes().contains(CommandsType.BROADCAST_TITLE) || command.getTypes().contains(CommandsType.HOLOGRAPHIC_TEXT) || command.getTypes().contains(CommandsType.ACTION_BAR) || command.getTypes().contains(CommandsType.RAW_TEXT) || command.getTypes().contains(CommandsType.BROADCAST_RAW_TEXT) || command.getTypes().contains(CommandsType.BROADCAST_ACTION_BAR) || command.getTypes().contains(CommandsType.BOOK) || command.getTypes().contains(CommandsType.MINI_MESSAGE)) {
            String BroadcastPermissionNode = null;
            if (command.getExtraFieldsString().containsKey("broadcast_message_permission_node")) {
                BroadcastPermissionNode = command.getExtraFieldsString().get("broadcast_message_permission_node");
            }
            ExecuteTextFromConsole(command.getText(), command.getTypes(), sender, "command " + argumentstyped, EventGetCommand, lunghezza, command.getDelayinSec(), BroadcastPermissionNode);
        }
        if (command.getTypes().contains(CommandsType.LEADERBOARD)) {
            Leaderboard.Show_Leaderboard(command, sender);
        }
        if (command.getTypes().contains(CommandsType.ALIAS)) {
            AliasType.ExecuteAliasForConsole(command, sender, args, argumentstyped, lunghezza);
        }
        if (command.getTypes().contains(CommandsType.RUN_COMMAND_TASK) && !running_from_task) {
            Tasks.Prepare(command, null, "command " + argumentstyped, EventGetCommand, lunghezza, ReplaceVariables.ReplaceExceptions.NORMAL_MODE, false);
        }
        if (command.getTypes().contains(CommandsType.RUN_COMMAND) || command.getTypes().contains(CommandsType.RUN_CONSOLE_RANDOM) || command.getTypes().contains(CommandsType.RUN_CONSOLE) || (command.getTypes().contains(CommandsType.RUN_COMMAND_TASK) && running_from_task)) {
            boolean havedelay = false;
            Long delaytimer = command.getDelayinSec();
            if (command.getTypes().contains(CommandsType.RUN_CONSOLE_RANDOM)) {
                final int maxrnd = runcmd.size();
                final int rnd = (int)(maxrnd * Math.random());
                final String comandorandom = runcmd.get(rnd);
                runcmd.clear();
                runcmd.add(comandorandom);
            }
            boolean execute_script = true;
            boolean executing_if = false;
            boolean execute_variables_or_playerdata = true;
            int cicles = 0;
            for (String consolecommand : runcmd) {
                havedelay = false;
                if (consolecommand.startsWith("$Script$")) {
                    if (consolecommand.startsWith("$Script$%elseif%") && executing_if) {
                        execute_script = false;
                        return;
                    }
                    if (consolecommand.startsWith("$Script$%PlayerData") && !executing_if && !execute_variables_or_playerdata) {
                        continue;
                    }
                    if (consolecommand.startsWith("$Script$%Variable") && !executing_if && !execute_variables_or_playerdata) {
                        continue;
                    }
                    if (consolecommand.startsWith("$Script$%else%")) {
                        if (executing_if) {
                            execute_script = false;
                            return;
                        }
                        execute_script = true;
                        execute_variables_or_playerdata = true;
                    }
                    else if (ScriptSystem.CheckConsoleScripts(consolecommand, sender, "command " + argumentstyped, lunghezza)) {
                        execute_script = true;
                        execute_variables_or_playerdata = true;
                        if (consolecommand.startsWith("$Script$%Variable") || consolecommand.startsWith("$Script$%PlayerData")) {
                            continue;
                        }
                        executing_if = true;
                    }
                    else {
                        execute_variables_or_playerdata = false;
                        execute_script = false;
                    }
                }
                else {
                    if (!execute_script) {
                        continue;
                    }
                    if (consolecommand.startsWith("%PlayerOptions%")) {
                        continue;
                    }
                    if (consolecommand.contains("$delay$")) {
                        havedelay = true;
                        consolecommand = consolecommand.replace("$delay$", "");
                        if (consolecommand.startsWith("<") && consolecommand.contains(">")) {
                            try {
                                String delay = consolecommand.split("<")[1];
                                delay = delay.split(">")[0];
                                String replaceddelay = ReplaceVariablesForConsole(delay, argumentstyped, lunghezza, ReplaceVariables.ReplaceExceptions.NORMAL_MODE);
                                replaceddelay = replaceddelay.replace(">", "");
                                delaytimer = Long.valueOf(replaceddelay);
                                consolecommand = consolecommand.replace("<" + delay + ">", "");
                            }
                            catch (final Exception e) {
                                ConsoleListener.log.info("[MyCmd] An error occurred trying to get the long value after $delay$ in the command " + command.getName() + " Err. (" + e + ")" + " Line: " + consolecommand);
                            }
                        }
                    }
                    if (consolecommand.contains("/")) {
                        consolecommand = consolecommand.replaceFirst("/", "");
                    }
                    if (consolecommand.contains("$arg")) {
                        int HighestArgsFoundInTheString = 1;
                        boolean require_fields = true;
                        if (Main.instance.commands_Configuration.get(command.getFileName()).isSet(String.valueOf(command.getName()) + ".require_all_arguments")) {
                            require_fields = Main.instance.commands_Configuration.get(command.getFileName()).getBoolean(String.valueOf(command.getName()) + ".require_all_arguments");
                        }
                        final ArrayList<String> AllArgumentsTyped = new ArrayList<String>();
                        String NewCommandToExecute = consolecommand;
                        int index1 = 0;
                        for (final String s : args) {
                            if (lunghezza > 0 && lunghezza > index1) {
                                ++index1;
                            }
                            else {
                                AllArgumentsTyped.add(s);
                            }
                        }
                        if (NewCommandToExecute.contains("$multiargs")) {
                            int allArgsintheStringbeforeMultiargs = 0;
                            boolean exit = false;
                            String[] split;
                            for (int length2 = (split = NewCommandToExecute.split(" ")).length, n2 = 0; n2 < length2; ++n2) {
                                final String s2 = split[n2];
                                for (int j = 1; j < Main.MAX_ARGUMENTS; ++j) {
                                    if (s2.contains("multiargs")) {
                                        exit = true;
                                        break;
                                    }
                                    if (s2.contains("$arg" + j)) {
                                        ++allArgsintheStringbeforeMultiargs;
                                    }
                                }
                                if (exit) {
                                    break;
                                }
                            }
                            String toreplace = "";
                            boolean first = true;
                            if (AllArgumentsTyped.size() > allArgsintheStringbeforeMultiargs) {
                                for (final String s3 : AllArgumentsTyped) {
                                    if (AllArgumentsTyped.indexOf(s3) > allArgsintheStringbeforeMultiargs) {
                                        if (first) {
                                            toreplace = s3;
                                            first = false;
                                        }
                                        else {
                                            toreplace = String.valueOf(toreplace) + " " + s3;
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
                        consolecommand = NewCommandToExecute;
                        if (args.length <= lunghezza + HighestArgsFoundInTheString) {
                            if (command.getErrorMessage() != null) {
                                String Error2 = command.getErrorMessage();
                                Error2 = ReplaceVariablesForConsole(Error2, argumentstyped, lunghezza, ReplaceVariables.ReplaceExceptions.NORMAL_MODE);
                                sender.sendMessage(Error2);
                            }
                            else {
                                sender.sendMessage(String.valueOf(Language.COMMAND_ARGS_LINE1) + "§6(§e" + (AllArgumentsTyped.size() - 1) + "§6/§e" + HighestArgsFoundInTheString + "§6)");
                                sender.sendMessage(String.valueOf(Language.COMMAND_ARGS_LINE2) + "§6" + consolecommand);
                            }
                            return;
                        }
                    }
                    else if (consolecommand.contains("$multiargs")) {
                        consolecommand = consolecommand.replace("$multiargs", argumentstyped);
                    }
                    consolecommand = ReplaceVariablesForConsole(consolecommand, argumentstyped, lunghezza, ReplaceVariables.ReplaceExceptions.NORMAL_MODE);
                    if (havedelay) {
                        final MyCommand fcommand = command;
                        final CommandSender fsender = sender;
                        final String fEventGetCommand = EventGetCommand;
                        final String[] fargs = args;
                        final int flunghezza = lunghezza;
                        final List<String> fruncmd = new ArrayList<String>();
                        int count = 0;
                        for (final String s2 : runcmd) {
                            if (count > cicles) {
                                fruncmd.add(s2);
                            }
                            ++count;
                        }
                        final List<String> RemovedCommand_List = new ArrayList<String>();
                        if (!consolecommand.equalsIgnoreCase("")) {
                            RemovedCommand_List.add(consolecommand);
                        }
                        ConsoleListener.plugin.getServer().getScheduler().scheduleSyncDelayedTask((Plugin)ConsoleListener.plugin, (Runnable)new Runnable() {
                            @Override
                            public void run() {
                                try {
                                    if (!RemovedCommand_List.isEmpty()) {
                                        ConsoleListener.ExecuteCommandFromConsole(fcommand, fsender, fargs, fEventGetCommand, flunghezza, RemovedCommand_List, false);
                                    }
                                }
                                catch (final Exception ex) {}
                                try {
                                    if (!fruncmd.isEmpty()) {
                                        ConsoleListener.ExecuteCommandFromConsole(fcommand, fsender, fargs, fEventGetCommand, flunghezza, fruncmd, false);
                                    }
                                }
                                catch (final Exception ex2) {}
                            }
                        }, (long)delaytimer);
                        return;
                    }
                    if (consolecommand.startsWith("%Repeat%")) {
                        if (consolecommand.split("%").length > 3) {
                            int times = 0;
                            try {
                                times = Integer.valueOf(consolecommand.split("%")[2]);
                                for (int l = 0; l < times; ++l) {
                                    ConsoleListener.plugin.RunCommandsAsConsoleSender(consolecommand.split("%")[3]);
                                }
                            }
                            catch (final NumberFormatException e2) {
                                ConsoleListener.log.info("[MyCmd] Impossible get how many times repeat the command! Try with %Repeat%2%/command");
                            }
                        }
                        else {
                            ConsoleListener.log.info("[MyCmd] Not found how many times repeat the command! Try with %Repeat%2%/command");
                        }
                    }
                    else {
                        if (!Main.FIX_FOR_OLD_VERSION_AT_SELECTORS && Main.DEBUG_USE_AT_SELECTORS_PLACEHOLDERS) {
                            consolecommand = selectorAPIhandle(sender, consolecommand);
                        }
                        if (consolecommand.startsWith("$text$") || consolecommand.startsWith("$broadcasttext$") || consolecommand.startsWith("$log$") || consolecommand.startsWith("$mm$")) {
                            if (consolecommand.startsWith("$mm$")) {
                                consolecommand = consolecommand.replace("$mm$", "");
                                final MiniMessage mm = MiniMessage.miniMessage();
                                final String cleanmessage = mm.stripTags(consolecommand);
                                sender.sendMessage(cleanmessage);
                            }
                            else if (consolecommand.startsWith("$broadcasttext$")) {
                                consolecommand = consolecommand.replace("$broadcasttext$", "");
                                Bukkit.getServer().broadcastMessage(consolecommand);
                            }
                            else if (consolecommand.startsWith("$log$")) {
                                consolecommand = consolecommand.replace("$log$", "");
                                ConsoleListener.log.info(consolecommand);
                                if (Main.instance.commands_Configuration.get(command.getFileName()).isSet(String.valueOf(command.getName()) + ".log_filename")) {
                                    final String filename = Main.instance.commands_Configuration.get(command.getFileName()).getString(String.valueOf(command.getName()) + ".log_filename");
                                    CustomLogger.writeLog(consolecommand, filename);
                                }
                            }
                            else {
                                consolecommand = consolecommand.replace("$text$", "");
                                sender.sendMessage(consolecommand);
                            }
                        }
                        else {
                            ConsoleListener.plugin.RunCommandsAsConsoleSender(consolecommand);
                        }
                    }
                    ++cicles;
                }
            }
        }
    }
    
    public static void ExecuteTextFromConsole(final List<String> testo, final List<CommandsType> Types, final CommandSender sender, final String ArgumentsTyped, final String EventGetCommand, final int lunghezza, final Long delaytimer, final String BroadcastPermission) {
        Long texttimer = delaytimer;
        for (String s : testo) {
            s = ReplaceVariablesForConsole(s, ArgumentsTyped, lunghezza, ReplaceVariables.ReplaceExceptions.NORMAL_MODE);
            int TimesToRepeat = 1;
            if (s.startsWith("%Repeat%")) {
                if (s.split("%").length > 3) {
                    try {
                        TimesToRepeat = Integer.valueOf(s.split("%")[2]);
                        s = s.split("%")[3];
                    }
                    catch (final NumberFormatException e) {
                        ConsoleListener.log.info("[MyCmd] Impossible get how many times repeat the text! Try with %Repeat%2%Text");
                    }
                }
                else {
                    ConsoleListener.log.info("[MyCmd] Not found how many times repeat the text! Try with %Repeat%2%Text");
                }
            }
            for (int i = 0; i < TimesToRepeat; ++i) {
                if (s.startsWith("$delay$")) {
                    final String fs = s.replace("$delay$", "");
                    final CommandSender fsender = sender;
                    final List<CommandsType> fTypes = Types;
                    final String fBroadcastPermission = BroadcastPermission;
                    Bukkit.getServer().getScheduler().scheduleSyncDelayedTask((Plugin)Main.instance, (Runnable)new Runnable() {
                        @Override
                        public void run() {
                            if (fTypes.contains(CommandsType.BROADCAST_ACTION_BAR)) {
                                for (final Player p : Bukkit.getOnlinePlayers()) {
                                    RawText.sendActionBar(p, fs);
                                }
                                fsender.sendMessage(fs);
                            }
                            else if (fTypes.contains(CommandsType.BROADCAST_RAW_TEXT)) {
                                for (final Player p : Bukkit.getOnlinePlayers()) {
                                    RawText.sendRaw(p, fs, ReplaceVariables.ReplaceExceptions.NORMAL_MODE, true, true);
                                }
                                fsender.sendMessage(fs);
                            }
                            else if (fTypes.contains(CommandsType.BROADCAST_TEXT)) {
                                if (fBroadcastPermission != null) {
                                    for (final Player p : Bukkit.getOnlinePlayers()) {
                                        if (Main.instance.checkPermissions(p, fBroadcastPermission)) {
                                            p.sendMessage(fs);
                                        }
                                    }
                                    fsender.sendMessage(fs);
                                }
                                else {
                                    Bukkit.getServer().broadcastMessage(fs);
                                }
                            }
                            else if (Types.contains(CommandsType.MINI_MESSAGE)) {
                                final MiniMessage mm = MiniMessage.miniMessage();
                                final String cleanmessage = mm.stripTags(fs);
                                sender.sendMessage(cleanmessage);
                            }
                            else {
                                fsender.sendMessage(fs);
                            }
                        }
                    }, (long)texttimer);
                    texttimer += delaytimer;
                }
                else if (Types.contains(CommandsType.BROADCAST_ACTION_BAR)) {
                    for (final Player p : Bukkit.getOnlinePlayers()) {
                        RawText.sendActionBar(p, s);
                    }
                    sender.sendMessage(s);
                }
                else if (Types.contains(CommandsType.BROADCAST_RAW_TEXT)) {
                    for (final Player p : Bukkit.getOnlinePlayers()) {
                        RawText.sendRaw(p, s, ReplaceVariables.ReplaceExceptions.NORMAL_MODE, true, true);
                    }
                    sender.sendMessage(s);
                }
                else if (Types.contains(CommandsType.BROADCAST_TEXT)) {
                    if (BroadcastPermission != null) {
                        for (final Player p : Bukkit.getOnlinePlayers()) {
                            if (Main.instance.checkPermissions(p, BroadcastPermission)) {
                                p.sendMessage(s);
                            }
                        }
                        sender.sendMessage(s);
                    }
                    else {
                        Bukkit.getServer().broadcastMessage(s);
                    }
                }
                else if (Types.contains(CommandsType.MINI_MESSAGE)) {
                    final MiniMessage mm = MiniMessage.miniMessage();
                    final String cleanmessage = mm.stripTags(s);
                    sender.sendMessage(cleanmessage);
                }
                else {
                    sender.sendMessage(s);
                }
            }
        }
    }
    
    public static String ReplaceVariablesForConsole(String s, final String CommandTypedinChat, final int lunghezza, final ReplaceVariables.ReplaceExceptions Exceptions) {
        try {
            if (s.startsWith("$NoReplace")) {
                s = s.replace("$NoReplace", "");
                return s;
            }
            if (!Exceptions.equals(ReplaceVariables.ReplaceExceptions.NO_CUSTOM_VARIABLES)) {
                s = ReplaceVariables.ReplaceCustomVariables(s);
            }
            s = ReplaceVariables.ReplaceArgs(s, CommandTypedinChat, lunghezza);
            s = s.replace("$space", " ");
            s = s.replace("$player", "Console");
            s = s.replace("$health", "20");
            s = s.replace("$world", "world");
            s = s.replace("$food", "20");
            s = s.replace("$exp", "0");
            s = s.replace("$gamemode", "CONSOLE");
            s = s.replace("$level", "0");
            s = s.replace("$lastdamage", "0");
            if (!Exceptions.equals(ReplaceVariables.ReplaceExceptions.NO_COLORCODE)) {
                s = ReplaceVariables.ReplaceColors(s, true);
            }
            s = ReplaceVariables.ReplaceinCommon(s);
            if (s.contains("$PlayerData") || s.contains("$PlayerDataFor")) {
                s = ReplaceVariables.ReplacePlayerData(s, null);
            }
            if (Main.USE_PLACE_HOLDER_API) {
                s = PlaceholderAPI.setPlaceholders((Player)null, s);
            }
        }
        catch (final Exception e) {
            ConsoleListener.log.info("[Mycmd] An error occurred on console variable replace.");
        }
        return s;
    }
    
    private static String selectorAPIhandle(final CommandSender sender, final String command) {
        final String[] args = command.split(" ");
        for (int i = 0; i < args.length; ++i) {
            final String arg = args[i];
            if (arg.startsWith("@")) {
                try {
                    final List<Entity> selected = Bukkit.getServer().selectEntities(sender, arg);
                    if (selected.size() == 1) {
                        final Entity entity = selected.iterator().next();
                        args[i] = ((entity instanceof Player) ? entity.getName() : entity.getUniqueId().toString());
                    }
                }
                catch (final IllegalArgumentException ex) {}
            }
        }
        return Joiner.on(' ').join((Object[])args);
    }
}
