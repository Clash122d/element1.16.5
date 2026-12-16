// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.blib.configuration;

import java.util.Objects;
import org.by1337.blib.geom.Vec3i;
import org.by1337.blib.geom.Vec3d;
import org.by1337.blib.geom.Vec2i;
import org.by1337.blib.geom.Vec2d;
import org.by1337.blib.geom.IntAABB;
import org.by1337.blib.geom.AABB;
import org.bukkit.configuration.MemorySection;
import org.by1337.blib.world.Vector2D;
import org.by1337.blib.world.BlockPosition;
import org.bukkit.util.Vector;
import org.bukkit.inventory.ItemFlag;
import org.bukkit.block.Biome;
import java.util.UUID;
import org.by1337.blib.util.SpacedNameKey;
import org.bukkit.Color;
import org.bukkit.inventory.ItemStack;
import org.bukkit.Particle;
import org.bukkit.Material;
import org.by1337.blib.util.NameKey;
import java.util.ArrayList;
import java.util.Collection;
import org.bukkit.configuration.ConfigurationSection;
import java.util.Iterator;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.stream.Stream;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.List;
import java.util.function.Function;
import org.by1337.blib.configuration.reflection.GsonYamlConvertor;
import org.by1337.blib.configuration.adapter.AdapterRegistry;
import blib.com.mojang.serialization.DynamicOps;
import blib.com.mojang.datafixers.util.Pair;
import blib.com.mojang.serialization.DataResult;
import blib.com.mojang.serialization.Codec;
import org.jetbrains.annotations.Nullable;

public class YamlValue
{
    public static final YamlValue EMPTY;
    @Nullable
    private final Object value;
    
    @Deprecated
    public YamlValue(@Nullable final Object value) {
        this.value = value;
    }
    
    public static YamlValue wrap(@Nullable final Object value) {
        return (YamlValue)((value instanceof YamlValue) ? value : new YamlValue(value));
    }
    
    public <T> DataResult<Pair<T, YamlValue>> decode(final Codec<T> codec) {
        return codec.decode(YamlOps.INSTANCE, this);
    }
    
    public <T> T getAs(final Class<T> type) {
        return AdapterRegistry.getAs(this.value, type);
    }
    
    public <T> T getAs(final Class<T> type, final T def) {
        if (this.value == null) {
            return def;
        }
        return this.getAs(type);
    }
    
    @Nullable
    public Object getValue() {
        return this.value;
    }
    
    public <T> T deserializeFromYaml(final Class<T> type) {
        return GsonYamlConvertor.deserializeFromYaml(type, new YamlContext(YamlContext.getMemorySection(this.value)));
    }
    
    public <T> List<T> getAsList(final Function<YamlValue, T> function, final List<T> def) {
        if (this.value == null) {
            return def;
        }
        return this.getAsList(function);
    }
    
    public <T> List<T> getAsList(final Class<T> type) {
        return this.getAsList(v -> v.getAs((Class<Object>)type));
    }
    
    public <T> List<T> getAsList(final Function<YamlValue, T> function) {
        return this.stream().map((Function<? super YamlValue, ?>)function).collect((Collector<? super Object, ?, List<T>>)Collectors.toList());
    }
    
    public Stream<YamlValue> stream() {
        return ((List)this.value).stream().map(YamlValue::wrap);
    }
    
    public Set<Map.Entry<YamlValue, YamlValue>> entrySet() {
        return this.getAsMap(Function.identity(), Function.identity()).entrySet();
    }
    
    public Stream<org.by1337.blib.util.Pair<YamlValue, YamlValue>> mapStream() {
        final Map<String, ?> map0 = YamlContext.getMemorySection(this.value).getValues(false);
        return map0.entrySet().stream().map(e -> org.by1337.blib.util.Pair.of(wrap(e.getKey()), wrap(e.getValue())));
    }
    
    public <V> Map<String, V> getAsMap(final Class<V> valueType) {
        return this.getAsMap(String.class, valueType);
    }
    
    public <V> Map<String, V> getAsMap(final Class<V> valueType, final Map<String, V> def) {
        return this.getAsMap(String.class, valueType, def);
    }
    
    public <K, V> Map<K, V> getAsMap(final Class<K> keyType, final Class<V> valueType, final Map<K, V> def) {
        if (this.value == null) {
            return def;
        }
        return this.getAsMap(keyType, valueType);
    }
    
