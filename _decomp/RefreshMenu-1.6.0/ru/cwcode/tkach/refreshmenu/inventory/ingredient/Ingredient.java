// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.refreshmenu.inventory.ingredient;

import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.inventory.ClickType;
import ru.cwcode.tkach.refreshmenu.MenuContext;
import net.kyori.adventure.text.Component;
import ru.cwcode.cwutils.items.ItemBuilderFactory;
import org.bukkit.Material;
import ru.cwcode.tkach.locale.Placeholders;
import org.bukkit.inventory.ItemStack;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.annotation.JsonSubTypes;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.annotation.JsonTypeInfo;

@JsonTypeInfo(use = JsonTypeInfo.Id.NAME, property = "type")
@JsonSubTypes({ @JsonSubTypes.Type(value = IngredientImpl.class, name = "simple"), @JsonSubTypes.Type(value = ItemIngredient.class, name = "item"), @JsonSubTypes.Type(value = HeadIngredient.class, name = "head"), @JsonSubTypes.Type(value = ActionIngredient.class, name = "action"), @JsonSubTypes.Type(value = ExtraIngredient.class, name = "extra") })
public interface Ingredient
{
    default <I extends IngredientImpl, B extends IngredientBuilder<I, B>> B builder() {
        return (B)new IngredientBuilder();
    }
    
    default HeadIngredientBuilder head() {
        return new HeadIngredientBuilder();
    }
    
    @Deprecated
    default ActionIngredientBuilder action() {
        return new ActionIngredientBuilder();
    }
    
    default ExtraIngredientBuilder extra() {
        return new ExtraIngredientBuilder();
    }
    
    default ItemIngredient of(final ItemStack item) {
        return new ItemIngredient(item);
    }
    
    default ItemStack getItem(final Placeholders placeholders) {
        return ItemBuilderFactory.of(Material.BARRIER).name((Component)Component.text("\u041f\u0435\u0440\u0435\u043e\u043f\u0440\u0435\u0434\u0435\u043b\u0438 getItem(...)")).build();
    }
    
    default ItemStack getItem(final MenuContext context) {
        return this.getItem(context.view().getPlaceholders());
    }
    
    default boolean shouldRefresh(final MenuContext context) {
        return false;
    }
    
    default void onClick(final MenuContext context, final ClickType clickType) {
    }
    
    default void onClick(final MenuContext context, final InventoryClickEvent event) {
        this.onClick(context, event.getClick());
    }
}
