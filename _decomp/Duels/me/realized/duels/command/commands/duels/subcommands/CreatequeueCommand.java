// 
// Decompiled by Procyon v0.6.0
// 

package me.realized.duels.command.commands.duels.subcommands;

import java.util.Collection;
import java.util.Arrays;
import java.util.List;
import org.bukkit.command.Command;
import me.realized.duels.kit.KitImpl;
import me.realized.duels.api.kit.Kit;
import me.realized.duels.util.StringUtil;
import me.realized.duels.util.NumberUtil;
import org.bukkit.command.CommandSender;
import me.realized.duels.DuelsPlugin;
import me.realized.duels.command.BaseCommand;

public class CreatequeueCommand extends BaseCommand
{
    public CreatequeueCommand(final DuelsPlugin plugin) {
        super(plugin, "createqueue", "createqueue [bet] [-:kit]", "Creates a queue with given bet and kit.", 3, false, new String[] { "createq" });
    }
    
    @Override
    protected void execute(final CommandSender sender, final String label, final String[] args) {
        final int bet = NumberUtil.parseInt(args[1]).orElse(0);
        KitImpl kit = null;
        if (!args[2].equals("-")) {
            final String name = StringUtil.join(args, " ", 2, args.length).replace("-", " ");
            kit = this.kitManager.get(name);
            if (kit == null) {
                this.lang.sendMessage(sender, "ERROR.kit.not-found", "name", name);
                return;
            }
        }
        final String kitName = (kit != null) ? kit.getName() : this.lang.getMessage("GENERAL.none");
        if (this.queueManager.create(sender, (Kit)kit, bet) == null) {
            this.lang.sendMessage(sender, "ERROR.queue.already-exists", "kit", kitName, "bet_amount", bet);
            return;
        }
        this.lang.sendMessage(sender, "COMMAND.duels.create-queue", "kit", kitName, "bet_amount", bet);
    }
    
    @Override
    public List<String> onTabComplete(final CommandSender sender, final Command command, final String alias, final String[] args) {
        if (args.length == 2) {
            return Arrays.asList("0", "10", "50", "100", "500", "1000");
        }
        if (args.length > 2) {
            return this.handleTabCompletion(args[2], this.kitManager.getNames(true));
        }
        return null;
    }
}
