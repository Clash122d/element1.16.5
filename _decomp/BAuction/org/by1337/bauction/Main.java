// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.bauction;

import org.by1337.bmenu.menu.MenuSetting;
import org.by1337.bmenu.menu.Menu;
import org.bukkit.entity.Player;
import org.by1337.blib.command.argument.ArgumentMap;
import ru.elementcraft.commons.__libraries__.com.google.errorprone.annotations.CanIgnoreReturnValue;
import org.jetbrains.annotations.Nullable;
import java.util.Iterator;
import java.util.ArrayList;
import org.by1337.blib.command.CommandException;
import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.com.google.common.base.Joiner;
import org.jetbrains.annotations.NotNull;
import org.by1337.bauction.command.impl.ViewCommand;
import org.by1337.bauction.command.impl.SearchCmd;
import org.by1337.bauction.command.impl.SellCmd;
import org.by1337.bauction.command.impl.ParseNbtCmd;
import org.by1337.bauction.command.impl.ParseTagsCmd;
import org.by1337.bauction.command.impl.OpenCmd;
import org.by1337.bauction.command.impl.AddTagCmd;
import org.by1337.bauction.command.impl.StressCmd;
import org.by1337.bauction.command.impl.ClearCmd;
import org.by1337.bauction.command.impl.PingCmd;
import org.by1337.bauction.command.impl.RunCmd;
import org.by1337.bauction.command.impl.PushCmd;
import org.by1337.bauction.command.impl.ReloadCmd;
import org.by1337.blib.command.requires.Requires;
import org.by1337.blib.command.requires.RequiresPermission;
import org.by1337.bauction.config.adapter.AdapterBoost;
import org.by1337.bauction.config.adapter.AdapterCategory;
import org.by1337.blib.configuration.adapter.ClassAdapter;
import org.by1337.bauction.config.adapter.AdapterSortingType;
import org.by1337.blib.configuration.adapter.PrimitiveAdapter;
import org.by1337.blib.configuration.adapter.impl.primitive.AdapterEnum;
import org.by1337.bauction.util.threading.ThreadCreator;
import java.sql.SQLException;
import org.by1337.bauction.db.kernel.MysqlDb;
import org.by1337.bauction.util.time.TimeCounter;
import org.by1337.blib.configuration.YamlConfig;
import org.by1337.bauction.boost.Boost;
import org.by1337.bauction.util.auction.Category;
import org.bukkit.event.inventory.InventoryType;
import org.by1337.blib.configuration.adapter.AdapterRegistry;
import org.by1337.bauction.util.auction.Sorting;
import java.io.IOException;
import org.by1337.bauction.util.VersionChecker;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Collections;
import org.by1337.bauction.hook.econ.impl.BVaultHook;
import org.by1337.bauction.hook.econ.impl.PlayerPointsHook;
import org.by1337.bauction.hook.econ.impl.VaultHook;
import java.util.Objects;
import org.by1337.bauction.util.auction.TagUtil;
import org.bukkit.configuration.MemorySection;
import org.bukkit.configuration.file.YamlConfiguration;
import org.by1337.bauction.lang.Lang;
import org.by1337.blib.configuration.YamlContext;
import org.by1337.bauction.util.config.ConfigUtil;
import org.by1337.bauction.datafix.UpdateManager;
import org.by1337.bauction.menu.ViewShulkerMenu;
import org.by1337.bauction.menu.PlayerItemsView;
import org.by1337.bauction.menu.UnsoldItemsMenu;
import org.by1337.bauction.menu.ItemsForSaleMenu;
import org.by1337.bauction.menu.SelectCountMenu;
import org.by1337.bauction.menu.ItemViewerMenu;
import org.by1337.bmenu.menu.MenuProviderRegistry;
import org.by1337.bauction.menu.HomeMenu;
import org.bukkit.plugin.Plugin;
import org.by1337.bmenu.BMenuApi;
import java.io.File;
import org.by1337.bauction.assets.AssetsManager;
import org.by1337.bauction.logg.PluginLogger;
import org.by1337.bauction.util.Metrics;
import org.by1337.bauction.util.plugin.PluginEnablePipeline;
import org.by1337.bmenu.menu.MenuLoader;
import org.by1337.bauction.logg.FileLogger;
import org.by1337.bauction.event.EventManager;
import java.util.Set;
import org.by1337.bauction.util.config.DbCfg;
import org.by1337.bauction.util.id.UniqueNameGenerator;
import org.by1337.bauction.placeholder.PlaceholderHook;
import org.by1337.bauction.util.time.TimeUtil;
import org.by1337.bauction.search.TrieManager;
import org.by1337.bauction.hook.econ.EconomyHook;
import org.bukkit.command.CommandSender;
import org.by1337.blib.command.Command;
import org.by1337.bauction.db.kernel.FileDataBase;
import org.by1337.bauction.config.Config;
import org.by1337.blib.chat.util.Message;
import org.bukkit.plugin.java.JavaPlugin;

