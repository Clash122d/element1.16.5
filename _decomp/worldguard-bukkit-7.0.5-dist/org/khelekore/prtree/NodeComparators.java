// 
// Decompiled by Procyon v0.6.0
// 

package org.khelekore.prtree;

import java.util.Comparator;

interface NodeComparators<T>
{
    Comparator<T> getMinComparator(final int p0);
    
    Comparator<T> getMaxComparator(final int p0);
}
