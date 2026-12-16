// 
// Decompiled by Procyon v0.6.0
// 

package org.codehaus.stax2.util;

import org.codehaus.stax2.typed.TypedArrayDecoder;
import org.codehaus.stax2.typed.Base64Variant;
import org.codehaus.stax2.typed.TypedValueDecoder;
import javax.xml.namespace.QName;
import java.math.BigInteger;
import java.math.BigDecimal;
import org.codehaus.stax2.validation.XMLValidator;
import org.codehaus.stax2.validation.XMLValidationSchema;
import org.codehaus.stax2.validation.ValidationProblemHandler;
import java.io.IOException;
import java.io.Writer;
import javax.xml.namespace.NamespaceContext;
import org.codehaus.stax2.LocationInfo;
import org.codehaus.stax2.DTDInfo;
import org.codehaus.stax2.AttributeInfo;
import javax.xml.stream.XMLStreamException;
import javax.xml.stream.XMLStreamReader;
import org.codehaus.stax2.XMLStreamReader2;
import javax.xml.stream.util.StreamReaderDelegate;

public class StreamReader2Delegate extends StreamReaderDelegate implements XMLStreamReader2
{
    protected XMLStreamReader2 _delegate2;
    
    public StreamReader2Delegate(final XMLStreamReader2 sr) {
        super(sr);
        this._delegate2 = sr;
    }
    
    @Override
    public void setParent(final XMLStreamReader pr) {
        super.setParent(pr);
        this._delegate2 = (XMLStreamReader2)pr;
    }
    
    @Override
    public void closeCompletely() throws XMLStreamException {
        this._delegate2.closeCompletely();
    }
    
    @Override
    public AttributeInfo getAttributeInfo() throws XMLStreamException {
        return this._delegate2.getAttributeInfo();
    }
    
    @Override
    public DTDInfo getDTDInfo() throws XMLStreamException {
        return this._delegate2.getDTDInfo();
    }
    
    @Override
    public int getDepth() {
        return this._delegate2.getDepth();
    }
    
    @Override
    public Object getFeature(final String name) {
        return this._delegate2.getFeature(name);
    }
    
    @Override
    public LocationInfo getLocationInfo() {
        return this._delegate2.getLocationInfo();
    }
    
    @Override
    public NamespaceContext getNonTransientNamespaceContext() {
        return this._delegate2.getNonTransientNamespaceContext();
    }
    
    @Override
    public String getPrefixedName() {
        return this._delegate2.getPrefixedName();
    }
    
    @Override
    public int getText(final Writer w, final boolean preserveContents) throws IOException, XMLStreamException {
        return this._delegate2.getText(w, preserveContents);
    }
    
    @Override
    public boolean isEmptyElement() throws XMLStreamException {
        return this._delegate2.isEmptyElement();
    }
    
    @Override
    public boolean isPropertySupported(final String name) {
        return this._delegate2.isPropertySupported(name);
    }
    
    @Override
    public void setFeature(final String name, final Object value) {
        this._delegate2.setFeature(name, value);
    }
    
    @Override
    public boolean setProperty(final String name, final Object value) {
        return this._delegate2.setProperty(name, value);
    }
    
    @Override
    public void skipElement() throws XMLStreamException {
        this._delegate2.skipElement();
    }
    
    @Override
    public ValidationProblemHandler setValidationProblemHandler(final ValidationProblemHandler h) {
        return this._delegate2.setValidationProblemHandler(h);
    }
    
    @Override
    public XMLValidator stopValidatingAgainst(final XMLValidationSchema schema) throws XMLStreamException {
        return this._delegate2.stopValidatingAgainst(schema);
    }
    
    @Override
    public XMLValidator stopValidatingAgainst(final XMLValidator validator) throws XMLStreamException {
        return this._delegate2.stopValidatingAgainst(validator);
    }
    
    @Override
    public XMLValidator validateAgainst(final XMLValidationSchema schema) throws XMLStreamException {
        return this._delegate2.validateAgainst(schema);
    }
    
    @Override
    public int getAttributeIndex(final String namespaceURI, final String localName) {
        return this._delegate2.getAttributeIndex(namespaceURI, localName);
    }
    
    @Override
    public boolean getAttributeAsBoolean(final int index) throws XMLStreamException {
        return this._delegate2.getAttributeAsBoolean(index);
    }
    
    @Override
    public BigDecimal getAttributeAsDecimal(final int index) throws XMLStreamException {
        return this._delegate2.getAttributeAsDecimal(index);
    }
    
    @Override
    public double getAttributeAsDouble(final int index) throws XMLStreamException {
        return this._delegate2.getAttributeAsDouble(index);
    }
    
    @Override
    public float getAttributeAsFloat(final int index) throws XMLStreamException {
        return this._delegate2.getAttributeAsFloat(index);
    }
    
    @Override
    public int getAttributeAsInt(final int index) throws XMLStreamException {
        return this._delegate2.getAttributeAsInt(index);
    }
    
