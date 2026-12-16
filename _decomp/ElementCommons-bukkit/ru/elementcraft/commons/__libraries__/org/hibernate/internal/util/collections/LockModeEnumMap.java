// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.collections;

import java.util.function.Function;
import ru.elementcraft.commons.__libraries__.org.hibernate.LockMode;

public final class LockModeEnumMap<V> extends LazyIndexedMap<LockMode, V>
{
    private static final int ENUM_DIMENSION;
    
    public LockModeEnumMap() {
        super(LockModeEnumMap.ENUM_DIMENSION);
    }
    
    public V computeIfAbsent(final LockMode key, final Function<LockMode, V> valueGenerator) {
        return super.computeIfAbsent(key.ordinal(), key, valueGenerator);
    }
    
    static {
        ENUM_DIMENSION = LockMode.values().length;
    }
}
