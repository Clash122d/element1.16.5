// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.commons.lang3.stream;

import java.util.stream.IntStream;

public class IntStreams
{
    public static IntStream range(final int endExclusive) {
        return IntStream.range(0, endExclusive);
    }
    
    public static IntStream rangeClosed(final int endInclusive) {
        return IntStream.rangeClosed(0, endInclusive);
    }
    
    @Deprecated
    public IntStreams() {
    }
}
