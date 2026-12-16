// 
// Decompiled by Procyon v0.6.0
// 

package me.realized.duels.gui.settings.buttons;

import org.bukkit.command.CommandSender;
import me.realized.duels.setting.Settings;
import org.bukkit.entity.Player;
import me.realized.duels.util.inventory.ItemBuilder;
import org.bukkit.Material;
import me.realized.duels.DuelsPlugin;
import me.realized.duels.gui.BaseButton;

public class ItemBettingButton extends BaseButton
{
    public ItemBettingButton(final DuelsPlugin plugin) {
        super(plugin, ItemBuilder.of(Material.DIAMOND).name(plugin.getLang().getMessage("GUI.settings.buttons.item-betting.name")).build());
    }
    
    @Override
    public void update(final Player player) {
        if (this.config.isItemBettingUsePermission() && !player.hasPermission("duels.use.item-betting") && !player.hasPermission("duels.use.*")) {
            this.setLore(this.lang.getMessage("GUI.settings.buttons.item-betting.lore-no-permission").split("\n"));
            return;
        }
        final Settings settings = this.settingManager.getSafely(player);
        final String itemBetting = settings.isItemBetting() ? this.lang.getMessage("GENERAL.enabled") : this.lang.getMessage("GENERAL.disabled");
        final String lore = ((DuelsPlugin)this.plugin).getLang().getMessage("GUI.settings.buttons.item-betting.lore", "item_betting", itemBetting);
        this.setLore(lore.split("\n"));
    }
    
    @Override
    public void onClick(final Player player) {
        if (this.config.isItemBettingUsePermission() && !player.hasPermission("duels.use.item-betting") && !player.hasPermission("duels.use.*")) {
            this.lang.sendMessage((CommandSender)player, "ERROR.no-permission", "permission", "duels.use.item-betting");
            return;
        }
        final Settings settings = this.settingManager.getSafely(player);
        settings.setItemBetting(!settings.isItemBetting());
        settings.updateGui(player);
    }
}
