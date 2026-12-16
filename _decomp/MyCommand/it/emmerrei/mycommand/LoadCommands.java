// 
// Decompiled by Procyon v0.6.0
// 

package it.emmerrei.mycommand;

import java.util.Set;
import java.util.Iterator;
import it.emmerrei.mycommand.utilities.Language;
import it.emmerrei.mycommand.utilities.enums.CommandExecutionMode;
import java.util.List;
import java.util.HashMap;
import it.emmerrei.mycommand.utilities.enums.ExecuteForType;
import it.emmerrei.mycommand.utilities.enums.CommandsType;
import org.bukkit.configuration.file.FileConfiguration;
import java.util.ArrayList;
import java.util.logging.Logger;

public class LoadCommands
{
    static Logger log;
    public static ArrayList<MyCommand> Plugin_Commands;
    
    static {
        LoadCommands.log = Logger.getLogger("Minecraft");
        LoadCommands.Plugin_Commands = new ArrayList<MyCommand>();
    }
    
    public static void LoadCommandsFromConfigFile() {
        LoadCommands.Plugin_Commands.clear();
        int i = 1;
        for (final String filename : Main.instance.commands_Configuration.keySet()) {
            final String[] Commands = Main.instance.commands_Configuration.get(filename).getConfigurationSection("").getKeys(false).toArray(new String[0]);
            String[] array;
            for (int length = (array = Commands).length, j = 0; j < length; ++j) {
                final String command_to_load = array[j];
                final int Position = i;
                String Name = null;
                String Command = null;
                final List<String> Aliases = new ArrayList<String>();
                final List<CommandsType> Types = new ArrayList<CommandsType>();
                String Alias = null;
                List<String> Text = new ArrayList<String>();
                List<String> CommandsToRun = new ArrayList<String>();
                boolean PermissionRequired = true;
                String PermissionNode = null;
                String PermissionErrorMessage = null;
                double Cost = 0.0;
                String ItemCost = null;
                Long Delaytimer = 20L;
                String ErrorMessage = null;
                String IconmenuTitle = "";
                int IconmenuSize = 0;
                List<String> IconmenuCommands = new ArrayList<String>();
                String ScoreboardName = null;
                List<String> ScoreboardText = new ArrayList<String>();
                String BungeeServerName = null;
                List<String> AllowedWorlds = new ArrayList<String>();
                ExecuteForType ExecuteFor = ExecuteForType.SENDER;
                boolean isRegistered = Main.AUTO_REGISTER;
                final HashMap<Integer, List<String>> TabCompletions = new HashMap<Integer, List<String>>();
                CommandExecutionMode ExMode = CommandExecutionMode.NORMAL;
                final HashMap<String, String> ExtraFieldsString = new HashMap<String, String>();
                final HashMap<String, List<String>> ExtraFieldsStringList = new HashMap<String, List<String>>();
                boolean hasOverlay = false;
                int required_args = 0;
                List<String> Disable_on = new ArrayList<String>();
                Name = command_to_load;
                if (Main.instance.commands_Configuration.get(filename).isSet(String.valueOf(command_to_load) + ".command")) {
                    Command = Main.instance.commands_Configuration.get(filename).getString(String.valueOf(command_to_load) + ".command");
                }
                if (Main.instance.commands_Configuration.get(filename).isSet(String.valueOf(command_to_load) + ".type")) {
                    boolean is_a_list = false;
                    try {
                        final List<String> check = Main.instance.commands_Configuration.get(filename).getStringList(String.valueOf(command_to_load) + ".type");
                        is_a_list = !check.isEmpty();
                    }
                    catch (final Exception e) {
                        is_a_list = false;
                    }
                    if (is_a_list) {
                        for (final String t : Main.instance.commands_Configuration.get(filename).getStringList(String.valueOf(command_to_load) + ".type")) {
                            Types.add(GetSafeTypeFromString(t));
                        }
                    }
                    else {
                        final String Type = Main.instance.commands_Configuration.get(filename).getString(String.valueOf(command_to_load) + ".type");
                        Types.add(GetSafeTypeFromString(Type));
                    }
                }
                else {
                    Types.add(CommandsType.INVALID_TYPE);
                }
                if (Main.instance.commands_Configuration.get(filename).isSet(String.valueOf(command_to_load) + ".alias")) {
                    Alias = Main.instance.commands_Configuration.get(filename).getString(String.valueOf(command_to_load) + ".alias");
                }
                if (Main.instance.commands_Configuration.get(filename).isSet(String.valueOf(command_to_load) + ".text")) {
                    Text = Main.instance.commands_Configuration.get(filename).getStringList(String.valueOf(command_to_load) + ".text");
                }
                else {
                    Text.add("Empty");
                }
                if (Main.instance.commands_Configuration.get(filename).isSet(String.valueOf(command_to_load) + ".runcmd")) {
                    CommandsToRun = Main.instance.commands_Configuration.get(filename).getStringList(String.valueOf(command_to_load) + ".runcmd");
                }
                else {
                    CommandsToRun.add("Empty");
                }
                if (Main.instance.commands_Configuration.get(filename).isSet(String.valueOf(command_to_load) + ".permission-required")) {
                    PermissionRequired = Main.instance.commands_Configuration.get(filename).getBoolean(String.valueOf(command_to_load) + ".permission-required");
                }
                if (Main.instance.commands_Configuration.get(filename).isSet(String.valueOf(command_to_load) + ".permission-node")) {
                    PermissionNode = Main.instance.commands_Configuration.get(filename).getString(String.valueOf(command_to_load) + ".permission-node");
                }
                else if (Main.USE_NAME_INSTEAD_OF_ID_IN_THE_PERMISSION_NAME) {
                    PermissionNode = "mycommand.cmd." + Name;
                }
                else {
                    PermissionNode = "mycommand.cmd." + Position;
                }
                if (Main.instance.commands_Configuration.get(filename).isSet(String.valueOf(command_to_load) + ".permission-error")) {
                    PermissionErrorMessage = Main.instance.commands_Configuration.get(filename).getString(String.valueOf(command_to_load) + ".permission-error");
                }
                else {
                    PermissionErrorMessage = Language.NO_PERMISSIONS;
                }
                if (Main.instance.commands_Configuration.get(filename).isSet(String.valueOf(command_to_load) + ".cost")) {
                    Cost = Main.instance.commands_Configuration.get(filename).getDouble(String.valueOf(command_to_load) + ".cost");
                }
                if (Main.instance.commands_Configuration.get(filename).isSet(String.valueOf(command_to_load) + ".itemcost")) {
                    ItemCost = Main.instance.commands_Configuration.get(filename).getString(String.valueOf(command_to_load) + ".itemcost");
                }
                if (Main.instance.commands_Configuration.get(filename).isSet(String.valueOf(command_to_load) + ".delaytimer")) {
                    ExtraFieldsString.put("delaytimer_format", "SECONDS");
                    if (Main.instance.commands_Configuration.get(filename).isSet(String.valueOf(command_to_load) + ".delaytimer_format")) {
                        if (Main.instance.commands_Configuration.get(filename).getString(String.valueOf(command_to_load) + ".delaytimer_format").equalsIgnoreCase("TICKS")) {
                            ExtraFieldsString.put("delaytimer_format", "TICKS");
                            Delaytimer = Main.instance.commands_Configuration.get(filename).getLong(String.valueOf(command_to_load) + ".delaytimer");
                        }
                        else {
                            Delaytimer = Main.instance.commands_Configuration.get(filename).getLong(String.valueOf(command_to_load) + ".delaytimer") * 20L;
                        }
                    }
                    else {
                        Delaytimer = Main.instance.commands_Configuration.get(filename).getLong(String.valueOf(command_to_load) + ".delaytimer") * 20L;
                    }
                }
                if (Main.instance.commands_Configuration.get(filename).isSet(String.valueOf(command_to_load) + ".error-message")) {
                    ErrorMessage = Main.instance.commands_Configuration.get(filename).getString(String.valueOf(command_to_load) + ".error-message");
                }
                if (Main.instance.commands_Configuration.get(filename).isSet(String.valueOf(command_to_load) + ".error_message")) {
                    ErrorMessage = Main.instance.commands_Configuration.get(filename).getString(String.valueOf(command_to_load) + ".error_message");
                }
                if (Main.instance.commands_Configuration.get(filename).isSet(String.valueOf(command_to_load) + ".disable_on")) {
                    Disable_on = Main.instance.commands_Configuration.get(filename).getStringList(String.valueOf(command_to_load) + ".disable_on");
                }
                if (Main.instance.commands_Configuration.get(filename).isSet(String.valueOf(command_to_load) + ".disable_on_length")) {
                    ExtraFieldsString.put("disable_on_length", Main.instance.commands_Configuration.get(filename).getString(String.valueOf(command_to_load) + ".disable_on_length"));
                }
                if (Main.instance.commands_Configuration.get(filename).isSet(String.valueOf(command_to_load) + ".iconmenu_title")) {
                    IconmenuTitle = Main.instance.commands_Configuration.get(filename).getString(String.valueOf(command_to_load) + ".iconmenu_title");
                }
                if (Main.instance.commands_Configuration.get(filename).isSet(String.valueOf(command_to_load) + ".iconmenu_size")) {
                    IconmenuSize = Main.instance.commands_Configuration.get(filename).getInt(String.valueOf(command_to_load) + ".iconmenu_size");
                }
                if (Main.instance.commands_Configuration.get(filename).isSet(String.valueOf(command_to_load) + ".iconmenu_commands")) {
                    IconmenuCommands = Main.instance.commands_Configuration.get(filename).getStringList(String.valueOf(command_to_load) + ".iconmenu_commands");
                }
                else {
                    IconmenuCommands.add("Empty");
                }
                if (Main.instance.commands_Configuration.get(filename).isSet(String.valueOf(command_to_load) + ".iconmenu_type")) {
                    ExtraFieldsString.put("iconmenu_type", Main.instance.commands_Configuration.get(filename).getString(String.valueOf(command_to_load) + ".iconmenu_type"));
                }
                if (Main.instance.commands_Configuration.get(filename).isSet(String.valueOf(command_to_load) + ".iconmenu_mode")) {
                    ExtraFieldsString.put("iconmenu_type", Main.instance.commands_Configuration.get(filename).getString(String.valueOf(command_to_load) + ".iconmenu_mode"));
                }
                if (Main.instance.commands_Configuration.get(filename).isSet(String.valueOf(command_to_load) + ".iconmenu_autofill")) {
                    ExtraFieldsString.put("iconmenu_autofill", Main.instance.commands_Configuration.get(filename).getString(String.valueOf(command_to_load) + ".iconmenu_autofill"));
                }
                if (Main.instance.commands_Configuration.get(filename).isSet(String.valueOf(command_to_load) + ".iconmenu_itemflags")) {
                    ExtraFieldsStringList.put("iconmenu_itemflags", Main.instance.commands_Configuration.get(filename).getStringList(String.valueOf(command_to_load) + ".iconmenu_itemflags"));
                }
                if (Main.instance.commands_Configuration.get(filename).isSet(String.valueOf(command_to_load) + ".iconmenu_options")) {
                    ExtraFieldsStringList.put("iconmenu_options", Main.instance.commands_Configuration.get(filename).getStringList(String.valueOf(command_to_load) + ".iconmenu_options"));
                }
                if (Main.instance.commands_Configuration.get(filename).isSet(String.valueOf(command_to_load) + ".anvil_title")) {
                    ExtraFieldsString.put("anvil_title", Main.instance.commands_Configuration.get(filename).getString(String.valueOf(command_to_load) + ".anvil_title"));
                }
                if (Main.instance.commands_Configuration.get(filename).isSet(String.valueOf(command_to_load) + ".anvil_slot_text")) {
                    ExtraFieldsString.put("anvil_slot_text", Main.instance.commands_Configuration.get(filename).getString(String.valueOf(command_to_load) + ".anvil_slot_text"));
                }
                if (Main.instance.commands_Configuration.get(filename).isSet(String.valueOf(command_to_load) + ".anvil_left_item")) {
                    ExtraFieldsString.put("anvil_left_item", Main.instance.commands_Configuration.get(filename).getString(String.valueOf(command_to_load) + ".anvil_left_item"));
                }
                if (Main.instance.commands_Configuration.get(filename).isSet(String.valueOf(command_to_load) + ".anvil_right_item")) {
                    ExtraFieldsString.put("anvil_right_item", Main.instance.commands_Configuration.get(filename).getString(String.valueOf(command_to_load) + ".anvil_right_item"));
                }
                if (Main.instance.commands_Configuration.get(filename).isSet(String.valueOf(command_to_load) + ".anvil_commands")) {
                    ExtraFieldsStringList.put("anvil_commands", Main.instance.commands_Configuration.get(filename).getStringList(String.valueOf(command_to_load) + ".anvil_commands"));
                }
                if (Main.instance.commands_Configuration.get(filename).isSet(String.valueOf(command_to_load) + ".scoreboard_name")) {
                    ScoreboardName = Main.instance.commands_Configuration.get(filename).getString(String.valueOf(command_to_load) + ".scoreboard_name");
                }
                if (Main.instance.commands_Configuration.get(filename).isSet(String.valueOf(command_to_load) + ".scoreboard_text")) {
                    ScoreboardText = Main.instance.commands_Configuration.get(filename).getStringList(String.valueOf(command_to_load) + ".scoreboard_text");
                }
                else {
                    ScoreboardText.add("Empty");
                }
                if (Main.instance.commands_Configuration.get(filename).isSet(String.valueOf(command_to_load) + ".scoreboard_refresh_ticks")) {
                    ExtraFieldsString.put("scoreboard_refresh_ticks", Main.instance.commands_Configuration.get(filename).getString(String.valueOf(command_to_load) + ".scoreboard_refresh_ticks"));
                }
                if (Main.instance.commands_Configuration.get(filename).isSet(String.valueOf(command_to_load) + ".scoreboard_rendertype")) {
                    ExtraFieldsString.put("scoreboard_rendertype", Main.instance.commands_Configuration.get(filename).getString(String.valueOf(command_to_load) + ".scoreboard_rendertype"));
                }
                if (Main.instance.commands_Configuration.get(filename).isSet(String.valueOf(command_to_load) + ".scoreboard_title")) {
                    ExtraFieldsStringList.put("scoreboard_title", Main.instance.commands_Configuration.get(filename).getStringList(String.valueOf(command_to_load) + ".scoreboard_title"));
                }
                if (Main.instance.commands_Configuration.get(filename).isSet(String.valueOf(command_to_load) + ".server_name")) {
                    BungeeServerName = Main.instance.commands_Configuration.get(filename).getString(String.valueOf(command_to_load) + ".server_name");
                }
                if (Main.instance.commands_Configuration.get(filename).isSet(String.valueOf(command_to_load) + ".allowed_worlds")) {
                    AllowedWorlds = Main.instance.commands_Configuration.get(filename).getStringList(String.valueOf(command_to_load) + ".allowed_worlds");
                }
                if (Main.instance.commands_Configuration.get(filename).isSet(String.valueOf(command_to_load) + ".executefor")) {
                    ExecuteFor = GetSafeExecuteForTypeFromString(Main.instance.commands_Configuration.get(filename).getString(String.valueOf(command_to_load) + ".executefor"));
                }
                if (Main.instance.commands_Configuration.get(filename).isSet(String.valueOf(command_to_load) + ".aliases")) {
                    for (String alias : Main.instance.commands_Configuration.get(filename).getStringList(String.valueOf(command_to_load) + ".aliases")) {
                        if (alias.startsWith("/")) {
                            alias = alias.replaceFirst("/", "");
                        }
                        Aliases.add(alias);
                    }
                }
                if (Main.instance.commands_Configuration.get(filename).isSet(String.valueOf(command_to_load) + ".registered") || Main.instance.commands_Configuration.get(filename).isSet(String.valueOf(command_to_load) + ".register")) {
                    if (Main.instance.commands_Configuration.get(filename).isSet(String.valueOf(command_to_load) + ".registered")) {
                        isRegistered = Main.instance.commands_Configuration.get(filename).getBoolean(String.valueOf(command_to_load) + ".registered");
                    }
                    else {
                        isRegistered = Main.instance.commands_Configuration.get(filename).getBoolean(String.valueOf(command_to_load) + ".register");
                    }
                    if (Main.instance.commands_Configuration.get(filename).isSet(String.valueOf(command_to_load) + ".tab_completer")) {
                        boolean compatibility = false;
                        try {
                            final Set<String> test = Main.instance.commands_Configuration.get(filename).getConfigurationSection(String.valueOf(command_to_load) + ".tab_completer").getKeys(false);
                            compatibility = true;
                        }
                        catch (final Exception e) {
                            compatibility = false;
                        }
                        if (compatibility) {
                            final String[] Tab_list = Main.instance.commands_Configuration.get(filename).getConfigurationSection(String.valueOf(command_to_load) + ".tab_completer").getKeys(false).toArray(new String[0]);
                            int index = 1;
                            String[] array2;
                            for (int length2 = (array2 = Tab_list).length, k = 0; k < length2; ++k) {
                                final String tab_line = array2[k];
                                TabCompletions.put(index, Main.instance.commands_Configuration.get(filename).getStringList(String.valueOf(command_to_load) + ".tab_completer." + tab_line));
                                ++index;
                            }
                        }
                        else {
                            TabCompletions.put(1, Main.instance.commands_Configuration.get(filename).getStringList(String.valueOf(command_to_load) + ".tab_completer"));
                        }
                    }
                    if (Main.instance.commands_Configuration.get(filename).isSet(String.valueOf(command_to_load) + ".tab_completer_display_mode")) {
                        ExtraFieldsString.put("tab_completer_display_mode", Main.instance.commands_Configuration.get(filename).getString(String.valueOf(command_to_load) + ".tab_completer_display_mode"));
                    }
                }
                if (isRegistered) {
                    if (Types.contains(CommandsType.COOLDOWN) || Types.contains(CommandsType.WARMUP) || Types.contains(CommandsType.ADD_PERMISSION) || Types.contains(CommandsType.WARMUP_AND_COOLDOWN) || Types.contains(CommandsType.ADD_COST)) {
                        LoadCommands.log.info("[MyCmd] It's not possibile register this command type! - Command name : " + Name + " File : " + filename);
                    }
                    else {
                        String Permission = PermissionNode;
                        if (!PermissionRequired) {
                            Permission = null;
                        }
                        String Command_Description = Main.DEFAULT_COMMAND_DESCRIPTION;
                        if (Main.instance.commands_Configuration.get(filename).isSet(String.valueOf(command_to_load) + ".command_description")) {
                            Command_Description = Main.instance.commands_Configuration.get(filename).getString(String.valueOf(command_to_load) + ".command_description");
                        }
                        CommandRegister.registerCommand(Command.replaceFirst("/", ""), Permission, Command_Description, Aliases, TabCompletions, PermissionErrorMessage);
                    }
                }
                if (Main.instance.commands_Configuration.get(filename).isSet(String.valueOf(command_to_load) + ".bar_percentage")) {
                    ExtraFieldsString.put("bar_percentage", Main.instance.commands_Configuration.get(filename).getString(String.valueOf(command_to_load) + ".bar_percentage"));
                }
                if (Main.instance.commands_Configuration.get(filename).isSet(String.valueOf(command_to_load) + ".bar_seconds")) {
                    ExtraFieldsString.put("bar_seconds", Main.instance.commands_Configuration.get(filename).getString(String.valueOf(command_to_load) + ".bar_seconds"));
                }
                if (Main.instance.commands_Configuration.get(filename).isSet(String.valueOf(command_to_load) + ".bar_color")) {
                    ExtraFieldsString.put("bar_color", Main.instance.commands_Configuration.get(filename).getString(String.valueOf(command_to_load) + ".bar_color"));
                }
                if (Main.instance.commands_Configuration.get(filename).isSet(String.valueOf(command_to_load) + ".bar_style")) {
                    ExtraFieldsString.put("bar_style", Main.instance.commands_Configuration.get(filename).getString(String.valueOf(command_to_load) + ".bar_style"));
                }
                if (Main.instance.commands_Configuration.get(filename).isSet(String.valueOf(command_to_load) + ".bar_flag")) {
                    ExtraFieldsString.put("bar_flag", Main.instance.commands_Configuration.get(filename).getString(String.valueOf(command_to_load) + ".bar_flag"));
                }
                if (Main.instance.commands_Configuration.get(filename).isSet(String.valueOf(command_to_load) + ".task_run_immediately")) {
                    ExtraFieldsString.put("task_run_immediately", Main.instance.commands_Configuration.get(filename).getString(String.valueOf(command_to_load) + ".task_run_immediately"));
                }
                if (Main.instance.commands_Configuration.get(filename).isSet(String.valueOf(command_to_load) + ".task_repeat_every_sec")) {
                    ExtraFieldsString.put("task_repeat_every_sec", Main.instance.commands_Configuration.get(filename).getString(String.valueOf(command_to_load) + ".task_repeat_every_sec"));
                }
                if (Main.instance.commands_Configuration.get(filename).isSet(String.valueOf(command_to_load) + ".task_run_n_times")) {
                    ExtraFieldsString.put("task_run_n_times", Main.instance.commands_Configuration.get(filename).getString(String.valueOf(command_to_load) + ".task_run_n_times"));
                }
                if (Main.instance.commands_Configuration.get(filename).isSet(String.valueOf(command_to_load) + ".task_run_when_offline")) {
                    ExtraFieldsString.put("task_run_when_offline", Main.instance.commands_Configuration.get(filename).getString(String.valueOf(command_to_load) + ".task_run_when_offline"));
                }
                if (Main.instance.commands_Configuration.get(filename).isSet(String.valueOf(command_to_load) + ".task_show_debug")) {
                    ExtraFieldsString.put("task_show_debug", Main.instance.commands_Configuration.get(filename).getString(String.valueOf(command_to_load) + ".task_show_debug"));
                }
                if (Main.instance.commands_Configuration.get(filename).isSet(String.valueOf(command_to_load) + ".url")) {
                    ExtraFieldsString.put("url", Main.instance.commands_Configuration.get(filename).getString(String.valueOf(command_to_load) + ".url"));
                }
                if (Main.instance.commands_Configuration.get(filename).isSet(String.valueOf(command_to_load) + ".get_output")) {
                    ExtraFieldsString.put("get_output", Main.instance.commands_Configuration.get(filename).getString(String.valueOf(command_to_load) + ".get_output"));
                }
                if (Main.instance.commands_Configuration.get(filename).isSet(String.valueOf(command_to_load) + ".show_output_ingame")) {
                    ExtraFieldsString.put("show_output_ingame", Main.instance.commands_Configuration.get(filename).getString(String.valueOf(command_to_load) + ".show_output_ingame"));
                }
                if (Main.instance.commands_Configuration.get(filename).isSet(String.valueOf(command_to_load) + ".save_output_as")) {
                    ExtraFieldsString.put("save_output_as", Main.instance.commands_Configuration.get(filename).getString(String.valueOf(command_to_load) + ".save_output_as"));
                }
                if (Main.instance.commands_Configuration.get(filename).isSet(String.valueOf(command_to_load) + ".user_agent")) {
                    ExtraFieldsString.put("user_agent", Main.instance.commands_Configuration.get(filename).getString(String.valueOf(command_to_load) + ".user_agent"));
                }
                if (Main.instance.commands_Configuration.get(filename).isSet(String.valueOf(command_to_load) + ".http_request_method")) {
                    ExtraFieldsString.put("http_request_method", Main.instance.commands_Configuration.get(filename).getString(String.valueOf(command_to_load) + ".http_request_method"));
                }
                if (Main.instance.commands_Configuration.get(filename).isSet(String.valueOf(command_to_load) + ".post_parameters")) {
                    ExtraFieldsString.put("post_parameters", Main.instance.commands_Configuration.get(filename).getString(String.valueOf(command_to_load) + ".post_parameters"));
                }
                if (Main.instance.commands_Configuration.get(filename).isSet(String.valueOf(command_to_load) + ".get_json_string")) {
                    ExtraFieldsString.put("get_json_string", Main.instance.commands_Configuration.get(filename).getString(String.valueOf(command_to_load) + ".get_json_string"));
                }
                if (Main.instance.commands_Configuration.get(filename).isSet(String.valueOf(command_to_load) + ".get_run_command")) {
                    ExtraFieldsString.put("get_run_command", Main.instance.commands_Configuration.get(filename).getString(String.valueOf(command_to_load) + ".get_run_command"));
                }
                if (Main.instance.commands_Configuration.get(filename).isSet(String.valueOf(command_to_load) + ".blocked_wg_regions")) {
                    ExtraFieldsStringList.put("blocked_wg_regions", Main.instance.commands_Configuration.get(filename).getStringList(String.valueOf(command_to_load) + ".blocked_wg_regions"));
                }
                if (Main.instance.commands_Configuration.get(filename).isSet(String.valueOf(command_to_load) + ".allowed_wg_regions")) {
                    ExtraFieldsStringList.put("allowed_wg_regions", Main.instance.commands_Configuration.get(filename).getStringList(String.valueOf(command_to_load) + ".allowed_wg_regions"));
                }
                if (Main.instance.commands_Configuration.get(filename).isSet(String.valueOf(command_to_load) + ".cooldown")) {
                    ExtraFieldsString.put("cooldown", Main.instance.commands_Configuration.get(filename).getString(String.valueOf(command_to_load) + ".cooldown"));
                }
                if (Main.instance.commands_Configuration.get(filename).isSet(String.valueOf(command_to_load) + ".warmup")) {
                    ExtraFieldsString.put("warmup", Main.instance.commands_Configuration.get(filename).getString(String.valueOf(command_to_load) + ".warmup"));
                }
                if (Main.instance.commands_Configuration.get(filename).isSet(String.valueOf(command_to_load) + ".show_bypass_message")) {
                    ExtraFieldsString.put("show_bypass_message", Main.instance.commands_Configuration.get(filename).getString(String.valueOf(command_to_load) + ".show_bypass_message"));
                }
                if (Main.instance.commands_Configuration.get(filename).isSet(String.valueOf(command_to_load) + ".pattern")) {
                    ExtraFieldsStringList.put("pattern", Main.instance.commands_Configuration.get(filename).getStringList(String.valueOf(command_to_load) + ".pattern"));
                }
                if (Main.instance.commands_Configuration.get(filename).isSet(String.valueOf(command_to_load) + ".pattern_material")) {
                    ExtraFieldsStringList.put("pattern_material", Main.instance.commands_Configuration.get(filename).getStringList(String.valueOf(command_to_load) + ".pattern_material"));
                }
                if (Main.instance.commands_Configuration.get(filename).isSet(String.valueOf(command_to_load) + ".merchant_title")) {
                    ExtraFieldsString.put("merchant_title", Main.instance.commands_Configuration.get(filename).getString(String.valueOf(command_to_load) + ".merchant_title"));
                }
                if (Main.instance.commands_Configuration.get(filename).isSet(String.valueOf(command_to_load) + ".merchant_items")) {
                    ExtraFieldsStringList.put("merchant_items", Main.instance.commands_Configuration.get(filename).getStringList(String.valueOf(command_to_load) + ".merchant_items"));
                }
                if (Main.instance.commands_Configuration.get(filename).isSet(String.valueOf(command_to_load) + ".execute_mode")) {
                    ExMode = GetSafeExecuteMode(Main.instance.commands_Configuration.get(filename).getString(String.valueOf(command_to_load) + ".execute_mode"));
                }
                if (Main.instance.commands_Configuration.get(filename).isSet(String.valueOf(command_to_load) + ".execute_mode_bypass_node")) {
                    ExtraFieldsString.put("execute_mode_bypass_node", Main.instance.commands_Configuration.get(filename).getString(String.valueOf(command_to_load) + ".execute_mode_bypass_node"));
                }
                if (Main.instance.commands_Configuration.get(filename).isSet(String.valueOf(command_to_load) + ".require_all_arguments")) {
                    ExtraFieldsString.put("require_all_arguments", Main.instance.commands_Configuration.get(filename).getString(String.valueOf(command_to_load) + ".require_all_arguments"));
                }
                if (Main.instance.commands_Configuration.get(filename).isSet(String.valueOf(command_to_load) + ".broadcast_message_permission_node")) {
                    ExtraFieldsString.put("broadcast_message_permission_node", Main.instance.commands_Configuration.get(filename).getString(String.valueOf(command_to_load) + ".broadcast_message_permission_node"));
                }
                if (Main.instance.commands_Configuration.get(filename).isSet(String.valueOf(command_to_load) + ".broadcast_radius")) {
                    ExtraFieldsString.put("broadcast_radius", Main.instance.commands_Configuration.get(filename).getString(String.valueOf(command_to_load) + ".broadcast_radius"));
                }
                if (Main.instance.commands_Configuration.get(filename).isSet(String.valueOf(command_to_load) + ".success-message")) {
                    ExtraFieldsString.put("success-message", Main.instance.commands_Configuration.get(filename).getString(String.valueOf(command_to_load) + ".success-message"));
                }
                if (Main.instance.commands_Configuration.get(filename).isSet(String.valueOf(command_to_load) + ".cooldown-message")) {
                    ExtraFieldsString.put("cooldown-message", Main.instance.commands_Configuration.get(filename).getString(String.valueOf(command_to_load) + ".cooldown-message"));
                }
                if (Main.instance.commands_Configuration.get(filename).isSet(String.valueOf(command_to_load) + ".placeholders_replace_mode")) {
                    ExtraFieldsString.put("placeholders_replace_mode", Main.instance.commands_Configuration.get(filename).getString(String.valueOf(command_to_load) + ".placeholders_replace_mode"));
                }
                if (Main.instance.commands_Configuration.get(filename).isSet(String.valueOf(command_to_load) + ".required_args")) {
                    required_args = Main.instance.commands_Configuration.get(filename).getInt(String.valueOf(command_to_load) + ".required_args");
                }
                if (Main.instance.commands_Configuration.get(filename).isSet(String.valueOf(command_to_load) + ".overlay")) {
                    hasOverlay = Main.instance.commands_Configuration.get(filename).getBoolean(String.valueOf(command_to_load) + ".overlay");
                }
                if (Main.instance.commands_Configuration.get(filename).isSet(String.valueOf(command_to_load) + ".location_name")) {
                    ExtraFieldsString.put("location_name", Main.instance.commands_Configuration.get(filename).getString(String.valueOf(command_to_load) + ".location_name"));
                }
                if (Main.instance.commands_Configuration.get(filename).isSet(String.valueOf(command_to_load) + ".answer")) {
                    ExtraFieldsString.put("answer", Main.instance.commands_Configuration.get(filename).getString(String.valueOf(command_to_load) + ".answer"));
                }
                if (Main.instance.commands_Configuration.get(filename).isSet(String.valueOf(command_to_load) + ".escape-parameter")) {
                    ExtraFieldsString.put("escape-parameter", Main.instance.commands_Configuration.get(filename).getString(String.valueOf(command_to_load) + ".escape-parameter"));
                }
                if (Main.instance.commands_Configuration.get(filename).isSet(String.valueOf(command_to_load) + ".exit-message")) {
                    ExtraFieldsString.put("exit-message", Main.instance.commands_Configuration.get(filename).getString(String.valueOf(command_to_load) + ".exit-message"));
                }
                if (Main.instance.commands_Configuration.get(filename).isSet(String.valueOf(command_to_load) + ".incorrect-answer")) {
                    ExtraFieldsString.put("incorrect-answer", Main.instance.commands_Configuration.get(filename).getString(String.valueOf(command_to_load) + ".incorrect-answer"));
                }
                if (Main.instance.commands_Configuration.get(filename).isSet(String.valueOf(command_to_load) + ".text_style")) {
                    ExtraFieldsString.put("text_style", Main.instance.commands_Configuration.get(filename).getString(String.valueOf(command_to_load) + ".text_style"));
                }
                if (Main.instance.commands_Configuration.get(filename).isSet(String.valueOf(command_to_load) + ".regex_pattern")) {
                    ExtraFieldsString.put("regex_pattern", Main.instance.commands_Configuration.get(filename).getString(String.valueOf(command_to_load) + ".regex_pattern"));
                }
                if (Main.instance.commands_Configuration.get(filename).isSet(String.valueOf(command_to_load) + ".regex_error_message")) {
                    ExtraFieldsString.put("regex_error_message", Main.instance.commands_Configuration.get(filename).getString(String.valueOf(command_to_load) + ".regex_error_message"));
                }
                if (Main.instance.commands_Configuration.get(filename).isSet(String.valueOf(command_to_load) + ".allowed_mycmd_regions")) {
                    ExtraFieldsStringList.put("allowed_mycmd_regions", Main.instance.commands_Configuration.get(filename).getStringList(String.valueOf(command_to_load) + ".allowed_mycmd_regions"));
                }
                if (Main.instance.commands_Configuration.get(filename).isSet(String.valueOf(command_to_load) + ".sign_layout")) {
                    ExtraFieldsStringList.put("sign_layout", Main.instance.commands_Configuration.get(filename).getStringList(String.valueOf(command_to_load) + ".sign_layout"));
                }
                if (Main.instance.commands_Configuration.get(filename).isSet(String.valueOf(command_to_load) + ".sign_commands")) {
                    ExtraFieldsStringList.put("sign_commands", Main.instance.commands_Configuration.get(filename).getStringList(String.valueOf(command_to_load) + ".sign_commands"));
                }
                LoadCommands.Plugin_Commands.add(new MyCommand(Position, Name, Command, Types, Alias, Text, CommandsToRun, PermissionRequired, PermissionNode, PermissionErrorMessage, Cost, ItemCost, Delaytimer, ErrorMessage, IconmenuTitle, IconmenuSize, IconmenuCommands, ScoreboardName, ScoreboardText, BungeeServerName, AllowedWorlds, ExecuteFor, isRegistered, TabCompletions, ExMode, ExtraFieldsString, ExtraFieldsStringList, filename, hasOverlay, required_args, Disable_on));
                ++i;
            }
        }
    }
    
