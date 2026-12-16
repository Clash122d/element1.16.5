// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.core.api;

import org.xml.sax.SAXParseException;
import org.xml.sax.ErrorHandler;

public interface ErrorListener extends ErrorHandler
{
    void error(final SAXParseException p0);
    
    void fatalError(final SAXParseException p0);
    
    void warning(final SAXParseException p0);
    
    void info(final SAXParseException p0);
}
