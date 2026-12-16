// 
// Decompiled by Procyon v0.6.0
// 

package org.codehaus.stax2.util;

import org.codehaus.stax2.validation.XMLValidator;
import org.codehaus.stax2.validation.XMLValidationSchema;
import org.codehaus.stax2.validation.ValidationProblemHandler;
import javax.xml.namespace.QName;
import java.math.BigInteger;
import java.math.BigDecimal;
import org.codehaus.stax2.typed.Base64Variant;
import org.codehaus.stax2.XMLStreamLocation2;
import org.codehaus.stax2.XMLStreamReader2;
import javax.xml.stream.XMLStreamException;
import javax.xml.stream.XMLStreamWriter;
import org.codehaus.stax2.XMLStreamWriter2;

public class StreamWriter2Delegate extends StreamWriterDelegate implements XMLStreamWriter2
{
    protected XMLStreamWriter2 mDelegate2;
    
    public StreamWriter2Delegate(final XMLStreamWriter2 parent) {
        super(parent);
    }
    
    @Override
    public void setParent(final XMLStreamWriter w) {
        super.setParent(w);
        this.mDelegate2 = (XMLStreamWriter2)w;
    }
    
    @Override
    public void closeCompletely() throws XMLStreamException {
        this.mDelegate2.closeCompletely();
    }
    
    @Override
    public void copyEventFromReader(final XMLStreamReader2 r, final boolean preserveEventData) throws XMLStreamException {
        this.mDelegate2.copyEventFromReader(r, preserveEventData);
    }
    
    @Override
    public String getEncoding() {
        return this.mDelegate2.getEncoding();
    }
    
    @Override
    public XMLStreamLocation2 getLocation() {
        return this.mDelegate2.getLocation();
    }
    
    @Override
    public boolean isPropertySupported(final String name) {
        return this.mDelegate2.isPropertySupported(name);
    }
    
    @Override
    public boolean setProperty(final String name, final Object value) {
        return this.mDelegate2.setProperty(name, value);
    }
    
    @Override
    public void writeCData(final char[] text, final int start, final int len) throws XMLStreamException {
        this.mDelegate2.writeCData(text, start, len);
    }
    
    @Override
    public void writeDTD(final String rootName, final String systemId, final String publicId, final String internalSubset) throws XMLStreamException {
        this.mDelegate2.writeDTD(rootName, systemId, publicId, internalSubset);
    }
    
    @Override
    public void writeFullEndElement() throws XMLStreamException {
        this.mDelegate2.writeFullEndElement();
    }
    
    @Override
    public void writeRaw(final String text) throws XMLStreamException {
        this.mDelegate2.writeRaw(text);
    }
    
    @Override
    public void writeRaw(final String text, final int offset, final int length) throws XMLStreamException {
        this.mDelegate2.writeRaw(text, offset, length);
    }
    
    @Override
    public void writeRaw(final char[] text, final int offset, final int length) throws XMLStreamException {
        this.mDelegate2.writeRaw(text, offset, length);
    }
    
    @Override
    public void writeSpace(final String text) throws XMLStreamException {
        this.mDelegate2.writeSpace(text);
    }
    
    @Override
    public void writeSpace(final char[] text, final int offset, final int length) throws XMLStreamException {
        this.mDelegate2.writeSpace(text, offset, length);
    }
    
    @Override
    public void writeStartDocument(final String version, final String encoding, final boolean standAlone) throws XMLStreamException {
        this.mDelegate2.writeStartDocument(version, encoding, standAlone);
    }
    
    @Override
    public void writeBinary(final byte[] value, final int from, final int length) throws XMLStreamException {
        this.mDelegate2.writeBinary(value, from, length);
    }
    
    @Override
    public void writeBinary(final Base64Variant v, final byte[] value, final int from, final int length) throws XMLStreamException {
        this.mDelegate2.writeBinary(v, value, from, length);
    }
    
    @Override
    public void writeBinaryAttribute(final String prefix, final String namespaceURI, final String localName, final byte[] value) throws XMLStreamException {
        this.mDelegate2.writeBinaryAttribute(prefix, namespaceURI, localName, value);
    }
    
    @Override
    public void writeBinaryAttribute(final Base64Variant v, final String prefix, final String namespaceURI, final String localName, final byte[] value) throws XMLStreamException {
        this.mDelegate2.writeBinaryAttribute(v, prefix, namespaceURI, localName, value);
    }
    
    @Override
    public void writeBoolean(final boolean value) throws XMLStreamException {
        this.mDelegate2.writeBoolean(value);
    }
    
    @Override
    public void writeBooleanAttribute(final String prefix, final String namespaceURI, final String localName, final boolean value) throws XMLStreamException {
        this.mDelegate2.writeBooleanAttribute(prefix, namespaceURI, localName, value);
    }
    
    @Override
    public void writeDecimal(final BigDecimal value) throws XMLStreamException {
        this.mDelegate2.writeDecimal(value);
    }
    
