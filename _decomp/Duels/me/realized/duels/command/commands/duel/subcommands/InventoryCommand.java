// 
// Decompiled by Procyon v0.6.0
// 

package me.realized.duels.command.commands.duel.subcommands;

import me.realized.duels.gui.inventory.InventoryGui;
import org.bukkit.entity.Player;
import java.util.UUID;
import me.realized.duels.util.UUIDUtil;
import org.bukkit.command.CommandSender;
import me.realized.duels.DuelsPlugin;
import me.realized.duels.command.BaseCommand;

public class InventoryCommand extends BaseCommand
{
    public InventoryCommand(final DuelsPlugin plugin) {
        super(plugin, "_", "_ [uuid]", "Displays player's inventories after match.", 2, true, new String[0]);
    }
    
    @Override
    protected void execute(final CommandSender sender, final String label, final String[] args) {
        final UUID target = UUIDUtil.parseUUID(args[1]);
        if (target == null) {
            this.lang.sendMessage(sender, "ERROR.inventory-view.not-a-uuid", "input", args[1]);
            return;
        }
        final InventoryGui gui = this.inventoryManager.get(UUID.fromString(args[1]));
        if (gui == null) {
            this.lang.sendMessage(sender, "ERROR.inventory-view.not-found", "uuid", target);
            return;
        }
        gui.open((Player)sender);
    }
}
