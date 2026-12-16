// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlgraphics.xmp.merge;

import org.apache.xmlgraphics.xmp.Metadata;
import org.apache.xmlgraphics.xmp.XMPProperty;

public class ReplacePropertyMerger implements PropertyMerger
{
    @Override
    public void merge(final XMPProperty sourceProp, final Metadata target) {
        target.setProperty(sourceProp);
    }
}
