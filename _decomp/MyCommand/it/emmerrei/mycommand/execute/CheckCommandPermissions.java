// 
// Decompiled by Procyon v0.6.0
// 

package it.emmerrei.mycommand.execute;

import it.emmerrei.mycommand.utilities.ReplaceVariables;
import it.emmerrei.mycommand.Main;
import it.emmerrei.mycommand.MyCommand;
import org.bukkit.entity.Player;

public class CheckCommandPermissions
{
    public static boolean Check(final Player player, final MyCommand command) {
        if (!command.getPermissionRequired()) {
            return true;
        }
        if (!command.getPermissionRequired()) {
            return false;
        }
        if (Main.instance.checkPermissions(player, "mycommand.cmd.all") || Main.DISABLE_PERMISSIONS) {
            return true;
        }
        if (Main.instance.checkPermissions(player, command.getPermissionNode())) {
            return true;
        }
        final String permerror = ReplaceVariables.Replace(player, command.getPermissionErrorMessage(), "", ReplaceVariables.ReplaceExceptions.NORMAL_MODE, 0, true);
        player.sendMessage(permerror);
        return false;
    }
}
