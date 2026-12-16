// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.menu;

import org.bukkit.inventory.meta.ItemMeta;
import java.util.List;
import java.util.ArrayList;
import com.extendedclip.deluxemenus.utils.StringUtils;
import org.bukkit.scheduler.BukkitRunnable;
import org.bukkit.plugin.Plugin;
import org.bukkit.inventory.ItemStack;
import java.util.TreeMap;
import java.util.HashSet;
import com.extendedclip.deluxemenus.DeluxeMenus;
import org.bukkit.Bukkit;
import org.bukkit.OfflinePlayer;
import me.clip.placeholderapi.PlaceholderAPI;
import java.util.Iterator;
import java.util.Map;
import org.bukkit.inventory.Inventory;
import org.bukkit.scheduler.BukkitTask;
import java.util.Set;
import org.bukkit.entity.Player;
import org.bukkit.inventory.InventoryHolder;

public class MenuHolder implements InventoryHolder
{
    private final Player viewer;
    private Player placeholderPlayer;
    private String menuName;
    private Set<MenuItem> activeItems;
    private BukkitTask updateTask;
    private Inventory inventory;
    private boolean updating;
    private Map<String, String> typedArgs;
    
    public MenuHolder(final Player viewer) {
        this.updateTask = null;
        this.viewer = viewer;
    }
    
    public MenuHolder(final Player viewer, final String menuName, final Set<MenuItem> activeItems, final Inventory inventory) {
        this.updateTask = null;
        this.viewer = viewer;
        this.menuName = menuName;
        this.activeItems = activeItems;
        this.inventory = inventory;
    }
    
    public String getViewerName() {
        return this.viewer.getName();
    }
    
    public BukkitTask getUpdateTask() {
        return this.updateTask;
    }
    
    public Player getViewer() {
        return this.viewer;
    }
    
    public String getMenuName() {
        return this.menuName;
    }
    
    public void setMenuName(final String menuName) {
        this.menuName = menuName;
    }
    
    public Set<MenuItem> getActiveItems() {
        return this.activeItems;
    }
    
    public void setActiveItems(final Set<MenuItem> items) {
        this.activeItems = items;
    }
    
    public MenuHolder getHolder() {
        return this;
    }
    
    public MenuItem getItem(final int slot) {
        for (final MenuItem item : this.activeItems) {
            if (item.getSlot() == slot) {
                return item;
            }
        }
        return null;
    }
    
    public Menu getMenu() {
        return Menu.getMenu(this.menuName);
    }
    
    public String setPlaceholders(String string) {
        if (this.typedArgs == null || this.typedArgs.isEmpty()) {
            if (this.placeholderPlayer != null) {
                return PlaceholderAPI.setPlaceholders((OfflinePlayer)this.placeholderPlayer, string);
            }
            return (this.getViewer() == null) ? string : PlaceholderAPI.setPlaceholders((OfflinePlayer)this.getViewer(), string);
        }
        else {
            for (Map.Entry<String, String> entry : this.typedArgs.entrySet()) {
                string = string.replace("{" + (String)entry.getKey(), (CharSequence)entry.getValue());
            }
            if (this.placeholderPlayer != null) {
                return PlaceholderAPI.setPlaceholders((OfflinePlayer)this.placeholderPlayer, string);
            }
            return (this.getViewer() == null) ? string : PlaceholderAPI.setPlaceholders((OfflinePlayer)this.getViewer(), string);
        }
    }
    
    public String setArguments(String string) {
        if (this.typedArgs == null || this.typedArgs.isEmpty()) {
            return string;
        }
        for (Map.Entry<String, String> entry : this.typedArgs.entrySet()) {
            string = string.replace("{" + (String)entry.getKey(), (CharSequence)entry.getValue());
        }
        return string;
    }
    
