// 
// Decompiled by Procyon v0.6.0
// 

package me.realized.duels.gui.inventory;

import org.bukkit.inventory.ItemStack;
import me.realized.duels.gui.inventory.buttons.HealthButton;
import me.realized.duels.gui.inventory.buttons.HungerButton;
import me.realized.duels.gui.inventory.buttons.EffectsButton;
import me.realized.duels.gui.inventory.buttons.PotionCounterButton;
import org.bukkit.Material;
import me.realized.duels.util.gui.Button;
import me.realized.duels.gui.inventory.buttons.HeadButton;
import me.realized.duels.util.inventory.Slots;
import me.realized.duels.util.compat.Items;
import org.bukkit.entity.Player;
import me.realized.duels.DuelsPlugin;
import me.realized.duels.util.gui.SinglePageGui;

public class InventoryGui extends SinglePageGui<DuelsPlugin>
{
    public InventoryGui(final DuelsPlugin plugin, final Player player, final boolean dead) {
        super(plugin, plugin.getLang().getMessage("GUI.inventory-view.title", "name", player.getName()), 6);
        final ItemStack spacing = Items.GRAY_PANE.clone();
        int slot = 0;
        Slots.run(0, 9, slot -> this.inventory.setItem((int)slot, spacing));
        this.set(4, new HeadButton(plugin, player));
        int potions = 0;
        slot = 9;
        for (final ItemStack item : player.getInventory().getContents()) {
            if (item != null && item.getType() != Material.AIR) {
                if (Items.isHealSplash(item)) {
                    ++potions;
                }
                this.inventory.setItem(slot, item.clone());
            }
            ++slot;
        }
        slot = 48;
        for (final ItemStack item : player.getInventory().getArmorContents()) {
            if (item != null && item.getType() != Material.AIR) {
                this.inventory.setItem(slot, item.clone());
            }
            --slot;
        }
        this.inventory.setItem(49, spacing);
        this.set(50, new PotionCounterButton(plugin, potions));
        this.set(51, new EffectsButton(plugin, player));
        this.set(52, new HungerButton(plugin, player));
        this.set(53, new HealthButton(plugin, player, dead));
    }
}
