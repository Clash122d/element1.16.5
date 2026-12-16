// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.api.trait.trait;

import org.bukkit.event.EventHandler;
import org.bukkit.event.inventory.InventoryCloseEvent;
import net.citizensnpcs.api.npc.NPC;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Horse;
import org.bukkit.entity.AbstractHorse;
import org.bukkit.entity.minecart.StorageMinecart;
import java.util.Arrays;
import org.bukkit.entity.Entity;
import java.util.Iterator;
import net.citizensnpcs.api.util.ItemStorage;
import org.bukkit.event.Listener;
import net.citizensnpcs.api.CitizensAPI;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.inventory.InventoryHolder;
import net.citizensnpcs.api.exception.NPCLoadException;
import net.citizensnpcs.api.util.DataKey;
import java.util.HashSet;
import org.bukkit.inventory.InventoryView;
import java.util.Set;
import org.bukkit.inventory.ItemStack;
import net.citizensnpcs.api.trait.TraitName;
import net.citizensnpcs.api.trait.Trait;

@TraitName("inventory")
public class Inventory extends Trait
{
    private ItemStack[] contents;
    private InventoryCloseListener listener;
    private org.bukkit.inventory.Inventory view;
    private final Set<InventoryView> views;
    private static boolean SUPPORT_ABSTRACT_HORSE;
    
    public Inventory() {
        super("inventory");
        this.views = new HashSet<InventoryView>();
        this.contents = new ItemStack[72];
    }
    
    public ItemStack[] getContents() {
        if (this.view != null && !this.views.isEmpty()) {
            return this.view.getContents();
        }
        if (this.npc.isSpawned()) {
            this.saveContents(this.npc.getEntity());
        }
        return this.contents;
    }
    
    public org.bukkit.inventory.Inventory getInventoryView() {
        return this.view;
    }
    
    @Override
    public void load(final DataKey key) throws NPCLoadException {
        this.contents = this.parseContents(key);
    }
    
    @Override
    public void onDespawn() {
        if (this.npc.getEntity() instanceof InventoryHolder) {
            this.contents = ((InventoryHolder)this.npc.getEntity()).getInventory().getContents();
        }
    }
    
    @Override
    public void onSpawn() {
        this.setContents(this.contents);
        int size = (this.npc.getEntity() instanceof Player) ? 36 : ((this.npc.getEntity() instanceof InventoryHolder) ? ((InventoryHolder)this.npc.getEntity()).getInventory().getSize() : this.contents.length);
        final int rem = size % 9;
        if (rem != 0) {
            size += 9 - rem;
        }
        if (size > 54) {
            size = 54;
        }
        if (size < 9) {
            size = 9;
        }
        final String name = (this.npc.getName().length() >= 19) ? (this.npc.getName().substring(0, 19) + "~") : this.npc.getName();
        this.view = Bukkit.createInventory((InventoryHolder)((this.npc.getEntity() instanceof InventoryHolder) ? this.npc.getEntity() : null), size, name + "'s Inventory");
        for (int i = 0; i < this.view.getSize(); ++i) {
            this.view.setItem(i, this.contents[i]);
        }
    }
    
    public void openInventory(final Player sender) {
        if (this.npc.isSpawned()) {
            this.saveContents(this.npc.getEntity());
        }
        if (this.listener != null) {
            this.listener = new InventoryCloseListener();
            Bukkit.getPluginManager().registerEvents((Listener)this.listener, CitizensAPI.getPlugin());
        }
        for (int i = 0; i < this.view.getSize() && i < this.contents.length; ++i) {
            this.view.setItem(i, this.contents[i]);
        }
        this.views.add(sender.openInventory(this.view));
    }
    
    private ItemStack[] parseContents(final DataKey key) throws NPCLoadException {
        final ItemStack[] contents = new ItemStack[72];
        for (final DataKey slotKey : key.getIntegerSubKeys()) {
            contents[Integer.parseInt(slotKey.name())] = ItemStorage.loadItemStack(slotKey);
        }
        return contents;
    }
    
    @Override
    public void run() {
        if (this.views.isEmpty()) {
            return;
        }
        final Iterator<InventoryView> itr = this.views.iterator();
        while (itr.hasNext()) {
            final InventoryView iview = itr.next();
            if (!iview.getPlayer().isValid()) {
                iview.close();
                itr.remove();
            }
        }
    }
    
    @Override
    public void save(final DataKey key) {
        if (this.npc.isSpawned()) {
            this.saveContents(this.npc.getEntity());
        }
        int slot = 0;
        for (final ItemStack item : this.contents) {
            key.removeKey(String.valueOf(slot));
            if (item != null) {
                ItemStorage.saveItem(key.getRelative(String.valueOf(slot)), item);
            }
            ++slot;
        }
    }
    
