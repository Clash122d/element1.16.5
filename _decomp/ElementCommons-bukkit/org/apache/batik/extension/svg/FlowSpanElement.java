// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.batik.extension.svg;

import org.w3c.dom.Node;
import org.apache.batik.dom.AbstractDocument;
import org.apache.batik.anim.dom.SVGOMTextPositioningElement;

public class FlowSpanElement extends SVGOMTextPositioningElement implements BatikExtConstants
{
    protected FlowSpanElement() {
    }
    
    public FlowSpanElement(final String prefix, final AbstractDocument owner) {
        super(prefix, owner);
    }
    
    @Override
    public String getLocalName() {
        return "flowSpan";
    }
    
    @Override
    public String getNamespaceURI() {
        return "http://xml.apache.org/batik/ext";
    }
    
    @Override
    protected Node newNode() {
        return new FlowSpanElement();
    }
}
