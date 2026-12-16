// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.blib.configuration;

import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.configuration.ConfigurationSection;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Function;
import org.jetbrains.annotations.Contract;
import java.util.Iterator;
import java.util.List;
import java.util.HashMap;
import java.util.Map;
import java.util.Collection;
import java.util.ArrayList;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.NotNull;
import org.by1337.blib.world.BLocation;
import org.bukkit.inventory.ItemStack;
import org.bukkit.Particle;
import org.bukkit.Material;
import org.by1337.blib.util.NameKey;
import org.by1337.blib.configuration.adapter.AdapterRegistry;
import org.bukkit.configuration.MemorySection;

public class YamlContext
{
    private MemorySection section;
    
    public YamlValue getAsYamlValue() {
        return YamlValue.wrap(this.section);
    }
    
    public YamlValue get() {
        return YamlValue.wrap(this.section);
    }
    
    public YamlValue get(final String path) {
        return YamlValue.wrap(this.section.get(path));
    }
    
    public YamlValue getAsYamlValue(final String path) {
        return YamlValue.wrap(this.section.get(path));
    }
    
    public YamlValue getAsYamlValue(final String path, final Object def) {
        return YamlValue.wrap(this.section.get(path, def));
    }
    
    public boolean has(final String path) {
        return this.section.contains(path);
    }
    
    public YamlContext(final MemorySection section) {
        this.section = section;
    }
    
    public Byte getAsByte(final String path) {
        return AdapterRegistry.getAs(this.section.get(path), Byte.class);
    }
    
    public Byte getAsByte(final String path, final Byte def) {
        if (!this.section.contains(path)) {
            return def;
        }
        return this.getAsByte(path);
    }
    
    public Double getAsDouble(final String path) {
        return AdapterRegistry.getAs(this.section.get(path), Double.class);
    }
    
    public Double getAsDouble(final String path, final Double def) {
        if (!this.section.contains(path)) {
            return def;
        }
        return this.getAsDouble(path);
    }
    
    public Float getAsFloat(final String path) {
        return AdapterRegistry.getAs(this.section.get(path), Float.class);
    }
    
    public Float getAsFloat(final String path, final Float def) {
        if (!this.section.contains(path)) {
            return def;
        }
        return this.getAsFloat(path);
    }
    
    public Integer getAsInteger(final String path) {
        return AdapterRegistry.getAs(this.section.get(path), Integer.class);
    }
    
    public Integer getAsInteger(final String path, final Integer def) {
        if (!this.section.contains(path)) {
            return def;
        }
        return this.getAsInteger(path);
    }
    
    public Long getAsLong(final String path) {
        return AdapterRegistry.getAs(this.section.get(path), Long.class);
    }
    
    public Long getAsLong(final String path, final Long def) {
        if (!this.section.contains(path)) {
            return def;
        }
        return this.getAsLong(path);
    }
    
    public Boolean getAsBoolean(final String path) {
        return AdapterRegistry.getAs(this.section.get(path), Boolean.class);
    }
    
    public Boolean getAsBoolean(final String path, final Boolean def) {
        if (!this.section.contains(path)) {
            return def;
        }
        return this.getAsBoolean(path);
    }
    
    public Class<?> getAsClass(final String path) {
        return AdapterRegistry.getAs(this.section.get(path), Class.class);
    }
    
    public Class<?> getAsClass(final String path, final Class<?> def) {
        if (!this.section.contains(path)) {
            return def;
        }
        return this.getAsClass(path);
    }
    
    public Short getAsShort(final String path) {
        return AdapterRegistry.getAs(this.section.get(path), Short.class);
    }
    
    public Short getAsShort(final String path, final Short def) {
        if (!this.section.contains(path)) {
            return def;
        }
        return this.getAsShort(path);
    }
    
    public NameKey getAsNameKey(final String path) {
        return AdapterRegistry.getAs(this.section.get(path), NameKey.class);
    }
    
    public NameKey getAsNameKey(final String path, final NameKey def) {
        if (!this.section.contains(path)) {
            return def;
        }
        return this.getAsNameKey(path);
    }
    
    public Material getAsMaterial(final String path) {
        return AdapterRegistry.getAs(this.section.get(path), Material.class);
    }
    
    public Material getAsMaterial(final String path, final Material def) {
        if (!this.section.contains(path)) {
            return def;
        }
        return this.getAsMaterial(path);
    }
    
    public Particle getAsParticle(final String path) {
        return AdapterRegistry.getAs(this.section.get(path), Particle.class);
    }
    
    public Particle getAsParticle(final String path, final Particle def) {
        if (!this.section.contains(path)) {
            return def;
        }
        return this.getAsParticle(path);
    }
    
    public <T> T getAs(final String path, final Class<T> clazz) {
        return AdapterRegistry.getAs(this.section.get(path), clazz);
    }
    
    public <T> T getAs(final String path, final Class<T> clazz, final T def) {
        if (!this.section.contains(path)) {
            return def;
        }
        return this.getAs(path, clazz);
    }
    
    public String getAsString(final String path) {
        return this.section.getString(path);
    }
    
    public String getAsString(final String path, final String def) {
        if (!this.section.contains(path)) {
            return def;
        }
        return this.getAsString(path);
    }
    
    public ItemStack getAsItemStack(final String path) {
        return AdapterRegistry.getAs(this.section.get(path), ItemStack.class);
    }
    
