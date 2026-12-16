// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java;

import java.util.Comparator;

public class ComponentArrayComparator implements Comparator<Object[]>
{
    private final JavaType<Object>[] components;
    
    public ComponentArrayComparator(final JavaType<Object>[] components) {
        this.components = components;
    }
    
    @Override
    public int compare(final Object[] o1, final Object[] o2) {
        for (int i = 0; i < this.components.length; ++i) {
            final int cmp = this.components[i].getComparator().compare(o1[i], o2[i]);
            if (cmp != 0) {
                return cmp;
            }
        }
        return 0;
    }
}
