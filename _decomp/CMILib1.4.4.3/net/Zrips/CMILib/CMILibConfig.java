// 
// Decompiled by Procyon v0.6.0
// 

package net.Zrips.CMILib;

import net.Zrips.CMILib.Entities.CMIEntityType;
import org.bukkit.command.CommandSender;
import net.Zrips.CMILib.commands.Cmd;
import net.Zrips.CMILib.commands.CAnnotation;
import net.Zrips.CMILib.commands.CMICommand;
import java.util.Map;
import net.Zrips.CMILib.commands.CommandsHandler;
import net.Zrips.CMILib.Container.CMIWorld;
import net.Zrips.CMILib.Items.CMIPotionEffect;
import net.Zrips.CMILib.Enchants.CMIEnchantment;
import net.Zrips.CMILib.Entities.CMIEntity;
import java.util.function.Function;
import org.bukkit.event.entity.EntityDamageEvent;
import java.util.HashMap;
import net.Zrips.CMILib.Locale.LC;
import net.Zrips.CMILib.Images.CMIImage;
import net.Zrips.CMILib.Colors.CMIChatColor;
import net.Zrips.CMILib.Items.CMIMaterial;
import java.io.File;
import net.Zrips.CMILib.Messages.CMIMessages;
import org.bukkit.plugin.Plugin;
import java.util.Iterator;
import java.util.Collection;
import java.util.ArrayList;
import java.util.Arrays;
import net.Zrips.CMILib.Container.CMIBiome;
import org.bukkit.block.Biome;
import java.util.LinkedHashMap;
import net.Zrips.CMILib.FileHandler.ConfigReader;
import net.Zrips.CMILib.Items.CMIItemStack;
import java.util.List;

public class CMILibConfig
{
    private CMILib plugin;
    public static String lang;
    public static boolean LanguageDownload;
    public static boolean autoUpdate;
    public static boolean autoFileRemoval;
    public static boolean permisionOnError;
    public static boolean isPermisionInConsole;
    public static boolean monochromeConsole;
    public static boolean showMainHelpPage;
    public static int SimilarCommandChecker;
    public static boolean CommandSorting;
    public static boolean isSimilarCommandPrevention;
    public static boolean rmcConsoleLog;
    public static boolean playerNameForItemStack;
    public static boolean OfficialHex;
    public static boolean QuirkyHex;
    public static List<String> mysterySpawners;
    private CMIItemStack GUIEmptyField;
    private CMIItemStack GUIPreviousPage;
    private CMIItemStack GUINextPage;
    private CMIItemStack GUIMiddlePage;
    private CMIItemStack GUIClose;
    private CMIItemStack GUIInfo;
    private ConfigReader localeFile;
    private ConfigReader cfg;
    private LinkedHashMap<Biome, CMIBiome> biomeNames;
    List<String> CommentList;
    
