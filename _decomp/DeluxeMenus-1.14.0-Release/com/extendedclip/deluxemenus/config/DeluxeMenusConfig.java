// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.config;

import java.util.Collection;
import com.extendedclip.deluxemenus.utils.Constants;
import java.util.regex.Matcher;
import org.bukkit.plugin.Plugin;
import com.extendedclip.deluxemenus.action.ClickActionTask;
import com.extendedclip.deluxemenus.menu.MenuHolder;
import com.extendedclip.deluxemenus.action.ActionType;
import com.extendedclip.deluxemenus.action.ClickAction;
import org.bukkit.Location;
import com.extendedclip.deluxemenus.requirement.HasMetaRequirement;
import com.extendedclip.deluxemenus.utils.VersionHelper;
import com.extendedclip.deluxemenus.requirement.IsNearRequirement;
import com.extendedclip.deluxemenus.utils.LocationUtils;
import com.extendedclip.deluxemenus.requirement.RegexMatchesRequirement;
import com.extendedclip.deluxemenus.requirement.HasExpRequirement;
import com.extendedclip.deluxemenus.requirement.HasMoneyRequirement;
import com.extendedclip.deluxemenus.requirement.InputResultRequirement;
import com.extendedclip.deluxemenus.requirement.JavascriptRequirement;
import com.extendedclip.deluxemenus.requirement.HasPermissionRequirement;
import com.extendedclip.deluxemenus.requirement.HasItemRequirement;
import com.extendedclip.deluxemenus.requirement.wrappers.ItemWrapper;
import com.extendedclip.deluxemenus.requirement.RequirementType;
import com.extendedclip.deluxemenus.requirement.Requirement;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.potion.PotionEffectType;
import org.bukkit.potion.PotionEffect;
import org.bukkit.block.banner.PatternType;
import org.bukkit.inventory.ItemFlag;
import org.bukkit.DyeColor;
import java.util.HashMap;
import com.extendedclip.deluxemenus.action.ClickHandler;
import com.extendedclip.deluxemenus.menu.MenuItem;
import java.util.TreeMap;
import java.util.Map;
import com.extendedclip.deluxemenus.requirement.RequirementList;
import java.util.Collections;
import java.util.ArrayList;
import com.extendedclip.deluxemenus.menu.Menu;
import java.util.Set;
import org.bukkit.configuration.InvalidConfigurationException;
import org.bukkit.configuration.file.YamlConfiguration;
import java.io.OutputStream;
import java.io.InputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import org.bukkit.configuration.file.FileConfiguration;
import java.util.logging.Level;
import com.extendedclip.deluxemenus.utils.DebugLevel;
import java.util.Arrays;
import java.util.Iterator;
import org.bukkit.Material;
import java.util.Locale;
import org.jetbrains.annotations.NotNull;
import com.extendedclip.deluxemenus.DeluxeMenus;
import java.io.File;
import org.bukkit.event.inventory.InventoryType;
import java.util.regex.Pattern;
import java.util.List;

public class DeluxeMenusConfig
{
    public static final List<String> VALID_MATERIALS;
    public static final List<String> VALID_MATERIAL_PREFIXES;
    public static final Pattern DELAY_MATCHER;
    public static final Pattern CHANCE_MATCHER;
    public static final Pattern PLACEHOLDER_PATTERN;
    private static final List<InventoryType> VALID_INVENTORY_TYPES;
    private final String separator;
    private final File menuDirectory;
    private final DeluxeMenus plugin;
    private final List<String> exampleMenus;
    
    private static boolean isValidMaterial(@NotNull final String material) {
        final String lowercaseMaterial = material.toLowerCase(Locale.ROOT);
        if (DeluxeMenusConfig.VALID_MATERIALS.contains(lowercaseMaterial)) {
            return true;
        }
        if (Material.getMaterial(material.toUpperCase(Locale.ROOT)) != null) {
            return true;
        }
        for (final String prefix : DeluxeMenusConfig.VALID_MATERIAL_PREFIXES) {
            if (lowercaseMaterial.startsWith(prefix)) {
                final String[] split = lowercaseMaterial.split("-");
                return split.length >= 2;
            }
        }
        return false;
    }
    
    public DeluxeMenusConfig(final DeluxeMenus plugin) {
        this.separator = File.separator;
        this.exampleMenus = Arrays.asList("basics_menu", "advanced_menu", "requirements_menu");
        this.plugin = plugin;
        this.menuDirectory = new File(this.plugin.getDataFolder() + this.separator + "gui_menus");
        try {
            if (this.menuDirectory.mkdirs()) {
                DeluxeMenus.debug(DebugLevel.HIGH, Level.INFO, "Individual menus directory did not exist.", "Created directory: plugins" + this.separator + "DeluxeMenus" + this.separator + "gui_menus");
            }
        }
        catch (final SecurityException e) {
            DeluxeMenus.debug(DebugLevel.HIGHEST, Level.WARNING, "Something went wrong while creating directory: plugins" + this.separator + "DeluxeMenus" + this.separator + "gui_menus");
        }
    }
    
    public static boolean containsPlaceholders(final String text) {
        return DeluxeMenusConfig.PLACEHOLDER_PATTERN.matcher(text).find();
    }
    
    public boolean loadDefConfig() {
        if (this.checkConfig(null, "config.yml", true) == null) {
            return false;
        }
        final FileConfiguration c = this.plugin.getConfig();
        c.options().header("DeluxeMenus " + this.plugin.getDescription().getVersion() + " main configuration file\n\nA full wiki on how to use this plugin can be found at:\nhttps://wiki.helpch.at/clips-plugins/deluxemenus\n");
        c.addDefault("debug", (Object)"HIGHEST");
        c.addDefault("check_updates", (Object)true);
        c.options().copyDefaults(true);
        if (!c.contains("gui_menus")) {
            this.createMenuExamples(c);
        }
        else {
            this.plugin.saveConfig();
            this.plugin.reloadConfig();
        }
        return true;
    }
    
    private void createMenuExamples(final FileConfiguration c) {
        for (String name : this.exampleMenus) {
            final File menuFile = new File(this.menuDirectory.getPath(), name + ".yml");
            try {
                menuFile.createNewFile();
            }
            catch (final IOException e) {
                e.printStackTrace();
                continue;
            }
            this.saveResourceToFile(name + ".yml", menuFile);
            c.set("gui_menus." + name + ".file", (Object)menuFile.getName());
        }
        this.plugin.saveConfig();
        this.plugin.reloadConfig();
    }
    
