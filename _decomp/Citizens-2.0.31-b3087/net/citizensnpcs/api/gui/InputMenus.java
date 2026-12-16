// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.api.gui;

import com.google.common.collect.Lists;
import org.bukkit.entity.HumanEntity;
import org.bukkit.inventory.InventoryHolder;
import org.bukkit.Bukkit;
import org.bukkit.inventory.Inventory;
import org.bukkit.event.inventory.InventoryType;
import net.citizensnpcs.api.util.Messaging;
import org.bukkit.inventory.meta.ItemMeta;
import java.util.Arrays;
import org.bukkit.inventory.ItemStack;
import org.bukkit.Material;
import org.bukkit.event.Event;
import org.bukkit.ChatColor;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Supplier;
import java.util.function.Function;

public class InputMenus
{
    public static BooleanSlotHandler clickToggle(final Function<Boolean, String> transformer, final boolean initialValue) {
        return new BooleanSlotHandler(transformer, initialValue);
    }
    
    public static InventoryMenuPage filteredStringSetter(final Supplier<String> initialValue, final Function<String, Boolean> callback) {
        return new StringInputMenu(initialValue, callback);
    }
    
    public static <T> InventoryMenuPage picker(final String title, final Consumer<Choice<T>> callback, final Choice<T>... choices) {
        return new ChoiceInputMenu<Object>(title, Choice.Type.PICKER, chosen -> callback.accept((chosen.size() > 0) ? chosen.get(0) : null), choices);
    }
    
    public static InventoryMenuPage stringSetter(final Supplier<String> initialValue, final Consumer<String> callback) {
        return new StringInputMenu(initialValue, s -> {
            callback.accept(s);
            return Boolean.valueOf(true);
        });
    }
    
    public static <T> InventoryMenuPage toggle(final String title, final Consumer<List<Choice<T>>> callback, final Choice<T>... choices) {
        return new ChoiceInputMenu<Object>(title, Choice.Type.TOGGLE, (Consumer<List<Choice<?>>>)callback, choices);
    }
    
    public static BooleanSlotHandler toggler(final Consumer<Boolean> consumer, final boolean initialValue) {
        return new BooleanSlotHandler(b -> {
            consumer.accept(b);
            String s;
            if (b) {
                s = ChatColor.GREEN + "On";
            }
            else {
                s = ChatColor.RED + "Off";
            }
            return s;
        }, initialValue);
    }
    
    public static class BooleanSlotHandler implements Consumer<CitizensInventoryClickEvent>
    {
        private final Function<Boolean, String> transformer;
        private boolean value;
        
        public BooleanSlotHandler(final Function<Boolean, String> transformer) {
            this(transformer, false);
        }
        
        public BooleanSlotHandler(final Function<Boolean, String> transformer, final boolean initial) {
            this.transformer = transformer;
            this.value = initial;
        }
        
        @Override
        public void accept(final CitizensInventoryClickEvent event) {
            this.value = !this.value;
            event.setCurrentItemDescription(this.transformer.apply(this.value));
            event.setResult(Event.Result.DENY);
        }
    }
    
    public static class Choice<T>
    {
        private boolean active;
        private String description;
        private Material material;
        private T value;
        
        public ItemStack createDisplayItem() {
            final ItemStack item = new ItemStack(this.getDisplayMaterial(), 1);
            final ItemMeta meta = item.getItemMeta();
            if (this.getDescription().contains("\n")) {
                final String[] parts = this.getDescription().split("\n", 2);
                meta.setDisplayName(parts[0]);
                meta.setLore((List)Arrays.asList(parts[1].split("\n")));
            }
            else if (this.getValue() instanceof Enum) {
                final String name = this.getValue().name();
                meta.setDisplayName(name.charAt(0) + name.substring(1).toLowerCase());
                meta.setLore((List)Arrays.asList(this.getDescription().split("\n")));
            }
            meta.setDisplayName((this.isActive() ? ChatColor.GREEN : ChatColor.RED) + meta.getDisplayName());
            item.setItemMeta(meta);
            return item;
        }
        
        public String getDescription() {
            return Messaging.parseComponents(this.description);
        }
        
        public Material getDisplayMaterial() {
            return this.material;
        }
        
        public T getValue() {
            return this.value;
        }
        
        public boolean isActive() {
            return this.active;
        }
        
