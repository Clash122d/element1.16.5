// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.elementutilities.data;

import org.bukkit.Material;
import lombok.Generated;
import ru.cwcode.tkach.config.annotation.Fancy;
import org.bukkit.inventory.ItemStack;

public class AnvilRecipe
{
    @Fancy
    ItemStack firstItem;
    @Fancy
    ItemStack secondItem;
    @Fancy
    ItemStack resultItem;
    int levels;
    
    @Generated
    public ItemStack getFirstItem() {
        return this.firstItem;
    }
    
    @Generated
    public ItemStack getSecondItem() {
        return this.secondItem;
    }
    
    @Generated
    public ItemStack getResultItem() {
        return this.resultItem;
    }
    
    @Generated
    public int getLevels() {
        return this.levels;
    }
    
    @Generated
    public AnvilRecipe() {
        this.firstItem = new ItemStack(Material.BARRIER);
        this.secondItem = new ItemStack(Material.BARRIER);
        this.resultItem = new ItemStack(Material.BARRIER, 2);
        this.levels = 10;
    }
    
    @Generated
    public AnvilRecipe(final ItemStack firstItem, final ItemStack secondItem, final ItemStack resultItem, final int levels) {
        this.firstItem = new ItemStack(Material.BARRIER);
        this.secondItem = new ItemStack(Material.BARRIER);
        this.resultItem = new ItemStack(Material.BARRIER, 2);
        this.levels = 10;
        this.firstItem = firstItem;
        this.secondItem = secondItem;
        this.resultItem = resultItem;
        this.levels = levels;
    }
}