public final class Main extends JavaPlugin
{
    public static final boolean IS_RELEASE = true;
    private static Message message;
    private static Main instance;
    private static Config cfg;
    private static FileDataBase storage;
    private Command<CommandSender> command;
    private static EconomyHook econ;
    private static TrieManager trieManager;
    private static TimeUtil timeUtil;
    private PlaceholderHook placeholderHook;
    private static UniqueNameGenerator uniqueNameGenerator;
    private static DbCfg dbCfg;
    private static Set<String> blackList;
    private static EventManager eventManager;
    private FileLogger fileLogger;
    private MenuLoader menuLoader;
    private PluginEnablePipeline enablePipeline;
    private Metrics metrics;
    private PluginLogger pluginLogger;
    private static boolean DEBUG_MODE;
    private AssetsManager assetsManager;
    
    public void onLoad() {
        Main.instance = this;
        final File menus = new File(this.getDataFolder(), "menu");
        if (!menus.exists()) {
            menus.mkdirs();
            this.saveResource("menu/home.yml", true);
            this.saveResource("menu/confirmBuyItem.yml", true);
            this.saveResource("menu/confirmBuyCountItem.yml", true);
            this.saveResource("menu/selectCount.yml", true);
            this.saveResource("menu/itemForSale.yml", true);
            this.saveResource("menu/unsoldItems.yml", true);
            this.saveResource("menu/playerItemsView.yml", true);
            this.saveResource("menu/viewShulkerMenu.yml", true);
        }
        Main.message = new Message(this.getLogger());
        this.pluginLogger = new PluginLogger(new File(this.getDataFolder(), "pluginLogs"), this.getLogger());
        this.metrics = new Metrics(this, 20300);
        BMenuApi.setup(Main.message, (Plugin)this);
        MenuProviderRegistry.register("home", HomeMenu::new);
        MenuProviderRegistry.register("itemViewer", ItemViewerMenu::new);
        MenuProviderRegistry.register("selectCount", SelectCountMenu::new);
        MenuProviderRegistry.register("itemsForSale", ItemsForSaleMenu::new);
        MenuProviderRegistry.register("unsoldItems", UnsoldItemsMenu::new);
        MenuProviderRegistry.register("playerItemsView", PlayerItemsView::new);
        MenuProviderRegistry.register("viewShulker", ViewShulkerMenu::new);
        this.initEnablePipeline();
    }
    
