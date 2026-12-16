// 
// Decompiled by Procyon v0.6.0
// 

package me.realized.duels.command.commands.duels.subcommands;

import java.util.Collection;
import java.util.Arrays;
import java.util.List;
import org.bukkit.command.Command;
import org.bukkit.Location;
import me.realized.duels.queue.Queue;
import me.realized.duels.kit.KitImpl;
import me.realized.duels.api.kit.Kit;
import me.realized.duels.util.StringUtil;
import me.realized.duels.util.NumberUtil;
import me.realized.duels.util.BlockUtil;
import org.bukkit.block.Sign;
import org.bukkit.entity.Player;
import org.bukkit.command.CommandSender;
import me.realized.duels.DuelsPlugin;
import me.realized.duels.command.BaseCommand;

public class AddsignCommand extends BaseCommand
{
    public AddsignCommand(final DuelsPlugin plugin) {
        super(plugin, "addsign", "addsign [bet] [kit:-]", "Creates a queue sign with given bet and kit.", 3, true, new String[0]);
    }
    
    @Override
    protected void execute(final CommandSender sender, final String label, final String[] args) {
        final Player player = (Player)sender;
        final Sign sign = BlockUtil.getTargetBlock(player, Sign.class, 6);
        if (sign == null) {
            this.lang.sendMessage(sender, "ERROR.sign.not-a-sign", new Object[0]);
            return;
        }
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
        final Queue queue = this.queueManager.get((Kit)kit, bet);
        if (queue == null) {
            this.lang.sendMessage(sender, "ERROR.queue.not-found", "bet_amount", bet, "kit", kitName);
            return;
        }
        if (!this.queueSignManager.create(player, sign.getLocation(), queue)) {
            this.lang.sendMessage(sender, "ERROR.sign.already-exists", new Object[0]);
            return;
        }
        final Location location = sign.getLocation();
        this.lang.sendMessage(sender, "COMMAND.duels.add-sign", "location", StringUtil.parse(location), "kit", kitName, "bet_amount", bet);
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