    @Override
    public BigInteger getAttributeAsInteger(final int index) throws XMLStreamException {
        return this._delegate2.getAttributeAsInteger(index);
    }
    
    @Override
    public long getAttributeAsLong(final int index) throws XMLStreamException {
        return this._delegate2.getAttributeAsLong(index);
    }
    
    @Override
    public QName getAttributeAsQName(final int index) throws XMLStreamException {
        return this._delegate2.getAttributeAsQName(index);
    }
    
    @Override
    public int[] getAttributeAsIntArray(final int index) throws XMLStreamException {
        return this._delegate2.getAttributeAsIntArray(index);
    }
    
    @Override
    public long[] getAttributeAsLongArray(final int index) throws XMLStreamException {
        return this._delegate2.getAttributeAsLongArray(index);
    }
    
    @Override
    public float[] getAttributeAsFloatArray(final int index) throws XMLStreamException {
        return this._delegate2.getAttributeAsFloatArray(index);
    }
    
    @Override
    public double[] getAttributeAsDoubleArray(final int index) throws XMLStreamException {
        return this._delegate2.getAttributeAsDoubleArray(index);
    }
    
    @Override
    public void getElementAs(final TypedValueDecoder tvd) throws XMLStreamException {
        this._delegate2.getElementAs(tvd);
    }
    
    @Override
    public boolean getElementAsBoolean() throws XMLStreamException {
        return this._delegate2.getElementAsBoolean();
    }
    
    @Override
    public BigDecimal getElementAsDecimal() throws XMLStreamException {
        return this._delegate2.getElementAsDecimal();
    }
    
    @Override
    public double getElementAsDouble() throws XMLStreamException {
        return this._delegate2.getElementAsDouble();
    }
    
    @Override
    public float getElementAsFloat() throws XMLStreamException {
        return this._delegate2.getElementAsFloat();
    }
    
    @Override
    public int getElementAsInt() throws XMLStreamException {
        return this._delegate2.getElementAsInt();
    }
    
    @Override
    public BigInteger getElementAsInteger() throws XMLStreamException {
        return this._delegate2.getElementAsInteger();
    }
    
    @Override
    public long getElementAsLong() throws XMLStreamException {
        return this._delegate2.getElementAsLong();
    }
    
    @Override
    public QName getElementAsQName() throws XMLStreamException {
        return this._delegate2.getElementAsQName();
    }
    
    @Override
    public byte[] getElementAsBinary() throws XMLStreamException {
        return this._delegate2.getElementAsBinary();
    }
    
    @Override
    public byte[] getElementAsBinary(final Base64Variant v) throws XMLStreamException {
        return this._delegate2.getElementAsBinary(v);
    }
    
    @Override
    public void getAttributeAs(final int index, final TypedValueDecoder tvd) throws XMLStreamException {
        this._delegate2.getAttributeAs(index, tvd);
    }
    
    @Override
    public int getAttributeAsArray(final int index, final TypedArrayDecoder tad) throws XMLStreamException {
        return this._delegate2.getAttributeAsArray(index, tad);
    }
    
    @Override
    public byte[] getAttributeAsBinary(final int index) throws XMLStreamException {
        return this._delegate2.getAttributeAsBinary(index);
    }
    
    @Override
    public byte[] getAttributeAsBinary(final int index, final Base64Variant v) throws XMLStreamException {
        return this._delegate2.getAttributeAsBinary(index, v);
    }
    
    @Override
    public int readElementAsDoubleArray(final double[] value, final int from, final int length) throws XMLStreamException {
        return this._delegate2.readElementAsDoubleArray(value, from, length);
    }
    
    @Override
    public int readElementAsFloatArray(final float[] value, final int from, final int length) throws XMLStreamException {
        return this._delegate2.readElementAsFloatArray(value, from, length);
    }
    
    @Override
    public int readElementAsIntArray(final int[] value, final int from, final int length) throws XMLStreamException {
        return this._delegate2.readElementAsIntArray(value, from, length);
    }
    
    @Override
    public int readElementAsLongArray(final long[] value, final int from, final int length) throws XMLStreamException {
        return this._delegate2.readElementAsLongArray(value, from, length);
    }
    
    @Override
    public int readElementAsArray(final TypedArrayDecoder tad) throws XMLStreamException {
        return this._delegate2.readElementAsArray(tad);
    }
    
    @Override
    public int readElementAsBinary(final byte[] resultBuffer, final int offset, final int maxLength) throws XMLStreamException {
        return this._delegate2.readElementAsBinary(resultBuffer, offset, maxLength);
    }
    
    @Override
    public int readElementAsBinary(final byte[] resultBuffer, final int offset, final int maxLength, final Base64Variant v) throws XMLStreamException {
        return this._delegate2.readElementAsBinary(resultBuffer, offset, maxLength, v);
    }
}
