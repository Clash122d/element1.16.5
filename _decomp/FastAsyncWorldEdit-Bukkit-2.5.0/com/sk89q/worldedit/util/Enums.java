// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.util;

import javax.annotation.Nullable;
import com.google.common.base.Preconditions;

public final class Enums
{
    private Enums() {
    }
    
    @Nullable
    public static <T extends Enum<T>> T findByValue(final Class<T> enumType, final String... values) {
        Preconditions.checkNotNull((Object)enumType);
        Preconditions.checkNotNull((Object)values);
        final int length = values.length;
        int i = 0;
        while (i < length) {
            final String val = values[i];
            try {
                return Enum.valueOf(enumType, val);
            }
            catch (final IllegalArgumentException ex) {
                ++i;
                continue;
            }
            break;
        }
        return null;
    }
}
