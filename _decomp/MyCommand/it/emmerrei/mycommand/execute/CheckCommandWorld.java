// 
// Decompiled by Procyon v0.6.0
// 

package it.emmerrei.mycommand.execute;

import it.emmerrei.mycommand.utilities.ReplaceVariables;
import org.bukkit.entity.Player;
import it.emmerrei.mycommand.MyCommand;

public class CheckCommandWorld
{
    public static boolean Check(final MyCommand command, final Player player) {
        if (!command.getAllowedWorlds().contains(player.getWorld().getName())) {
            if (command.getErrorMessage() != null) {
                final String CmdError = ReplaceVariables.Replace(player, command.getErrorMessage(), "", ReplaceVariables.ReplaceExceptions.NORMAL_MODE, 0, true);
                player.sendMessage(CmdError);
            }
            else {
                player.sendMessage("§cThis command is not accessible from this world");
            }
            return false;
        }
        return true;
    }
}
