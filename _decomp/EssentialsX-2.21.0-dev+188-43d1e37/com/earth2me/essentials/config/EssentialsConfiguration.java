// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.config;

import com.earth2me.essentials.libs.configurate.loader.AbstractConfigurationLoader;
import com.earth2me.essentials.config.serializers.MailMessageSerializer;
import net.essentialsx.api.v2.services.mail.MailMessage;
import com.earth2me.essentials.config.serializers.CommandCooldownSerializer;
import com.earth2me.essentials.config.entities.CommandCooldown;
import com.earth2me.essentials.config.serializers.MaterialTypeSerializer;
import org.bukkit.Material;
import com.earth2me.essentials.config.serializers.LocationTypeSerializer;
import com.earth2me.essentials.libs.configurate.serialize.TypeSerializer;
import com.earth2me.essentials.config.serializers.BigDecimalTypeSerializer;
import java.util.concurrent.Executors;
import com.earth2me.essentials.config.processors.DeleteOnEmptyProcessor;
import com.earth2me.essentials.config.annotations.DeleteOnEmpty;
import com.earth2me.essentials.config.processors.DeleteIfIncompleteProcessor;
import com.earth2me.essentials.libs.configurate.objectmapping.meta.Processor;
import com.earth2me.essentials.config.annotations.DeleteIfIncomplete;
import com.earth2me.essentials.libs.configurate.ConfigurationOptions;
import java.util.concurrent.Future;
import java.util.concurrent.ExecutionException;
import java.io.InputStream;
import com.earth2me.essentials.libs.configurate.ConfigurateException;
import com.earth2me.essentials.libs.configurate.loader.ParsingException;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.CopyOption;
import com.earth2me.essentials.utils.AdventureUtil;
import com.earth2me.essentials.I18n;
import java.util.LinkedHashMap;
import java.util.Collections;
import java.util.Set;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Iterator;
import java.util.Locale;
import java.util.HashMap;
import java.util.Map;
import com.earth2me.essentials.config.entities.LazyLocation;
import org.bukkit.Location;
import com.earth2me.essentials.libs.configurate.serialize.SerializationException;
import java.util.logging.Level;
import com.earth2me.essentials.Essentials;
import java.lang.reflect.Type;
import com.earth2me.essentials.libs.configurate.yaml.NodeStyle;
import com.earth2me.essentials.libs.configurate.loader.HeaderMode;
import com.earth2me.essentials.libs.configurate.CommentedConfigurationNode;
import com.earth2me.essentials.libs.configurate.yaml.YamlConfigurationLoader;
import java.io.File;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import com.earth2me.essentials.libs.configurate.serialize.TypeSerializerCollection;
import com.earth2me.essentials.libs.configurate.objectmapping.ObjectMapper;
import java.util.concurrent.ExecutorService;

public class EssentialsConfiguration
{
    private static final ExecutorService EXECUTOR_SERVICE;
    private static final ObjectMapper.Factory MAPPER_FACTORY;
    private static final TypeSerializerCollection SERIALIZERS;
    private final AtomicInteger pendingWrites;
    private final AtomicBoolean transaction;
    private Class<?> resourceClass;
    protected final File configFile;
    private final YamlConfigurationLoader loader;
    private final String templateName;
    private CommentedConfigurationNode configurationNode;
    private Runnable saveHook;
    
    public EssentialsConfiguration(final File configFile) {
        this(configFile, null);
    }
    
    public EssentialsConfiguration(final File configFile, final String templateName) {
        this(configFile, templateName, (String)null);
    }
    
    public EssentialsConfiguration(final File configFile, final String templateName, final Class<?> resourceClass) {
        this(configFile, templateName, (String)null);
        this.resourceClass = resourceClass;
    }
    
    public EssentialsConfiguration(final File configFile, final String templateName, final String header) {
        this.pendingWrites = new AtomicInteger(0);
        this.transaction = new AtomicBoolean(false);
        this.resourceClass = EssentialsConfiguration.class;
        this.configFile = configFile;
        this.loader = ((AbstractConfigurationLoader.Builder<YamlConfigurationLoader.Builder, L>)((AbstractConfigurationLoader.Builder<YamlConfigurationLoader.Builder, L>)((AbstractConfigurationLoader.Builder<YamlConfigurationLoader.Builder, L>)YamlConfigurationLoader.builder()).defaultOptions(opts -> opts.header(header).serializers(EssentialsConfiguration.SERIALIZERS))).headerMode(HeaderMode.PRESET).nodeStyle(NodeStyle.BLOCK).indent(2)).file(configFile).build();
        this.templateName = templateName;
    }
    
