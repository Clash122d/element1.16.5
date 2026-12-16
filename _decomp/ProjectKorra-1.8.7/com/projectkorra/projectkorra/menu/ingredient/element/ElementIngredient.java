// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.menu.ingredient.element;

import lombok.Generated;
import org.bukkit.event.inventory.ClickType;
import ru.cwcode.cwutils.items.ItemBuilder;
import org.bukkit.entity.Player;
import com.projectkorra.projectkorra.Element;
import com.projectkorra.projectkorra.BendingPlayer;
import ru.cwcode.tkach.refreshmenu.MenuContext;
import org.bukkit.inventory.ItemStack;
import ru.cwcode.tkach.locale.Placeholders;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.annotation.JsonCreator;
import ru.cwcode.tkach.locale.paper.data.ItemData;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.annotation.JsonProperty;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.annotation.JsonSubTypes;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.annotation.JsonTypeInfo;
import ru.cwcode.tkach.refreshmenu.inventory.ingredient.Ingredient;

@JsonTypeInfo(use = JsonTypeInfo.Id.NAME, property = "type")
@JsonSubTypes({ @JsonSubTypes.Type(value = OldElementIngredient.class, name = "OldElementIngredient"), @JsonSubTypes.Type(value = NewElementIngredient.class, name = "NewElementIngredient") })
public abstract class ElementIngredient implements Ingredient
{
    private final String name;
    @JsonProperty("check-element")
    private final boolean checkElement;
    private final String permission;
    private final ItemData item;
    @JsonProperty("item-if-has-not-element")
    private final ItemData itemIfHasNotElement;
    @JsonProperty("menu-char")
    private final Character menuChar;
    
    @JsonCreator
    public ElementIngredient(@JsonProperty("name") final String name, @JsonProperty("check-element") final boolean checkElement, @JsonProperty("permission") final String permission, @JsonProperty("item") final ItemData item, @JsonProperty("item-if-has-not-element") final ItemData itemIfHasNotElement, @JsonProperty("menu-char") final Character menuChar) {
        this.name = name;
        this.checkElement = checkElement;
        this.permission = permission;
        this.item = item;
        this.itemIfHasNotElement = itemIfHasNotElement;
        this.menuChar = menuChar;
    }
    
    public ItemStack getItem(final Placeholders placeholders) {
        return this.item.getItemBuilder(placeholders).build();
    }
    
    public ItemStack getItem(final MenuContext context) {
        final Player player = context.player();
        final BendingPlayer bPlayer = BendingPlayer.getBendingPlayer(player);
        final Element element = Element.getElement(this.name);
        final boolean hasElement = this.isCheckElement() ? (bPlayer != null && bPlayer.hasElement(element)) : player.hasPermission(this.getPermission());
        final Placeholders placeholders = context.view().getPlaceholders();
        final ItemBuilder itemBuilder = hasElement ? this.item.getItemBuilder(placeholders) : this.itemIfHasNotElement.getItemBuilder(placeholders);
        return itemBuilder.build();
    }
    
    public void onClick(final MenuContext context, final ClickType clickType) {
        if (clickType != ClickType.LEFT) {
            return;
        }
        final Player player = context.player();
        this.onClick(context, player);
    }
    
    public abstract void onClick(final MenuContext context, final Player player);
    
    @Generated
    public String getName() {
        return this.name;
    }
    
    @Generated
    public boolean isCheckElement() {
        return this.checkElement;
    }
    
    @Generated
    public String getPermission() {
        return this.permission;
    }
    
    @Generated
    public ItemData getItem() {
        return this.item;
    }
    
    @Generated
    public ItemData getItemIfHasNotElement() {
        return this.itemIfHasNotElement;
    }
    
    @Generated
    public Character getMenuChar() {
        return this.menuChar;
    }
}