    private boolean saveResourceToFile(final String resource, final File file) {
        try {
            final InputStream is = this.plugin.getResource(resource);
            final byte[] buffer = new byte[is.available()];
            is.read(buffer);
            final OutputStream os = new FileOutputStream(file);
            os.write(buffer);
            return true;
        }
        catch (final NullPointerException | IOException ex) {
            ex.printStackTrace();
            DeluxeMenus.debug(DebugLevel.HIGHEST, Level.SEVERE, "Failed to save default settings for:" + file.getName() + " from resource:" + resource);
            return false;
        }
    }
    
    public FileConfiguration checkConfig(final String folder, final String fileName, final boolean create) {
        File directory;
        if (folder != null) {
            directory = new File(this.plugin.getDataFolder() + this.separator + folder + this.separator);
        }
        else {
            directory = new File(this.plugin.getDataFolder() + this.separator);
        }
        try {
            if (!directory.exists()) {
                return null;
            }
        }
        catch (final SecurityException e) {
            return null;
        }
        final File configFile = new File(directory.getPath(), fileName);
        if (create) {
            try {
                configFile.createNewFile();
            }
            catch (final IOException e2) {
                e2.printStackTrace();
                return null;
            }
        }
        if (!configFile.exists()) {
            return null;
        }
        return this.checkConfig(configFile);
    }
    
    private FileConfiguration checkConfig(final File f) {
        final FileConfiguration config = (FileConfiguration)new YamlConfiguration();
        try {
            config.load(f);
            return config;
        }
        catch (final IOException e) {
            DeluxeMenus.debug(DebugLevel.HIGHEST, Level.SEVERE, "Could not read file: " + f.getName());
            DeluxeMenus.printStacktrace("Could not read file: " + f.getName(), (Throwable)e);
            return null;
        }
        catch (final InvalidConfigurationException e2) {
            DeluxeMenus.debug(DebugLevel.HIGHEST, Level.SEVERE, "Detected invalid configuration in file: " + f.getName());
            DeluxeMenus.printStacktrace("Detected invalid configuration in file: " + f.getName(), (Throwable)e2);
            return null;
        }
    }
    
    public boolean loadGUIMenu(final String menu) {
        if (this.checkConfig(null, "config.yml", false) == null) {
            return false;
        }
        final FileConfiguration c = this.plugin.getConfig();
        if (!c.contains("gui_menus")) {
            return false;
        }
        if (!c.isConfigurationSection("gui_menus")) {
            return false;
        }
        final Set<String> keys = c.getConfigurationSection("gui_menus").getKeys(false);
        if (keys.isEmpty()) {
            return false;
        }
        if (!keys.contains(menu)) {
            return false;
        }
        if (c.contains("gui_menus." + menu + ".file")) {
            this.loadMenuFromFile(menu);
        }
        else {
            this.loadMenu(c, menu, true);
        }
        return true;
    }
    
    public int loadGUIMenus() {
        if (this.checkConfig(null, "config.yml", false) == null) {
            return 0;
        }
        final FileConfiguration c = this.plugin.getConfig();
        if (!c.contains("gui_menus")) {
            return 0;
        }
        if (!c.isConfigurationSection("gui_menus")) {
            return 0;
        }
        final Set<String> keys = c.getConfigurationSection("gui_menus").getKeys(false);
        if (keys == null || keys.isEmpty()) {
            return 0;
        }
        for (String key : keys) {
            if (c.contains("gui_menus." + key + ".file")) {
                this.loadMenuFromFile(key);
            }
            else {
                this.loadMenu(c, key, true);
            }
        }
        return Menu.getLoadedMenuSize();
    }
    
    public boolean loadMenuFromFile(final String menuName) {
        final String fileName = this.plugin.getConfig().getString("gui_menus." + menuName + ".file");
        if (!fileName.endsWith(".yml")) {
            DeluxeMenus.debug(DebugLevel.HIGHEST, Level.SEVERE, "Filename specified for menu: " + menuName + " is not a .yml file!", "Make sure that the file name to load this menu from is specified as a .yml file!", "Skipping loading of menu: " + menuName);
            return false;
        }
        final File f = new File(this.menuDirectory.getPath(), fileName);
        if (!f.exists()) {
            DeluxeMenus.debug(DebugLevel.HIGHEST, Level.INFO, f.getName() + " does not exist!");
            try {
                final File folder = f.getParentFile();
                if (!folder.exists()) {
                    folder.mkdirs();
                }
                f.createNewFile();
                if (!this.saveResourceToFile("default_menu.yml", f)) {
                    DeluxeMenus.debug(DebugLevel.HIGHEST, Level.WARNING, "Failed to create a default menu file for menu: " + menuName, "Skipping loading menu: " + menuName);
                    return false;
                }
                DeluxeMenus.debug(DebugLevel.HIGHEST, Level.INFO, f.getName() + " created! Add your menu options to this file and use /dm reload to load it!");
            }
            catch (final IOException e) {
                DeluxeMenus.debug(DebugLevel.HIGHEST, Level.SEVERE, "Could not create menu file: plugins" + this.separator + "DeluxeMenus" + this.separator + "gui_menus" + this.separator + fileName);
                return false;
            }
        }
        final FileConfiguration cfg = this.checkConfig(f);
        if (cfg == null) {
            DeluxeMenus.debug(DebugLevel.HIGHEST, Level.WARNING, "Menu: " + menuName + " in file: " + fileName + " not loaded.");
            return false;
        }
        if (cfg.getKeys(false) == null || cfg.getKeys(false).isEmpty()) {
            DeluxeMenus.debug(DebugLevel.HIGH, Level.INFO, "Menu config: " + f.getName() + " is empty! Creating default config example...");
            this.saveResourceToFile("default_menu.yml", f);
            return false;
        }
        this.loadMenu(cfg, menuName, false);
        return Menu.getMenu(menuName) != null;
    }
    
