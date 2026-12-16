// 
// Decompiled by Procyon v0.6.0
// 

package it.emmerrei.mycommand.commands;

import it.emmerrei.mycommand.utilities.enums.CommandExecutionMode;
import it.emmerrei.mycommand.utilities.enums.ExecuteForType;
import it.emmerrei.mycommand.utilities.enums.CommandsType;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.inventory.ItemStack;
import java.util.Iterator;
import org.bukkit.enchantments.Enchantment;
import java.io.IOException;
import java.io.File;
import org.bukkit.configuration.file.FileConfiguration;
import it.emmerrei.mycommand.MyCommand;
import it.emmerrei.mycommand.execute.types.RawText;
import it.emmerrei.mycommand.utilities.ReplaceVariables;
import it.emmerrei.mycommand.LoadCommands;
import it.emmerrei.mycommand.utilities.Language;
import org.bukkit.entity.Player;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Logger;
import it.emmerrei.mycommand.Main;
import org.bukkit.command.CommandExecutor;

public class CmdEdit implements CommandExecutor
{
    Main plugin;
    static Logger log;
    public static List<String> AllCommandsTypes;
    public static List<String> ExecuteForTypes;
    public static List<String> ExecuteModeTypes;
    public static List<String> ConfigOptionsInteger;
    public static List<String> ConfigOptionsString;
    public static List<String> ConfigOptionsBoolean;
    public static List<String> ConfigOptionsArrayString;
    
    static {
        CmdEdit.log = Logger.getLogger("Minecraft");
        CmdEdit.AllCommandsTypes = new ArrayList<String>();
        CmdEdit.ExecuteForTypes = new ArrayList<String>();
        CmdEdit.ExecuteModeTypes = new ArrayList<String>();
        CmdEdit.ConfigOptionsInteger = new ArrayList<String>();
        CmdEdit.ConfigOptionsString = new ArrayList<String>();
        CmdEdit.ConfigOptionsBoolean = new ArrayList<String>();
        CmdEdit.ConfigOptionsArrayString = new ArrayList<String>();
    }
    
    public CmdEdit(final Main plugin) {
        this.plugin = plugin;
    }
    
