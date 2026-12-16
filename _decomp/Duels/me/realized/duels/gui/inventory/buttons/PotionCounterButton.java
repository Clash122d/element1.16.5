// 
// Decompiled by Procyon v0.6.0
// 

package me.realized.duels.gui.inventory.buttons;

import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.inventory.ItemFlag;
import me.realized.duels.util.compat.CompatUtil;
import me.realized.duels.util.inventory.ItemBuilder;
import me.realized.duels.util.compat.Items;
import me.realized.duels.DuelsPlugin;
import me.realized.duels.gui.BaseButton;

public class PotionCounterButton extends BaseButton
{
    public PotionCounterButton(final DuelsPlugin plugin, final int count) {
        super(plugin, ItemBuilder.of(Items.HEAL_SPLASH_POTION.clone()).name(plugin.getLang().getMessage("GUI.inventory-view.buttons.potion-counter.name", "potions", count)).build());
        this.editMeta(meta -> {
            if (CompatUtil.hasItemFlag()) {
                meta.addItemFlags(new ItemFlag[] { ItemFlag.HIDE_POTION_EFFECTS });
            }
        });
    }
}