    public void loadMenu(final FileConfiguration c, final String key, final boolean mainConfig) {
        if (mainConfig) {
            DeluxeMenus.debug(DebugLevel.HIGHEST, Level.WARNING, "Menu: " + key + " does not have a file specified in config.yml! Creating menus in the config.yml file is deprecated and will be removed in a future version! Please migrate your menus to individual files in the gui_menus directory! For more information see: https://wiki.helpch.at/clips-plugins/deluxemenus/external-menus");
        }
        String pre = "gui_menus." + key;
        if (!mainConfig) {
            pre = "";
        }
        if (!c.contains(pre + "menu_title")) {
            DeluxeMenus.debug(DebugLevel.HIGHEST, Level.SEVERE, "Menu title for menu: " + key + " is not present!", "Skipping menu: " + key);
            return;
        }
        String title = null;
        if (c.isString(pre + "menu_title")) {
            title = c.getString(pre + "menu_title");
        }
        else if (c.isList(pre + "menu_title")) {
            title = c.getStringList(pre + "menu_title").get(0);
        }
        if (title == null || title.isEmpty()) {
            DeluxeMenus.debug(DebugLevel.HIGHEST, Level.SEVERE, "Menu title for menu: " + key + " is invalid!", "Skipping menu: " + key);
            return;
        }
        InventoryType type = null;
        if (c.contains(pre + "inventory_type")) {
            try {
                final InventoryType inventoryType = InventoryType.valueOf(c.getString(pre + "inventory_type").toUpperCase());
                type = (DeluxeMenusConfig.VALID_INVENTORY_TYPES.contains(inventoryType) ? inventoryType : InventoryType.CHEST);
            }
            catch (final Exception ex) {
                DeluxeMenus.debug(DebugLevel.HIGHEST, Level.WARNING, "Inventory type for menu: " + key + " is invalid!", "Valid Inventory types: " + Arrays.toString(DeluxeMenusConfig.VALID_INVENTORY_TYPES.toArray()), "Defaulting to CHEST inventory type.");
            }
        }
        if (c.isString(pre + "menu_title")) {
            title = c.getString(pre + "menu_title");
        }
        else if (c.isList(pre + "menu_title")) {
            title = c.getStringList(pre + "menu_title").get(0);
        }
        final List<String> openCommands = new ArrayList<String>();
        if (c.contains(pre + "open_command")) {
            if (c.isString(pre + "open_command") && !c.getString(pre + "open_command").isEmpty()) {
                final String cmd = c.getString(pre + "open_command");
                if (cmd == null) {
                    DeluxeMenus.debug(DebugLevel.HIGHEST, Level.SEVERE, "open_command specified for menu: " + key + " is null!", "Skipping menu: " + key);
                    return;
                }
                if (Menu.isMenuCommand(cmd)) {
                    DeluxeMenus.debug(DebugLevel.HIGHEST, Level.SEVERE, "open_command specified for menu: " + key + " already exists for another menu!", "Skipping menu: " + key);
                    return;
                }
                openCommands.add(cmd.toLowerCase());
            }
            else if (c.isList(pre + "open_command") && !c.getStringList(pre + "open_command").isEmpty()) {
                final List<String> cmds = c.getStringList(pre + "open_command");
                for (String cmd2 : cmds) {
                    if (Menu.isMenuCommand(cmd2)) {
                        DeluxeMenus.debug(DebugLevel.HIGHEST, Level.WARNING, "command: " + cmd2 + " specified for menu: " + key + " already exists for another menu!", "Skipping command: " + cmd2 + " in menu: " + key);
                    }
                    else {
                        openCommands.add(cmd2.toLowerCase());
                    }
                }
            }
        }
        int size = 54;
        if (type == null || type == InventoryType.CHEST) {
            if (!c.contains(pre + "size")) {
                DeluxeMenus.debug(DebugLevel.HIGHEST, Level.INFO, "Menu size for menu: " + key + " is not present!", "Using default size of 54");
            }
            else {
                size = c.getInt(pre + "size");
                if ((size + 1) % 9 == 0) {
                    ++size;
                }
                if ((size - 1) % 9 == 0) {
                    --size;
                }
                if (size < 9) {
                    DeluxeMenus.debug(DebugLevel.HIGHEST, Level.INFO, "Menu size for menu: " + key + " is lower than 9", "Defaulting to 9.");
                    size = 9;
                }
                if (size > 54) {
                    DeluxeMenus.debug(DebugLevel.HIGHEST, Level.WARNING, "Menu size for menu: " + key + " is higher than 54", "Defaulting to 54.");
                    size = 54;
                }
                if (size % 9 != 0) {
                    DeluxeMenus.debug(DebugLevel.HIGHEST, Level.WARNING, "Menu size for menu: " + key + " is not a multiple of 9", "Defaulting to 54.");
                    size = 54;
                }
            }
        }
        else {
            switch (type) {
                case BEACON:
                case COMPOSTER: {
                    DeluxeMenus.debug(DebugLevel.LOWEST, Level.INFO, "TYPE IS: " + type + ". Setting size to: 1");
                    size = 1;
                    break;
                }
                case ENCHANTING:
                case STONECUTTER: {
                    DeluxeMenus.debug(DebugLevel.LOWEST, Level.INFO, "TYPE IS: " + type + ". Setting size to: 2");
                    size = 2;
                    break;
                }
                case CARTOGRAPHY:
                case GRINDSTONE:
                case BLAST_FURNACE:
                case FURNACE:
                case SMOKER:
                case SMITHING:
                case ANVIL: {
                    DeluxeMenus.debug(DebugLevel.LOWEST, Level.INFO, "TYPE IS: " + type + ". Setting size to: 3");
                    size = 3;
                    break;
                }
                case LOOM: {
                    DeluxeMenus.debug(DebugLevel.LOWEST, Level.INFO, "TYPE IS: " + type + ". Setting size to: 4");
                    size = 4;
                    break;
                }
                case BREWING:
                case HOPPER: {
                    DeluxeMenus.debug(DebugLevel.LOWEST, Level.INFO, "TYPE IS: " + type + ". Setting size to: 5");
                    size = 5;
                    break;
                }
                case DISPENSER:
                case DROPPER: {
                    DeluxeMenus.debug(DebugLevel.LOWEST, Level.INFO, "TYPE IS: " + type + ". Setting size to: 9");
                    size = 9;
                    break;
                }
                case WORKBENCH: {
                    DeluxeMenus.debug(DebugLevel.LOWEST, Level.INFO, "TYPE IS: " + type + ". Setting size to: 10");
                    size = 10;
                    break;
                }
            }
        }
        RequirementList orl = null;
        if (c.contains(pre + "open_requirement")) {
            orl = this.getRequirements(c, pre + "open_requirement");
        }
        final Map<Integer, TreeMap<Integer, MenuItem>> items = this.loadMenuItems(c, key, mainConfig);
        if (items == null || items.isEmpty()) {
            DeluxeMenus.debug(DebugLevel.HIGHEST, Level.SEVERE, "Failed to load menu items for menu: " + key, "Skipping menu: " + key);
            return;
        }
        Menu menu = null;
        if (openCommands.isEmpty()) {
            menu = new Menu(key, title, items, size);
        }
        else {
            final boolean registerCommand = c.getBoolean(pre + "register_command", false);
            List<String> args = null;
            if (c.contains(pre + "args")) {
                if (c.isList(pre + "args")) {
                    args = c.getStringList(pre + "args");
                }
                if (c.isString(pre + "args")) {
                    args = Collections.singletonList(c.getString(pre + "args"));
                }
            }
            menu = new Menu(key, title, items, size, openCommands, registerCommand, args);
            menu.setArgUsageMessage(c.getString(pre + "args_usage_message", (String)null));
        }
        if (type != null) {
            menu.setInventoryType(type);
        }
        if (orl != null && orl.getRequirements() != null) {
            menu.setOpenRequirements(orl);
        }
        if (c.contains(pre + "open_commands")) {
            final ClickHandler openHandler = this.getClickHandler(c, pre + "open_commands");
            if (openHandler != null) {
                menu.setOpenHandler(openHandler);
            }
        }
        if (c.contains(pre + "close_commands")) {
            final ClickHandler closeHandler = this.getClickHandler(c, pre + "close_commands");
            if (closeHandler != null) {
                menu.setCloseHandler(closeHandler);
            }
        }
        int updateInterval = 10;
        if (c.contains(pre + "update_interval")) {
            final int update = c.getInt(pre + "update_interval");
            if (update >= 1) {
                updateInterval = update;
            }
        }
        menu.setUpdateInterval(updateInterval);
    }
    
