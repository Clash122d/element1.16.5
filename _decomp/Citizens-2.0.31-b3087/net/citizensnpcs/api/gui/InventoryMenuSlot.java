// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.api.gui;

import java.util.EnumSet;
import net.md_5.bungee.api.ChatColor;
import java.util.Iterator;
import org.bukkit.event.Event;
import org.bukkit.inventory.meta.ItemMeta;
import java.util.Arrays;
import net.citizensnpcs.api.util.Messaging;
import org.bukkit.inventory.ItemFlag;
import org.bukkit.Material;
import java.util.Collection;
import org.bukkit.inventory.ItemStack;
import com.google.common.collect.Lists;
import java.util.regex.Pattern;
import org.bukkit.inventory.Inventory;
import java.util.function.Consumer;
import java.util.List;
import org.bukkit.event.inventory.InventoryAction;
import java.util.Set;

public class InventoryMenuSlot
{
    private Set<InventoryAction> actionFilter;
    private final List<Consumer<CitizensInventoryClickEvent>> handlers;
    private final int index;
    private final Inventory inventory;
    private static Pattern NEWLINE_MATCHER;
    
    InventoryMenuSlot(final MenuContext menu, final int index) {
        this.handlers = Lists.newArrayList();
        this.inventory = menu.getInventory();
        this.index = index;
    }
    
    public void addClickHandler(final Consumer<CitizensInventoryClickEvent> func) {
        this.handlers.add(func);
    }
    
    public void clear() {
        this.handlers.clear();
        this.actionFilter = null;
        this.setItemStack(null);
    }
    
    @Override
    public boolean equals(final Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || this.getClass() != obj.getClass()) {
            return false;
        }
        final InventoryMenuSlot other = (InventoryMenuSlot)obj;
        if (this.index != other.index) {
            return false;
        }
        if (this.inventory == null) {
            if (other.inventory != null) {
                return false;
            }
        }
        else if (!this.inventory.equals(other.inventory)) {
            return false;
        }
        return true;
    }
    
    public ItemStack getCurrentItem() {
        return this.inventory.getItem(this.index);
    }
    
    public Collection<InventoryAction> getFilter() {
        return this.actionFilter;
    }
    
    @Override
    public int hashCode() {
        final int result = 31 + this.index;
        return 31 * result + ((this.inventory == null) ? 0 : this.inventory.hashCode());
    }
    
    void initialise(final MenuSlot data) {
        ItemStack defaultItem = null;
        if (data.compatMaterial().length > 1) {
            Material mat = null;
            for (final String str : data.compatMaterial()) {
                mat = Material.getMaterial(str);
                if (mat != null) {
                    break;
                }
            }
            defaultItem = new ItemStack(mat, data.amount());
        }
        else if (data.material() != null) {
            defaultItem = new ItemStack(data.material(), data.amount());
        }
        if (defaultItem != null) {
            final ItemMeta meta = defaultItem.getItemMeta();
            if (meta != null) {
                meta.addItemFlags(new ItemFlag[] { ItemFlag.HIDE_ATTRIBUTES });
                if (!data.lore().equals("EMPTY")) {
                    meta.setLore((List)Arrays.asList(Messaging.parseComponents(Messaging.tryTranslate(data.lore())).split("\\n|\n|<br>")));
                }
                if (!data.title().equals("EMPTY")) {
                    meta.setDisplayName(Messaging.parseComponents(Messaging.tryTranslate(data.title())));
                }
                defaultItem.setItemMeta(meta);
            }
        }
        this.inventory.setItem(this.index, defaultItem);
    }
    
    void onClick(final CitizensInventoryClickEvent event) {
        if ((this.actionFilter == null && this.handlers.isEmpty()) || (this.actionFilter != null && !this.actionFilter.contains(event.getAction()))) {
            event.setCancelled(true);
            event.setResult(Event.Result.DENY);
        }
        for (final Consumer<CitizensInventoryClickEvent> runnable : Lists.newArrayList((Iterable)this.handlers)) {
            runnable.accept(event);
        }
    }
    
    public void setClickHandler(final Consumer<CitizensInventoryClickEvent> handler) {
        this.handlers.clear();
        this.handlers.add(handler);
    }
    
    public void setDescription(final String description) {
        final ItemStack item = this.inventory.getItem(this.index);
        final ItemMeta meta = item.getItemMeta();
        final List<String> list = Arrays.asList(Messaging.parseComponents(description).split("\\n|\n|<br>"));
        meta.setDisplayName(ChatColor.RESET + list.get(0));
        meta.setLore((List)list.subList(1, list.size()));
        meta.addItemFlags(new ItemFlag[] { ItemFlag.HIDE_ATTRIBUTES });
        item.setItemMeta(meta);
        this.inventory.setItem(this.index, item);
    }
    
    public void setFilter(final Collection<InventoryAction> filter) {
        this.actionFilter = ((filter == null || filter.isEmpty()) ? EnumSet.allOf(InventoryAction.class) : EnumSet.copyOf(filter));
    }
    
    public void setItemStack(final ItemStack stack) {
        this.inventory.setItem(this.index, stack);
    }
    
    public void setItemStack(final ItemStack stack, final String name) {
        this.setItemStack(stack, name, null);
    }
    
    public void setItemStack(final ItemStack stack, final String name, final String description) {
        final ItemMeta meta = stack.getItemMeta();
        meta.setDisplayName(ChatColor.RESET + Messaging.parseComponents(name));
        if (description != null) {
            meta.setLore((List)Arrays.asList(InventoryMenuSlot.NEWLINE_MATCHER.split(Messaging.parseComponents(description))));
        }
        meta.addItemFlags(new ItemFlag[] { ItemFlag.HIDE_ATTRIBUTES });
        stack.setItemMeta(meta);
        this.inventory.setItem(this.index, stack);
    }
    
    static {
        InventoryMenuSlot.NEWLINE_MATCHER = Pattern.compile("\n|\\n|<br>");
    }
}
