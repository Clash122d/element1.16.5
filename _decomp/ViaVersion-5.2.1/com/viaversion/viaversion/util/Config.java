// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.util;

import com.viaversion.viaversion.libs.snakeyaml.nodes.Tag;
import com.viaversion.viaversion.libs.snakeyaml.nodes.NodeId;
import com.viaversion.viaversion.libs.snakeyaml.LoaderOptions;
import com.viaversion.viaversion.libs.snakeyaml.constructor.SafeConstructor;
import com.viaversion.viaversion.libs.snakeyaml.constructor.BaseConstructor;
import com.viaversion.viaversion.libs.snakeyaml.representer.Representer;
import com.viaversion.viaversion.libs.snakeyaml.DumperOptions;
import com.viaversion.viaversion.libs.gson.JsonElement;
import java.util.ArrayList;
import java.util.concurrent.ConcurrentSkipListMap;
import java.util.Iterator;
import java.util.List;
import java.util.HashMap;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Objects;
import java.io.InputStream;
import java.net.URL;
import java.util.Map;
import java.util.logging.Logger;
import java.io.File;
import com.viaversion.viaversion.libs.snakeyaml.Yaml;

public abstract class Config
{
    private static final ThreadLocal<Yaml> YAML;
    private final CommentStore commentStore;
    private final File configFile;
    protected final Logger logger;
    private Map<String, Object> config;
    
    protected Config(final File configFile, final Logger logger) {
        this.commentStore = new CommentStore('.', 2);
        this.configFile = configFile;
        this.logger = logger;
    }
    
    public URL getDefaultConfigURL() {
        return this.getClass().getClassLoader().getResource("assets/viaversion/config.yml");
    }
    
    public InputStream getDefaultConfigInputStream() {
        return this.getClass().getClassLoader().getResourceAsStream("assets/viaversion/config.yml");
    }
    
    public Map<String, Object> loadConfig(final File location) {
        final URL defaultConfigUrl = this.getDefaultConfigURL();
        if (defaultConfigUrl != null) {
            return this.loadConfig(location, defaultConfigUrl);
        }
        return this.loadConfig(location, this::getDefaultConfigInputStream);
    }
    
    public synchronized Map<String, Object> loadConfig(final File location, final URL jarConfigFile) {
        Objects.requireNonNull(jarConfigFile);
        return this.loadConfig(location, jarConfigFile::openStream);
    }
    
    private synchronized Map<String, Object> loadConfig(final File location, final InputStreamSupplier configSupplier) {
        final List<String> unsupported = this.getUnsupportedOptions();
        try (final InputStream inputStream = configSupplier.get()) {
            this.commentStore.storeComments(inputStream);
            for (final String option : unsupported) {
                final List<String> comments = this.commentStore.header(option);
                if (comments != null) {
                    comments.clear();
                }
            }
        }
        catch (final IOException e) {
            throw new RuntimeException("Failed to load default config comments", e);
        }
        Map<String, Object> config = null;
        if (location.exists()) {
            try (final FileInputStream input = new FileInputStream(location)) {
                config = Config.YAML.get().load(input);
            }
            catch (final IOException e2) {
                throw new RuntimeException("Failed to load config", e2);
            }
            catch (final Exception e3) {
                this.logger.severe("Failed to load config, make sure your input is valid");
                throw new RuntimeException("Failed to load config (malformed input?)", e3);
            }
        }
        if (config == null) {
            config = new HashMap<String, Object>();
        }
        Map<String, Object> mergedConfig;
        try (final InputStream stream = configSupplier.get()) {
            mergedConfig = Config.YAML.get().load(stream);
        }
        catch (final IOException e4) {
            throw new RuntimeException("Failed to load default config", e4);
        }
        for (final String option2 : unsupported) {
            mergedConfig.remove(option2);
        }
        for (final Map.Entry<String, Object> entry : config.entrySet()) {
            mergedConfig.computeIfPresent(entry.getKey(), (key, value) -> entry.getValue());
        }
        this.handleConfig(mergedConfig);
        this.save(location, mergedConfig);
        return mergedConfig;
    }
    
