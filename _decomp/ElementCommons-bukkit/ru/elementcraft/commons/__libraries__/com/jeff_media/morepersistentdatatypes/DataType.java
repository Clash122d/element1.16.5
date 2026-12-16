// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.jeff_media.morepersistentdatatypes;

import java.util.stream.IntStream;
import org.bukkit.NamespacedKey;
import ru.elementcraft.commons.__libraries__.com.jeff_media.morepersistentdatatypes.datatypes.StringArrayDataType;
import java.nio.charset.StandardCharsets;
import ru.elementcraft.commons.__libraries__.com.jeff_media.morepersistentdatatypes.datatypes.ShortArrayDataType;
import ru.elementcraft.commons.__libraries__.com.jeff_media.morepersistentdatatypes.datatypes.FloatArrayDataType;
import ru.elementcraft.commons.__libraries__.com.jeff_media.morepersistentdatatypes.datatypes.DoubleArrayDataType;
import ru.elementcraft.commons.__libraries__.com.jeff_media.morepersistentdatatypes.datatypes.CharArrayDataType;
import ru.elementcraft.commons.__libraries__.com.jeff_media.morepersistentdatatypes.datatypes.BooleanArrayDataType;
import ru.elementcraft.commons.__libraries__.com.jeff_media.morepersistentdatatypes.datatypes.UuidDataType;
import ru.elementcraft.commons.__libraries__.com.jeff_media.morepersistentdatatypes.datatypes.FileConfigurationDataType;
import ru.elementcraft.commons.__libraries__.com.jeff_media.morepersistentdatatypes.datatypes.BlockDataArrayDataType;
import org.bukkit.Bukkit;
import ru.elementcraft.commons.__libraries__.com.jeff_media.morepersistentdatatypes.datatypes.serializable.ConfigurationSerializableArrayDataType;
import ru.elementcraft.commons.__libraries__.com.jeff_media.morepersistentdatatypes.datatypes.serializable.ConfigurationSerializableDataType;
import java.util.EnumMap;
import java.util.Hashtable;
import java.util.TreeMap;
import java.util.LinkedHashMap;
import java.util.IdentityHashMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.HashMap;
import ru.elementcraft.commons.__libraries__.com.jeff_media.morepersistentdatatypes.datatypes.collections.MapDataType;
import java.util.Map;
import java.util.EnumSet;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.HashSet;
import java.util.Set;
import java.util.LinkedList;
import java.util.ArrayList;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.jeff_media.morepersistentdatatypes.datatypes.collections.CollectionDataType;
import java.util.Collection;
import java.util.function.Supplier;
import ru.elementcraft.commons.__libraries__.com.jeff_media.morepersistentdatatypes.datatypes.collections.ArrayDataType;
import java.util.function.Function;
import ru.elementcraft.commons.__libraries__.com.jeff_media.morepersistentdatatypes.datatypes.GenericDataType;
import org.jetbrains.annotations.NotNull;
import org.bukkit.persistence.PersistentDataContainer;
import org.bukkit.util.Vector;
import java.util.UUID;
import org.bukkit.potion.PotionEffect;
import org.bukkit.entity.Player;
import org.bukkit.block.banner.Pattern;
import org.bukkit.OfflinePlayer;
import org.bukkit.Location;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.FireworkEffect;
import org.bukkit.configuration.file.FileConfiguration;
import java.util.Date;
import org.bukkit.configuration.serialization.ConfigurationSerializable;
import org.bukkit.Color;
import org.bukkit.util.BoundingBox;
import org.bukkit.util.BlockVector;
import org.bukkit.block.data.BlockData;
import org.bukkit.attribute.AttributeModifier;
import org.bukkit.persistence.PersistentDataType;

