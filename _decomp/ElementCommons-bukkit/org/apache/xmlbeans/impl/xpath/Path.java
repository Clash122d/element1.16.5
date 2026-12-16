// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlbeans.impl.xpath;

import org.apache.xmlbeans.XmlOptions;
import org.apache.xmlbeans.impl.store.Cur;

public interface Path
{
    XPathEngine execute(final Cur p0, final XmlOptions p1);
}