    public CommentedConfigurationNode getRootNode() {
        return this.configurationNode;
    }
    
    public void setRootHolder(final Class<?> holderClass, final Object holder) {
        try {
            this.getRootNode().set((Type)holderClass, holder);
        }
        catch (final SerializationException e) {
            Essentials.getWrappedLogger().log(Level.SEVERE, "Error while saving user config: " + this.configFile.getName(), e);
            throw new RuntimeException(e);
        }
    }
    
    public File getFile() {
        return this.configFile;
    }
    
    public void setProperty(final String path, final Location location) {
        this.setInternal(path, LazyLocation.fromLocation(location));
    }
    
    public LazyLocation getLocation(final String path) {
        final CommentedConfigurationNode node = (path == null) ? this.getRootNode() : this.getSection(path);
        if (node == null) {
            return null;
        }
        try {
            return node.get(LazyLocation.class);
        }
        catch (final SerializationException e) {
            Essentials.getWrappedLogger().log(Level.SEVERE, e.getMessage(), e);
            return null;
        }
    }
    
    public Map<String, LazyLocation> getLocationSectionMap(final String path) {
        final CommentedConfigurationNode node = this.getSection(path);
        final Map<String, LazyLocation> result = new HashMap<String, LazyLocation>();
        for (final Map.Entry<String, CommentedConfigurationNode> entry : ConfigurateUtil.getMap(node).entrySet()) {
            final CommentedConfigurationNode jailNode = entry.getValue();
            try {
                result.put(entry.getKey().toLowerCase(Locale.ENGLISH), jailNode.get(LazyLocation.class));
            }
            catch (final SerializationException e) {
                Essentials.getWrappedLogger().log(Level.WARNING, "Error serializing key " + entry.getKey(), e);
            }
        }
        return result;
    }
    
    public void setProperty(final String path, final List<?> list) {
        this.setInternal(path, list);
    }
    
    public <T> void setExplicitList(final String path, final List<T> list, final Type type) {
        try {
            this.toSplitRoot(path, this.configurationNode).set(type, (Object)list);
        }
        catch (final SerializationException e) {
            Essentials.getWrappedLogger().log(Level.SEVERE, e.getMessage(), e);
        }
    }
    
    public <T> List<T> getList(final String path, final Class<T> type) {
        final CommentedConfigurationNode node = this.getInternal(path);
        if (node == null) {
            return new ArrayList<T>();
        }
        try {
            final List<T> list = node.getList(type);
            if (list == null) {
                return new ArrayList<T>();
            }
            return list;
        }
        catch (final SerializationException e) {
            Essentials.getWrappedLogger().log(Level.SEVERE, e.getMessage(), e);
            return new ArrayList<T>();
        }
    }
    
    public boolean isList(final String path) {
        final CommentedConfigurationNode node = this.getInternal(path);
        return node != null && node.isList();
    }
    
    public void setProperty(final String path, final String value) {
        this.setInternal(path, value);
    }
    
    public String getString(final String path, final String def) {
        final CommentedConfigurationNode node = this.getInternal(path);
        if (node == null) {
            return def;
        }
        return node.getString();
    }
    
    public void setProperty(final String path, final boolean value) {
        this.setInternal(path, value);
    }
    
    public boolean getBoolean(final String path, final boolean def) {
        final CommentedConfigurationNode node = this.getInternal(path);
        if (node == null) {
            return def;
        }
        return node.getBoolean();
    }
    
    public boolean isBoolean(final String path) {
        final CommentedConfigurationNode node = this.getInternal(path);
        return node != null && node.raw() instanceof Boolean;
    }
    
    public void setProperty(final String path, final long value) {
        this.setInternal(path, value);
    }
    
    public long getLong(final String path, final long def) {
        final CommentedConfigurationNode node = this.getInternal(path);
        if (node == null) {
            return def;
        }
        return node.getLong();
    }
    
    public void setProperty(final String path, final int value) {
        this.setInternal(path, value);
    }
    