public interface DataType
{
    public static final PersistentDataType<byte[], AttributeModifier> ATTRIBUTE_MODIFIER = new ConfigurationSerializableDataType((Class<ConfigurationSerializable>)AttributeModifier.class);
    public static final PersistentDataType<byte[], AttributeModifier[]> ATTRIBUTE_MODIFIER_ARRAY = new ConfigurationSerializableArrayDataType((Class<ConfigurationSerializable[]>)AttributeModifier[].class);
    public static final PersistentDataType<String, BlockData> BLOCK_DATA = new GenericDataType((Class<Object>)String.class, (Class<Object>)BlockData.class, (Function<Object, Object>)Bukkit::createBlockData, (Function<Object, Object>)BlockData::getAsString);
    public static final PersistentDataType<byte[], BlockData[]> BLOCK_DATA_ARRAY = new BlockDataArrayDataType();
    public static final PersistentDataType<byte[], BlockVector> BLOCK_VECTOR = new ConfigurationSerializableDataType((Class<ConfigurationSerializable>)BlockVector.class);
    public static final PersistentDataType<byte[], BlockVector[]> BLOCK_VECTOR_ARRAY = new ConfigurationSerializableArrayDataType((Class<ConfigurationSerializable[]>)BlockVector[].class);
    public static final PersistentDataType<byte[], BoundingBox> BOUNDING_BOX = new ConfigurationSerializableDataType((Class<ConfigurationSerializable>)BoundingBox.class);
    public static final PersistentDataType<byte[], BoundingBox[]> BOUNDING_BOX_ARRAY = new ConfigurationSerializableArrayDataType((Class<ConfigurationSerializable[]>)BoundingBox[].class);
    public static final PersistentDataType<byte[], Color> COLOR = new ConfigurationSerializableDataType((Class<ConfigurationSerializable>)Color.class);
    public static final PersistentDataType<byte[], Color[]> COLOR_ARRAY = new ConfigurationSerializableArrayDataType((Class<ConfigurationSerializable[]>)Color[].class);
    public static final PersistentDataType<byte[], ConfigurationSerializable> CONFIGURATION_SERIALIZABLE = new ConfigurationSerializableDataType(ConfigurationSerializable.class);
    public static final PersistentDataType<byte[], ConfigurationSerializable[]> CONFIGURATION_SERIALIZABLE_ARRAY = new ConfigurationSerializableArrayDataType(ConfigurationSerializable[].class);
    public static final PersistentDataType<Long, Date> DATE = new GenericDataType((Class<Object>)Long.class, (Class<Object>)Date.class, (Function<Object, Object>)Date::new, (Function<Object, Object>)Date::getTime);
    public static final PersistentDataType<String, FileConfiguration> FILE_CONFIGURATION = new FileConfigurationDataType();
    public static final PersistentDataType<byte[], FireworkEffect> FIREWORK_EFFECT = new ConfigurationSerializableDataType((Class<ConfigurationSerializable>)FireworkEffect.class);
    public static final PersistentDataType<byte[], FireworkEffect[]> FIREWORK_EFFECT_ARRAY = new ConfigurationSerializableArrayDataType((Class<ConfigurationSerializable[]>)FireworkEffect[].class);
    public static final PersistentDataType<byte[], ItemMeta> ITEM_META = new ConfigurationSerializableDataType((Class<ConfigurationSerializable>)ItemMeta.class);
    public static final PersistentDataType<byte[], ItemMeta[]> ITEM_META_ARRAY = new ConfigurationSerializableArrayDataType((Class<ConfigurationSerializable[]>)ItemMeta[].class);
    public static final PersistentDataType<byte[], ItemStack> ITEM_STACK = new ConfigurationSerializableDataType((Class<ConfigurationSerializable>)ItemStack.class);
    public static final PersistentDataType<byte[], ItemStack[]> ITEM_STACK_ARRAY = new ConfigurationSerializableArrayDataType((Class<ConfigurationSerializable[]>)ItemStack[].class);
    public static final PersistentDataType<byte[], Location> LOCATION = new ConfigurationSerializableDataType((Class<ConfigurationSerializable>)Location.class);
    public static final PersistentDataType<byte[], Location[]> LOCATION_ARRAY = new ConfigurationSerializableArrayDataType((Class<ConfigurationSerializable[]>)Location[].class);
    public static final PersistentDataType<byte[], OfflinePlayer> OFFLINE_PLAYER = new ConfigurationSerializableDataType((Class<ConfigurationSerializable>)OfflinePlayer.class);
    public static final PersistentDataType<byte[], OfflinePlayer[]> OFFLINE_PLAYER_ARRAY = new ConfigurationSerializableArrayDataType((Class<ConfigurationSerializable[]>)OfflinePlayer[].class);
    public static final PersistentDataType<byte[], Pattern> PATTERN = new ConfigurationSerializableDataType((Class<ConfigurationSerializable>)Pattern.class);
    public static final PersistentDataType<byte[], Pattern[]> PATTERN_ARRAY = new ConfigurationSerializableArrayDataType((Class<ConfigurationSerializable[]>)Pattern[].class);
    public static final PersistentDataType<byte[], Player> PLAYER = new ConfigurationSerializableDataType((Class<ConfigurationSerializable>)Player.class);
    public static final PersistentDataType<byte[], Player[]> PLAYER_ARRAY = new ConfigurationSerializableArrayDataType((Class<ConfigurationSerializable[]>)Player[].class);
    public static final PersistentDataType<byte[], PotionEffect> POTION_EFFECT = new ConfigurationSerializableDataType((Class<ConfigurationSerializable>)PotionEffect.class);
    public static final PersistentDataType<byte[], PotionEffect[]> POTION_EFFECT_ARRAY = new ConfigurationSerializableArrayDataType((Class<ConfigurationSerializable[]>)PotionEffect[].class);
    public static final PersistentDataType<byte[], UUID> UUID = new UuidDataType();
    public static final PersistentDataType<byte[], Vector> VECTOR = new ConfigurationSerializableDataType((Class<ConfigurationSerializable>)Vector.class);
    public static final PersistentDataType<byte[], Vector[]> VECTOR_ARRAY = new ConfigurationSerializableArrayDataType((Class<ConfigurationSerializable[]>)Vector[].class);
    public static final PersistentDataType<Byte, Boolean> BOOLEAN = new GenericDataType((Class<Object>)Byte.class, (Class<Object>)Boolean.class, aByte -> aByte == 1, aBoolean -> Byte.valueOf((byte)(((boolean)aBoolean) ? 1 : 0)));
    public static final PersistentDataType<byte[], boolean[]> BOOLEAN_ARRAY = new BooleanArrayDataType();
    public static final PersistentDataType<Integer, Character> CHARACTER = new GenericDataType((Class<Object>)Integer.class, (Class<Object>)Character.class, integer -> Character.valueOf((char)(int)integer), character -> Integer.valueOf(character));
    public static final PersistentDataType<int[], char[]> CHARACTER_ARRAY = new CharArrayDataType();
    public static final PersistentDataType<byte[], double[]> DOUBLE_ARRAY = new DoubleArrayDataType();
    public static final PersistentDataType<byte[], float[]> FLOAT_ARRAY = new FloatArrayDataType();
    public static final PersistentDataType<byte[], short[]> SHORT_ARRAY = new ShortArrayDataType();
    public static final PersistentDataType<byte[], String[]> STRING_ARRAY = new StringArrayDataType(StandardCharsets.UTF_8);
    public static final PersistentDataType<Byte, Byte> BYTE = PersistentDataType.BYTE;
    public static final PersistentDataType<byte[], byte[]> BYTE_ARRAY = PersistentDataType.BYTE_ARRAY;
    public static final PersistentDataType<Double, Double> DOUBLE = PersistentDataType.DOUBLE;
    public static final PersistentDataType<Float, Float> FLOAT = PersistentDataType.FLOAT;
    public static final PersistentDataType<Integer, Integer> INTEGER = PersistentDataType.INTEGER;
    public static final PersistentDataType<int[], int[]> INTEGER_ARRAY = PersistentDataType.INTEGER_ARRAY;
    public static final PersistentDataType<Long, Long> LONG = PersistentDataType.LONG;
    public static final PersistentDataType<long[], long[]> LONG_ARRAY = PersistentDataType.LONG_ARRAY;
    public static final PersistentDataType<Short, Short> SHORT = PersistentDataType.SHORT;
    public static final PersistentDataType<String, String> STRING = PersistentDataType.STRING;
    public static final PersistentDataType<PersistentDataContainer, PersistentDataContainer> TAG_CONTAINER = PersistentDataType.TAG_CONTAINER;
    public static final PersistentDataType<PersistentDataContainer[], PersistentDataContainer[]> TAG_CONTAINER_ARRAY = PersistentDataType.TAG_CONTAINER_ARRAY;
    