    private void initEnablePipeline() {
        (this.enablePipeline = new PluginEnablePipeline((Plugin)this)).enable("checkUpdate", UpdateManager::checkUpdate);
        this.enablePipeline.enable("enable BMenuApi", BMenuApi::enable);
        this.enablePipeline.enable("load MenuLoader", () -> {
            new MenuLoader((Plugin)this, new File(this.getDataFolder(), "menu"), Main.DEBUG_MODE ? MenuLoader.ResourceLeakDetectorMode.PANIC : MenuLoader.ResourceLeakDetectorMode.DEFAULT);
            final MenuLoader menuLoader;
            (this.menuLoader = menuLoader).load();
            return;
        });
        this.enablePipeline.enable("load db cfg", () -> (Main.dbCfg = new DbCfg((YamlContext)ConfigUtil.load("dbCfg.yml"))).validate());
        this.enablePipeline.enable("registerAdapters", this::registerAdapters);
        this.enablePipeline.enable("load UniqueNameGenerator", () -> {
            final YamlConfig cfg = ConfigUtil.load("dbCfg.yml");
            int seed = cfg.getAsInteger("name-generator.last-seed");
            Main.uniqueNameGenerator = new UniqueNameGenerator(++seed);
            cfg.set("name-generator.last-seed", (Object)seed);
            cfg.save();
            return;
        });
        this.enablePipeline.enable("load cfg", () -> Main.cfg = new Config());
        this.enablePipeline.enable("load assetsManager", () -> this.assetsManager = new AssetsManager((Plugin)this, Main.cfg.getLang()));
        this.enablePipeline.enable("load lang", () -> Lang.load((Plugin)this, this.assetsManager));
        this.enablePipeline.enable("load logger", () -> {
            if (Main.cfg.isLogging()) {
                new FileLogger(new File(this.getDataFolder(), "logs"), (Plugin)this);
                final FileLogger fileLogger;
                this.fileLogger = fileLogger;
            }
            return;
        });
        this.enablePipeline.enable("load event manager", () -> {
            new EventManager(new YamlContext((MemorySection)YamlConfiguration.loadConfiguration(this.saveIfNotExist("listener.yml"))));
            final EventManager eventManager;
            Main.eventManager = eventManager;
            return;
        });
        this.enablePipeline.enable("load time util", () -> Main.timeUtil = new TimeUtil());
        this.enablePipeline.enable("load TrieManager", () -> {
            Main.trieManager = new TrieManager((Plugin)this, this.assetsManager);
            TagUtil.loadAliases((Plugin)this);
            return;
        });
        this.enablePipeline.enable("load econ", () -> {
            final String econType = Objects.requireNonNull(Main.cfg.getConfig().getAsString("economy"), "economy type not specified!");
            if (econType.equalsIgnoreCase("vault")) {
                Main.econ = new VaultHook();
            }
            else if (econType.equalsIgnoreCase("playerpoints")) {
                Main.econ = new PlayerPointsHook();
            }
            else if (econType.equalsIgnoreCase("bvault")) {
                Main.econ = new BVaultHook(Main.cfg.getConfig());
            }
            else {
                throw new IllegalStateException("The economy parameter has the wrong value! '" + econType + "'. Expected 'Vault' | 'PlayerPoints' | 'BVault'");
            }
            return;
        });
        this.enablePipeline.enable("load PAPI hook", () -> (this.placeholderHook = new PlaceholderHook()).register());
        this.enablePipeline.enable("load black list", () -> Main.blackList = new HashSet<String>(Main.cfg.getConfig().getList("black-list", (Class)String.class, (List)Collections.emptyList())));
        this.enablePipeline.enable("load db", this::loadDb);
        this.enablePipeline.enable("check version", VersionChecker::new);
        this.enablePipeline.enable("init commands", this::initCommand);
        this.enablePipeline.disable("disable PAPI hook", p -> p.isEnabled("load PAPI hook"), () -> this.placeholderHook.unregister());
        this.enablePipeline.disable("disable logger", p -> p.isEnabled("load logger"), () -> {
            if (this.fileLogger != null) {
                this.fileLogger.close();
            }
            return;
        });
        this.enablePipeline.disable("disable BMenuApi", p -> p.isEnabled("enable BMenuApi"), BMenuApi::disable);
        this.enablePipeline.disable("disable db", p -> p.isEnabled("load db"), () -> {
            try {
                Main.storage.save();
                Main.storage.close();
            }
            catch (final IOException e) {
                Main.message.error("failed to save db", (Throwable)e);
            }
            finally {
                Main.storage = null;
            }
            return;
        });
        this.enablePipeline.disable("unregisterAdapters", p -> p.isEnabled("registerAdapters"), () -> {
            AdapterRegistry.unregisterPrimitiveAdapter((Class)Sorting.SortingType.class);
            AdapterRegistry.unregisterPrimitiveAdapter((Class)InventoryType.class);
            AdapterRegistry.unregisterAdapter((Class)Sorting.class);
            AdapterRegistry.unregisterAdapter((Class)Category.class);
            AdapterRegistry.unregisterAdapter((Class)Boost.class);
        });
    }
    
    public void onEnable() {
        this.enablePipeline.onEnable();
    }
    
    public void onDisable() {
        this.enablePipeline.onDisable();
        if (this.pluginLogger != null) {
            this.pluginLogger.close();
        }
    }
    
    public static void debug(final String s, final Object... objects) {
        if (Main.DEBUG_MODE) {
            Main.message.log("[DEBUG] " + s, objects);
        }
        else {
            Main.instance.pluginLogger.log(String.format("[DEBUG] " + s, objects));
        }
    }
    
