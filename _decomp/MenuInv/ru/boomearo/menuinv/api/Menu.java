// 
// Decompiled by Procyon v0.6.0
// 

package ru.boomearo.menuinv.api;

import java.util.HashMap;
import ru.boomearo.menuinv.api.session.InventorySessionImpl;
import ru.boomearo.menuinv.api.session.InventorySession;
import com.google.common.base.Preconditions;
import org.bukkit.inventory.InventoryHolder;
import java.util.Iterator;
import org.bukkit.entity.Player;
import org.bukkit.Bukkit;
import org.bukkit.event.HandlerList;
import org.bukkit.event.Listener;
import ru.boomearo.menuinv.task.MenuUpdaterTask;
import ru.boomearo.menuinv.listeners.InventoryListener;
import org.bukkit.scheduler.BukkitTask;
import org.bukkit.plugin.Plugin;
import java.util.Map;

public final class Menu
{
    private static final Map<Class<? extends Plugin>, PluginTemplatePagesImpl> MENU_BY_PLUGIN;
    private static Plugin plugin;
    private static BukkitTask updaterTask;
    private static InventoryListener inventoryListener;
    
    public static void initMenu(final Plugin plugin) {
        if (Menu.plugin != null) {
            throw new IllegalStateException("API is already initialized by " + Menu.plugin.getName());
        }
        Menu.plugin = plugin;
        Menu.updaterTask = new MenuUpdaterTask().runTaskTimer(plugin, 1L, 1L);
        Menu.inventoryListener = new InventoryListener();
        plugin.getServer().getPluginManager().registerEvents((Listener)Menu.inventoryListener, plugin);
    }
    
    public static void unloadMenu(final Plugin plugin) {
        if (Menu.plugin != plugin) {
            throw new IllegalStateException("API is already unloaded or provided plugin is incorrect");
        }
        if (Menu.inventoryListener != null) {
            HandlerList.unregisterAll((Listener)Menu.inventoryListener);
            Menu.inventoryListener = null;
        }
        if (Menu.updaterTask != null) {
            Menu.updaterTask.cancel();
            Menu.updaterTask = null;
        }
        for (final Player player : Bukkit.getOnlinePlayers()) {
            final InventoryHolder holder = player.getOpenInventory().getTopInventory().getHolder();
            if (holder instanceof MenuInventoryHolder) {
                final MenuInventoryHolder mih = (MenuInventoryHolder)holder;
                final InventoryPageImpl page = mih.getPage();
                page.close(true);
            }
        }
    }
    
    public static PluginTemplatePages registerPages(final Plugin plugin) {
        Preconditions.checkArgument(plugin != null, (Object)"plugin is null!");
        final PluginTemplatePagesImpl tmp = Menu.MENU_BY_PLUGIN.get(plugin.getClass());
        if (tmp != null) {
            return tmp;
        }
        final PluginTemplatePagesImpl pages = new PluginTemplatePagesImpl(Menu.plugin, plugin);
        Menu.MENU_BY_PLUGIN.put(plugin.getClass(), pages);
        plugin.getLogger().info("Registered PluginTemplatePages for " + plugin.getName());
        return pages;
    }
    
    public static void unregisterPages(final Plugin plugin) {
        Preconditions.checkArgument(plugin != null, (Object)"plugin is null!");
        final PluginTemplatePagesImpl tmp = Menu.MENU_BY_PLUGIN.get(plugin.getClass());
        if (tmp == null) {
            return;
        }
        Menu.MENU_BY_PLUGIN.remove(plugin.getClass());
        for (final Player player : Bukkit.getOnlinePlayers()) {
            final InventoryHolder holder = player.getOpenInventory().getTopInventory().getHolder();
            if (holder instanceof MenuInventoryHolder) {
                final MenuInventoryHolder mih = (MenuInventoryHolder)holder;
                final InventoryPageImpl page = mih.getPage();
                if (!page.getTemplatePage().getPluginTemplatePages().getPlugin().getName().equals(plugin.getName())) {
                    continue;
                }
                page.close(true);
            }
        }
        plugin.getLogger().info("Unregistered PluginTemplatePages for " + plugin.getName());
    }
    
    public static InventoryPage open(final PluginPage pluginPage, final Player player) {
        return open(pluginPage, player, null);
    }
    
    public static InventoryPage open(final PluginPage pluginPage, final Player player, final InventorySession session) {
        final InventoryPage inventoryPage = create(pluginPage, player, session);
        Bukkit.getScheduler().runTask(Menu.plugin, () -> {
            try {
                player.openInventory(inventoryPage.getInventory());
            }
            catch (final Throwable e) {
                e.printStackTrace();
            }
            return;
        });
        return inventoryPage;
    }
    
    public static InventoryPage openNow(final PluginPage pluginPage, final Player player) {
        return openNow(pluginPage, player, null);
    }
    
    public static InventoryPage openNow(final PluginPage pluginPage, final Player player, final InventorySession session) {
        final InventoryPage inventoryPage = create(pluginPage, player, session);
        player.openInventory(inventoryPage.getInventory());
        return inventoryPage;
    }
    
    public static InventoryPage create(final PluginPage pluginPage, final Player player) {
        return create(pluginPage, player, null);
    }
    
    public static InventoryPage create(final PluginPage pluginPage, final Player player, InventorySession session) {
        Preconditions.checkArgument(pluginPage != null, (Object)"pluginPage is null!");
        Preconditions.checkArgument(player != null, (Object)"player is null!");
        final Plugin plugin = pluginPage.getPlugin();
        final String page = pluginPage.getPage();
        final PluginTemplatePagesImpl pp = Menu.MENU_BY_PLUGIN.get(plugin.getClass());
        if (pp == null) {
            throw new IllegalStateException("Plugin '" + plugin.getName() + "' not registered pages yet!");
        }
        final TemplatePageImpl templatePage = pp.getTemplatePage(page);
        if (templatePage == null) {
            throw new IllegalStateException("Plugin '" + plugin.getName() + "' not registered '" + page + "' page yet!");
        }
        if (session == null) {
            session = new InventorySessionImpl();
        }
        session.setCurrentPage(pluginPage);
        final InventoryPageImpl newPage = templatePage.createNewInventoryPage(player, session);
        newPage.updateOnCreate();
        return newPage;
    }
    
    private Menu() {
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }
    
    static {
        MENU_BY_PLUGIN = new HashMap<Class<? extends Plugin>, PluginTemplatePagesImpl>();
        Menu.plugin = null;
        Menu.updaterTask = null;
        Menu.inventoryListener = null;
    }
}
