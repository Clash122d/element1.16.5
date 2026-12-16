// 
// Decompiled by Procyon v0.6.0
// 

package fr.k0bus.creativemanager_libs.k0buscore.menu;

import org.bukkit.entity.Player;
import org.bukkit.inventory.meta.ItemMeta;
import java.util.List;
import org.bukkit.Material;
import org.bukkit.Sound;
import org.bukkit.event.inventory.InventoryClickEvent;
import java.util.function.Consumer;
import org.bukkit.inventory.ItemStack;

public class MenuItems extends ItemStack
{
    private Consumer<InventoryClickEvent> consumer;
    private Sound sound;
    
    public MenuItems(final Material m, final int size) {
        super(m, size);
        this.sound = Sound.UI_BUTTON_CLICK;
    }
    
    public MenuItems(final Material m, final int size, final Consumer<InventoryClickEvent> consumer) {
        this(m, size);
        this.consumer = consumer;
    }
    
    public MenuItems(final Material m, final int size, final Consumer<InventoryClickEvent> consumer, final Sound sound) {
        this(m, size, consumer);
        this.sound = sound;
    }
    
    public MenuItems(final Material m, final Consumer<InventoryClickEvent> consumer) {
        this(m, 1, consumer);
    }
    
    public MenuItems(final Material m, final Consumer<InventoryClickEvent> consumer, final Sound sound) {
        this(m, 1, consumer, sound);
    }
    
    public MenuItems(final ItemStack itemStack, final Consumer<InventoryClickEvent> consumer, final Sound sound) {
        super(itemStack);
        this.sound = Sound.UI_BUTTON_CLICK;
        this.setConsumer(consumer);
        this.setSound(sound);
    }
    
    public MenuItems(final ItemStack itemStack, final Consumer<InventoryClickEvent> consumer) {
        super(itemStack);
        this.sound = Sound.UI_BUTTON_CLICK;
        this.setConsumer(consumer);
    }
    
    public MenuItems(final ItemStack itemStack) {
        super(itemStack);
        this.sound = Sound.UI_BUTTON_CLICK;
    }
    
    public void setConsumer(final Consumer<InventoryClickEvent> consumer) {
        this.consumer = consumer;
    }
    
    public void setSound(final Sound sound) {
        this.sound = sound;
    }
    
    public void setLore(final List<String> lore) {
        final ItemMeta itemMeta = this.getItemMeta();
        if (itemMeta != null) {
            itemMeta.setLore((List)lore);
            this.setItemMeta(itemMeta);
        }
    }
    
    public void setDisplayname(final String str) {
        final ItemMeta itemMeta = this.getItemMeta();
        if (itemMeta != null) {
            itemMeta.setDisplayName(str);
            this.setItemMeta(itemMeta);
        }
    }
    
    public void setModel(final int model) {
        final ItemMeta itemMeta = this.getItemMeta();
        if (itemMeta != null) {
            itemMeta.setCustomModelData(Integer.valueOf(model));
            this.setItemMeta(itemMeta);
        }
    }
    
    public boolean isClickable() {
        return this.consumer != null;
    }
    
    public void onClick(final InventoryClickEvent e) {
        if (!this.isClickable()) {
            return;
        }
        if (!(e.getWhoClicked() instanceof Player)) {
            return;
        }
        final Player p = (Player)e.getWhoClicked();
        p.playSound(p.getLocation(), this.sound, 0.5f, 1.0f);
        this.consumer.accept(e);
    }
}
