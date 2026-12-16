// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.jeff_media.morepersistentdatatypes.datatypes.collections;

import java.lang.reflect.Array;
import ru.elementcraft.commons.__libraries__.com.jeff_media.morepersistentdatatypes.DataType;
import org.bukkit.persistence.PersistentDataAdapterContext;
import org.jetbrains.annotations.NotNull;
import org.bukkit.NamespacedKey;
import org.bukkit.persistence.PersistentDataContainer;
import org.bukkit.persistence.PersistentDataType;

public class ArrayDataType<T> implements PersistentDataType<PersistentDataContainer, T[]>
{
    private static final String E_NOT_AN_ARRAY = "Not an array.";
    private static final NamespacedKey KEY_SIZE;
    private final Class<T[]> arrayClazz;
    private final Class<T> componentClazz;
    private final PersistentDataType<?, T> dataType;
    
    public ArrayDataType(@NotNull final T[] array, @NotNull final PersistentDataType<?, T> dataType) {
        this.arrayClazz = (Class<T[]>)array.getClass();
        this.componentClazz = (Class<T>)array.getClass().getComponentType();
        this.dataType = dataType;
    }
    
    @NotNull
    public Class<PersistentDataContainer> getPrimitiveType() {
        return PersistentDataContainer.class;
    }
    
    @NotNull
    public Class<T[]> getComplexType() {
        return this.arrayClazz;
    }
    
    @NotNull
    public PersistentDataContainer toPrimitive(final T[] array, @NotNull final PersistentDataAdapterContext context) {
        final PersistentDataContainer pdc = context.newPersistentDataContainer();
        pdc.set(ArrayDataType.KEY_SIZE, (PersistentDataType)DataType.INTEGER, (Object)array.length);
        for (int i = 0; i < array.length; ++i) {
            final T data = array[i];
            if (data != null) {
                pdc.set(DataType.Utils.getValueKey(i), (PersistentDataType)this.dataType, (Object)data);
            }
        }
        return pdc;
    }
    
    @NotNull
    public T[] fromPrimitive(@NotNull final PersistentDataContainer pdc, @NotNull final PersistentDataAdapterContext persistentDataAdapterContext) {
        final Integer size = (Integer)pdc.get(ArrayDataType.KEY_SIZE, (PersistentDataType)DataType.INTEGER);
        if (size == null) {
            throw new IllegalArgumentException("Not an array.");
        }
        final T[] array = (T[])Array.newInstance(this.componentClazz, (int)size);
        for (int i = 0; i < size; ++i) {
            array[i] = (T)pdc.get(DataType.Utils.getValueKey(i), (PersistentDataType)this.dataType);
        }
        return array;
    }
    
    static {
        KEY_SIZE = DataType.Utils.getValueKey("s");
    }
}
