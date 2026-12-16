// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.refreshmenu.inventory.ingredient;

import ru.cwcode.tkach.locale.Placeholders;
import org.bukkit.inventory.ItemStack;

public class ItemIngredient implements Ingredient
{
    ItemStack item;
    
    public ItemIngredient(final ItemStack item) {
        this.item = item;
    }
    
    public ItemIngredient() {
    }
    
    @Override
    public ItemStack getItem(final Placeholders placeholders) {
        return this.item;
    }
}
