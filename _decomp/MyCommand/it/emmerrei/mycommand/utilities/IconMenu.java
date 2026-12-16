// 
// Decompiled by Procyon v0.6.0
// 

package it.emmerrei.mycommand.utilities;

import org.bukkit.event.inventory.ClickType;
import org.bukkit.inventory.meta.ItemMeta;
import java.util.List;
import java.util.Arrays;
import org.bukkit.event.EventPriority;
import org.bukkit.event.EventHandler;
import org.bukkit.event.inventory.InventoryAction;
import it.emmerrei.mycommand.execute.types.MakeIconMenu;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.HandlerList;
import org.bukkit.Material;
import org.bukkit.inventory.InventoryView;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.InventoryHolder;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.plugin.Plugin;
import org.bukkit.event.inventory.InventoryType;
import org.bukkit.event.Listener;

public class IconMenu implements Listener
{
    private String name;
    private String owner;
    private int size;
    private InventoryType type;
    private OptionClickEventHandler handler;
    private Plugin plugin;
    private String[] optionNames;
    private ItemStack[] optionIcons;
    private boolean allowRightClick;
    
    public IconMenu(final String name, final String owner, final int size, final InventoryType type, final boolean allowRightClick, final OptionClickEventHandler handler, final Plugin plugin) {
        this.name = name;
        this.owner = owner;
        this.size = size;
        this.type = type;
        this.handler = handler;
        this.plugin = plugin;
        this.optionNames = new String[size];
        this.optionIcons = new ItemStack[size];
        this.allowRightClick = allowRightClick;
        plugin.getServer().getPluginManager().registerEvents((Listener)this, plugin);
    }
    
    public IconMenu setOption(final int position, final ItemStack icon, final String name, final String title, final String... info) {
        this.optionNames[position] = name;
        this.optionIcons[position] = this.setItemNameAndLore(icon, name, title, info);
        return this;
    }
    
    public ItemStack getItemStack(final int pos) {
        int index = 0;
        ItemStack[] optionIcons;
        for (int length = (optionIcons = this.optionIcons).length, i = 0; i < length; ++i) {
            final ItemStack is = optionIcons[i];
            if (index == pos) {
                return is;
            }
            ++index;
        }
        return null;
    }
    
    public void open(final Player player) {
        Inventory inventory = null;
        if (!this.type.equals((Object)InventoryType.CHEST)) {
            inventory = Bukkit.createInventory((InventoryHolder)player, this.type, this.name);
        }
        else {
            inventory = Bukkit.createInventory((InventoryHolder)player, this.size, this.name);
        }
        for (int i = 0; i < this.optionIcons.length; ++i) {
            if (this.optionIcons[i] != null) {
                inventory.setItem(i, this.optionIcons[i]);
            }
        }
        final InventoryView inventoryview = player.openInventory(inventory);
        if (!inventoryview.getTitle().equals(this.name)) {
            this.name = inventoryview.getTitle();
        }
    }
    
    public void update(final Player player) {
        for (int i = 0; i < this.optionIcons.length; ++i) {
            if (this.optionIcons[i] != null) {
                player.getOpenInventory().setItem(i, this.optionIcons[i]);
            }
            else {
                player.getOpenInventory().setItem(i, new ItemStack(Material.AIR, 1));
            }
        }
    }
    
    public void destroy() {
        HandlerList.unregisterAll((Listener)this);
        this.handler = null;
        this.plugin = null;
        this.optionNames = null;
        this.optionIcons = null;
    }
    
    public String[] getOptionNames() {
        return this.optionNames;
    }
    
    public Integer getSize() {
        return this.size;
    }
    
    public String getTitle() {
        return this.name;
    }
    
    @EventHandler(priority = EventPriority.MONITOR)
    void onInventoryClick(final InventoryClickEvent event) {
        final InventoryView inventoryview = event.getView();
        if (inventoryview.getType().equals((Object)InventoryType.ANVIL)) {
            return;
        }
        if (inventoryview.getTitle().equals(this.name) && event.getWhoClicked().getName().equals(this.owner)) {
            final InventoryAction action = event.getAction();
            switch (event.getClick()) {
                case LEFT: {
                    break;
                }
                case RIGHT: {
                    break;
                }
                default: {
                    event.getWhoClicked().getInventory().setItemInOffHand(event.getWhoClicked().getInventory().getItemInOffHand());
                    event.setCancelled(true);
                    return;
                }
            }
            switch (action) {
                case PICKUP_ALL: {
                    break;
                }
                case PICKUP_HALF: {
                    if (this.allowRightClick) {
                        break;
                    }
                    event.setCancelled(true);
                    return;
                }
                default: {
                    event.setCancelled(true);
                    return;
                }
            }
            final int slot = event.getRawSlot();
            if (slot >= 0 && slot < this.size && this.optionNames[slot] != null) {
                final Plugin plugin = this.plugin;
                final OptionClickEvent e = new OptionClickEvent((Player)event.getWhoClicked(), slot, this.optionNames[slot], event.getClick());
                this.handler.onOptionClick(e);
                if (e.willClose()) {
                    final Player p = (Player)event.getWhoClicked();
                    Bukkit.getScheduler().scheduleSyncDelayedTask(plugin, (Runnable)new Runnable() {
                        @Override
                        public void run() {
                            p.closeInventory();
                            if (MakeIconMenu.cachedOffHand.containsKey(p.getName())) {
                                p.getInventory().setItemInOffHand((ItemStack)MakeIconMenu.cachedOffHand.get(p.getName()));
                            }
                        }
                    }, 1L);
                }
                if (e.willDestroy()) {
                    this.destroy();
                }
            }
            event.setCancelled(true);
        }
    }
    
    private ItemStack setItemNameAndLore(final ItemStack item, final String name, final String title, final String[] lore) {
        if (!item.getType().equals((Object)Material.AIR)) {
            final ItemMeta im = item.getItemMeta();
            im.setDisplayName(title);
            im.setLore((List)Arrays.asList(lore));
            item.setItemMeta(im);
        }
        return item;
    }
    
    public class OptionClickEvent
    {
        private Player player;
        private int position;
        private String name;
        private ClickType clicktype;
        private boolean close;
        private boolean destroy;
        
        public OptionClickEvent(final Player player, final int position, final String name, final ClickType clicktype) {
            this.player = player;
            this.position = position;
            this.name = name;
            this.clicktype = clicktype;
            this.close = true;
            this.destroy = false;
        }
        
        public Player getPlayer() {
            return this.player;
        }
        
        public int getPosition() {
            return this.position;
        }
        
        public String getName() {
            return this.name;
        }
        
        public ClickType getClickType() {
            return this.clicktype;
        }
        
        public boolean willClose() {
            return this.close;
        }
        
        public boolean willDestroy() {
            return this.destroy;
        }
        
        public void setWillClose(final boolean close) {
            this.close = close;
        }
        
        public void setWillDestroy(final boolean destroy) {
            this.destroy = destroy;
        }
    }
    
    public interface OptionClickEventHandler
    {
        void onOptionClick(final OptionClickEvent p0);
    }
}
