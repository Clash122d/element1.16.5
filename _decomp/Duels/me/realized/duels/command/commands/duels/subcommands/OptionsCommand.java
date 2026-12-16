// 
// Decompiled by Procyon v0.6.0
// 

package me.realized.duels.command.commands.duels.subcommands;

import java.util.Collection;
import java.util.List;
import org.bukkit.command.Command;
import me.realized.duels.kit.KitImpl;
import me.realized.duels.gui.options.OptionsGui;
import org.bukkit.entity.Player;
import me.realized.duels.util.StringUtil;
import org.bukkit.command.CommandSender;
import me.realized.duels.DuelsPlugin;
import me.realized.duels.command.BaseCommand;

public class OptionsCommand extends BaseCommand
{
    public OptionsCommand(final DuelsPlugin plugin) {
        super(plugin, "options", "options [kit]", "Opens the options gui for kit.", 2, true, new String[] { "useoption" });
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
        this.plugin.getGuiListener().addGui(player, new OptionsGui(this.plugin, player, kit), true).open(player);
    }
    
    @Override
    public List<String> onTabComplete(final CommandSender sender, final Command command, final String alias, final String[] args) {
        if (args.length == 2) {
            return this.handleTabCompletion(args[1], this.kitManager.getNames(false));
        }
        return null;
    }
}