    public void refreshMenu() {
        final Menu menu = this.getMenu();
        if (menu == null || menu.getMenuItems() == null || menu.getMenuItems().size() <= 0) {
            return;
        }
        this.setUpdating(true);
        this.stopPlaceholderUpdate();
        Bukkit.getScheduler().runTaskAsynchronously((Plugin)DeluxeMenus.getInstance(), () -> {
            final HashSet active = new HashSet<MenuItem>();
            for (int i = 0; i < this.getInventory().getSize(); ++i) {
                final TreeMap<Integer, MenuItem> e = menu.getMenuItems().get(i);
                if (e == null) {
                    this.getInventory().setItem(i, (ItemStack)null);
                }
                else {
                    boolean m = false;
                    e.values().iterator();
                    final Iterator iterator;
                    while (iterator.hasNext()) {
                        final MenuItem item = iterator.next();
                        if (item.hasViewRequirement()) {
                            if (item.getViewRequirements().evaluate(this)) {
                                m = true;
                                active.add(item);
                                break;
                            }
                            else {
                                continue;
                            }
                        }
                        else {
                            m = true;
                            active.add(item);
                            break;
                        }
                    }
                    if (!m) {
                        this.getInventory().setItem(i, (ItemStack)null);
                    }
                }
            }
            if (active.isEmpty()) {
                Menu.closeMenu(this.getViewer(), true);
            }
            Bukkit.getScheduler().runTask((Plugin)DeluxeMenus.getInstance(), () -> {
                boolean update = false;
                active.iterator();
                final Iterator iterator2;
                while (iterator2.hasNext()) {
                    final MenuItem item2 = iterator2.next();
                    final ItemStack iStack = item2.getItemStack(this);
                    final int slot = item2.getSlot();
                    if (slot >= menu.getSize()) {
                        continue;
                    }
                    else {
                        if (item2.updatePlaceholders()) {
                            update = true;
                        }
                        this.getInventory().setItem(item2.getSlot(), iStack);
                    }
                }
                this.setActiveItems(active);
                if (update) {
                    this.startUpdatePlaceholdersTask();
                }
                this.setUpdating(false);
            });
        });
    }
    
    public void stopPlaceholderUpdate() {
        if (this.updateTask != null) {
            try {
                this.updateTask.cancel();
            }
            catch (final Exception ex) {}
            this.updateTask = null;
        }
    }
    
    public void startUpdatePlaceholdersTask() {
        if (this.updateTask != null) {
            this.stopPlaceholderUpdate();
        }
        this.updateTask = new BukkitRunnable() {
            public void run() {
                if (MenuHolder.this.updating) {
                    return;
                }
                final Set<MenuItem> items = MenuHolder.this.getActiveItems();
                if (items == null) {
                    return;
                }
                for (MenuItem item : items) {
                    if (item.updatePlaceholders()) {
                        final ItemStack i = MenuHolder.this.inventory.getItem(item.getSlot());
                        if (i == null) {
                            continue;
                        }
                        int amt = i.getAmount();
                        if (item.getConfigDynamicAmount() != null) {
                            try {
                                amt = Integer.parseInt(MenuHolder.this.setPlaceholders(item.getConfigDynamicAmount()));
                                if (amt <= 0) {
                                    amt = 1;
                                }
                            }
                            catch (final Exception exception) {
                                DeluxeMenus.printStacktrace("Something went wrong while updating item in slot " + item.getSlot() + ". Invalid dynamic amount: " + MenuHolder.this.setPlaceholders(item.getConfigDynamicAmount()), (Throwable)exception);
                            }
                        }
                        final ItemMeta meta = i.getItemMeta();
                        if (item.displayNameHasPlaceholders()) {
                            meta.setDisplayName(StringUtils.color(MenuHolder.this.setPlaceholders(item.getConfigDisplayName())));
                        }
                        if (item.loreHasPlaceholders()) {
                            final List<String> updated = new ArrayList<String>();
                            for (final String line : item.getConfigLore()) {
                                updated.add(StringUtils.color(MenuHolder.this.setPlaceholders(line)));
                            }
                            meta.setLore((List)updated);
                        }
                        i.setItemMeta(meta);
                        i.setAmount(amt);
                    }
                }
            }
        }.runTaskTimerAsynchronously((Plugin)DeluxeMenus.getInstance(), 20L, 20L * Menu.getMenu(this.menuName).getUpdateInterval());
    }
    
    public boolean isUpdating() {
        return this.updating;
    }
    
    public void setUpdating(final boolean updating) {
        this.updating = updating;
    }
    
    public Inventory getInventory() {
        return this.inventory;
    }
    
    public void setInventory(final Inventory i) {
        this.inventory = i;
    }
    
    public Map<String, String> getTypedArgs() {
        return this.typedArgs;
    }
    
    public void setTypedArgs(final Map<String, String> typedArgs) {
        this.typedArgs = typedArgs;
    }
    
    public void setPlaceholderPlayer(final Player placeholderPlayer) {
        this.placeholderPlayer = placeholderPlayer;
    }
    
    public Player getPlaceholderPlayer() {
        return this.placeholderPlayer;
    }
}
