// 
// Decompiled by Procyon v0.6.0
// 

package org.codehaus.jettison;

import javax.xml.stream.XMLStreamException;
import java.util.ArrayList;
import javax.xml.stream.XMLStreamWriter;

public abstract class AbstractXMLStreamWriter implements XMLStreamWriter
{
    private ArrayList<String> serializedAsArrays;
    private boolean arrayKeysWithSlashAvailable;
    
    public AbstractXMLStreamWriter() {
        this.serializedAsArrays = new ArrayList<String>();
    }
    
    @Override
    public void writeCData(final String text) throws XMLStreamException {
        this.writeCharacters(text);
    }
    
    @Override
    public void writeCharacters(final char[] arg0, final int arg1, final int arg2) throws XMLStreamException {
        this.writeCharacters(new String(arg0, arg1, arg2));
    }
    
    @Override
    public void writeEmptyElement(final String prefix, final String local, final String ns) throws XMLStreamException {
        this.writeStartElement(prefix, local, ns);
        this.writeEndElement();
    }
    
    @Override
    public void writeEmptyElement(final String ns, final String local) throws XMLStreamException {
        this.writeStartElement(local, ns);
        this.writeEndElement();
    }
    
    @Override
    public void writeEmptyElement(final String local) throws XMLStreamException {
        this.writeStartElement(local);
        this.writeEndElement();
    }
    
    @Override
    public void writeStartDocument(final String arg0, final String arg1) throws XMLStreamException {
        this.writeStartDocument();
    }
    
    @Override
    public void writeStartDocument(final String arg0) throws XMLStreamException {
        this.writeStartDocument();
    }
    
    @Override
    public void writeStartElement(final String ns, final String local) throws XMLStreamException {
        this.writeStartElement("", local, ns);
    }
    
    @Override
    public void writeStartElement(final String local) throws XMLStreamException {
        this.writeStartElement("", local, "");
    }
    
    @Override
    public void writeComment(final String arg0) throws XMLStreamException {
    }
    
    @Override
    public void writeDTD(final String arg0) throws XMLStreamException {
    }
    
    @Override
    public void writeEndDocument() throws XMLStreamException {
    }
    
    public void serializeAsArray(final String name) {
        this.serializedAsArrays.add(name);
        if (!this.arrayKeysWithSlashAvailable) {
            this.arrayKeysWithSlashAvailable = name.contains("/");
        }
    }
    
    @Deprecated
    public void seriliazeAsArray(final String name) {
        this.serializedAsArrays.add(name);
    }
    
    public ArrayList<String> getSerializedAsArrays() {
        return this.serializedAsArrays;
    }
    
    public boolean isArrayKeysWithSlashAvailable() {
        return this.arrayKeysWithSlashAvailable;
    }
}
