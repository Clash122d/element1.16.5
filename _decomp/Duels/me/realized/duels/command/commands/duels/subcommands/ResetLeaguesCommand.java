// 
// Decompiled by Procyon v0.6.0
// 

package me.realized.duels.command.commands.duels.subcommands;

import java.util.List;
import org.bukkit.command.Command;
import me.realized.duels.repository.DuelsRepository;
import java.util.Objects;
import java.util.concurrent.ForkJoinPool;
import org.bukkit.command.CommandSender;
import me.realized.duels.DuelsPlugin;
import me.realized.duels.command.BaseCommand;

public class ResetLeaguesCommand extends BaseCommand
{
    public ResetLeaguesCommand(final DuelsPlugin plugin) {
        super(plugin, "resetleagues", "resetleagues", "Resets all leagues.", 1, false, new String[0]);
    }
    
    @Override
    protected void execute(final CommandSender sender, final String label, final String[] args) {
        final ForkJoinPool commonPool = ForkJoinPool.commonPool();
        final DuelsRepository duelsRepository = this.duelsRepository;
        Objects.requireNonNull(duelsRepository);
        commonPool.execute(duelsRepository::resetAllLeagues);
        sender.sendMessage("Leagues successfully reset!");
    }
    
    @Override
    public List<String> onTabComplete(final CommandSender sender, final Command command, final String alias, final String[] args) {
        return null;
    }
}