    public void loadDb() {
        if (Main.storage != null) {
            throw new IllegalStateException("data base already loaded!");
        }
        if (Main.dbCfg.getDbType() == DbCfg.DbType.MYSQL) {
            ThreadCreator.createThreadWithName("bauc Mysql Db loader", () -> {
                final TimeCounter timeCounter = new TimeCounter();
                try {
                    (Main.storage = new MysqlDb(Main.cfg.getCategoryMap(), Main.cfg.getSortingMap(), Main.dbCfg)).load();
                }
                catch (final IOException | SQLException e) {
                    Main.message.error("failed to load db!", (Throwable)e);
                    Main.instance.getServer().getPluginManager().disablePlugin((Plugin)Main.instance);
                }
                Main.message.log(Lang.getMessage("successful_loading"), new Object[] { Main.storage.getSellItemsSize(), timeCounter.getTime() });
                this.getCommand("bauc").setTabCompleter(this::onTabComplete0);
                this.getCommand("bauc").setExecutor(this::onCommand0);
            }).start();
        }
        else {
            ThreadCreator.createThreadWithName("bauc File Db loader", () -> {
                final TimeCounter timeCounter2 = new TimeCounter();
                Main.storage = new FileDataBase(Main.cfg.getCategoryMap(), Main.cfg.getSortingMap());
                try {
                    Main.storage.load();
                }
                catch (final IOException e2) {
                    Main.message.error("failed to load db!", (Throwable)e2);
                    Main.instance.getServer().getPluginManager().disablePlugin((Plugin)Main.instance);
                }
                Main.message.log(Lang.getMessage("successful_loading"), new Object[] { Main.storage.getSellItemsSize(), timeCounter2.getTime() });
                this.getCommand("bauc").setTabCompleter(this::onTabComplete0);
                this.getCommand("bauc").setExecutor(this::onCommand0);
            }).start();
        }
    }
    
    private void registerAdapters() {
        AdapterRegistry.registerPrimitiveAdapter((Class)Sorting.SortingType.class, (PrimitiveAdapter)new AdapterEnum((Class)Sorting.SortingType.class));
        AdapterRegistry.registerPrimitiveAdapter((Class)InventoryType.class, (PrimitiveAdapter)new AdapterEnum((Class)InventoryType.class));
        AdapterRegistry.registerAdapter((Class)Sorting.class, (ClassAdapter)new AdapterSortingType());
        AdapterRegistry.registerAdapter((Class)Category.class, (ClassAdapter)new AdapterCategory());
        AdapterRegistry.registerAdapter((Class)Boost.class, (ClassAdapter)new AdapterBoost());
    }
    
    public void fullReload() {
        this.enablePipeline.reload();
    }
    
    public DbCfg getDbCfg() {
        return Main.dbCfg;
    }
    
    public static UniqueNameGenerator getUniqueNameGenerator() {
        return Main.uniqueNameGenerator;
    }
    
    public static Message getMessage() {
        return Main.message;
    }
    
    public static Plugin getInstance() {
        return (Plugin)Main.instance;
    }
    
    public static Config getCfg() {
        return Main.cfg;
    }
    
    public static FileDataBase getStorage() {
        return Main.storage;
    }
    
    public static EconomyHook getEcon() {
        return Main.econ;
    }
    
    public static TimeUtil getTimeUtil() {
        return Main.timeUtil;
    }
    
