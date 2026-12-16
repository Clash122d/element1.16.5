// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.text3.util;

import java.util.Map;

@Deprecated
public interface ToStringer
{
    @Deprecated
    default String toString(final Object object, final Map<String, Object> builder) {
        return ShadyPines.toString(object, builder);
    }
}