    public CMILibConfig(final CMILib plugin) {
        this.GUIEmptyField = null;
        this.GUIPreviousPage = null;
        this.GUINextPage = null;
        this.GUIMiddlePage = null;
        this.GUIClose = null;
        this.GUIInfo = null;
        this.localeFile = null;
        this.cfg = null;
        this.biomeNames = new LinkedHashMap<Biome, CMIBiome>();
        this.CommentList = new ArrayList<String>(Arrays.asList("The phrases support full color (hex) code, and some variables.", "Keep in mind that some variables will not work for certain lines.", "Just keep them where there are now and everything will be okay :)", "Some lines can have global variables set. For the player who will be affected. For example /heal Zrips then Zrips data will be used as variable", "[serverName] to show server name", "[playerName] to show target player name", "[playerDisplayName] to show target player display name", "[lvl] to show target player level", "[exp] to show target player total exp", "[hp] to show target player health", "[maxHp] to show target player max health", "[hunger] to show target player hunger level", "[gameMode] to show target player gamemode", "[prefix] to show target player prefix if possible", "[suffix] to show target player suffix if possible", "Sender is console or player who performs the command. For example Zrips performs /heal Zhax then Zrips data will be used", "[senderName] to show Sender player name", "[senderDisplayName] to show Sender player display name", "[senderLvl] to show Sender player level", "[senderExp] to show Sender player total exp", "[senderHp] to show Sender player health", "[senderMaxHp] to show Sender player max health", "[senderHunger] to show Sender player hunger level", "[senderGameMode] to show Sender player gamemode", "[senderPrefix] to show Sender player prefix if possible", "[senderSuffix] to show Sender player suffix if possible", "Source is player which is being used for extra info. For example Zrips performs /tp Zhax Zrips then Zhax data will be used as its location is being taken for new player location", "[sourceName] to show source player name", "[sourceDisplayName] to show source player display name", "[sourceLvl] to show source player level", "[sourceExp] to show source player total exp", "[sourceHp] to show source player health", "[sourceMaxHp] to show source player max health", "[sourceHunger] to show source player hunger level", "[sourceGameMode] to show source player gamemode", "[sourcePrefix] to show source player prefix if possible", "[sourceSuffix] to show source player suffix if possible", "***********************************************", "Some lines support the option to send them to custom places, like action bar, title, sub-title, or even create JSON/clickable messages", "If the line starts with !toast! then player will get toast message (advancement popup, only 1.12 and up). Some extra variables can be used to define type and icon. example: !toast! -t:goal -icon:paper Hello world!", "If the line starts with !actionbar! then player will get action bar message defined after this variable", "If the line starts with !actionbar:[seconds]! then player will get action bar message for a defined amount of time", "If the line starts with !broadcast! then everyone will receive message. You can add extra !toast! !actionbar! or !title! to send message for everyone to specific place, in example !broadcast!!title!", "If the line starts with !customtext:[cTextName]! then custom text will be taken by name provided and shown for player. In case it is used after !broadcast! then everyone who is online will get this custom text message", "If the line starts with !title! then player will get title message defined after this variable, in addition it can contain !subtitle! which will add subtitle message", "If the line starts with !bossbar:[name]-[timer]! then player will get bossbar message defined after this variable, in addition you can define how long this message will be visible. You need to define bossbar name which can be anything you want, but lines with same name will override each other to prevent stacking", "To include clickable messages: <T>Text</T><H>Hover text</H><C>command</C><SC>Suggested text</SC>", "<T> and </T> required, other is optional", "Use /n to break line", "To have more than one JSON message use <Next>", "<C> performs command as a player who clicked", "<CC> performs command from console once", "<CCI> performs command from console every time player clicks text", "<URL> includes url"));
        this.plugin = plugin;
    }
    
    private static StringBuilder formStringBuilder(final List<String> list) {
        final StringBuilder header = new StringBuilder();
        for (final String one : list) {
            header.append(System.lineSeparator());
            header.append(one);
        }
        return header;
    }
    
    public boolean load() {
        return this.load(false);
    }
    
