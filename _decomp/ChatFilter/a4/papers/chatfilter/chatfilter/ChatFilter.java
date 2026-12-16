// 
// Decompiled by Procyon v0.6.0
// 

package a4.papers.chatfilter.chatfilter;

import org.bukkit.configuration.InvalidConfigurationException;
import java.io.IOException;
import org.bukkit.configuration.file.YamlConfiguration;
import a4.papers.chatfilter.chatfilter.shared.Types;
import java.util.Iterator;
import org.bukkit.entity.Player;
import org.bukkit.ChatColor;
import org.bukkit.plugin.PluginManager;
import java.util.concurrent.Callable;
import org.bukkit.event.player.PlayerCommandPreprocessEvent;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.block.SignChangeEvent;
import org.bukkit.event.player.PlayerEditBookEvent;
import org.bukkit.plugin.Plugin;
import org.bukkit.plugin.EventExecutor;
import org.bukkit.event.Listener;
import org.bukkit.event.EventPriority;
import org.bukkit.event.player.AsyncPlayerChatEvent;
import a4.papers.chatfilter.chatfilter.events.RepeatCharListener;
import a4.papers.chatfilter.chatfilter.events.CommandListener;
import a4.papers.chatfilter.chatfilter.events.PauseChat;
import a4.papers.chatfilter.chatfilter.events.ChatDelayListener;
import a4.papers.chatfilter.chatfilter.events.AnvilListener;
import a4.papers.chatfilter.chatfilter.events.SignListener;
import a4.papers.chatfilter.chatfilter.events.BooksListener;
import a4.papers.chatfilter.chatfilter.events.CapsChatListener;
import a4.papers.chatfilter.chatfilter.events.SwearChatListener;
import org.bukkit.command.TabCompleter;
import a4.papers.chatfilter.chatfilter.commands.TabComplete;
import a4.papers.chatfilter.chatfilter.commands.ClearChatCommand;
import org.bukkit.command.CommandExecutor;
import a4.papers.chatfilter.chatfilter.commands.CommandMain;
import java.net.MalformedURLException;
import java.util.HashMap;
import java.util.ArrayList;
import org.bukkit.Bukkit;
import org.bukkit.configuration.file.FileConfiguration;
import java.io.File;
import java.util.Map;
import java.util.regex.Pattern;
import java.util.List;
import a4.papers.chatfilter.chatfilter.shared.regexHandler.RegexpGenerator;
import a4.papers.chatfilter.chatfilter.shared.UnicodeWrapper;
import a4.papers.chatfilter.chatfilter.shared.FilterWrapper;
import a4.papers.chatfilter.chatfilter.shared.regexHandler.LoadFilters;
import a4.papers.chatfilter.chatfilter.shared.lang.LangManager;
import a4.papers.chatfilter.chatfilter.commands.CommandHandler;
import a4.papers.chatfilter.chatfilter.shared.ChatFilters;
import org.bukkit.command.ConsoleCommandSender;
import org.bukkit.plugin.java.JavaPlugin;

