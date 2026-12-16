// 
// Decompiled by Procyon v0.6.0
// 

package me.realized.duels.command.commands.duels.subcommands;

import me.realized.duels.api.kit.Kit;
import me.realized.duels.queue.Queue;
import org.bukkit.Location;
import me.realized.duels.queue.sign.QueueSignImpl;
import me.realized.duels.util.StringUtil;
import org.bukkit.Material;
import me.realized.duels.util.BlockUtil;
import org.bukkit.block.Sign;
import org.bukkit.entity.Player;
import org.bukkit.command.CommandSender;
import me.realized.duels.DuelsPlugin;
import me.realized.duels.command.BaseCommand;

public class DeletesignCommand extends BaseCommand
{
    public DeletesignCommand(final DuelsPlugin plugin) {
        super(plugin, "deletesign", null, null, 1, true, new String[] { "delsign" });
    }
    
    @Override
    protected void execute(final CommandSender sender, final String label, final String[] args) {
        final Player player = (Player)sender;
        final Sign sign = BlockUtil.getTargetBlock(player, Sign.class, 6);
        if (sign == null) {
            this.lang.sendMessage(sender, "ERROR.sign.not-a-sign", new Object[0]);
            return;
        }
        final QueueSignImpl queueSign = this.queueSignManager.remove(player, sign.getLocation());
        if (queueSign == null) {
            this.lang.sendMessage(sender, "ERROR.sign.not-found", new Object[0]);
            return;
        }
        sign.setType(Material.AIR);
        sign.update(true);
        final Location location = sign.getLocation();
        final Queue queue = queueSign.getQueue();
        final Kit kit = queue.getKit();
        final String kitName = (kit != null) ? kit.getName() : this.lang.getMessage("GENERAL.none");
        this.lang.sendMessage(sender, "COMMAND.duels.del-sign", "location", StringUtil.parse(location), "kit", kitName, "bet_amount", queue.getBet());
    }
}
