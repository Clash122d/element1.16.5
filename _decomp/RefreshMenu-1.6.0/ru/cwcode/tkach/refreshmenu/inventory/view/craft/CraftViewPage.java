// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.refreshmenu.inventory.view.craft;

import java.util.HashMap;
import ru.cwcode.tkach.refreshmenu.inventory.ingredient.Ingredient;
import java.util.Map;

public class CraftViewPage
{
    Map<Integer, Ingredient> ingredients;
    
    public CraftViewPage() {
        this.ingredients = new HashMap<Integer, Ingredient>();
    }
    
    public Map<Integer, Ingredient> getIngredients() {
        return this.ingredients;
    }
}
