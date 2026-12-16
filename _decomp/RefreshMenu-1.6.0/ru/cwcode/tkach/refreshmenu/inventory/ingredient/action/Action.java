// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.refreshmenu.inventory.ingredient.action;

import org.bukkit.event.inventory.ClickType;
import ru.cwcode.tkach.refreshmenu.MenuContext;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.annotation.JsonSubTypes;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.annotation.JsonTypeInfo;

@JsonTypeInfo(use = JsonTypeInfo.Id.NAME, include = JsonTypeInfo.As.PROPERTY, property = "type")
@JsonSubTypes({ @JsonSubTypes.Type(value = ConsoleCommandAction.class, name = "consoleCommand"), @JsonSubTypes.Type(value = PlayerCommandAction.class, name = "playerCommand"), @JsonSubTypes.Type(value = SendMessageAction.class, name = "sendMessage"), @JsonSubTypes.Type(value = SetViewAction.class, name = "setView"), @JsonSubTypes.Type(value = CloseInventoryAction.class, name = "closeInventory"), @JsonSubTypes.Type(value = NextPageIngredientAction.class, name = "nextPage"), @JsonSubTypes.Type(value = PrevPageIngredientAction.class, name = "prevPage") })
public interface Action
{
    void accept(final MenuContext p0, final ClickType p1);
}
