// 
// Decompiled by Procyon v0.6.0
// 

package me.realized.duels.command.commands.duels.subcommands;

import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import org.bukkit.command.Command;
import me.realized.duels.data.UserData;
import me.realized.duels.util.NumberUtil;
import org.bukkit.command.CommandSender;
import me.realized.duels.DuelsPlugin;
import me.realized.duels.command.BaseCommand;

public class SetratingCommand extends BaseCommand
{
    public SetratingCommand(final DuelsPlugin plugin) {
        super(plugin, "setrating", "setrating [name] [amount]", "Sets player's rating.", 3, false, new String[0]);
    }
    
    @Override
    protected void execute(final CommandSender sender, final String label, final String[] args) {
        final UserData user = this.userManager.get(args[1]);
        if (user == null) {
            this.lang.sendMessage(sender, "ERROR.data.not-found", "name", args[1]);
            return;
        }
        final int rating = Math.max(NumberUtil.parseInt(args[args.length - 1]).orElse(this.config.getDefaultRating()), 0);
        user.setRating(rating);
        this.lang.sendMessage(sender, "COMMAND.duels.set-rating", "name", user.getName(), "kit", "all", "rating", rating);
    }
    
    @Override
    public List<String> onTabComplete(final CommandSender sender, final Command command, final String alias, final String[] args) {
        if (args.length == 3) {
            return this.handleTabCompletion(args[2], this.kitManager.getNames(true));
        }
        if (args.length > 3) {
            return Arrays.asList("0", "10", "50", "100", "500", "1000");
        }
        return null;
    }
}
