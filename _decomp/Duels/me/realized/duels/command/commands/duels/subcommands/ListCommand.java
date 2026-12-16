// 
// Decompiled by Procyon v0.6.0
// 

package me.realized.duels.command.commands.duels.subcommands;

import me.realized.duels.arena.ArenaImpl;
import me.realized.duels.queue.sign.QueueSignImpl;
import me.realized.duels.util.StringUtil;
import java.util.List;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Function;
import me.realized.duels.api.kit.Kit;
import java.util.Collection;
import java.util.ArrayList;
import org.bukkit.command.CommandSender;
import me.realized.duels.DuelsPlugin;
import me.realized.duels.command.BaseCommand;

public class ListCommand extends BaseCommand
{
    public ListCommand(final DuelsPlugin plugin) {
        super(plugin, "list", null, null, 1, false, new String[] { "ls" });
    }
    
    @Override
    protected void execute(final CommandSender sender, final String label, final String[] args) {
        final List<String> arenas = new ArrayList<String>();
        this.arenaManager.getArenasImpl().forEach(arena -> arenas.add("&" + this.getColor(arena) + arena.getName()));
        final String kits = StringUtil.join(this.kitManager.getKits().stream().map((Function<? super Object, ?>)Kit::getName).collect((Collector<? super Object, ?, List<? super Object>>)Collectors.toList()), ", ");
        final String queues = StringUtil.join(this.queueManager.getQueues().stream().map((Function<? super Object, ?>)Object::toString).collect((Collector<? super Object, ?, List<? super Object>>)Collectors.toList()), ", ");
        final String signs = StringUtil.join(this.queueSignManager.getSigns().stream().map((Function<? super QueueSignImpl, ?>)QueueSignImpl::toString).collect((Collector<? super Object, ?, List<? super Object>>)Collectors.toList()), ", ");
        this.lang.sendMessage(sender, "COMMAND.duels.list", "arenas", arenas.isEmpty() ? this.lang.getMessage("GENERAL.none") : StringUtil.join(arenas, "&r, &r"), "kits", kits.isEmpty() ? this.lang.getMessage("GENERAL.none") : kits, "queues", queues.isEmpty() ? this.lang.getMessage("GENERAL.none") : queues, "queue_signs", signs.isEmpty() ? this.lang.getMessage("GENERAL.none") : signs, "lobby", StringUtil.parse(this.playerManager.getLobby()));
    }
    
    private String getColor(final ArenaImpl arena) {
        return arena.isDisabled() ? "4" : ((arena.getPositions().size() < 2) ? "9" : (arena.isUsed() ? "c" : "a"));
    }
}
