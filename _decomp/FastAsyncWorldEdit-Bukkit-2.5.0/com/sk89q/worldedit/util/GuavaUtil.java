// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.util;

import com.google.common.base.Preconditions;
import javax.annotation.Nullable;

public final class GuavaUtil
{
    private GuavaUtil() {
    }
    
    public static <T> T firstNonNull(@Nullable final T first, @Nullable final T second) {
        return (T)((first != null) ? first : Preconditions.checkNotNull((Object)second));
    }
}