public class ChatFilter extends JavaPlugin
{
    public ConsoleCommandSender consoleSender;
    public ChatFilter chatFilter;
    public ChatFilters chatFilters;
    public CommandHandler commandHandler;
    public LangManager langManager;
    public LoadFilters loadFilters;
    public FilterWrapper filterWrapper;
    public UnicodeWrapper unicodeWrapper;
    public RegexpGenerator regexpGenerator;
    public Manager manager;
    public List<Pattern> wordRegexPattern;
    public List<Pattern> advertRegexPattern;
    public Map<String, FilterWrapper> regexWords;
    public Map<String, FilterWrapper> regexAdvert;
    public Map<String, UnicodeWrapper> unicodeBlacklist;
    public List<String> byPassWords;
    public List<String> byPassDNS;
    public List<String> defaultWordAction;
    public List<String> defaultIPAction;
    public List<String> unicodeWhitelist;
    public int capsAmount;
    public boolean CommandsOnSwearEnabled;
    public boolean CommandsOnAdvertisesEnabled;
    public boolean antiRepeatEnabled;
    public boolean cancelChat;
    public boolean CommandsOnSwearAndAdvertisesEnabled;
    public boolean settingsAllowURL;
    public boolean settingsBlockFancyChat;
    public boolean CommandsOnFontEnabled;
    public boolean deCap;
    public boolean chatPause;
    public boolean cmdCheck;
    public boolean enableLeetSpeak;
    public boolean antiSpamEnabled;
    public boolean defaultIPEnabled;
    public boolean defaultIPWarnStaff;
    public boolean defaultIPWarnPlayer;
    public boolean defaultIPWarnConsole;
    public boolean defaultIPCancelChatCancel;
    public boolean defaultIPCancelReplace;
    public boolean defaultWordEnabled;
    public boolean defaultWordWarnStaff;
    public boolean defaultWordWarnPlayer;
    public boolean defaultWordWarnConsole;
    public boolean defaultWordCancelChatCancel;
    public boolean defaultWordCancelReplace;
    public boolean perWordOptionsEnable;
    public int antiSpamReplaceAmount;
    public int repeatDelay;
    public String defaultWordCancelReplaceWith;
    public String defaultIPCancelReplaceWith;
    public String CommandsOnSwearCommand;
    public String CommandsOnAdvertisesCommand;
    public String CommandsOnSwearAndAdvertisesCommand;
    public String CommandsOnFontCommand;
    public String settingsSwearHighLight;
    public String percentage;
    public String cancelChatReplace;
    public String URL_REGEX;
    public String perWordOptionsString;
    public Pattern antiSpamPattern;
    private Integer blockedInt;
    private File wordConfigFile;
    private File advertConfigFile;
    private File whitelistConfigFile;
    private File unicodeConfigFile;
    private FileConfiguration whitelistConfig;
    private FileConfiguration wordConfig;
    private FileConfiguration advertConfig;
    private FileConfiguration unicodeConfig;
    
    public ChatFilter() {
        this.consoleSender = Bukkit.getConsoleSender();
        this.wordRegexPattern = new ArrayList<Pattern>();
        this.advertRegexPattern = new ArrayList<Pattern>();
        this.chatPause = false;
        this.blockedInt = 1;
    }
    
