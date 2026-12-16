// 
// Decompiled by Procyon v0.6.0
// 

package me.realized.duels.command.commands.duels.subcommands;

import org.bukkit.command.Command;
import me.realized.duels.arena.ArenaImpl;
import org.bukkit.OfflinePlayer;
import org.bukkit.Location;
import java.util.List;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Function;
import me.realized.duels.kit.KitImpl;
import java.util.Collection;
import me.realized.duels.util.StringUtil;
import org.bukkit.command.CommandSender;
import me.realized.duels.DuelsPlugin;
import me.realized.duels.command.BaseCommand;

public class InfoCommand extends BaseCommand
{
    public InfoCommand(final DuelsPlugin plugin) {
        super(plugin, "info", "info [name]", "Displays information about the selected arena.", 2, false, new String[0]);
    }
    
    @Override
    protected void execute(final CommandSender sender, final String label, final String[] args) {
        final String name = StringUtil.join(args, " ", 1, args.length).replace("-", " ");
        final ArenaImpl arena = this.arenaManager.get(name);
        if (arena == null) {
            this.lang.sendMessage(sender, "ERROR.arena.not-found", "name", name);
            return;
        }
        final String inUse = arena.isUsed() ? this.lang.getMessage("GENERAL.true") : this.lang.getMessage("GENERAL.false");
        final String disabled = arena.isDisabled() ? this.lang.getMessage("GENERAL.true") : this.lang.getMessage("GENERAL.false");
        final String kits = StringUtil.join(arena.getKits().stream().map((Function<? super Object, ?>)KitImpl::getName).collect((Collector<? super Object, ?, List<? super Object>>)Collectors.toList()), ", ");
        final String positions = StringUtil.join(arena.getPositions().values().stream().map((Function<? super Location, ?>)StringUtil::parse).collect((Collector<? super Object, ?, List<? super Object>>)Collectors.toList()), ", ");
        final String players = StringUtil.join(arena.getPlayers().stream().map((Function<? super Object, ?>)OfflinePlayer::getName).collect((Collector<? super Object, ?, List<? super Object>>)Collectors.toList()), ", ");
        this.lang.sendMessage(sender, "COMMAND.duels.info", "name", name, "in_use", inUse, "disabled", disabled, "kits", kits.isEmpty() ? this.lang.getMessage("GENERAL.none") : kits, "positions", positions.isEmpty() ? this.lang.getMessage("GENERAL.none") : positions, "players", players.isEmpty() ? this.lang.getMessage("GENERAL.none") : players);
    }
    
    @Override
    public List<String> onTabComplete(final CommandSender sender, final Command command, final String alias, final String[] args) {
        if (args.length == 2) {
            return this.handleTabCompletion(args[1], this.arenaManager.getNames());
        }
        return null;
    }
}