    protected abstract void handleConfig(final Map<String, Object> p0);
    
    public synchronized void save(final File location, final Map<String, Object> config) {
        try {
            this.commentStore.writeComments(Config.YAML.get().dump(config), location);
        }
        catch (final IOException e) {
            e.printStackTrace();
        }
    }
    
    public abstract List<String> getUnsupportedOptions();
    
    public void set(final String path, final Object value) {
        this.config.put(path, value);
    }
    
    public void save() {
        if (this.configFile.getParentFile() != null) {
            this.configFile.getParentFile().mkdirs();
        }
        this.save(this.configFile, this.config);
    }
    
    public void save(final File file) {
        this.save(file, this.config);
    }
    
    public void reload() {
        if (this.configFile.getParentFile() != null) {
            this.configFile.getParentFile().mkdirs();
        }
        this.config = new ConcurrentSkipListMap<String, Object>(this.loadConfig(this.configFile));
    }
    
    public Map<String, Object> getValues() {
        return this.config;
    }
    
    public <T> T get(final String key, final T def) {
        final Object o = this.config.get(key);
        if (o != null) {
            return (T)o;
        }
        return def;
    }
    
    public boolean getBoolean(final String key, final boolean def) {
        final Object o = this.config.get(key);
        if (o instanceof Boolean) {
            return (boolean)o;
        }
        return def;
    }
    
    public String getString(final String key, final String def) {
        final Object o = this.config.get(key);
        if (o instanceof final String s) {
            return s;
        }
        return def;
    }
    
    public int getInt(final String key, final int def) {
        final Object o = this.config.get(key);
        if (o instanceof final Number n) {
            return n.intValue();
        }
        return def;
    }
    
    public double getDouble(final String key, final double def) {
        final Object o = this.config.get(key);
        if (o instanceof final Number n) {
            return n.doubleValue();
        }
        return def;
    }
    
    public List<Integer> getIntegerList(final String key) {
        final Object o = this.config.get(key);
        return (o != null) ? ((List)o) : new ArrayList<Integer>();
    }
    
    public List<String> getStringList(final String key) {
        final Object o = this.config.get(key);
        return (o != null) ? ((List)o) : new ArrayList<String>();
    }
    
    public <T> List<T> getListSafe(final String key, final Class<T> type, final String invalidValueMessage) {
        final Object o = this.config.get(key);
        if (o instanceof List) {
            final List<?> list = (List<?>)o;
            final List<T> filteredValues = new ArrayList<T>();
            for (final Object o2 : list) {
                if (type.isInstance(o2)) {
                    filteredValues.add(type.cast(o2));
                }
                else {
                    if (invalidValueMessage == null) {
                        continue;
                    }
                    this.logger.warning(String.format(invalidValueMessage, o2));
                }
            }
            return filteredValues;
        }
        return new ArrayList<T>();
    }
    
    public JsonElement getSerializedComponent(final String key) {
        final Object o = this.config.get(key);
        if (o != null && !((String)o).isEmpty()) {
            return ComponentUtil.legacyToJson((String)o);
        }
        return null;
    }
    
    static {
        YAML = ThreadLocal.withInitial(() -> {
            final DumperOptions options = new DumperOptions();
            options.setDefaultFlowStyle(DumperOptions.FlowStyle.BLOCK);
            options.setPrettyFlow(false);
            options.setIndent(2);
            new Yaml(new CustomSafeConstructor(), new Representer(options), options);
            return;
        });
    }
    
    private static final class CustomSafeConstructor extends SafeConstructor
    {
        public CustomSafeConstructor() {
            super(new LoaderOptions());
            this.yamlClassConstructors.put(NodeId.mapping, new ConstructYamlMap());
            this.yamlConstructors.put(Tag.OMAP, new ConstructYamlOmap());
        }
    }
}
