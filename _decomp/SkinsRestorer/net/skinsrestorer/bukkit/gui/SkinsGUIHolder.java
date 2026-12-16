// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.bukkit.gui;

import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.inventory.ItemStack;
import org.bukkit.entity.HumanEntity;
import net.skinsrestorer.shadow.xseries.XMaterial;
import org.bukkit.entity.Player;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.inventory.Inventory;
import net.skinsrestorer.bukkit.wrapper.WrapperBukkit;
import net.skinsrestorer.shared.listeners.event.ClickEventInfo;
import java.util.function.Consumer;
import org.bukkit.inventory.InventoryHolder;

public class SkinsGUIHolder implements InventoryHolder
{
    final int page;
    final Consumer<ClickEventInfo> callback;
    final WrapperBukkit wrapper;
    Inventory inventory;
    
    public void onClick(final InventoryClickEvent event) {
        final HumanEntity whoClicked = event.getWhoClicked();
        if (!(whoClicked instanceof Player)) {
            return;
        }
        final Player player = (Player)whoClicked;
        final ItemStack currentItem = event.getCurrentItem();
        if (currentItem == null || !currentItem.hasItemMeta()) {
            return;
        }
        final ItemMeta itemMeta = currentItem.getItemMeta();
        if (itemMeta == null) {
            return;
        }
        this.callback.accept(new ClickEventInfo(this.getMaterialType(XMaterial.matchXMaterial(currentItem)), itemMeta.getDisplayName(), this.wrapper.player(player), this.page));
    }
    
    ClickEventInfo.MaterialType getMaterialType(final XMaterial material) {
        return switch (material) {
            case PLAYER_HEAD -> ClickEventInfo.MaterialType.HEAD;
            case RED_STAINED_GLASS_PANE -> ClickEventInfo.MaterialType.RED_PANE;
            case GREEN_STAINED_GLASS_PANE -> ClickEventInfo.MaterialType.GREEN_PANE;
            case YELLOW_STAINED_GLASS_PANE -> ClickEventInfo.MaterialType.YELLOW_PANE;
            default -> ClickEventInfo.MaterialType.UNKNOWN;
        };
    }
    
    public SkinsGUIHolder(final int page, final Consumer<ClickEventInfo> callback, final WrapperBukkit wrapper) {
        this.page = page;
        this.callback = callback;
        this.wrapper = wrapper;
    }
    
    public Inventory getInventory() {
        return this.inventory;
    }
    
    public void setInventory(final Inventory inventory) {
        this.inventory = inventory;
    }
}
