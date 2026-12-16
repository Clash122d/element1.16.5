// 
// Decompiled by Procyon v0.6.0
// 

package ru.boomearo.menuinv.example;

import org.bukkit.event.inventory.ClickType;
import ru.boomearo.menuinv.api.icon.ItemIcon;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemFlag;
import org.bukkit.inventory.meta.ItemMeta;
import ru.boomearo.menuinv.api.frames.PagedIcons;
import java.util.concurrent.ExecutorService;
import java.util.Collections;
import java.util.concurrent.ThreadLocalRandom;
import ru.boomearo.menuinv.api.frames.AsyncPagedIconsBuilder;
import ru.boomearo.menuinv.api.frames.PagedElementBuilder;
import ru.boomearo.menuinv.api.Delayable;
import ru.boomearo.menuinv.api.InventoryPage;
import ru.boomearo.menuinv.api.InfinityUpdateDelay;
import java.time.Duration;
import ru.boomearo.menuinv.api.icon.AsyncIconBuilder;
import java.util.Random;
import ru.boomearo.menuinv.api.icon.IconHandler;
import java.util.ArrayList;
import ru.boomearo.menuinv.api.frames.PagedIconsBuilder;
import ru.boomearo.menuinv.api.icon.scrolls.ScrollType;
import ru.boomearo.menuinv.api.icon.scrolls.ScrollIconBuilder;
import ru.boomearo.menuinv.api.icon.ElementBuilder;
import org.bukkit.inventory.ItemStack;
import ru.boomearo.menuinv.api.icon.IconBuilder;
import ru.boomearo.menuinv.api.MenuType;
import ru.boomearo.menuinv.api.PluginPage;
import ru.boomearo.menuinv.api.Menu;
import java.util.concurrent.Executors;
import com.google.common.util.concurrent.ThreadFactoryBuilder;
import java.util.logging.Level;
import org.bukkit.event.Listener;
import java.io.File;
import org.bukkit.plugin.Plugin;
import org.bukkit.Material;
import java.util.List;

public class ExampleMenuManager
{
    private static final List<Material> MATERIALS;
    
    public static void setup(final Plugin plugin) {
        final File configFile = new File(plugin.getDataFolder() + File.separator + "config.yml");
        if (!configFile.exists()) {
            plugin.getLogger().info("Config not found, creating a new one...");
            plugin.saveDefaultConfig();
        }
        try {
            if (plugin.getConfig().getBoolean("debug")) {
                plugin.getLogger().warning("Debug mode activated!");
                setupMenu(plugin);
                plugin.getServer().getPluginManager().registerEvents((Listener)new ExampleListener(), plugin);
            }
        }
        catch (final Exception e) {
            plugin.getLogger().log(Level.SEVERE, "Failed to configure debug mode", e);
        }
    }
    
