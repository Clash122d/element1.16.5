// 
// Decompiled by Procyon v0.6.0
// 

package me.realized.duels.command.commands.duels.subcommands;

import java.util.Collection;
import java.util.List;
import org.bukkit.command.Command;
import me.realized.duels.kit.KitImpl;
import org.bukkit.entity.Player;
import me.realized.duels.util.StringUtil;
import org.bukkit.command.CommandSender;
import me.realized.duels.DuelsPlugin;
import me.realized.duels.command.BaseCommand;

public class LoadkitCommand extends BaseCommand
{
    public LoadkitCommand(final DuelsPlugin plugin) {
        super(plugin, "loadkit", "loadkit [name]", "Loads the selected kit to your inventory.", 2, true, new String[0]);
    }
    
    @Override
    protected void execute(final CommandSender sender, final String label, final String[] args) {
        final String name = StringUtil.join(args, " ", 1, args.length).replace("-", " ");
        final KitImpl kit = this.kitManager.get(name);
        if (kit == null) {
            this.lang.sendMessage(sender, "ERROR.kit.not-found", "name", name);
            return;
        }
        final Player player = (Player)sender;
        player.getInventory().clear();
        kit.equip(player);
        this.lang.sendMessage(sender, "COMMAND.duels.load-kit", "name", name);
    }
    
    @Override
    public List<String> onTabComplete(final CommandSender sender, final Command command, final String alias, final String[] args) {
        if (args.length == 2) {
            return this.handleTabCompletion(args[1], this.kitManager.getNames(false));
        }
        return null;
    }
}
