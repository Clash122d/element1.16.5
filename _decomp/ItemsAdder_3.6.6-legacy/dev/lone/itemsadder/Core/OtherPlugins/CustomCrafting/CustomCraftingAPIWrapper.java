// 
// Decompiled by Procyon v0.6.0
// 

package dev.lone.itemsadder.Core.OtherPlugins.CustomCrafting;

import org.apache.commons.lang.reflect.FieldUtils;
import me.wolfyscript.customcrafting.listeners.AnvilListener;
import java.util.HashMap;
import org.bukkit.event.inventory.PrepareAnvilEvent;
import org.bukkit.event.inventory.FurnaceSmeltEvent;
import me.wolfyscript.customcrafting.CustomCrafting;
import org.bukkit.event.inventory.PrepareItemCraftEvent;
import java.lang.reflect.Field;
import java.util.function.Consumer;

public class CustomCraftingAPIWrapper
{
    public static CustomCraftingAPIWrapper instance;
    private static Consumer<String> msg;
    private static Field field_preCraftedRecipes;
    
    public static void init(final Consumer<String> msg) {
        CustomCraftingAPIWrapper.msg = msg;
    }
    
    public static CustomCraftingAPIWrapper inst() {
        if (CustomCraftingAPIWrapper.instance == null) {
            CustomCraftingAPIWrapper.instance = new CustomCraftingAPIWrapper();
        }
        return CustomCraftingAPIWrapper.instance;
    }
    
    public boolean isCustomCraftingRecipe(final PrepareItemCraftEvent prepareItemCraftEvent) {
        return CustomCrafting.inst().getCraftManager().has(prepareItemCraftEvent.getView().getPlayer().getUniqueId());
    }
    
    public boolean isCustomCraftingRecipe(final FurnaceSmeltEvent furnaceSmeltEvent) {
        return CustomCrafting.inst().getCookingManager().hasCustomRecipe(furnaceSmeltEvent);
    }
    
    public boolean isCustomCraftingRecipe(final PrepareAnvilEvent prepareAnvilEvent) {
        if (CustomCraftingAPIWrapper.field_preCraftedRecipes == null) {
            return false;
        }
        try {
            return ((HashMap)CustomCraftingAPIWrapper.field_preCraftedRecipes.get(null)).containsKey(prepareAnvilEvent.getView().getPlayer().getUniqueId());
        }
        catch (final IllegalAccessException ex) {
            return false;
        }
    }
    
    static {
        try {
            CustomCraftingAPIWrapper.field_preCraftedRecipes = FieldUtils.getField((Class)AnvilListener.class, "preCraftedRecipes", true);
        }
        catch (final Exception ex) {
            CustomCraftingAPIWrapper.msg.accept("Failed to register Anvil recipes compatibility for CustomCrafting plugin: " + ex.getMessage());
        }
    }
}
