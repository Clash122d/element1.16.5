// 
// Decompiled by Procyon v0.6.0
// 

package org.khelekore.prtree;

import java.util.Comparator;

class MinDistComparator<T, S extends Node<T>> implements Comparator<S>
{
    public final MBRConverter<T> converter;
    public final PointND p;
    
    public MinDistComparator(final MBRConverter<T> converter, final PointND p) {
        this.converter = converter;
        this.p = p;
    }
    
    @Override
    public int compare(final S t1, final S t2) {
        final MBR mbr1 = t1.getMBR(this.converter);
        final MBR mbr2 = t2.getMBR(this.converter);
        return Double.compare(MinDist.get(mbr1, this.p), MinDist.get(mbr2, this.p));
    }
}