    default <E extends Enum<E>> PersistentDataType<String, E> asEnum(@NotNull final Class<E> enumClazz) {
        return (PersistentDataType<String, E>)new GenericDataType((Class<Object>)String.class, (Class<Object>)enumClazz, s -> Enum.valueOf((Class<Enum>)enumClazz, s), (Function<Object, Object>)Enum::name);
    }
    
    default <T> ArrayDataType<T> asArray(@NotNull final T[] array, @NotNull final PersistentDataType<?, T> dataType) {
        return new ArrayDataType<T>(array, dataType);
    }
    
    default <C extends Collection<T>, T> CollectionDataType<C, T> asGenericCollection(@NotNull final Supplier<C> supplier, @NotNull final PersistentDataType<?, T> type) {
        return new CollectionDataType<C, T>(supplier, type);
    }
    
    default <T> CollectionDataType<List<T>, T> asList(@NotNull final PersistentDataType<?, T> type) {
        return (CollectionDataType<List<T>, T>)asGenericCollection(ArrayList::new, type);
    }
    
    default <T> CollectionDataType<ArrayList<T>, T> asArrayList(@NotNull final PersistentDataType<?, T> type) {
        return (CollectionDataType<ArrayList<T>, T>)asGenericCollection(ArrayList::new, type);
    }
    
