// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shadow.configme.resource;

import java.io.InputStream;
import net.skinsrestorer.shadow.snakeyaml.error.YAMLException;
import java.io.IOException;
import net.skinsrestorer.shadow.configme.exception.ConfigMeException;
import java.io.Reader;
import net.skinsrestorer.shadow.snakeyaml.Yaml;
import java.io.InputStreamReader;
import java.nio.file.Files;
import java.nio.file.OpenOption;
import java.util.Iterator;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.LinkedHashSet;
import java.util.Collections;
import java.util.Set;
import java.util.List;
import java.io.File;
import java.nio.charset.StandardCharsets;
import net.skinsrestorer.shadow.jbannotations.NotNull;
import net.skinsrestorer.shadow.jbannotations.Nullable;
import java.util.Map;
import java.nio.charset.Charset;
import java.nio.file.Path;

public class YamlFileReader implements PropertyReader
{
    private final Path path;
    private final Charset charset;
    @Nullable
    private final Map<String, Object> root;
    
    public YamlFileReader(@NotNull final Path path) {
        this(path, StandardCharsets.UTF_8, true);
    }
    
    public YamlFileReader(@NotNull final Path path, @NotNull final Charset charset) {
        this(path, charset, true);
    }
    
    public YamlFileReader(@NotNull final Path path, @NotNull final Charset charset, final boolean splitDotPaths) {
        this.path = path;
        this.charset = charset;
        this.root = this.loadFile(splitDotPaths);
    }
    
    @Deprecated
    public YamlFileReader(@NotNull final File file) {
        this(file.toPath(), StandardCharsets.UTF_8);
    }
    
    @Nullable
    @Override
    public Object getObject(@NotNull final String path) {
        if (path.isEmpty()) {
            return this.root;
        }
        Object node = this.root;
        final String[] split;
        final String[] keys = split = path.split("\\.");
        for (final String key : split) {
            node = getEntryIfIsMap(key, node);
            if (node == null) {
                return null;
            }
        }
        return node;
    }
    
    @Nullable
    @Override
    public String getString(@NotNull final String path) {
        return this.getTypedObject(path, String.class);
    }
    
    @Nullable
    @Override
    public Integer getInt(@NotNull final String path) {
        final Number n = this.getTypedObject(path, Number.class);
        return (n == null) ? null : Integer.valueOf(n.intValue());
    }
    
    @Nullable
    @Override
    public Double getDouble(@NotNull final String path) {
        final Number n = this.getTypedObject(path, Number.class);
        return (n == null) ? null : Double.valueOf(n.doubleValue());
    }
    
    @Nullable
    @Override
    public Boolean getBoolean(@NotNull final String path) {
        return this.getTypedObject(path, Boolean.class);
    }
    
    @Nullable
    @Override
    public List<?> getList(@NotNull final String path) {
        return this.getTypedObject(path, List.class);
    }
    
    @Override
    public boolean contains(@NotNull final String path) {
        return this.getObject(path) != null;
    }
    
    @NotNull
    @Override
    public Set<String> getKeys(final boolean onlyLeafNodes) {
        if (this.root == null) {
            return Collections.emptySet();
        }
        final Set<String> allKeys = new LinkedHashSet<String>();
        this.collectKeysIntoSet("", this.root, allKeys, onlyLeafNodes);
        return allKeys;
    }
    
    @NotNull
    @Override
    public Set<String> getChildKeys(@NotNull final String path) {
        final Object object = this.getObject(path);
        if (object instanceof Map) {
            final String pathPrefix = path.isEmpty() ? "" : (path + ".");
            return (Set)((Map)object).keySet().stream().map(childPath -> pathPrefix + childPath).collect(Collectors.toCollection(LinkedHashSet::new));
        }
        return Collections.emptySet();
    }
    
    private void collectKeysIntoSet(@NotNull final String path, @NotNull final Map<String, Object> map, @NotNull final Set<String> result, final boolean onlyLeafNodes) {
        for (final Map.Entry<String, Object> entry : map.entrySet()) {
            final String childPath = path.isEmpty() ? entry.getKey() : (path + "." + entry.getKey());
            if (!onlyLeafNodes || isLeafValue(entry.getValue())) {
                result.add(childPath);
            }
            if (entry.getValue() instanceof Map) {
                this.collectKeysIntoSet(childPath, entry.getValue(), result, onlyLeafNodes);
            }
        }
    }
    
    private static boolean isLeafValue(@Nullable final Object o) {
        return !(o instanceof Map) || ((Map)o).isEmpty();
    }
    
    @Nullable
    protected Map<String, Object> loadFile(final boolean splitDotPaths) {
        try (final InputStream is = Files.newInputStream(this.path, new OpenOption[0]);
             final InputStreamReader isr = new InputStreamReader(is, this.charset)) {
            final Map<Object, Object> rootMap = new Yaml().load(isr);
            return this.normalizeMap(rootMap, splitDotPaths);
        }
        catch (final IOException e) {
            throw new ConfigMeException("Could not read file '" + this.path + "'", e);
        }
        catch (final ClassCastException e2) {
            throw new ConfigMeException("Top-level is not a map in '" + this.path + "'", e2);
        }
        catch (final YAMLException e3) {
            throw new ConfigMeException("YAML error while trying to load file '" + this.path + "'", e3);
        }
    }
    
    @Nullable
    protected Map<String, Object> normalizeMap(@Nullable final Map<Object, Object> map, final boolean splitDotPaths) {
        return new MapNormalizer(splitDotPaths).normalizeMap(map);
    }
    
    @Deprecated
    @NotNull
    protected final File getFile() {
        return this.path.toFile();
    }
    
    @NotNull
    protected final Path getPath() {
        return this.path;
    }
    
    @Deprecated
    @Nullable
    protected final Map<String, Object> getRoot() {
        return this.root;
    }
    
    @Nullable
    protected <T> T getTypedObject(@NotNull final String path, @NotNull final Class<T> clazz) {
        final Object value = this.getObject(path);
        if (clazz.isInstance(value)) {
            return clazz.cast(value);
        }
        return null;
    }
    
    @Nullable
    private static Object getEntryIfIsMap(@NotNull final String key, @Nullable final Object value) {
        if (value instanceof Map) {
            return ((Map)value).get(key);
        }
        return null;
    }
}
