// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.batik.swing.svg;

import org.w3c.dom.svg.SVGAElement;
import java.util.EventObject;

public class LinkActivationEvent extends EventObject
{
    protected String referencedURI;
    
    public LinkActivationEvent(final Object source, final SVGAElement link, final String uri) {
        super(source);
        this.referencedURI = uri;
    }
    
    public String getReferencedURI() {
        return this.referencedURI;
    }
}
