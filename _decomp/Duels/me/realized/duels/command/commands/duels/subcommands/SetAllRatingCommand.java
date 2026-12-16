// 
// Decompiled by Procyon v0.6.0
// 

package me.realized.duels.command.commands.duels.subcommands;

import java.util.List;
import org.bukkit.command.Command;
import java.util.OptionalInt;
import java.util.concurrent.ForkJoinPool;
import me.realized.duels.util.NumberUtil;
import org.bukkit.command.CommandSender;
import me.realized.duels.DuelsPlugin;
import me.realized.duels.command.BaseCommand;

public class SetAllRatingCommand extends BaseCommand
{
    public SetAllRatingCommand(final DuelsPlugin plugin) {
        super(plugin, "setallrating", "setallrating [rating]", "Resets rating for all players.", 2, false, new String[0]);
    }
    
    @Override
    protected void execute(final CommandSender sender, final String label, final String[] args) {
        final OptionalInt rating = NumberUtil.parseInt(args[1]);
        if (rating.isEmpty()) {
            sender.sendMessage("Failed to parse integer!");
            return;
        }
        ForkJoinPool.commonPool().execute(() -> this.duelsRepository.setRatingForAllUsers(rating.getAsInt()));
        sender.sendMessage("Rating successfully reset for all players!");
    }
    
    @Override
    public List<String> onTabComplete(final CommandSender sender, final Command command, final String alias, final String[] args) {
        return null;
    }
}
