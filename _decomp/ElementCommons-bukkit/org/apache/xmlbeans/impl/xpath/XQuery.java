// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlbeans.impl.xpath;

import org.apache.xmlbeans.XmlCursor;
import org.apache.xmlbeans.XmlObject;
import org.apache.xmlbeans.XmlOptions;
import org.apache.xmlbeans.impl.store.Cur;

public interface XQuery
{
    XmlObject[] objectExecute(final Cur p0, final XmlOptions p1);
    
    XmlCursor cursorExecute(final Cur p0, final XmlOptions p1);
}
