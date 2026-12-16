// 
// Decompiled by Procyon v0.6.0
// 

package me.realized.duels.gui.betting.buttons;

import me.realized.duels.util.gui.Button;
import me.realized.duels.util.inventory.ItemBuilder;
import me.realized.duels.util.compat.Items;
import org.bukkit.entity.Player;
import me.realized.duels.DuelsPlugin;
import java.util.UUID;
import me.realized.duels.gui.betting.BettingGui;
import me.realized.duels.gui.BaseButton;

public class StateButton extends BaseButton
{
    private final BettingGui gui;
    private final UUID owner;
    
    public StateButton(final DuelsPlugin plugin, final BettingGui gui, final Player owner) {
        super(plugin, ItemBuilder.of(Items.OFF.clone()).name(plugin.getLang().getMessage("GUI.item-betting.buttons.state.name-not-ready")).build());
        this.gui = gui;
        this.owner = owner.getUniqueId();
    }
    
    @Override
    public void onClick(final Player player) {
        if (!this.gui.isReady(player) && player.getUniqueId().equals(this.owner)) {
            this.setDisplayed(Items.ON.clone());
            this.setDisplayName(this.lang.getMessage("GUI.item-betting.buttons.state.name-ready"));
            this.gui.update(player, this);
            this.gui.setReady(player);
        }
    }
}
