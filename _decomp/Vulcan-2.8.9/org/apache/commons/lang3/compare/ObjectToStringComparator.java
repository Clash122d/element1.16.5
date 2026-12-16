// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.commons.lang3.compare;

import java.io.Serializable;
import java.util.Comparator;

public final class ObjectToStringComparator implements Comparator<Object>, Serializable
{
    public static final ObjectToStringComparator INSTANCE;
    private static final long serialVersionUID = 1L;
    
    @Override
    public int compare(final Object o, final Object o2) {
        if (o == null && o2 == null) {
            return 0;
        }
        if (o == null) {
            return 1;
        }
        if (o2 == null) {
            return -1;
        }
        final String string = o.toString();
        final String string2 = o2.toString();
        if (string == null && string2 == null) {
            return 0;
        }
        if (string == null) {
            return 1;
        }
        if (string2 == null) {
            return -1;
        }
        return string.compareTo(string2);
    }
    
    static {
        INSTANCE = new ObjectToStringComparator();
    }
}
