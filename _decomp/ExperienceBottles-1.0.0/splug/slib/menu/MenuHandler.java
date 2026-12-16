// 
// Decompiled by Procyon v0.6.0
// 

package splug.slib.menu;

import lombok.Generated;
import org.bukkit.entity.Player;
import splug.slib.commands.content.AbstractArgumentContent;
import splug.slib.commands.content.ArgumentContent;
import splug.slib.commands.samples.content.string.StringContent;
import splug.slib.commands.data.CommandData;
import splug.slib.commands.AbstractArgument;
import java.util.Iterator;
import org.bukkit.entity.HumanEntity;
import org.bukkit.event.EventHandler;
import org.bukkit.event.inventory.InventoryClickEvent;
import splug.slib.utils.cache.CacheMap;
import org.bukkit.plugin.Plugin;
import org.bukkit.Bukkit;
import org.bukkit.plugin.java.JavaPlugin;
import java.util.HashMap;
import org.bukkit.inventory.Inventory;
import java.util.Map;
import org.bukkit.event.Listener;

public class MenuHandler implements Listener
{
    private final Map<Inventory, AbstractMenu<?>> menusByInventory;
    private final Map<String, AbstractMenu<?>> menusByName;
    
    public MenuHandler() {
        this.menusByInventory = new HashMap<Inventory, AbstractMenu<?>>();
        this.menusByName = new HashMap<String, AbstractMenu<?>>();
    }
    
    public MenuHandler(final JavaPlugin plugin) {
        Bukkit.getPluginManager().registerEvents((Listener)this, (Plugin)plugin);
        this.menusByInventory = new HashMap<Inventory, AbstractMenu<?>>();
        this.menusByName = new HashMap<String, AbstractMenu<?>>();
    }
    
    public MenuHandler(final int size) {
        this.menusByInventory = new CacheMap<Inventory, AbstractMenu<?>>(size);
        this.menusByName = new CacheMap<String, AbstractMenu<?>>(size);
    }
    
    public MenuHandler(final JavaPlugin plugin, final int size) {
        Bukkit.getPluginManager().registerEvents((Listener)this, (Plugin)plugin);
        this.menusByInventory = new CacheMap<Inventory, AbstractMenu<?>>(size);
        this.menusByName = new CacheMap<String, AbstractMenu<?>>(size);
    }
    
    public void addMenu(final String menuKey, final AbstractMenu<?> menu) {
        this.menusByInventory.put(menu.getInventory(), menu);
        this.menusByName.put(menuKey, menu);
    }
    
    public void removeMenu(final String menuKey, final AbstractMenu<?> menu) {
        this.menusByName.remove(menuKey);
        this.menusByInventory.remove(menu.getInventory());
    }
    
    @EventHandler
    private void on(final InventoryClickEvent event) {
        this.handleClick(event);
    }
    
    public void handleClick(final InventoryClickEvent event) {
        final Inventory inventory = event.getWhoClicked().getOpenInventory().getTopInventory();
        if (!this.menusByInventory.containsKey(inventory)) {
            return;
        }
        if (!inventory.equals((Object)event.getClickedInventory())) {
            event.setCancelled(true);
            return;
        }
        this.menusByInventory.get(inventory).onClick(event);
    }
    
    public AbstractMenu<?> getMenu(final String menuKey) {
        return this.menusByName.get(menuKey);
    }
    
    public AbstractMenu<?> getMenu(final Inventory inventory) {
        return this.menusByInventory.get(inventory);
    }
    
    public void onDisable() {
        for (final Inventory inventory : this.menusByInventory.keySet()) {
            while (inventory.getViewers().iterator().hasNext()) {
                inventory.getViewers().iterator().next().closeInventory();
            }
        }
        this.menusByInventory.clear();
        this.menusByName.clear();
    }
    
    public <P extends JavaPlugin, T extends CommandData> void handleTabCompleter(final AbstractArgument<P, T> argument, final P plugin, final String perm) {
        argument.addContent(new StringContent<Object, T>(plugin, perm, this.menusByName.keySet()));
    }
    
    public <P extends JavaPlugin, T extends CommandData> void handleTabCompleter(final AbstractArgumentContent<P, T> content) {
        content.setArgs(this.menusByName.keySet());
    }
    
    public boolean openIfExists(final String menuKey, final Player player) {
        if (this.menusByName.containsKey(menuKey)) {
            this.menusByName.get(menuKey).openMenu(player);
            return true;
        }
        return false;
    }
    
    @Generated
    public Map<Inventory, AbstractMenu<?>> getMenusByInventory() {
        return this.menusByInventory;
    }
    
    @Generated
    public Map<String, AbstractMenu<?>> getMenusByName() {
        return this.menusByName;
    }
    
    @Generated
    @Override
    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof MenuHandler)) {
            return false;
        }
        final MenuHandler other = (MenuHandler)o;
        if (!other.canEqual(this)) {
            return false;
        }
        final Object this$menusByInventory = this.getMenusByInventory();
        final Object other$menusByInventory = other.getMenusByInventory();
        Label_0065: {
            if (this$menusByInventory == null) {
                if (other$menusByInventory == null) {
                    break Label_0065;
                }
            }
            else if (this$menusByInventory.equals(other$menusByInventory)) {
                break Label_0065;
            }
            return false;
        }
        final Object this$menusByName = this.getMenusByName();
        final Object other$menusByName = other.getMenusByName();
        if (this$menusByName == null) {
            if (other$menusByName == null) {
                return true;
            }
        }
        else if (this$menusByName.equals(other$menusByName)) {
            return true;
        }
        return false;
    }
    
    @Generated
    protected boolean canEqual(final Object other) {
        return other instanceof MenuHandler;
    }
    
    @Generated
    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        final Object $menusByInventory = this.getMenusByInventory();
        result = result * 59 + (($menusByInventory == null) ? 43 : $menusByInventory.hashCode());
        final Object $menusByName = this.getMenusByName();
        result = result * 59 + (($menusByName == null) ? 43 : $menusByName.hashCode());
        return result;
    }
    
    @Generated
    @Override
    public String toString() {
        return "MenuHandler(menusByInventory=" + String.valueOf(this.getMenusByInventory()) + ", menusByName=" + String.valueOf(this.getMenusByName());
    }
}
