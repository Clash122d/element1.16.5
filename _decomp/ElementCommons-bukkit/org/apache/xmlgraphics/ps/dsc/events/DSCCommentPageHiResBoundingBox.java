// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlgraphics.ps.dsc.events;

import java.awt.geom.Rectangle2D;

public class DSCCommentPageHiResBoundingBox extends DSCCommentHiResBoundingBox
{
    public DSCCommentPageHiResBoundingBox() {
    }
    
    public DSCCommentPageHiResBoundingBox(final Rectangle2D bbox) {
        super(bbox);
    }
    
    @Override
    public String getName() {
        return "PageHiResBoundingBox";
    }
}