    private Map<Integer, TreeMap<Integer, MenuItem>> loadMenuItems(final FileConfiguration c, final String name, final boolean mainConfig) {
        String itemsPath = "gui_menus." + name + ".items";
        if (!mainConfig) {
            itemsPath = "items";
        }
        if (!c.contains(itemsPath) || !c.isConfigurationSection(itemsPath)) {
            return null;
        }
        final Set<String> itemKeys = c.getConfigurationSection(itemsPath).getKeys(false);
        if (itemKeys == null || itemKeys.isEmpty()) {
            return null;
        }
        final Map<Integer, TreeMap<Integer, MenuItem>> menuItems = new HashMap<Integer, TreeMap<Integer, MenuItem>>();
        for (String key : itemKeys) {
            final String currentPath = itemsPath + "." + key;
            if (!c.contains(currentPath + "material")) {
                DeluxeMenus.debug(DebugLevel.HIGHEST, Level.WARNING, "Material for item: " + key + " in menu: " + name + " is not present!", "Skipping item: " + key);
            }
            else {
                final MenuItem menuItem = new MenuItem();
                final String material = c.getString(currentPath + "material");
                final String lowercaseMaterial = material.toLowerCase(Locale.ROOT);
                if (!isValidMaterial(lowercaseMaterial)) {
                    DeluxeMenus.debug(DebugLevel.HIGHEST, Level.WARNING, "Material for item: " + key + " in menu: " + name + " is not valid!", "Skipping item: " + key);
                }
                else {
                    menuItem.setConfigMaterial(material);
                    menuItem.setConfigBaseColor((c.contains(currentPath + "base_color") && c.isString(currentPath + "base_color")) ? DyeColor.valueOf(c.getString(currentPath + "base_color", "WHITE").toUpperCase(Locale.getDefault())) : null);
                    menuItem.setSlot(c.getInt(currentPath + "slot", 0));
                    menuItem.setConfigAmount(c.getInt(currentPath + "amount", -1));
                    menuItem.setConfigDynamicAmount(c.getString(currentPath + "dynamic_amount", (String)null));
                    menuItem.setCustomModelData(c.getString(currentPath + "model_data", (String)null));
                    menuItem.setConfigDisplayName(c.getString(currentPath + "display_name"));
                    if (c.isList(currentPath + "lore")) {
                        menuItem.setConfigLore(c.getStringList(currentPath + "lore"));
                    }
                    menuItem.setRGB(c.getString(currentPath + "rgb", (String)null));
                    menuItem.setUnbreakable(c.getBoolean(currentPath + "unbreakable", false));
                    menuItem.setUpdatePlaceholders(c.getBoolean(currentPath + "update", false));
                    menuItem.setHideAttributes(c.getBoolean(currentPath + "hide_attributes", false));
                    menuItem.setHideUnbreakable(c.getBoolean(currentPath + "hide_unbreakable", false));
                    menuItem.setHideEnchants(c.getBoolean(currentPath + "hide_enchantments", false));
                    menuItem.setHidePotionEffects(c.getBoolean(currentPath + "hide_effects", false));
                    menuItem.setNbtString(c.getString(currentPath + "nbt_string", (String)null));
                    menuItem.setNbtInt(c.getString(currentPath + "nbt_int", (String)null));
                    menuItem.setNbtStrings(c.getStringList(currentPath + "nbt_strings"));
                    menuItem.setNbtInts(c.getStringList(currentPath + "nbt_ints"));
                    menuItem.setPriority(c.getInt(currentPath + "priority", 1));
                    if (c.contains(currentPath + "item_flags")) {
                        if (c.isString(currentPath + "item_flags")) {
                            final String flagAsString = c.getString(currentPath + "item_flags");
                            try {
                                final ItemFlag flag = ItemFlag.valueOf(flagAsString.toUpperCase());
                                menuItem.setItemFlags(Collections.singletonList(flag));
                            }
                            catch (final IllegalArgumentException | NullPointerException ignored) {
                                DeluxeMenus.debug(DebugLevel.HIGHEST, Level.WARNING, "Item flag: " + flagAsString + " for item: " + key + " in menu: " + name + " is not a valid item flag!");
                            }
                        }
                        else {
                            final List<ItemFlag> flags = new ArrayList<ItemFlag>();
                            for (String flagAsString2 : c.getStringList(currentPath + "item_flags")) {
                                try {
                                    flags.add(ItemFlag.valueOf(flagAsString2.toUpperCase()));
                                }
                                catch (final Exception ignored2) {
                                    DeluxeMenus.debug(DebugLevel.HIGHEST, Level.WARNING, "Item flag: " + flagAsString2 + " for item: " + key + " in menu: " + name + " is not a valid item flag!");
                                }
                            }
                            if (!flags.isEmpty()) {
                                menuItem.setItemFlags(flags);
                            }
                        }
                    }
                    if (c.contains(currentPath + "data")) {
                        if (c.isInt(currentPath + "data")) {
                            menuItem.setConfigData((short)c.getInt(currentPath + "data"));
                        }
                        else {
                            final String dataString = c.getString(currentPath + "data", "");
                            if (dataString.startsWith("placeholder-")) {
                                final String[] parts = dataString.split("-", 2);
                                if (parts.length < 2) {
                                    DeluxeMenus.debug(DebugLevel.HIGHEST, Level.WARNING, "Placeholder for data in item: " + key + " in menu " + name + " is not the valid format!", "Valid format: placeholder-<placeholder>", "Skipping item: " + key);
                                    continue;
                                }
                                if (containsPlaceholders(parts[1])) {
                                    menuItem.setPlaceholderData(parts[1]);
                                }
                            }
                        }
                    }
                    if (c.contains(currentPath + "banner_meta") && c.isList(currentPath + "banner_meta")) {
                        final List<org.bukkit.block.banner.Pattern> bannerMeta = new ArrayList<org.bukkit.block.banner.Pattern>();
                        for (String e : c.getStringList(currentPath + "banner_meta")) {
                            if (!e.contains(";")) {
                                DeluxeMenus.debug(DebugLevel.HIGHEST, Level.WARNING, "Banner Meta for item: " + key + ", meta entry: " + e + " is invalid! Skipping this entry!");
                            }
                            else {
                                final String[] metaParts = e.split(";", 2);
                                if (metaParts.length != 2) {
                                    DeluxeMenus.debug(DebugLevel.HIGHEST, Level.WARNING, "Banner Meta for item: " + key + ", meta entry: " + e + " is invalid! Skipping this entry!");
                                }
                                else {
                                    DyeColor color;
                                    PatternType type;
                                    try {
                                        color = DyeColor.valueOf(metaParts[0].toUpperCase());
                                        type = PatternType.valueOf(metaParts[1].toUpperCase());
                                    }
                                    catch (final IllegalArgumentException exception) {
                                        DeluxeMenus.debug(DebugLevel.HIGHEST, Level.WARNING, "Banner Meta for item: " + key + ", meta entry: " + e + " is invalid! Skipping this entry!");
                                        DeluxeMenus.printStacktrace("Banner Meta for item: " + key + ", meta entry: " + e + " is invalid! Skipping this entry!", (Throwable)exception);
                                        continue;
                                    }
                                    bannerMeta.add(new org.bukkit.block.banner.Pattern(color, type));
                                }
                            }
                        }
                        if (!bannerMeta.isEmpty()) {
                            menuItem.setBannerMeta(bannerMeta);
                            menuItem.setHidePotionEffects(true);
                        }
                    }
                    if (c.contains(currentPath + "potion_effects") && c.isList(currentPath + "potion_effects")) {
                        final List<PotionEffect> potionEffects = new ArrayList<PotionEffect>();
                        for (String e : c.getStringList(currentPath + "potion_effects")) {
                            try {
                                if (!e.contains(";")) {
                                    DeluxeMenus.debug(DebugLevel.HIGHEST, Level.WARNING, "Potion Meta for item: " + key + ", meta entry: " + e + " is invalid! Skipping this entry!");
                                }
                                else {
                                    final String[] metaParts = e.split(";", 3);
                                    if (metaParts.length != 3) {
                                        DeluxeMenus.debug(DebugLevel.HIGHEST, Level.WARNING, "Potion Meta for item: " + key + ", meta entry: " + e + " is invalid! Skipping this entry!");
                                    }
                                    else {
                                        final PotionEffectType type2 = PotionEffectType.getByName(metaParts[0]);
                                        final int duration = Integer.parseInt(metaParts[1]);
                                        final int amplifier = Integer.parseInt(metaParts[2]);
                                        if (type2 == null) {
                                            DeluxeMenus.debug(DebugLevel.HIGHEST, Level.WARNING, "Potion Meta for item: " + key + ", meta entry: " + e + " is invalid! Skipping this entry!");
                                        }
                                        else {
                                            potionEffects.add(type2.createEffect(duration, amplifier));
                                        }
                                    }
                                }
                            }
                            catch (final Exception ex) {
                                DeluxeMenus.debug(DebugLevel.HIGHEST, Level.WARNING, "Potion Meta for item: " + key + ", meta entry: " + e + " is invalid! Skipping this entry!");
                            }
                        }
                        if (!potionEffects.isEmpty()) {
                            menuItem.setPotionEffects(potionEffects);
                        }
                    }
                    if (c.contains(currentPath + "enchantments")) {
                        final List<String> enchantments = c.getStringList(currentPath + "enchantments");
                        if (!enchantments.isEmpty()) {
                            final Map<Enchantment, Integer> enchants = new HashMap<Enchantment, Integer>();
                            for (String e2 : enchantments) {
                                if (e2.contains(";")) {
                                    final String[] parts2 = e2.split(";");
                                    if (parts2.length == 2) {
                                        final Enchantment enc = Enchantment.getByName(parts2[0].toUpperCase());
                                        int level = 1;
                                        if (enc != null) {
                                            try {
                                                level = Integer.parseInt(parts2[1]);
                                            }
                                            catch (final NumberFormatException ex2) {
                                                DeluxeMenus.debug(DebugLevel.HIGHEST, Level.WARNING, "Enchantment level is incorrect for item " + key + " in menu " + name);
                                            }
                                            enchants.put(enc, level);
                                        }
                                        else {
                                            DeluxeMenus.debug(DebugLevel.HIGHEST, Level.WARNING, "Enchantment " + parts2[0] + " for item " + key + " in menu " + name + " is not a valid enchantment name!");
                                        }
                                    }
                                    else {
                                        DeluxeMenus.debug(DebugLevel.HIGHEST, Level.WARNING, "Enchantment format is incorrect for item " + key + " in GUI " + name, "Correct format: - '<Enchantment name>;<level>");
                                    }
                                }
                                else {
                                    DeluxeMenus.debug(DebugLevel.HIGHEST, Level.WARNING, "Enchantment format is incorrect for item " + key + " in GUI " + name, "Correct format: - '<Enchantment name>;<level>");
                                }
                            }
                            if (!enchants.isEmpty()) {
                                menuItem.setEnchantments(enchants);
                            }
                        }
                    }
                    if (c.contains(currentPath + "view_requirement")) {
                        menuItem.setViewRequirements(this.getRequirements(c, currentPath + "view_requirement"));
                    }
                    if (c.contains(currentPath + "click_commands")) {
                        menuItem.setClickHandler(this.getClickHandler(c, currentPath + "click_commands"));
                        if (c.contains(currentPath + "click_requirement")) {
                            menuItem.setClickRequirements(this.getRequirements(c, currentPath + "click_requirement"));
                        }
                    }
                    if (c.contains(currentPath + "left_click_commands")) {
                        menuItem.setLeftClickHandler(this.getClickHandler(c, currentPath + "left_click_commands"));
                        if (c.contains(currentPath + "left_click_requirement")) {
                            menuItem.setLeftClickRequirements(this.getRequirements(c, currentPath + "left_click_requirement"));
                        }
                    }
                    if (c.contains(currentPath + "right_click_commands")) {
                        menuItem.setRightClickHandler(this.getClickHandler(c, currentPath + "right_click_commands"));
                        if (c.contains(currentPath + "right_click_requirement")) {
                            menuItem.setRightClickRequirements(this.getRequirements(c, currentPath + "right_click_requirement"));
                        }
                    }
                    if (c.contains(currentPath + "shift_left_click_commands")) {
                        menuItem.setShiftLeftClickHandler(this.getClickHandler(c, currentPath + "shift_left_click_commands"));
                        if (c.contains(currentPath + "shift_left_click_requirement")) {
                            menuItem.setShiftLeftClickRequirements(this.getRequirements(c, currentPath + "shift_left_click_requirement"));
                        }
                    }
                    if (c.contains(currentPath + "shift_right_click_commands")) {
                        menuItem.setShiftRightClickHandler(this.getClickHandler(c, currentPath + "shift_right_click_commands"));
                        if (c.contains(currentPath + "shift_right_click_requirement")) {
                            menuItem.setShiftRightClickRequirements(this.getRequirements(c, currentPath + "shift_right_click_requirement"));
                        }
                    }
                    if (c.contains(currentPath + "middle_click_commands")) {
                        menuItem.setMiddleClickHandler(this.getClickHandler(c, currentPath + "middle_click_commands"));
                        if (c.contains(currentPath + "middle_click_requirement")) {
                            menuItem.setMiddleClickRequirements(this.getRequirements(c, currentPath + "middle_click_requirement"));
                        }
                    }
                    final List<Integer> slots = new ArrayList<Integer>();
                    if (c.contains(currentPath + "slots") && c.isList(currentPath + "slots")) {
                        final List<String> confSlots = c.getStringList(currentPath + "slots");
                        for (final String slot : confSlots) {
                            final String[] values = slot.split("-", 2);
                            if (values.length == 2) {
                                for (int i = Integer.parseInt(values[0]); i <= Integer.parseInt(values[1]); ++i) {
                                    slots.add(i);
                                }
                            }
                            else {
                                slots.add(Integer.parseInt(slot));
                            }
                        }
                    }
                    else {
                        slots.add(c.getInt(currentPath + "slot", 0));
                    }
                    for (final int slot2 : slots) {
                        TreeMap<Integer, MenuItem> slotPriorityMap;
                        if (!menuItems.containsKey(slot2) || menuItems.get(slot2) == null) {
                            slotPriorityMap = new TreeMap<Integer, MenuItem>();
                            menuItems.put(slot2, slotPriorityMap);
                        }
                        else {
                            slotPriorityMap = menuItems.get(slot2);
                        }
                        final MenuItem clone = menuItem.clone();
                        clone.setSlot(slot2);
                        slotPriorityMap.put(menuItem.getPriority(), clone);
                    }
                }
            }
        }
        return menuItems;
    }
    
