// 
// Decompiled by Procyon v0.6.0
// 

package dev.lone.LoneLibs.config;

import dev.lone.LoneLibs.chat.Comp;
import org.bukkit.entity.EntityType;
import org.bukkit.ChatColor;
import java.util.function.Consumer;
import dev.lone.LoneLibs.EnumUtil;
import org.bukkit.Material;
import java.util.Set;
import org.bukkit.configuration.MemorySection;
import java.util.HashMap;
import java.util.Map;
import org.bukkit.configuration.ConfigurationSection;
import java.util.Collection;
import java.util.ArrayList;
import java.util.List;
import java.util.Iterator;
import java.io.InputStream;
import java.io.Reader;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import org.apache.commons.io.FileUtils;
import java.io.IOException;
import java.io.FileNotFoundException;
import org.apache.commons.lang.Validate;
import org.bukkit.configuration.file.YamlConfiguration;
import lonelibs.org.jetbrains.annotations.NotNull;
import org.yaml.snakeyaml.parser.ParserException;
import org.bukkit.configuration.InvalidConfigurationException;
import java.util.logging.Level;
import org.bukkit.Bukkit;
import lonelibs.org.jetbrains.annotations.Nullable;
import java.io.File;
import org.bukkit.configuration.file.FileConfiguration;
import dev.lone.LoneLibs.chat.Msg;
import org.bukkit.plugin.Plugin;

public class ConfigFile
{
    private final Plugin plugin;
    private final Msg msg;
    private FileConfiguration config;
    private final String filePath;
    private final File file;
    private boolean hasDefaultFile;
    private boolean autoAddMissingProperties;
    private boolean warnIfNoDefaultFile;
    private String partialFilePath;
    private boolean valid;
    private boolean changed;
    
    public ConfigFile(final Plugin plugin, final Msg msg, final boolean isPathRelativeToPluginFolder, final String filePath, final boolean hasDefaultFile, final boolean autoAddMissingProperties, @Nullable final Character yamlSeparator) {
        this(plugin, msg, isPathRelativeToPluginFolder, filePath, hasDefaultFile, autoAddMissingProperties, true, yamlSeparator);
    }
    
    public ConfigFile(final Plugin plugin, final Msg msg, final boolean isPathRelativeToPluginFolder, final String filePath, final boolean hasDefaultFile, final boolean autoAddMissingProperties) {
        this(plugin, msg, isPathRelativeToPluginFolder, filePath, hasDefaultFile, autoAddMissingProperties, true);
    }
    
    public ConfigFile(final Plugin plugin, final Msg msg, final boolean isPathRelativeToPluginFolder, final String filePath, final boolean hasDefaultFile, final boolean autoAddMissingProperties, final boolean warnIfNoDefaultFile) {
        this(plugin, msg, isPathRelativeToPluginFolder, filePath, hasDefaultFile, autoAddMissingProperties, warnIfNoDefaultFile, false, null);
    }
    
    public ConfigFile(final Plugin plugin, final Msg msg, final boolean isPathRelativeToPluginFolder, final String filePath, final boolean hasDefaultFile, final boolean autoAddMissingProperties, final boolean warnIfNoDefaultFile, @Nullable final Character yamlSeparator) {
        this(plugin, msg, isPathRelativeToPluginFolder, filePath, hasDefaultFile, autoAddMissingProperties, warnIfNoDefaultFile, false, yamlSeparator);
    }
    
    public ConfigFile(final Plugin plugin, final Msg msg, final boolean isPathRelativeToPluginFolder, final String filePath, final boolean hasDefaultFile, final boolean autoAddMissingProperties, final boolean warnIfNoDefaultFile, final boolean completeMalformedDataStacktrace) {
        this(plugin, msg, isPathRelativeToPluginFolder, filePath, hasDefaultFile, autoAddMissingProperties, warnIfNoDefaultFile, completeMalformedDataStacktrace, null);
    }
    
