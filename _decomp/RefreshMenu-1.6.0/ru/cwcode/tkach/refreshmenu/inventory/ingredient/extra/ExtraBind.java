// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.refreshmenu.inventory.ingredient.extra;

import org.bukkit.event.inventory.InventoryClickEvent;
import ru.cwcode.tkach.refreshmenu.MenuContext;
import ru.cwcode.tkach.refreshmenu.inventory.ingredient.ExtraIngredient;
import ru.cwcode.tkach.refreshmenu.inventory.ingredient.action.Action;
import org.bukkit.event.inventory.ClickType;
import java.util.EnumMap;

public class ExtraBind implements Extra
{
    EnumMap<ClickType, Action> actions;
    
    public ExtraBind() {
        this.actions = new EnumMap<ClickType, Action>(ClickType.class);
    }
    
    public static ExtraBindBuilder builder() {
        return new ExtraBindBuilder();
    }
    
    public ExtraBind bind(final ClickType clickType, final Action action) {
        this.actions.put(clickType, action);
        return this;
    }
    
    @Override
    public boolean isHandlingOnClick(final ExtraIngredient extraIngredient, final MenuContext context, final InventoryClickEvent event) {
        return this.actions.containsKey(event.getClick());
    }
    
    @Override
    public void onClick(final ExtraIngredient extraIngredient, final MenuContext context, final InventoryClickEvent event) {
        final Action action = this.actions.get(event.getClick());
        if (action != null) {
            action.accept(context, event.getClick());
        }
    }
}
