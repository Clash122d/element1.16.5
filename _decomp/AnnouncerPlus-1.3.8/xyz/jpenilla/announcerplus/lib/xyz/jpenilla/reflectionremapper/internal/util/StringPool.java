// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.xyz.jpenilla.reflectionremapper.internal.util;

import java.util.function.Function;
import java.util.HashMap;
import java.util.Map;

public final class StringPool
{
    private final Map<String, String> pool;
    
    public StringPool(final Map<String, String> backingMap) {
        this.pool = backingMap;
    }
    
    public StringPool() {
        this(new HashMap<String, String>());
    }
    
    public String string(final String string) {
        return this.pool.computeIfAbsent(string, Function.identity());
    }
}
