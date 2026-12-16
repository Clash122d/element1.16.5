// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.jeff_media.morepersistentdatatypes.datatypes.collections;

import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.com.jeff_media.morepersistentdatatypes.DataType;
import org.bukkit.persistence.PersistentDataAdapterContext;
import org.jetbrains.annotations.NotNull;
import java.util.function.Supplier;
import org.bukkit.NamespacedKey;
import org.bukkit.persistence.PersistentDataContainer;
import org.bukkit.persistence.PersistentDataType;
import java.util.Collection;

public class CollectionDataType<C extends Collection<T>, T> implements PersistentDataType<PersistentDataContainer, C>
{
    private static final String E_NOT_A_COLLECTION = "Not a collection.";
    private static final NamespacedKey KEY_SIZE;
    private final Supplier<? extends C> collectionSupplier;
    private final Class<C> collectionClazz;
    private final PersistentDataType<?, T> dataType;
    
    public CollectionDataType(@NotNull final Supplier<C> supplier, @NotNull final PersistentDataType<?, T> dataType) {
        this.collectionClazz = (Class<C>)supplier.get().getClass();
        this.collectionSupplier = (Supplier<? extends C>)supplier;
        this.dataType = dataType;
    }
    
    @NotNull
    public Class<PersistentDataContainer> getPrimitiveType() {
        return PersistentDataContainer.class;
    }
    
    @NotNull
    public Class<C> getComplexType() {
        return this.collectionClazz;
    }
    
    @NotNull
    public PersistentDataContainer toPrimitive(@NotNull final C collection, @NotNull final PersistentDataAdapterContext context) {
        final PersistentDataContainer pdc = context.newPersistentDataContainer();
        pdc.set(CollectionDataType.KEY_SIZE, (PersistentDataType)DataType.INTEGER, (Object)collection.size());
        int index = 0;
        for (final T data : collection) {
            if (data != null) {
                pdc.set(DataType.Utils.getValueKey(index), (PersistentDataType)this.dataType, (Object)data);
            }
            ++index;
        }
        return pdc;
    }
    
    @NotNull
    public C fromPrimitive(@NotNull final PersistentDataContainer pdc, @NotNull final PersistentDataAdapterContext context) {
        final C collection = (C)this.collectionSupplier.get();
        final Integer size = (Integer)pdc.get(CollectionDataType.KEY_SIZE, (PersistentDataType)DataType.INTEGER);
        if (size == null) {
            throw new IllegalArgumentException("Not a collection.");
        }
        for (int i = 0; i < size; ++i) {
            collection.add((T)pdc.get(DataType.Utils.getValueKey(i), (PersistentDataType)this.dataType));
        }
        return collection;
    }
    
    static {
        KEY_SIZE = DataType.Utils.getValueKey("s");
    }
}
