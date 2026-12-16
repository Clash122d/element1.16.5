// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.api.gui;

import org.bukkit.event.EventPriority;
import org.bukkit.scheduler.BukkitRunnable;
import org.bukkit.entity.Player;
import org.bukkit.event.Event;
import org.bukkit.inventory.ItemStack;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.server.PluginDisableEvent;
import org.bukkit.event.EventHandler;
import org.bukkit.event.inventory.InventoryCloseEvent;
import org.bukkit.event.HandlerList;
import java.util.List;
import de.Keyle.MyPet.MyPetApi;
import org.bukkit.command.CommandSender;
import de.Keyle.MyPet.api.util.locale.Translation;
import org.bukkit.entity.HumanEntity;
import java.util.Iterator;
import java.util.HashMap;
import org.bukkit.plugin.Plugin;
import java.util.Map;
import org.bukkit.event.Listener;

public class IconMenu implements Listener
{
    private IconMenuInventory inventory;
    private String title;
    private OptionClickEventHandler handler;
    protected Map<Integer, IconMenuItem> options;
    
    public IconMenu(final String title, final OptionClickEventHandler handler, final Plugin plugin) {
        this.options = new HashMap<Integer, IconMenuItem>(54);
        this.title = title;
        this.handler = handler;
        plugin.getServer().getPluginManager().registerEvents((Listener)this, plugin);
    }
    
    public String getTitle() {
        return this.title;
    }
    
    public void setTitle(final String title) {
        this.title = title;
    }
    
    public int getSize() {
        int size = 0;
        for (final int i : this.options.keySet()) {
            if (++i > size) {
                size = i;
            }
        }
        return (int)(Math.ceil(size / 9.0) * 9.0);
    }
    
    public IconMenu setOption(final int position, final IconMenuItem icon) {
        if (position >= 0 && position < 54) {
            this.options.put(position, icon);
        }
        return this;
    }
    
    public int addOption(final IconMenuItem icon) {
        for (int i = 0; i < 54; ++i) {
            if (!this.options.containsKey(i)) {
                this.options.put(i, icon);
                return i;
            }
        }
        return -1;
    }
    
    public IconMenuItem getOption(final int position) {
        return this.options.get(position);
    }
    
    public void open(final HumanEntity player) {
        if (player.isSleeping()) {
            player.sendMessage(Translation.getString("Message.No.CanUse", (CommandSender)player));
            return;
        }
        if (this.inventory == null) {
            this.inventory = MyPetApi.getCompatUtil().getCompatInstance((Class<? extends IconMenuInventory>)IconMenuInventory.class, "util.iconmenu", "IconMenuInventory", new Object[0]);
        }
        this.inventory.open(this, player);
    }
    
    public void update() {
        if (this.inventory != null) {
            if (this.getSize() != this.inventory.getSize()) {
                final List<HumanEntity> viewers = this.inventory.getViewers();
                this.inventory.close();
                for (final HumanEntity viewer : viewers) {
                    this.open(viewer);
                }
            }
            else {
                this.inventory.update(this);
            }
        }
    }
    
    public void destroy() {
        if (this.inventory != null) {
            this.inventory.close();
            this.handler = null;
            this.inventory = null;
        }
        HandlerList.unregisterAll((Listener)this);
    }
    
    @EventHandler
    void onInventoryClose(final InventoryCloseEvent event) {
        if (this.inventory != null && this.inventory.isMenuInventory(event.getInventory()) && this.inventory.getViewers().size() == 0) {
            this.inventory = null;
        }
    }
    
    @EventHandler
    void onPluginDisable(final PluginDisableEvent event) {
        this.destroy();
    }
    
    @EventHandler(priority = EventPriority.LOWEST)
    void on(final InventoryClickEvent event) {
        if (this.inventory != null && this.inventory.isMenuInventory(event.getInventory())) {
            event.setCursor((ItemStack)null);
            event.setCancelled(true);
            event.setResult(Event.Result.DENY);
            final int slot = event.getRawSlot();
            if (slot >= 0 && slot < this.getSize() && this.options.containsKey(slot)) {
                final OptionClickEvent e = new OptionClickEvent((Player)event.getWhoClicked(), slot, this, this.options.get(slot));
                this.handler.onOptionClick(e);
                final Player p = (Player)event.getWhoClicked();
                new BukkitRunnable() {
                    public void run() {
                        if (e.willClose()) {
                            p.closeInventory();
                        }
                        if (e.willDestroy()) {
                            IconMenu.this.destroy();
                        }
                    }
                }.runTaskLater((Plugin)MyPetApi.getPlugin(), 0L);
            }
        }
    }
    
    @EventHandler(priority = EventPriority.MONITOR)
    void onMonitor(final InventoryClickEvent event) {
        if (this.inventory != null && this.inventory.isMenuInventory(event.getInventory())) {
            event.setCancelled(true);
            event.setResult(Event.Result.DENY);
        }
    }
    
    public class OptionClickEvent
    {
        private Player player;
        private int position;
        private IconMenuItem option;
        private boolean close;
        private boolean destroy;
        private IconMenu menu;
        
        public OptionClickEvent(final Player player, final int position, final IconMenu menu, final IconMenuItem option) {
            this.player = player;
            this.position = position;
            this.menu = menu;
            this.close = true;
            this.destroy = true;
            this.option = option;
        }
        
        public Player getPlayer() {
            return this.player;
        }
        
        public int getPosition() {
            return this.position;
        }
        
        public IconMenuItem getOption() {
            return this.option;
        }
        
        public IconMenu getMenu() {
            return this.menu;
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
