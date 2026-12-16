// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.menu;

import java.util.concurrent.ConcurrentHashMap;
import javax.annotation.Nullable;
import org.bukkit.inventory.ItemStack;
import java.util.Objects;
import java.util.Iterator;
import java.util.Collections;
import java.util.EnumMap;
import javax.annotation.Nonnull;
import org.bukkit.event.inventory.InventoryClickEvent;
import java.util.function.Consumer;
import java.util.Set;
import org.bukkit.event.inventory.ClickType;
import java.util.Map;

public class SimpleSlot implements Slot
{
    private final Gui gui;
    private final int id;
    protected final Map<ClickType, Set<Consumer<InventoryClickEvent>>> handlers;
    
    public SimpleSlot(@Nonnull final Gui gui, final int id) {
        this.gui = gui;
        this.id = id;
        this.handlers = Collections.synchronizedMap(new EnumMap<ClickType, Set<Consumer<InventoryClickEvent>>>(ClickType.class));
    }
    
    public void handle(@Nonnull final InventoryClickEvent event) {
        final Set<Consumer<InventoryClickEvent>> handlers = this.handlers.get(event.getClick());
        if (handlers == null) {
            return;
        }
        for (final Consumer<InventoryClickEvent> handler : handlers) {
            try {
                handler.accept(event);
            }
            catch (final Exception ex) {
                ex.printStackTrace();
            }
        }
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
        Objects.requireNonNull(item, "item");
        this.setItem(item.getItemStack());
        this.clearBindings();
        this.bindAllConsumers(item.getHandlers().entrySet());
        return this;
    }
    
    @Nullable
    @Override
    public ItemStack getItem() {
        return this.gui.getHandle().getItem(this.id);
    }
    
    @Override
    public boolean hasItem() {
        return this.getItem() != null;
    }
    
    @Nonnull
    @Override
    public Slot setItem(@Nonnull final ItemStack item) {
        Objects.requireNonNull(item, "item");
        this.gui.getHandle().setItem(this.id, item);
        return this;
    }
    
    @Override
    public Slot clear() {
        this.clearItem();
        this.clearBindings();
        return this;
    }
    
    @Nonnull
    @Override
    public Slot clearItem() {
        this.gui.getHandle().clear(this.id);
        return this;
    }
    
    @Nonnull
    @Override
    public Slot clearBindings() {
        this.handlers.clear();
        return this;
    }
    
    @Nonnull
    @Override
    public Slot clearBindings(final ClickType type) {
        this.handlers.remove(type);
        return this;
    }
    
    @Nonnull
    @Override
    public Slot bind(@Nonnull final ClickType type, @Nonnull final Consumer<InventoryClickEvent> handler) {
        Objects.requireNonNull(type, "type");
        Objects.requireNonNull(handler, "handler");
        this.handlers.computeIfAbsent(type, t -> ConcurrentHashMap.newKeySet()).add(handler);
        return this;
    }
    
    @Nonnull
    @Override
    public Slot bind(@Nonnull final ClickType type, @Nonnull final Runnable handler) {
        Objects.requireNonNull(type, "type");
        Objects.requireNonNull(handler, "handler");
        this.handlers.computeIfAbsent(type, t -> ConcurrentHashMap.newKeySet()).add(Item.transformRunnable(handler));
        return this;
    }
    
    @Nonnull
    @Override
    public Slot bind(@Nonnull final Consumer<InventoryClickEvent> handler, @Nonnull final ClickType... types) {
        for (final ClickType type : types) {
            this.bind(type, handler);
        }
        return this;
    }
    
    @Nonnull
    @Override
    public Slot bind(@Nonnull final Runnable handler, @Nonnull final ClickType... types) {
        for (final ClickType type : types) {
            this.bind(type, handler);
        }
        return this;
    }
    
    @Nonnull
    @Override
    public <T extends Runnable> Slot bindAllRunnables(@Nonnull final Iterable<Map.Entry<ClickType, T>> handlers) {
        Objects.requireNonNull(handlers, "handlers");
        for (final Map.Entry<ClickType, T> handler : handlers) {
            this.bind(handler.getKey(), handler.getValue());
        }
        return this;
    }
    
    @Nonnull
    @Override
    public <T extends Consumer<InventoryClickEvent>> Slot bindAllConsumers(@Nonnull final Iterable<Map.Entry<ClickType, T>> handlers) {
        Objects.requireNonNull(handlers, "handlers");
        for (final Map.Entry<ClickType, T> handler : handlers) {
            this.bind(handler.getKey(), handler.getValue());
        }
        return this;
    }
}
