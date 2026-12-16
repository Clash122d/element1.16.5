// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.google.common.base;

import java.nio.Buffer;
import ru.elementcraft.commons.__libraries__.com.google.common.annotations.GwtIncompatible;
import ru.elementcraft.commons.__libraries__.com.google.common.annotations.J2ktIncompatible;

@ElementTypesAreNonnullByDefault
@J2ktIncompatible
@GwtIncompatible
final class Java8Compatibility
{
    static void clear(final Buffer b) {
        b.clear();
    }
    
    static void flip(final Buffer b) {
        b.flip();
    }
    
    static void limit(final Buffer b, final int limit) {
        b.limit(limit);
    }
    
    static void position(final Buffer b, final int position) {
        b.position(position);
    }
    
    private Java8Compatibility() {
    }
}
