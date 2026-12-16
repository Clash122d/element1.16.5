// 
// Decompiled by Procyon v0.6.0
// 

package me.realized.duels.command.commands.duels.subcommands;

import java.util.Collection;
import java.util.List;
import org.bukkit.command.Command;
import me.realized.duels.kit.KitImpl;
import org.bukkit.inventory.ItemStack;
import me.realized.duels.util.StringUtil;
import org.bukkit.Material;
import me.realized.duels.util.inventory.InventoryUtil;
import org.bukkit.entity.Player;
import org.bukkit.command.CommandSender;
import me.realized.duels.DuelsPlugin;
import me.realized.duels.command.BaseCommand;

public class SetitemCommand extends BaseCommand
{
    public SetitemCommand(final DuelsPlugin plugin) {
        super(plugin, "setitem", "setitem [name]", "Sets the displayed item for selected kit.", 2, true, new String[0]);
    }
    
    @Override
    protected void execute(final CommandSender sender, final String label, final String[] args) {
        final Player player = (Player)sender;
        final ItemStack held = InventoryUtil.getItemInHand(player);
        if (held == null || held.getType() == Material.AIR) {
            this.lang.sendMessage(sender, "ERROR.kit.empty-hand", new Object[0]);
            return;
        }
        final String name = StringUtil.join(args, " ", 1, args.length).replace("-", " ");
        final KitImpl kit = this.kitManager.get(name);
        if (kit == null) {
            this.lang.sendMessage(sender, "ERROR.kit.not-found", "name", name);
            return;
        }
        kit.setDisplayed(held.clone());
        this.kitManager.getGui().calculatePages();
        this.lang.sendMessage(sender, "COMMAND.duels.set-item", "name", name);
    }
    
    @Override
    public List<String> onTabComplete(final CommandSender sender, final Command command, final String alias, final String[] args) {
        if (args.length == 2) {
            return this.handleTabCompletion(args[1], this.kitManager.getNames(false));
        }
        return null;
    }
}
