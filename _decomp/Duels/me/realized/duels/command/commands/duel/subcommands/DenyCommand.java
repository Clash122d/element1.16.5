// 
// Decompiled by Procyon v0.6.0
// 

package me.realized.duels.command.commands.duel.subcommands;

import me.realized.duels.request.RequestImpl;
import org.bukkit.event.Event;
import me.realized.duels.api.request.Request;
import me.realized.duels.api.event.request.RequestDenyEvent;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.command.CommandSender;
import me.realized.duels.DuelsPlugin;
import me.realized.duels.command.BaseCommand;

public class DenyCommand extends BaseCommand
{
    public DenyCommand(final DuelsPlugin plugin) {
        super(plugin, "deny", "deny [player]", "Declines a duel request.", 2, true, new String[0]);
    }
    
    @Override
    protected void execute(final CommandSender sender, final String label, final String[] args) {
        final Player player = (Player)sender;
        final Player target = Bukkit.getPlayerExact(args[1]);
        if (target == null || !player.canSee(target)) {
            this.lang.sendMessage(sender, "ERROR.player.not-found", "name", args[1]);
            return;
        }
        final RequestImpl request;
        if ((request = this.requestManager.remove(target, player)) == null) {
            this.lang.sendMessage(sender, "ERROR.duel.no-request", "name", target.getName());
            return;
        }
        final RequestDenyEvent event = new RequestDenyEvent(player, target, request);
        Bukkit.getPluginManager().callEvent((Event)event);
        this.lang.sendMessage((CommandSender)player, "COMMAND.duel.request.deny.receiver", "name", target.getName());
        this.lang.sendMessage((CommandSender)target, "COMMAND.duel.request.deny.sender", "name", player.getName());
    }
}
