// 
// Decompiled by Procyon v0.6.0
// 

package it.emmerrei.mycommand.commands;

import it.emmerrei.mycommand.execute.types.RawText;
import it.emmerrei.mycommand.utilities.ReplaceVariables;
import it.emmerrei.mycommand.utilities.Scheduler;
import org.bukkit.plugin.Plugin;
import it.emmerrei.mycommand.utilities.HolographicFeatures;
import it.emmerrei.mycommand.LoadCommands;
import it.emmerrei.mycommand.utilities.Language;
import org.bukkit.entity.Player;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import java.util.logging.Logger;
import it.emmerrei.mycommand.Main;
import org.bukkit.command.CommandExecutor;

public class CmdReload implements CommandExecutor
{
    Main plugin;
    Logger log;
    
    public CmdReload(final Main plugin) {
        this.log = Logger.getLogger("Minecraft");
        this.plugin = plugin;
    }
    
    public boolean onCommand(final CommandSender sender, final Command command, final String label, final String[] args) {
        Player player = null;
        if (sender instanceof Player) {
            player = (Player)sender;
        }
        if (!command.getName().equalsIgnoreCase("mycmd-reload")) {
            return false;
        }
        if (!this.plugin.checkPermissions(player, "mycommand.reload")) {
            sender.sendMessage(Language.NO_PERMISSIONS);
            return false;
        }
        sender.sendMessage(this.plugin.MYCMD_HEAD_TITLE);
        if (args.length > 0) {
            if (args[0].equalsIgnoreCase("commands")) {
                final long time = System.currentTimeMillis();
                this.plugin.ReloadConfigFile("onlycmd");
                sender.sendMessage(String.valueOf(Language.CHAT_PREFIX) + "§aCommands reloaded in §8(§7" + (System.currentTimeMillis() - time) + "ms§8)");
                sender.sendMessage(String.valueOf(Language.CHAT_PREFIX) + "§6Custom commands found : §e" + LoadCommands.Plugin_Commands.size());
                return true;
            }
            if (args[0].equalsIgnoreCase("holograms")) {
                final long time = System.currentTimeMillis();
                HolographicFeatures.removeByName("", true);
                HolographicFeatures.fixed_entity_ids.clear();
                sender.sendMessage(String.valueOf(Language.CHAT_PREFIX) + "§3Reloaded. §b" + HolographicFeatures.RespawnAlltheHolograms() + " hologram respawned in §8(§7" + (System.currentTimeMillis() - time) + "ms§8)");
                return true;
            }
            if (args[0].equalsIgnoreCase("all")) {
                final long time = System.currentTimeMillis();
                this.plugin.getServer().getScheduler().cancelTasks((Plugin)this.plugin);
                sender.sendMessage(String.valueOf(Language.CHAT_PREFIX) + "§c/reload all isn't suggested if you just need to reload the commands.");
                sender.sendMessage(String.valueOf(Language.CHAT_PREFIX) + "§cUse /reload commands instead.");
                sender.sendMessage(String.valueOf(Language.CHAT_PREFIX) + "§cAll Tasks Stopped! Also Warmups and Cooldowns.");
                this.plugin.ReloadConfigFile("all");
                if (Scheduler.ENABLED) {
                    Scheduler.MainScheduler();
                    sender.sendMessage(String.valueOf(Language.CHAT_PREFIX) + "§cScheduler restarted!");
                }
                HolographicFeatures.removeByName("", true);
                HolographicFeatures.fixed_entity_ids.clear();
                sender.sendMessage(String.valueOf(Language.CHAT_PREFIX) + "§3Reloaded. §b" + HolographicFeatures.RespawnAlltheHolograms() + " hologram respawned.");
                sender.sendMessage(String.valueOf(Language.CHAT_PREFIX) + "§aReload completed in §8(§7" + (System.currentTimeMillis() - time) + "ms§8)");
                return true;
            }
            sender.sendMessage(String.valueOf(Language.CHAT_PREFIX) + "§cCommand not recognized.");
        }
        else {
            if (Main.RUNNING_ON_SPIGOT && player != null) {
                RawText.sendRaw(player, "$RUN_COMMAND$| §b/mycmd-reload commands §d§o(Reload only CustomCommand(s));&0[&e*&0]$random_colorClick for execute;/mycmd-reload commands", ReplaceVariables.ReplaceExceptions.ONLY_COLORCODE, true, true);
                RawText.sendRaw(player, "$RUN_COMMAND$| §b/mycmd-reload holograms      §d§o(Respawn all the holograms);&0[&e*&0]$random_colorClick for execute;/mycmd-reload holograms", ReplaceVariables.ReplaceExceptions.ONLY_COLORCODE, true, true);
                RawText.sendRaw(player, "$RUN_COMMAND$| §b/mycmd-reload all      §d§o(Reload all the config files);&0[&e*&0]$random_colorClick for execute;/mycmd-reload all", ReplaceVariables.ReplaceExceptions.ONLY_COLORCODE, true, true);
            }
            else {
                sender.sendMessage("| §b/mycmd-reload commands §d§o(Reload only CustomCommand(s))");
                sender.sendMessage("| §b/mycmd-reload holograms      §d§o(Respawn all the holograms)");
                sender.sendMessage("| §b/mycmd-reload all      §d§o(Reload all the config files)");
            }
            sender.sendMessage("§3+ - - - - - - - - - - - §b[Info]§3 - - - - - - - - - - - -");
            sender.sendMessage("| §eListener(s) require plugin/server restart.");
            sender.sendMessage("| §4register: true §crequire plugin/server restart!");
        }
        return true;
    }
}
