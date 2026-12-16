// 
// Decompiled by Procyon v0.6.0
// 

package org.khelekore.prtree;

import java.util.List;

interface NodeGetter<N>
{
    N getNextNode(final int p0);
    
    boolean hasMoreNodes();
    
    boolean hasMoreData();
    
    List<? extends NodeGetter<N>> split(final int p0, final int p1);
}
