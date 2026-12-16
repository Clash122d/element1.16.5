// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.google.common.escape;

import ru.elementcraft.commons.__libraries__.com.google.common.annotations.VisibleForTesting;
import java.util.Iterator;
import java.util.Collection;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.com.google.common.base.Preconditions;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.com.google.common.annotations.GwtCompatible;

@ElementTypesAreNonnullByDefault
@GwtCompatible
public final class ArrayBasedEscaperMap
{
    private final char[][] replacementArray;
    private static final char[][] EMPTY_REPLACEMENT_ARRAY;
    
    public static ArrayBasedEscaperMap create(final Map<Character, String> replacements) {
        return new ArrayBasedEscaperMap(createReplacementArray(replacements));
    }
    
    private ArrayBasedEscaperMap(final char[][] replacementArray) {
        this.replacementArray = replacementArray;
    }
    
    char[][] getReplacementArray() {
        return this.replacementArray;
    }
    
    @VisibleForTesting
    static char[][] createReplacementArray(final Map<Character, String> map) {
        Preconditions.checkNotNull(map);
        if (map.isEmpty()) {
            return ArrayBasedEscaperMap.EMPTY_REPLACEMENT_ARRAY;
        }
        final char max = Collections.max((Collection<? extends Character>)map.keySet());
        final char[][] replacements = new char[max + '\u0001'][];
        for (final Character c : map.keySet()) {
            replacements[(char)c] = map.get(c).toCharArray();
        }
        return replacements;
    }
    
    static {
        EMPTY_REPLACEMENT_ARRAY = new char[0][0];
    }
}
