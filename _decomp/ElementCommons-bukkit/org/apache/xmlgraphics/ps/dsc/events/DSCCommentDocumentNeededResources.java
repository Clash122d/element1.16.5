// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlgraphics.ps.dsc.events;

import java.util.Collection;

public class DSCCommentDocumentNeededResources extends AbstractResourcesDSCComment
{
    public DSCCommentDocumentNeededResources() {
    }
    
    public DSCCommentDocumentNeededResources(final Collection resources) {
        super(resources);
    }
    
    @Override
    public String getName() {
        return "DocumentNeededResources";
    }
}