    public <K, V> Map<K, V> getAsMap(final Class<K> keyType, final Class<V> valueType) {
        return this.getAsMap(k -> k.getAs((Class<Object>)keyType), v -> v.getAs((Class<Object>)valueType));
    }
    
    public <K, V> Map<K, V> getAsMap(final Function<YamlValue, K> keyMapper, final Function<YamlValue, V> valueMapper, final Map<K, V> def) {
        if (this.value == null) {
            return def;
        }
        return this.getAsMap(keyMapper, valueMapper);
    }
    
    public <V> Map<String, V> getAsMap(final Function<YamlValue, V> valueMapper, final Map<String, V> def) {
        if (this.value == null) {
            return def;
        }
        return this.getAsMap(valueMapper);
    }
    
    public <V> Map<String, V> getAsMap(final Function<YamlValue, V> valueMapper) {
        return this.getAsMap(YamlValue::getAsString, valueMapper);
    }
    
    public <K, V> Map<K, V> getAsMap(final Function<YamlValue, K> keyMapper, final Function<YamlValue, V> valueMapper) {
        final Map<String, ?> map0 = YamlContext.getMemorySection(this.value).getValues(false);
        final Map<K, V> map2 = new HashMap<K, V>();
        for (final Map.Entry<String, ?> entry : map0.entrySet()) {
            map2.put(keyMapper.apply(wrap(entry.getKey())), valueMapper.apply(wrap(entry.getValue())));
        }
        return map2;
    }
    
    public boolean isMap() {
        return this.value instanceof Map || this.value instanceof ConfigurationSection || this.value instanceof YamlContext;
    }
    
    public boolean isList() {
        return this.value instanceof List;
    }
    
    public boolean isEmpty() {
        return this.value == null;
    }
    
    public boolean isPrimitive() {
        return !this.isMap() && !this.isList();
    }
    
    public Object unpack() {
        return unpack(this.value);
    }
    
    public static Object unpack(@Nullable final Object val) {
        Object o;
        for (o = val; o instanceof YamlValue; o = ((YamlValue)o).unpack()) {}
        if (o instanceof Map) {
            final Map<?, ?> m = (Map<?, ?>)o;
            return unpackMap(m);
        }
        if (o instanceof List) {
            final List<?> list = (List<?>)o;
            return unpackList(list);
        }
        return o;
    }
    
    public static Map<?, ?> unpackMap(final Map<?, ?> map) {
        final Map<Object, Object> result = new HashMap<Object, Object>();
        for (final Object o : map.keySet()) {
            result.put(unpack(o), unpack(map.get(o)));
        }
        return result;
    }
    
    public static Collection<?> unpackList(final Collection<?> list) {
        final List<Object> result = new ArrayList<Object>();
        for (final Object o : list) {
            result.add(unpack(o));
        }
        return result;
    }
    
    public Double getAsDouble(final Double def) {
        return this.getAs(Double.class, def);
    }
    
    public Double getAsDouble() {
        return this.getAs(Double.class);
    }
    
    public Float getAsFloat(final Float def) {
        return this.getAs(Float.class, def);
    }
    
    public Float getAsFloat() {
        return this.getAs(Float.class);
    }
    
    public Integer getAsInteger(final Integer def) {
        return this.getAs(Integer.class, def);
    }
    
    public Integer getAsInteger() {
        return this.getAs(Integer.class);
    }
    
    public Long getAsLong(final Long def) {
        return this.getAs(Long.class, def);
    }
    
    public Long getAsLong() {
        return this.getAs(Long.class);
    }
    
    public Boolean getAsBoolean(final Boolean def) {
        return this.getAs(Boolean.class, def);
    }
    
    public Boolean getAsBoolean() {
        return this.getAs(Boolean.class);
    }
    
    public Short getAsShort(final Short def) {
        return this.getAs(Short.class, def);
    }
    
    public Short getAsShort() {
        return this.getAs(Short.class);
    }
    
    public NameKey getAsNameKey(final NameKey def) {
        return this.getAs(NameKey.class, def);
    }
    
    public NameKey getAsNameKey() {
        return this.getAs(NameKey.class);
    }
    
    public Material getAsMaterial(final Material def) {
        return this.getAs(Material.class, def);
    }
    
    public Material getAsMaterial() {
        return this.getAs(Material.class);
    }
    
    public Particle getAsParticle(final Particle def) {
        return this.getAs(Particle.class, def);
    }
    
    public Particle getAsParticle() {
        return this.getAs(Particle.class);
    }
    
