// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlgraphics.xmp.merge;

import org.apache.xmlgraphics.xmp.Metadata;
import org.apache.xmlgraphics.xmp.XMPProperty;

public interface PropertyMerger
{
    void merge(final XMPProperty p0, final Metadata p1);
}
