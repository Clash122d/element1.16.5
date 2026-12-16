// 
// Decompiled by Procyon v0.6.0
// 

package me.realized.duels.command.commands.queue.subcommands;

import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import org.bukkit.command.Command;
import me.realized.duels.queue.Queue;
import me.realized.duels.kit.KitImpl;
import me.realized.duels.api.kit.Kit;
import me.realized.duels.util.NumberUtil;
import me.realized.duels.util.StringUtil;
import org.bukkit.entity.Player;
import org.bukkit.command.CommandSender;
import me.realized.duels.DuelsPlugin;
import me.realized.duels.command.BaseCommand;

public class JoinCommand extends BaseCommand
{
    public JoinCommand(final DuelsPlugin plugin) {
        super(plugin, "join", "join [-:kit] [bet]", "Joins a queue.", "duels.queue", 2, true, new String[] { "j" });
    }
    
    @Override
    protected void execute(final CommandSender sender, final String label, final String[] args) {
        final Player player = (Player)sender;
        KitImpl kit = null;
        if (!args[1].startsWith("-")) {
            final String name = StringUtil.join(args, " ", 1, args.length - ((args.length > 2) ? 1 : 0)).replace("-", " ");
            kit = this.kitManager.get(name);
            if (kit == null) {
                this.lang.sendMessage(sender, "ERROR.kit.not-found", "name", name);
                return;
            }
        }
        final String kitName = (kit != null) ? kit.getName() : this.lang.getMessage("GENERAL.none");
        final int bet = (args.length > 2) ? NumberUtil.parseInt(args[args.length - 1]).orElse(0) : 0;
        final Queue queue = args[1].equals("-r") ? this.queueManager.randomQueue() : this.queueManager.get((Kit)kit, bet);
        if (queue == null) {
            this.lang.sendMessage(sender, "ERROR.queue.not-found", "bet_amount", bet, "kit", kitName);
            return;
        }
        this.queueManager.queue(player, queue);
    }
    
    @Override
    public List<String> onTabComplete(final CommandSender sender, final Command command, final String alias, final String[] args) {
        if (args.length == 2) {
            return this.handleTabCompletion(args[1], this.kitManager.getNames(true));
        }
        if (args.length > 2) {
            return Arrays.asList("0", "10", "50", "100", "500", "1000");
        }
        return null;
    }
}