    public static CommandExecutionMode GetSafeExecuteMode(final String Type) {
        if (Type.equalsIgnoreCase("BLOCK_ONLY") || Type.equalsIgnoreCase("BLOCK")) {
            return CommandExecutionMode.BLOCK_ONLY;
        }
        if (Type.equalsIgnoreCase("FROM_ANOTHER_COMMAND") || Type.equalsIgnoreCase("COMMAND")) {
            return CommandExecutionMode.FROM_ANOTHER_COMMAND;
        }
        if (Type.equalsIgnoreCase("NPC_ONLY") || Type.equalsIgnoreCase("NPC")) {
            return CommandExecutionMode.NPC_ONLY;
        }
        if (Type.equalsIgnoreCase("EVENT_ONLY") || Type.equalsIgnoreCase("EVENT")) {
            return CommandExecutionMode.EVENT_ONLY;
        }
        if (Type.equalsIgnoreCase("CONSOLE_ONLY") || Type.equalsIgnoreCase("CONSOLE")) {
            return CommandExecutionMode.CONSOLE_ONLY;
        }
        if (Type.equalsIgnoreCase("HOLOGRAM") || Type.equalsIgnoreCase("HOLOGRAMS")) {
            return CommandExecutionMode.HOLOGRAMS_ONLY;
        }
        return CommandExecutionMode.NORMAL;
    }
    
