// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import org.bukkit.inventory.RecipeChoice$MaterialChoice;
import org.bukkit.Material;
import org.bukkit.inventory.RecipeChoice$ExactChoice;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.RecipeChoice;

public class fV
{
    final RecipeChoice ye;
    final ItemStack yf;
    
    public fV(final eL yf) {
        this.ye = (RecipeChoice)new RecipeChoice$ExactChoice((ItemStack)yf);
        this.yf = yf;
    }
    
    public fV(final Material material) {
        this.ye = (RecipeChoice)new RecipeChoice$MaterialChoice(material);
        this.yf = new ItemStack(material);
    }
    
    public fV(final Object o) {
        if (o instanceof Material) {
            this.ye = (RecipeChoice)new RecipeChoice$MaterialChoice((Material)o);
            this.yf = new ItemStack((Material)o);
        }
        else {
            this.ye = (RecipeChoice)new RecipeChoice$ExactChoice((ItemStack)o);
            this.yf = (ItemStack)o;
        }
    }
    
    public RecipeChoice iv() {
        return this.ye;
    }
    
    public ItemStack getItem() {
        return this.yf;
    }
}
