// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.comprador.data.player;

import lombok.Generated;
import ru.cwcode.cwutils.collections.CollectionUtils;
import ru.cwcode.tkach.comprador.data.CategoryLevel;
import ru.cwcode.tkach.comprador.data.Category;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import org.bukkit.Material;
import java.util.Map;

public class PlayerData
{
    Map<Material, SellItemData> sellItemDataMap;
    Map<Material, Integer> hotItemSoldAmountMap;
    Map<String, Integer> categoryLevels;
    int clickSellAmount;
    AtomicBoolean hasChanges;
    
    public PlayerData(final Map<Material, SellItemData> sellItemDataMap, final Map<Material, Integer> hotItemSoldAmountMap, final Map<String, Integer> categoryLevels, final int clickSellAmount) {
        this.sellItemDataMap = new HashMap<Material, SellItemData>();
        this.hotItemSoldAmountMap = new HashMap<Material, Integer>();
        this.categoryLevels = new HashMap<String, Integer>();
        this.clickSellAmount = 1;
        this.hasChanges = new AtomicBoolean(false);
        this.sellItemDataMap = sellItemDataMap;
        this.hotItemSoldAmountMap = hotItemSoldAmountMap;
        this.categoryLevels = categoryLevels;
        this.clickSellAmount = clickSellAmount;
    }
    
    public void markForUpdate() {
        this.hasChanges.set(true);
    }
    
    public CategoryLevel getCategoryLevel(final Category category) {
        return category.getLevels().get(this.getCategoryLevels().getOrDefault(category.getKey(), 1));
    }
    
    public SellItemData getSellItemData(final Material material) {
        return this.sellItemDataMap.computeIfAbsent(material, mat -> {
            this.markForUpdate();
            return new SellItemData();
        });
    }
    
    public void addSells(final Material type, final int amount) {
        final SellItemData sellItemData = this.sellItemDataMap.computeIfAbsent(type, material -> new SellItemData());
        sellItemData.addSold(amount);
        this.markForUpdate();
    }
    
    public void addHotSells(final Material material, final int amount) {
        CollectionUtils.add((Object)material, amount, (Map)this.hotItemSoldAmountMap);
        this.markForUpdate();
    }
    
    @Generated
    public Map<Material, SellItemData> getSellItemDataMap() {
        return this.sellItemDataMap;
    }
    
    @Generated
    public Map<Material, Integer> getHotItemSoldAmountMap() {
        return this.hotItemSoldAmountMap;
    }
    
    @Generated
    public Map<String, Integer> getCategoryLevels() {
        return this.categoryLevels;
    }
    
    @Generated
    public int getClickSellAmount() {
        return this.clickSellAmount;
    }
    
    @Generated
    public PlayerData() {
        this.sellItemDataMap = new HashMap<Material, SellItemData>();
        this.hotItemSoldAmountMap = new HashMap<Material, Integer>();
        this.categoryLevels = new HashMap<String, Integer>();
        this.clickSellAmount = 1;
        this.hasChanges = new AtomicBoolean(false);
    }
    
    @Generated
    public void setClickSellAmount(final int clickSellAmount) {
        this.clickSellAmount = clickSellAmount;
    }
    
    @Generated
    public AtomicBoolean getHasChanges() {
        return this.hasChanges;
    }
}