    public void onEnable() {
        this.regexWords = new HashMap<String, FilterWrapper>();
        this.regexAdvert = new HashMap<String, FilterWrapper>();
        this.unicodeBlacklist = new HashMap<String, UnicodeWrapper>();
        this.unicodeWhitelist = new ArrayList<String>();
        this.chatFilters = new ChatFilters(this);
        this.commandHandler = new CommandHandler(this);
        this.langManager = new LangManager(this);
        this.loadFilters = new LoadFilters(this);
        this.regexpGenerator = new RegexpGenerator(this);
        this.manager = new Manager(this);
        try {
            this.langManager.loadLang();
        }
        catch (final MalformedURLException e) {
            e.printStackTrace();
        }
        this.createCustomConfig();
        this.loadVariables();
        this.getCommand("chatfilter").setExecutor((CommandExecutor)new CommandMain(this));
        this.getCommand("clearchat").setExecutor((CommandExecutor)new ClearChatCommand(this));
        this.getCommand("chatfilter").setTabCompleter((TabCompleter)new TabComplete());
        final PluginManager pm = this.getServer().getPluginManager();
        final SwearChatListener scl = new SwearChatListener(this);
        final CapsChatListener ccl = new CapsChatListener(this);
        final BooksListener bl = new BooksListener(this);
        final SignListener sl = new SignListener(this);
        final AnvilListener al = new AnvilListener(this);
        final ChatDelayListener cdl = new ChatDelayListener(this);
        final PauseChat pc = new PauseChat(this);
        final CommandListener cl = new CommandListener(this);
        final RepeatCharListener rcl = new RepeatCharListener(this);
        pm.registerEvent((Class)AsyncPlayerChatEvent.class, (Listener)scl, EventPriority.valueOf(this.getConfig().getString("EventPriority.SwearListener")), (EventExecutor)scl, (Plugin)this, true);
        pm.registerEvent((Class)AsyncPlayerChatEvent.class, (Listener)ccl, EventPriority.valueOf(this.getConfig().getString("EventPriority.CapsListener")), (EventExecutor)ccl, (Plugin)this, true);
        pm.registerEvent((Class)PlayerEditBookEvent.class, (Listener)bl, EventPriority.valueOf(this.getConfig().getString("EventPriority.BookListener")), (EventExecutor)bl, (Plugin)this, true);
        pm.registerEvent((Class)SignChangeEvent.class, (Listener)sl, EventPriority.valueOf(this.getConfig().getString("EventPriority.SignListener")), (EventExecutor)sl, (Plugin)this, true);
        pm.registerEvent((Class)InventoryClickEvent.class, (Listener)al, EventPriority.valueOf(this.getConfig().getString("EventPriority.AdvilListener")), (EventExecutor)al, (Plugin)this, true);
        pm.registerEvent((Class)AsyncPlayerChatEvent.class, (Listener)cdl, EventPriority.valueOf(this.getConfig().getString("EventPriority.ChatDelayListener")), (EventExecutor)cdl, (Plugin)this, true);
        pm.registerEvent((Class)AsyncPlayerChatEvent.class, (Listener)pc, EventPriority.valueOf(this.getConfig().getString("EventPriority.PauseChatListener")), (EventExecutor)pc, (Plugin)this, true);
        pm.registerEvent((Class)PlayerCommandPreprocessEvent.class, (Listener)cl, EventPriority.valueOf(this.getConfig().getString("EventPriority.CommandListener")), (EventExecutor)cl, (Plugin)this, true);
        pm.registerEvent((Class)AsyncPlayerChatEvent.class, (Listener)rcl, EventPriority.valueOf(this.getConfig().getString("EventPriority.RepeatCharListener")), (EventExecutor)rcl, (Plugin)this, true);
        this.saveDefaultConfig();
        this.getFilters().loadWordFilter();
        this.getFilters().loadAdvertFilter();
        this.getFilters().loadUnicodeFilter();
        this.getFilters().regexCompile();
        this.logMsg("[ChatFilter] Loaded using locale: " + this.getLang().locale);
        this.logMsg("[ChatFilter] " + this.regexWords.size() + " Enabled word filters.");
        this.logMsg("[ChatFilter] " + this.regexAdvert.size() + " Enabled advertising filters.");
        this.logMsg("[ChatFilter] " + (this.byPassWords.size() + this.byPassWords.size()) + " whitelisted items.");
        final int pluginId = 13946;
        final Metrics metrics = new Metrics(this, pluginId);
        metrics.addCustomChart(new Metrics.SimplePie("used_language", () -> this.getLang().locale.toString()));
        metrics.addCustomChart(new Metrics.SimplePie("total_filters", () -> String.valueOf(this.regexWords.size() + this.regexAdvert.size())));
        metrics.addCustomChart(new Metrics.SingleLineChart("block", new Callable<Integer>() {
            @Override
            public Integer call() throws Exception {
                return ChatFilter.this.blockedInt;
            }
        }));
    }
    
    public void onDisable() {
        this.saveDefaultConfig();
    }
    
