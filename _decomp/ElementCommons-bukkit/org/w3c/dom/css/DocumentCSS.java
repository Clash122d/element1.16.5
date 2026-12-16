// 
// Decompiled by Procyon v0.6.0
// 

package org.w3c.dom.css;

import org.w3c.dom.Element;
import org.w3c.dom.stylesheets.DocumentStyle;

public interface DocumentCSS extends DocumentStyle
{
    CSSStyleDeclaration getOverrideStyle(final Element p0, final String p1);
}
