// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.connection;

import java.util.Map;
import java.util.Collections;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.Set;

public class AdderEntry
{
    private final Set<String> ids;
    private final AtomicInteger usage;
    
    public AdderEntry() {
        this.ids = Collections.newSetFromMap(new ConcurrentHashMap<String, Boolean>());
        this.usage = new AtomicInteger();
    }
    
    public Set<String> getIds() {
        return this.ids;
    }
    
    public AtomicInteger getUsage() {
        return this.usage;
    }
}