    public boolean load(final boolean isReload) {
        try {
            this.cfg = new ConfigReader((Plugin)this.plugin, "config.yml");
        }
        catch (final Exception e) {
            if (isReload) {
                CMIMessages.consoleMessage("&cSEVERE CONFIG FILE READ ERROR. Check your spelling! Changes will not be applied until you fix it or perform server restart which can result in config file reset");
                return false;
            }
            e.printStackTrace();
        }
        if (this.cfg == null) {
            return false;
        }
        String locale = "EN";
        final File ff = new File("plugins" + File.separator + "CMI" + File.separator + "config.yml");
        if (ff.isFile()) {
            try {
                final ConfigReader configReader = new ConfigReader(ff);
                locale = configReader.getC().getString("Language", "EN");
            }
            catch (final Exception e2) {
                e2.printStackTrace();
            }
        }
        this.cfg.addComment("Language", "Language file you want to use");
        CMILibConfig.lang = this.cfg.get("Language", locale).toUpperCase();
        this.cfg.addComment("LanguageDownload", "Defines if you want to auto download default locale files from github repository", "You can disable this if you are using EN or you already have your locale setup and you dont need to have other languages being downloaded");
        CMILibConfig.LanguageDownload = this.cfg.get("LanguageDownload", true);
        this.cfg.addComment("AutoUpdate", "When enabled plugin will try to keep CMILib up to date automatically");
        CMILibConfig.autoUpdate = this.cfg.get("AutoUpdate", false);
        this.cfg.addComment("AutoFileRemoval", "When enabled plugin will try to clean up outdated CMILib files. This only works when autoUpdate is enabled");
        CMILibConfig.autoFileRemoval = this.cfg.get("AutoFileRemoval", true);
        this.cfg.addComment("GlobalGui.EmptyField", "Defines item type in empty fields in GUI when its needed to be filled up");
        this.GUIEmptyField = CMILib.getInstance().getItemManager().getItem(this.cfg.get("GlobalGui.EmptyField", "BLACK_STAINED_GLASS_PANE"));
        if (this.GUIEmptyField == null) {
            this.GUIEmptyField = new CMIItemStack(CMIMaterial.BLACK_STAINED_GLASS_PANE.newItemStack());
        }
        this.GUIEmptyField.setDisplayName("&r ");
        this.cfg.addComment("GlobalGui.Pages.Previous", "Icon for UI previous page button");
        this.GUIPreviousPage = CMILib.getInstance().getItemManager().getItem(this.cfg.get("GlobalGui.Pages.Previous", "head:eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvMzdhZWU5YTc1YmYwZGY3ODk3MTgzMDE1Y2NhMGIyYTdkNzU1YzYzMzg4ZmYwMTc1MmQ1ZjQ0MTlmYzY0NSJ9fX0="));
        if (this.GUIPreviousPage == null) {
            this.GUIPreviousPage = new CMIItemStack(CMIMaterial.WHITE_WOOL.newItemStack());
        }
        this.cfg.addComment("GlobalGui.Pages.Next", "Icon for UI next page button");
        this.GUINextPage = CMILib.getInstance().getItemManager().getItem(this.cfg.get("GlobalGui.Pages.Next", "head:eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvNjgyYWQxYjljYjRkZDIxMjU5YzBkNzVhYTMxNWZmMzg5YzNjZWY3NTJiZTM5NDkzMzgxNjRiYWM4NGE5NmUifX19"));
        if (this.GUINextPage == null) {
            this.GUINextPage = new CMIItemStack(CMIMaterial.GRAY_WOOL.newItemStack());
        }
        this.cfg.addComment("GlobalGui.Pages.Middle", "Icon for UI information button");
        this.GUIMiddlePage = CMILib.getInstance().getItemManager().getItem(this.cfg.get("GlobalGui.Pages.Middle", "head:eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvZmEyYWZhN2JiMDYzYWMxZmYzYmJlMDhkMmM1NThhN2RmMmUyYmFjZGYxNWRhYzJhNjQ2NjJkYzQwZjhmZGJhZCJ9fX0="));
        if (this.GUIMiddlePage == null) {
            this.GUIMiddlePage = new CMIItemStack(CMIMaterial.LIGHT_GRAY_WOOL.newItemStack());
        }
        this.cfg.addComment("GlobalGui.Close", "Icon for UI close button");
        this.GUIClose = CMILib.getInstance().getItemManager().getItem(this.cfg.get("GlobalGui.Close", "head:eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvYzM4YWIxNDU3NDdiNGJkMDljZTAzNTQzNTQ5NDhjZTY5ZmY2ZjQxZDllMDk4YzY4NDhiODBlMTg3ZTkxOSJ9fX0="));
        if (this.GUIClose == null) {
            this.GUIClose = new CMIItemStack(CMIMaterial.LIGHT_GRAY_WOOL.newItemStack());
        }
        this.cfg.addComment("GlobalGui.Info", "Icon for UI info button");
        this.GUIInfo = CMILib.getInstance().getItemManager().getItem(this.cfg.get("GlobalGui.Info", "head:eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvMjcwNWZkOTRhMGM0MzE5MjdmYjRlNjM5YjBmY2ZiNDk3MTdlNDEyMjg1YTAyYjQzOWUwMTEyZGEyMmIyZTJlYyJ9fX0="));
        if (this.GUIInfo == null) {
            this.GUIInfo = new CMIItemStack(CMIMaterial.LIGHT_GRAY_WOOL.newItemStack());
        }
        this.cfg.addComment("Spawners.mysterySpawners", "List of spawners to pick from while using spawner:random variable");
        CMILibConfig.mysterySpawners = this.cfg.get("Spawners.mysterySpawners", Arrays.asList("skeleton", "zombie", "silverfish", "panda", "fox"));
        this.cfg.addComment("RMCCommands.ConsoleLog", "When enabled we will (where possible) include which command was performed when using rmc commands");
        CMILibConfig.rmcConsoleLog = this.cfg.get("RMCCommands.ConsoleLog", true);
        this.cfg.addComment("Heads.PlayerName", "When processing head item stack we will apply owners name instead of letting game client to use its own", "This will change 'Zrips's head' to 'Head of Zrips'");
        CMILibConfig.playerNameForItemStack = this.cfg.get("Heads.PlayerName", false);
        this.cfg.addComment("Images.Filler", "Symbol to be used to create image fields", "Color codes are NOT supported here", "This will take full effect after server restart due to some images being already cached");
        CMIImage.imageFiller = CMIChatColor.stripColor(this.cfg.get("Images.Filler", "\u2b1b"));
        this.cfg.addComment("Images.EmptyFiller", "Symbol to be used to fill in empty image fields", "Color codes are supported here");
        CMIImage.imageEmptyFiller = CMIChatColor.translate(this.cfg.get("Images.EmptyFiller", "&7_|"));
        this.cfg.addComment("Colors.OfficialHex", "When enabled plugin will try to detect simplified hex color codes like #f6f6f6 or #ff6 in adition to {#f6f6f6} and {#red}", "Keep in mind that this adds extra checks and simplified format will not support gradients or named colors so you will still need to use more complex format for those");
        CMILibConfig.OfficialHex = this.cfg.get("Colors.OfficialHex", true);
        this.cfg.addComment("Colors.QuirkyHex", "When enabled plugin will try to detect quirky hex color codes like &#f6f6f6 or &#ff6 in adition to {#f6f6f6} and {#red}", "Keep in mind that this adds extra checks and quirky format will not support gradients or named colors so you will still need to use more complex format for those");
        CMILibConfig.QuirkyHex = this.cfg.get("Colors.QuirkyHex", true);
        this.cfg.save();
        return true;
    }
    
