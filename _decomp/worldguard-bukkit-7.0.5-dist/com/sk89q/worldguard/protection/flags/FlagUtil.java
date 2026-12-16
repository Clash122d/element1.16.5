// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.protection.flags;

import java.util.Iterator;
import java.util.logging.Level;
import com.google.common.collect.Maps;
import com.google.common.base.Preconditions;
import java.util.Map;
import java.util.logging.Logger;

public final class FlagUtil
{
    private static final Logger log;
    
    private FlagUtil() {
    }
    
    public static Map<String, Object> marshal(final Map<Flag<?>, Object> values) {
        Preconditions.checkNotNull((Object)values, (Object)"values");
        final Map<String, Object> rawValues = Maps.newHashMap();
        for (final Map.Entry<Flag<?>, Object> entry : values.entrySet()) {
            try {
                rawValues.put(entry.getKey().getName(), marshal(entry.getKey(), entry.getValue()));
            }
            catch (final Throwable e) {
                FlagUtil.log.log(Level.WARNING, "Failed to marshal flag value for " + entry.getKey() + "; value is " + entry.getValue(), e);
            }
        }
        return rawValues;
    }
    
    private static <T> Object marshal(final Flag<T> flag, final Object value) {
        return flag.marshal((T)value);
    }
    
    static {
        log = Logger.getLogger(FlagUtil.class.getCanonicalName());
    }
}
