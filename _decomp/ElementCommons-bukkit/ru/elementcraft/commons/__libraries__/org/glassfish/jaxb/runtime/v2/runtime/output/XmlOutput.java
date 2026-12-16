// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.runtime.v2.runtime.output;

import ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.runtime.v2.runtime.Name;
import javax.xml.stream.XMLStreamException;
import org.xml.sax.SAXException;
import java.io.IOException;
import ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.runtime.v2.runtime.XMLSerializer;

public interface XmlOutput
{
    void startDocument(final XMLSerializer p0, final boolean p1, final int[] p2, final NamespaceContextImpl p3) throws IOException, SAXException, XMLStreamException;
    
    void endDocument(final boolean p0) throws IOException, SAXException, XMLStreamException;
    
    void beginStartTag(final Name p0) throws IOException, XMLStreamException;
    
    void beginStartTag(final int p0, final String p1) throws IOException, XMLStreamException;
    
    void attribute(final Name p0, final String p1) throws IOException, XMLStreamException;
    
    void attribute(final int p0, final String p1, final String p2) throws IOException, XMLStreamException;
    
    void endStartTag() throws IOException, SAXException;
    
    void endTag(final Name p0) throws IOException, SAXException, XMLStreamException;
    
    void endTag(final int p0, final String p1) throws IOException, SAXException, XMLStreamException;
    
    void text(final String p0, final boolean p1) throws IOException, SAXException, XMLStreamException;
    
    void text(final Pcdata p0, final boolean p1) throws IOException, SAXException, XMLStreamException;
}
