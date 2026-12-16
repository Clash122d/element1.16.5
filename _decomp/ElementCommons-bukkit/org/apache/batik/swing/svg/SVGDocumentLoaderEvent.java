// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.batik.swing.svg;

import org.w3c.dom.svg.SVGDocument;
import java.util.EventObject;

public class SVGDocumentLoaderEvent extends EventObject
{
    protected SVGDocument svgDocument;
    
    public SVGDocumentLoaderEvent(final Object source, final SVGDocument doc) {
        super(source);
        this.svgDocument = doc;
    }
    
    public SVGDocument getSVGDocument() {
        return this.svgDocument;
    }
}
