// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.jeff_media.morepersistentdatatypes.datatypes.collections;

import org.jetbrains.annotations.Contract;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.com.jeff_media.morepersistentdatatypes.DataType;
import org.bukkit.persistence.PersistentDataAdapterContext;
import org.jetbrains.annotations.NotNull;
import java.util.function.Supplier;
import org.bukkit.NamespacedKey;
import org.bukkit.persistence.PersistentDataContainer;
import org.bukkit.persistence.PersistentDataType;
import java.util.Map;

public class MapDataType<M extends Map<K, V>, K, V> implements PersistentDataType<PersistentDataContainer, M>
{
    private static final String E_KEY_MUST_NOT_BE_NULL = "Maps stored in a PersistentDataContainer must not contain any null keys.";
    private static final String E_NOT_A_MAP = "Not a map.";
    private static final NamespacedKey KEY_SIZE;
    private final Class<M> mapClazz;
    private final Supplier<? extends M> mapSupplier;
    private final PersistentDataType<?, K> keyDataType;
    private final PersistentDataType<?, V> valueDataType;
    
    public MapDataType(@NotNull final Supplier<? extends M> mapSupplier, @NotNull final PersistentDataType<?, K> keyDataType, @NotNull final PersistentDataType<?, V> valueDataType) {
        this.mapSupplier = mapSupplier;
        this.mapClazz = (Class<M>)((Map)mapSupplier.get()).getClass();
        this.keyDataType = keyDataType;
        this.valueDataType = valueDataType;
    }
    
    public static Builder<Map<Object, Object>, Object, Object> builder() {
        return new Builder<Map<Object, Object>, Object, Object>();
    }
    
    @NotNull
    public Class<PersistentDataContainer> getPrimitiveType() {
        return PersistentDataContainer.class;
    }
    
    @NotNull
    public Class<M> getComplexType() {
        return this.mapClazz;
    }
    
    @NotNull
    public PersistentDataContainer toPrimitive(@NotNull final M map, @NotNull final PersistentDataAdapterContext context) {
        final PersistentDataContainer pdc = context.newPersistentDataContainer();
        int index = 0;
        final int size = map.size();
        pdc.set(MapDataType.KEY_SIZE, (PersistentDataType)DataType.INTEGER, (Object)size);
        for (final K key : ((Map<K, V>)map).keySet()) {
            if (key == null) {
                throw new IllegalArgumentException("Maps stored in a PersistentDataContainer must not contain any null keys.");
            }
            final V value = ((Map<K, V>)map).get(key);
            if (value != null) {
                pdc.set(DataType.Utils.getValueKey(index), (PersistentDataType)this.valueDataType, (Object)value);
            }
            pdc.set(DataType.Utils.getKeyKey(index++), (PersistentDataType)this.keyDataType, (Object)key);
        }
        return pdc;
    }
    
    @NotNull
    public M fromPrimitive(@NotNull final PersistentDataContainer pdc, @NotNull final PersistentDataAdapterContext context) {
        final M map = (M)this.mapSupplier.get();
        final Integer size = (Integer)pdc.get(MapDataType.KEY_SIZE, (PersistentDataType)DataType.INTEGER);
        if (size == null) {
            throw new IllegalArgumentException("Not a map.");
        }
        for (int i = 0; i < size; ++i) {
            final K key = (K)pdc.get(DataType.Utils.getKeyKey(i), (PersistentDataType)this.keyDataType);
            map.put(key, (V)pdc.get(DataType.Utils.getValueKey(i), (PersistentDataType)this.valueDataType));
        }
        return map;
    }
    
    static {
        KEY_SIZE = DataType.Utils.getKeyKey("s");
    }
    
    public static class Builder<M extends Map<K, V>, K, V>
    {
        private PersistentDataType<?, K> keyDataType;
        private PersistentDataType<?, V> valueDataType;
        
        @Contract("_ -> this")
        public <K1 extends K> Builder<?, K1, V> keyDataType(@NotNull final PersistentDataType<?, K1> keyDataType) {
            this.keyDataType = (PersistentDataType<?, K>)keyDataType;
            return (Builder<?, K1, V>)this;
        }
        
        @Contract("_ -> this")
        public <V1 extends V> Builder<?, K, V1> valueDataType(@NotNull final PersistentDataType<?, V1> valueDataType) {
            this.valueDataType = (PersistentDataType<?, V>)valueDataType;
            return (Builder<?, K, V1>)this;
        }
        
        @Contract("_ -> new")
        public <M1 extends M> MapDataType<M1, K, V> build(@NotNull final Supplier<? extends M1> mapSupplier) {
            if (this.keyDataType == null) {
                throw new IllegalStateException("keyDataType must not be null");
            }
            if (this.valueDataType == null) {
                throw new IllegalStateException("valueDataType must not be null");
            }
            return new MapDataType<M1, K, V>(mapSupplier, this.keyDataType, this.valueDataType);
        }
    }
}