    public ConfigFile(final Plugin plugin, final Msg msg, final boolean isPathRelativeToPluginFolder, final String filePath, final boolean hasDefaultFile, final boolean autoAddMissingProperties, final boolean warnIfNoDefaultFile, final boolean completeMalformedDataStacktrace, @Nullable final Character yamlSeparator) {
        this.hasDefaultFile = true;
        this.autoAddMissingProperties = false;
        this.plugin = plugin;
        this.msg = msg;
        this.warnIfNoDefaultFile = warnIfNoDefaultFile;
        if (isPathRelativeToPluginFolder) {
            this.partialFilePath = filePath;
            this.filePath = plugin.getDataFolder() + File.separator + filePath;
        }
        else {
            this.partialFilePath = filePath.replace(plugin.getDataFolder().getAbsolutePath(), "");
            this.filePath = filePath;
        }
        this.partialFilePath = this.partialFilePath.replace("\\", "/");
        if (!new File(this.filePath).exists()) {
            new File(this.filePath).getParentFile().mkdirs();
        }
        this.hasDefaultFile = hasDefaultFile;
        this.autoAddMissingProperties = autoAddMissingProperties;
        this.file = new File(this.filePath);
        try {
            this.config = (FileConfiguration)loadConfiguration(this.file, yamlSeparator);
            this.initFile();
            this.valid = true;
        }
        catch (final InvalidConfigurationException | ParserException e) {
            Bukkit.getLogger().log(Level.WARNING, "Cannot load file: " + this.partialFilePath);
            if (completeMalformedDataStacktrace) {
                e.printStackTrace();
            }
            else {
                msg.warn("Error: " + e.getMessage());
            }
            this.valid = false;
        }
        catch (final Throwable e2) {
            Bukkit.getLogger().log(Level.SEVERE, "Cannot load file: " + this.partialFilePath);
            e2.printStackTrace();
            this.valid = false;
        }
    }
    
    public ConfigFile(final Plugin plugin, final Msg msg, final boolean isPathRelativeToPluginFolder, final String filePath, final boolean hasDefaultFile) {
        this(plugin, msg, isPathRelativeToPluginFolder, filePath, hasDefaultFile, false, null);
    }
    
    public ConfigFile(final Plugin plugin, final Msg msg, final boolean isPathRelativeToPluginFolder, final String filePath, final boolean hasDefaultFile, @Nullable final Character yamlSeparator) {
        this(plugin, msg, isPathRelativeToPluginFolder, filePath, hasDefaultFile, false, yamlSeparator);
    }
    
    @NotNull
    public static YamlConfiguration loadConfiguration(@NotNull final File file, @Nullable final Character yamlSeparator) throws IOException, InvalidConfigurationException {
        Validate.notNull(file, "File cannot be null");
        final YamlConfiguration config = new YamlConfiguration();
        if (yamlSeparator != null) {
            config.options().pathSeparator((char)yamlSeparator);
        }
        try {
            config.load(file);
        }
        catch (final FileNotFoundException ex) {}
        return config;
    }
    
    private ConfigFile(final Plugin plugin, final Msg msg, final String filePath) {
        this.hasDefaultFile = true;
        this.autoAddMissingProperties = false;
        this.plugin = plugin;
        this.msg = msg;
        this.filePath = filePath;
        this.file = new File(this.filePath);
        this.config = (FileConfiguration)YamlConfiguration.loadConfiguration(this.file);
    }
    
    void initFile() {
        if (this.hasDefaultFile) {
            final String resourceFilePath = this.filePath.replace("plugins/" + this.plugin.getName() + "/", "").replace("plugins\\" + this.plugin.getName() + "\\", "").replace("plugins\\" + this.plugin.getName() + "/", "");
            if (!this.file.exists()) {
                final InputStream internalFile = this.tryGetInternalFile(resourceFilePath);
                if (internalFile == null) {
                    return;
                }
                try {
                    FileUtils.copyInputStreamToFile(internalFile, this.file);
                }
                catch (final IOException | NullPointerException e) {
                    this.msg.warn("Failed to load default file: " + resourceFilePath);
                    return;
                }
                catch (final Throwable e2) {
                    this.msg.error("Failed to load default file: " + resourceFilePath, e2);
                    return;
                }
            }
            else if (this.autoAddMissingProperties) {
                final InputStream internalFile = this.tryGetInternalFile(resourceFilePath);
                if (internalFile == null) {
                    return;
                }
                final FileConfiguration c = (FileConfiguration)YamlConfiguration.loadConfiguration((Reader)new InputStreamReader(internalFile, StandardCharsets.UTF_8));
                for (final String k : c.getKeys(true)) {
                    if (!this.config.contains(k)) {
                        this.config.set(k, c.get(k));
                    }
                }
                try {
                    this.config.save(this.file);
                }
                catch (final IOException e3) {
                    throw new RuntimeException("Failed to save file: " + this.file.getAbsolutePath(), e3);
                }
            }
            try {
                this.config.load(this.file);
            }
            catch (final IOException | InvalidConfigurationException e4) {
                throw new RuntimeException("Failed to load file: " + this.file.getAbsolutePath(), e4);
            }
        }
    }
    
    public void reload() {
        this.config = (FileConfiguration)YamlConfiguration.loadConfiguration(this.file);
    }
    
    private InputStream tryGetInternalFile(final String resourceFilePath) {
        final InputStream internalFile = this.plugin.getResource(resourceFilePath);
        if (internalFile == null && this.warnIfNoDefaultFile) {
            this.msg.warn("Default file not found for: " + resourceFilePath);
        }
        return internalFile;
    }
    
