// 
// Decompiled by Procyon v0.6.0
// 

package com.loohp.imageframe.config;

import java.util.HashMap;
import com.loohp.imageframe.libs.org.simpleyaml.configuration.comments.CommentType;
import com.loohp.imageframe.libs.org.simpleyaml.configuration.implementation.snakeyaml.SnakeYamlImplementation;
import java.nio.charset.StandardCharsets;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import com.loohp.imageframe.utils.FileUtils;
import java.util.function.Predicate;
import java.util.function.Consumer;
import java.io.InputStream;
import java.io.IOException;
import java.util.Iterator;
import com.loohp.imageframe.libs.org.simpleyaml.configuration.file.YamlFile;
import java.io.File;
import java.util.Map;

public class Config
{
    private static final Map<String, Config> CONFIGS;
    private File file;
    private YamlFile defConfig;
    private YamlFile config;
    
    public static Config getConfig(final String id) {
        return Config.CONFIGS.get(id);
    }
    
    public static void reloadConfigs() throws IOException {
        for (final Config config : Config.CONFIGS.values()) {
            config.reload();
        }
    }
    
    public static void saveConfigs() {
        for (final Config config : Config.CONFIGS.values()) {
            config.save();
        }
    }
    
    public static Config loadConfig(final String id, final File file, final InputStream ifNotFound, final InputStream def, final boolean refreshComments, final Consumer<Config> dataFixer, final Predicate<String> copyDefaultFilter) throws IOException {
        if (Config.CONFIGS.containsKey(id)) {
            throw new IllegalArgumentException("Duplicate config id");
        }
        if (!file.exists()) {
            FileUtils.copy(ifNotFound, file);
        }
        final Config config = new Config(file, def, refreshComments, dataFixer, copyDefaultFilter);
        Config.CONFIGS.put(id, config);
        return config;
    }
    
    public static Config loadConfig(final String id, final File file, final InputStream ifNotFound, final InputStream def, final boolean refreshComments) throws IOException {
        return loadConfig(id, file, ifNotFound, def, refreshComments, null, path -> true);
    }
    
    public static Config loadConfig(final String id, final File file) throws IOException {
        if (getConfig(id) != null) {
            throw new IllegalArgumentException("Duplicate config id");
        }
        if (!file.exists()) {
            try (final PrintWriter pw = new PrintWriter(file)) {
                pw.println();
                pw.flush();
            }
            catch (final FileNotFoundException e) {
                e.printStackTrace();
            }
        }
        final Config config = new Config(file);
        Config.CONFIGS.put(id, config);
        return config;
    }
    
    public static boolean unloadConfig(final String id, final boolean save) {
        final Config config = Config.CONFIGS.remove(id);
        if (config != null) {
            if (save) {
                config.save();
            }
            return true;
        }
        return false;
    }
    
    private Config(final File file, final InputStream def, final boolean refreshComments, final Consumer<Config> dataFixer, final Predicate<String> copyDefaultFilter) throws IOException {
        this.file = file;
        this.defConfig = new YamlFile();
        this.defConfig.options().useComments(true);
        this.defConfig.options().charset(StandardCharsets.UTF_8);
        ((SnakeYamlImplementation)this.defConfig.getImplementation()).getDumperOptions().setSplitLines(false);
        this.defConfig.load(def);
        this.config = new YamlFile();
        this.config.options().useComments(true);
        this.config.options().charset(StandardCharsets.UTF_8);
        ((SnakeYamlImplementation)this.config.getImplementation()).getDumperOptions().setSplitLines(false);
        this.config.load(file);
        if (dataFixer != null) {
            dataFixer.accept(this);
            this.reload();
        }
        for (final String path : this.defConfig.getValues(true).keySet()) {
            if (this.config.contains(path)) {
                if (!refreshComments) {
                    continue;
                }
                this.config.setComment(path, this.defConfig.getComment(path, CommentType.BLOCK), CommentType.BLOCK);
            }
            else {
                if (!copyDefaultFilter.test(path) || this.defConfig.isConfigurationSection(path)) {
                    continue;
                }
                this.config.set(path, this.defConfig.get(path));
                this.config.setComment(path, this.defConfig.getComment(path, CommentType.BLOCK), CommentType.BLOCK);
            }
        }
        this.save();
    }
    
    private Config(final File file) throws IOException {
        this.config = new YamlFile();
        this.config.options().useComments(true);
        this.config.load(file);
        this.save();
    }
    
    public File getFile() {
        return this.file;
    }
    
    public void save() {
        this.save(this.file);
    }
    
    public void save(final File file) {
        try {
            this.config.save(file);
        }
        catch (final IOException e) {
            throw new RuntimeException(e);
        }
    }
    
    public void reload() {
        try {
            this.config.load(this.file);
        }
        catch (final IOException e) {
            throw new RuntimeException(e);
        }
    }
    
    public YamlFile getConfiguration() {
        return this.config;
    }
    
    static {
        CONFIGS = new HashMap<String, Config>();
    }
}