    default <T> CollectionDataType<LinkedList<T>, T> asLinkedList(@NotNull final PersistentDataType<?, T> type) {
        return (CollectionDataType<LinkedList<T>, T>)asGenericCollection(LinkedList::new, type);
    }
    
    default <T> CollectionDataType<Set<T>, T> asSet(@NotNull final PersistentDataType<?, T> type) {
        return (CollectionDataType<Set<T>, T>)asGenericCollection(HashSet::new, type);
    }
    
    default <T> CollectionDataType<HashSet<T>, T> asHashSet(@NotNull final PersistentDataType<?, T> type) {
        return (CollectionDataType<HashSet<T>, T>)asGenericCollection(HashSet::new, type);
    }
    
    default <T> CollectionDataType<CopyOnWriteArrayList<T>, T> asCopyOnWriteArrayList(@NotNull final PersistentDataType<?, T> type) {
        return (CollectionDataType<CopyOnWriteArrayList<T>, T>)asGenericCollection(CopyOnWriteArrayList::new, type);
    }
    
    default <T> CollectionDataType<CopyOnWriteArraySet<T>, T> asCopyOnWriteArraySet(@NotNull final PersistentDataType<?, T> type) {
        return (CollectionDataType<CopyOnWriteArraySet<T>, T>)asGenericCollection(CopyOnWriteArraySet::new, type);
    }
    
    default <E extends Enum<E>> CollectionDataType<EnumSet<E>, E> asEnumSet(@NotNull final Class<E> enumClazz) {
        return asGenericCollection(() -> EnumSet.noneOf((Class<Enum>)enumClazz), (org.bukkit.persistence.PersistentDataType<?, E>)asEnum((Class<T>)enumClazz));
    }
    
    default <M extends Map<K, V>, K, V> MapDataType<M, K, V> asGenericMap(@NotNull final Supplier<M> supplier, @NotNull final PersistentDataType<?, K> keyType, @NotNull final PersistentDataType<?, V> valueType) {
        return new MapDataType<M, K, V>((Supplier<? extends M>)supplier, keyType, valueType);
    }
    
