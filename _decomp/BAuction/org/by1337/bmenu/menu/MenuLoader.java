// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.bmenu.menu;

import org.bukkit.event.HandlerList;
import java.util.Set;
import org.jetbrains.annotations.Nullable;
import org.bukkit.inventory.PlayerInventory;
import org.bukkit.inventory.ItemStack;
import java.util.function.Predicate;
import org.bukkit.event.inventory.InventoryOpenEvent;
import org.bukkit.event.EventHandler;
import org.bukkit.entity.HumanEntity;
import org.bukkit.persistence.PersistentDataType;
import org.bukkit.entity.Player;
import org.bukkit.plugin.RegisteredListener;
import org.bukkit.event.inventory.InventoryCloseEvent;
import java.util.Collection;
import java.util.ArrayList;
import java.util.List;
import java.util.Iterator;
import org.by1337.bmenu.BMenuApi;
import org.bukkit.configuration.MemorySection;
import org.by1337.blib.configuration.YamlContext;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.Bukkit;
import java.util.HashMap;
import org.bukkit.scheduler.BukkitTask;
import java.io.File;
import org.bukkit.plugin.Plugin;
import org.by1337.blib.util.NameKey;
import java.util.Map;
import org.bukkit.event.Listener;
import java.io.Closeable;

public class MenuLoader implements Closeable, Listener
{
    private final Map<NameKey, MenuSetting> menus;
    private final Plugin plugin;
    private final File menuFolder;
    private final ResourceLeakDetectorMode resourceLeakDetectorMode;
    private final BukkitTask task;
    
    public MenuLoader(final Plugin plugin, final File menuFolder, final ResourceLeakDetectorMode resourceLeakDetectorMode) {
        this.menuFolder = menuFolder;
        this.menus = new HashMap<NameKey, MenuSetting>();
        this.plugin = plugin;
        this.resourceLeakDetectorMode = resourceLeakDetectorMode;
        if (resourceLeakDetectorMode.scanTime != -1L) {
            this.task = Bukkit.getScheduler().runTaskTimer(plugin, this::resourceLeakDetectorTick, resourceLeakDetectorMode.scanTime, resourceLeakDetectorMode.scanTime);
        }
        else {
            this.task = null;
        }
    }
    
    public MenuLoader(final Plugin plugin, final File menuFolder) {
        this(plugin, menuFolder, ResourceLeakDetectorMode.DEFAULT);
    }
    
    public void load() {
        this.menus.clear();
        for (final File file1 : this.getFiles(this.menuFolder)) {
            if (!file1.getName().endsWith(".yml")) {
                continue;
            }
            try {
                final YamlConfiguration cfg = new YamlConfiguration();
                cfg.load(file1);
                final YamlContext context = new YamlContext((MemorySection)cfg);
                final MenuSetting setting = MenuFactory.create(context, this);
                this.menus.put(setting.getId(), setting);
            }
            catch (final Throwable e) {
                BMenuApi.getMessage().error("Failed to load menu '%s'", e, new Object[] { file1.getPath() });
            }
        }
        Bukkit.getPluginManager().registerEvents((Listener)this, this.plugin);
    }
    
    private List<File> getFiles(final File folder) {
        final List<File> files = new ArrayList<File>();
        for (final File file : folder.listFiles()) {
            if (file.isDirectory()) {
                files.addAll(this.getFiles(file));
            }
            else {
                files.add(file);
            }
        }
        return files;
    }
    
    private void resourceLeakDetectorTick() {
        final RegisteredListener[] registeredListeners = InventoryCloseEvent.getHandlerList().getRegisteredListeners();
        for (int length = registeredListeners.length, i = 0; i < length; ++i) {
            final RegisteredListener listener = registeredListeners[i];
            final Listener listener2 = listener.getListener();
            if (listener2 instanceof final AsyncClickListener asyncClickListener) {
                final boolean isDifferentInventory = !asyncClickListener.getViewer().getOpenInventory().getTopInventory().equals(asyncClickListener.getInventory());
                final boolean isViewerOffline = !asyncClickListener.getViewer().isOnline();
                if (isDifferentInventory || isViewerOffline) {
                    BMenuApi.getMessage().error("[ResourceLeakDetector] Checking listener: " + String.valueOf(asyncClickListener) + ", TopInventory: " + String.valueOf(asyncClickListener.getViewer().getOpenInventory().getTopInventory()) + ", Listener Inventory: " + String.valueOf(asyncClickListener.getInventory()) + ", Is Different Inventory: " + isDifferentInventory + ", Is Viewer Offline: " + isViewerOffline);
                    asyncClickListener.close();
                    asyncClickListener.getViewer().closeInventory(InventoryCloseEvent.Reason.PLUGIN);
                }
            }
        }
    }
    
    @EventHandler
    public void on(final InventoryCloseEvent event) {
        final HumanEntity player2 = event.getPlayer();
        if (player2 instanceof final Player player) {
            this.removeAll(player, i -> i.hasItemMeta() && i.getItemMeta().getPersistentDataContainer().has(MenuItemBuilder.MENU_ITEM_KEY, PersistentDataType.INTEGER));
        }
    }
    
    @EventHandler
    public void on(final InventoryOpenEvent event) {
        final HumanEntity player2 = event.getPlayer();
        if (player2 instanceof final Player player) {
            this.removeAll(player, i -> i.hasItemMeta() && i.getItemMeta().getPersistentDataContainer().has(MenuItemBuilder.MENU_ITEM_KEY, PersistentDataType.INTEGER));
        }
    }
    
    public void removeAll(final Player player, final Predicate<ItemStack> filter) {
        final PlayerInventory inv = player.getInventory();
        for (int i = 0; i < inv.getSize(); ++i) {
            final ItemStack item = inv.getItem(i);
            if (item != null && filter.test(item)) {
                inv.setItem(i, (ItemStack)null);
            }
        }
    }
    
    @Nullable
    public MenuSetting getMenu(final String id) {
        return this.getMenu(new NameKey(id));
    }
    
    @Nullable
    public MenuSetting getMenu(final NameKey id) {
        return this.menus.get(id);
    }
    
    public Set<NameKey> getMenus() {
        return this.menus.keySet();
    }
    
    public Plugin getPlugin() {
        return this.plugin;
    }
    
    public File getMenuFolder() {
        return this.menuFolder;
    }
    
    @Override
    public void close() {
        if (this.task != null) {
            this.task.cancel();
        }
        HandlerList.unregisterAll((Listener)this);
    }
    
    public enum ResourceLeakDetectorMode
    {
        NONE(-1L), 
        DEFAULT(2000L), 
        PANIC(200L);
        
        private final long scanTime;
        
        private ResourceLeakDetectorMode(final long scanTime) {
            this.scanTime = scanTime;
        }
    }
}
