// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlgraphics.ps.dsc.events;

import java.util.Collection;

public class DSCCommentPageResources extends AbstractResourcesDSCComment
{
    public DSCCommentPageResources() {
    }
    
    public DSCCommentPageResources(final Collection resources) {
        super(resources);
    }
    
    @Override
    public String getName() {
        return "PageResources";
    }
}
