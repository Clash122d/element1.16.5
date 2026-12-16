// 
// Decompiled by Procyon v0.6.0
// 

package me.realized.duels.command.commands.duels.subcommands;

import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.List;
import org.bukkit.command.Command;
import me.realized.duels.config.Config;
import org.bukkit.entity.Player;
import org.bukkit.command.CommandSender;
import me.realized.duels.DuelsPlugin;
import me.realized.duels.command.BaseCommand;

public class PlaysoundCommand extends BaseCommand
{
    public PlaysoundCommand(final DuelsPlugin plugin) {
        super(plugin, "playsound", "playsound [name]", "Plays the selected sound if defined.", 2, true, new String[0]);
    }
    
    @Override
    protected void execute(final CommandSender sender, final String label, final String[] args) {
        final Config.MessageSound sound = this.config.getSound(args[1]);
        if (sound == null) {
            this.lang.sendMessage(sender, "ERROR.sound.not-found", "name", args[1]);
            return;
        }
        final Player player = (Player)sender;
        player.playSound(player.getLocation(), sound.getType(), sound.getVolume(), sound.getPitch());
    }
    
    @Override
    public List<String> onTabComplete(final CommandSender sender, final Command command, final String alias, final String[] args) {
        if (args.length == 2) {
            return this.config.getSounds().stream().filter(name -> name.toLowerCase().startsWith(args[1].toLowerCase())).collect((Collector<? super Object, ?, List<String>>)Collectors.toList());
        }
        return null;
    }
}
