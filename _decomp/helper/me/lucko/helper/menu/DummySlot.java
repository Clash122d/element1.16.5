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

public class DummySlot implements Slot
{
    private final Gui gui;
    private final int id;
    
    public DummySlot(@Nonnull final Gui gui, final int id) {
        this.gui = gui;
        this.id = id;
    }
    
    @Nonnull
    @Override
    public Gui gui() {
        return this.gui;
    }
    
    @Override
    public int getId() {
        return this.id;
    }
    
    @Override
    public Slot applyFromItem(final Item item) {
        return this;
    }
    
    @Nullable
    @Override
    public ItemStack getItem() {
        return null;
    }
    
    @Override
    public boolean hasItem() {
        return false;
    }
    
    @Nonnull
    @Override
    public Slot setItem(@Nonnull final ItemStack item) {
        return this;
    }
    
    @Override
    public Slot clear() {
        return this;
    }
    
    @Nonnull
    @Override
    public Slot clearItem() {
        return this;
    }
    
    @Nonnull
    @Override
    public Slot clearBindings() {
        return this;
    }
    
    @Nonnull
    @Override
    public Slot clearBindings(final ClickType type) {
        return this;
    }
    
    @Nonnull
    @Override
    public Slot bind(@Nonnull final ClickType type, @Nonnull final Consumer<InventoryClickEvent> handler) {
        return this;
    }
    
    @Nonnull
    @Override
    public Slot bind(@Nonnull final ClickType type, @Nonnull final Runnable handler) {
        return this;
    }
    
    @Nonnull
    @Override
    public Slot bind(@Nonnull final Consumer<InventoryClickEvent> handler, @Nonnull final ClickType... types) {
        return this;
    }
    
    @Nonnull
    @Override
    public Slot bind(@Nonnull final Runnable handler, @Nonnull final ClickType... types) {
        return this;
    }
    
    @Nonnull
    @Override
    public <T extends Runnable> Slot bindAllRunnables(@Nonnull final Iterable<Map.Entry<ClickType, T>> handlers) {
        return this;
    }
    
    @Nonnull
    @Override
    public <T extends Consumer<InventoryClickEvent>> Slot bindAllConsumers(@Nonnull final Iterable<Map.Entry<ClickType, T>> handlers) {
        return this;
    }
}
