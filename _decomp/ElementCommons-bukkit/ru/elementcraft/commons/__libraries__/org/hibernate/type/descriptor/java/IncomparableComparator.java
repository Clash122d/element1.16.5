// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java;

import java.util.Comparator;

public class IncomparableComparator implements Comparator
{
    public static final IncomparableComparator INSTANCE;
    
    @Override
    public int compare(final Object o1, final Object o2) {
        return 0;
    }
    
    static {
        INSTANCE = new IncomparableComparator();
    }
}