    public File getFile() {
        return this.file;
    }
    
    public FileConfiguration getConfig() {
        return this.config;
    }
    
    public String getFilePath() {
        return this.filePath;
    }
    
    public String getPartialFilePath() {
        return this.partialFilePath;
    }
    
    public boolean isValid() {
        return this.valid;
    }
    
    public boolean hasChanged() {
        return this.changed;
    }
    
    public void set(final String path, final Object value) {
        this.config.set(path, value);
        this.changed = true;
    }
    
    public void saveOnlyIfChanged() {
        if (!this.changed) {
            return;
        }
        try {
            this.config.save(this.file);
        }
        catch (final IOException e) {
            e.printStackTrace();
        }
    }
    
    public void save() {
        try {
            this.config.save(this.file);
        }
        catch (final IOException e) {
            e.printStackTrace();
        }
    }
    
    public void save(final File newLocation) {
        try {
            this.config.save(newLocation);
        }
        catch (final IOException e) {
            e.printStackTrace();
        }
    }
    
    public boolean hasKey(final String path) {
        return this.config.contains(path);
    }
    
    public void remove(final String path) {
        this.config.set(path, (Object)null);
        this.changed = true;
    }
    
    public List<String> getKey() {
        return this.getSectionKeys("", false);
    }
    
    public List<String> getSectionKeys(final String path) {
        return this.getSectionKeys(path, false);
    }
    
    public List<String> getSectionKeys(final String path, final boolean deep) {
        if (!this.hasKey(path)) {
            return new ArrayList<String>();
        }
        return new ArrayList<String>(this.config.getConfigurationSection(path).getKeys(deep));
    }
    
    public static List<String> getSectionKeys(final ConfigurationSection section) {
        return getSectionKeys(section, "");
    }
    
    public static List<String> getSectionKeys(final ConfigurationSection section, final String path) {
        if (!section.contains(path)) {
            return new ArrayList<String>();
        }
        return new ArrayList<String>(section.getKeys(false));
    }
    
    public Map<String, Object> getSectionKeysAndValues(final String path) {
        if (!this.hasKey(path)) {
            return null;
        }
        return this.config.getConfigurationSection(path).getValues(false);
    }
    
    @Nullable
    public Map<String, Object> getSectionKeysAndValuesDeep(final String path) {
        if (!this.hasKey(path)) {
            return null;
        }
        final Map<String, Object> map = new HashMap<String, Object>();
        final ConfigurationSection root = this.config.getConfigurationSection(path);
        if (root == null) {
            return null;
        }
        final String separator = String.valueOf(this.config.options().pathSeparator());
        final Set<String> keys = root.getKeys(true);
        for (final String key : keys) {
            final Object val = root.get(key);
            if (val instanceof MemorySection) {
                continue;
            }
            final String[] splitKey = key.split(separator);
            map.put(splitKey[splitKey.length - 1], val);
        }
        return map;
    }
    
    @Nullable
    public List<Integer> getSectionIntegerValuesWithoutKeysDeep(final String path) {
        if (!this.hasKey(path)) {
            return null;
        }
        final ConfigurationSection root = this.config.getConfigurationSection(path);
        if (root == null) {
            return null;
        }
        final List<Integer> values = new ArrayList<Integer>();
        final Set<String> keys = root.getKeys(true);
        for (final String key : keys) {
            final Object val = root.get(key);
            if (val instanceof MemorySection) {
                continue;
            }
            values.add((Integer)val);
        }
        return values;
    }
    
    public Object get(final String path, final Object defaultValue) {
        if (this.hasKey(path)) {
            return this.config.get(path);
        }
        return defaultValue;
    }
    
    @Nullable
    public String getString(final String path) {
        return this.config.getString(path);
    }
    
    public String getString(final String path, final String defaultValue) {
        if (!this.hasKey(path)) {
            return defaultValue;
        }
        return this.config.getString(path);
    }
    
    public int getInt(final String path) {
        return this.config.getInt(path);
    }
    
    public int getInt(final String path, final int defaultValue) {
        if (this.hasKey(path)) {
            return this.config.getInt(path);
        }
        return defaultValue;
    }
    
    public double getDouble(final String path, final double defaultValue) {
        if (this.hasKey(path)) {
            return this.config.getDouble(path);
        }
        return defaultValue;
    }
    
    public float getFloat(final String path, final float defaultValue) {
        if (this.hasKey(path)) {
            return (float)this.config.getDouble(path);
        }
        return defaultValue;
    }
    
    public float getFloat(final String path) {
        return this.getFloat(path, 0.0f);
    }
    