    default <K, V> MapDataType<Map<K, V>, K, V> asMap(@NotNull final PersistentDataType<?, K> keyType, @NotNull final PersistentDataType<?, V> valueType) {
        return (MapDataType<Map<K, V>, K, V>)asGenericMap(HashMap::new, keyType, valueType);
    }
    
    default <K, V> MapDataType<HashMap<K, V>, K, V> asHashMap(@NotNull final PersistentDataType<?, K> keyType, @NotNull final PersistentDataType<?, V> valueType) {
        return (MapDataType<HashMap<K, V>, K, V>)asGenericMap(HashMap::new, keyType, valueType);
    }
    
    default <K, V> MapDataType<ConcurrentHashMap<K, V>, K, V> asConcurrentHashMap(@NotNull final PersistentDataType<?, K> keyType, @NotNull final PersistentDataType<?, V> valueType) {
        return (MapDataType<ConcurrentHashMap<K, V>, K, V>)asGenericMap(ConcurrentHashMap::new, keyType, valueType);
    }
    
    default <K, V> MapDataType<IdentityHashMap<K, V>, K, V> asIdentityHashMap(@NotNull final PersistentDataType<?, K> keyType, @NotNull final PersistentDataType<?, V> valueType) {
        return (MapDataType<IdentityHashMap<K, V>, K, V>)asGenericMap(IdentityHashMap::new, keyType, valueType);
    }
    
    default <K, V> MapDataType<LinkedHashMap<K, V>, K, V> asLinkedHashMap(@NotNull final PersistentDataType<?, K> keyType, @NotNull final PersistentDataType<?, V> valueType) {
        return (MapDataType<LinkedHashMap<K, V>, K, V>)asGenericMap(LinkedHashMap::new, keyType, valueType);
    }
    
    default <K, V> MapDataType<TreeMap<K, V>, K, V> asTreeMap(@NotNull final PersistentDataType<?, K> keyType, @NotNull final PersistentDataType<?, V> valueType) {
        return (MapDataType<TreeMap<K, V>, K, V>)asGenericMap(TreeMap::new, keyType, valueType);
    }
    
    default <K, V> MapDataType<Hashtable<K, V>, K, V> asHashtable(@NotNull final PersistentDataType<?, K> keyType, @NotNull final PersistentDataType<?, V> valueType) {
        return (MapDataType<Hashtable<K, V>, K, V>)asGenericMap(Hashtable::new, keyType, valueType);
    }
    
    default <E extends Enum<E>, V> MapDataType<EnumMap<E, V>, E, V> asEnumMap(@NotNull final Class<E> enumClazz, @NotNull final PersistentDataType<?, V> valueType) {
        return asGenericMap(() -> new EnumMap(enumClazz), (org.bukkit.persistence.PersistentDataType<?, E>)asEnum((Class<K>)enumClazz), valueType);
    }
    
    public static class Utils
    {
        private static final Map<String, NamespacedKey> KEY_KEYS;
        private static final Map<String, NamespacedKey> VALUE_KEYS;
        
        private Utils() {
        }
        
        public static NamespacedKey getKeyKey(final int index) {
            return getKeyKey(String.valueOf(index));
        }
        
        public static NamespacedKey getKeyKey(final String name) {
            return Utils.KEY_KEYS.computeIfAbsent(name, __ -> NamespacedKey.fromString("k:" + name));
        }
        
        public static NamespacedKey getValueKey(final int index) {
            return getValueKey(String.valueOf(index));
        }
        
        public static NamespacedKey getValueKey(final String name) {
            return Utils.VALUE_KEYS.computeIfAbsent(name, __ -> NamespacedKey.fromString("v:" + name));
        }
        
        static {
            KEY_KEYS = new HashMap<String, NamespacedKey>();
            VALUE_KEYS = new HashMap<String, NamespacedKey>();
            IntStream.range(0, 100).forEach(number -> {
                getValueKey(number);
                getKeyKey(number);
            });
        }
    }
}
