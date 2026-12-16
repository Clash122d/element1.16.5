// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.cwutils.config;

import org.jetbrains.annotations.NotNull;
import java.nio.file.Path;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.FileOutputStream;
import java.util.Map;
import ru.cwcode.cwutils.text.StringToObjectParser;
import java.util.Properties;
import ru.cwcode.cwutils.l10n.L10nPlatform;

public class SimpleConfig
{
    private final String configName;
    private final L10nPlatform platform;
    Properties fromFile;
    Properties fromResources;
    
    public SimpleConfig(final String configName, final L10nPlatform platform) {
        this.fromFile = new Properties();
        this.fromResources = new Properties();
        this.configName = configName;
        this.platform = platform;
        this.loadFile();
        this.loadResources();
        this.saveToFile();
    }
    
    public String get(final String key) {
        return this.get(key, "[Key %s not found in %s]".formatted(key, this.configName));
    }
    
    public <T> T get(final String key, final Class<T> type, final T defaultVal) {
        final String val = this.get(key, null);
        if (val == null) {
            return defaultVal;
        }
        return StringToObjectParser.parse(val, type);
    }
    
    public String get(final String key, final String defaultVal) {
        String value = this.fromFile.getProperty(key);
        if (value != null) {
            return value;
        }
        value = this.fromResources.getProperty(key);
        if (value != null) {
            return value;
        }
        return defaultVal;
    }
    
    public <T> T getParsed(final String key, final Class<T> type) {
        return StringToObjectParser.parse(this.get(key), type);
    }
    
    private void saveToFile() {
        final Properties effectiveProperties = new Properties();
        effectiveProperties.putAll(this.fromResources);
        effectiveProperties.putAll(this.fromFile);
        try (final OutputStream os = new FileOutputStream(this.getConfigFile())) {
            effectiveProperties.store(os, null);
        }
        catch (final Exception e) {
            this.platform.getLogger().error("Cannot store effective config %s".formatted(this.configName));
            e.printStackTrace();
        }
    }
    
    private void loadResources() {
        try (final InputStream inStream = this.platform.getResource("config/" + this.configName + ".properties")) {
            if (inStream == null) {
                if (inStream != null) {
                    inStream.close();
                }
                return;
            }
            this.fromResources.load(inStream);
        }
        catch (final Exception e) {
            this.platform.getLogger().error("Cannot read config from resources: %s".formatted(this.configName));
            e.printStackTrace();
        }
    }
    
    private void loadFile() {
        this.fromFile.clear();
        final File file = this.getConfigFile();
        if (!file.exists() || !file.isFile()) {
            return;
        }
        try (final FileInputStream inStream = new FileInputStream(file)) {
            this.fromFile.load(inStream);
            if (this.fromFile == null) {}
        }
        catch (final Exception e) {
            this.platform.getLogger().error("Cannot read config from file: %s".formatted(this.configName));
            e.printStackTrace();
        }
    }
    
    @NotNull
    private File getConfigFile() {
        final Path dataDirectory = this.platform.getDataDirectory();
        dataDirectory.toFile().mkdirs();
        return dataDirectory.resolve(this.configName + ".properties").toFile();
    }
}
