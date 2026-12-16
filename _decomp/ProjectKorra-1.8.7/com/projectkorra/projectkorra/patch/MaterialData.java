// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.patch;

import java.util.Objects;
import org.bukkit.block.Block;
import org.bukkit.Material;

public class MaterialData
{
    private final Material material;
    
    public MaterialData(final Block block) {
        this(block.getType());
    }
    
    public MaterialData(final Material material) {
        this.material = material;
    }
    
    public Material getMaterial() {
        return this.material;
    }
    
    public void updateBlock(final Block block) {
        block.setType(this.material);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final MaterialData that = (MaterialData)o;
        return this.material == that.material;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.material);
    }
    
    @Override
    public String toString() {
        return "MaterialData{material=" + String.valueOf(this.material);
    }
}