    public void loadVariables() {
        this.byPassWords = this.getWhitelistConfig().getStringList("bypassWords");
        this.byPassDNS = this.getWhitelistConfig().getStringList("bypassIP");
        this.CommandsOnFontEnabled = this.getConfig().getBoolean("CommandsOnFont.enabled");
        this.CommandsOnFontCommand = this.getConfig().getString("CommandsOnFont.command");
        this.CommandsOnSwearEnabled = this.getConfig().getBoolean("CommandsOnSwear.enabled");
        this.CommandsOnSwearCommand = this.getConfig().getString("CommandsOnSwear.command");
        this.CommandsOnAdvertisesEnabled = this.getConfig().getBoolean("CommandsOnAdvertises.enabled");
        this.CommandsOnAdvertisesCommand = this.getConfig().getString("CommandsOnAdvertises.command");
        this.CommandsOnSwearAndAdvertisesEnabled = this.getConfig().getBoolean("CommandsOnSwearAndAdvertises.enabled");
        this.CommandsOnSwearAndAdvertisesCommand = this.getConfig().getString("CommandsOnSwearAndAdvertises.command");
        this.settingsAllowURL = this.getConfig().getBoolean("settings.allowURL");
        this.settingsBlockFancyChat = this.getConfig().getBoolean("settings.blockFancyChat");
        this.settingsSwearHighLight = this.getConfig().getString("settings.swearHighLight");
        this.cmdCheck = this.getConfig().getBoolean("checkCommands");
        this.capsAmount = this.getConfig().getInt("settings.capsAmount");
        this.deCap = this.getConfig().getBoolean("settings.deCap");
        this.percentage = this.getConfig().getString("settings.similarMessagePercent");
        this.antiRepeatEnabled = this.getConfig().getBoolean("settings.antiRepeatEnabled");
        this.cancelChat = this.getConfig().getBoolean("settings.cancelChat");
        this.cancelChatReplace = this.getConfig().getString("settings.cancelChatReplace");
        this.URL_REGEX = this.getConfig().getString("URL_REGEX");
        this.enableLeetSpeak = this.getConfig().getBoolean("enableLeetSpeak");
        this.antiSpamEnabled = this.getConfig().getBoolean("antiSpam.enable");
        this.antiSpamReplaceAmount = this.getConfig().getInt("antiSpam.replaceAmount");
        this.repeatDelay = this.getConfig().getInt("settings.repeatDelay");
        this.defaultWordEnabled = this.getConfig().getBoolean("default.word.Enabled");
        this.defaultWordWarnStaff = this.getConfig().getBoolean("default.word.Warn.Staff");
        this.defaultWordWarnPlayer = this.getConfig().getBoolean("default.word.Warn.Player");
        this.defaultWordWarnConsole = this.getConfig().getBoolean("default.word.Warn.Console");
        this.defaultWordCancelChatCancel = this.getConfig().getBoolean("default.word.CancelChat.Cancel");
        this.defaultWordCancelReplace = this.getConfig().getBoolean("default.word.CancelChat.Replace");
        this.defaultWordCancelReplaceWith = this.getConfig().getString("default.word.CancelChat.ReplaceWith");
        this.defaultWordAction = this.getConfig().getStringList("default.word.Action");
        this.defaultIPEnabled = this.getConfig().getBoolean("default.ip.Enabled");
        this.defaultIPWarnStaff = this.getConfig().getBoolean("default.ip.Warn.Staff");
        this.defaultIPWarnPlayer = this.getConfig().getBoolean("default.ip.Warn.Player");
        this.defaultIPWarnConsole = this.getConfig().getBoolean("default.ip.Warn.Console");
        this.defaultIPCancelChatCancel = this.getConfig().getBoolean("default.ip.CancelChat.Cancel");
        this.defaultIPCancelReplace = this.getConfig().getBoolean("default.ip.CancelChat.Replace");
        this.defaultIPCancelReplaceWith = this.getConfig().getString("default.ip.CancelChat.ReplaceWith");
        this.defaultIPAction = this.getConfig().getStringList("default.ip.Action");
        this.antiSpamPattern = Pattern.compile("(\\S)\\1{" + this.getConfig().getInt("antiSpam.aboveAmount") + ",}");
        this.perWordOptionsEnable = this.getConfig().getBoolean("perWordOptions.enabled");
        this.perWordOptionsString = this.getConfig().getString("perWordOptions.nameOfList");
    }
    
    public String colour(final String s) {
        if (this.manager.supported("hex")) {
            final Manager manager = this.manager;
            return Manager.colorStringHex(s);
        }
        return ChatColor.translateAlternateColorCodes('&', s);
    }
    
