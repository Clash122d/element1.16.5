// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.menu;

import java.util.Map;
import org.bukkit.event.inventory.InventoryClickEvent;
import java.util.function.Consumer;
import org.bukkit.event.inventory.ClickType;
import javax.annotation.Nullable;
import org.bukkit.inventory.ItemStack;
import javax.annotation.Nonnull;

public interface Slot
{
    @Nonnull
    Gui gui();
    
    int getId();
    
    Slot applyFromItem(final Item p0);
    
    @Nullable
    ItemStack getItem();
    
    boolean hasItem();
    
    @Nonnull
    Slot setItem(@Nonnull final ItemStack p0);
    
    Slot clear();
    
    @Nonnull
    Slot clearItem();
    
    @Nonnull
    Slot clearBindings();
    
    @Nonnull
    Slot clearBindings(final ClickType p0);
    
    @Nonnull
    Slot bind(@Nonnull final ClickType p0, @Nonnull final Consumer<InventoryClickEvent> p1);
    
    @Nonnull
    Slot bind(@Nonnull final ClickType p0, @Nonnull final Runnable p1);
    
    @Nonnull
    Slot bind(@Nonnull final Consumer<InventoryClickEvent> p0, @Nonnull final ClickType... p1);
    
    @Nonnull
    Slot bind(@Nonnull final Runnable p0, @Nonnull final ClickType... p1);
    
    @Nonnull
     <T extends Runnable> Slot bindAllRunnables(@Nonnull final Iterable<Map.Entry<ClickType, T>> p0);
    
    @Nonnull
     <T extends Consumer<InventoryClickEvent>> Slot bindAllConsumers(@Nonnull final Iterable<Map.Entry<ClickType, T>> p0);
}
