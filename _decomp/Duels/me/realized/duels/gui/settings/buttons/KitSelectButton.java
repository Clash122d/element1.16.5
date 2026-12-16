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

public class KitSelectButton extends BaseButton
{
    public KitSelectButton(final DuelsPlugin plugin) {
        super(plugin, ItemBuilder.of(Material.DIAMOND_SWORD).name(plugin.getLang().getMessage("GUI.settings.buttons.kit-selector.name")).build());
    }
    
    @Override
    public void update(final Player player) {
        if (this.config.isKitSelectingUsePermission() && !player.hasPermission("duels.use.kit-select") && !player.hasPermission("duels.use.*")) {
            this.setLore(this.lang.getMessage("GUI.settings.buttons.kit-selector.lore-no-permission").split("\n"));
            return;
        }
        final Settings settings = this.settingManager.getSafely(player);
        final String kit = (settings.getKit() != null) ? settings.getKit().getName() : this.lang.getMessage("GENERAL.not-selected");
        final String lore = this.lang.getMessage("GUI.settings.buttons.kit-selector.lore", "kit", kit);
        this.setLore(lore.split("\n"));
    }
    
    @Override
    public void onClick(final Player player) {
        if (this.config.isKitSelectingUsePermission() && !player.hasPermission("duels.use.kit-select") && !player.hasPermission("duels.use.*")) {
            this.lang.sendMessage((CommandSender)player, "ERROR.no-permission", "permission", "duels.use.kit-select");
            return;
        }
        this.kitManager.getGui().open(player);
    }
}
