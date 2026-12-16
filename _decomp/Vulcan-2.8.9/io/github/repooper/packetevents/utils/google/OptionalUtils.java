// 
// Decompiled by Procyon v0.6.0
// 

package io.github.repooper.packetevents.utils.google;

import java.util.Optional;

public class OptionalUtils
{
    private static String[] Vulcan_p;
    
    public static Optional Vulcan_D(final Object[] array) {
        return Optional.of(GoogleOptionalUtils.Vulcan_x(new Object[] { array[0] }));
    }
    
    public static void Vulcan_T(final String[] vulcan_p) {
        OptionalUtils.Vulcan_p = vulcan_p;
    }
    
    public static String[] Vulcan_n() {
        return OptionalUtils.Vulcan_p;
    }
    
    static {
        if (Vulcan_n() != null) {
            Vulcan_T(new String[5]);
        }
    }
}