        public void setActive(final boolean active) {
            this.active = active;
        }
        
        public static <T> Choice<T> of(final T value, final Material display, final String description, final boolean active) {
            final Choice<T> ret = new Choice<T>();
            ret.active = active;
            ret.material = display;
            ret.value = value;
            ret.description = description;
            return ret;
        }
        
        public enum Type
        {
            PICKER, 
            TOGGLE;
        }
    }
    
    @Menu(type = InventoryType.CHEST)
    private static class ChoiceInputMenu<T> extends InventoryMenuPage
    {
        private final Consumer<List<Choice<T>>> callback;
        private final Choice<T>[] choices;
        private final String title;
        private final Choice.Type type;
        
        public ChoiceInputMenu(final String title, final Choice.Type type, final Consumer<List<Choice<T>>> callback, final Choice<T>[] choices) {
            this.title = title;
            this.callback = callback;
            this.choices = choices;
            this.type = type;
        }
        
        @Override
        public Inventory createInventory(final String title) {
            if (this.choices.length <= 3) {
                return Bukkit.createInventory((InventoryHolder)null, InventoryType.HOPPER, this.title);
            }
            return Bukkit.createInventory((InventoryHolder)null, Math.min(54, this.choices.length / 5 * 9 + 9), this.title);
        }
        
        @Override
        public void initialise(final MenuContext ctx) {
            for (int i = 0; i < this.choices.length; ++i) {
                final Choice<T> choice = this.choices[i];
                final InventoryMenuSlot slot = ctx.getSlot(i * 2);
                slot.setItemStack(choice.createDisplayItem());
                slot.setClickHandler(evt -> {
                    evt.setCancelled(true);
                    final boolean newState = !choice.isActive();
                    switch (this.type) {
                        case TOGGLE: {
                            choice.setActive(newState);
                            slot.setItemStack(choice.createDisplayItem());
                            break;
                        }
                        case PICKER: {
                            for (int j = 0; j < this.choices.length; ++j) {
                                this.choices[j].setActive(false);
                            }
                            choice.setActive(true);
                            ctx.getMenu().transitionBack();
                            break;
                        }
                    }
                    return;
                });
            }
        }
        
        @Override
        public void onClose(final HumanEntity entity) {
            final List<Choice<T>> ret = Lists.newArrayListWithExpectedSize(this.choices.length);
            for (final Choice<T> choice : this.choices) {
                if (choice.isActive()) {
                    ret.add(choice);
                }
            }
            this.callback.accept(ret);
        }
    }
    
    @Menu(type = InventoryType.ANVIL)
    private static class StringInputMenu extends InventoryMenuPage
    {
        private final Function<String, Boolean> callback;
        private MenuContext ctx;
        @MenuSlot(slot = { 0, 0 }, material = Material.PAPER, amount = 1)
        private InventoryMenuSlot from;
        private final Supplier<String> initialValue;
        
        public StringInputMenu(final Supplier<String> initialValue, final Function<String, Boolean> callback) {
            this.initialValue = initialValue;
            this.callback = callback;
        }
        
        @ClickHandler(slot = { 0, 0 })
        public void cancel(InventoryMenuSlot slot, final CitizensInventoryClickEvent evt) {
            evt.setCancelled(true);
            this.ctx.getMenu().transitionBack();
        }
        
        @Override
        public void initialise(final MenuContext ctx) {
            this.ctx = ctx;
            final ItemStack item = this.from.getCurrentItem();
            final ItemMeta meta = item.getItemMeta();
            final String name = this.initialValue.get();
            meta.setDisplayName((name == null) ? "Not set" : name);
            item.setItemMeta(meta);
        }
        
        @ClickHandler(slot = { 0, 2 })
        public void save(InventoryMenuSlot slot, final CitizensInventoryClickEvent evt) {
            evt.setCancelled(true);
            String res = (slot.getCurrentItem() != null && slot.getCurrentItem().getItemMeta() != null) ? slot.getCurrentItem().getItemMeta().getDisplayName() : null;
            if (res != null && (res.isEmpty() || res.equalsIgnoreCase("Not set") || res.equalsIgnoreCase("null"))) {
                res = null;
            }
            if (this.callback.apply(res)) {
                this.ctx.getMenu().transitionBack();
            }
        }
    }
}
