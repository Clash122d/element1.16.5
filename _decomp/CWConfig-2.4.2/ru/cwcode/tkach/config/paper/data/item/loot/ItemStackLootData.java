// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.config.paper.data.item.loot;

import ru.cwcode.cwutils.numbers.Rand;
import ru.cwcode.tkach.config.annotation.Fancy;
import org.bukkit.inventory.ItemStack;

public class ItemStackLootData extends AbstractLootData
{
    @Fancy
    protected ItemStack item;
    
    public ItemStackLootData() {
    }
    
    public ItemStackLootData(final ItemStack item) {
        this.item = item;
    }
    
    public ItemStackLootData(final String id, final ItemStack item) {
        super(id);
        this.item = item;
    }
    
    public ItemStackLootData(final ItemStack item, final double chance) {
        this.item = item;
        this.chance = chance;
    }
    
    public ItemStackLootData(final ItemStack item, final double chance, final int min, final int max) {
        this.item = item;
        this.chance = chance;
        this.min = min;
        this.max = max;
    }
    
    public void setItem(final ItemStack item) {
        this.item = item;
    }
    
    @Override
    public ItemStack getItem() {
        return this.item.clone().asQuantity(this.randomize ? Rand.ofInt(this.min, this.max) : this.min);
    }
}