    private RequirementList getRequirements(final FileConfiguration c, final String path) {
        this.debug("requirement path: " + path);
        final List<Requirement> requirements = new ArrayList<Requirement>();
        if (!c.contains(path + ".requirements")) {
            this.debug("requirements list was not found");
            return null;
        }
        this.debug("found requirements list");
        for (String key : c.getConfigurationSection(path + ".requirements").getKeys(false)) {
            this.debug("requirement: " + key + " from requirements list");
            final String rPath = path + ".requirements." + key;
            if (!c.contains(rPath + ".type")) {
                DeluxeMenus.debug(DebugLevel.HIGHEST, Level.WARNING, "No type set for requirement: " + key + " for path: " + rPath);
            }
            else {
                final RequirementType type = RequirementType.getType(c.getString(rPath + ".type"));
                if (type == null) {
                    DeluxeMenus.debug(DebugLevel.HIGHEST, Level.WARNING, "Requirement type at path: " + rPath + " is not a valid requirement type!");
                }
                else {
                    this.debug("Requirement type: " + type.name());
                    Requirement req = null;
                    switch (type) {
                        case HAS_ITEM:
                        case DOES_NOT_HAVE_ITEM: {
                            final ItemWrapper wrapper = new ItemWrapper();
                            if (c.contains(rPath + ".material")) {
                                try {
                                    if (!containsPlaceholders(c.getString(rPath + ".material"))) {
                                        Material.valueOf(c.getString(rPath + ".material").toUpperCase());
                                    }
                                }
                                catch (final Exception ex) {
                                    DeluxeMenus.debug(DebugLevel.HIGHEST, Level.WARNING, "has item requirement at path: " + rPath + " does not specify a valid Material name!");
                                    break;
                                }
                                wrapper.setMaterial(c.getString(rPath + ".material"));
                                wrapper.setAmount(c.getInt(rPath + ".amount", 1));
                                wrapper.hasData(c.contains(rPath + ".data") && c.isInt(rPath + ".data"));
                                wrapper.setData((short)c.getInt(rPath + ".data", 0));
                                if (c.isString(rPath + ".name")) {
                                    wrapper.setName(c.getString(rPath + ".name"));
                                }
                                if (c.isString(rPath + ".lore")) {
                                    wrapper.setLore(c.getString(rPath + ".lore"));
                                }
                                if (c.isList(rPath + ".lore")) {
                                    wrapper.setLoreList(c.getStringList(rPath + ".lore"));
                                }
                                wrapper.setStrict(c.getBoolean(rPath + ".strict", false));
                                wrapper.setArmor(c.getBoolean(rPath + ".armor", false));
                                wrapper.setOffhand(c.getBoolean(rPath + ".offhand", false));
                                if (c.contains(rPath + ".model_data") && c.isInt(rPath + ".model_data")) {
                                    wrapper.setCustomData(c.getInt(rPath + ".model_data"));
                                }
                                else {
                                    wrapper.setCustomData(c.getInt(rPath + ".modeldata", 0));
                                }
                                if (c.contains(rPath + ".name_contains")) {
                                    wrapper.setNameContains(c.getBoolean(rPath + ".name_contains"));
                                }
                                else {
                                    wrapper.setNameContains(c.getBoolean(rPath + ".name-contains", false));
                                }
                                if (c.contains(rPath + ".name_ignorecase")) {
                                    wrapper.setNameContains(c.getBoolean(rPath + ".name_ignorecase"));
                                }
                                else {
                                    wrapper.setNameContains(c.getBoolean(rPath + ".name-ignorecase", false));
                                }
                                if (c.contains(rPath + ".lore_contains")) {
                                    wrapper.setLoreContains(c.getBoolean(rPath + ".lore_contains"));
                                }
                                else {
                                    wrapper.setLoreContains(c.getBoolean(rPath + ".lore-contains", false));
                                }
                                if (c.contains(rPath + ".lore_ignorecase")) {
                                    wrapper.setLoreContains(c.getBoolean(rPath + ".lore_ignorecase"));
                                }
                                else {
                                    wrapper.setLoreContains(c.getBoolean(rPath + ".lore-ignorecase", false));
                                }
                                final boolean invert = type == RequirementType.DOES_NOT_HAVE_ITEM;
                                req = new HasItemRequirement(wrapper, invert);
                                break;
                            }
                            DeluxeMenus.debug(DebugLevel.HIGHEST, Level.WARNING, "has item requirement at path: " + rPath + " does not contain a material: entry!");
                            break;
                        }
                        case HAS_PERMISSION:
                        case DOES_NOT_HAVE_PERMISSION: {
                            if (c.contains(rPath + ".permission")) {
                                final boolean invert = type == RequirementType.DOES_NOT_HAVE_PERMISSION;
                                req = new HasPermissionRequirement(c.getString(rPath + ".permission"), invert);
                                break;
                            }
                            DeluxeMenus.debug(DebugLevel.HIGHEST, Level.WARNING, "Has Permission requirement at path: " + rPath + " does not contain a permission: entry");
                            break;
                        }
                        case JAVASCRIPT: {
                            if (c.contains(rPath + ".expression")) {
                                req = new JavascriptRequirement(c.getString(rPath + ".expression"));
                                break;
                            }
                            DeluxeMenus.debug(DebugLevel.HIGHEST, Level.WARNING, "Javascript requirement at path: " + rPath + " does not contain an expression: entry");
                            break;
                        }
                        case EQUAL_TO:
                        case NOT_EQUAL_TO:
                        case GREATER_THAN:
                        case GREATER_THAN_EQUAL_TO:
                        case LESS_THAN:
                        case LESS_THAN_EQUAL_TO:
                        case STRING_CONTAINS:
                        case STRING_EQUALS:
                        case STRING_EQUALS_IGNORECASE:
                        case STRING_DOES_NOT_CONTAIN:
                        case STRING_DOES_NOT_EQUAL:
                        case STRING_DOES_NOT_EQUAL_IGNORECASE: {
                            if (c.contains(rPath + ".input") && c.contains(rPath + ".output")) {
                                req = new InputResultRequirement(type, c.getString(rPath + ".input"), c.getString(rPath + ".output"));
                                break;
                            }
                            DeluxeMenus.debug(DebugLevel.HIGHEST, Level.WARNING, "Requirement at path: " + rPath + " does not contain the input: and/or the output: entries");
                            break;
                        }
                        case HAS_MONEY:
                        case DOES_NOT_HAVE_MONEY: {
                            if (c.contains(rPath + ".amount") || c.contains(rPath + ".placeholder")) {
                                final boolean invert = type == RequirementType.DOES_NOT_HAVE_MONEY;
                                req = new HasMoneyRequirement(c.getDouble(rPath + ".amount"), invert, c.getString(rPath + ".placeholder", (String)null));
                                break;
                            }
                            DeluxeMenus.debug(DebugLevel.HIGHEST, Level.WARNING, "Has Money requirement at path: " + rPath + " does not contain an amount: entry");
                            break;
                        }
                        case HAS_EXP:
                        case DOES_NOT_HAVE_EXP: {
                            if (!c.contains(rPath + ".amount")) {
                                DeluxeMenus.debug(DebugLevel.HIGHEST, Level.WARNING, "Has Exp requirement at path: " + rPath + " does not contain an amount: entry");
                                break;
                            }
                            if (!containsPlaceholders(c.getString(rPath + ".amount")) && !c.isInt(rPath + ".amount")) {
                                DeluxeMenus.debug(DebugLevel.HIGHEST, Level.WARNING, "Value at path: " + rPath + ".amount is not a placeholder or a number");
                                break;
                            }
                            final boolean invert = type == RequirementType.DOES_NOT_HAVE_EXP;
                            req = new HasExpRequirement(c.getString(rPath + ".amount"), invert, c.getBoolean(rPath + ".level"));
                            break;
                        }
                        case REGEX_MATCHES:
                        case REGEX_DOES_NOT_MATCH: {
                            if (c.contains(rPath + ".input") && c.contains(rPath + ".regex")) {
                                final Pattern p = Pattern.compile(c.getString(rPath + ".regex"));
                                final boolean invert = type == RequirementType.REGEX_DOES_NOT_MATCH;
                                req = new RegexMatchesRequirement(p, c.getString(rPath + ".input"), invert);
                                break;
                            }
                            DeluxeMenus.debug(DebugLevel.HIGHEST, Level.WARNING, "Regex requirement at path: " + rPath + " does not contain a input: or regex: entry");
                            break;
                        }
                        case IS_NEAR:
                        case IS_NOT_NEAR: {
                            if (c.contains(rPath + ".location") && c.contains(rPath + ".distance")) {
                                final boolean invert = type == RequirementType.IS_NOT_NEAR;
                                final Location loc = LocationUtils.deserializeLocation(c.getString(rPath + ".location"));
                                if (loc == null) {
                                    DeluxeMenus.debug(DebugLevel.HIGHEST, Level.WARNING, "requirement at path: " + rPath + " has an invalid location. Valid Format is: <world>,<x>,<y>,<z>");
                                }
                                req = new IsNearRequirement(loc, c.getInt(rPath + ".distance"), invert);
                                break;
                            }
                            DeluxeMenus.debug(DebugLevel.HIGHEST, Level.WARNING, "Is Near requirement at path: " + rPath + " does not contain a location: or distance: entry");
                            break;
                        }
                        case HAS_META:
                        case DOES_NOT_HAVE_META: {
                            if (!VersionHelper.IS_PDC_VERSION) {
                                DeluxeMenus.debug(DebugLevel.HIGHEST, Level.WARNING, "Has Meta requirement is not available for your server version!");
                                break;
                            }
                            if (c.contains(rPath + ".key") && c.contains(rPath + ".meta_type") && c.contains(rPath + ".value")) {
                                final String metaKey = c.getString(rPath + ".key");
                                final boolean invert = type == RequirementType.DOES_NOT_HAVE_META;
                                req = new HasMetaRequirement(metaKey, c.getString(rPath + ".meta_type").toUpperCase(), c.getString(rPath + ".value"), invert);
                                break;
                            }
                            DeluxeMenus.debug(DebugLevel.HIGHEST, Level.WARNING, "Has Meta requirement at path: " + rPath + " does not contain the key:, meta_type: and/or value: entries!");
                            break;
                        }
                    }
                    if (req == null) {
                        continue;
                    }
                    ClickHandler requirementSuccessHandler = null;
                    ClickHandler requirementDenyHandler = null;
                    if (c.contains(rPath + ".success_commands")) {
                        this.debug("Requirement has success commands");
                        requirementSuccessHandler = this.getClickHandler(c, rPath + ".success_commands");
                    }
                    if (c.contains(rPath + ".deny_commands")) {
                        this.debug("Requirement has deny commands");
                        requirementDenyHandler = this.getClickHandler(c, rPath + ".deny_commands");
                    }
                    req.setOptional(c.getBoolean(rPath + ".optional", false));
                    req.setSuccessHandler(requirementSuccessHandler);
                    req.setDenyHandler(requirementDenyHandler);
                    requirements.add(req);
                }
            }
        }
        if (requirements.isEmpty()) {
            return null;
        }
        final RequirementList list = new RequirementList(requirements);
        if (c.contains(path + ".deny_commands")) {
            this.debug("global deny handler found");
            list.setDenyHandler(this.getClickHandler(c, path + ".deny_commands"));
        }
        list.setStopAtSuccess(c.getBoolean(path + ".stop_at_success", false));
        if (c.contains(path + ".minimum_requirements")) {
            list.setMinimumRequirements(c.getInt(path + ".minimum_requirements"));
        }
        else {
            int required = 0;
            for (final Requirement req2 : requirements) {
                if (!req2.isOptional()) {
                    required = required++;
                }
            }
            list.setMinimumRequirements(required);
        }
        return list;
    }
    
