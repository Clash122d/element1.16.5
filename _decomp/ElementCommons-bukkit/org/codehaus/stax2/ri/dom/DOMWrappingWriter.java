// 
// Decompiled by Procyon v0.6.0
// 

package org.codehaus.stax2.ri.dom;

import java.text.MessageFormat;
import org.codehaus.stax2.typed.Base64Variant;
import org.codehaus.stax2.typed.Base64Variants;
import javax.xml.namespace.QName;
import java.math.BigDecimal;
import java.math.BigInteger;
import org.codehaus.stax2.XMLStreamReader2;
import org.codehaus.stax2.validation.ValidationProblemHandler;
import org.codehaus.stax2.validation.XMLValidator;
import org.codehaus.stax2.validation.XMLValidationSchema;
import org.codehaus.stax2.XMLStreamLocation2;
import javax.xml.stream.XMLStreamException;
import org.w3c.dom.Node;
import org.codehaus.stax2.ri.typed.SimpleValueEncoder;
import org.w3c.dom.Document;
import javax.xml.namespace.NamespaceContext;
import org.codehaus.stax2.XMLStreamWriter2;

public abstract class DOMWrappingWriter implements XMLStreamWriter2
{
    static final String DEFAULT_OUTPUT_ENCODING = "UTF-8";
    static final String DEFAULT_XML_VERSION = "1.0";
    protected final boolean mNsAware;
    protected final boolean mNsRepairing;
    protected String mEncoding;
    protected NamespaceContext mNsContext;
    protected final Document mDocument;
    protected SimpleValueEncoder mValueEncoder;
    
    protected DOMWrappingWriter(final Node treeRoot, final boolean nsAware, final boolean nsRepairing) throws XMLStreamException {
        this.mEncoding = null;
        if (treeRoot == null) {
            throw new IllegalArgumentException("Can not pass null Node for constructing a DOM-based XMLStreamWriter");
        }
        this.mNsAware = nsAware;
        this.mNsRepairing = nsRepairing;
        switch (treeRoot.getNodeType()) {
            case 9: {
                this.mDocument = (Document)treeRoot;
                break;
            }
            case 1: {
                this.mDocument = treeRoot.getOwnerDocument();
                break;
            }
            case 11: {
                this.mDocument = treeRoot.getOwnerDocument();
                break;
            }
            default: {
                throw new XMLStreamException("Can not create an XMLStreamWriter for a DOM node of type " + treeRoot.getClass());
            }
        }
        if (this.mDocument == null) {
            throw new XMLStreamException("Can not create an XMLStreamWriter for given node (of type " + treeRoot.getClass() + "): did not have owner document");
        }
    }
    
    @Override
    public void close() {
    }
    
    @Override
    public void flush() {
    }
    
    @Override
    public abstract NamespaceContext getNamespaceContext();
    
    @Override
    public abstract String getPrefix(final String p0);
    
    @Override
    public abstract Object getProperty(final String p0);
    
    @Override
    public abstract void setDefaultNamespace(final String p0);
    
    @Override
    public void setNamespaceContext(final NamespaceContext context) {
        this.mNsContext = context;
    }
    
    @Override
    public abstract void setPrefix(final String p0, final String p1) throws XMLStreamException;
    
    @Override
    public abstract void writeAttribute(final String p0, final String p1) throws XMLStreamException;
    
    @Override
    public abstract void writeAttribute(final String p0, final String p1, final String p2) throws XMLStreamException;
    
    @Override
    public abstract void writeAttribute(final String p0, final String p1, final String p2, final String p3) throws XMLStreamException;
    
    @Override
    public void writeCData(final String data) throws XMLStreamException {
        this.appendLeaf(this.mDocument.createCDATASection(data));
    }
    
    @Override
    public void writeCharacters(final char[] text, final int start, final int len) throws XMLStreamException {
        this.writeCharacters(new String(text, start, len));
    }
    
    @Override
    public void writeCharacters(final String text) throws XMLStreamException {
        this.appendLeaf(this.mDocument.createTextNode(text));
    }
    
    @Override
    public void writeComment(final String data) throws XMLStreamException {
        this.appendLeaf(this.mDocument.createComment(data));
    }
    
    @Override
    public abstract void writeDefaultNamespace(final String p0) throws XMLStreamException;
    
    @Override
    public void writeDTD(final String dtd) throws XMLStreamException {
        this.reportUnsupported("writeDTD()");
    }
    
    @Override
    public abstract void writeEmptyElement(final String p0) throws XMLStreamException;
    
    @Override
    public abstract void writeEmptyElement(final String p0, final String p1) throws XMLStreamException;
    
