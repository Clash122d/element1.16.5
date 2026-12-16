// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.refreshmenu.inventory.ingredient;

import ru.cwcode.tkach.refreshmenu.MenuContext;
import org.bukkit.Material;
import java.util.List;
import ru.cwcode.tkach.refreshmenu.inventory.ingredient.action.Action;
import org.bukkit.event.inventory.ClickType;
import java.util.EnumMap;

@Deprecated
public class ActionIngredient extends IngredientImpl
{
    EnumMap<ClickType, Action> actions;
    
    public ActionIngredient() {
        this.actions = new EnumMap<ClickType, Action>(ClickType.class);
    }
    
    public ActionIngredient(final String name, final List<String> description, final int amount, final Material type, final int customModelData, final EnumMap<ClickType, Action> actions) {
        super(name, description, amount, type, customModelData);
        this.actions = new EnumMap<ClickType, Action>(ClickType.class);
        this.actions = actions;
    }
    
    public ActionIngredient bind(final ClickType clickType, final Action action) {
        this.actions.put(clickType, action);
        return this;
    }
    
    @Override
    public void onClick(final MenuContext context, final ClickType clickType) {
        final Action action = this.actions.get(clickType);
        if (action != null) {
            action.accept(context, clickType);
        }
    }
}
