// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.cwutils.items.activeItem;

import org.bukkit.plugin.java.JavaPlugin;
import java.util.Iterator;
import java.util.List;
import org.bukkit.inventory.ItemStack;
import java.util.function.Predicate;
import java.util.function.Consumer;
import java.util.HashMap;

public class ActiveItemBuilder
{
    HashMap<ItemAction, Consumer<ItemActionEvent>> actions;
    Predicate<ItemStack> predicate;
    
    public ActiveItemBuilder() {
        this.actions = new HashMap<ItemAction, Consumer<ItemActionEvent>>();
    }
    
    public ActiveItemBuilder predicate(final Predicate<ItemStack> predicate) {
        this.predicate = predicate;
        return this;
    }
    
    public ActiveItemBuilder bind(final ItemAction action, final Consumer<ItemActionEvent> function) {
        this.actions.put(action, function);
        return this;
    }
    
    public ActiveItemBuilder bind(final List<ItemAction> bindActions, final Consumer<ItemActionEvent> function) {
        for (final ItemAction action : bindActions) {
            this.actions.put(action, function);
        }
        return this;
    }
    
    public void register(final JavaPlugin plugin) {
        ActiveItemRegistry.register(new ActiveItem(this.predicate, this.actions, plugin));
    }
}