    public boolean LoadLang(final String lang) {
        return this.LoadLang(lang, false);
    }
    
    public boolean reloadLanguage() {
        boolean langLoaded = this.LoadLang("EN", true);
        if (!CMILibConfig.lang.equalsIgnoreCase("EN") && !this.LoadLang(CMILibConfig.lang, true)) {
            langLoaded = false;
        }
        if (langLoaded) {
            this.plugin.getLM().setLang(CMILibConfig.lang);
            this.plugin.getLM().reload();
        }
        return langLoaded;
    }
    
    public boolean LoadLang(final String lang, final boolean isReload) {
        final Long time = System.currentTimeMillis();
        final File f = new File(this.plugin.getDataFolder(), "Translations" + File.separator + "Locale_" + lang + ".yml");
        try {
            this.localeFile = new ConfigReader(f);
        }
        catch (final Exception e1) {
            if (isReload) {
                CMIMessages.consoleMessage("&cSEVERE LOCALE FILE READ ERROR. Check your spelling! Changes will not be applied until you fix it or perform server restart which can result in locale file reset to default");
                return false;
            }
        }
        if (this.localeFile == null) {
            return false;
        }
        if (lang.equalsIgnoreCase(CMILibConfig.lang)) {
            this.localeFile.setRecordContents(true);
        }
        this.localeFile.options().copyDefaults(true);
        this.localeFile.options().header(formStringBuilder(this.CommentList).toString());
        for (final LC one : LC.values()) {
            if (one.getComments() != null && !one.getComments().isEmpty()) {
                for (final String oneC : one.getComments()) {
                    this.localeFile.addComment(one.name().replace("_", "."), oneC);
                }
            }
            this.localeFile.get(one.name().replace("_", "."), one.getText());
        }
        final HashMap<String, String> damageCauseList = new HashMap<String, String>();
        damageCauseList.put("BLOCK_EXPLOSION", "Explosion");
        damageCauseList.put("CONTACT", "Block Damage");
        damageCauseList.put("CUSTOM", "Unknown");
        damageCauseList.put("DRAGON_BREATH", "Dragon breath");
        damageCauseList.put("DROWNING", "Drowning");
        damageCauseList.put("ENTITY_ATTACK", "Entity attack");
        damageCauseList.put("ENTITY_EXPLOSION", "Explosion");
        damageCauseList.put("FALL", "Fall");
        damageCauseList.put("FALLING_BLOCK", "Falling block");
        damageCauseList.put("FIRE", "Fire");
        damageCauseList.put("FIRE_TICK", "Fire");
        damageCauseList.put("FLY_INTO_WALL", "Fly into wall");
        damageCauseList.put("HOT_FLOOR", "Magma block");
        damageCauseList.put("LAVA", "Lava");
        damageCauseList.put("LIGHTNING", "Lightning");
        damageCauseList.put("MAGIC", "Magic");
        damageCauseList.put("MELTING", "Melting");
        damageCauseList.put("POISON", "Poison");
        damageCauseList.put("PROJECTILE", "Projectile");
        damageCauseList.put("STARVATION", "Starvation");
        damageCauseList.put("SUFFOCATION", "Suffocation");
        damageCauseList.put("SUICIDE", "Suicide");
        damageCauseList.put("THORNS", "Thorns");
        damageCauseList.put("VOID", "Void");
        damageCauseList.put("WITHER", "Wither");
        Arrays.stream(EntityDamageEvent.DamageCause.values()).map((Function<? super EntityDamageEvent.DamageCause, ?>)Enum::name).sorted().filter(name -> name != null).forEach(name -> {
            final String path = "info.DamageCause." + name.toLowerCase();
            if (!damageCauseList.containsKey(name.toUpperCase())) {
                this.localeFile.get(path, name.toLowerCase().replace("_", " "));
                return;
            }
            else {
                this.localeFile.get(path, damageCauseList.get(name.toUpperCase()));
                return;
            }
        });
        CMIBiome.initialize();
        CMIEntity.initialize();
        CMIEnchantment.initialize();
        CMIPotionEffect.initialize();
        CMIWorld.initialize();
        this.localeFile.get("command.help.output.usage", "&eUsage: &7%usage%");
        this.localeFile.get("command.help.output.cmdInfoFormat", "[command] &f- &e[description]");
        this.localeFile.get("command.help.output.cmdFormat", "&6/[command]&f[arguments]");
        this.localeFile.get("command.help.output.helpPageDescription", "&e* [description]");
        this.localeFile.get("command.help.output.explanation", "&e * [explanation]");
        this.localeFile.get("command.help.output.title", "&e------ ======= &6Help&e &e======= ------");
        this.localeFile.get("command.nocmd.help.info", "&eShows all available commands");
        this.localeFile.get("command.nocmd.help.args", "");
        for (final Map.Entry<String, CMICommand> one2 : CommandsHandler.getCommands().entrySet()) {
            final CMICommand cmd = one2.getValue();
            if (cmd.getAnottation().hidden()) {
                continue;
            }
            if (cmd.getAnottation().test()) {
                continue;
            }
            final CAnnotation cs = cmd.getAnottation();
            final String info = cs.info();
            if (info != null) {
                this.localeFile.get("command." + cmd.getName() + ".help.info", info);
            }
            final String args = cs.args();
            if (args != null) {
                this.localeFile.get("command." + cmd.getName() + ".help.args", args);
            }
            final String[] multiTab = cs.multiTab();
            if (multiTab.length > 0) {
                for (final Object oneT : Arrays.asList(multiTab)) {
                    final StringBuilder str = new StringBuilder();
                    str.append(cmd.getName());
                    str.append(" ");
                    str.append(oneT);
                    this.plugin.getTab().addTabComplete(str.toString());
                }
            }
            else {
                this.plugin.getTab().addTabComplete(cmd.getName());
            }
            final List<String> explanation = Arrays.asList(cs.explanation());
            if (explanation != null && !explanation.isEmpty()) {
                this.localeFile.get("command." + cmd.getName() + ".help.explanation", explanation);
            }
            final Cmd cm = cmd.getCmdClass();
            this.localeFile.setP(cmd.getName());
            cm.getExtra(this.localeFile);
            this.localeFile.resetP();
        }
        this.localeFile.save();
        CMIMessages.consoleMessage("Updated (" + lang + ") language file. Took &6" + (System.currentTimeMillis() - time) + "ms");
        this.localeFile = null;
        return true;
    }
    