    public int getInt(final String path, final int def) {
        final CommentedConfigurationNode node = this.getInternal(path);
        if (node == null) {
            return def;
        }
        return node.getInt();
    }
    
    public void setProperty(final String path, final double value) {
        this.setInternal(path, value);
    }
    
    public double getDouble(final String path, final double def) {
        final CommentedConfigurationNode node = this.getInternal(path);
        if (node == null) {
            return def;
        }
        return node.getDouble();
    }
    
    public void setProperty(final String path, final float value) {
        this.setInternal(path, value);
    }
    
    public float getFloat(final String path, final float def) {
        final CommentedConfigurationNode node = this.getInternal(path);
        if (node == null) {
            return def;
        }
        return node.getFloat();
    }
    
    public void setProperty(final String path, final BigDecimal value) {
        this.setInternal(path, value);
    }
    
    public BigDecimal getBigDecimal(final String path, final BigDecimal def) {
        final CommentedConfigurationNode node = this.getInternal(path);
        if (node == null) {
            return def;
        }
        try {
            return node.get(BigDecimal.class);
        }
        catch (final SerializationException e) {
            Essentials.getWrappedLogger().log(Level.SEVERE, e.getMessage(), e);
            return def;
        }
    }
    
    public void setRaw(final String path, final Object value) {
        this.setInternal(path, value);
    }
    
    public Object get(final String path) {
        final CommentedConfigurationNode node = this.getInternal(path);
        return (node == null) ? null : node.raw();
    }
    
    public CommentedConfigurationNode getSection(final String path) {
        final CommentedConfigurationNode node = this.toSplitRoot(path, this.configurationNode);
        if (node.virtual()) {
            return null;
        }
        return node;
    }
    
    public CommentedConfigurationNode newSection() {
        return this.loader.createNode();
    }
    
    public Set<String> getKeys() {
        return ConfigurateUtil.getKeys(this.configurationNode);
    }
    
    public Map<String, CommentedConfigurationNode> getMap() {
        return ConfigurateUtil.getMap(this.configurationNode);
    }
    
    public Map<String, String> getStringMap(final String path) {
        final CommentedConfigurationNode node = this.getInternal(path);
        if (node == null || !node.isMap()) {
            return Collections.emptyMap();
        }
        final Map<String, String> map = new LinkedHashMap<String, String>();
        for (final Map.Entry<Object, CommentedConfigurationNode> entry : node.childrenMap().entrySet()) {
            map.put(String.valueOf(entry.getKey()), String.valueOf(entry.getValue().rawScalar()));
        }
        return map;
    }
    
    public void removeProperty(final String path) {
        final CommentedConfigurationNode node = this.getInternal(path);
        if (node != null) {
            try {
                node.set((Object)null);
            }
            catch (final SerializationException e) {
                Essentials.getWrappedLogger().log(Level.SEVERE, e.getMessage(), e);
            }
        }
    }
    
    private void setInternal(final String path, final Object value) {
        try {
            this.toSplitRoot(path, this.configurationNode).set(value);
        }
        catch (final SerializationException e) {
            Essentials.getWrappedLogger().log(Level.SEVERE, e.getMessage(), e);
        }
    }
    
    private CommentedConfigurationNode getInternal(final String path) {
        final CommentedConfigurationNode node = this.toSplitRoot(path, this.configurationNode);
        if (node.virtual()) {
            return null;
        }
        return node;
    }
    
    public boolean hasProperty(final String path) {
        return !this.toSplitRoot(path, this.configurationNode).isNull();
    }
    
    public CommentedConfigurationNode toSplitRoot(String path, final CommentedConfigurationNode node) {
        if (path == null) {
            return node;
        }
        path = (path.startsWith(".") ? path.substring(1) : path);
        return node.node(path.contains(".") ? path.split("\\.") : new Object[] { path });
    }
    
