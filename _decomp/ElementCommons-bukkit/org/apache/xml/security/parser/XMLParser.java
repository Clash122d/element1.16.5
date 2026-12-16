// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.parser;

import org.w3c.dom.Document;
import java.io.InputStream;

public interface XMLParser
{
    Document parse(final InputStream p0, final boolean p1) throws XMLParserException;
}
