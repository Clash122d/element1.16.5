// 
// Decompiled by Procyon v0.6.0
// 

package me.realized.duels.gui.inventory.buttons;

import me.realized.duels.util.inventory.ItemBuilder;
import org.bukkit.Material;
import me.realized.duels.util.compat.Items;
import org.bukkit.entity.Player;
import me.realized.duels.DuelsPlugin;
import me.realized.duels.gui.BaseButton;

public class HealthButton extends BaseButton
{
    public HealthButton(final DuelsPlugin plugin, final Player player, final boolean dead) {
        super(plugin, ItemBuilder.of(dead ? Items.SKELETON_HEAD : Material.GOLDEN_APPLE).name(plugin.getLang().getMessage("GUI.inventory-view.buttons.health.name", "health", dead ? 0.0 : (Math.ceil(player.getHealth()) * 0.5))).build());
    }
}
