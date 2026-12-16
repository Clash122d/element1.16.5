// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlgraphics.util;

import org.xml.sax.SAXException;
import org.xml.sax.ContentHandler;

public interface XMLizable
{
    void toSAX(final ContentHandler p0) throws SAXException;
}
