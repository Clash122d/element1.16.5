// 
// Decompiled by Procyon v0.6.0
// 

package me.simplicitee.project.addons;

import java.util.Iterator;
import com.projectkorra.projectkorra.ability.CoreAbility;
import org.bukkit.entity.Player;
import org.bukkit.ChatColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.command.CommandExecutor;

public class ProjectCommand implements CommandExecutor
{
    public boolean onCommand(final CommandSender sender, final Command command, final String label, final String[] args) {
        if (args.length == 0) {
            sender.sendMessage(ProjectAddons.instance.version());
            sender.sendMessage(new StringBuilder().append(ChatColor.GREEN).append(ChatColor.BOLD).append("/projectaddons bendingboard").toString());
            return true;
        }
        if (args.length == 1 && sender instanceof Player) {
            if (args[0].equalsIgnoreCase("bendingboard") && ProjectAddons.instance.isBoardEnabled()) {
                if (ProjectAddons.instance.getBoardManager().toggleDisabled((Player)sender)) {
                    sender.sendMessage(ProjectAddons.instance.prefix() + String.valueOf(ChatColor.RESET) + " BendingBoard: " + String.valueOf(ChatColor.RED) + "DISABLED");
                }
                else {
                    sender.sendMessage(ProjectAddons.instance.prefix() + String.valueOf(ChatColor.RESET) + " BendingBoard: " + String.valueOf(ChatColor.GREEN) + "ENABLED");
                }
            }
            else if (args[0].equalsIgnoreCase("active")) {
                for (CoreAbility ability : CoreAbility.getAbilitiesByInstances()) {
                    if (ability.getPlayer().getUniqueId() == ((Player)sender).getUniqueId()) {
                        sender.sendMessage(String.valueOf(ability.getElement().getColor()) + ability.getName() + String.valueOf(ChatColor.WHITE) + " : " + (System.currentTimeMillis() - ability.getStartTime()));
                    }
                }
            }
            return true;
        }
        return false;
    }
}
