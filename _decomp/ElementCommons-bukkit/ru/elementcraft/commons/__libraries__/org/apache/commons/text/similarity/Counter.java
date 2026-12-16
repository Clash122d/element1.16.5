// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.commons.text.similarity;

import java.util.stream.Stream;
import java.util.HashMap;
import java.util.Map;

final class Counter
{
    public static Map<CharSequence, Integer> of(final CharSequence[] tokens) {
        final Map<CharSequence, Integer> map = new HashMap<CharSequence, Integer>();
        Stream.of(tokens).forEach(token -> map.compute(token, (k, v) -> (v != null) ? (v + 1) : 1));
        return map;
    }
    
    private Counter() {
    }
}
