// 
// Decompiled by Procyon v0.6.0
// 

package me.realized.duels.command.commands.duel.subcommands;

import java.util.List;
import me.realized.duels.kit.KitImpl;
import me.realized.duels.api.user.UserManager;
import me.realized.duels.api.kit.Kit;
import me.realized.duels.util.StringUtil;
import org.bukkit.command.CommandSender;
import me.realized.duels.DuelsPlugin;
import me.realized.duels.command.BaseCommand;

public class TopCommand extends BaseCommand
{
    public TopCommand(final DuelsPlugin plugin) {
        super(plugin, "top", "top [-:kit:wins:losses]", "Displays top wins, losses, or rating for kit.", "duels.top", 2, true, new String[0]);
    }
    
    @Override
    protected void execute(final CommandSender sender, final String label, final String[] args) {
        if (!this.userManager.isLoaded()) {
            this.lang.sendMessage(sender, "ERROR.data.not-loaded", new Object[0]);
            return;
        }
        UserManager.TopEntry topEntry;
        if (args[1].equals("-")) {
            topEntry = this.userManager.getTopRatings();
        }
        else if (args[1].equalsIgnoreCase("wins")) {
            topEntry = this.userManager.getWins();
        }
        else if (args[1].equalsIgnoreCase("losses")) {
            topEntry = this.userManager.getLosses();
        }
        else {
            final String name = StringUtil.join(args, " ", 1, args.length);
            final KitImpl kit = this.kitManager.get(name);
            if (kit == null) {
                this.lang.sendMessage(sender, "ERROR.kit.not-found", "name", name);
                return;
            }
            topEntry = this.userManager.getTopRatings(kit);
        }
        final List<UserManager.TopData> top;
        if (topEntry == null || (top = topEntry.getData()).isEmpty()) {
            this.lang.sendMessage(sender, "ERROR.top.no-data-available", new Object[0]);
            return;
        }
        this.lang.sendMessage(sender, "COMMAND.duel.top.next-update", "remaining", this.userManager.getNextUpdate(topEntry.getCreation()));
        this.lang.sendMessage(sender, "COMMAND.duel.top.header", "type", topEntry.getType());
        for (int i = 0; i < top.size(); ++i) {
            final UserManager.TopData data = top.get(i);
            this.lang.sendMessage(sender, "COMMAND.duel.top.display-format", "rank", i + 1, "name", data.getName(), "score", data.getValue(), "identifier", topEntry.getIdentifier());
        }
        this.lang.sendMessage(sender, "COMMAND.duel.top.footer", "type", topEntry.getType());
    }
}