    private ClickHandler getClickHandler(final FileConfiguration c, final String configPath) {
        final List<String> commands = c.getStringList(configPath);
        if (commands == null || commands.isEmpty()) {
            return null;
        }
        final List<ClickAction> actions = new ArrayList<ClickAction>();
        for (String command : commands) {
            if (command != null) {
                if (command.isEmpty()) {
                    continue;
                }
                final ActionType type = ActionType.getByStart(command);
                if (type == null) {
                    continue;
                }
                command = command.replaceFirst(Pattern.quote(type.getIdentifier()), "");
                if (command.startsWith(" ")) {
                    command = command.trim();
                }
                final ClickAction action = new ClickAction(type, command);
                final Matcher d = DeluxeMenusConfig.DELAY_MATCHER.matcher(command);
                if (d.find()) {
                    action.setDelay(d.group(1));
                    command = command.replaceFirst(Pattern.quote(d.group()), "");
                }
                final Matcher ch = DeluxeMenusConfig.CHANCE_MATCHER.matcher(command);
                if (ch.find()) {
                    action.setChance(ch.group(1));
                    command = command.replaceFirst(Pattern.quote(ch.group()), "");
                }
                action.setExecutable(command);
                actions.add(action);
            }
        }
        ClickHandler handler = null;
        if (!actions.isEmpty()) {
            handler = new ClickHandler() {
                @Override
                public void onClick(@NotNull final MenuHolder holder) {
                    for (final ClickAction action : actions) {
                        if (!action.checkChance(holder)) {
                            continue;
                        }
                        if (action.hasDelay()) {
                            new ClickActionTask(DeluxeMenusConfig.this.plugin, holder.getViewer().getName(), action.getType(), holder.setArguments(action.getExecutable())).runTaskLater((Plugin)DeluxeMenusConfig.this.plugin, action.getDelay(holder));
                        }
                        else {
                            new ClickActionTask(DeluxeMenusConfig.this.plugin, holder.getViewer().getName(), action.getType(), holder.setArguments(action.getExecutable())).runTask((Plugin)DeluxeMenusConfig.this.plugin);
                        }
                    }
                }
            };
        }
        return handler;
    }
    
