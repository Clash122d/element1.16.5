// 
// Decompiled by Procyon v0.6.0
// 

package me.realized.duels.command.commands.duels.subcommands;

import java.util.Collection;
import java.util.List;
import org.bukkit.command.Command;
import org.bukkit.Location;
import me.realized.duels.arena.ArenaImpl;
import org.bukkit.entity.Player;
import me.realized.duels.util.StringUtil;
import org.bukkit.command.CommandSender;
import me.realized.duels.DuelsPlugin;
import me.realized.duels.command.BaseCommand;

public class TeleportCommand extends BaseCommand
{
    public TeleportCommand(final DuelsPlugin plugin) {
        super(plugin, "teleport", "teleport [name] <-2>", "Teleports to an arena.", 2, true, new String[] { "tp", "goto" });
    }
    
    @Override
    protected void execute(final CommandSender sender, final String label, final String[] args) {
        final boolean second = args[args.length - 1].equals("-2");
        final String name = StringUtil.join(args, " ", 1, args.length - (second ? 1 : 0)).replace("-", " ");
        final ArenaImpl arena = this.arenaManager.get(name);
        if (arena == null) {
            this.lang.sendMessage(sender, "ERROR.arena.not-found", "name", name);
            return;
        }
        if (arena.getPositions().isEmpty()) {
            this.lang.sendMessage(sender, "ERROR.arena.no-position-set", "name", name);
            return;
        }
        final int pos = second ? 2 : 1;
        final Location location = arena.getPosition(pos);
        if (location == null) {
            this.lang.sendMessage(sender, "ERROR.arena.invalid-position", new Object[0]);
            return;
        }
        ((Player)sender).teleport(location);
        this.lang.sendMessage(sender, "COMMAND.duels.teleport", "name", name, "position", pos);
    }
    
    @Override
    public List<String> onTabComplete(final CommandSender sender, final Command command, final String alias, final String[] args) {
        if (args.length == 2) {
            return this.handleTabCompletion(args[1], this.arenaManager.getNames());
        }
        return null;
    }
}
