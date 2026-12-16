// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.batik.extension;

import org.apache.batik.dom.AbstractDocument;
import org.apache.batik.anim.dom.SVGOMElement;

public abstract class ExtensionElement extends SVGOMElement
{
    protected ExtensionElement() {
    }
    
    protected ExtensionElement(final String name, final AbstractDocument owner) {
        super(name, owner);
    }
    
    @Override
    public boolean isReadonly() {
        return false;
    }
    
    @Override
    public void setReadonly(final boolean v) {
    }
}
