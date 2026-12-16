// 
// Decompiled by Procyon v0.6.0
// 

package me.realized.duels.gui.settings.buttons;

import me.realized.duels.setting.Settings;
import org.bukkit.command.CommandSender;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import me.realized.duels.util.inventory.ItemBuilder;
import me.realized.duels.util.compat.Items;
import me.realized.duels.DuelsPlugin;
import me.realized.duels.gui.BaseButton;

public class RequestDetailsButton extends BaseButton
{
    public RequestDetailsButton(final DuelsPlugin plugin) {
        super(plugin, ItemBuilder.of(Items.SIGN).name(plugin.getLang().getMessage("GUI.settings.buttons.details.name")).build());
    }
    
    @Override
    public void update(final Player player) {
        final Settings settings = this.settingManager.getSafely(player);
        final Player target = Bukkit.getPlayer(settings.getTarget());
        if (target == null) {
            settings.reset();
            player.closeInventory();
            this.lang.sendMessage((CommandSender)player, "ERROR.player.no-longer-online", new Object[0]);
            return;
        }
        final String lore = this.lang.getMessage("GUI.settings.buttons.details.lore", "opponent", target.getName(), "kit", (settings.getKit() != null) ? settings.getKit().getName() : this.lang.getMessage("GENERAL.not-selected"), "own_inventory", settings.isOwnInventory() ? this.lang.getMessage("GENERAL.enabled") : this.lang.getMessage("GENERAL.disabled"), "arena", (settings.getArena() != null) ? settings.getArena().getName() : this.lang.getMessage("GENERAL.random"), "item_betting", settings.isItemBetting() ? this.lang.getMessage("GENERAL.enabled") : this.lang.getMessage("GENERAL.disabled"), "bet_amount", settings.getBet());
        this.setLore(lore.split("\n"));
    }
}
