// 
// Decompiled by Procyon v0.6.0
// 

package io.github.repooper.packetevents.utils.reflection;

import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Function;
import java.util.Map;

public class ClassUtil
{
    private static final Map CLASS_SIMPLE_NAME_CACHE;
    
    public static String Vulcan_W(final Object[] array) {
        final Class key = (Class)array[0];
        return (String)ClassUtil.CLASS_SIMPLE_NAME_CACHE.computeIfAbsent(key, ClassUtil::lambda$getClassSimpleName$0);
    }
    
    private static String lambda$getClassSimpleName$0(final Class clazz, final Class clazz2) {
        return clazz.getSimpleName();
    }
    
    static {
        CLASS_SIMPLE_NAME_CACHE = new ConcurrentHashMap();
    }
}
