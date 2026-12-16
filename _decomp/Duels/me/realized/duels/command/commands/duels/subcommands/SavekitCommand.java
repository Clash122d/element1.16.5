// 
// Decompiled by Procyon v0.6.0
// 

package me.realized.duels.command.commands.duels.subcommands;

import org.bukkit.entity.Player;
import me.realized.duels.util.StringUtil;
import java.util.Arrays;
import org.bukkit.command.CommandSender;
import me.realized.duels.DuelsPlugin;
import me.realized.duels.command.BaseCommand;

public class SavekitCommand extends BaseCommand
{
    public SavekitCommand(final DuelsPlugin plugin) {
        super(plugin, "savekit", "savekit [name]", "Saves a kit with given name.", 2, true, new String[0]);
    }
    
    @Override
    protected void execute(final CommandSender sender, final String label, final String[] args) {
        final String[] argsNoOptions = Arrays.stream(args).filter(s -> !s.startsWith("-")).toArray(String[]::new);
        final String name = StringUtil.join(argsNoOptions, " ", 1, argsNoOptions.length);
        if (!StringUtil.isAlphanumeric(name)) {
            this.lang.sendMessage(sender, "ERROR.command.name-not-alphanumeric", "name", name);
            return;
        }
        if (this.kitManager.create((Player)sender, name, Arrays.asList(args).contains("-o")) == null) {
            this.lang.sendMessage(sender, "ERROR.kit.already-exists", "name", name);
            return;
        }
        this.lang.sendMessage(sender, "COMMAND.duels.save-kit", "name", name);
    }
}
