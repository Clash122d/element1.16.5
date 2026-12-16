// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util;

import java.util.HashMap;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Supplier;

public enum HashMapSupplier implements Supplier<Map<Object, Object>>
{
    INSTANCE;
    
    public static <K, V> Supplier<Map<K, V>> asSupplier() {
        return (Supplier<Map<K, V>>)HashMapSupplier.INSTANCE;
    }
    
    @Override
    public Map<Object, Object> get() {
        return new HashMap<Object, Object>();
    }
}
