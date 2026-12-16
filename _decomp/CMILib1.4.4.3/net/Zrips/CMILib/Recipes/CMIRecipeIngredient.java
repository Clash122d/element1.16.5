// 
// Decompiled by Procyon v0.6.0
// 

package net.Zrips.CMILib.Recipes;

import org.bukkit.inventory.RecipeChoice;
import org.bukkit.inventory.ItemStack;

public class CMIRecipeIngredient
{
    private CMIRecipeChoice choice;
    private ItemStack item;
    
    public CMIRecipeIngredient(final ItemStack item, final CMIRecipeChoice choice) {
        this.choice = CMIRecipeChoice.byMaterial;
        this.item = null;
        this.item = item;
        this.choice = choice;
    }
    
    public CMIRecipeIngredient(final ItemStack item) {
        this.choice = CMIRecipeChoice.byMaterial;
        this.item = null;
        this.item = item;
    }
    
    public CMIRecipeChoice getChoice() {
        return this.choice;
    }
    
    public CMIRecipeIngredient setChoice(final CMIRecipeChoice choice) {
        this.choice = choice;
        return this;
    }
    
    public ItemStack getItem() {
        return this.item;
    }
    
    public CMIRecipeIngredient setItem(final ItemStack item) {
        this.item = item;
        return this;
    }
    
    public Object generateChoice() {
        if (this.choice.equals(CMIRecipeChoice.byMaterial)) {
            return new RecipeChoice.MaterialChoice(this.item.getType());
        }
        return new RecipeChoice.ExactChoice(this.item);
    }
}
