// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.refreshmenu.inventory.ingredient.extra;

import org.bukkit.inventory.ItemStack;
import org.bukkit.event.inventory.InventoryClickEvent;
import ru.cwcode.tkach.refreshmenu.MenuContext;
import ru.cwcode.tkach.refreshmenu.inventory.ingredient.ExtraIngredient;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.annotation.JsonSubTypes;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.annotation.JsonTypeInfo;

@JsonTypeInfo(use = JsonTypeInfo.Id.NAME, include = JsonTypeInfo.As.PROPERTY, property = "type")
@JsonSubTypes({ @JsonSubTypes.Type(value = ExtraState.class, name = "state"), @JsonSubTypes.Type(value = ExtraBind.class, name = "bind") })
public interface Extra
{
    default void onClick(final ExtraIngredient extraIngredient, final MenuContext context, final InventoryClickEvent event) {
    }
    
    default boolean shouldRefresh(final ExtraIngredient extraIngredient, final MenuContext context) {
        return false;
    }
    
    default ItemStack getItem(final ExtraIngredient extraIngredient, final MenuContext context) {
        return null;
    }
    
    default boolean isHandlingOnClick(final ExtraIngredient extraIngredient, final MenuContext context, final InventoryClickEvent event) {
        return false;
    }
    
    default boolean isHandlingShouldRefresh(final ExtraIngredient extraIngredient, final MenuContext context) {
        return false;
    }
    
    default boolean isHandlingGetItem(final ExtraIngredient extraIngredient, final MenuContext context) {
        return false;
    }
}
