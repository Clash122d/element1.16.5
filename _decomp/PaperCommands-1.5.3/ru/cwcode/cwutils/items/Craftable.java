// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.cwutils.items;

import java.util.Iterator;
import org.bukkit.inventory.Recipe;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.inventory.ShapedRecipe;
import java.util.Collections;
import org.bukkit.NamespacedKey;
import java.util.Map;
import org.bukkit.inventory.ItemStack;

public interface Craftable
{
    ItemStack getResult();
    
    String[] getShape();
    
    Map<Character, String> getRecipe();
    
    NamespacedKey getCraftableKey();
    
    default Map<String, ItemStack> getCustomIngredients() {
        return Collections.emptyMap();
    }
    
    default void register() {
        final Map<Character, String> recipe = this.getRecipe();
        if (recipe.isEmpty()) {
            return;
        }
        final String[] shape = this.getShape();
        if (shape.length == 0) {
            return;
        }
        final NamespacedKey namespacedKey = this.getCraftableKey();
        if (namespacedKey == null) {
            return;
        }
        final ShapedRecipe shapedRecipe = new ShapedRecipe(namespacedKey, this.getResult());
        shapedRecipe.shape(shape);
        final Map<String, ItemStack> ingredients = this.getCustomIngredients();
        for (char character : recipe.keySet()) {
            final String ingredient = recipe.get(character);
            final ItemStack itemStack = ingredients.get(ingredient);
            if (itemStack != null) {
                shapedRecipe.setIngredient(character, itemStack.clone());
            }
            else {
                final Material material = Material.matchMaterial(ingredient);
                if (material == null || !material.isItem()) {
                    Bukkit.getConsoleSender().sendMessage("Can't register craft for custom item " + this.getClass().getSimpleName());
                    Bukkit.getConsoleSender().sendMessage("Ingredient " + ingredient + " is not custom item or material");
                    return;
                }
                shapedRecipe.setIngredient(character, material);
            }
        }
        Bukkit.addRecipe((Recipe)shapedRecipe);
    }
    
    default void unregister() {
        final NamespacedKey namespacedKey = this.getCraftableKey();
        if (namespacedKey == null) {
            return;
        }
        Bukkit.removeRecipe(namespacedKey);
    }
}
