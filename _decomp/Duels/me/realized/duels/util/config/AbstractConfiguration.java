// 
// Decompiled by Procyon v0.6.0
// 

package me.realized.duels.util.config;

import java.util.Collections;
import java.util.Set;
import java.io.IOException;
import java.util.Collection;
import java.lang.reflect.Method;
import java.util.regex.Matcher;
import ru.elementcraft.commons.__libraries__.com.google.common.collect.Multimap;
import java.util.Iterator;
import java.util.List;
import java.io.Writer;
import java.io.BufferedWriter;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.FileOutputStream;
import java.util.Map;
import java.lang.reflect.InvocationTargetException;
import me.realized.duels.util.reflect.ReflectionUtil;
import org.bukkit.configuration.file.FileConfigurationOptions;
import ru.elementcraft.commons.__libraries__.com.google.common.collect.Lists;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.com.google.common.collect.LinkedListMultimap;
import java.io.FileInputStream;
import java.nio.file.Files;
import java.nio.file.CopyOption;
import org.bukkit.configuration.MemorySection;
import java.util.HashMap;
import me.realized.duels.util.config.convert.Converter;
import java.io.InputStream;
import java.io.Reader;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import ru.elementcraft.commons.__libraries__.com.google.common.base.Charsets;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.configuration.file.FileConfiguration;
import java.io.File;
import java.util.regex.Pattern;
import me.realized.duels.util.Loadable;
import org.bukkit.plugin.java.JavaPlugin;

public abstract class AbstractConfiguration<P extends JavaPlugin> implements Loadable
{
    private static final String CONVERT_START = "[!] Converting your current configuration (%s) to the new version...";
    private static final String CONVERT_SAVE = "[!] Your old configuration was stored as %s.";
    private static final String CONVERT_DONE = "[!] Conversion complete!";
    private static final Pattern KEY_PATTERN;
    private static final Pattern COMMENT_PATTERN;
    protected final P plugin;
    private final String name;
    private final File file;
    private FileConfiguration configuration;
    
    public AbstractConfiguration(final P plugin, final String name) {
        this.plugin = plugin;
        this.name = name + ".yml";
        this.file = new File(plugin.getDataFolder(), this.name);
    }
    
    @Override
    public void handleLoad() throws Exception {
        if (!this.file.exists()) {
            this.plugin.saveResource(this.name, true);
        }
        this.loadValues(this.configuration = (FileConfiguration)YamlConfiguration.loadConfiguration(this.file));
    }
    
    @Override
    public void handleUnload() {
    }
    
    protected abstract void loadValues(final FileConfiguration configuration) throws Exception;
    
    protected int getLatestVersion() throws Exception {
        final InputStream stream = this.plugin.getClass().getResourceAsStream("/" + this.name);
        if (stream == null) {
            throw new IllegalStateException(this.plugin.getName() + "'s jar file was replaced, but a reload was called! Please restart your server instead when updating this plugin.");
        }
        try (final BufferedReader reader = new BufferedReader(new InputStreamReader(stream, Charsets.UTF_8))) {
            return YamlConfiguration.loadConfiguration((Reader)reader).getInt("config-version", -1);
        }
    }
    
