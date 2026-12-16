// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.cwutils.items.activeItem;

import org.bukkit.inventory.ItemStack;
import java.util.function.Predicate;
import java.util.function.Consumer;
import java.util.HashMap;
import org.bukkit.plugin.java.JavaPlugin;

public class ActiveItem
{
    JavaPlugin plugin;
    HashMap<ItemAction, Consumer<ItemActionEvent>> functions;
    Predicate<ItemStack> predicate;
    
    public ActiveItem(final Predicate<ItemStack> predicate, final HashMap<ItemAction, Consumer<ItemActionEvent>> functions, final JavaPlugin plugin) {
        this.plugin = plugin;
        this.functions = functions;
        this.predicate = predicate;
    }
    
    public JavaPlugin getPlugin() {
        return this.plugin;
    }
    
    public void perform(final ItemActionEvent event) {
        if (this.isBinded(event.getAction()) && this.predicate.test(event.itemStack)) {
            this.functions.get(event.getAction()).accept(event);
        }
    }
    
    public boolean isBinded(final ItemAction action) {
        return this.functions.containsKey(action);
    }
}
