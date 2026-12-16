// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.reflections;

import java.util.Set;
import java.util.Map;
import java.util.HashMap;

public class Store extends HashMap<String, Map<String, Set<String>>>
{
    public Store() {
    }
    
    public Store(final Map<String, Map<String, Set<String>>> storeMap) {
        super(storeMap);
    }
}
