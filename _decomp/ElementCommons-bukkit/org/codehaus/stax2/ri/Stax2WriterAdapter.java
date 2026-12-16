// 
// Decompiled by Procyon v0.6.0
// 

package org.codehaus.stax2.ri;

import javax.xml.namespace.NamespaceContext;
import org.codehaus.stax2.validation.ValidationProblemHandler;
import org.codehaus.stax2.validation.XMLValidator;
import org.codehaus.stax2.validation.XMLValidationSchema;
import org.codehaus.stax2.DTDInfo;
import javax.xml.stream.XMLStreamReader;
import org.codehaus.stax2.XMLStreamReader2;
import org.codehaus.stax2.XMLStreamLocation2;
import org.codehaus.stax2.typed.Base64Variants;
import org.codehaus.stax2.typed.Base64Variant;
import javax.xml.namespace.QName;
import java.math.BigDecimal;
import java.math.BigInteger;
import javax.xml.stream.XMLStreamException;
import javax.xml.stream.XMLStreamWriter;
import org.codehaus.stax2.ri.typed.SimpleValueEncoder;
import javax.xml.stream.XMLStreamConstants;
import org.codehaus.stax2.XMLStreamWriter2;
import org.codehaus.stax2.util.StreamWriterDelegate;

public class Stax2WriterAdapter extends StreamWriterDelegate implements XMLStreamWriter2, XMLStreamConstants
{
    protected String mEncoding;
    protected SimpleValueEncoder mValueEncoder;
    protected final boolean mNsRepairing;
    
    protected Stax2WriterAdapter(final XMLStreamWriter sw) {
        super(sw);
        this.mDelegate = sw;
        final Object value = sw.getProperty("javax.xml.stream.isRepairingNamespaces");
        this.mNsRepairing = (value instanceof Boolean && (boolean)value);
    }
    
    public static XMLStreamWriter2 wrapIfNecessary(final XMLStreamWriter sw) {
        if (sw instanceof XMLStreamWriter2) {
            return (XMLStreamWriter2)sw;
        }
        return new Stax2WriterAdapter(sw);
    }
    
    @Override
    public void writeBoolean(final boolean b) throws XMLStreamException {
        this.mDelegate.writeCharacters(b ? "true" : "false");
    }
    
    @Override
    public void writeInt(final int value) throws XMLStreamException {
        this.mDelegate.writeCharacters(String.valueOf(value));
    }
    
    @Override
    public void writeLong(final long value) throws XMLStreamException {
        this.mDelegate.writeCharacters(String.valueOf(value));
    }
    
    @Override
    public void writeFloat(final float value) throws XMLStreamException {
        this.mDelegate.writeCharacters(String.valueOf(value));
    }
    
    @Override
    public void writeDouble(final double value) throws XMLStreamException {
        this.mDelegate.writeCharacters(String.valueOf(value));
    }
    
    @Override
    public void writeInteger(final BigInteger value) throws XMLStreamException {
        this.mDelegate.writeCharacters(value.toString());
    }
    
    @Override
    public void writeDecimal(final BigDecimal value) throws XMLStreamException {
        this.mDelegate.writeCharacters(value.toString());
    }
    
    @Override
    public void writeQName(final QName name) throws XMLStreamException {
        this.mDelegate.writeCharacters(this.serializeQNameValue(name));
    }
    
    @Override
    public void writeIntArray(final int[] value, final int from, final int length) throws XMLStreamException {
        this.mDelegate.writeCharacters(this.getValueEncoder().encodeAsString(value, from, length));
    }
    
    @Override
    public void writeLongArray(final long[] value, final int from, final int length) throws XMLStreamException {
        this.mDelegate.writeCharacters(this.getValueEncoder().encodeAsString(value, from, length));
    }
    
    @Override
    public void writeFloatArray(final float[] value, final int from, final int length) throws XMLStreamException {
        this.mDelegate.writeCharacters(this.getValueEncoder().encodeAsString(value, from, length));
    }
    
    @Override
    public void writeDoubleArray(final double[] value, final int from, final int length) throws XMLStreamException {
        this.mDelegate.writeCharacters(this.getValueEncoder().encodeAsString(value, from, length));
    }
    
    @Override
    public void writeBinary(final Base64Variant v, final byte[] value, final int from, final int length) throws XMLStreamException {
        this.mDelegate.writeCharacters(this.getValueEncoder().encodeAsString(v, value, from, length));
    }
    
    @Override
    public void writeBinary(final byte[] value, final int from, final int length) throws XMLStreamException {
        this.writeBinary(Base64Variants.getDefaultVariant(), value, from, length);
    }
    
    @Override
    public void writeBooleanAttribute(final String prefix, final String nsURI, final String localName, final boolean b) throws XMLStreamException {
        this.mDelegate.writeAttribute(prefix, nsURI, localName, b ? "true" : "false");
    }
    
    @Override
    public void writeIntAttribute(final String prefix, final String nsURI, final String localName, final int value) throws XMLStreamException {
        this.mDelegate.writeAttribute(prefix, nsURI, localName, String.valueOf(value));
    }
    
