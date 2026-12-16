// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.net.bytebuddy.utility;

import java.lang.reflect.Field;
import java.util.Comparator;

public enum FieldComparator implements Comparator<Field>
{
    INSTANCE;
    
    public int compare(final Field left, final Field right) {
        if (left == right) {
            return 0;
        }
        final int comparison = left.getName().compareTo(right.getName());
        if (comparison == 0) {
            return left.getType().getName().compareTo(right.getType().getName());
        }
        return comparison;
    }
}
