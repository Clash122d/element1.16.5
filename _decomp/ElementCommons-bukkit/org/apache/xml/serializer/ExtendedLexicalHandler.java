// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.serializer;

import org.xml.sax.SAXException;
import org.xml.sax.ext.LexicalHandler;

public interface ExtendedLexicalHandler extends LexicalHandler
{
    void comment(final String p0) throws SAXException;
}
