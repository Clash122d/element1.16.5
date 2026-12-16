// 
// Decompiled by Procyon v0.6.0
// 

package me.realized.duels.gui.options.buttons;

import me.realized.duels.util.gui.Button;
import org.bukkit.entity.Player;
import java.util.List;
import java.util.Collection;
import java.util.Collections;
import java.util.ArrayList;
import me.realized.duels.util.inventory.ItemBuilder;
import me.realized.duels.DuelsPlugin;
import me.realized.duels.kit.KitImpl;
import me.realized.duels.gui.options.OptionsGui;
import me.realized.duels.gui.BaseButton;

public class OptionButton extends BaseButton
{
    private final OptionsGui gui;
    private final KitImpl kit;
    private final OptionsGui.Option option;
    
    public OptionButton(final DuelsPlugin plugin, final OptionsGui gui, final KitImpl kit, final OptionsGui.Option option) {
        super(plugin, ItemBuilder.of(option.getDisplayed()).build());
        this.gui = gui;
        this.kit = kit;
        this.option = option;
        this.setDisplayName(plugin.getLang().getMessage("GUI.options.buttons.option.name", "name", option.name().toLowerCase()));
        this.update();
    }
    
    private void update() {
        final boolean state = this.option.get(this.kit);
        this.setGlow(state);
        final List<String> lore = new ArrayList<String>();
        final String[] description = this.option.getDescription();
        for (int length = description.length, i = 0; i < length; ++i) {
            final String line = description[i];
            lore.add("&f" + line.replace("%kit%", this.kit.getName()));
        }
        Collections.addAll(lore, this.lang.getMessage("GUI.options.buttons.option.lore", "state", state ? this.lang.getMessage("GENERAL.enabled") : this.lang.getMessage("GENERAL.disabled")).split("\n"));
        this.setLore(lore);
    }
    
    @Override
    public void onClick(final Player player) {
        this.option.set(this.kit);
        this.update();
        this.gui.update(player, this);
    }
}