    public boolean onCommand(final CommandSender sender, final Command command, final String label, final String[] args) {
        Player player = null;
        if (sender instanceof Player) {
            player = (Player)sender;
        }
        if (!command.getName().equalsIgnoreCase("mycmd-edit")) {
            return false;
        }
        if (!this.plugin.checkPermissions(player, "mycommand.edit")) {
            sender.sendMessage(Language.NO_PERMISSIONS);
            return false;
        }
        sender.sendMessage(this.plugin.MYCMD_HEAD_TITLE);
        if (args.length <= 0) {
            if (Main.COMMANDS_FILE_LOADED > 1) {
                sender.sendMessage("| There are " + LoadCommands.Plugin_Commands.size() + " commands in " + Main.COMMANDS_FILE_LOADED + " different files.");
            }
            else {
                sender.sendMessage("| There are " + LoadCommands.Plugin_Commands.size() + " commands in " + Main.COMMANDS_FILE_LOADED + " file.");
            }
            if (Main.RUNNING_ON_SPIGOT && player != null) {
                RawText.sendRaw(player, "| §b/mycmd-edit <id> <line to edit> <data>;&0[&e*&0]&a<id> = command_name or number_id \n&b<line to edit> = COMMAND,TYPE,TEXT ecc\n&c<data> = Contents\n&d Press TAB in the command line\n&d for get suggestions and hints. \n(For an example of TAB features\n click on this line and then press TAB);/mycmd-edit command_name_or_id ", ReplaceVariables.ReplaceExceptions.ONLY_COLORCODE, true, true);
            }
            else {
                sender.sendMessage("| §b/mycmd-edit <id> <line to edit> <data>");
            }
            sender.sendMessage("+ - - - - - - - - - - - - - - - - - - §8*");
            sender.sendMessage("| §b<id> :§d§o Custom command §oID / Position");
            sender.sendMessage("| §b<line to edit> :§d§o command,type,text,runcmd ecc §4*");
            sender.sendMessage("| §b<data> :§d§o Contents (PRESS TAB FOR HINTS)");
            sender.sendMessage("| §4*§d§o (Type §b/mycmd-edit info§d for see all)");
            sender.sendMessage("+ - - - - - - - - - - - - - - - - - - §8*");
            sender.sendMessage("| §b/mycmd-edit examples §d§o(Show more examples)");
            sender.sendMessage("| §b/mycmd-edit remove   §d§o(Read first the warning)");
            sender.sendMessage("| §b/mycmd-edit autogenerate §d§o(Generate empty commands)");
            sender.sendMessage("| §b/mycmd-edit <command_name> generateiconmenu §d§o(Use inventory to create the GUI)");
            return true;
        }
        if (args[0].equalsIgnoreCase("remove")) {
            if (args.length > 1) {
                String toremove = "";
                for (int x = 1; x < args.length; ++x) {
                    if (x == 1) {
                        toremove = args[x];
                    }
                    else {
                        toremove = String.valueOf(toremove) + " " + args[x];
                    }
                }
                boolean removed = false;
                for (final MyCommand mycmd : LoadCommands.Plugin_Commands) {
                    if (mycmd.getName().equalsIgnoreCase(toremove)) {
                        sender.sendMessage(String.valueOf(Language.CHAT_PREFIX) + "§aFound §2" + mycmd.getName() + "§a by §2" + args[0] + "§a Name.");
                        sender.sendMessage(String.valueOf(Language.CHAT_PREFIX) + "§aSource file §2" + mycmd.getFileName());
                        this.plugin.commands_Configuration.get(mycmd.getFileName()).set(toremove, (Object)null);
                        try {
                            this.plugin.commands_Configuration.get(mycmd.getFileName()).save((File)this.plugin.commands_File.get(mycmd.getFileName()));
                        }
                        catch (final IOException ex) {}
                        sender.sendMessage(String.valueOf(Language.CHAT_PREFIX) + "§aEdit complete! §6Info :");
                        sender.sendMessage("§6Removed §e" + toremove + "§6 custom command.");
                        this.plugin.ReloadConfigFile("onlycmd");
                        removed = true;
                        break;
                    }
                }
                if (!removed) {
                    sender.sendMessage(String.valueOf(Language.CHAT_PREFIX) + "§cNothing found with §4" + toremove + "§c name");
                }
            }
            else {
                sender.sendMessage("§c!--- Warning D: ,If you are using permissions based on the position ,when you remove a command, this change position and with him the permission name.For example if an command have with the permission : 'mycommand.cmd.10', and you remove the command in the 9° position, the next command will become the 9°");
                sender.sendMessage("§d§o (Example of use) : ");
                sender.sendMessage("§b - /mycmd-edit remove §3<command_name>");
            }
            return true;
        }
        if (args[0].equalsIgnoreCase("examples")) {
            if (args.length > 1 && args[1].equalsIgnoreCase("iconmenu")) {
                sender.sendMessage("    §d§o(IconMenu sintax)");
                sender.sendMessage("§b  - /mycmd-edit 1 command /yourcmd");
                sender.sendMessage("§b  - /mycmd-edit 1 type ICON_MENU");
                sender.sendMessage("§b  - /mycmd-edit 1 iconmenu_title My Iconmenu ");
                sender.sendMessage("§b  - /mycmd-edit 1 iconmenu_size 9 (can be 9/18/27/36/45) ");
                sender.sendMessage("§b  - /mycmd-edit 1 iconmenu_commands 0:STONE:0:/help:Help:Open the help menu;Second Line §o§4* ");
                sender.sendMessage("§b  §0§* §8 POS:ITEM_NAME:ITEMDATA:COMMAND/MESSAGE:TITLE:DESCRIPTION;MULTILINES ");
                return true;
            }
            sender.sendMessage("§b/mycmd-edit §3<CmdName> §9<field>§o§b* §3<Message/values> §9ecc..");
            sender.sendMessage("§b*§d§o(Type §b/mycmd-edit info§d to show all available fields)");
            sender.sendMessage("§8* §dExamples : §8*");
            sender.sendMessage("    §d§o(Edit a command field) >>");
            sender.sendMessage("§b  - /mycmd-edit 1 command /test");
            sender.sendMessage("    §d§o(Edit a command list field) >>");
            sender.sendMessage("§b  - /mycmd-edit 1 TYPE§4**§b <add,remove,line_number> <text>");
            sender.sendMessage("§b  - /mycmd-edit 1 TYPE§4**§b clear §a(Empty all lines)");
            sender.sendMessage("§b  - /mycmd-edit 1 runcmd add Ciao!");
            sender.sendMessage("§l§4**§r §o§d(Only StringList type, check all with /mycmd-edit info)");
            sender.sendMessage("§bType §e/mycmd-edit examples iconmenu §bto see how create one");
            return true;
        }
        else {
            if (args[0].equalsIgnoreCase("info")) {
                sender.sendMessage("§8* §4 Execute For Types §8*");
                String ExTypes = "";
                for (final String s : CmdEdit.ExecuteForTypes) {
                    ExTypes = String.valueOf(ExTypes) + s + " , ";
                }
                sender.sendMessage(ExTypes);
                sender.sendMessage("§8* §4 Execute Modes Types §8*");
                String EMTypes = "";
                for (final String s2 : CmdEdit.ExecuteModeTypes) {
                    EMTypes = String.valueOf(EMTypes) + s2 + " , ";
                }
                sender.sendMessage(EMTypes);
                sender.sendMessage("§8* §4 Commands Type list §8*");
                String Types = "";
                for (final String s3 : CmdEdit.AllCommandsTypes) {
                    Types = String.valueOf(Types) + s3 + " , ";
                }
                sender.sendMessage(Types);
                sender.sendMessage("§8* §4 Valid Config Line §8*");
                String ConfigLines = "§dString(s) :§r ";
                for (final String s4 : CmdEdit.ConfigOptionsString) {
                    ConfigLines = String.valueOf(ConfigLines) + s4 + " , ";
                }
                ConfigLines = String.valueOf(ConfigLines) + "§dBoolean(s) :§r ";
                for (final String s4 : CmdEdit.ConfigOptionsBoolean) {
                    ConfigLines = String.valueOf(ConfigLines) + s4 + " , ";
                }
                ConfigLines = String.valueOf(ConfigLines) + "§dInteger(s) :§r ";
                for (final String s4 : CmdEdit.ConfigOptionsInteger) {
                    ConfigLines = String.valueOf(ConfigLines) + s4 + " , ";
                }
                ConfigLines = String.valueOf(ConfigLines) + "§dStringList(s) :§r ";
                for (final String s4 : CmdEdit.ConfigOptionsArrayString) {
                    ConfigLines = String.valueOf(ConfigLines) + s4 + " , ";
                }
                sender.sendMessage(ConfigLines);
                return true;
            }
            if (args[0].equalsIgnoreCase("autogenerate")) {
                if (args.length <= 1) {
                    sender.sendMessage(String.valueOf(Language.CHAT_PREFIX) + "§6Try with /mycmd-edit autogenerate <limitnumber>");
                    return false;
                }
                this.ConfigAutoGenerate(sender, args[1]);
                return true;
            }
            else {
                if (!args[0].equalsIgnoreCase("DEBUG_GAME") && !args[0].equalsIgnoreCase("DISABLE_PERMISSIONS")) {
                    if (args.length > 1) {
                        final String key = args[1];
                        String Command_FileName = "";
                        String CommandIDbyName = null;
                        for (final MyCommand mycmd : LoadCommands.Plugin_Commands) {
                            int tryint = 0;
                            try {
                                tryint = Integer.valueOf(args[0]);
                            }
                            catch (final NumberFormatException ex2) {}
                            if (mycmd.getPosition() == tryint) {
                                CommandIDbyName = mycmd.getName();
                                sender.sendMessage(String.valueOf(Language.CHAT_PREFIX) + "§aFound §2" + mycmd.getName() + "§a by §2" + tryint + "§a ID.");
                                sender.sendMessage(String.valueOf(Language.CHAT_PREFIX) + "§aSource §2" + mycmd.getFileName());
                                Command_FileName = mycmd.getFileName();
                                break;
                            }
                            if (mycmd.getName().equalsIgnoreCase(args[0])) {
                                CommandIDbyName = mycmd.getName();
                                sender.sendMessage(String.valueOf(Language.CHAT_PREFIX) + "§aFound §2" + mycmd.getName() + "§a by §2" + args[0] + "§a Name.");
                                sender.sendMessage(String.valueOf(Language.CHAT_PREFIX) + "§aSource §2" + mycmd.getFileName());
                                Command_FileName = mycmd.getFileName();
                                break;
                            }
                        }
                        if (CommandIDbyName == null) {
                            CommandIDbyName = args[0];
                            sender.sendMessage(String.valueOf(Language.CHAT_PREFIX) + "§cNo command found with §d" + CommandIDbyName + " §cID/Name§8...");
                            sender.sendMessage(String.valueOf(Language.CHAT_PREFIX) + "§cMaking new as §d" + CommandIDbyName);
                            Command_FileName = "mycmd-edit.yml";
                            try {
                                CreateNewFile("mycmd-edit.yml", true);
                            }
                            catch (final IOException e1) {
                                e1.printStackTrace();
                            }
                        }
                        if (key.equalsIgnoreCase("generateiconmenu")) {
                            final List<String> iconmenu_commands_list = new ArrayList<String>();
                            sender.sendMessage("§aThis function will let you fill 'iconmenu_commands' automatically based on the player inventory icons. ");
                            if (player == null) {
                                CmdEdit.log.info("[MYCMD] You can't execute this command from the console");
                                return false;
                            }
                            if (player.getInventory().getSize() == 0) {
                                sender.sendMessage(String.valueOf(Language.CHAT_PREFIX) + "Your inventory is empty.");
                                return false;
                            }
                            String value = "";
                            if (args.length > 2) {
                                value = args[2];
                            }
                            if (!value.equalsIgnoreCase("continue")) {
                                sender.sendMessage(String.valueOf(Language.CHAT_PREFIX) + "§cThis function will override everything under the voice 'iconmenu_commands' in the selected command : " + "§b" + CommandIDbyName);
                                sender.sendMessage("§bUse §acontinue §bto override.");
                                sender.sendMessage("§a-> §r/mycmd-edit " + CommandIDbyName + " generateiconmenu continue");
                                return false;
                            }
                            int count = 0;
                            for (int i = 0; i <= 35; ++i) {
                                if (player.getInventory().getItem(i) != null) {
                                    final ItemStack item = player.getInventory().getItem(i);
                                    final byte item_data = item.getData().getData();
                                    int position;
                                    if ((position = i) <= 8) {
                                        position += 27;
                                    }
                                    else {
                                        position -= 9;
                                    }
                                    final int item_amount = item.getAmount();
                                    String s_item_amount = "";
                                    if (item_amount > 1) {
                                        s_item_amount = String.valueOf(item_amount) + ",";
                                    }
                                    String item_name = item.getType().name();
                                    if (!item.getEnchantments().isEmpty()) {
                                        item_name = "";
                                        for (final Enchantment enchant : item.getEnchantments().keySet()) {
                                            final int level = item.getEnchantmentLevel(enchant);
                                            item_name = String.valueOf(item_name) + item.getType().name() + ";" + enchant.getName() + ";" + level + ";";
                                            CmdEdit.log.info(item_name);
                                        }
                                    }
                                    String title = item.getType().name().toLowerCase();
                                    final String description = "Description;Line 2...";
                                    if (!item.getItemMeta().getDisplayName().isEmpty()) {
                                        title = item.getItemMeta().getDisplayName();
                                    }
                                    if (item.getItemMeta().getLore() != null) {
                                        iconmenu_commands_list.add(String.valueOf(position) + ":" + s_item_amount + item_name + ":" + item_data + ":/command_example:" + title + ":" + item.getItemMeta().getLore());
                                    }
                                    else {
                                        iconmenu_commands_list.add(String.valueOf(position) + ":" + s_item_amount + item_name + ":" + item_data + ":/command_example:" + title + ":" + description);
                                    }
                                    ++count;
                                }
                            }
                            if (count > 0) {
                                this.plugin.commands_Configuration.get(Command_FileName).set(String.valueOf(CommandIDbyName) + ".iconmenu_commands", (Object)iconmenu_commands_list);
                                try {
                                    this.plugin.commands_Configuration.get(Command_FileName).save((File)this.plugin.commands_File.get(Command_FileName));
                                }
                                catch (final IOException ex3) {}
                                this.plugin.ReloadConfigFile("onlycmd");
                                sender.sendMessage(String.valueOf(Language.CHAT_PREFIX) + "§a" + count + " items successfully created");
                                return true;
                            }
                            sender.sendMessage(String.valueOf(Language.CHAT_PREFIX) + "§c" + count + " The inventory is empty");
                            return false;
                        }
                        else if (args.length > 2) {
                            final String value2 = args[2];
                            if (CmdEdit.ConfigOptionsArrayString.contains(key) || CmdEdit.ConfigOptionsInteger.contains(key) || CmdEdit.ConfigOptionsString.contains(key) || CmdEdit.ConfigOptionsBoolean.contains(key)) {
                                if (CmdEdit.ConfigOptionsInteger.contains(key) || CmdEdit.ConfigOptionsString.contains(key) || CmdEdit.ConfigOptionsBoolean.contains(key)) {
                                    String m = "";
                                    if (CmdEdit.ConfigOptionsInteger.contains(key)) {
                                        int valueint;
                                        try {
                                            valueint = Integer.valueOf(value2);
                                        }
                                        catch (final NumberFormatException e2) {
                                            sender.sendMessage(String.valueOf(Language.CHAT_PREFIX) + "§cThe input for this type of field must be a number!");
                                            return false;
                                        }
                                        this.plugin.commands_Configuration.get(Command_FileName).set(String.valueOf(CommandIDbyName) + "." + key, (Object)valueint);
                                        m = String.valueOf(valueint);
                                    }
                                    else if (CmdEdit.ConfigOptionsBoolean.contains(key)) {
                                        if (!value2.equalsIgnoreCase("true") && !value2.equalsIgnoreCase("false")) {
                                            sender.sendMessage(String.valueOf(Language.CHAT_PREFIX) + "§cThis field can be only §dtrue §cor §dfalse §c!");
                                            return false;
                                        }
                                        this.plugin.commands_Configuration.get(Command_FileName).set(String.valueOf(CommandIDbyName) + "." + key, (Object)Boolean.valueOf(value2));
                                        m = value2;
                                    }
                                    else if (CmdEdit.ConfigOptionsString.contains(key)) {
                                        if (key.equalsIgnoreCase("type") && !CmdEdit.AllCommandsTypes.contains(value2)) {
                                            if (player != null && !player.isOp()) {
                                                sender.sendMessage(String.valueOf(Language.CHAT_PREFIX) + Language.NO_PERMISSIONS);
                                                return false;
                                            }
                                            sender.sendMessage(String.valueOf(Language.CHAT_PREFIX) + "§cPut valid command type! ");
                                            sender.sendMessage(String.valueOf(Language.CHAT_PREFIX) + "§cType §b/mycmd-edit info §cfor see the valid types");
                                            return true;
                                        }
                                        else {
                                            if (key.equalsIgnoreCase("executefor") && !CmdEdit.ExecuteForTypes.contains(value2)) {
                                                sender.sendMessage(String.valueOf(Language.CHAT_PREFIX) + "§cPut valid command type! ");
                                                sender.sendMessage(String.valueOf(Language.CHAT_PREFIX) + "§cType §b/mycmd-edit info §cfor see the valid types");
                                                return true;
                                            }
                                            if (key.equalsIgnoreCase("command") && !value2.startsWith("/")) {
                                                sender.sendMessage(String.valueOf(Language.CHAT_PREFIX) + "§cThe /command must be start with an slash char! Example §d/" + value2);
                                                return false;
                                            }
                                            for (int x2 = 2; x2 < args.length; ++x2) {
                                                if (x2 == 2) {
                                                    m = args[x2];
                                                }
                                                else {
                                                    m = String.valueOf(m) + " " + args[x2];
                                                }
                                            }
                                            this.plugin.commands_Configuration.get(Command_FileName).set(String.valueOf(CommandIDbyName) + "." + key, (Object)m);
                                        }
                                    }
                                    try {
                                        this.plugin.commands_Configuration.get(Command_FileName).save((File)this.plugin.commands_File.get(Command_FileName));
                                    }
                                    catch (final IOException ex4) {}
                                    sender.sendMessage(String.valueOf(Language.CHAT_PREFIX) + "§aEdit complete! §6Info :");
                                    sender.sendMessage("§eSource : §0(§6" + Command_FileName + "§0)");
                                    sender.sendMessage("§b'§9" + CommandIDbyName + "§b':");
                                    sender.sendMessage("§b  " + key + ": §9" + m);
                                    this.plugin.ReloadConfigFile("onlycmd");
                                    return true;
                                }
                                if (!CmdEdit.ConfigOptionsArrayString.contains(key)) {
                                    return false;
                                }
                                final List<String> oldlist = this.plugin.commands_Configuration.get(Command_FileName).getStringList(String.valueOf(CommandIDbyName) + "." + key);
                                if (value2.equalsIgnoreCase("clear")) {
                                    oldlist.clear();
                                    this.plugin.commands_Configuration.get(Command_FileName).set(String.valueOf(CommandIDbyName) + "." + key, (Object)oldlist);
                                    sender.sendMessage(String.valueOf(Language.CHAT_PREFIX) + "§6Edit §8:§e Cleared!");
                                    sender.sendMessage(String.valueOf(Language.CHAT_PREFIX) + "§eType §6/mycmd-reload §ecommand if you want restore the text or runcmd lines");
                                    return true;
                                }
                                if (args.length < 4) {
                                    sender.sendMessage(String.valueOf(Language.CHAT_PREFIX) + "§cNot enough arguments.");
                                    return true;
                                }
                                int page = 1;
                                try {
                                    if (!value2.equalsIgnoreCase("add") && !value2.equalsIgnoreCase("remove")) {
                                        page = Integer.valueOf(args[2]);
                                    }
                                }
                                catch (final NumberFormatException e2) {
                                    sender.sendMessage(String.valueOf(Language.CHAT_PREFIX) + "§cInvalid input!");
                                    sender.sendMessage(String.valueOf(Language.CHAT_PREFIX) + "§eType §6 add,remove or the number of the line you want edit.");
                                    return false;
                                }
                                String message = args[3];
                                for (int x3 = 4; x3 < args.length; ++x3) {
                                    message = String.valueOf(message) + " " + args[x3];
                                }
                                if (player != null && !player.isOp() && message.contains("RUN_CONSOLE")) {
                                    sender.sendMessage(String.valueOf(Language.CHAT_PREFIX) + Language.NO_PERMISSIONS);
                                    return false;
                                }
                                if (value2.equalsIgnoreCase("add")) {
                                    oldlist.add(message);
                                }
                                else if (value2.equalsIgnoreCase("remove")) {
                                    if (!oldlist.contains(message)) {
                                        sender.sendMessage(String.valueOf(Language.CHAT_PREFIX) + "§6Nothing to remove with :");
                                        sender.sendMessage(String.valueOf(Language.CHAT_PREFIX) + "§e" + message);
                                        return false;
                                    }
                                    oldlist.remove(message);
                                }
                                else {
                                    if (oldlist.size() < page || page <= 0) {
                                        if (page == 0) {
                                            sender.sendMessage(String.valueOf(Language.CHAT_PREFIX) + "§6The page must be > 0");
                                        }
                                        else {
                                            sender.sendMessage(String.valueOf(Language.CHAT_PREFIX) + "§6Line not found. §e(§c" + page + "§6>§2" + oldlist.size() + "§e)");
                                        }
                                        return false;
                                    }
                                    final int j = page - 1;
                                    oldlist.set(j, message);
                                }
                                this.plugin.commands_Configuration.get(Command_FileName).set(String.valueOf(CommandIDbyName) + "." + key, (Object)oldlist);
                                try {
                                    this.plugin.commands_Configuration.get(Command_FileName).save((File)this.plugin.commands_File.get(Command_FileName));
                                }
                                catch (final IOException ex5) {}
                                sender.sendMessage(String.valueOf(Language.CHAT_PREFIX) + "§aEdit complete! §6Info :");
                                sender.sendMessage("§eSource : §0(§6" + Command_FileName + "§0)");
                                sender.sendMessage("§b'§9" + CommandIDbyName + "§b':");
                                sender.sendMessage("§b  " + key + ":");
                                for (final String s5 : oldlist) {
                                    if (value2.equalsIgnoreCase("add")) {
                                        if (s5.equalsIgnoreCase(message)) {
                                            sender.sendMessage("§aAdded §b- §9" + s5);
                                        }
                                        else {
                                            sender.sendMessage("§8      §b- §9" + s5);
                                        }
                                    }
                                    else if (value2.equalsIgnoreCase("remove")) {
                                        sender.sendMessage("§8       §b- §9" + s5);
                                        sender.sendMessage("§cRemoved§b- §9" + message);
                                    }
                                    else if (s5.equalsIgnoreCase(message)) {
                                        sender.sendMessage("§aEdited §b- §9" + s5);
                                    }
                                    else {
                                        sender.sendMessage("§8       §b- §9" + s5);
                                    }
                                }
                                this.plugin.ReloadConfigFile("onlycmd");
                                return true;
                            }
                            else {
                                sender.sendMessage(String.valueOf(Language.CHAT_PREFIX) + "§cPut valid config line! ");
                                sender.sendMessage(String.valueOf(Language.CHAT_PREFIX) + "§cType §b/mycmd-edit info §cfor see the valid config lines");
                            }
                        }
                        else {
                            sender.sendMessage(String.valueOf(Language.CHAT_PREFIX) + "§cType §b§o/mycmd-edit §r§cfor the help");
                        }
                    }
                    else {
                        sender.sendMessage(String.valueOf(Language.CHAT_PREFIX) + "§cType §b§o/mycmd-edit §r§cfor the help");
                    }
                    return true;
                }
                if (args[1].equalsIgnoreCase("true") || args[1].equalsIgnoreCase("false")) {
                    if (args[1].equalsIgnoreCase("false")) {
                        this.plugin.config.set("options." + args[0], (Object)false);
                        if (args[0].equalsIgnoreCase("DEBUG_GAME")) {
                            Main.DEBUG_GAME = false;
                        }
                        else {
                            Main.DISABLE_PERMISSIONS = false;
                        }
                    }
                    if (args[1].equalsIgnoreCase("true")) {
                        this.plugin.config.set("options." + args[0], (Object)true);
                        if (args[0].equalsIgnoreCase("DEBUG_GAME")) {
                            Main.DEBUG_GAME = true;
                        }
                        else {
                            Main.DISABLE_PERMISSIONS = true;
                        }
                    }
                    this.plugin.saveConfig();
                    this.plugin.ReloadConfigFile("all");
                    sender.sendMessage(String.valueOf(Language.CHAT_PREFIX) + "§aEdit complete!");
                    return true;
                }
                sender.sendMessage(String.valueOf(Language.CHAT_PREFIX) + "§fPut §dtrue §for §dfalse §fvalue");
                return false;
            }
        }
    }
    
