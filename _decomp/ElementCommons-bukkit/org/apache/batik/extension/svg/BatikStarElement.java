// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.batik.extension.svg;

import org.w3c.dom.Node;
import org.apache.batik.dom.AbstractDocument;
import org.apache.batik.extension.GraphicsExtensionElement;

public class BatikStarElement extends GraphicsExtensionElement implements BatikExtConstants
{
    protected BatikStarElement() {
    }
    
    public BatikStarElement(final String prefix, final AbstractDocument owner) {
        super(prefix, owner);
    }
    
    @Override
    public String getLocalName() {
        return "star";
    }
    
    @Override
    public String getNamespaceURI() {
        return "http://xml.apache.org/batik/ext";
    }
    
    @Override
    protected Node newNode() {
        return new BatikStarElement();
    }
}
