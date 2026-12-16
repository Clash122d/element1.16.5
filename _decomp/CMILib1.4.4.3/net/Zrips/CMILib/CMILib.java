// 
// Decompiled by Procyon v0.6.0
// 

package net.Zrips.CMILib;

import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import net.Zrips.CMILib.Placeholders.PlaceholderAPIHook;
import org.bukkit.plugin.PluginManager;
import net.Zrips.CMILib.Items.ItemListener;
import net.Zrips.CMILib.Shadow.ShadowCommandListener;
import net.Zrips.CMILib.RawMessages.RawMessageListener;
import net.Zrips.CMILib.GUI.GUIListener;
import net.Zrips.CMILib.BossBar.BossBarListener;
import org.bukkit.plugin.Plugin;
import org.bukkit.event.Listener;
import net.Zrips.CMILib.Chat.ChatEditorListener;
import org.bukkit.command.TabCompleter;
import org.bukkit.command.CommandExecutor;
import java.util.Iterator;
import java.util.List;
import net.Zrips.CMILib.Messages.CMIMessages;
import org.bukkit.configuration.file.YamlConfiguration;
import java.util.Arrays;
import net.Zrips.CMILib.Version.Version;
import java.io.File;
import net.Zrips.CMILib.Skins.SkinManager;
import net.Zrips.CMILib.BossBar.BossBarManager;
import net.Zrips.CMILib.GUI.GUIManager;
import net.Zrips.CMILib.Logs.CMILogManager;
import net.Zrips.CMILib.Placeholders.Placeholder;
import net.Zrips.CMILib.commands.CommandsHandler;
import net.Zrips.CMILib.Items.ItemManager;
import net.Zrips.CMILib.Locale.Language;
import java.util.UUID;
import org.bukkit.plugin.java.JavaPlugin;

public class CMILib extends JavaPlugin
{
    private static final UUID ServerUUID;
    private static final UUID emptyUserUUID;
    private static final UUID fakeUserUUID;
    private static final String fakeUserName = "CMIFakeOperator";
    public static final String translationsFolderName = "Translations";
    public static final String itemsFolderName = "Items";
    private static CMILib instance;
    private boolean cmiPresent;
    private Reflections ref;
    private Language languageManager;
    private CMILibConfig config;
    private ItemManager itemManager;
    private TabComplete tab;
    private CommandsHandler cManager;
    private Placeholder Placeholder;
    private CMILogManager logManager;
    private GUIManager GUIManager;
    private BossBarManager BossBarManager;
    private SkinManager SkinManager;
    private boolean PlaceholderAPIEnabled;
    private int cmiLibResourceId;
    
    public CMILib() {
        this.cmiPresent = false;
        this.ref = null;
        this.languageManager = null;
        this.config = null;
        this.itemManager = null;
        this.tab = null;
        this.cManager = null;
        this.Placeholder = null;
        this.PlaceholderAPIEnabled = false;
        this.cmiLibResourceId = 87610;
    }
    
    public static CMILib getInstance() {
        return CMILib.instance;
    }
    
    public GUIManager getGUIManager() {
        if (this.GUIManager == null) {
            this.GUIManager = new GUIManager(this);
        }
        return this.GUIManager;
    }
    
    public BossBarManager getBossBarManager() {
        if (this.BossBarManager == null) {
            this.BossBarManager = new BossBarManager(this);
        }
        return this.BossBarManager;
    }
    
    public SkinManager getSkinManager() {
        if (this.SkinManager == null) {
            this.SkinManager = new SkinManager(this);
        }
        return this.SkinManager;
    }
    
    public CMILogManager getLogManager() {
        if (this.logManager == null) {
            this.logManager = new CMILogManager();
        }
        return this.logManager;
    }
    
    public Reflections getReflectionManager() {
        if (this.ref == null) {
            this.ref = new Reflections(this);
        }
        return this.ref;
    }
    
    public Language getLM() {
        if (this.languageManager == null) {
            (this.languageManager = new Language(this, CMILibConfig.lang)).reload();
        }
        return this.languageManager;
    }
    
    public CMILibConfig getConfigManager() {
        if (this.config == null) {
            this.config = new CMILibConfig(this);
        }
        return this.config;
    }
    
    public TabComplete getTab() {
        if (this.tab == null) {
            this.tab = new TabComplete(this);
        }
        return this.tab;
    }
    
    public ItemManager getItemManager() {
        if (this.itemManager == null) {
            this.itemManager = new ItemManager(getInstance());
        }
        return this.itemManager;
    }
    
    public CommandsHandler getCommandManager() {
        if (this.cManager == null) {
            this.cManager = new CommandsHandler(this);
        }
        return this.cManager;
    }
    
