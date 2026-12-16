// 
// Decompiled by Procyon v0.6.0
// 

package dev.lone.LoneLibs.data;

import java.util.Set;
import java.util.Map;
import java.util.Collections;
import java.util.WeakHashMap;
import java.util.Collection;
import java.util.ArrayList;

public class WeakList<T> extends ArrayList<T>
{
    public WeakList(final Collection<? extends T> c) {
        super(c);
    }
    
    public static <K> WeakList<K> create(final Class<K> clazz) {
        return new WeakList<K>((Collection<? extends K>)Collections.newSetFromMap(new WeakHashMap<Object, Boolean>()));
    }
    
    public static <K> WeakList<K> createSync(final Class<K> clazz) {
        return new WeakList<K>((Collection<? extends K>)Collections.synchronizedSet((Set<Object>)Collections.newSetFromMap((Map<T, Boolean>)new WeakHashMap<Object, Boolean>())));
    }
}
