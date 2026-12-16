// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.util.formatting.text.util;

import java.util.Map;

@Deprecated
public interface ToStringer
{
    @Deprecated
    default String toString(final Object object, final Map<String, Object> builder) {
        return ShadyPines.toString(object, builder);
    }
}
