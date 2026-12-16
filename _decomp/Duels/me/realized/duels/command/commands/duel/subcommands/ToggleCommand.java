// 
// Decompiled by Procyon v0.6.0
// 

package me.realized.duels.command.commands.duel.subcommands;

import me.realized.duels.data.UserData;
import org.bukkit.entity.Player;
import org.bukkit.command.CommandSender;
import me.realized.duels.DuelsPlugin;
import me.realized.duels.command.BaseCommand;

public class ToggleCommand extends BaseCommand
{
    public ToggleCommand(final DuelsPlugin plugin) {
        super(plugin, "toggle", null, null, "duels.toggle", 1, true, new String[0]);
    }
    
    @Override
    protected void execute(final CommandSender sender, final String label, final String[] args) {
        final UserData user = this.userManager.get((Player)sender);
        if (user == null) {
            this.lang.sendMessage(sender, "ERROR.data.load-failure", new Object[0]);
            return;
        }
        user.setRequests(!user.canRequest());
        this.lang.sendMessage(sender, "COMMAND.duel.toggle." + (user.canRequest() ? "enabled" : "disabled"), new Object[0]);
    }
}
