// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.batik.anim.dom;

import org.w3c.dom.Node;
import org.apache.batik.dom.AbstractDocument;

public class SVGOMFlowRegionExcludeElement extends SVGStylableElement
{
    protected SVGOMFlowRegionExcludeElement() {
    }
    
    public SVGOMFlowRegionExcludeElement(final String prefix, final AbstractDocument owner) {
        super(prefix, owner);
    }
    
    @Override
    public String getLocalName() {
        return "flowRegionExclude";
    }
    
    @Override
    protected Node newNode() {
        return new SVGOMFlowRegionExcludeElement();
    }
}