    public static ExecuteForType GetSafeExecuteForTypeFromString(final String Type) {
        if (Type.equalsIgnoreCase("SENDER")) {
            return ExecuteForType.SENDER;
        }
        if (Type.equalsIgnoreCase("ALL") || Type.equalsIgnoreCase("ONLINE_PLAYERS")) {
            return ExecuteForType.ONLINE_PLAYERS;
        }
        if (Type.equalsIgnoreCase("WORLD_PLAYERS")) {
            return ExecuteForType.WORLD_PLAYERS;
        }
        return ExecuteForType.SENDER;
    }
    
    public static CommandsType GetSafeTypeFromString(final String Type) {
        if (Type.equalsIgnoreCase("ALIAS")) {
            return CommandsType.ALIAS;
        }
        if (Type.equalsIgnoreCase("TEXT")) {
            return CommandsType.TEXT;
        }
        if (Type.equalsIgnoreCase("RAW_TEXT") || Type.equalsIgnoreCase("RAW-TEXT")) {
            return CommandsType.RAW_TEXT;
        }
        if (Type.equalsIgnoreCase("BROADCAST-TEXT") || Type.equalsIgnoreCase("BROADCAST_TEXT")) {
            return CommandsType.BROADCAST_TEXT;
        }
        if (Type.equalsIgnoreCase("BROADCAST_RAW_TEXT")) {
            return CommandsType.BROADCAST_RAW_TEXT;
        }
        if (Type.equalsIgnoreCase("RUNCOMMAND") || Type.equalsIgnoreCase("RUN_COMMAND")) {
            return CommandsType.RUN_COMMAND;
        }
        if (Type.equalsIgnoreCase("RUNCOMMAND-RANDOM") || Type.equalsIgnoreCase("RUN_COMMAND_RANDOM")) {
            return CommandsType.RUN_COMMAND_RANDOM;
        }
        if (Type.equalsIgnoreCase("RUNASOPERATOR") || Type.equalsIgnoreCase("RUN_AS_OPERATOR")) {
            return CommandsType.RUN_AS_OPERATOR;
        }
        if (Type.equalsIgnoreCase("RUNCONSOLE") || Type.equalsIgnoreCase("RUN_CONSOLE")) {
            return CommandsType.RUN_CONSOLE;
        }
        if (Type.equalsIgnoreCase("RUNCONSOLE_RANDOM") || Type.equalsIgnoreCase("RUN_CONSOLE_RANDOM")) {
            return CommandsType.RUN_CONSOLE_RANDOM;
        }
        if (Type.equalsIgnoreCase("ICONMENU") || Type.equalsIgnoreCase("ICON_MENU")) {
            return CommandsType.ICON_MENU;
        }
        if (Type.equalsIgnoreCase("SCOREBOARD")) {
            return CommandsType.SCOREBOARD;
        }
        if (Type.equalsIgnoreCase("ADDPERMISSION") || Type.equalsIgnoreCase("ADD_PERMISSION")) {
            return CommandsType.ADD_PERMISSION;
        }
        if (Type.equalsIgnoreCase("WARMUP")) {
            return CommandsType.WARMUP;
        }
        if (Type.equalsIgnoreCase("COOLDOWN")) {
            return CommandsType.COOLDOWN;
        }
        if (Type.equalsIgnoreCase("BUNGEE_TP")) {
            return CommandsType.BUNGEE_TP;
        }
        if (Type.equalsIgnoreCase("BAR_API_TEXT") || Type.equalsIgnoreCase("BOSS_TEXT")) {
            return CommandsType.BAR_API_TEXT;
        }
        if (Type.equalsIgnoreCase("BAR_API_BROADCAST_TEXT") || Type.equalsIgnoreCase("BOSS_BROADCAST_TEXT")) {
            return CommandsType.BAR_API_BROADCAST_TEXT;
        }
        if (Type.equalsIgnoreCase("CALL_URL")) {
            return CommandsType.CALL_URL;
        }
        if (Type.equalsIgnoreCase("TITLE")) {
            return CommandsType.TITLE;
        }
        if (Type.equalsIgnoreCase("BROADCAST_TITLE")) {
            return CommandsType.BROADCAST_TITLE;
        }
        if (Type.equalsIgnoreCase("RUN_COMMAND_TASK")) {
            return CommandsType.RUN_COMMAND_TASK;
        }
        if (Type.equalsIgnoreCase("ACTION_BAR")) {
            return CommandsType.ACTION_BAR;
        }
        if (Type.equalsIgnoreCase("BROADCAST_ACTION_BAR")) {
            return CommandsType.BROADCAST_ACTION_BAR;
        }
        if (Type.equalsIgnoreCase("WARMUP_AND_COOLDOWN")) {
            return CommandsType.WARMUP_AND_COOLDOWN;
        }
        if (Type.equalsIgnoreCase("ADD_COST")) {
            return CommandsType.ADD_COST;
        }
        if (Type.equalsIgnoreCase("EXP_BAR")) {
            return CommandsType.EXP_BAR;
        }
        if (Type.equalsIgnoreCase("BLOCK_PATTERN")) {
            return CommandsType.BLOCK_PATTERN;
        }
        if (Type.equalsIgnoreCase("HOLOGRAPHIC_TEXT")) {
            return CommandsType.HOLOGRAPHIC_TEXT;
        }
        if (Type.equalsIgnoreCase("BROADCAST_HOLOGRAPHIC_TEXT")) {
            return CommandsType.BROADCAST_HOLOGRAPHIC_TEXT;
        }
        if (Type.equalsIgnoreCase("MERCHANT")) {
            return CommandsType.MERCHANT;
        }
        if (Type.equalsIgnoreCase("LIVE_CHAT")) {
            return CommandsType.LIVE_CHAT;
        }
        if (Type.equalsIgnoreCase("LEADERBOARD")) {
            return CommandsType.LEADERBOARD;
        }
        if (Type.equalsIgnoreCase("BOOK")) {
            return CommandsType.BOOK;
        }
        if (Type.equalsIgnoreCase("RAW_BOOK")) {
            return CommandsType.RAW_BOOK;
        }
        if (Type.equalsIgnoreCase("ANVIL_GUI") || Type.equalsIgnoreCase("ANVIL")) {
            return CommandsType.ANVIL_GUI;
        }
        if (Type.equalsIgnoreCase("SIGN_MENU") || Type.equalsIgnoreCase("SIGN_GUI")) {
            return CommandsType.SIGN_MENU;
        }
        if (Type.equalsIgnoreCase("TELEPORT") || Type.equalsIgnoreCase("TP")) {
            return CommandsType.TELEPORT;
        }
        if (Type.equalsIgnoreCase("OVERLAY")) {
            return CommandsType.OVERLAY;
        }
        if (Type.equalsIgnoreCase("MINIMESSAGE")) {
            return CommandsType.MINI_MESSAGE;
        }
        return CommandsType.INVALID_TYPE;
    }
    
    public static MyCommand returnCommandByName(final String name) {
        for (final MyCommand mycmd : LoadCommands.Plugin_Commands) {
            if (mycmd.getName().equalsIgnoreCase(name)) {
                return mycmd;
            }
        }
        return null;
    }
}
