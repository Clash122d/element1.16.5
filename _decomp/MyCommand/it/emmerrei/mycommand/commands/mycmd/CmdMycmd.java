// 
// Decompiled by Procyon v0.6.0
// 

package it.emmerrei.mycommand.commands.mycmd;

import org.bukkit.OfflinePlayer;
import net.kyori.adventure.text.Component;
import it.emmerrei.mycommand.utilities.Misc;
import it.emmerrei.mycommand.execute.types.BlockPattern;
import org.bukkit.Bukkit;
import it.emmerrei.mycommand.utilities.MyCommandEconomy;
import net.kyori.adventure.audience.Audience;
import net.kyori.adventure.text.minimessage.MiniMessage;
import it.emmerrei.updater.Updater;
import it.emmerrei.mycommand.execute.types.RawText;
import it.emmerrei.mycommand.utilities.ReplaceVariables;
import it.emmerrei.mycommand.LoadCommands;
import it.emmerrei.mycommand.utilities.Language;
import org.bukkit.entity.Player;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import java.util.logging.Logger;
import it.emmerrei.mycommand.Main;
import org.bukkit.command.CommandExecutor;

public class CmdMycmd implements CommandExecutor
{
    Main plugin;
    Logger log;
    
    public CmdMycmd(final Main plugin) {
        this.log = Logger.getLogger("Minecraft");
        this.plugin = plugin;
    }
    