    public ItemStack getAsItemStack(final ItemStack def) {
        return this.getAs(ItemStack.class, def);
    }
    
    public ItemStack getAsItemStack() {
        return this.getAs(ItemStack.class);
    }
    
    public Color getAsColor(final Color def) {
        return this.getAs(Color.class, def);
    }
    
    public Color getAsColor() {
        return this.getAs(Color.class);
    }
    
    public SpacedNameKey getAsSpacedNameKey(final SpacedNameKey def) {
        return this.getAs(SpacedNameKey.class, def);
    }
    
    public SpacedNameKey getAsSpacedNameKey() {
        return this.getAs(SpacedNameKey.class);
    }
    
    public String getAsString(final String def) {
        return this.getAs(String.class, def);
    }
    
    public String getAsString() {
        return this.getAs(String.class);
    }
    
    public Object getAsObject(final Object def) {
        return this.getAs(Object.class, def);
    }
    
    public Object getAsObject() {
        return this.getAs(Object.class);
    }
    
    public UUID getAsUUID(final UUID def) {
        return this.getAs(UUID.class, def);
    }
    
    public UUID getAsUUID() {
        return this.getAs(UUID.class);
    }
    
    public Biome getAsBiome(final Biome def) {
        return this.getAs(Biome.class, def);
    }
    
    public Biome getAsBiome() {
        return this.getAs(Biome.class);
    }
    
    public ItemFlag getAsItemFlag(final ItemFlag def) {
        return this.getAs(ItemFlag.class, def);
    }
    
    public ItemFlag getAsItemFlag() {
        return this.getAs(ItemFlag.class);
    }
    
    public Vector getAsVector(final Vector def) {
        return this.getAs(Vector.class, def);
    }
    
    public Vector getAsVector() {
        return this.getAs(Vector.class);
    }
    
    public BlockPosition getAsBlockPosition(final BlockPosition def) {
        return this.getAs(BlockPosition.class, def);
    }
    
    public BlockPosition getAsBlockPosition() {
        return this.getAs(BlockPosition.class);
    }
    
    public Vector2D getAsVector2D(final Vector2D def) {
        return this.getAs(Vector2D.class, def);
    }
    
    public Vector2D getAsVector2D() {
        return this.getAs(Vector2D.class);
    }
    
    public YamlContext getAsYamlContext(final YamlContext def) {
        return this.getAs(YamlContext.class, def);
    }
    
    public YamlContext getAsYamlContext() {
        return this.getAs(YamlContext.class);
    }
    
    public MemorySection getAsMemorySection(final MemorySection def) {
        return this.getAs(MemorySection.class, def);
    }
    
    public MemorySection getAsMemorySection() {
        return this.getAs(MemorySection.class);
    }
    
    public AABB getAsAABB(final AABB def) {
        return this.getAs(AABB.class, def);
    }
    
    public AABB getAsAABB() {
        return this.getAs(AABB.class);
    }
    
    public IntAABB getAsIntAABB(final IntAABB def) {
        return this.getAs(IntAABB.class, def);
    }
    
    public IntAABB getAsIntAABB() {
        return this.getAs(IntAABB.class);
    }
    
    public Vec2d getAsVec2d(final Vec2d def) {
        return this.getAs(Vec2d.class, def);
    }
    
    public Vec2d getAsVec2d() {
        return this.getAs(Vec2d.class);
    }
    
    public Vec2i getAsVec2i(final Vec2i def) {
        return this.getAs(Vec2i.class, def);
    }
    
    public Vec2i getAsVec2i() {
        return this.getAs(Vec2i.class);
    }
    
    public Vec3d getAsVec3d(final Vec3d def) {
        return this.getAs(Vec3d.class, def);
    }
    
    public Vec3d getAsVec3d() {
        return this.getAs(Vec3d.class);
    }
    
    public Vec3i getAsVec3i(final Vec3i def) {
        return this.getAs(Vec3i.class, def);
    }
    
    public Vec3i getAsVec3i() {
        return this.getAs(Vec3i.class);
    }
    
    @Override
    public String toString() {
        return "YamlValue{value=" + String.valueOf(this.value);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final YamlValue yamlValue = (YamlValue)o;
        return Objects.equals(this.value, yamlValue.value);
    }
    
    @Override
    public int hashCode() {
        return Objects.hashCode(this.value);
    }
    
    static {
        EMPTY = new YamlValue(null);
    }
}
