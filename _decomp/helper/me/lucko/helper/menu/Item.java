// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.menu;

import java.util.Iterator;
import javax.annotation.Nullable;
import java.util.HashMap;
import me.lucko.helper.utils.Delegates;
import com.google.common.collect.ImmutableMap;
import java.util.Objects;
import javax.annotation.Nonnull;
import org.bukkit.inventory.ItemStack;
import org.bukkit.event.inventory.InventoryClickEvent;
import java.util.function.Consumer;
import org.bukkit.event.inventory.ClickType;
import java.util.Map;

public class Item
{
    private final Map<ClickType, Consumer<InventoryClickEvent>> handlers;
    private final ItemStack itemStack;
    
    @Nonnull
    public static Builder builder(@Nonnull final ItemStack itemStack) {
        return new Builder(itemStack);
    }
    
    public Item(@Nonnull final Map<ClickType, Consumer<InventoryClickEvent>> handlers, @Nonnull final ItemStack itemStack) {
        this.handlers = (Map<ClickType, Consumer<InventoryClickEvent>>)ImmutableMap.copyOf((Map)Objects.requireNonNull(handlers, "handlers"));
        this.itemStack = Objects.requireNonNull(itemStack, "itemStack");
    }
    
    @Nonnull
    public Map<ClickType, Consumer<InventoryClickEvent>> getHandlers() {
        return this.handlers;
    }
    
    @Nonnull
    public ItemStack getItemStack() {
        return this.itemStack;
    }
    
    @Nonnull
    public static Consumer<InventoryClickEvent> transformRunnable(@Nonnull final Runnable runnable) {
        return Delegates.runnableToConsumer(runnable);
    }
    
    public static final class Builder
    {
        private final ItemStack itemStack;
        private final Map<ClickType, Consumer<InventoryClickEvent>> handlers;
        
        private Builder(@Nonnull final ItemStack itemStack) {
            this.itemStack = Objects.requireNonNull(itemStack, "itemStack");
            this.handlers = new HashMap<ClickType, Consumer<InventoryClickEvent>>();
        }
        
        @Nonnull
        public Builder bind(@Nonnull final ClickType type, @Nullable final Consumer<InventoryClickEvent> handler) {
            Objects.requireNonNull(type, "type");
            if (handler != null) {
                this.handlers.put(type, handler);
            }
            else {
                this.handlers.remove(type);
            }
            return this;
        }
        
        @Nonnull
        public Builder bind(@Nonnull final ClickType type, @Nullable final Runnable handler) {
            Objects.requireNonNull(type, "type");
            if (handler != null) {
                this.handlers.put(type, Item.transformRunnable(handler));
            }
            else {
                this.handlers.remove(type);
            }
            return this;
        }
        
        @Nonnull
        public Builder bind(@Nullable final Consumer<InventoryClickEvent> handler, @Nonnull final ClickType... types) {
            for (final ClickType type : types) {
                this.bind(type, handler);
            }
            return this;
        }
        
        @Nonnull
        public Builder bind(@Nullable final Runnable handler, @Nonnull final ClickType... types) {
            for (final ClickType type : types) {
                this.bind(type, handler);
            }
            return this;
        }
        
        @Nonnull
        public <T extends Runnable> Builder bindAllRunnables(@Nonnull final Iterable<Map.Entry<ClickType, T>> handlers) {
            Objects.requireNonNull(handlers, "handlers");
            for (final Map.Entry<ClickType, T> handler : handlers) {
                this.bind(handler.getKey(), handler.getValue());
            }
            return this;
        }
        
        @Nonnull
        public <T extends Consumer<InventoryClickEvent>> Builder bindAllConsumers(@Nonnull final Iterable<Map.Entry<ClickType, T>> handlers) {
            Objects.requireNonNull(handlers, "handlers");
            for (final Map.Entry<ClickType, T> handler : handlers) {
                this.bind(handler.getKey(), handler.getValue());
            }
            return this;
        }
        
        @Nonnull
        public Item build() {
            return new Item(this.handlers, this.itemStack);
        }
    }
}