    private void initCommand() {
        this.command = (Command<CommandSender>)new Command("bauc").requires((Requires)new RequiresPermission("bauc.use")).addSubCommand((Command)new ReloadCmd("reload")).addSubCommand(new Command("admin").requires((Requires)new RequiresPermission("bauc.admin")).addSubCommand(new Command("debug").requires((Requires)new RequiresPermission("bauc.admin.debug")).addSubCommand((Command)new PushCmd("push")).addSubCommand((Command)new RunCmd("run")).addSubCommand((Command)new PingCmd("ping")).addSubCommand((Command)new ClearCmd("clear")).addSubCommand((Command)new StressCmd("stress"))).addSubCommand((Command)new AddTagCmd("addTag")).addSubCommand((Command)new OpenCmd("open", this.menuLoader, Main.cfg.getHomeMenu())).addSubCommand(new Command("parse").requires((Requires)new RequiresPermission("bauc.parse")).addSubCommand((Command)new ParseTagsCmd("tags")).addSubCommand((Command)new ParseNbtCmd("nbt")))).addSubCommand((Command)new SellCmd("sell")).addSubCommand((Command)new SearchCmd("search", this.menuLoader, Main.cfg.getHomeMenu())).addSubCommand((Command)new ViewCommand("player", this.menuLoader, Main.cfg.getPlayerItemsViewMenu())).executor((sender, args) -> {
            if (sender instanceof final Player player) {
                final MenuSetting menu = this.menuLoader.getMenu(Main.cfg.getHomeMenu());
                Objects.requireNonNull(menu, "Menu " + Main.cfg.getHomeMenu() + " not found!");
                menu.create(player, null).open();
                return;
            }
            throw new CommandException(Lang.getMessage("must_be_player"));
        });
    }
    
    private boolean onCommand0(@NotNull final CommandSender sender, @NotNull final org.bukkit.command.Command cmd, @NotNull final String label, @NotNull String[] args) {
        debug("%s use command %s %s", sender, label, Joiner.on(" ").join((Object[])args));
        try {
            if (args.length > 0 && args[0].equals("search")) {
                final String last = Arrays.stream(args).skip(1L).reduce("", (a, b) -> a + " " + b).trim().replace(' ', '_');
                args = new String[] { "search", last };
            }
            this.command.process((Object)sender, args);
            return true;
        }
        catch (final CommandException e) {
            Main.message.sendMsg(sender, e.getLocalizedMessage());
        }
        catch (final Throwable t) {
            Main.message.error("An error occurred while executing the command", t);
        }
        return true;
    }
    
    @Nullable
    private List<String> onTabComplete0(@NotNull final CommandSender sender, @NotNull final org.bukkit.command.Command cmd, @NotNull final String alias, @NotNull final String[] args) {
        try {
            if (!args[0].equals("search") || !sender.hasPermission("bauc.search")) {
                return this.command.getTabCompleter((Object)sender, args);
            }
            String last = Arrays.stream(args).skip(1L).reduce("", (a, b) -> a + " " + b).trim().replace(' ', '_');
            String s = null;
            if (last.isEmpty()) {
                return Main.trieManager.getTrie().getAllKeysWithPrefix("\u0430", 30).stream().map(s -> s.replace("_", " ")).toList();
            }
            if (args[args.length - 1].isEmpty()) {
                last = last;
            }
            final List<String> rawTab = Main.trieManager.getTrie().getAllKeysWithPrefix(last, 30);
            final List<String> result = new ArrayList<String>();
            final int lastSpace = last.lastIndexOf("_");
            if (lastSpace != -1) {
                final Iterator<String> iterator = rawTab.iterator();
                while (iterator.hasNext()) {
                    s = iterator.next();
                    result.add(s.substring(lastSpace + 1).replace("_", " "));
                }
                return result;
            }
            return rawTab.stream().map(s -> s.replace("_", " ")).toList();
        }
        catch (final Throwable t) {
            Main.message.error("An error occurred while executing getTabCompleter. Input '%s'", t, new Object[] { Joiner.on(" ").join((Object[])args) });
            return Collections.emptyList();
        }
    }
    
    @CanIgnoreReturnValue
    public File saveIfNotExist(String path) {
        path = path.replace('\\', '/');
        if (path.startsWith("/")) {
            path = path.substring(1);
        }
        final File f = new File(this.getDataFolder(), path);
        if (!f.exists()) {
            this.saveResource(path, false);
        }
        return f;
    }
    
    public static String getServerId() {
        return (Main.dbCfg == null) ? "unknown" : Main.dbCfg.getServerId();
    }
    
    public static Set<String> getBlackList() {
        return Main.blackList;
    }
    
    public Command<CommandSender> getCommand() {
        return this.command;
    }
    
    public static TrieManager getTrieManager() {
        return Main.trieManager;
    }
    
    public PlaceholderHook getPlaceholderHook() {
        return this.placeholderHook;
    }
    
    public static EventManager getEventManager() {
        return Main.eventManager;
    }
    
    static {
        Main.blackList = new HashSet<String>();
        Main.DEBUG_MODE = false;
    }
}
