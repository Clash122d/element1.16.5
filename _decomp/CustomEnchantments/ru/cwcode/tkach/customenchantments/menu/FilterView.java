// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.customenchantments.menu;

import ru.cwcode.tkach.customenchantments.data.LeveledEnchantment;
import java.util.Optional;
import java.util.List;
import java.util.function.Function;
import org.bukkit.event.inventory.InventoryCloseEvent;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.persistence.PersistentDataType;
import ru.cwcode.tkach.customenchantments.Tags;
import java.util.ArrayList;
import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.entity.Player;
import ru.cwcode.tkach.customenchantments.service.CustomEnchantmentService;
import ru.cwcode.tkach.customenchantments.config.FilterMenuConfig;
import ru.cwcode.tkach.refreshmenu.inventory.view.PagedView;

public class FilterView extends PagedView<FilterItem>
{
    private static FilterMenuConfig filterMenuConfig;
    private static CustomEnchantmentService customEnchantmentService;
    
    public FilterView() {
        this.shape = FilterView.filterMenuConfig.getShape();
    }
    
    public void open(final Player player) {
        this.player = player;
        this.updateCurrentItems();
        super.open(player);
    }
    
    public void onOwnInventoryClick(final InventoryClickEvent event) {
        super.onOwnInventoryClick(event);
        final ItemStack currentItem = event.getCurrentItem();
        if (currentItem == null || currentItem.getType().isEmpty()) {
            return;
        }
        if (this.addFilterItem(currentItem.getType())) {
            this.updateCurrentItems();
        }
    }
    
    public void onInventoryClick(final InventoryClickEvent event) {
        super.onInventoryClick(event);
        final ItemStack currentItem = event.getCurrentItem();
        if (currentItem == null || currentItem.getType().isEmpty()) {
            return;
        }
        if (this.removeFilterItems(currentItem.getType())) {
            this.updateCurrentItems();
        }
    }
    
    public boolean addFilterItem(final Material material) {
        final ItemStack itemInMainHand = this.player.getInventory().getItemInMainHand();
        final ItemMeta itemMeta = itemInMainHand.getItemMeta();
        final ArrayList<Material> filterItems = (ArrayList<Material>)itemMeta.getPersistentDataContainer().getOrDefault(Tags.FILTER_ITEMS, (PersistentDataType)Tags.FILTER_ITEMS_TYPE, (Object)new ArrayList());
        if (filterItems.contains(material)) {
            return false;
        }
        filterItems.add(material);
        itemMeta.getPersistentDataContainer().set(Tags.FILTER_ITEMS, (PersistentDataType)Tags.FILTER_ITEMS_TYPE, (Object)filterItems);
        itemInMainHand.setItemMeta(itemMeta);
        return true;
    }
    
    public boolean removeFilterItems(final Material material) {
        final ItemStack itemInMainHand = this.player.getInventory().getItemInMainHand();
        final ItemMeta itemMeta = itemInMainHand.getItemMeta();
        final ArrayList<Material> filterItems = (ArrayList<Material>)itemMeta.getPersistentDataContainer().getOrDefault(Tags.FILTER_ITEMS, (PersistentDataType)Tags.FILTER_ITEMS_TYPE, (Object)new ArrayList());
        if (!filterItems.removeIf(x -> x == material)) {
            return false;
        }
        itemMeta.getPersistentDataContainer().set(Tags.FILTER_ITEMS, (PersistentDataType)Tags.FILTER_ITEMS_TYPE, (Object)filterItems);
        itemInMainHand.setItemMeta(itemMeta);
        return true;
    }
    
    public void updateCurrentItems() {
        final ItemStack itemInMainHand = this.player.getInventory().getItemInMainHand();
        final ItemMeta itemMeta = itemInMainHand.getItemMeta();
        final Optional<LeveledEnchantment> dropFilter = FilterView.customEnchantmentService.getCustomEnchantment(itemInMainHand, "drop_filter");
        if (dropFilter.isEmpty()) {
            this.player.closeInventory(InventoryCloseEvent.Reason.PLUGIN);
            return;
        }
        final ArrayList<Material> filterItems = (ArrayList<Material>)itemMeta.getPersistentDataContainer().getOrDefault(Tags.FILTER_ITEMS, (PersistentDataType)Tags.FILTER_ITEMS_TYPE, (Object)new ArrayList());
        this.setDynamic((List)filterItems.stream().map((Function<? super Object, ?>)FilterItem::new).toList());
        this.updateDynamicContent(this.player);
    }
}
