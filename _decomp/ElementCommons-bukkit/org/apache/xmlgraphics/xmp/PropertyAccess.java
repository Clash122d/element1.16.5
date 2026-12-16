// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlgraphics.xmp;

import java.util.Iterator;
import org.apache.xmlgraphics.util.QName;

public interface PropertyAccess
{
    void setProperty(final XMPProperty p0);
    
    XMPProperty getProperty(final String p0, final String p1);
    
    XMPProperty getProperty(final QName p0);
    
    XMPProperty removeProperty(final QName p0);
    
    XMPProperty getValueProperty();
    
    int getPropertyCount();
    
    Iterator iterator();
}
