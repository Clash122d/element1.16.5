// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.config.paper.data.item.loot;

import ru.cwcode.cwutils.numbers.Rand;
import org.bukkit.inventory.ItemStack;
import org.bukkit.Material;

public class MaterialLootData extends AbstractLootData
{
    protected Material material;
    
    public MaterialLootData() {
    }
    
    public MaterialLootData(final Material material) {
        this.material = material;
    }
    
    public MaterialLootData(final String id, final Material material) {
        super(id);
        this.material = material;
    }
    
    public MaterialLootData(final Material material, final double chance) {
        this.material = material;
        this.chance = chance;
    }
    
    public MaterialLootData(final Material material, final double chance, final int min, final int max) {
        this.material = material;
        this.chance = chance;
        this.min = min;
        this.max = max;
    }
    
    public Material getMaterial() {
        return this.material;
    }
    
    public void setMaterial(final Material material) {
        this.material = material;
    }
    
    @Override
    public ItemStack getItem() {
        return new ItemStack(this.material, this.randomize ? Rand.ofInt(this.min, this.max) : this.min);
    }
}
