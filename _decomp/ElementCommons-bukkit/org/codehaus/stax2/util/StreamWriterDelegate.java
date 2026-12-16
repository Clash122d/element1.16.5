// 
// Decompiled by Procyon v0.6.0
// 

package org.codehaus.stax2.util;

import javax.xml.namespace.NamespaceContext;
import javax.xml.stream.XMLStreamException;
import javax.xml.stream.XMLStreamWriter;

public class StreamWriterDelegate implements XMLStreamWriter
{
    protected XMLStreamWriter mDelegate;
    
    public StreamWriterDelegate(final XMLStreamWriter parentWriter) {
        this.mDelegate = parentWriter;
    }
    
    public void setParent(final XMLStreamWriter parentWriter) {
        this.mDelegate = parentWriter;
    }
    
    public XMLStreamWriter getParent() {
        return this.mDelegate;
    }
    
    @Override
    public void close() throws XMLStreamException {
        this.mDelegate.close();
    }
    
    @Override
    public void flush() throws XMLStreamException {
        this.mDelegate.flush();
    }
    
    @Override
    public NamespaceContext getNamespaceContext() {
        return this.mDelegate.getNamespaceContext();
    }
    
    @Override
    public String getPrefix(final String ns) throws XMLStreamException {
        return this.mDelegate.getPrefix(ns);
    }
    
    @Override
    public Object getProperty(final String pname) throws IllegalArgumentException {
        return this.mDelegate.getProperty(pname);
    }
    
    @Override
    public void setDefaultNamespace(final String ns) throws XMLStreamException {
        this.mDelegate.setDefaultNamespace(ns);
    }
    
    @Override
    public void setNamespaceContext(final NamespaceContext nc) throws XMLStreamException {
        this.mDelegate.setNamespaceContext(nc);
    }
    
    @Override
    public void setPrefix(final String prefix, final String uri) throws XMLStreamException {
        this.mDelegate.setPrefix(prefix, uri);
    }
    
    @Override
    public void writeAttribute(final String arg0, final String arg1) throws XMLStreamException {
        this.mDelegate.writeAttribute(arg0, arg1);
    }
    
    @Override
    public void writeAttribute(final String arg0, final String arg1, final String arg2) throws XMLStreamException {
        this.mDelegate.writeAttribute(arg0, arg1, arg2);
    }
    
    @Override
    public void writeAttribute(final String arg0, final String arg1, final String arg2, final String arg3) throws XMLStreamException {
        this.mDelegate.writeAttribute(arg0, arg1, arg2, arg3);
    }
    
    @Override
    public void writeCData(final String arg0) throws XMLStreamException {
        this.mDelegate.writeCData(arg0);
    }
    
    @Override
    public void writeCharacters(final String arg0) throws XMLStreamException {
        this.mDelegate.writeCharacters(arg0);
    }
    
    @Override
    public void writeCharacters(final char[] arg0, final int arg1, final int arg2) throws XMLStreamException {
        this.mDelegate.writeCharacters(arg0, arg1, arg2);
    }
    
    @Override
    public void writeComment(final String arg0) throws XMLStreamException {
        this.mDelegate.writeComment(arg0);
    }
    
    @Override
    public void writeDTD(final String arg0) throws XMLStreamException {
        this.mDelegate.writeDTD(arg0);
    }
    
    @Override
    public void writeDefaultNamespace(final String arg0) throws XMLStreamException {
        this.mDelegate.writeDefaultNamespace(arg0);
    }
    
    @Override
    public void writeEmptyElement(final String arg0) throws XMLStreamException {
        this.mDelegate.writeEmptyElement(arg0);
    }
    
    @Override
    public void writeEmptyElement(final String arg0, final String arg1) throws XMLStreamException {
        this.mDelegate.writeEmptyElement(arg0, arg1);
    }
    
    @Override
    public void writeEmptyElement(final String arg0, final String arg1, final String arg2) throws XMLStreamException {
        this.mDelegate.writeEmptyElement(arg0, arg1, arg2);
    }
    
    @Override
    public void writeEndDocument() throws XMLStreamException {
        this.mDelegate.writeEndDocument();
    }
    
    @Override
    public void writeEndElement() throws XMLStreamException {
        this.mDelegate.writeEndElement();
    }
    
    @Override
    public void writeEntityRef(final String arg0) throws XMLStreamException {
        this.mDelegate.writeEntityRef(arg0);
    }
    
    @Override
    public void writeNamespace(final String arg0, final String arg1) throws XMLStreamException {
        this.mDelegate.writeNamespace(arg0, arg1);
    }
    
    @Override
    public void writeProcessingInstruction(final String arg0) throws XMLStreamException {
        this.mDelegate.writeProcessingInstruction(arg0);
    }
    
    @Override
    public void writeProcessingInstruction(final String arg0, final String arg1) throws XMLStreamException {
        this.mDelegate.writeProcessingInstruction(arg0, arg1);
    }
    
    @Override
    public void writeStartDocument() throws XMLStreamException {
        this.mDelegate.writeStartDocument();
    }
    
    @Override
    public void writeStartDocument(final String arg0) throws XMLStreamException {
        this.mDelegate.writeStartDocument(arg0);
    }
    
    @Override
    public void writeStartDocument(final String arg0, final String arg1) throws XMLStreamException {
        this.mDelegate.writeStartDocument(arg0, arg1);
    }
    
    @Override
    public void writeStartElement(final String arg0) throws XMLStreamException {
        this.mDelegate.writeStartElement(arg0);
    }
    
    @Override
    public void writeStartElement(final String arg0, final String arg1) throws XMLStreamException {
        this.mDelegate.writeStartElement(arg0, arg1);
    }
    
    @Override
    public void writeStartElement(final String arg0, final String arg1, final String arg2) throws XMLStreamException {
        this.mDelegate.writeStartElement(arg0, arg1, arg2);
    }
}
