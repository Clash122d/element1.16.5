// 
// Decompiled by Procyon v0.6.0
// 

package me.onlyfire.firefreeze.command;

import java.util.Iterator;
import org.bukkit.entity.Player;
import me.onlyfire.firefreeze.objects.FreezeProfile;
import org.bukkit.plugin.Plugin;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import me.onlyfire.firefreeze.utils.ColorUtil;
import me.onlyfire.firefreeze.Firefreeze;
import org.bukkit.command.CommandExecutor;

public class MainCommand implements CommandExecutor
{
    private String[] help;
    private String[] setPosHelp;
    private String[] clearPosHelp;
    private Firefreeze plugin;
    
    public MainCommand(final Firefreeze plugin) {
        this.help = new String[] { "", ColorUtil.colorize("&4Fire&cFreeze &7(v2.3)"), "", ColorUtil.colorize("&c/firefreeze arguments:"), ColorUtil.colorize(" &c|- &freload &4- &cReloads the plugin"), ColorUtil.colorize(" &c|- &fupdate &4- &cChecks for updates"), ColorUtil.colorize(" &c|- &frestoredata &4- &cDeletes ALL the entries"), ColorUtil.colorize(" &c|- &fremovedata (player) &4- &cDeletes all the entries for a specified player"), ColorUtil.colorize(" &c|- &funfreezeall &4- &cUnfreezes all the players"), ColorUtil.colorize(" &c|- &fsetpos (frozen|staff|final) &4- &cSets the positions"), ColorUtil.colorize(" &c|- &fclearpos (frozen|staff|final|all) &4- &cClears a position"), "", ColorUtil.colorize("&cOther commands:"), ColorUtil.colorize("&f/freezehistory &4- &cSee the freeze history for a player"), "" };
        this.setPosHelp = new String[] { "", ColorUtil.colorize("&c/firefreeze setpos arguments:"), ColorUtil.colorize(" &c|- &ffrozen &4- &cSets the frozen spawn"), ColorUtil.colorize(" &c|- &fstaff &4- &cSets the staff spawn"), ColorUtil.colorize(" &c|- &ffinal &4- &cSets the final spawn"), "" };
        this.clearPosHelp = new String[] { "", ColorUtil.colorize("&c/firefreeze clearpos arguments:"), ColorUtil.colorize(" &c|- &ffrozen &4- &cClears the frozen spawn"), ColorUtil.colorize(" &c|- &fstaff &4- &cClears the staff spawn"), ColorUtil.colorize(" &c|- &ffinal &4- &cClears the final spawn"), ColorUtil.colorize(" &c|- &fall &4- &cClears all positions"), "" };
        this.plugin = plugin;
    }
    