    public ItemStack getAsItemStack(final String path, final ItemStack def) {
        if (!this.section.contains(path)) {
            return def;
        }
        return this.getAsItemStack(path);
    }
    
    public BLocation getAsBLocation(final String path) {
        return AdapterRegistry.getAs(this.section.get(path), BLocation.class);
    }
    
    public BLocation getAsBLocation(final String path, final BLocation def) {
        if (!this.section.contains(path)) {
            return def;
        }
        return this.getAsBLocation(path);
    }
    
    public void set(@NotNull final String path, @Nullable final Object obj) {
        this.section.set(path, serialize(obj));
    }
    
    @Contract("null -> null")
    public static Object serialize(@Nullable final Object obj) {
        if (obj == null) {
            return null;
        }
        if (obj instanceof final YamlValue yamlValue) {
            return serialize(yamlValue.getValue());
        }
        if (obj instanceof final Object[]array) {
            final List<Object> out = new ArrayList<Object>();
            for (final Object o : array) {
                out.add(serialize(o));
            }
            return out;
        }
        if (obj instanceof Collection) {
            final Collection<?> list = (Collection<?>)obj;
            final List<Object> out = new ArrayList<Object>();
            for (final Object o2 : list) {
                out.add(serialize(o2));
            }
            return out;
        }
        if (obj instanceof Map) {
            final Map<?, ?> map = (Map<?, ?>)obj;
            final Map<Object, Object> map2 = new HashMap<Object, Object>();
            for (final Map.Entry<?, ?> entry : map.entrySet()) {
                map2.put(serialize(entry.getKey()), serialize(entry.getValue()));
            }
            return map2;
        }
        return AdapterRegistry.serialize(obj);
    }
    
    public <T> List<T> getList(final String path, final Class<T> valueType, final List<T> def) {
        if (!this.section.contains(path)) {
            return def;
        }
        return this.getList(path, valueType);
    }
    
    public <T> List<T> getList(final String path, final Class<T> valueType) {
        return this.getList(path, v -> AdapterRegistry.getAs(v, (Class<Object>)valueType));
    }
    
    public <T> List<T> getList(final String path, final Function<Object, T> valueFunction) {
        return (List)this.section.getList(path).stream().map(valueFunction).collect(Collectors.toList());
    }
    
    public <V> Map<String, V> getMap(final String path, final Class<V> valueType, final Map<String, V> def) {
        if (!this.section.contains(path)) {
            return def;
        }
        return this.getMap(path, valueType);
    }
    
    public <V> Map<String, V> getMap(final String path, final Class<V> valueType) {
        return this.getMap(path, valueType, String.class);
    }
    
    public <K, V> Map<K, V> getMap(final String path, final Class<V> valueType, final Class<K> keyType, final Map<K, V> def) {
        if (!this.section.contains(path)) {
            return def;
        }
        return this.getMap(path, valueType, keyType);
    }
    
    public <K, V> Map<K, V> getMap(final String path, final Class<V> valueType, final Class<K> keyType) {
        return this.getMap(path, v -> AdapterRegistry.getAs(v, (Class<Object>)valueType), k -> AdapterRegistry.getAs(k, (Class<Object>)keyType));
    }
    
    public <K, V> Map<K, V> getMap(final String path, final Function<Object, V> valueFunction, final Function<Object, K> keyFunction) {
        final Map<String, ?> map = getMemorySection(this.section.get(path)).getValues(false);
        final Map<K, V> out = new HashMap<K, V>();
        for (final Map.Entry<String, ?> entry : map.entrySet()) {
            out.put(keyFunction.apply(entry.getKey()), valueFunction.apply(entry.getValue()));
        }
        return out;
    }
    
    public <V> Map<String, List<V>> getMapList(final String path, final Class<V> valueType) {
        return this.getMapList(path, valueType, String.class);
    }
    
    public <K, V> Map<K, List<V>> getMapList(final String path, final Class<V> valueType, final Class<K> keyType) {
        return this.getMap(path, v -> ((List)v).stream().map(o -> AdapterRegistry.getAs(o, (Class<Object>)valueType)).collect(Collectors.toList()), k -> AdapterRegistry.getAs(k, (Class<Object>)keyType));
    }
    
    public static MemorySection getMemorySection(Object o, final ConfigurationSection root) {
        if (o instanceof final YamlValue v) {
            o = v.unpack();
        }
        if (o instanceof Map) {
            final Map<?, ?> map = (Map<?, ?>)o;
            return (MemorySection)convertMapsToSections(YamlValue.unpackMap(map), root);
        }
        if (o instanceof final YamlContext context) {
            return context.section;
        }
        return (MemorySection)o;
    }
    
    public static MemorySection getMemorySection(final Object o) {
        return getMemorySection(o, (ConfigurationSection)new YamlConfiguration());
    }
    
    public static ConfigurationSection convertMapsToSections(@NotNull final Map<?, ?> input, @NotNull final ConfigurationSection section) {
        for (final Map.Entry<?, ?> entry : input.entrySet()) {
            final String key = entry.getKey().toString();
            final Object value = entry.getValue();
            if (value instanceof Map) {
                convertMapsToSections((Map<?, ?>)value, section.createSection(key));
            }
            else {
                section.set(key, value);
            }
        }
        return section;
    }
    
    public MemorySection getHandle() {
        return this.section;
    }
    
    protected void setSection(final MemorySection section) {
        this.section = section;
    }
}