    @Nullable
    public Float getFloatOptional(final String path, @Nullable final Float defaultValue) {
        if (this.hasKey(path)) {
            return (float)this.config.getDouble(path);
        }
        return defaultValue;
    }
    
    @Nullable
    public Float getFloatOptional(final String path) {
        if (this.hasKey(path)) {
            return (float)this.config.getDouble(path);
        }
        return null;
    }
    
    public boolean getBoolean(final String path) {
        return this.config.getBoolean(path);
    }
    
    public Boolean getBoolean(final String path, final Boolean defaultValue) {
        if (this.hasKey(path)) {
            return this.config.getBoolean(path);
        }
        return defaultValue;
    }
    
    public Material getMaterial(final String path, final Material defaultValue) {
        if (this.hasKey(path)) {
            return EnumUtil.safeGet(this.config.getString(path).toUpperCase(), Material.class, defaultValue);
        }
        return defaultValue;
    }
    
    @Nullable
    public Material getMaterial(final String path) {
        return this.getMaterial(path, null);
    }
    
    public List<Material> getMaterials(final String path) {
        final ArrayList<Material> coloredList = new ArrayList<Material>();
        final ArrayList<String> list = (ArrayList<String>)this.config.getStringList(path);
        for (final String matStr : list) {
            final Material material = EnumUtil.safeGet(matStr.toUpperCase(), Material.class);
            if (material != null) {
                coloredList.add(material);
            }
            else {
                this.msg.error("Invalid material '" + matStr + "'. File: '" + this.filePath + "'");
            }
        }
        return coloredList;
    }
    
    public <T extends Enum<T>> T getEnum(final String path, final Class<T> type, final T defaultValue) {
        final String str = this.config.getString(path);
        return (str != null) ? EnumUtil.safeGet(str.toUpperCase(), type, defaultValue) : defaultValue;
    }
    
    public <T extends Enum<T>> T getEnum(final String path, final Class<T> type, final T defaultValue, final Consumer<String> errorCallback) {
        final String str = this.config.getString(path);
        final T t = (str != null) ? EnumUtil.safeGet(str.toUpperCase(), type, defaultValue) : defaultValue;
        if (t == null) {
            errorCallback.accept(str);
        }
        return t;
    }
    
    public static <T extends Enum<T>> T getEnum(final ConfigurationSection section, final String path, final Class<T> type) {
        return getEnum(section, path, type, (T)null);
    }
    
    public static <T extends Enum<T>> T getEnum(final ConfigurationSection section, final String path, final Class<T> type, final T defaultValue) {
        final String str = section.getString(path);
        return (str != null) ? EnumUtil.safeGet(str.toUpperCase(), type, defaultValue) : defaultValue;
    }
    
    public String getColored(final String path) {
        return this.getColored(path, null);
    }
    
    public String getColored(final String path, final String defaultValue) {
        if (this.hasKey(path)) {
            return this.convertColor(this.config.getString(path));
        }
        return defaultValue;
    }
    
    public String getStripped(final String name) {
        return ChatColor.stripColor(this.getColored(name));
    }
    
    public List<String> getStrings(final String path, final boolean colored) {
        if (colored) {
            final ArrayList<String> coloredList = new ArrayList<String>();
            try {
                final ArrayList<String> list = (ArrayList<String>)this.config.getStringList(path);
                for (final String entry : list) {
                    coloredList.add(this.convertColor(entry));
                }
            }
            catch (final NullPointerException exc) {
                exc.printStackTrace();
                this.notifyMissingProperty(path);
            }
            return coloredList;
        }
        return this.config.getStringList(path);
    }
    
    public List<String> getStrings(final String path) {
        return this.getStrings(path, false);
    }
    
    @Nullable
    public ConfigurationSection getSection(@NotNull final String path) {
        return this.config.getConfigurationSection(path);
    }
    
    @Nullable
    public CustomConfigurationSection getCustomSection(@NotNull final String path) {
        return new CustomConfigurationSection(this.getSection(path));
    }
    
    @Nullable
    public EntityType getEntityType(final String key, final EntityType type, final Consumer<String> failAction) {
        if (this.hasKey(key)) {
            final String val = this.getString(key).toUpperCase();
            try {
                return EntityType.valueOf(val);
            }
            catch (final Exception exc) {
                failAction.accept(val);
                return null;
            }
        }
        return type;
    }
    
    public char separator() {
        return this.getConfig().options().pathSeparator();
    }
    
    private String convertColor(final String string) {
        return Comp.convertColor(string).replace("\\n", "\n");
    }
    
    protected void notifyMissingProperty(final String path) {
        this.msg.error("MISSING FILE PROPERTY! '" + path + "' in file '" + this.filePath + "'");
    }
}