    private void saveContents(final Entity entity) {
        if (this.view != null && !this.views.isEmpty()) {
            this.contents = this.view.getContents();
        }
        else if (entity instanceof InventoryHolder) {
            this.contents = ((InventoryHolder)entity).getInventory().getContents();
        }
    }
    
    public void setContents(final ItemStack[] contents) {
        this.contents = Arrays.copyOf(contents, 72);
        org.bukkit.inventory.Inventory dest = null;
        int maxCopySize = -1;
        if (this.npc.getEntity() instanceof Player) {
            dest = (org.bukkit.inventory.Inventory)((Player)this.npc.getEntity()).getInventory();
            maxCopySize = 36;
        }
        else if (this.npc.getEntity() instanceof StorageMinecart) {
            dest = ((StorageMinecart)this.npc.getEntity()).getInventory();
        }
        if (Inventory.SUPPORT_ABSTRACT_HORSE) {
            try {
                if (this.npc.getEntity() instanceof AbstractHorse) {
                    dest = (org.bukkit.inventory.Inventory)((AbstractHorse)this.npc.getEntity()).getInventory();
                }
            }
            catch (final Throwable t) {
                Inventory.SUPPORT_ABSTRACT_HORSE = false;
                if (this.npc.getEntity() instanceof Horse) {
                    dest = (org.bukkit.inventory.Inventory)((Horse)this.npc.getEntity()).getInventory();
                }
            }
        }
        else if (this.npc.getEntity() instanceof Horse) {
            dest = (org.bukkit.inventory.Inventory)((Horse)this.npc.getEntity()).getInventory();
        }
        if (dest == null) {
            return;
        }
        if (maxCopySize == -1) {
            maxCopySize = dest.getSize();
        }
        for (int i = 0; i < maxCopySize; ++i) {
            if (i < contents.length) {
                dest.setItem(i, contents[i]);
            }
        }
        if (this.view == null) {
            return;
        }
        for (int i = 0; i < maxCopySize; ++i) {
            if (i < contents.length && i < this.view.getSize()) {
                this.view.setItem(i, contents[i]);
            }
        }
    }
    
    public void setItem(final int slot, ItemStack item) {
        if (item != null) {
            item = item.clone();
        }
        if (this.view != null && this.view.getSize() > slot) {
            this.view.setItem(slot, item);
        }
        else {
            if (this.contents.length <= slot) {
                throw new IndexOutOfBoundsException();
            }
            this.contents[slot] = item;
        }
        if (this.npc.getEntity() instanceof InventoryHolder) {
            ((InventoryHolder)this.npc.getEntity()).getInventory().setItem(slot, item);
        }
        if (slot == 0 && this.npc.getEntity() instanceof LivingEntity) {
            this.npc.getOrAddTrait(Equipment.class).setItemInHand(item);
        }
    }
    
    void setItemInHand(ItemStack item) {
        if (item != null) {
            item = item.clone();
        }
        if (this.view != null && this.view.getSize() > 0) {
            this.view.setItem(0, item);
        }
        else if (this.contents.length > 0) {
            this.contents[0] = item;
        }
    }
    
    @Override
    public String toString() {
        return "Inventory{" + Arrays.toString(this.contents) + "}";
    }
    
    static {
        Inventory.SUPPORT_ABSTRACT_HORSE = true;
    }
    
    private class InventoryCloseListener implements Listener
    {
        @EventHandler(ignoreCancelled = true)
        public void inventoryCloseEvent(final InventoryCloseEvent event) {
            if (!Inventory.this.views.contains(event.getView())) {
                return;
            }
            final ItemStack[] contents = event.getInventory().getContents();
            for (int i = 0; i < contents.length; ++i) {
                Inventory.this.contents[i] = contents[i];
                if (i == 0 && Inventory.this.npc.getEntity() instanceof LivingEntity) {
                    Inventory.this.npc.getOrAddTrait(Equipment.class).setItemInHand(contents[i]);
                }
            }
            if (Inventory.this.npc.getEntity() instanceof InventoryHolder) {
                try {
                    final int maxSize = ((InventoryHolder)Inventory.this.npc.getEntity()).getInventory().getStorageContents().length;
                    ((InventoryHolder)Inventory.this.npc.getEntity()).getInventory().setStorageContents((ItemStack[])Arrays.copyOf(contents, maxSize));
                }
                catch (final NoSuchMethodError e) {
                    final int maxSize2 = ((InventoryHolder)Inventory.this.npc.getEntity()).getInventory().getContents().length;
                    ((InventoryHolder)Inventory.this.npc.getEntity()).getInventory().setContents((ItemStack[])Arrays.copyOf(contents, maxSize2));
                }
            }
            Inventory.this.views.remove(event.getView());
        }
    }
}
