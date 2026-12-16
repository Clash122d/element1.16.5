// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.compare;

import java.io.Serializable;
import java.util.Comparator;

public class ComparableComparator<T extends Comparable> implements Comparator<T>, Serializable
{
    public static final Comparator INSTANCE;
    
    public static <T extends Comparable> Comparator<T> instance() {
        return ComparableComparator.INSTANCE;
    }
    
    @Override
    public int compare(final Comparable one, final Comparable another) {
        return one.compareTo(another);
    }
    
    static {
        INSTANCE = new ComparableComparator();
    }
}
