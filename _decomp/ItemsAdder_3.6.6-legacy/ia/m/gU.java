// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import org.bukkit.inventory.RecipeChoice$ExactChoice;
import org.bukkit.inventory.RecipeChoice$MaterialChoice;
import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.RecipeChoice;

public class gu
{
    final RecipeChoice yY;
    ItemStack item;
    String yZ;
    
    public gu(final Object o) {
        if (o instanceof Material) {
            this.yY = (RecipeChoice)new RecipeChoice$MaterialChoice((Material)o);
            this.item = new ItemStack((Material)o);
        }
        else if (o instanceof eL) {
            this.yY = (RecipeChoice)new RecipeChoice$ExactChoice((ItemStack)o);
            this.yZ = ((eL)o).uz;
            this.item = (ItemStack)o;
        }
        else {
            this.yY = (RecipeChoice)new RecipeChoice$ExactChoice((ItemStack)o);
            this.item = (ItemStack)o;
        }
    }
    
    public RecipeChoice iv() {
        return this.yY;
    }
    
    public ItemStack getItem() {
        return this.item;
    }
    
    public boolean br(final String s) {
        return s.equals(this.yZ);
    }
    
    public boolean iP() {
        return this.yZ != null;
    }
}
