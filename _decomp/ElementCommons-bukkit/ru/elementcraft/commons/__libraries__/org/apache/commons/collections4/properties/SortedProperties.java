// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.commons.collections4.properties;

import java.util.List;
import java.util.Set;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.apache.commons.collections4.iterators.IteratorEnumeration;
import java.util.Collections;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.Properties;

public class SortedProperties extends Properties
{
    private static final long serialVersionUID = 1L;
    
    @Override
    public synchronized Enumeration<Object> keys() {
        final Set<Object> keySet = this.keySet();
        final List<String> keys = new ArrayList<String>(keySet.size());
        for (final Object key : keySet) {
            keys.add(key.toString());
        }
        Collections.sort(keys);
        return new IteratorEnumeration<Object>(keys.iterator());
    }
}