    public void reload(final CommandSender player) {
        final Long time = System.currentTimeMillis();
        final boolean configLoaded = this.load(true);
        final boolean langLoaded = this.reloadLanguage();
        this.plugin.getItemManager().loadLocale();
        CMIEntityType.cache.clear();
        CMIWorld.onDisable();
        if (configLoaded && langLoaded) {
            this.plugin.info("reload", player, "feedback", "[ms]", System.currentTimeMillis() - time);
        }
        if (!configLoaded) {
            this.plugin.info("reload", player, "failedConfig", new Object[0]);
        }
        if (!langLoaded) {
            this.plugin.info("reload", player, "failedLocale", new Object[0]);
        }
    }
    
    public ConfigReader getLocaleConfig() {
        if (this.localeFile == null) {
            final File f = new File(this.plugin.getDataFolder(), "Translations" + File.separator + "Locale_" + CMILibConfig.lang + ".yml");
            try {
                this.localeFile = new ConfigReader(f);
            }
            catch (final Exception e1) {
                e1.printStackTrace();
            }
        }
        return this.localeFile;
    }
    
    public CMIItemStack getGUIEmptyField() {
        return this.GUIEmptyField;
    }
    
    public HashMap<Biome, CMIBiome> getBiomeNames() {
        return this.biomeNames;
    }
    
