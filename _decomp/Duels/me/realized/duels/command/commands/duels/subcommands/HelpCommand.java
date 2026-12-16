// 
// Decompiled by Procyon v0.6.0
// 

package me.realized.duels.command.commands.duels.subcommands;

import java.util.stream.Collector;
import java.util.stream.Collectors;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import ru.elementcraft.commons.__libraries__.com.google.common.collect.Lists;
import me.realized.duels.DuelsPlugin;
import java.util.List;
import me.realized.duels.command.BaseCommand;

public class HelpCommand extends BaseCommand
{
    private final List<String> categories;
    
    public HelpCommand(final DuelsPlugin plugin) {
        super(plugin, "help", null, null, 1, false, new String[] { "h" });
        this.categories = Lists.newArrayList((Object[])new String[] { "arena", "kit", "queue", "sign", "user", "extra" });
    }
    
    @Override
    protected void execute(final CommandSender sender, final String label, final String[] args) {
        if (args.length == this.getLength() || !this.categories.contains(args[1].toLowerCase())) {
            this.lang.sendMessage(sender, "COMMAND.duels.usage", "command", label);
            return;
        }
        this.lang.sendMessage(sender, "COMMAND.duels.help." + args[1].toLowerCase(), "command", label);
    }
    
    @Override
    public List<String> onTabComplete(final CommandSender sender, final Command command, final String alias, final String[] args) {
        if (args.length == 2) {
            return this.categories.stream().filter(category -> category.toLowerCase().startsWith(args[1].toLowerCase())).collect((Collector<? super Object, ?, List<String>>)Collectors.toList());
        }
        return null;
    }
}