    private void cleanOldFiles() {
        final File folder = new File("plugins");
        if (!folder.isDirectory()) {
            return;
        }
        final Integer cmilibVersion = Version.convertVersion(this.getDescription().getVersion());
        for (final File one : folder.listFiles()) {
            if (one.isFile()) {
                if (one.getName().toLowerCase().startsWith("cmilib")) {
                    if (one.getName().toLowerCase().endsWith(".jar")) {
                        String version = one.getName().substring("cmilib".length());
                        version = version.substring(0, version.length() - 4);
                        if (version.length() >= 7) {
                            if (version.contains(".")) {
                                final Integer oldVersion = Version.convertVersion(version);
                                if (oldVersion != 0) {
                                    if (cmilibVersion > oldVersion) {
                                        try {
                                            one.delete();
                                        }
                                        catch (final Throwable e) {
                                            e.printStackTrace();
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
    
    public void defaultLocaleDownloader() {
        try {
            final List<String> lang = Arrays.asList("CN", "DE", "ES", "IT", "LT", "RU", "SK", "SL", "FR", "PL", "NO", "ZH", "TR", "CZ");
            String lr = null;
            boolean download = true;
            try {
                final File f = new File(this.getDataFolder(), "config.yml");
                if (f.isFile()) {
                    final YamlConfiguration conf = YamlConfiguration.loadConfiguration(f);
                    download = conf.getBoolean("LanguageDownload", true);
                }
            }
            catch (final Throwable e) {
                e.printStackTrace();
            }
            if (!download) {
                return;
            }
            for (final String one : lang) {
                final File file = new File(this.getDataFolder() + File.separator + "Translations", "Locale_" + one + ".yml");
                if (!file.isFile()) {
                    lr = one;
                }
            }
            final String flr = lr;
            for (final String one2 : lang) {
                final File file2 = new File(this.getDataFolder() + File.separator + "Translations", "Locale_" + one2 + ".yml");
                if (!file2.isFile()) {
                    final FileDownloader downloader = new FileDownloader() {
                        @Override
                        public void afterDownload() {
                            CMIMessages.consoleMessage("Downloaded Locale_" + one2 + ".yml file");
                            if (flr != null && one2.equalsIgnoreCase(flr)) {
                                CMILib.this.getConfigManager().reloadLanguage();
                            }
                        }
                    };
                    downloader.downloadUsingStream("https://raw.githubusercontent.com/Zrips/CMILib/master/Translations/Locale_" + one2 + ".yml", file2.getPath(), true);
                }
            }
        }
        catch (final Throwable e2) {
            e2.printStackTrace();
        }
    }
    
    public void defaultItemLocaleDownloader() {
        try {
            final List<String> lang = Arrays.asList("ES");
            String lr = null;
            for (final String one : lang) {
                final File file = new File(this.getDataFolder() + File.separator + "Translations" + File.separator + "Items", "items_" + one + ".yml");
                if (!file.isFile()) {
                    lr = one;
                }
            }
            final String flr = lr;
            for (final String one2 : lang) {
                final File file2 = new File(this.getDataFolder() + File.separator + "Translations" + File.separator + "Items", "items_" + one2 + ".yml");
                if (!file2.isFile()) {
                    final FileDownloader downloader = new FileDownloader() {
                        @Override
                        public void afterDownload() {
                            CMIMessages.consoleMessage("Downloaded items_" + one2 + ".yml file");
                            if (flr != null && one2.equalsIgnoreCase(flr)) {
                                CMILib.this.getConfigManager().reloadLanguage();
                            }
                        }
                    };
                    downloader.downloadUsingStream("https://raw.githubusercontent.com/Zrips/CMILib/master/Translations/Items/items_" + one2 + ".yml", file2.getPath(), true);
                }
            }
        }
        catch (final Throwable e) {
            e.printStackTrace();
        }
    }
    
    public void onEnable() {
        CMILib.instance = this;
        this.getItemManager().load();
        this.getConfigManager().load();
        this.getItemManager().loadLocale();
        final PluginManager pm = this.getServer().getPluginManager();
        this.defaultLocaleDownloader();
        this.defaultItemLocaleDownloader();
        if (CMILibConfig.autoUpdate && CMILibConfig.autoFileRemoval) {
            this.cleanOldFiles();
        }
        new updateChecker(this, this.cmiLibResourceId).getVersion(version -> {
            final Integer cmilibVersion = Version.convertVersion(this.getDescription().getVersion());
            final Integer cmilVersion = Version.convertVersion(version);
            if (cmilVersion > cmilibVersion) {
                if (!CMILibConfig.autoUpdate) {
                    CMIMessages.consoleMessage("&2New version of CMILib was detected. Please update it");
                }
                else {
                    new File(this.getDataFolder().getParent(), "CMILib" + version + ".jar");
                    final File file2;
                    final File file = file2;
                    if (!file.isFile()) {
                        final FileDownloader downloader = new FileDownloader() {
                            final /* synthetic */ String val$version;
                            
                            @Override
                            public void afterDownload() {
                                CMIMessages.consoleMessage("&2Downloaded CMILib" + this.val$version + " file");
                                final File dir = new File(CMILib.this.getDataFolder() + File.separator + "Libs");
                                if (dir.isDirectory()) {
                                    final File[] listFiles = dir.listFiles();
                                    final int length = listFiles.length;
                                    int i = 0;
                                    while (i < length) {
                                        final File one = listFiles[i];
                                        if (one.getName().contains("CMILib") && one.getName().endsWith(".jar")) {
                                            final File dest = new File(CMILib.this.getDataFolder().getParent(), one.getName());
                                            if (!dest.exists()) {
                                                one.renameTo(dest);
                                                break;
                                            }
                                            break;
                                        }
                                        else {
                                            ++i;
                                        }
                                    }
                                }
                                CMIMessages.consoleMessage("&2Please restart server for this to take full effect");
                            }
                            
                            @Override
                            public void failedDownload() {
                                CMIMessages.consoleMessage("&eThe attempt to automatically download CMILib has failed");
                                CMIMessages.consoleMessage("&eSome plugins might not work properly without the newest version");
                                CMIMessages.consoleMessage("&eYou can download it manually from: https://www.zrips.net/CMILib/CMILib" + this.val$version + ".jar");
                            }
                        };
                        downloader.downloadUsingStream("https://www.zrips.net/CMILib/CMILib" + version + ".jar", file.getPath(), false);
                    }
                }
            }
            return;
        });
        this.setupCMIAPI();
        this.setupPlaceHolderAPI();
        this.getCommand(CommandsHandler.getLabel()).setExecutor((CommandExecutor)this.getCommandManager());
        this.getCommand(CommandsHandler.getLabel()).setTabCompleter((TabCompleter)this.getTab());
        pm.registerEvents((Listener)new ChatEditorListener(this), (Plugin)this);
        pm.registerEvents((Listener)new BossBarListener(this), (Plugin)this);
        pm.registerEvents((Listener)new GUIListener(this), (Plugin)this);
        pm.registerEvents((Listener)new RawMessageListener(), (Plugin)this);
        pm.registerEvents((Listener)new ShadowCommandListener(), (Plugin)this);
        pm.registerEvents((Listener)new ItemListener(), (Plugin)this);
        this.getCommandManager().fillCommands();
        this.getConfigManager().LoadLang("EN");
        if (!CMILibConfig.lang.equalsIgnoreCase("EN")) {
            this.getConfigManager().LoadLang(CMILibConfig.lang);
        }
    }
    
    public void onDisable() {
        try {
            if (this.GUIManager != null) {
                this.getGUIManager().closeAll();
            }
        }
        catch (final Throwable t) {}
    }
    
    private boolean setupPlaceHolderAPI() {
        if (!this.getServer().getPluginManager().isPluginEnabled("PlaceholderAPI")) {
            return false;
        }
        if (new PlaceholderAPIHook(this).register()) {
            CMIMessages.consoleMessage("PlaceholderAPI hooked.");
        }
        return this.PlaceholderAPIEnabled = true;
    }
    
    private boolean setupCMIAPI() {
        if (this.getServer().getPluginManager().getPlugin("CMI") == null) {
            return false;
        }
        CMIMessages.consoleMessage("CMI hooked.");
        return this.cmiPresent = true;
    }
    
    public boolean isPlaceholderAPIEnabled() {
        return this.PlaceholderAPIEnabled;
    }
    
    public Placeholder getPlaceholderAPIManager() {
        if (this.Placeholder == null) {
            this.Placeholder = new Placeholder(this);
        }
        return this.Placeholder;
    }
    
    public UUID getServerUUID() {
        return CMILib.ServerUUID;
    }
    
    public static String getFakeUserName() {
        return "CMIFakeOperator";
    }
    
    public boolean isCmiPresent() {
        return this.cmiPresent;
    }
    
    public void info(final Class<?> c, final Player player, final String path, final Object... variables) {
        this.info(c.getSimpleName(), player, path, variables);
    }
    
    public void info(final Object c, final Player player, final String path, final Object... variables) {
        this.info(c.getClass().getSimpleName(), player, path, variables);
    }
    
    public void info(final Object thi, final CommandSender sender, final String path, final Object... variables) {
        this.info(thi.getClass().getSimpleName(), sender, path, variables);
    }
    
    public void info(final String c, final CommandSender sender, final String path, final Object... variables) {
        if (sender != null) {
            final String msg = this.getLM().getMessage("command." + c + ".info." + path, variables);
            if (!msg.isEmpty()) {
                CMIMessages.sendMessage(sender, msg, false);
            }
        }
    }
    
    public void info(final String c, final Player player, final String path, final Object... variables) {
        if (player != null) {
            final String msg = this.getLM().getMessage("command." + c + ".info." + path, variables);
            if (!msg.isEmpty()) {
                CMIMessages.sendMessage(player, msg, false);
            }
        }
    }
    
    public void loadMessage(final Integer amount, final String type, final Long took) {
        if (this.isEnabled()) {
            CMIMessages.consoleMessage("&3Loaded (&f" + amount + "&3) &7" + type + " &3into memory. &6Took &e" + took + "&6ms");
        }
    }
    
    static {
        ServerUUID = UUID.fromString("00000000-0000-0000-0000-000000000000");
        emptyUserUUID = UUID.fromString("ffffffff-ffff-ffff-ffff-ffffffffffff");
        fakeUserUUID = UUID.fromString("ffffffff-ffff-ffff-ffff-fffffffffff0");
    }
}