    public void logMsg(final String message) {
        this.consoleSender.sendMessage(message);
    }
    
    public LoadFilters getFilters() {
        return this.loadFilters;
    }
    
    public ChatFilters getChatFilters() {
        return this.chatFilters;
    }
    
    public LangManager getLang() {
        return this.langManager;
    }
    
    public FileConfiguration getWordConfig() {
        return this.wordConfig;
    }
    
    public FileConfiguration getAdvertConfig() {
        return this.advertConfig;
    }
    
    public FileConfiguration getWhitelistConfig() {
        return this.whitelistConfig;
    }
    
    public FileConfiguration getUnicodeConfig() {
        return this.unicodeConfig;
    }
    
    public RegexpGenerator regexpGenerator() {
        return this.regexpGenerator;
    }
    
    public void sendStaffMessage(final String str) {
        for (final Player online : Bukkit.getServer().getOnlinePlayers()) {
            if (online.hasPermission("chatfilter.view")) {
                online.sendMessage(str);
            }
        }
    }
    
    public void sendConsole(final Types type, final String msg, final Player p, final String regexUsed, final String pl) {
        if (!type.equals(Types.NOTYPE)) {
            this.blockedInt = new Integer(this.blockedInt + 1);
            this.consoleSender.sendMessage("------- Match Type: " + type.id + " ~ " + pl.toUpperCase());
            this.consoleSender.sendMessage("Match: " + regexUsed);
            this.consoleSender.sendMessage("Catch > " + p.getName() + ": " + msg);
        }
    }
    
    private void createCustomConfig() {
        this.wordConfigFile = new File(this.getDataFolder(), "wordFilters.yml");
        this.advertConfigFile = new File(this.getDataFolder(), "advertFilters.yml");
        this.whitelistConfigFile = new File(this.getDataFolder(), "whitelisted.yml");
        this.unicodeConfigFile = new File(this.getDataFolder(), "unicodeFilters.yml");
        if (!this.whitelistConfigFile.exists()) {
            this.whitelistConfigFile.getParentFile().mkdirs();
            this.saveResource("whitelisted.yml", false);
        }
        if (!this.wordConfigFile.exists()) {
            this.wordConfigFile.getParentFile().mkdirs();
            this.saveResource("wordFilters.yml", false);
        }
        if (!this.advertConfigFile.exists()) {
            this.advertConfigFile.getParentFile().mkdirs();
            this.saveResource("advertFilters.yml", false);
        }
        if (!this.unicodeConfigFile.exists()) {
            this.unicodeConfigFile.getParentFile().mkdirs();
            this.saveResource("unicodeFilters.yml", false);
        }
        this.whitelistConfig = (FileConfiguration)new YamlConfiguration();
        this.wordConfig = (FileConfiguration)new YamlConfiguration();
        this.advertConfig = (FileConfiguration)new YamlConfiguration();
        this.unicodeConfig = (FileConfiguration)new YamlConfiguration();
        try {
            this.whitelistConfig.load(this.whitelistConfigFile);
            this.advertConfig.load(this.advertConfigFile);
            this.wordConfig.load(this.wordConfigFile);
            this.unicodeConfig.load(this.unicodeConfigFile);
        }
        catch (final IOException | InvalidConfigurationException e) {
            e.printStackTrace();
        }
    }
    
    public void save() {
        try {
            this.whitelistConfig.save(this.whitelistConfigFile);
            this.advertConfig.save(this.advertConfigFile);
            this.wordConfig.save(this.wordConfigFile);
            this.unicodeConfig.save(this.unicodeConfigFile);
        }
        catch (final IOException ex) {}
    }
    
    public void reloadConfigs() throws Exception {
        this.whitelistConfig.load(this.whitelistConfigFile);
        this.advertConfig.load(this.advertConfigFile);
        this.wordConfig.load(this.wordConfigFile);
        this.unicodeConfig.load(this.unicodeConfigFile);
    }
}