    public static void CreateNewFile(final String FileName, final boolean isCommandFolder) throws IOException {
        if (!Main.instance.commands_Configuration.containsKey(FileName)) {
            String commands_directory = "/";
            if (isCommandFolder) {
                commands_directory = "/commands/";
            }
            final File autogenFile = new File(Main.instance.getDataFolder() + commands_directory + FileName);
            if (!autogenFile.exists()) {
                autogenFile.createNewFile();
                CmdEdit.log.info("[MyCmd] Created the file " + commands_directory + FileName);
            }
            if (isCommandFolder) {
                final FileConfiguration newFC = (FileConfiguration)YamlConfiguration.loadConfiguration(new File(Main.instance.getDataFolder() + commands_directory + FileName));
                Main.instance.commands_Configuration.put(FileName, newFC);
                Main.instance.commands_File.put(FileName, autogenFile);
            }
            else if (FileName.equalsIgnoreCase("saved_cooldowns.yml")) {
                Main.instance.pending_cooldowns_FC = (FileConfiguration)YamlConfiguration.loadConfiguration(new File(Main.instance.getDataFolder() + commands_directory + FileName));
                Main.instance.pending_cooldowns_File = autogenFile;
            }
        }
    }
    
    public void ConfigAutoGenerate(final CommandSender sender, final String args1) {
        int MAX_COMMANDS = LoadCommands.Plugin_Commands.size();
        try {
            MAX_COMMANDS = Integer.valueOf(args1);
        }
        catch (final NumberFormatException e1) {
            sender.sendMessage(String.valueOf(Language.CHAT_PREFIX) + "§cPut an integer number! §6Try with /mycmd-edit autogenerate <limitnumber>");
            return;
        }
        if (LoadCommands.Plugin_Commands.size() > MAX_COMMANDS) {
            sender.sendMessage(String.valueOf(Language.CHAT_PREFIX) + "Max commands (" + MAX_COMMANDS + ") must be bigger than the amount of the current custom commands (" + LoadCommands.Plugin_Commands.size() + ")");
            return;
        }
        int generati = 0;
        try {
            CreateNewFile("autogenerated.yml", true);
        }
        catch (final IOException e2) {
            e2.printStackTrace();
        }
        for (int i = LoadCommands.Plugin_Commands.size(); i < MAX_COMMANDS + 1; ++i) {
            final String NewCommandName = "autogenerated_" + i;
            if (!Main.instance.commands_Configuration.get("autogenerated.yml").isSet(String.valueOf(NewCommandName) + ".command")) {
                Main.instance.commands_Configuration.get("autogenerated.yml").set(String.valueOf(NewCommandName) + ".command", (Object)("/mycmdsample" + i));
                CmdEdit.log.info("= Created config line command " + NewCommandName);
                ++generati;
            }
            if (!Main.instance.commands_Configuration.get("autogenerated.yml").isSet(String.valueOf(NewCommandName) + ".type")) {
                Main.instance.commands_Configuration.get("autogenerated.yml").set(String.valueOf(NewCommandName) + ".type", (Object)"TEXT");
                CmdEdit.log.info("= Created Config line type " + NewCommandName);
                ++generati;
            }
            if (!Main.instance.commands_Configuration.get("autogenerated.yml").isSet(String.valueOf(NewCommandName) + ".text")) {
                final String[] textsave = { "&cText of the command &a" + i };
                Main.instance.commands_Configuration.get("autogenerated.yml").set(String.valueOf(NewCommandName) + ".text".toString(), (Object)textsave);
                CmdEdit.log.info("= Created Config line text " + NewCommandName);
                ++generati;
            }
            if (!Main.instance.commands_Configuration.get("autogenerated.yml").isSet(String.valueOf(NewCommandName) + ".runcmd")) {
                final String[] runcmdsave = { "/sample" };
                Main.instance.commands_Configuration.get("autogenerated.yml").set(String.valueOf(NewCommandName) + ".runcmd".toString(), (Object)runcmdsave);
                CmdEdit.log.info("= Created Config line runcmd " + NewCommandName);
                ++generati;
            }
            if (!Main.instance.commands_Configuration.get("autogenerated.yml").isSet(String.valueOf(NewCommandName) + ".cost")) {
                Main.instance.commands_Configuration.get("autogenerated.yml").set(String.valueOf(NewCommandName) + ".cost", (Object)0);
                CmdEdit.log.info("= Created Config line cost " + NewCommandName);
                ++generati;
            }
            if (!Main.instance.commands_Configuration.get("autogenerated.yml").isSet(String.valueOf(NewCommandName) + ".delaytimer")) {
                Main.instance.commands_Configuration.get("autogenerated.yml").set(String.valueOf(NewCommandName) + ".delaytimer", (Object)5);
                CmdEdit.log.info("= Created Config line delaytimer " + NewCommandName);
                ++generati;
            }
        }
        try {
            Main.instance.commands_Configuration.get("autogenerated.yml").save((File)Main.instance.commands_File.get("autogenerated.yml"));
        }
        catch (final IOException e3) {
            e3.printStackTrace();
        }
        sender.sendMessage(String.valueOf(Language.CHAT_PREFIX) + "§aAuto generate complete!");
        sender.sendMessage(String.valueOf(Language.CHAT_PREFIX) + "§bGenerated : §7" + generati + " §blines. §aReload your config file.");
    }
    
