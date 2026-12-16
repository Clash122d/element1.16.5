// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.command;

import com.projectkorra.projectkorra.BendingPlayer;
import org.bukkit.entity.Player;
import java.util.List;
import org.bukkit.command.CommandSender;

public class CheatCommand extends PKCommand
{
    public CheatCommand() {
        super("cheat", "/bending cheat", "cheat", new String[] { "cheat" });
    }
    
    @Override
    public void execute(final CommandSender sender, final List<String> args) {
        if (!this.hasPermission(sender) || !this.correctLength(sender, args.size(), 0, 0) || !this.isPlayer(sender)) {
            return;
        }
        final Player player = (Player)sender;
        final BendingPlayer bPlayer = BendingPlayer.getBendingPlayer(player.getUniqueId());
        if (bPlayer == null) {
            return;
        }
        bPlayer.setCheats(!bPlayer.isCheats());
        sender.sendMessage("Successfully toggled cheats to " + bPlayer.isCheats());
    }
}
