// 
// Decompiled by Procyon v0.6.0
// 

package me.realized.duels.gui.inventory.buttons;

import me.realized.duels.util.inventory.ItemBuilder;
import me.realized.duels.util.compat.Items;
import org.bukkit.entity.Player;
import me.realized.duels.DuelsPlugin;
import me.realized.duels.gui.BaseButton;

public class HeadButton extends BaseButton
{
    public HeadButton(final DuelsPlugin plugin, final Player owner) {
        super(plugin, ItemBuilder.of(Items.HEAD.clone()).name(plugin.getLang().getMessage("GUI.inventory-view.buttons.head.name", "name", owner.getName())).build());
        this.setOwner(owner);
    }
}
