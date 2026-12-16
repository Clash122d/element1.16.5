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

public class OwnInventoryButton extends BaseButton
{
    public OwnInventoryButton(final DuelsPlugin plugin) {
        super(plugin, ItemBuilder.of(Material.CHEST).name(plugin.getLang().getMessage("GUI.settings.buttons.use-own-inventory.name")).build());
    }
    
    @Override
    public void update(final Player player) {
        if (this.config.isOwnInventoryUsePermission() && !player.hasPermission("duels.use.own-inventory") && !player.hasPermission("duels.use.*")) {
            this.setLore(this.lang.getMessage("GUI.settings.buttons.use-own-inventory.lore-no-permission").split("\n"));
            return;
        }
        final Settings settings = this.settingManager.getSafely(player);
        final String ownInventory = settings.isOwnInventory() ? this.lang.getMessage("GENERAL.enabled") : this.lang.getMessage("GENERAL.disabled");
        final String lore = ((DuelsPlugin)this.plugin).getLang().getMessage("GUI.settings.buttons.use-own-inventory.lore", "own_inventory", ownInventory);
        this.setLore(lore.split("\n"));
    }
    
    @Override
    public void onClick(final Player player) {
        if (this.config.isOwnInventoryUsePermission() && !player.hasPermission("duels.use.own-inventory") && !player.hasPermission("duels.use.*")) {
            this.lang.sendMessage((CommandSender)player, "ERROR.no-permission", "permission", "duels.use.own-inventory");
            return;
        }
        if (!this.config.isKitSelectingEnabled()) {
            this.lang.sendMessage((CommandSender)player, "ERROR.duel.mode-fixed", new Object[0]);
            return;
        }
        final Settings settings = this.settingManager.getSafely(player);
        settings.setOwnInventory(!settings.isOwnInventory());
        settings.updateGui(player);
    }
}