    @Override
    public abstract void writeEmptyElement(final String p0, final String p1, final String p2) throws XMLStreamException;
    
    @Override
    public abstract void writeEndDocument() throws XMLStreamException;
    
    @Override
    public void writeEntityRef(final String name) throws XMLStreamException {
        this.appendLeaf(this.mDocument.createEntityReference(name));
    }
    
    @Override
    public void writeProcessingInstruction(final String target) throws XMLStreamException {
        this.writeProcessingInstruction(target, null);
    }
    
    @Override
    public void writeProcessingInstruction(final String target, final String data) throws XMLStreamException {
        this.appendLeaf(this.mDocument.createProcessingInstruction(target, data));
    }
    
    @Override
    public void writeStartDocument() throws XMLStreamException {
        this.writeStartDocument("UTF-8", "1.0");
    }
    
    @Override
    public void writeStartDocument(final String version) throws XMLStreamException {
        this.writeStartDocument(null, version);
    }
    
    @Override
    public void writeStartDocument(final String encoding, final String version) throws XMLStreamException {
        this.mEncoding = encoding;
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
    public abstract boolean isPropertySupported(final String p0);
    
    @Override
    public abstract boolean setProperty(final String p0, final Object p1);
    
    @Override
    public void writeCData(final char[] text, final int start, final int len) throws XMLStreamException {
        this.writeCData(new String(text, start, len));
    }
    
    @Override
    public abstract void writeDTD(final String p0, final String p1, final String p2, final String p3) throws XMLStreamException;
    
    @Override
    public void writeFullEndElement() throws XMLStreamException {
        this.writeEndElement();
    }
    
    @Override
    public void writeSpace(final char[] text, final int start, final int len) throws XMLStreamException {
        this.writeSpace(new String(text, start, len));
    }
    
    @Override
    public void writeSpace(final String text) throws XMLStreamException {
        this.writeCharacters(text);
    }
    
    @Override
    public void writeStartDocument(final String version, final String encoding, final boolean standAlone) throws XMLStreamException {
        this.writeStartDocument(encoding, version);
    }
    
    @Override
    public XMLValidator validateAgainst(final XMLValidationSchema schema) throws XMLStreamException {
        return null;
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
    
    @Override
    public void writeRaw(final String text) throws XMLStreamException {
        this.reportUnsupported("writeRaw()");
    }
    
    @Override
    public void writeRaw(final String text, final int start, final int offset) throws XMLStreamException {
        this.reportUnsupported("writeRaw()");
    }
    
    @Override
    public void writeRaw(final char[] text, final int offset, final int length) throws XMLStreamException {
        this.reportUnsupported("writeRaw()");
    }
    
    @Override
    public void copyEventFromReader(final XMLStreamReader2 r, final boolean preserveEventData) throws XMLStreamException {
    }
    
    @Override
    public void closeCompletely() {
    }
    
    @Override
    public void writeBoolean(final boolean value) throws XMLStreamException {
        this.writeCharacters(value ? "true" : "false");
    }
    
    @Override
    public void writeInt(final int value) throws XMLStreamException {
        this.writeCharacters(String.valueOf(value));
    }
    
    @Override
    public void writeLong(final long value) throws XMLStreamException {
        this.writeCharacters(String.valueOf(value));
    }
    
    @Override
    public void writeFloat(final float value) throws XMLStreamException {
        this.writeCharacters(String.valueOf(value));
    }
    
    @Override
    public void writeDouble(final double value) throws XMLStreamException {
        this.writeCharacters(String.valueOf(value));
    }
    
    @Override
    public void writeInteger(final BigInteger value) throws XMLStreamException {
        this.writeCharacters(value.toString());
    }
    
    @Override
    public void writeDecimal(final BigDecimal value) throws XMLStreamException {
        this.writeCharacters(value.toString());
    }
    
    @Override
    public void writeQName(final QName name) throws XMLStreamException {
        this.writeCharacters(this.serializeQNameValue(name));
    }
    
    @Override
    public void writeIntArray(final int[] value, final int from, final int length) throws XMLStreamException {
        this.writeCharacters(this.getValueEncoder().encodeAsString(value, from, length));
    }
    
    @Override
    public void writeLongArray(final long[] value, final int from, final int length) throws XMLStreamException {
        this.writeCharacters(this.getValueEncoder().encodeAsString(value, from, length));
    }
    
    @Override
    public void writeFloatArray(final float[] value, final int from, final int length) throws XMLStreamException {
        this.writeCharacters(this.getValueEncoder().encodeAsString(value, from, length));
    }
    
    @Override
    public void writeDoubleArray(final double[] value, final int from, final int length) throws XMLStreamException {
        this.writeCharacters(this.getValueEncoder().encodeAsString(value, from, length));
    }
    
    @Override
    public void writeBinary(final byte[] value, final int from, final int length) throws XMLStreamException {
        this.writeBinary(Base64Variants.getDefaultVariant(), value, from, length);
    }
    
    @Override
    public void writeBinary(final Base64Variant v, final byte[] value, final int from, final int length) throws XMLStreamException {
        this.writeCharacters(this.getValueEncoder().encodeAsString(v, value, from, length));
    }
    
    @Override
    public void writeBooleanAttribute(final String prefix, final String nsURI, final String localName, final boolean value) throws XMLStreamException {
        this.writeAttribute(prefix, nsURI, localName, value ? "true" : "false");
    }
    
    @Override
    public void writeIntAttribute(final String prefix, final String nsURI, final String localName, final int value) throws XMLStreamException {
        this.writeAttribute(prefix, nsURI, localName, String.valueOf(value));
    }
    
    @Override
    public void writeLongAttribute(final String prefix, final String nsURI, final String localName, final long value) throws XMLStreamException {
        this.writeAttribute(prefix, nsURI, localName, String.valueOf(value));
    }
    
    @Override
    public void writeFloatAttribute(final String prefix, final String nsURI, final String localName, final float value) throws XMLStreamException {
        this.writeAttribute(prefix, nsURI, localName, String.valueOf(value));
    }
    
    @Override
    public void writeDoubleAttribute(final String prefix, final String nsURI, final String localName, final double value) throws XMLStreamException {
        this.writeAttribute(prefix, nsURI, localName, String.valueOf(value));
    }
    
    @Override
    public void writeIntegerAttribute(final String prefix, final String nsURI, final String localName, final BigInteger value) throws XMLStreamException {
        this.writeAttribute(prefix, nsURI, localName, value.toString());
    }
    
    @Override
    public void writeDecimalAttribute(final String prefix, final String nsURI, final String localName, final BigDecimal value) throws XMLStreamException {
        this.writeAttribute(prefix, nsURI, localName, value.toString());
    }
    
    @Override
    public void writeQNameAttribute(final String prefix, final String nsURI, final String localName, final QName name) throws XMLStreamException {
        this.writeAttribute(prefix, nsURI, localName, this.serializeQNameValue(name));
    }
    
    @Override
    public void writeIntArrayAttribute(final String prefix, final String nsURI, final String localName, final int[] value) throws XMLStreamException {
        this.writeAttribute(prefix, nsURI, localName, this.getValueEncoder().encodeAsString(value, 0, value.length));
    }
    
    @Override
    public void writeLongArrayAttribute(final String prefix, final String nsURI, final String localName, final long[] value) throws XMLStreamException {
        this.writeAttribute(prefix, nsURI, localName, this.getValueEncoder().encodeAsString(value, 0, value.length));
    }
    
    @Override
    public void writeFloatArrayAttribute(final String prefix, final String nsURI, final String localName, final float[] value) throws XMLStreamException {
        this.writeAttribute(prefix, nsURI, localName, this.getValueEncoder().encodeAsString(value, 0, value.length));
    }
    
    @Override
    public void writeDoubleArrayAttribute(final String prefix, final String nsURI, final String localName, final double[] value) throws XMLStreamException {
        this.writeAttribute(prefix, nsURI, localName, this.getValueEncoder().encodeAsString(value, 0, value.length));
    }
    
    @Override
    public void writeBinaryAttribute(final String prefix, final String nsURI, final String localName, final byte[] value) throws XMLStreamException {
        this.writeBinaryAttribute(Base64Variants.getDefaultVariant(), prefix, nsURI, localName, value);
    }
    
    @Override
    public void writeBinaryAttribute(final Base64Variant v, final String prefix, final String nsURI, final String localName, final byte[] value) throws XMLStreamException {
        this.writeAttribute(prefix, nsURI, localName, this.getValueEncoder().encodeAsString(v, value, 0, value.length));
    }
    
    protected abstract void appendLeaf(final Node p0) throws IllegalStateException;
    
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
    
    protected static void throwOutputError(final String msg) throws XMLStreamException {
        throw new XMLStreamException(msg);
    }
    
    protected static void throwOutputError(final String format, final Object arg) throws XMLStreamException {
        final String msg = MessageFormat.format(format, arg);
        throwOutputError(msg);
    }
    
    protected void reportUnsupported(final String operName) {
        throw new UnsupportedOperationException(operName + " can not be used with DOM-backed writer");
    }
}