    @Override
    public void writeDecimalAttribute(final String prefix, final String namespaceURI, final String localName, final BigDecimal value) throws XMLStreamException {
        this.mDelegate2.writeDecimalAttribute(prefix, namespaceURI, localName, value);
    }
    
    @Override
    public void writeDouble(final double value) throws XMLStreamException {
        this.mDelegate2.writeDouble(value);
    }
    
    @Override
    public void writeDoubleArray(final double[] value, final int from, final int length) throws XMLStreamException {
        this.mDelegate2.writeDoubleArray(value, from, length);
    }
    
    @Override
    public void writeDoubleArrayAttribute(final String prefix, final String namespaceURI, final String localName, final double[] value) throws XMLStreamException {
        this.mDelegate2.writeDoubleArrayAttribute(prefix, namespaceURI, localName, value);
    }
    
    @Override
    public void writeDoubleAttribute(final String prefix, final String namespaceURI, final String localName, final double value) throws XMLStreamException {
        this.mDelegate2.writeDoubleAttribute(prefix, namespaceURI, localName, value);
    }
    
    @Override
    public void writeFloat(final float value) throws XMLStreamException {
        this.mDelegate2.writeFloat(value);
    }
    
    @Override
    public void writeFloatArray(final float[] value, final int from, final int length) throws XMLStreamException {
        this.mDelegate2.writeFloatArray(value, from, length);
    }
    
    @Override
    public void writeFloatArrayAttribute(final String prefix, final String namespaceURI, final String localName, final float[] value) throws XMLStreamException {
        this.mDelegate2.writeFloatArrayAttribute(prefix, namespaceURI, localName, value);
    }
    
    @Override
    public void writeFloatAttribute(final String prefix, final String namespaceURI, final String localName, final float value) throws XMLStreamException {
        this.mDelegate2.writeFloatAttribute(prefix, namespaceURI, localName, value);
    }
    
    @Override
    public void writeInt(final int value) throws XMLStreamException {
        this.mDelegate2.writeInt(value);
    }
    
    @Override
    public void writeIntArray(final int[] value, final int from, final int length) throws XMLStreamException {
        this.mDelegate2.writeIntArray(value, from, length);
    }
    
    @Override
    public void writeIntArrayAttribute(final String prefix, final String namespaceURI, final String localName, final int[] value) throws XMLStreamException {
        this.mDelegate2.writeIntArrayAttribute(prefix, namespaceURI, localName, value);
    }
    
    @Override
    public void writeIntAttribute(final String prefix, final String namespaceURI, final String localName, final int value) throws XMLStreamException {
        this.mDelegate2.writeIntAttribute(prefix, namespaceURI, localName, value);
    }
    
    @Override
    public void writeInteger(final BigInteger value) throws XMLStreamException {
        this.mDelegate2.writeInteger(value);
    }
    
    @Override
    public void writeIntegerAttribute(final String prefix, final String namespaceURI, final String localName, final BigInteger value) throws XMLStreamException {
        this.mDelegate2.writeIntegerAttribute(prefix, namespaceURI, localName, value);
    }
    
    @Override
    public void writeLong(final long value) throws XMLStreamException {
        this.mDelegate2.writeLong(value);
    }
    
    @Override
    public void writeLongArray(final long[] value, final int from, final int length) throws XMLStreamException {
        this.mDelegate2.writeLongArray(value, from, length);
    }
    
    @Override
    public void writeLongArrayAttribute(final String prefix, final String namespaceURI, final String localName, final long[] value) throws XMLStreamException {
        this.mDelegate2.writeLongArrayAttribute(prefix, namespaceURI, localName, value);
    }
    
    @Override
    public void writeLongAttribute(final String prefix, final String namespaceURI, final String localName, final long value) throws XMLStreamException {
        this.mDelegate2.writeLongAttribute(prefix, namespaceURI, localName, value);
    }
    
    @Override
    public void writeQName(final QName value) throws XMLStreamException {
        this.mDelegate2.writeQName(value);
    }
    
    @Override
    public void writeQNameAttribute(final String prefix, final String namespaceURI, final String localName, final QName value) throws XMLStreamException {
        this.mDelegate2.writeQNameAttribute(prefix, namespaceURI, localName, value);
    }
    
    @Override
    public ValidationProblemHandler setValidationProblemHandler(final ValidationProblemHandler h) {
        return this.mDelegate2.setValidationProblemHandler(h);
    }
    
    @Override
    public XMLValidator stopValidatingAgainst(final XMLValidationSchema schema) throws XMLStreamException {
        return this.mDelegate2.stopValidatingAgainst(schema);
    }
    
    @Override
    public XMLValidator stopValidatingAgainst(final XMLValidator validator) throws XMLStreamException {
        return this.mDelegate2.stopValidatingAgainst(validator);
    }
    
    @Override
    public XMLValidator validateAgainst(final XMLValidationSchema schema) throws XMLStreamException {
        return this.mDelegate2.validateAgainst(schema);
    }
}