    public static void InitializeEditArrays() {
        CommandsType[] values;
        for (int length = (values = CommandsType.values()).length, i = 0; i < length; ++i) {
            final CommandsType ct = values[i];
            CmdEdit.AllCommandsTypes.add(ct.getName());
        }
        ExecuteForType[] values2;
        for (int length2 = (values2 = ExecuteForType.values()).length, j = 0; j < length2; ++j) {
            final ExecuteForType ef = values2[j];
            CmdEdit.ExecuteForTypes.add(ef.getName());
        }
        CommandExecutionMode[] values3;
        for (int length3 = (values3 = CommandExecutionMode.values()).length, k = 0; k < length3; ++k) {
            final CommandExecutionMode em = values3[k];
            CmdEdit.ExecuteModeTypes.add(em.getName());
        }
        CmdEdit.ConfigOptionsBoolean.add("permission-required");
        CmdEdit.ConfigOptionsBoolean.add("register");
        CmdEdit.ConfigOptionsBoolean.add("require_all_arguments");
        CmdEdit.ConfigOptionsBoolean.add("task_run_immediately");
        CmdEdit.ConfigOptionsBoolean.add("task_run_when_offline");
        CmdEdit.ConfigOptionsBoolean.add("task_show_debug");
        CmdEdit.ConfigOptionsBoolean.add("overlay");
        CmdEdit.ConfigOptionsBoolean.add("show_bypass_message");
        CmdEdit.ConfigOptionsString.add("command");
        CmdEdit.ConfigOptionsString.add("type");
        CmdEdit.ConfigOptionsString.add("permission-node");
        CmdEdit.ConfigOptionsString.add("permission-error");
        CmdEdit.ConfigOptionsString.add("error-message");
        CmdEdit.ConfigOptionsString.add("success-message");
        CmdEdit.ConfigOptionsString.add("cooldown-message");
        CmdEdit.ConfigOptionsString.add("itemcost");
        CmdEdit.ConfigOptionsString.add("alias");
        CmdEdit.ConfigOptionsString.add("iconmenu_title");
        CmdEdit.ConfigOptionsString.add("iconmenu_type");
        CmdEdit.ConfigOptionsString.add("iconmenu_autofill");
        CmdEdit.ConfigOptionsString.add("iconmenu_mode");
        CmdEdit.ConfigOptionsString.add("scoreboard_name");
        CmdEdit.ConfigOptionsString.add("scoreboard_rendertype");
        CmdEdit.ConfigOptionsString.add("server_name");
        CmdEdit.ConfigOptionsString.add("executefor");
        CmdEdit.ConfigOptionsString.add("execute_mode");
        CmdEdit.ConfigOptionsString.add("delaytimer_format");
        CmdEdit.ConfigOptionsString.add("url");
        CmdEdit.ConfigOptionsString.add("user_agent");
        CmdEdit.ConfigOptionsString.add("bar_color");
        CmdEdit.ConfigOptionsString.add("bar_style");
        CmdEdit.ConfigOptionsString.add("bar_flag");
        CmdEdit.ConfigOptionsString.add("broadcast_message_permission_node");
        CmdEdit.ConfigOptionsString.add("generateiconmenu");
        CmdEdit.ConfigOptionsString.add("merchant_title");
        CmdEdit.ConfigOptionsString.add("answer");
        CmdEdit.ConfigOptionsString.add("playerdata_value");
        CmdEdit.ConfigOptionsString.add("leaderboard_text");
        CmdEdit.ConfigOptionsString.add("disable_on_length");
        CmdEdit.ConfigOptionsString.add("get_json_string");
        CmdEdit.ConfigOptionsString.add("get_run_command");
        CmdEdit.ConfigOptionsString.add("log_filename");
        CmdEdit.ConfigOptionsString.add("anvil_title");
        CmdEdit.ConfigOptionsString.add("anvil_slot_text");
        CmdEdit.ConfigOptionsString.add("anvil_left_item");
        CmdEdit.ConfigOptionsString.add("text_style");
        CmdEdit.ConfigOptionsString.add("placeholders_replace_mode");
        CmdEdit.ConfigOptionsString.add("tab_completer_display_mode");
        CmdEdit.ConfigOptionsString.add("regex_pattern");
        CmdEdit.ConfigOptionsString.add("regex_error_message");
        CmdEdit.ConfigOptionsString.add("execute_mode_bypass_node");
        CmdEdit.ConfigOptionsString.add("escape-parameter");
        CmdEdit.ConfigOptionsString.add("exit-message");
        CmdEdit.ConfigOptionsString.add("incorrect-answer");
        CmdEdit.ConfigOptionsString.add("location_name");
        CmdEdit.ConfigOptionsString.add("command_description");
        CmdEdit.ConfigOptionsInteger.add("delaytimer");
        CmdEdit.ConfigOptionsInteger.add("cost");
        CmdEdit.ConfigOptionsInteger.add("iconmenu_size");
        CmdEdit.ConfigOptionsInteger.add("bar_percentage");
        CmdEdit.ConfigOptionsInteger.add("bar_seconds");
        CmdEdit.ConfigOptionsInteger.add("cooldown");
        CmdEdit.ConfigOptionsInteger.add("task_repeat_every_sec");
        CmdEdit.ConfigOptionsInteger.add("task_run_n_times");
        CmdEdit.ConfigOptionsInteger.add("required_args");
        CmdEdit.ConfigOptionsInteger.add("scoreboard_refresh_ticks");
        CmdEdit.ConfigOptionsInteger.add("title.fadein");
        CmdEdit.ConfigOptionsInteger.add("title.fadeout");
        CmdEdit.ConfigOptionsInteger.add("title.stay");
        CmdEdit.ConfigOptionsInteger.add("title.effect_type");
        CmdEdit.ConfigOptionsInteger.add("leaderboard_size");
        CmdEdit.ConfigOptionsInteger.add("broadcast_radius");
        CmdEdit.ConfigOptionsArrayString.add("text");
        CmdEdit.ConfigOptionsArrayString.add("runcmd");
        CmdEdit.ConfigOptionsArrayString.add("iconmenu_commands");
        CmdEdit.ConfigOptionsArrayString.add("scoreboard_text");
        CmdEdit.ConfigOptionsArrayString.add("scoreboard_title");
        CmdEdit.ConfigOptionsArrayString.add("allowed_worlds");
        CmdEdit.ConfigOptionsArrayString.add("tab_completer");
        CmdEdit.ConfigOptionsArrayString.add("allowed_wg_regions");
        CmdEdit.ConfigOptionsArrayString.add("blocked_wg_regions");
        CmdEdit.ConfigOptionsArrayString.add("pattern");
        CmdEdit.ConfigOptionsArrayString.add("pattern_material");
        CmdEdit.ConfigOptionsArrayString.add("merchant_items");
        CmdEdit.ConfigOptionsArrayString.add("disable_on");
        CmdEdit.ConfigOptionsArrayString.add("iconmenu_itemflags");
        CmdEdit.ConfigOptionsArrayString.add("iconmenu_options");
        CmdEdit.ConfigOptionsArrayString.add("anvil_commands");
        CmdEdit.ConfigOptionsArrayString.add("allowed_mycmd_regions");
        CmdEdit.ConfigOptionsArrayString.add("sign_commands");
        CmdEdit.ConfigOptionsArrayString.add("sign_layout");
        CmdEdit.ConfigOptionsArrayString.add("aliases");
    }
}
