// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.value;

import ru.elementcraft.commons.__libraries__.h2.util.StringUtils;
import java.util.HashMap;

public class CaseInsensitiveMap<V> extends HashMap<String, V>
{
    private static final long serialVersionUID = 1L;
    
    public CaseInsensitiveMap() {
    }
    
    public CaseInsensitiveMap(final int initialCapacity) {
        super(initialCapacity);
    }
    
    @Override
    public V get(final Object o) {
        return super.get(StringUtils.toUpperEnglish((String)o));
    }
    
    @Override
    public V put(final String s, final V value) {
        return super.put(StringUtils.toUpperEnglish(s), value);
    }
    
    @Override
    public V putIfAbsent(final String s, final V value) {
        return super.putIfAbsent(StringUtils.toUpperEnglish(s), value);
    }
    
    @Override
    public boolean containsKey(final Object o) {
        return super.containsKey(StringUtils.toUpperEnglish((String)o));
    }
    
    @Override
    public V remove(final Object o) {
        return super.remove(StringUtils.toUpperEnglish((String)o));
    }
}
