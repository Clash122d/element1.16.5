// 
// Decompiled by Procyon v0.6.0
// 

package it.emmerrei.mycommand.commands;

import it.emmerrei.updater.Updater;
import org.bukkit.entity.Player;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import java.util.logging.Logger;
import it.emmerrei.mycommand.Main;
import org.bukkit.command.CommandExecutor;

public class CmdOthers implements CommandExecutor
{
    Main plugin;
    Logger log;
    
    public CmdOthers(final Main plugin) {
        this.log = Logger.getLogger("Minecraft");
        this.plugin = plugin;
    }
    
    public boolean onCommand(final CommandSender sender, final Command command, final String label, final String[] args) {
        Player player = null;
        if (sender instanceof Player) {
            player = (Player)sender;
        }
        if (command.getName().equalsIgnoreCase("mycommand")) {
            if (!this.plugin.checkPermissions(player, "mycommand.mycommand")) {
                sender.sendMessage(this.plugin.MYCMD_HEAD_TITLE);
                return false;
            }
            sender.sendMessage(this.plugin.MYCMD_HEAD_TITLE);
            sender.sendMessage("§dMake your own, customized §bMinecraft commands");
            sender.sendMessage("§dDeveloped by §bemmerrei §da.k.a. §bIvanpro.");
            sender.sendMessage("");
            sender.sendMessage("§dBukkit §4: §bhttp://dev.bukkit.org/projects/mycommand");
            sender.sendMessage("§dSpigot §4: §bhttp://www.spigotmc.org/resources/mycommand.22272/");
            sender.sendMessage("");
            if (Main.DEBUG_USE_THE_UPDATER) {
                if (Main.instance.updater.getResult() == Updater.UpdateResult.UPDATE_AVAILABLE) {
                    sender.sendMessage("");
                    sender.sendMessage("§5> §bNew update found!");
                    sender.sendMessage("§bLatest available version : §d" + Main.instance.updater.getLatestName());
                    sender.sendMessage("§bDownload Link : §d" + Main.instance.updater.getLatestFileLink());
                    sender.sendMessage("§bInfo : §d http://dev.bukkit.org/projects/mycommand");
                    sender.sendMessage("§bIf you want disable this message, change §dUSE_THE_UPDATER §bin config.yml");
                    sender.sendMessage("");
                }
                else {
                    sender.sendMessage("§dYou are running the latest version available §b" + Main.PLUGIN_VERSION);
                }
            }
            sender.sendMessage("§dType §3/§bmycmd §dto start");
        }
        return command.getName().equalsIgnoreCase("emptycommand");
    }
}
