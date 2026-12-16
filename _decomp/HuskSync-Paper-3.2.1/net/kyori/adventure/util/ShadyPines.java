// 
// Decompiled by Procyon v0.6.0
// 

package net.kyori.adventure.util;

import net.william278.husksync.libraries.annotations.NotNull;
import net.william278.husksync.libraries.annotations.ApiStatus;
import java.util.Set;

public final class ShadyPines
{
    private ShadyPines() {
    }
    
    @Deprecated
    @SafeVarargs
    @ApiStatus.ScheduledForRemoval(inVersion = "5.0.0")
    @NotNull
    public static <E extends Enum<E>> Set<E> enumSet(final Class<E> type, final E... constants) {
        return MonkeyBars.enumSet(type, constants);
    }
    
    public static boolean equals(final double a, final double b) {
        return Double.doubleToLongBits(a) == Double.doubleToLongBits(b);
    }
    
    public static boolean equals(final float a, final float b) {
        return Float.floatToIntBits(a) == Float.floatToIntBits(b);
    }
}