    protected FileConfiguration convert(final Converter converter) throws IOException {
        this.plugin.getLogger().info(String.format("[!] Converting your current configuration (%s) to the new version...", this.name));
        final Map<String, Object> oldValues = new HashMap<String, Object>();
        final Iterator iterator = this.configuration.getKeys(true).iterator();
        String key = null;
        while (iterator.hasNext()) {
            key = (String)iterator.next();
            if (key.equals("config-version")) {
                continue;
            }
            final Object value = this.configuration.get(key);
            if (value instanceof MemorySection) {
                continue;
            }
            oldValues.put(key, value);
        }
        if (converter != null) {
            converter.renamedKeys().forEach((old, changed) -> {
                final Object previous = oldValues.get(old);
                if (previous != null) {
                    oldValues.remove(old);
                    oldValues.put(changed, previous);
                }
                return;
            });
        }
        final String newName = this.name.replace(".yml", "") + "-" + System.currentTimeMillis() + ".yml";
        final File copied = Files.copy(this.file.toPath(), new File(this.plugin.getDataFolder(), newName).toPath(), new CopyOption[0]).toFile();
        this.plugin.getLogger().info(String.format("[!] Your old configuration was stored as %s.", copied.getName()));
        this.plugin.saveResource(this.name, true);
        try (final BufferedReader reader = new BufferedReader(new InputStreamReader(new FileInputStream(this.file), Charsets.UTF_8))) {
            final Multimap<String, List<String>> comments = (Multimap<String, List<String>>)LinkedListMultimap.create();
            final List<String> currentComments = new ArrayList<String>();
            String line;
            while ((line = reader.readLine()) != null) {
                final Matcher matcher;
                if ((matcher = AbstractConfiguration.KEY_PATTERN.matcher(line)).find() && !AbstractConfiguration.COMMENT_PATTERN.matcher(line).matches()) {
                    comments.put((Object)matcher.group(2), (Object)Lists.newArrayList((Iterable)currentComments));
                    currentComments.clear();
                }
                else {
                    if (!AbstractConfiguration.COMMENT_PATTERN.matcher(line).matches()) {
                        continue;
                    }
                    currentComments.add(line);
                }
            }
            this.configuration = (FileConfiguration)YamlConfiguration.loadConfiguration(this.file);
            final FileConfigurationOptions options = this.configuration.options();
            options.header((String)null);
            final Method method = ReflectionUtil.getDeclaredMethodUnsafe(FileConfigurationOptions.class, "parseComments", Boolean.TYPE);
            if (method != null) {
                try {
                    method.invoke(options, false);
                }
                catch (final IllegalAccessException | InvocationTargetException ex) {}
            }
            for (final Map.Entry<String, Object> entry : oldValues.entrySet()) {
                final String key2 = entry.getKey();
                final Object value2 = this.configuration.get(key2);
                if ((value2 != null && !(value2 instanceof MemorySection)) || this.transferredSections().stream().anyMatch(section -> key.startsWith(section))) {
                    this.configuration.set(key2, entry.getValue());
                }
            }
            final List<String> commentlessData = Lists.newArrayList((Object[])this.configuration.saveToString().split("\n"));
            try (final BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.file), Charsets.UTF_8))) {
                for (final String data : commentlessData) {
                    final Matcher matcher = AbstractConfiguration.KEY_PATTERN.matcher(data);
                    if (matcher.find()) {
                        final String key3 = matcher.group(2);
                        final Collection<List<String>> result = comments.get((Object)key3);
                        if (result != null) {
                            final List<List<String>> commentData = Lists.newArrayList((Iterable)result);
                            if (!commentData.isEmpty()) {
                                for (final String comment : commentData.get(0)) {
                                    writer.write(comment);
                                    writer.newLine();
                                }
                                commentData.remove(0);
                                comments.replaceValues((Object)key3, (Iterable)commentData);
                            }
                        }
                    }
                    writer.write(data);
                    if (commentlessData.indexOf(data) + 1 < commentlessData.size()) {
                        writer.newLine();
                    }
                    else {
                        if (currentComments.isEmpty()) {
                            continue;
                        }
                        writer.newLine();
                    }
                }
                for (final String comment2 : currentComments) {
                    writer.write(comment2);
                    if (currentComments.indexOf(comment2) + 1 < currentComments.size()) {
                        writer.newLine();
                    }
                }
                writer.flush();
            }
            this.plugin.getLogger().info("[!] Conversion complete!");
        }
        return this.configuration;
    }
    
    protected Set<String> transferredSections() {
        return Collections.emptySet();
    }
    
    static {
        KEY_PATTERN = Pattern.compile("^([ ]*)([^ \"]+)[:].*$");
        COMMENT_PATTERN = Pattern.compile("^([ ]*[#].*)|[ ]*$");
    }
}
