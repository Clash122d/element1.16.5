// 
// Decompiled by Procyon v0.6.0
// 

package me.realized.duels.command.commands.duels.subcommands;

import me.realized.duels.util.StringUtil;
import org.bukkit.command.CommandSender;
import me.realized.duels.DuelsPlugin;
import me.realized.duels.command.BaseCommand;

public class CreateCommand extends BaseCommand
{
    public CreateCommand(final DuelsPlugin plugin) {
        super(plugin, "create", "create [name]", "Creates an arena with given name.", 2, true, new String[0]);
    }
    
    @Override
    protected void execute(final CommandSender sender, final String label, final String[] args) {
        final String name = StringUtil.join(args, " ", 1, args.length);
        if (!StringUtil.isAlphanumeric(name)) {
            this.lang.sendMessage(sender, "ERROR.command.name-not-alphanumeric", "name", name);
            return;
        }
        if (!this.arenaManager.create(sender, name)) {
            this.lang.sendMessage(sender, "ERROR.arena.already-exists", "name", name);
            return;
        }
        this.lang.sendMessage(sender, "COMMAND.duels.create", "name", name);
    }
}