    public void debug(final String... messages) {
        DeluxeMenus.debug(DebugLevel.LOWEST, Level.INFO, messages);
    }
    
    @NotNull
    public DebugLevel debugLevel() {
        String stringLevel = this.plugin.getConfig().getString("debug", "HIGHEST");
        if (stringLevel.equalsIgnoreCase("true")) {
            stringLevel = "LOWEST";
            this.plugin.getConfig().set("debug", (Object)"LOWEST");
        }
        else if (stringLevel.equalsIgnoreCase("false")) {
            stringLevel = "HIGHEST";
            this.plugin.getConfig().set("debug", (Object)"HIGHEST");
        }
        final DebugLevel debugLevel = DebugLevel.getByName(stringLevel);
        return (debugLevel == null) ? DebugLevel.LOW : debugLevel;
    }
    
    public File getMenuDirector() {
        return this.menuDirectory;
    }
    
    static {
        VALID_MATERIALS = new ArrayList<String>();
        VALID_MATERIAL_PREFIXES = new ArrayList<String>();
        DeluxeMenusConfig.VALID_MATERIALS.addAll(Constants.PLAYER_ITEMS);
        DeluxeMenusConfig.VALID_MATERIALS.add("water_bottle");
        DeluxeMenusConfig.VALID_MATERIAL_PREFIXES.addAll(Constants.HEAD_PREFIXES);
        DeluxeMenusConfig.VALID_MATERIAL_PREFIXES.add("placeholder-");
        DeluxeMenusConfig.VALID_MATERIAL_PREFIXES.add("itemsadder-");
        DeluxeMenusConfig.VALID_MATERIAL_PREFIXES.add("oraxen-");
        DELAY_MATCHER = Pattern.compile("<delay=([^<>]+)>", 2);
        CHANCE_MATCHER = Pattern.compile("<chance=([^<>]+)>", 2);
        PLACEHOLDER_PATTERN = Pattern.compile("%((?<identifier>[a-zA-Z0-9]+)_)(?<parameters>[^%]+)%");
        VALID_INVENTORY_TYPES = VersionHelper.getValidInventoryTypes();
    }
}