    public boolean onCommand(final CommandSender sender, final Command command, final String label, final String[] args) {
        Player player = null;
        if (sender instanceof Player) {
            player = (Player)sender;
        }
        if (!command.getName().equalsIgnoreCase("mycmd")) {
            return false;
        }
        if (!this.plugin.checkPermissions(player, "mycommand.mycmd")) {
            sender.sendMessage(Language.NO_PERMISSIONS);
            return false;
        }
        if (args.length <= 0) {
            sender.sendMessage(this.plugin.MYCMD_HEAD_TITLE);
            if (player == null) {
                sender.sendMessage("| §3/§bmycmd §3list      §a| Show all §c" + LoadCommands.Plugin_Commands.size() + "§a custom commands");
                sender.sendMessage("| §3/§bmycmd §3check     §a| Show info about custom commands|");
                sender.sendMessage("|----------------------------------------------------");
                sender.sendMessage("| §3/§bmycmd-reload    §a| Reload the config file(s)      |");
                sender.sendMessage("| §3/§bmycmd-edit      §a| In-game Config manager         |");
                sender.sendMessage("|----------------------------------------------------");
                sender.sendMessage("| §3/§bmycmd-blockset  §a| Show BlockSet commands help    |");
                sender.sendMessage("| §3/§bmycmd-itemset   §a| Show ItemSet commands help     |");
                sender.sendMessage("| §3/§bmycmd-signset   §a| Show SignSet commands help     |");
                sender.sendMessage("| §3/§bmycmd-runas     §a| Show RunAs commands help       |");
                sender.sendMessage("| §3/§bmycmd §3holograms §a| Run commands through Holograms |");
                sender.sendMessage("| §3/§bmycmd-variables §a| Show Variables commands help   |");
                sender.sendMessage("| §3/§bmycmd-playerdata§a| Show PlayerData help           |");
                sender.sendMessage("| §3/§bmycmd-npcs      §a| Show NPCs help                 |");
                sender.sendMessage("| §3/§bmycmd §32         §a| Show page 2                    |");
                sender.sendMessage("=-=-=-=-=-=-=-=-=-=-=§b/mycommand§f-=-=-=-=-=-=-=-=-=-=-=");
            }
            else {
                sender.sendMessage("|");
                if (Main.RUNNING_ON_SPIGOT) {
                    RawText.sendRaw(player, "$RUN_COMMAND$| §3/§bmycmd §3gui        §d     Open §5MyCommand §dIconMenu Interface;&0[&e*&0]$random_colorClick to open\n&aOpen the MyCommand IconMenu interface.;/mycmd gui", ReplaceVariables.ReplaceExceptions.ONLY_COLORCODE, true, true);
                    RawText.sendRaw(player, "$RUN_COMMAND$| §3/§bmycmd §3list        §d     Show all §5" + LoadCommands.Plugin_Commands.size() + "§d custom commands;&0[&e*&0]$random_colorClick to open\n&aShow all avalaible custom commands.\n Use -n to show more information \n or -f file_name.yml;/mycmd list", ReplaceVariables.ReplaceExceptions.ONLY_COLORCODE, true, true);
                    RawText.sendRaw(player, "$RUN_COMMAND$| §3/§bmycmd §3check       §d   Show §5info's §dabout custom commands;&0[&e*&0]$random_colorClick to open\n&aUse this command for get\n&astored information about one command.;/mycmd check", ReplaceVariables.ReplaceExceptions.ONLY_COLORCODE, true, true);
                    RawText.sendRaw(player, "$RUN_COMMAND$| §3/§bmycmd-reload      §d  §5Reload §dthe config file(s);&0[&e*&0]$random_colorClick to open\n&aReload the configuration files.;/mycmd-reload", ReplaceVariables.ReplaceExceptions.ONLY_COLORCODE, true, true);
                    RawText.sendRaw(player, "$RUN_COMMAND$| §3/§bmycmd-edit        §5    In-game Config§d manager;&0[&e*&0]$random_colorClick to open\n&aCustomize your command(s) directly in-game;/mycmd-edit", ReplaceVariables.ReplaceExceptions.ONLY_COLORCODE, true, true);
                    RawText.sendRaw(player, "$RUN_COMMAND$| §3/§bmycmd-blockset    §d  Show §5BlockSet §dcommands help;&0[&e*&0]$random_colorClick to open\nRun command's through any block;/mycmd-blockset", ReplaceVariables.ReplaceExceptions.ONLY_COLORCODE, true, true);
                    RawText.sendRaw(player, "$RUN_COMMAND$| §3/§bmycmd-itemset     §d   Show §5ItemSet §dcommands help;&0[&e*&0]$random_colorClick to open\nRun command's through item in hand;/mycmd-itemset", ReplaceVariables.ReplaceExceptions.ONLY_COLORCODE, true, true);
                    RawText.sendRaw(player, "$RUN_COMMAND$| §3/§bmycmd-signset     §d   Show §5SignSet §dcommands help;&0[&e*&0]$random_colorClick to open\nCreate a list of commands to be executed\nin §a[MYCMD] sign;/mycmd-signset", ReplaceVariables.ReplaceExceptions.ONLY_COLORCODE, true, true);
                    RawText.sendRaw(player, "$RUN_COMMAND$| §3/§bmycmd-runas       §d  Show §5RunAs §dcommands help;&0[&e*&0]$random_colorClick to open\nLaunch command as another player or the console;/mycmd-runas", ReplaceVariables.ReplaceExceptions.ONLY_COLORCODE, true, true);
                    RawText.sendRaw(player, "$RUN_COMMAND$| §3/§bmycmd-variables   §d  Show §5Variables §dcommands help;&0[&e*&0]$random_colorClick to open\nCreate custom placeholders.;/mycmd-variables", ReplaceVariables.ReplaceExceptions.ONLY_COLORCODE, true, true);
                    RawText.sendRaw(player, "$RUN_COMMAND$| §3/§bmycmd-playerdata  §d Show §5PlayerData §dhelp;&0[&e*&0]$random_colorClick to open\nCreate custom databases.;/mycmd-playerdata", ReplaceVariables.ReplaceExceptions.ONLY_COLORCODE, true, true);
                    RawText.sendRaw(player, "$RUN_COMMAND$| §3/§bmycmd-npcs        §d   Show §5NPCs §dhelp;&0[&e*&0]$random_colorClick to open\n&aLaunch commands through Villagers NPC's;/mycmd-npcs", ReplaceVariables.ReplaceExceptions.ONLY_COLORCODE, true, true);
                    RawText.sendRaw(player, "$RUN_COMMAND$| §3/§bmycmd-scheduler   §d Show §5Scheduler §dcommands help;&0[&e*&0]$random_colorClick to open;/mycmd-scheduler", ReplaceVariables.ReplaceExceptions.ONLY_COLORCODE, true, true);
                    RawText.sendRaw(player, "$RUN_COMMAND$| §3/§bmycmd §3hologram      §dRun commands through §5Holograms;&0[&e*&0]$random_colorClick to open;/mycmd hologram", ReplaceVariables.ReplaceExceptions.ONLY_COLORCODE, true, true);
                    sender.sendMessage("|");
                    if (Main.DEBUG_USE_THE_UPDATER) {
                        if (Main.instance.updater.getResult() == Updater.UpdateResult.UPDATE_AVAILABLE) {
                            sender.sendMessage("|           §cNew update available! §5 (§dInfo: §3/§bmycommand§5)");
                        }
                        else {
                            sender.sendMessage("|");
                        }
                    }
                    else {
                        sender.sendMessage("|");
                    }
                    sender.sendMessage("|");
                    RawText.sendRaw(player, "$RUN_COMMAND$| §dViewing §5MyCommand Help Page §d1      §8§l(§bGo to page §32§8§l)§d§l »;§eClick here to open<newline>§ethe help page §62<newline> <newline>§3/§bmycmd §32;/mycmd 2", ReplaceVariables.ReplaceExceptions.ONLY_COLORCODE, true, true);
                }
                else {
                    sender.sendMessage("| §3/§bmycmd §3gui     §d   Open MyCommand IconMenu Interface");
                    sender.sendMessage("| §3/§bmycmd §3list      §d     Show all §c" + LoadCommands.Plugin_Commands.size() + "§d custom commands");
                    sender.sendMessage("| §3/§bmycmd §3check     §d   Show info about custom commands");
                    sender.sendMessage("| §3/§bmycmd-reload    §d  Reload the config file(s)");
                    sender.sendMessage("| §3/§bmycmd-edit      §d    In-game Config manager");
                    sender.sendMessage("| §3/§bmycmd-blockset  §d  Show BlockSet commands help");
                    sender.sendMessage("| §3/§bmycmd-itemset   §d   Show ItemSet commands help");
                    sender.sendMessage("| §3/§bmycmd-signset   §d   Show SignSet command help");
                    sender.sendMessage("| §3/§bmycmd-runas     §d  Show RunAs commands help");
                    sender.sendMessage("| §3/§bmycmd-variables §d  Show Variables commands help");
                    sender.sendMessage("| §3/§bmycmd-playerdata§d Show PlayerData help");
                    sender.sendMessage("| §3/§bmycmd-npcs      §d Show NPCs help)");
                    sender.sendMessage("| §3/§bmycmd hologram §d Run commands through Holograms");
                    sender.sendMessage("| §3/§bmycmd §32         §d    Show page 2");
                    if (Main.DEBUG_USE_THE_UPDATER && Main.instance.updater.getResult() == Updater.UpdateResult.UPDATE_AVAILABLE) {
                        sender.sendMessage("> §cNew update available! §5 (§dInfo: §3/§bmycommand§5)");
                        return true;
                    }
                }
            }
            return true;
        }
        if (args[0].equalsIgnoreCase("minimessage")) {
            final MiniMessage mm = MiniMessage.miniMessage();
            if (player == null) {
                final String test = mm.stripTags("Hello <rainbow>world</rainbow>, isn't <underlined>MiniMessage</underlined> fun?");
                sender.sendMessage(test);
            }
            else {
                final Component parsed = mm.deserialize((Object)"Hello <rainbow>world</rainbow>, isn't <underlined>MiniMessage</underlined> fun?");
                final Audience aplayer = (Audience)player;
                aplayer.sendMessage(parsed);
            }
            return true;
        }
        if (args[0].equalsIgnoreCase("locations")) {
            MiscFeatures.CustomLocations(sender, args);
            return true;
        }
        if (args[0].equalsIgnoreCase("mapimage")) {
            MapImage.RunMapImageCommand(sender, args);
            return true;
        }
        if (args[0].equalsIgnoreCase("region")) {
            MyCmdRegions.runCommand(sender, args);
            return true;
        }
        if (args[0].equalsIgnoreCase("economy")) {
            if (Main.USE_MYCOMMAND_AS_ECONOMY_PLUGIN) {
                sender.sendMessage("> §6MyCommand is hooked into Vault as Economy Plugin.");
                sender.sendMessage("| §bCurrency playerdata value : §3" + MyCommandEconomy.Currency_name);
                sender.sendMessage("| §bSuffix / Symbol : §3" + MyCommandEconomy.suffix);
                sender.sendMessage("| §bManage the currency with §3'/mycmd-playerdata' §bcommand");
            }
            else {
                sender.sendMessage("§cMyCommand isn't being used as Economy Plugin.");
                sender.sendMessage("§cturn it on from MyCommand/config.yml");
            }
            return true;
        }
        if (args[0].equalsIgnoreCase("status")) {
            MiscFeatures.Status(sender, args);
            return true;
        }
        if (args[0].equalsIgnoreCase("spawnnpc")) {
            return true;
        }
        if (args[0].equalsIgnoreCase("opengui")) {
            MiscFeatures.OpenIconMenues(sender, args);
            return true;
        }
        if (args[0].equalsIgnoreCase("uuid") && args.length > 1) {
            final OfflinePlayer off_player = Bukkit.getOfflinePlayer(args[1]);
            sender.sendMessage("UUID : " + off_player.getUniqueId());
            return true;
        }
        if (args[0].equalsIgnoreCase("gui")) {
            return MyCmdGUI.Run(sender, args);
        }
        if (args[0].equalsIgnoreCase("givehead")) {
            return MiscFeatures.GetTexturedHead(sender, args);
        }
        if (args[0].equalsIgnoreCase("log")) {
            return MiscFeatures.WriteLog(sender, args);
        }
        if (args[0].equalsIgnoreCase("tasks")) {
            return CooldownAndTasks.RunTasksCmd(sender, args);
        }
        if (args[0].equalsIgnoreCase("tell") || args[0].equalsIgnoreCase("btell") || args[0].equalsIgnoreCase("tellto") || args[0].equalsIgnoreCase("tellnear") || args[0].equalsIgnoreCase("telltoast")) {
            return Tell.Run(sender, args);
        }
        if (args[0].equalsIgnoreCase("editcooldown")) {
            return CooldownAndTasks.RunCooldownCmd(sender, args);
        }
        if (args[0].equalsIgnoreCase("hologram")) {
            return HolographicCommands.Run(sender, args);
        }
        if (args[0].equalsIgnoreCase("undo")) {
            BlockPattern.Undo(player);
            return true;
        }
        if (args[0].equalsIgnoreCase("playeroptions")) {
            if (!Main.instance.checkPermissions(player, "mycommand.playeroptions")) {
                sender.sendMessage(Language.NO_PERMISSIONS);
                return false;
            }
            return PlayerOptions.Run(sender, args);
        }
        else {
            if (args[0].equalsIgnoreCase("firework")) {
                if (player == null) {
                    sender.sendMessage("sad *boom*");
                }
                else {
                    Misc.spawnRandomFirework(player);
                }
                return true;
            }
            if (args.length == 1 && args[0].equalsIgnoreCase("list")) {
                return CommandList.ShowPage0(sender, args);
            }
            if (args.length > 1 && args[0].equalsIgnoreCase("list") && !args[1].isEmpty()) {
                return CommandList.Run(sender, args);
            }
            if (args[0].equalsIgnoreCase("check")) {
                return CommandCheck.Run(sender, args);
            }
            if (args[0].equalsIgnoreCase("register")) {
                return MiscFeatures.RegisterDebug(sender, args);
            }
            if (args[0].equalsIgnoreCase("bungee")) {
                return RunBungeeCommands.Run(sender, args);
            }
            if (args[0].equalsIgnoreCase("placeholders")) {
                return MiscFeatures.ShowPlaceHolders(sender, args);
            }
            if (args[0].equalsIgnoreCase("books")) {
                return MiscFeatures.BooksFromCommand(sender, args);
            }
            if (args[0].equalsIgnoreCase("compass") && player != null) {
                Misc.TrackingCompass(player, 300);
                return true;
            }
            if (args.length == 1 && args[0].equalsIgnoreCase("3")) {
                sender.sendMessage(this.plugin.MYCMD_HEAD_TITLE);
                sender.sendMessage("|");
                sender.sendMessage("| §3Page 3 > A list of secondary features.");
                sender.sendMessage("| §3/§bmycmd books  §d Create and runs cmd from books");
                sender.sendMessage("| §3/§bmycmd firework §d *Boom*");
                sender.sendMessage("| §3/§bmycmd compass  §d Track the nearest player");
                sender.sendMessage("| §3/§bmycmd undo      §d Undo Block_Pattern command types.");
                sender.sendMessage("| §3/§bmycmd givehead <texture_value>  §dRetrive a textured head");
                sender.sendMessage("|");
                sender.sendMessage("|");
                sender.sendMessage("|");
                sender.sendMessage("|");
                sender.sendMessage("|");
                sender.sendMessage("|");
                sender.sendMessage("|");
                if (Main.RUNNING_ON_SPIGOT && player != null) {
                    RawText.sendRaw(player, "$OPEN_URL$| §bClick here to open the documentation webpage;&cClick to open the<newline>&3Documentation;https://dev.bukkit.org/projects/mycommand/pages/getstarted", ReplaceVariables.ReplaceExceptions.ONLY_COLORCODE, true, true);
                    sender.sendMessage("|");
                    RawText.sendRaw(player, "$OPEN_URL$| §6Click here to donate to §a§lM§2§ly§6§lC§e§lo§d§lm§5§lm§4§la§c§ln§6§ld!;&eClick to donate<newline>&eand show your appreciation<newline>&efor the plugin;https://www.paypal.me/emmerrei", ReplaceVariables.ReplaceExceptions.ONLY_COLORCODE, true, true);
                    sender.sendMessage("|");
                    RawText.sendRaw(player, "$RUN_COMMAND$| §dViewing §5MyCommand Help Page §d3  §d§l« §8§l(§bReturn to page §32§8§l);§eClick here to open<newline>§ethe help page §62<newline> <newline>§3/§bmycmd;/mycmd 2", ReplaceVariables.ReplaceExceptions.ONLY_COLORCODE, true, true);
                }
                else {
                    sender.sendMessage("|");
                    sender.sendMessage("|");
                    sender.sendMessage("| §bDocumentation : https://dev.bukkit.org/projects/mycommand/pages/getstarted");
                    sender.sendMessage("| §6Donations : https://www.paypal.me/emmerrei");
                }
                return true;
            }
            if (args.length == 1 && args[0].equalsIgnoreCase("2")) {
                sender.sendMessage(this.plugin.MYCMD_HEAD_TITLE);
                sender.sendMessage("|");
                if (Main.RUNNING_ON_SPIGOT && player != null) {
                    RawText.sendRaw(player, "$RUN_COMMAND$| §3/§bmycmd §3mapimage          §dShow §5Images on Map §dhelp;&0[&e*&0]&eClick to open;/mycmd mapimage", ReplaceVariables.ReplaceExceptions.ONLY_COLORCODE, true, true);
                    RawText.sendRaw(player, "$RUN_COMMAND$| §3/§bmycmd §3region            §dCreate cuboid regions;&0[&e*&0]&eClick to open;/mycmd region", ReplaceVariables.ReplaceExceptions.ONLY_COLORCODE, true, true);
                    RawText.sendRaw(player, "| §3/§bmycmd §beditcooldown     §dManage §5Player §dCooldown's;&0[&e*&0]$random_colorClick to suggest the command;/mycmd editcooldown", ReplaceVariables.ReplaceExceptions.ONLY_COLORCODE, true, true);
                    RawText.sendRaw(player, "| §3/§bmycmd §3tell §9<§3message§9>   §5Test syntax§d with a message to you;&0[&e*&0]$random_colorClick to suggest the command;/mycmd tell ", ReplaceVariables.ReplaceExceptions.ONLY_COLORCODE, true, true);
                    RawText.sendRaw(player, "| §3/§bmycmd §3tellto §9<§3player§9> <§3message§9> §dText §5to§d a specific player;&0[&e*&0]$random_colorClick to suggest the command;/mycmd tellto ", ReplaceVariables.ReplaceExceptions.ONLY_COLORCODE, true, true);
                    RawText.sendRaw(player, "| §3/§bmycmd §3btell §9<§3message§9>   §5Broadcast a msg §dto all players;&0[&e*&0]$random_colorClick to suggest the command;/mycmd btell ", ReplaceVariables.ReplaceExceptions.ONLY_COLORCODE, true, true);
                    RawText.sendRaw(player, "| §3/§bmycmd §3tellnear §9<§3radius§9> §9<§3message§9> §5Broadcast near players;&0[&e*&0]$random_colorClick to suggest the command;/mycmd tellnear ", ReplaceVariables.ReplaceExceptions.ONLY_COLORCODE, true, true);
                    RawText.sendRaw(player, "| §3/§bmycmd §3telltoast §9<§3player§9> §9<§3message§9> §5Achievement msgs.;&0[&e*&0]$random_colorClick to suggest the command;/mycmd telltoast ", ReplaceVariables.ReplaceExceptions.ONLY_COLORCODE, true, true);
                    RawText.sendRaw(player, "| §3/§bmycmd §3playeroptions §9<§3method§9> <§3values...§9>   §5Debug functions;&0[&e*&0]$random_colorClick to suggest the command;/mycmd playeroptions ", ReplaceVariables.ReplaceExceptions.ONLY_COLORCODE, true, true);
                    RawText.sendRaw(player, "| §3/§bmycmd §3tasks         §d        Manage ongoing §5tasks;&0[&e*&0]$random_colorClick to suggest the command;/mycmd tasks ", ReplaceVariables.ReplaceExceptions.ONLY_COLORCODE, true, true);
                    RawText.sendRaw(player, "| §3/§bmycmd §3bungee        §d      MyCommand Bungee Bridge;&0[&e*&0]$random_colorClick to suggest the command;/mycmd bungee ", ReplaceVariables.ReplaceExceptions.ONLY_COLORCODE, true, true);
                    RawText.sendRaw(player, "| §3/§bmycmd §3log §9<§3message§9>     §d Write a Log Message in /logs/;&0[&e*&0]$random_colorClick to suggest the command;/mycmd log ", ReplaceVariables.ReplaceExceptions.ONLY_COLORCODE, true, true);
                    sender.sendMessage("| §3/§bmycmd §3opengui §9<§3player§9> <§3commandname§9> §d Open ICON_MENU");
                    sender.sendMessage("| §3/§bmycmd placeholders     §d Show some MyCommand placeholders");
                    RawText.sendRaw(player, "$RUN_COMMAND$| §3/§bmycmd status             §d Show server info;&0[&e*&0]$random_colorClick to view server status;/mycmd status", ReplaceVariables.ReplaceExceptions.ONLY_COLORCODE, true, true);
                    RawText.sendRaw(player, "$RUN_COMMAND$| §3/§bmycommand                §d Plugin Credits and updates info;&0[&e*&0]$random_colorClick to open;/mycommand", ReplaceVariables.ReplaceExceptions.ONLY_COLORCODE, true, true);
                    sender.sendMessage("|");
                    RawText.sendRaw(player, "$RUN_COMMAND$| §dViewing §5MyCommand Help Page §d2  §d§l«  §8§l(§bPage §31§8§l);§eClick here to open<newline>§ethe help page §61<newline> <newline>§3/§bmycmd;/mycmd<and>$RUN_COMMAND$   §8§l(§bPage §33§8§l) §d§l»;§eClick here to open<newline>§ethe help page §63<newline> <newline>§3/§bmycmd 3;/mycmd 3", ReplaceVariables.ReplaceExceptions.ONLY_COLORCODE, true, true);
                }
                else {
                    sender.sendMessage("| §3/§bmycmd-scheduler §d Show Scheduler commands help");
                    sender.sendMessage("| §3/§bmycmd mapimage      §dShow §5Images on Map §dhelp");
                    sender.sendMessage("| §3/§bmycmd region      §dCreate cuboid regions");
                    sender.sendMessage("| §3/§bmycmd editcooldown  §d  Manage §5Player §dCooldown's");
                    sender.sendMessage("| §3/§bmycmd §3tell §9<§3message§9>   §dTest syntax with a message to you");
                    sender.sendMessage("| §3/§bmycmd §3tellto §9<§3player§9> <§3message§9> §dText to a specific player");
                    sender.sendMessage("| §3/§bmycmd §3btell §9<§3message§9>    §dBroadcast a message to all players");
                    sender.sendMessage("| §3/§bmycmd §3tellnear §9<§3radius§9> §9<§3msg§9> §dBroadcast near players");
                    sender.sendMessage("| §3/§bmycmd §3playeroptions §9<§3method§9> <§3values...§9> §5Debug functions");
                    sender.sendMessage("| §3/§bmycmd §3tasks        §d    Manage ongoing §5tasks");
                    sender.sendMessage("| §3/§bmycmd §3bungee       §d   MyCommand Bungee Bridge");
                    sender.sendMessage("| §3/§bmycmd opengui <player> <commandname> §d Open ICON_MENU");
                    sender.sendMessage("| §3/§bmycmd placeholders §d  Show a list of available placeholders");
                    sender.sendMessage("| §3/§bmycmd status           §d Show server info");
                    sender.sendMessage("| §3/§bbmycmd           §d If Installed, launch MyCommand Bungee");
                    sender.sendMessage("| §3/§bmycommand        §d       Credits");
                }
                return true;
            }
            if (args.length == 1 && args[0].equalsIgnoreCase("3")) {
                sender.sendMessage(this.plugin.MYCMD_HEAD_TITLE);
                sender.sendMessage("|");
                return true;
            }
            sender.sendMessage("§cCommand not recognized");
            return false;
        }
    }
}
