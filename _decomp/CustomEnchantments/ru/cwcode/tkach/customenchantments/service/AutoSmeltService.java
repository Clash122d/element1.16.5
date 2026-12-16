// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.customenchantments.service;

import org.bukkit.inventory.ItemStack;
import java.util.Iterator;
import org.bukkit.inventory.Recipe;
import org.bukkit.Bukkit;
import java.util.LinkedList;
import ru.cwcode.tkach.customenchantments.config.Properties;
import org.bukkit.inventory.FurnaceRecipe;
import java.util.List;
import ru.cwcode.tkach.minedi.annotation.Service;

@Service
public class AutoSmeltService
{
    List<FurnaceRecipe> furnaceRecipes;
    private Properties properties;
    
    public AutoSmeltService() {
        this.furnaceRecipes = new LinkedList<FurnaceRecipe>();
        final Iterator<Recipe> recipeIterator = Bukkit.recipeIterator();
        while (recipeIterator.hasNext()) {
            final Recipe recipe = recipeIterator.next();
            if (recipe instanceof final FurnaceRecipe furnaceRecipe) {
                this.furnaceRecipes.add(furnaceRecipe);
            }
        }
    }
    
    public ItemStack smelt(final ItemStack itemStack) {
        if (itemStack == null) {
            return null;
        }
        if (this.properties.getAutoSmeltIgnore().contains(itemStack.getType())) {
            return itemStack;
        }
        for (final FurnaceRecipe furnaceRecipe : this.furnaceRecipes) {
            if (furnaceRecipe.getInputChoice().test(itemStack)) {
                return furnaceRecipe.getResult().asQuantity(itemStack.getAmount());
            }
        }
        return itemStack;
    }
}
