// 
// Decompiled by Procyon v0.6.0
// 

package org.codehaus.stax2.ri;

import org.codehaus.stax2.validation.ValidationProblemHandler;
import org.codehaus.stax2.validation.XMLValidator;
import org.codehaus.stax2.validation.XMLValidationSchema;
import org.codehaus.stax2.DTDInfo;
import javax.xml.stream.XMLStreamReader;
import org.codehaus.stax2.XMLStreamReader2;
import javax.xml.stream.XMLStreamException;
import org.codehaus.stax2.XMLStreamLocation2;
import javax.xml.stream.XMLStreamConstants;
import org.codehaus.stax2.XMLStreamWriter2;

public abstract class Stax2WriterImpl implements XMLStreamWriter2, XMLStreamConstants
{
    protected Stax2WriterImpl() {
    }
    
    @Override
    public boolean isPropertySupported(final String name) {
        return false;
    }
    
    @Override
    public boolean setProperty(final String name, final Object value) {
        throw new IllegalArgumentException("No settable property '" + name + "'");
    }
    
    @Override
    public abstract XMLStreamLocation2 getLocation();
    
    @Override
    public abstract String getEncoding();
    
    @Override
    public void writeCData(final char[] text, final int start, final int len) throws XMLStreamException {
        this.writeCData(new String(text, start, len));
    }
    
    @Override
    public void writeDTD(final String rootName, final String systemId, final String publicId, final String internalSubset) throws XMLStreamException {
        final StringBuffer sb = new StringBuffer();
        sb.append("<!DOCTYPE");
        sb.append(rootName);
        if (systemId != null) {
            if (publicId != null) {
                sb.append(" PUBLIC \"");
                sb.append(publicId);
                sb.append("\" \"");
            }
            else {
                sb.append(" SYSTEM \"");
            }
            sb.append(systemId);
            sb.append('\"');
        }
        if (internalSubset != null && internalSubset.length() > 0) {
            sb.append(" [");
            sb.append(internalSubset);
            sb.append(']');
        }
        sb.append('>');
        this.writeDTD(sb.toString());
    }
    
    @Override
    public void writeFullEndElement() throws XMLStreamException {
        this.writeCharacters("");
        this.writeEndElement();
    }
    
    @Override
    public void writeSpace(final String text) throws XMLStreamException {
        this.writeRaw(text);
    }
    
    @Override
    public void writeSpace(final char[] text, final int offset, final int length) throws XMLStreamException {
        this.writeRaw(text, offset, length);
    }
    
    @Override
    public abstract void writeStartDocument(final String p0, final String p1, final boolean p2) throws XMLStreamException;
    
    @Override
    public void writeRaw(final String text) throws XMLStreamException {
        this.writeRaw(text, 0, text.length());
    }
    
    @Override
    public abstract void writeRaw(final String p0, final int p1, final int p2) throws XMLStreamException;
    
    @Override
    public abstract void writeRaw(final char[] p0, final int p1, final int p2) throws XMLStreamException;
    
    @Override
    public void copyEventFromReader(final XMLStreamReader2 sr, final boolean preserveEventData) throws XMLStreamException {
        switch (sr.getEventType()) {
            case 7: {
                final String version = sr.getVersion();
                if (version != null) {
                    if (version.length() != 0) {
                        if (sr.standaloneSet()) {
                            this.writeStartDocument(sr.getVersion(), sr.getCharacterEncodingScheme(), sr.isStandalone());
                        }
                        else {
                            this.writeStartDocument(sr.getCharacterEncodingScheme(), sr.getVersion());
                        }
                    }
                }
                return;
            }
            case 8: {
                this.writeEndDocument();
                return;
            }
            case 1: {
                this.copyStartElement(sr);
                return;
            }
            case 2: {
                this.writeEndElement();
                return;
            }
            case 6: {
                this.writeSpace(sr.getTextCharacters(), sr.getTextStart(), sr.getTextLength());
                return;
            }
            case 12: {
                this.writeCData(sr.getTextCharacters(), sr.getTextStart(), sr.getTextLength());
                return;
            }
            case 4: {
                this.writeCharacters(sr.getTextCharacters(), sr.getTextStart(), sr.getTextLength());
                return;
            }
            case 5: {
                this.writeComment(sr.getText());
                return;
            }
            case 3: {
                this.writeProcessingInstruction(sr.getPITarget(), sr.getPIData());
                return;
            }
            case 11: {
                final DTDInfo info = sr.getDTDInfo();
                if (info == null) {
                    throw new XMLStreamException("Current state DOCTYPE, but not DTDInfo Object returned -- reader doesn't support DTDs?");
                }
                this.writeDTD(info.getDTDRootName(), info.getDTDSystemId(), info.getDTDPublicId(), info.getDTDInternalSubset());
                return;
            }
            case 9: {
                this.writeEntityRef(sr.getLocalName());
                return;
            }
            default: {
                throw new XMLStreamException("Unrecognized event type (" + sr.getEventType() + "); not sure how to copy");
            }
        }
    }
    
    @Override
    public XMLValidator validateAgainst(final XMLValidationSchema schema) throws XMLStreamException {
        throw new UnsupportedOperationException("Not yet implemented");
    }
    
    @Override
    public XMLValidator stopValidatingAgainst(final XMLValidationSchema schema) throws XMLStreamException {
        return null;
    }
    
    @Override
    public XMLValidator stopValidatingAgainst(final XMLValidator validator) throws XMLStreamException {
        return null;
    }
    
    @Override
    public ValidationProblemHandler setValidationProblemHandler(final ValidationProblemHandler h) {
        return null;
    }
    
    protected void copyStartElement(final XMLStreamReader sr) throws XMLStreamException {
        final int nsCount = sr.getNamespaceCount();
        if (nsCount > 0) {
            for (int i = 0; i < nsCount; ++i) {
                final String prefix = sr.getNamespacePrefix(i);
                final String uri = sr.getNamespaceURI(i);
                if (prefix == null || prefix.length() == 0) {
                    this.setDefaultNamespace(uri);
                }
                else {
                    this.setPrefix(prefix, uri);
                }
            }
        }
        this.writeStartElement(sr.getPrefix(), sr.getLocalName(), sr.getNamespaceURI());
        if (nsCount > 0) {
            for (int i = 0; i < nsCount; ++i) {
                final String prefix = sr.getNamespacePrefix(i);
                final String uri = sr.getNamespaceURI(i);
                if (prefix == null || prefix.length() == 0) {
                    this.writeDefaultNamespace(uri);
                }
                else {
                    this.writeNamespace(prefix, uri);
                }
            }
        }
        final int attrCount = sr.getAttributeCount();
        if (attrCount > 0) {
            for (int j = 0; j < attrCount; ++j) {
                this.writeAttribute(sr.getAttributePrefix(j), sr.getAttributeNamespace(j), sr.getAttributeLocalName(j), sr.getAttributeValue(j));
            }
        }
    }
}
