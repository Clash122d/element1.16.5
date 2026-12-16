// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.encryption;

import org.w3c.dom.Element;
import java.util.Iterator;

public interface Reference
{
    String getType();
    
    String getURI();
    
    void setURI(final String p0);
    
    Iterator<Element> getElementRetrievalInformation();
    
    void addElementRetrievalInformation(final Element p0);
    
    void removeElementRetrievalInformation(final Element p0);
}
