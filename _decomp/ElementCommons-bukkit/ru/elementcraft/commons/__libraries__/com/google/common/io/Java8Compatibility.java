// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.google.common.io;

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
    
    static void mark(final Buffer b) {
        b.mark();
    }
    
    static void position(final Buffer b, final int position) {
        b.position(position);
    }
    
    static void reset(final Buffer b) {
        b.reset();
    }
    
    private Java8Compatibility() {
    }
}
