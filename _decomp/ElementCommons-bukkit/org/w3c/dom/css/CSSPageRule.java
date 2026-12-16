// 
// Decompiled by Procyon v0.6.0
// 

package org.w3c.dom.css;

import org.w3c.dom.DOMException;

public interface CSSPageRule extends CSSRule
{
    String getSelectorText();
    
    void setSelectorText(final String p0) throws DOMException;
    
    CSSStyleDeclaration getStyle();
}
