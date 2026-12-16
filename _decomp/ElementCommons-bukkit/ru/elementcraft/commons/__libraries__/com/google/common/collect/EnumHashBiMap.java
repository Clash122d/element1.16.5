// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.google.common.collect;

import java.util.function.BiFunction;
import java.util.Set;
import java.io.ObjectInputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import ru.elementcraft.commons.__libraries__.com.google.errorprone.annotations.CanIgnoreReturnValue;
import ru.elementcraft.commons.__libraries__.javax.annotation.CheckForNull;
import ru.elementcraft.commons.__libraries__.com.google.common.base.Preconditions;
import java.util.HashMap;
import java.util.EnumMap;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.com.google.common.annotations.GwtIncompatible;
import ru.elementcraft.commons.__libraries__.com.google.common.annotations.J2ktIncompatible;
import ru.elementcraft.commons.__libraries__.com.google.common.annotations.GwtCompatible;

@ElementTypesAreNonnullByDefault
@GwtCompatible(emulated = true)
@J2ktIncompatible
public final class EnumHashBiMap<K extends Enum<K>, V> extends AbstractBiMap<K, V>
{
    transient Class<K> keyTypeOrObjectUnderJ2cl;
    @GwtIncompatible
    private static final long serialVersionUID = 0L;
    
    public static <K extends Enum<K>, V> EnumHashBiMap<K, V> create(final Class<K> keyType) {
        return new EnumHashBiMap<K, V>(keyType);
    }
    
    public static <K extends Enum<K>, V> EnumHashBiMap<K, V> create(final Map<K, ? extends V> map) {
        final EnumHashBiMap<K, V> bimap = create((Class<K>)EnumBiMap.inferKeyTypeOrObjectUnderJ2cl((Map<K, ?>)map));
        bimap.putAll();
        return bimap;
    }
    
    private EnumHashBiMap(final Class<K> keyType) {
        super(new EnumMap(keyType), new HashMap());
        this.keyTypeOrObjectUnderJ2cl = keyType;
    }
    
    @Override
    K checkKey(final K key) {
        return Preconditions.checkNotNull(key);
    }
    
    @CheckForNull
    @CanIgnoreReturnValue
    @Override
    public V put(final K key, @ParametricNullness final V value) {
        return super.put(key, value);
    }
    
    @CheckForNull
    @CanIgnoreReturnValue
    @Override
    public V forcePut(final K key, @ParametricNullness final V value) {
        return super.forcePut(key, value);
    }
    
    @GwtIncompatible
    public Class<K> keyType() {
        return this.keyTypeOrObjectUnderJ2cl;
    }
    
    @GwtIncompatible
    private void writeObject(final ObjectOutputStream stream) throws IOException {
        stream.defaultWriteObject();
        stream.writeObject(this.keyTypeOrObjectUnderJ2cl);
        Serialization.writeMap((Map<Object, Object>)this, stream);
    }
    
    @GwtIncompatible
    private void readObject(final ObjectInputStream stream) throws IOException, ClassNotFoundException {
        stream.defaultReadObject();
        this.keyTypeOrObjectUnderJ2cl = (Class)stream.readObject();
        this.setDelegates(new EnumMap<K, V>(this.keyTypeOrObjectUnderJ2cl), new HashMap<V, K>());
        Serialization.populateMap((Map<Object, Object>)this, stream);
    }
}
