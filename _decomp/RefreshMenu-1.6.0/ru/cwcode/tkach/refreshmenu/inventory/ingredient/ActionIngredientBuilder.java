// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.refreshmenu.inventory.ingredient;

import ru.cwcode.tkach.refreshmenu.inventory.ingredient.action.Action;
import org.bukkit.event.inventory.ClickType;
import java.util.EnumMap;

@Deprecated
public class ActionIngredientBuilder extends IngredientBuilder<ActionIngredient, ActionIngredientBuilder>
{
    private final EnumMap<ClickType, Action> actions;
    
    public ActionIngredientBuilder() {
        this.actions = new EnumMap<ClickType, Action>(ClickType.class);
    }
    
    public ActionIngredientBuilder bind(final ClickType clickType, final Action action) {
        this.actions.put(clickType, action);
        return this;
    }
    
    @Override
    public ActionIngredient build() {
        return new ActionIngredient(this.name, this.description, this.amount, this.type, this.customModelData, this.actions);
    }
}
