// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlbeans.impl.xpath;

import org.apache.xmlbeans.impl.store.Cur;

public interface XPathEngine
{
    void release();
    
    boolean next(final Cur p0);
}
