// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.internal;

import java.util.Arrays;

public class EmbeddableHelper
{
    public static int[] determineMappingIndex(final String[] sortedNames, final String[] names) {
        final int[] index = new int[sortedNames.length];
        int i = 0;
        for (final String name : names) {
            final int mappingIndex = Arrays.binarySearch(sortedNames, name);
            if (mappingIndex != -1) {
                index[i++] = mappingIndex;
            }
        }
        return index;
    }
    
    public static boolean resolveIndex(final String[] sortedComponentNames, final String[] componentNames, final int[] index) {
        boolean hasGaps = false;
        for (int i = 0; i < componentNames.length; ++i) {
            final int newIndex = Arrays.binarySearch(sortedComponentNames, componentNames[i]);
            index[i] = newIndex;
            hasGaps = (hasGaps || newIndex < 0);
        }
        return hasGaps;
    }
}
