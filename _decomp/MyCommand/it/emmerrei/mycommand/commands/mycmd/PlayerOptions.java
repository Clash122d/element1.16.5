// 
// Decompiled by Procyon v0.6.0
// 

package it.emmerrei.mycommand.commands.mycmd;

import it.emmerrei.mycommand.utilities.PlayerOptionsFeatures;
import org.bukkit.entity.Player;
import org.bukkit.command.CommandSender;

public class PlayerOptions
{
    public static boolean Run(final CommandSender sender, final String[] args) {
        Player player = null;
        if (sender instanceof Player) {
            player = (Player)sender;
        }
        if (args.length > 2) {
            String Value = "";
            for (int x = 1; x < args.length; ++x) {
                if (x == 1) {
                    Value = String.valueOf(args[x]) + ":";
                }
                else {
                    Value = String.valueOf(Value) + " " + args[x];
                }
            }
            if (PlayerOptionsFeatures.Edit(player, Value)) {
                sender.sendMessage("§aExecuted.");
            }
            else {
                sender.sendMessage("§cThis option doesn't exist or generated an error.");
            }
        }
        else {
            sender.sendMessage("§3/§bmycmd §3playeroptions §9<§3method§9> <§3values...§9>");
        }
        return true;
    }
}
