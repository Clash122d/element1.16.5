// 
// Decompiled by Procyon v0.6.0
// 

package io.github.repooper.packetevents.utils;

import java.util.Optional;
import com.mojang.datafixers.util.Either;

public class MojangEitherUtil
{
    public static Either Vulcan_R(final Object[] array) {
        return Either.left((Object)array[0]);
    }
    
    public static Either Vulcan_c(final Object[] array) {
        return Either.right((Object)array[0]);
    }
    
    public static Optional Vulcan_H(final Object[] array) {
        return ((Either)array[0]).left();
    }
    
    public static Optional Vulcan_p(final Object[] array) {
        return ((Either)array[0]).right();
    }
}