    private static void setupMenu(final Plugin plugin) {
        final ExecutorService executorService = Executors.newFixedThreadPool(2, new ThreadFactoryBuilder().setNameFormat("exampleMenu-%d").build());
        Menu.registerPages(plugin).createTemplatePage(ExampleMenuPage.MAIN).setMenuType(MenuType.CHEST_9X6).setInventoryCloseHandler((inventoryPage, player) -> player.sendMessage("Inventory closed!")).setInventoryTitle(inventoryPage -> {
            final PagedIcons piExample1 = inventoryPage.getListedIconsItems("example");
            final PagedIcons piExample2 = inventoryPage.getListedIconsItems("example2");
            return "example: " + piExample1.getCurrentPage() + "/" + piExample1.getMaxPage() + " ||| " + piExample2.getCurrentPage() + "/" + piExample2.getMaxPage();
        }).setIcon(1, new IconBuilder().setIconClick((inventoryPage, icon, player, type) -> Menu.open(ExampleMenuPage.OTHER, player, inventoryPage.getSession())).setIconUpdate((consume, player) -> new ItemStack(Material.STONE, 1))).setIcon(3, new IconBuilder().setIconClick((inventoryPage, icon, player, type) -> {
            final ExampleSession ts = (ExampleSession)inventoryPage.getSession();
            final List<ItemStack> items = ts.getItems();
            if (items.isEmpty()) {
                return;
            }
            else {
                items.remove(items.size() - 1);
                inventoryPage.update(true);
                return;
            }
        }).setIconUpdate((inventoryPage, player) -> new ItemStack(Material.REDSTONE_ORE, 1))).setIcon(4, new IconBuilder().setIconClick((inventoryPage, icon, player, type) -> {
            final ExampleSession ts2 = (ExampleSession)inventoryPage.getSession();
            ts2.getItems().add(new ItemStack(Material.DIAMOND, 1));
            inventoryPage.update(true);
            return;
        }).setIconUpdate((inventoryPage, player) -> new ItemStack(Material.EMERALD_BLOCK, 1))).setStructure("# # # # # # # # #", "# . . . . . < > #", "1 . . . ? . 3 . #", "# . . . ? . . . #", "# . . . . . . . 4", "# # 2 # # # # # #").setIngredient('#', new IconBuilder().setIconUpdate((inventoryPage, player) -> new ItemStack(Material.TNT, 1))).setIngredient('?', new IconBuilder().setIconUpdate((inventoryPage, player) -> new ItemStack(Material.TNT, 1))).setIngredient('<', new ScrollIconBuilder().setName("example").setScrollType(ScrollType.PREVIOUSLY).setScrollVisibleUpdate((inventoryPage, player, scrollType, currentPage, maxPage) -> createScrollItems(scrollType, currentPage, maxPage))).setIngredient('>', new ScrollIconBuilder().setName("example").setScrollType(ScrollType.NEXT).setScrollVisibleUpdate((inventoryPage, player, scrollType, currentPage, maxPage) -> createScrollItems(scrollType, currentPage, maxPage))).setPagedIconsIngredients("example", '1', '2', new PagedIconsBuilder().setPagedItemsUpdate((inventoryPage, player) -> {
            final ArrayList<IconHandler> tmp = new ArrayList<IconHandler>();
            for (int i = 1; i <= new Random().nextInt(1000); ++i) {
                final int t = i;
                tmp.add(new AsyncIconBuilder().setExecutorService(executorService).setLoadedIcon(new IconBuilder().setUpdateDelay((data, force) -> Duration.ofSeconds(1L)).setIconUpdate((inventoryPage2, player2) -> {
                    try {
                        Thread.sleep(250L);
                    }
                    catch (final InterruptedException e) {
                        throw new RuntimeException(e);
                    }
                    final ItemStack itemStack = new ItemStack(Material.SIGN, t);
                    final ItemMeta itemMeta = itemStack.getItemMeta();
                    itemMeta.setDisplayName("Loaded data " + new Random().nextInt(64) + " for data type #" + t);
                    itemStack.setItemMeta(itemMeta);
                    return itemStack;
                }).setIconClick((inventoryPage2, icon, player2, clickType) -> player2.sendMessage("Data type #" + t + " was loaded!"))).setLoadingIcon(new IconBuilder().setIconUpdate((inventoryPage2, player2) -> {
                    final ItemStack itemStack2 = new ItemStack(Material.PAPER, t);
                    final ItemMeta itemMeta2 = itemStack2.getItemMeta();
                    itemMeta2.setDisplayName("TIME: " + System.currentTimeMillis() + ". Loading data with type #" + t + "...");
                    itemStack2.setItemMeta(itemMeta2);
                    return itemStack2;
                }).setIconClick((inventoryPage2, icon, player2, clickType) -> player2.sendMessage("Data type #" + t + " is loading..."))).build().create());
            }
            return tmp;
        }).setCacheHandler((page, force) -> Duration.ofSeconds(5L)).setUpdateDelay((Delayable<InventoryPage>)new InfinityUpdateDelay<InventoryPage>())).setPagedIconsIngredients("example2", '3', '4', new AsyncPagedIconsBuilder().setExecutorService(executorService).setLoadedPagedIcons(new PagedIconsBuilder().setPagedItemsUpdate((inventoryPage, player) -> {
            final ArrayList<IconHandler> tmp2 = new ArrayList<IconHandler>();
            for (int j = 1; j < 20; ++j) {
                final int finalI = j;
                tmp2.add(new IconBuilder().setIconUpdate((inventoryPage2, player2) -> {
                    final ItemStack itemStack3 = new ItemStack(Material.SIGN, finalI);
                    final ItemMeta itemMeta3 = itemStack3.getItemMeta();
                    itemMeta3.setDisplayName("Loaded data " + new Random().nextInt(64) + " for data type #" + finalI);
                    itemStack3.setItemMeta(itemMeta3);
                    return itemStack3;
                }).build().create());
            }
            try {
                Thread.sleep(2000L);
            }
            catch (final InterruptedException e2) {
                throw new RuntimeException(e2);
            }
            return tmp2;
        })).setLoadingPagedIcons(new PagedIconsBuilder().setPagedItemsUpdate((inventoryPage, player) -> {
            final ArrayList<IconHandler> tmp3 = new ArrayList<IconHandler>();
            tmp3.add(new IconBuilder().setIconUpdate((inventoryPage2, player2) -> {
                final ItemStack itemStack4 = new ItemStack(Material.PAPER, 1);
                final ItemMeta itemMeta4 = itemStack4.getItemMeta();
                itemMeta4.setDisplayName("Just loading holder!");
                itemStack4.setItemMeta(itemMeta4);
                return itemStack4;
            }).build().create());
            return tmp3;
        }))).setImmutableBackground(new IconBuilder().setIconUpdate((inventoryPage, player) -> new ItemStack(Material.COOKIE, 1)));
        Menu.registerPages(plugin).createTemplatePage(ExampleMenuPage.OTHER).setMenuType(MenuType.WORKBENCH).setGlobalUpdateDelay((data, force) -> Duration.ZERO).setInventoryTitle(inventoryPage -> "Hello2").setIcon(9, new IconBuilder().setIconClick((inventoryPage, icon, player, click) -> Menu.open(ExampleMenuPage.MAIN, player, inventoryPage.getSession())).setIconUpdate((inventoryPage, player) -> {
            final ItemStack item = new ItemStack((Material)ExampleMenuManager.MATERIALS.get(ThreadLocalRandom.current().nextInt(ExampleMenuManager.MATERIALS.size())), 1);
            final ItemMeta meta = item.getItemMeta();
            meta.setDisplayName("Hello@");
            meta.setLore((List)Collections.singletonList("Time: " + System.currentTimeMillis()));
            item.setItemMeta(meta);
            return item;
        }).setUpdateDelay((inventoryPage, force) -> Duration.ZERO)).setIcon(0, new IconBuilder().setIconUpdate((inventoryPage, player) -> {
            final ItemStack item2 = new ItemStack((Material)ExampleMenuManager.MATERIALS.get(ThreadLocalRandom.current().nextInt(ExampleMenuManager.MATERIALS.size())), 1);
            final ItemMeta meta2 = item2.getItemMeta();
            meta2.setDisplayName("Hello!");
            meta2.setLore((List)Collections.singletonList("Time2: " + System.currentTimeMillis()));
            item2.setItemMeta(meta2);
            return item2;
        }).setUpdateDelay((inventoryPage, force) -> {
            if (force) {
                return Duration.ZERO;
            }
            else {
                return Duration.ofMillis(500L);
            }
        })).setIcon(1, new IconBuilder().setIconClick((inventoryPage, icon, player, clickType) -> inventoryPage.close()).setIconUpdate((inventoryPage, player) -> {
            final ItemStack item3 = new ItemStack(Material.BARRIER, 1);
            final ItemMeta meta3 = item3.getItemMeta();
            meta3.setDisplayName("Close");
            meta3.setLore((List)Collections.singletonList("UwU"));
            item3.setItemMeta(meta3);
            return item3;
        })).setImmutableBackground(new IconBuilder().setIconUpdate((inventoryPage, player) -> new ItemStack(Material.COOKIE, 1)));
    }
    
    private static ItemStack createScrollItems(final ScrollType scrollType, final int currentPage, final int maxPage) {
        int amount;
        final int nextPage = amount = scrollType.getNextPage(currentPage);
        if (amount <= 0) {
            amount = 1;
        }
        if (amount > 64) {
            amount = 64;
        }
        final ItemStack item = new ItemStack(Material.PAPER, amount);
        final ItemMeta meta = item.getItemMeta();
        meta.setDisplayName("§6" + scrollType.name() + " §7[§c" + nextPage + "§7/§c" + maxPage + "§7]");
        meta.addItemFlags(ItemFlag.values());
        item.setItemMeta(meta);
        return item;
    }
    
    static {
        final List<Material> tmp = new ArrayList<Material>();
        for (final Material mat : Material.values()) {
            if (!mat.isBlock()) {
                tmp.add(mat);
            }
        }
        MATERIALS = tmp;
    }
}
