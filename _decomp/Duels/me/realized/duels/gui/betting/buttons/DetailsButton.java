// 
// Decompiled by Procyon v0.6.0
// 

package me.realized.duels.gui.betting.buttons;

import org.bukkit.entity.Player;
import me.realized.duels.util.inventory.ItemBuilder;
import me.realized.duels.util.compat.Items;
import me.realized.duels.DuelsPlugin;
import me.realized.duels.setting.Settings;
import me.realized.duels.gui.BaseButton;

public class DetailsButton extends BaseButton
{
    private final Settings settings;
    
    public DetailsButton(final DuelsPlugin plugin, final Settings settings) {
        super(plugin, ItemBuilder.of(Items.SIGN).name(plugin.getLang().getMessage("GUI.item-betting.buttons.details.name")).build());
        this.settings = settings;
    }
    
    @Override
    public void update(final Player player) {
        final String lore = this.lang.getMessage("GUI.item-betting.buttons.details.lore", "kit", (this.settings.getKit() != null) ? this.settings.getKit().getName() : this.lang.getMessage("GENERAL.not-selected"), "arena", (this.settings.getArena() != null) ? this.settings.getArena().getName() : this.lang.getMessage("GENERAL.random"), "bet_amount", this.settings.getBet());
        this.setLore(lore.split("\n"));
    }
}
