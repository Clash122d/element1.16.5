// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.refreshmenu.inventory.ingredient.extra;

import java.util.Map;
import org.intellij.lang.annotations.Pattern;
import ru.cwcode.tkach.refreshmenu.inventory.view.drawer.ViewDrawer;
import org.bukkit.inventory.ItemStack;
import ru.cwcode.tkach.refreshmenu.MenuContext;
import ru.cwcode.tkach.refreshmenu.inventory.ingredient.ExtraIngredient;
import ru.cwcode.tkach.refreshmenu.inventory.ingredient.Ingredient;
import java.util.HashMap;

public class ExtraState implements Extra
{
    HashMap<String, Ingredient> states;
    transient String lastState;
    
    public ExtraState() {
        this.states = new HashMap<String, Ingredient>();
        this.lastState = null;
    }
    
    public static ExtraStateBuilder builder() {
        return new ExtraStateBuilder();
    }
    
    @Override
    public ItemStack getItem(final ExtraIngredient extraIngredient, final MenuContext context) {
        return this.states.entrySet().stream().filter(entry -> this.shouldChangeState(entry.getKey(), context)).map(x -> {
            this.lastState = x.getKey();
            return x.getValue().getItem(context);
        }).findFirst().orElseGet(() -> {
            this.lastState = null;
            return ViewDrawer.AIR;
        });
    }
    
    @Override
    public boolean isHandlingShouldRefresh(final ExtraIngredient extraIngredient, final MenuContext context) {
        return this.shouldRefresh(extraIngredient, context);
    }
    
    @Override
    public boolean isHandlingGetItem(final ExtraIngredient extraIngredient, final MenuContext context) {
        return this.shouldRefresh(extraIngredient, context);
    }
    
    @Override
    public boolean shouldRefresh(final ExtraIngredient extraIngredient, final MenuContext context) {
        return this.states.keySet().stream().anyMatch(state -> this.shouldChangeState(state, context));
    }
    
    private boolean shouldChangeState(@Pattern("^[^:]+:[^:]+$") final String state, final MenuContext context) {
        final String[] splitState = state.split(":");
        if (splitState.length != 2) {
            return false;
        }
        final String stateValue = context.view().getState(splitState[0]);
        return stateValue != null && stateValue.equals(splitState[1]);
    }
    
    public ExtraState addState(@Pattern("^[^:]+:[^:]+$") final String state, final Ingredient display) {
        this.states.put(state, display);
        return this;
    }
}
