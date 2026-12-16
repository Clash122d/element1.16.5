// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.refreshmenu.inventory.view.drawer;

import ru.cwcode.tkach.refreshmenu.inventory.ingredient.CachedIngredient;
import java.util.Collection;
import ru.cwcode.tkach.refreshmenu.MenuContext;
import java.util.Collections;
import java.util.WeakHashMap;
import org.bukkit.inventory.ItemStack;
import ru.cwcode.tkach.refreshmenu.inventory.ingredient.Ingredient;
import java.util.Map;

public abstract class AbstractDrawer
{
    Map<Ingredient, ItemStack> ingredientCache;
    
    public AbstractDrawer() {
        this.ingredientCache = Collections.synchronizedMap(new WeakHashMap<Ingredient, ItemStack>());
    }
    
    public abstract void draw(final MenuContext p0);
    
    public abstract void drawChars(final MenuContext p0, final Collection<Character> p1);
    
    public abstract void updateRequired(final MenuContext p0);
    
    public ItemStack getCachedItem(final MenuContext menuContext, final Ingredient ingredient) {
        if (!(ingredient instanceof CachedIngredient)) {
            return ingredient.getItem(menuContext);
        }
        if (ingredient.shouldRefresh(menuContext)) {
            ItemStack newItem = ingredient.getItem(menuContext);
            if (newItem == null) {
                newItem = this.ingredientCache.get(ingredient);
            }
            else {
                this.ingredientCache.put(ingredient, newItem);
            }
            return newItem;
        }
        ItemStack cached = this.ingredientCache.get(ingredient);
        if (cached == null) {
            cached = ingredient.getItem(menuContext);
            if (cached != null) {
                this.ingredientCache.put(ingredient, cached);
            }
        }
        return cached;
    }
}