    public synchronized void load() {
        if (this.pendingWrites.get() != 0) {
            Essentials.getWrappedLogger().log(Level.INFO, "Parsing config file {0} has been aborted due to {1} current pending write(s).", new Object[] { this.configFile, this.pendingWrites.get() });
            return;
        }
        if (this.configFile.getParentFile() != null && !this.configFile.getParentFile().exists() && !this.configFile.getParentFile().mkdirs()) {
            Essentials.getWrappedLogger().log(Level.SEVERE, AdventureUtil.miniToLegacy(I18n.tlLiteral("failedToCreateConfig", this.configFile.toString())));
            return;
        }
        Label_0289: {
            if (this.configFile.exists()) {
                break Label_0289;
            }
            if (this.legacyFileExists()) {
                this.convertLegacyFile();
                break Label_0289;
            }
            if (this.altFileExists()) {
                this.convertAltFile();
                break Label_0289;
            }
            if (this.templateName == null) {
                break Label_0289;
            }
            try (final InputStream is = this.resourceClass.getResourceAsStream(this.templateName)) {
                Essentials.getWrappedLogger().log(Level.INFO, AdventureUtil.miniToLegacy(I18n.tlLiteral("creatingConfigFromTemplate", this.configFile.toString())));
                Files.copy(is, this.configFile.toPath(), new CopyOption[0]);
            }
            catch (final IOException e) {
                Essentials.getWrappedLogger().log(Level.SEVERE, AdventureUtil.miniToLegacy(I18n.tlLiteral("failedToWriteConfig", this.configFile.toString())), e);
            }
            try {
                this.configurationNode = this.loader.load();
            }
            catch (final ParsingException e2) {
                final File broken = new File(this.configFile.getAbsolutePath() + ".broken." + System.currentTimeMillis());
                if (this.configFile.renameTo(broken)) {
                    Essentials.getWrappedLogger().log(Level.SEVERE, "The file " + this.configFile + " is broken, it has been renamed to " + broken, e2.getCause());
                    return;
                }
                Essentials.getWrappedLogger().log(Level.SEVERE, "The file " + this.configFile + " is broken. A backup file has failed to be created", e2.getCause());
            }
            catch (final ConfigurateException e3) {
                Essentials.getWrappedLogger().log(Level.SEVERE, e3.getMessage(), e3);
            }
            finally {
                if (this.configurationNode == null) {
                    this.configurationNode = this.loader.createNode();
                }
            }
        }
    }
    
    public boolean legacyFileExists() {
        return false;
    }
    
    public void convertLegacyFile() {
    }
    
    public boolean altFileExists() {
        return false;
    }
    
    public void convertAltFile() {
    }
    
    public void startTransaction() {
        this.transaction.set(true);
    }
    
    public void stopTransaction() {
        this.stopTransaction(false);
    }
    
    public void stopTransaction(final boolean blocking) {
        this.transaction.set(false);
        if (blocking) {
            this.blockingSave();
        }
        else {
            this.save();
        }
    }
    
    public boolean isTransaction() {
        return this.transaction.get();
    }
    
    public void setSaveHook(final Runnable saveHook) {
        this.saveHook = saveHook;
    }
    
    public synchronized void save() {
        if (!this.transaction.get()) {
            this.delaySave();
        }
    }
    
    public synchronized void blockingSave() {
        try {
            this.delaySave().get();
        }
        catch (final InterruptedException | ExecutionException e) {
            Essentials.getWrappedLogger().log(Level.SEVERE, e.getMessage(), e);
        }
    }
    
    private Future<?> delaySave() {
        if (this.saveHook != null) {
            this.saveHook.run();
        }
        final CommentedConfigurationNode node = this.configurationNode.copy();
        this.pendingWrites.incrementAndGet();
        return EssentialsConfiguration.EXECUTOR_SERVICE.submit(new ConfigurationSaveTask(this.loader, node, this.pendingWrites));
    }
    
    static {
        EXECUTOR_SERVICE = Executors.newSingleThreadExecutor();
        MAPPER_FACTORY = ObjectMapper.factoryBuilder().addProcessor(DeleteOnEmpty.class, (data, value) -> new DeleteOnEmptyProcessor()).addProcessor(DeleteIfIncomplete.class, (data, value) -> new DeleteIfIncompleteProcessor()).build();
        SERIALIZERS = TypeSerializerCollection.defaults().childBuilder().registerAnnotatedObjects(EssentialsConfiguration.MAPPER_FACTORY).register(BigDecimal.class, new BigDecimalTypeSerializer()).register(LazyLocation.class, new LocationTypeSerializer()).register(Material.class, new MaterialTypeSerializer()).register(CommandCooldown.class, new CommandCooldownSerializer()).register(MailMessage.class, new MailMessageSerializer()).build();
    }
}