    public boolean onCommand(final CommandSender sender, final Command command, final String label, final String[] args) {
        if (!sender.hasPermission("firefreeze.admin")) {
            sender.sendMessage(ColorUtil.colorize(this.plugin.getPrefix() + this.plugin.getMessagesFile().getString("errors.not_permission")));
            return true;
        }
        if (args.length == 1) {
            final String s = args[0];
            switch (s) {
                case "reload": {
                    this.plugin.getServer().getPluginManager().disablePlugin((Plugin)this.plugin);
                    this.plugin.getServer().getPluginManager().enablePlugin((Plugin)this.plugin);
                    sender.sendMessage("§aSuccessfully reloaded FireFreeze!");
                    break;
                }
                case "update": {
                    sender.sendMessage("§aChecking for updates...");
                    this.plugin.getUpdater().update();
                    if (this.plugin.getUpdater().updateAvailable()) {
                        sender.sendMessage(ColorUtil.colorize("&4[FireFreeze] &cFound an update on SpigotMC! Please download it at &4https://www.spigotmc.org/resources/77105/"));
                        break;
                    }
                    sender.sendMessage("§aNo update found.");
                    break;
                }
                case "help": {
                    sender.sendMessage(this.help);
                    break;
                }
                case "setpos": {
                    sender.sendMessage(this.setPosHelp);
                    break;
                }
                case "clearpos": {
                    sender.sendMessage(this.clearPosHelp);
                    break;
                }
                case "restoredata": {
                    this.plugin.getConnection().restoreEntries();
                    sender.sendMessage("§aSuccessfully restored the database!");
                    break;
                }
                case "unfreezeall": {
                    for (final FreezeProfile profiles : this.plugin.getAllPlayers()) {
                        if (profiles.isFrozen() && profiles.getWhoFroze() != null) {
                            profiles.forceUnfreeze(profiles.getWhoFroze());
                        }
                    }
                    sender.sendMessage("§aSuccesfully unfroze all the online players!");
                    break;
                }
                default: {
                    sender.sendMessage("§cUnrecognized command! Use /firefreeze help for a list of commands");
                    break;
                }
            }
            return true;
        }
        if (args.length != 2) {
            sender.sendMessage("§4Fire§cFreeze §7(v2.3) | §cType /firefreeze help for a list of commands");
            return true;
        }
        if (!args[0].equalsIgnoreCase("removedata")) {
            if (args[0].equalsIgnoreCase("setpos")) {
                if (!(sender instanceof Player)) {
                    sender.sendMessage(ColorUtil.colorize(this.plugin.getMessagesFile().getString("errors.only_players")));
                    return true;
                }
                final Player player = (Player)sender;
                final String s2 = args[1];
                switch (s2) {
                    case "frozen": {
                        this.plugin.getLocationFile().set("frozen.use", true);
                        this.plugin.getLocationFile().set("frozen.world", player.getLocation().getWorld().getName());
                        this.plugin.getLocationFile().set("frozen.x", player.getLocation().getX());
                        this.plugin.getLocationFile().set("frozen.y", player.getLocation().getY());
                        this.plugin.getLocationFile().set("frozen.z", player.getLocation().getZ());
                        this.plugin.getLocationFile().set("frozen.yaw", player.getLocation().getYaw());
                        this.plugin.getLocationFile().set("frozen.pitch", player.getLocation().getPitch());
                        this.plugin.getLocationFile().saveConfig();
                        player.sendMessage("§aSuccessfully set the 'frozen' spawn.");
                        player.sendMessage("§cNOTE: You need to restart the server to apply the changes!");
                        break;
                    }
                    case "staff": {
                        this.plugin.getLocationFile().set("staff.use", true);
                        this.plugin.getLocationFile().set("staff.world", player.getLocation().getWorld().getName());
                        this.plugin.getLocationFile().set("staff.x", player.getLocation().getX());
                        this.plugin.getLocationFile().set("staff.y", player.getLocation().getY());
                        this.plugin.getLocationFile().set("staff.z", player.getLocation().getZ());
                        this.plugin.getLocationFile().set("staff.yaw", player.getLocation().getYaw());
                        this.plugin.getLocationFile().set("staff.pitch", player.getLocation().getPitch());
                        this.plugin.getLocationFile().saveConfig();
                        player.sendMessage("§aSuccessfully set the 'staff' spawn.");
                        player.sendMessage("§cNOTE: You need to restart the server to apply the changes!");
                        break;
                    }
                    case "final": {
                        this.plugin.getLocationFile().set("final.use", true);
                        this.plugin.getLocationFile().set("final.world", player.getLocation().getWorld().getName());
                        this.plugin.getLocationFile().set("final.x", player.getLocation().getX());
                        this.plugin.getLocationFile().set("final.y", player.getLocation().getY());
                        this.plugin.getLocationFile().set("final.z", player.getLocation().getZ());
                        this.plugin.getLocationFile().set("final.yaw", player.getLocation().getYaw());
                        this.plugin.getLocationFile().set("final.pitch", player.getLocation().getPitch());
                        this.plugin.getLocationFile().saveConfig();
                        player.sendMessage("§aSuccessfully set the 'final' spawn.");
                        player.sendMessage("§cNOTE: You need to restart the server to apply the changes!");
                        break;
                    }
                    default: {
                        sender.sendMessage("§cIncorrect postion! Use §7frozen/staff/final");
                        break;
                    }
                }
            }
            else if (args[0].equalsIgnoreCase("clearpos")) {
                final String s3 = args[1];
                switch (s3) {
                    case "frozen": {
                        this.plugin.getLocationFile().set("frozen.use", false);
                        this.plugin.getLocationFile().set("frozen.world", "world");
                        this.plugin.getLocationFile().set("frozen.x", 0);
                        this.plugin.getLocationFile().set("frozen.y", 0);
                        this.plugin.getLocationFile().set("frozen.z", 0);
                        this.plugin.getLocationFile().set("frozen.yaw", 0);
                        this.plugin.getLocationFile().set("frozen.pitch", 0);
                        this.plugin.getLocationFile().saveConfig();
                        sender.sendMessage("§aSuccessfully cleared the 'frozen' spawn.");
                        sender.sendMessage("§cNOTE: You need to restart the server to apply the changes!");
                        break;
                    }
                    case "staff": {
                        this.plugin.getLocationFile().set("staff.use", false);
                        this.plugin.getLocationFile().set("staff.world", "world");
                        this.plugin.getLocationFile().set("staff.x", 0);
                        this.plugin.getLocationFile().set("staff.y", 0);
                        this.plugin.getLocationFile().set("staff.z", 0);
                        this.plugin.getLocationFile().set("staff.yaw", 0);
                        this.plugin.getLocationFile().set("staff.pitch", 0);
                        this.plugin.getLocationFile().saveConfig();
                        sender.sendMessage("§aSuccessfully cleared the 'staff' spawn.");
                        sender.sendMessage("§cNOTE: You need to restart the server to apply the changes!");
                        break;
                    }
                    case "final": {
                        this.plugin.getLocationFile().set("final.use", false);
                        this.plugin.getLocationFile().set("final.world", "world");
                        this.plugin.getLocationFile().set("final.x", 0);
                        this.plugin.getLocationFile().set("final.y", 0);
                        this.plugin.getLocationFile().set("final.z", 0);
                        this.plugin.getLocationFile().set("final.yaw", 0);
                        this.plugin.getLocationFile().set("final.pitch", 0);
                        this.plugin.getLocationFile().saveConfig();
                        sender.sendMessage("§aSuccessfully cleared the 'final' spawn.");
                        sender.sendMessage("§cNOTE: You need to restart the server to apply the changes!");
                        break;
                    }
                    case "all": {
                        this.plugin.getLocationFile().set("frozen.use", false);
                        this.plugin.getLocationFile().set("frozen.world", "world");
                        this.plugin.getLocationFile().set("frozen.x", 0);
                        this.plugin.getLocationFile().set("frozen.y", 0);
                        this.plugin.getLocationFile().set("frozen.z", 0);
                        this.plugin.getLocationFile().set("frozen.yaw", 0);
                        this.plugin.getLocationFile().set("frozen.pitch", 0);
                        this.plugin.getLocationFile().set("staff.use", false);
                        this.plugin.getLocationFile().set("staff.world", "world");
                        this.plugin.getLocationFile().set("staff.x", 0);
                        this.plugin.getLocationFile().set("staff.y", 0);
                        this.plugin.getLocationFile().set("staff.z", 0);
                        this.plugin.getLocationFile().set("staff.yaw", 0);
                        this.plugin.getLocationFile().set("staff.pitch", 0);
                        this.plugin.getLocationFile().set("final.use", false);
                        this.plugin.getLocationFile().set("final.world", "world");
                        this.plugin.getLocationFile().set("final.x", 0);
                        this.plugin.getLocationFile().set("final.y", 0);
                        this.plugin.getLocationFile().set("final.z", 0);
                        this.plugin.getLocationFile().set("final.yaw", 0);
                        this.plugin.getLocationFile().set("final.pitch", 0);
                        this.plugin.getLocationFile().saveConfig();
                        sender.sendMessage("§aSuccessfully cleared all positions.");
                        sender.sendMessage("§cNOTE: You need to restart the server to apply the changes!");
                        break;
                    }
                    default: {
                        sender.sendMessage("§cIncorrect postion! Use §7frozen/staff/final/all");
                        break;
                    }
                }
            }
            else {
                sender.sendMessage("§cUnrecognized command! Use /firefreeze help for a list of commands");
            }
            return true;
        }
        final Player target = this.plugin.getServer().getPlayerExact(args[1]);
        if (target == null) {
            sender.sendMessage(ColorUtil.colorize(this.plugin.getPrefix() + this.plugin.getMessagesFile().getString("errors.player_not_found")));
            return true;
        }
        this.plugin.getConnection().removeEntriesFor(target.getName());
        sender.sendMessage("§aSuccessfully removed the entries for " + target.getName());
        return true;
    }
}
