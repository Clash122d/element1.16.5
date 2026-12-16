// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlgraphics.ps.dsc.events;

import org.apache.xmlgraphics.ps.PSResource;

public class DSCCommentIncludeResource extends AbstractResourceDSCComment
{
    public DSCCommentIncludeResource() {
    }
    
    public DSCCommentIncludeResource(final PSResource resource) {
        super(resource);
    }
    
    @Override
    public String getName() {
        return "IncludeResource";
    }
}
