// 
// Decompiled by Procyon v0.6.0
// 

package me.realized.duels.gui.settings;

import java.util.List;
import org.bukkit.inventory.ItemStack;
import me.realized.duels.config.Config;
import me.realized.duels.gui.settings.buttons.CancelButton;
import me.realized.duels.gui.settings.buttons.RequestSendButton;
import me.realized.duels.gui.settings.buttons.ItemBettingButton;
import me.realized.duels.gui.settings.buttons.ArenaSelectButton;
import me.realized.duels.gui.settings.buttons.OwnInventoryButton;
import me.realized.duels.gui.settings.buttons.KitSelectButton;
import me.realized.duels.gui.BaseButton;
import java.util.ArrayList;
import me.realized.duels.util.gui.Button;
import me.realized.duels.gui.settings.buttons.RequestDetailsButton;
import me.realized.duels.util.inventory.Slots;
import me.realized.duels.util.compat.Items;
import me.realized.duels.DuelsPlugin;
import me.realized.duels.util.gui.SinglePageGui;

public class SettingsGui extends SinglePageGui<DuelsPlugin>
{
    private static final int[][] PATTERNS;
    
    public SettingsGui(final DuelsPlugin plugin) {
        super(plugin, plugin.getLang().getMessage("GUI.settings.title"), 3);
        final Config config = plugin.getConfiguration();
        final ItemStack spacing = Items.from(config.getSettingsFillerType(), config.getSettingsFillerData());
        Slots.run(2, 7, slot -> this.inventory.setItem((int)slot, spacing));
        Slots.run(11, 16, slot -> this.inventory.setItem((int)slot, spacing));
        Slots.run(20, 25, slot -> this.inventory.setItem((int)slot, spacing));
        this.set(4, new RequestDetailsButton(plugin));
        final List<BaseButton> buttons = new ArrayList<BaseButton>();
        if (config.isKitSelectingEnabled()) {
            buttons.add(new KitSelectButton(plugin));
        }
        if (config.isOwnInventoryEnabled()) {
            buttons.add(new OwnInventoryButton(plugin));
        }
        if (config.isArenaSelectingEnabled()) {
            buttons.add(new ArenaSelectButton(plugin));
        }
        if (config.isItemBettingEnabled()) {
            buttons.add(new ItemBettingButton(plugin));
        }
        if (!buttons.isEmpty()) {
            final int[] pattern = SettingsGui.PATTERNS[buttons.size() - 1];
            for (int i = 0; i < buttons.size(); ++i) {
                this.set(pattern[i], buttons.get(i));
            }
        }
        this.set(0, 2, 3, new RequestSendButton(plugin));
        this.set(7, 9, 3, new CancelButton(plugin));
    }
    
    static {
        PATTERNS = new int[][] { { 13 }, { 12, 14 }, { 12, 13, 14 }, { 12, 13, 14, 22 } };
    }
}
