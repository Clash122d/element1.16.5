// 
// Decompiled by Procyon v0.6.0
// 

package io.github.repooper.packetevents.utils.google;

import com.google.common.base.Optional;

public class GoogleOptionalUtils
{
    public static Object Vulcan_x(final Object[] array) {
        return ((Optional)array[0]).get();
    }
    
    public static Object Vulcan_P(final Object[] array) {
        return Optional.absent();
    }
    
    public static Object Vulcan_M(final Object[] array) {
        return Optional.of((Object)array[0]);
    }
}