    @Override
    public void writeLongAttribute(final String prefix, final String nsURI, final String localName, final long value) throws XMLStreamException {
        this.mDelegate.writeAttribute(prefix, nsURI, localName, String.valueOf(value));
    }
    
    @Override
    public void writeFloatAttribute(final String prefix, final String nsURI, final String localName, final float value) throws XMLStreamException {
        this.mDelegate.writeAttribute(prefix, nsURI, localName, String.valueOf(value));
    }
    
    @Override
    public void writeDoubleAttribute(final String prefix, final String nsURI, final String localName, final double value) throws XMLStreamException {
        this.mDelegate.writeAttribute(prefix, nsURI, localName, String.valueOf(value));
    }
    
    @Override
    public void writeIntegerAttribute(final String prefix, final String nsURI, final String localName, final BigInteger value) throws XMLStreamException {
        this.mDelegate.writeAttribute(prefix, nsURI, localName, value.toString());
    }
    
    @Override
    public void writeDecimalAttribute(final String prefix, final String nsURI, final String localName, final BigDecimal value) throws XMLStreamException {
        this.mDelegate.writeAttribute(prefix, nsURI, localName, value.toString());
    }
    
    @Override
    public void writeQNameAttribute(final String prefix, final String nsURI, final String localName, final QName name) throws XMLStreamException {
        this.mDelegate.writeAttribute(prefix, nsURI, localName, this.serializeQNameValue(name));
    }
    
    @Override
    public void writeIntArrayAttribute(final String prefix, final String nsURI, final String localName, final int[] value) throws XMLStreamException {
        this.mDelegate.writeAttribute(prefix, nsURI, localName, this.getValueEncoder().encodeAsString(value, 0, value.length));
    }
    
    @Override
    public void writeLongArrayAttribute(final String prefix, final String nsURI, final String localName, final long[] value) throws XMLStreamException {
        this.mDelegate.writeAttribute(prefix, nsURI, localName, this.getValueEncoder().encodeAsString(value, 0, value.length));
    }
    
    @Override
    public void writeFloatArrayAttribute(final String prefix, final String nsURI, final String localName, final float[] value) throws XMLStreamException {
        this.mDelegate.writeAttribute(prefix, nsURI, localName, this.getValueEncoder().encodeAsString(value, 0, value.length));
    }
    
    @Override
    public void writeDoubleArrayAttribute(final String prefix, final String nsURI, final String localName, final double[] value) throws XMLStreamException {
        this.mDelegate.writeAttribute(prefix, nsURI, localName, this.getValueEncoder().encodeAsString(value, 0, value.length));
    }
    
    @Override
    public void writeBinaryAttribute(final String prefix, final String nsURI, final String localName, final byte[] value) throws XMLStreamException {
        this.writeBinaryAttribute(Base64Variants.getDefaultVariant(), prefix, nsURI, localName, value);
    }
    
    @Override
    public void writeBinaryAttribute(final Base64Variant v, final String prefix, final String nsURI, final String localName, final byte[] value) throws XMLStreamException {
        this.mDelegate.writeAttribute(prefix, nsURI, localName, this.getValueEncoder().encodeAsString(v, value, 0, value.length));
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
    public XMLStreamLocation2 getLocation() {
        return null;
    }
    
    @Override
    public String getEncoding() {
        return this.mEncoding;
    }
    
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
        this.mDelegate.writeCharacters("");
        this.mDelegate.writeEndElement();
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
    public void writeStartDocument(final String version, final String encoding, final boolean standAlone) throws XMLStreamException {
        this.writeStartDocument(encoding, version);
    }
    
    @Override
    public void writeRaw(final String text) throws XMLStreamException {
        this.writeRaw(text, 0, text.length());
    }
    
    @Override
    public void writeRaw(final String text, final int offset, final int len) throws XMLStreamException {
        throw new UnsupportedOperationException("Not implemented");
    }
    
    @Override
    public void writeRaw(final char[] text, final int offset, final int length) throws XMLStreamException {
        this.writeRaw(new String(text, offset, length));
    }
    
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
    public void closeCompletely() throws XMLStreamException {
        this.close();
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
    
    protected String serializeQNameValue(final QName name) throws XMLStreamException {
        String prefix;
        if (this.mNsRepairing) {
            final String uri = name.getNamespaceURI();
            final NamespaceContext ctxt = this.getNamespaceContext();
            prefix = ((ctxt == null) ? null : ctxt.getPrefix(uri));
            if (prefix == null) {
                final String origPrefix = name.getPrefix();
                if (origPrefix == null || origPrefix.length() == 0) {
                    prefix = "";
                    this.writeDefaultNamespace(uri);
                }
                else {
                    prefix = origPrefix;
                    this.writeNamespace(prefix, uri);
                }
            }
        }
        else {
            prefix = name.getPrefix();
        }
        final String local = name.getLocalPart();
        if (prefix == null || prefix.length() == 0) {
            return local;
        }
        return prefix + ":" + local;
    }
    
    protected SimpleValueEncoder getValueEncoder() {
        if (this.mValueEncoder == null) {
            this.mValueEncoder = new SimpleValueEncoder();
        }
        return this.mValueEncoder;
    }
}