    public CMIItemStack getGUIPreviousPage() {
        return this.GUIPreviousPage;
    }
    
    public CMIItemStack getGUIMiddlePage() {
        return this.GUIMiddlePage;
    }
    
    public CMIItemStack getGUINextPage() {
        return this.GUINextPage;
    }
    
    public ConfigReader getConfigFile() {
        return this.cfg;
    }
    
    public void setConfigFile(final ConfigReader cfg) {
        this.cfg = cfg;
    }
    
    public CMIItemStack getGUIClose() {
        return this.GUIClose;
    }
    
    public CMIItemStack getGUIInfo() {
        return this.GUIInfo;
    }
    
    static {
        CMILibConfig.lang = "EN";
        CMILibConfig.LanguageDownload = true;
        CMILibConfig.autoUpdate = true;
        CMILibConfig.autoFileRemoval = true;
        CMILibConfig.permisionOnError = true;
        CMILibConfig.isPermisionInConsole = true;
        CMILibConfig.monochromeConsole = true;
        CMILibConfig.showMainHelpPage = true;
        CMILibConfig.SimilarCommandChecker = 75;
        CMILibConfig.CommandSorting = true;
        CMILibConfig.isSimilarCommandPrevention = false;
        CMILibConfig.rmcConsoleLog = true;
        CMILibConfig.playerNameForItemStack = true;
        CMILibConfig.OfficialHex = true;
        CMILibConfig.QuirkyHex = true;
    }
}
