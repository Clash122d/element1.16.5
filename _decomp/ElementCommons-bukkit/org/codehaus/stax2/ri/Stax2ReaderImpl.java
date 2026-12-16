// 
// Decompiled by Procyon v0.6.0
// 

package org.codehaus.stax2.ri;

import javax.xml.stream.Location;
import org.codehaus.stax2.typed.TypedXMLStreamException;
import org.codehaus.stax2.typed.TypedArrayDecoder;
import org.codehaus.stax2.typed.Base64Variant;
import org.codehaus.stax2.typed.Base64Variants;
import javax.xml.namespace.QName;
import java.math.BigDecimal;
import java.math.BigInteger;
import org.codehaus.stax2.typed.TypedValueDecoder;
import org.codehaus.stax2.validation.ValidationProblemHandler;
import org.codehaus.stax2.validation.XMLValidator;
import org.codehaus.stax2.validation.XMLValidationSchema;
import org.codehaus.stax2.XMLStreamLocation2;
import org.codehaus.stax2.validation.DTDValidationSchema;
import javax.xml.namespace.NamespaceContext;
import java.io.IOException;
import java.io.Writer;
import javax.xml.stream.XMLStreamException;
import org.codehaus.stax2.ri.typed.ValueDecoderFactory;
import org.codehaus.stax2.LocationInfo;
import org.codehaus.stax2.DTDInfo;
import org.codehaus.stax2.AttributeInfo;
import org.codehaus.stax2.XMLStreamReader2;

public abstract class Stax2ReaderImpl implements XMLStreamReader2, AttributeInfo, DTDInfo, LocationInfo
{
    protected ValueDecoderFactory _decoderFactory;
    
    protected Stax2ReaderImpl() {
    }
    
    @Deprecated
    @Override
    public Object getFeature(final String name) {
        return null;
    }
    
    @Deprecated
    @Override
    public void setFeature(final String name, final Object value) {
    }
    
    @Override
    public boolean isPropertySupported(final String name) {
        return false;
    }
    
    @Override
    public boolean setProperty(final String name, final Object value) {
        return false;
    }
    
    @Override
    public void skipElement() throws XMLStreamException {
        if (this.getEventType() != 1) {
            this.throwNotStartElem();
        }
        int nesting = 1;
        while (true) {
            final int type = this.next();
            if (type == 1) {
                ++nesting;
            }
            else {
                if (type == 2 && --nesting == 0) {
                    break;
                }
                continue;
            }
        }
    }
    
    @Override
    public AttributeInfo getAttributeInfo() throws XMLStreamException {
        if (this.getEventType() != 1) {
            this.throwNotStartElem();
        }
        return this;
    }
    
    @Override
    public DTDInfo getDTDInfo() throws XMLStreamException {
        if (this.getEventType() != 11) {
            return null;
        }
        return this;
    }
    
    @Override
    public final LocationInfo getLocationInfo() {
        return this;
    }
    
    @Override
    public int getText(final Writer w, final boolean preserveContents) throws IOException, XMLStreamException {
        final char[] cbuf = this.getTextCharacters();
        final int start = this.getTextStart();
        final int len = this.getTextLength();
        if (len > 0) {
            w.write(cbuf, start, len);
        }
        return len;
    }
    
    @Override
    public abstract int getDepth();
    
    @Override
    public abstract boolean isEmptyElement() throws XMLStreamException;
    
    @Override
    public abstract NamespaceContext getNonTransientNamespaceContext();
    
    @Override
    public String getPrefixedName() {
        switch (this.getEventType()) {
            case 1:
            case 2: {
                final String prefix = this.getPrefix();
                final String ln = this.getLocalName();
                if (prefix == null) {
                    return ln;
                }
                final StringBuffer sb = new StringBuffer(ln.length() + 1 + prefix.length());
                sb.append(prefix);
                sb.append(':');
                sb.append(ln);
                return sb.toString();
            }
            case 9: {
                return this.getLocalName();
            }
            case 3: {
                return this.getPITarget();
            }
            case 11: {
                return this.getDTDRootName();
            }
            default: {
                throw new IllegalStateException("Current state not START_ELEMENT, END_ELEMENT, ENTITY_REFERENCE, PROCESSING_INSTRUCTION or DTD");
            }
        }
    }
    
    @Override
    public void closeCompletely() throws XMLStreamException {
        this.close();
    }
    
    @Override
    public int findAttributeIndex(final String nsURI, final String localName) {
        return -1;
    }
    
    @Override
    public int getIdAttributeIndex() {
        return -1;
    }
    
    @Override
    public int getNotationAttributeIndex() {
        return -1;
    }
    
    @Override
    public Object getProcessedDTD() {
        return null;
    }
    
    @Override
    public String getDTDRootName() {
        return null;
    }
    
    @Override
    public String getDTDPublicId() {
        return null;
    }
    
    @Override
    public String getDTDSystemId() {
        return null;
    }
    
    @Override
    public String getDTDInternalSubset() {
        return null;
    }
    
    @Override
    public DTDValidationSchema getProcessedDTDSchema() {
        return null;
    }
    
    @Override
    public long getStartingByteOffset() {
        return -1L;
    }
    
    @Override
    public long getStartingCharOffset() {
        return 0L;
    }
    
    @Override
    public long getEndingByteOffset() throws XMLStreamException {
        return -1L;
    }
    
    @Override
    public long getEndingCharOffset() throws XMLStreamException {
        return -1L;
    }
    
    @Override
    public abstract XMLStreamLocation2 getStartLocation();
    
    @Override
    public abstract XMLStreamLocation2 getCurrentLocation();
    
    @Override
    public abstract XMLStreamLocation2 getEndLocation() throws XMLStreamException;
    
    @Override
    public XMLValidator validateAgainst(final XMLValidationSchema schema) throws XMLStreamException {
        this.throwUnsupported();
        return null;
    }
    
    @Override
    public XMLValidator stopValidatingAgainst(final XMLValidationSchema schema) throws XMLStreamException {
        this.throwUnsupported();
        return null;
    }
    
    @Override
    public XMLValidator stopValidatingAgainst(final XMLValidator validator) throws XMLStreamException {
        this.throwUnsupported();
        return null;
    }
    
    @Override
    public abstract ValidationProblemHandler setValidationProblemHandler(final ValidationProblemHandler p0);
    
    @Override
    public boolean getElementAsBoolean() throws XMLStreamException {
        final ValueDecoderFactory.BooleanDecoder dec = this._decoderFactory().getBooleanDecoder();
        this.getElementAs(dec);
        return dec.getValue();
    }
    
    @Override
    public int getElementAsInt() throws XMLStreamException {
        final ValueDecoderFactory.IntDecoder dec = this._decoderFactory().getIntDecoder();
        this.getElementAs(dec);
        return dec.getValue();
    }
    
    @Override
    public long getElementAsLong() throws XMLStreamException {
        final ValueDecoderFactory.LongDecoder dec = this._decoderFactory().getLongDecoder();
        this.getElementAs(dec);
        return dec.getValue();
    }
    
    @Override
    public float getElementAsFloat() throws XMLStreamException {
        final ValueDecoderFactory.FloatDecoder dec = this._decoderFactory().getFloatDecoder();
        this.getElementAs(dec);
        return dec.getValue();
    }
    
    @Override
    public double getElementAsDouble() throws XMLStreamException {
        final ValueDecoderFactory.DoubleDecoder dec = this._decoderFactory().getDoubleDecoder();
        this.getElementAs(dec);
        return dec.getValue();
    }
    
    @Override
    public BigInteger getElementAsInteger() throws XMLStreamException {
        final ValueDecoderFactory.IntegerDecoder dec = this._decoderFactory().getIntegerDecoder();
        this.getElementAs(dec);
        return dec.getValue();
    }
    
    @Override
    public BigDecimal getElementAsDecimal() throws XMLStreamException {
        final ValueDecoderFactory.DecimalDecoder dec = this._decoderFactory().getDecimalDecoder();
        this.getElementAs(dec);
        return dec.getValue();
    }
    
    @Override
    public QName getElementAsQName() throws XMLStreamException {
        final ValueDecoderFactory.QNameDecoder dec = this._decoderFactory().getQNameDecoder(this.getNamespaceContext());
        this.getElementAs(dec);
        return dec.getValue();
    }
    
    @Override
    public byte[] getElementAsBinary() throws XMLStreamException {
        return this.getElementAsBinary(Base64Variants.getDefaultVariant());
    }
    
    @Override
    public abstract byte[] getElementAsBinary(final Base64Variant p0) throws XMLStreamException;
    
    @Override
    public void getElementAs(final TypedValueDecoder tvd) throws XMLStreamException {
        final String value = this.getElementText();
        try {
            tvd.decode(value);
        }
        catch (final IllegalArgumentException iae) {
            throw this._constructTypeException(iae, value);
        }
    }
    
    @Override
    public int readElementAsIntArray(final int[] value, final int from, final int length) throws XMLStreamException {
        return this.readElementAsArray(this._decoderFactory().getIntArrayDecoder(value, from, length));
    }
    
    @Override
    public int readElementAsLongArray(final long[] value, final int from, final int length) throws XMLStreamException {
        return this.readElementAsArray(this._decoderFactory().getLongArrayDecoder(value, from, length));
    }
    
    @Override
    public int readElementAsFloatArray(final float[] value, final int from, final int length) throws XMLStreamException {
        return this.readElementAsArray(this._decoderFactory().getFloatArrayDecoder(value, from, length));
    }
    
    @Override
    public int readElementAsDoubleArray(final double[] value, final int from, final int length) throws XMLStreamException {
        return this.readElementAsArray(this._decoderFactory().getDoubleArrayDecoder(value, from, length));
    }
    
    @Override
    public abstract int readElementAsArray(final TypedArrayDecoder p0) throws XMLStreamException;
    
    @Override
    public int readElementAsBinary(final byte[] resultBuffer, final int offset, final int maxLength) throws XMLStreamException {
        return this.readElementAsBinary(Base64Variants.getDefaultVariant(), resultBuffer, offset, maxLength);
    }
    
    public abstract int readElementAsBinary(final Base64Variant p0, final byte[] p1, final int p2, final int p3) throws XMLStreamException;
    
    @Override
    public abstract int getAttributeIndex(final String p0, final String p1);
    
    @Override
    public boolean getAttributeAsBoolean(final int index) throws XMLStreamException {
        final ValueDecoderFactory.BooleanDecoder dec = this._decoderFactory().getBooleanDecoder();
        this.getAttributeAs(index, dec);
        return dec.getValue();
    }
    
    @Override
    public int getAttributeAsInt(final int index) throws XMLStreamException {
        final ValueDecoderFactory.IntDecoder dec = this._decoderFactory().getIntDecoder();
        this.getAttributeAs(index, dec);
        return dec.getValue();
    }
    
    @Override
    public long getAttributeAsLong(final int index) throws XMLStreamException {
        final ValueDecoderFactory.LongDecoder dec = this._decoderFactory().getLongDecoder();
        this.getAttributeAs(index, dec);
        return dec.getValue();
    }
    
    @Override
    public float getAttributeAsFloat(final int index) throws XMLStreamException {
        final ValueDecoderFactory.FloatDecoder dec = this._decoderFactory().getFloatDecoder();
        this.getAttributeAs(index, dec);
        return dec.getValue();
    }
    
    @Override
    public double getAttributeAsDouble(final int index) throws XMLStreamException {
        final ValueDecoderFactory.DoubleDecoder dec = this._decoderFactory().getDoubleDecoder();
        this.getAttributeAs(index, dec);
        return dec.getValue();
    }
    
    @Override
    public BigInteger getAttributeAsInteger(final int index) throws XMLStreamException {
        final ValueDecoderFactory.IntegerDecoder dec = this._decoderFactory().getIntegerDecoder();
        this.getAttributeAs(index, dec);
        return dec.getValue();
    }
    
    @Override
    public BigDecimal getAttributeAsDecimal(final int index) throws XMLStreamException {
        final ValueDecoderFactory.DecimalDecoder dec = this._decoderFactory().getDecimalDecoder();
        this.getAttributeAs(index, dec);
        return dec.getValue();
    }
    
    @Override
    public QName getAttributeAsQName(final int index) throws XMLStreamException {
        final ValueDecoderFactory.QNameDecoder dec = this._decoderFactory().getQNameDecoder(this.getNamespaceContext());
        this.getAttributeAs(index, dec);
        return dec.getValue();
    }
    
    @Override
    public void getAttributeAs(final int index, final TypedValueDecoder tvd) throws XMLStreamException {
        final String value = this.getAttributeValue(index);
        try {
            tvd.decode(value);
        }
        catch (final IllegalArgumentException iae) {
            throw this._constructTypeException(iae, value);
        }
    }
    
    @Override
    public int[] getAttributeAsIntArray(final int index) throws XMLStreamException {
        final ValueDecoderFactory.IntArrayDecoder dec = this._decoderFactory().getIntArrayDecoder();
        this.getAttributeAsArray(index, dec);
        return dec.getValues();
    }
    
    @Override
    public long[] getAttributeAsLongArray(final int index) throws XMLStreamException {
        final ValueDecoderFactory.LongArrayDecoder dec = this._decoderFactory().getLongArrayDecoder();
        this.getAttributeAsArray(index, dec);
        return dec.getValues();
    }
    
    @Override
    public float[] getAttributeAsFloatArray(final int index) throws XMLStreamException {
        final ValueDecoderFactory.FloatArrayDecoder dec = this._decoderFactory().getFloatArrayDecoder();
        this.getAttributeAsArray(index, dec);
        return dec.getValues();
    }
    
    @Override
    public double[] getAttributeAsDoubleArray(final int index) throws XMLStreamException {
        final ValueDecoderFactory.DoubleArrayDecoder dec = this._decoderFactory().getDoubleArrayDecoder();
        this.getAttributeAsArray(index, dec);
        return dec.getValues();
    }
    
    @Override
    public abstract int getAttributeAsArray(final int p0, final TypedArrayDecoder p1) throws XMLStreamException;
    
    @Override
    public byte[] getAttributeAsBinary(final int index) throws XMLStreamException {
        return this.getAttributeAsBinary(Base64Variants.getDefaultVariant(), index);
    }
    
    public abstract byte[] getAttributeAsBinary(final Base64Variant p0, final int p1) throws XMLStreamException;
    
    protected ValueDecoderFactory _decoderFactory() {
        if (this._decoderFactory == null) {
            this._decoderFactory = new ValueDecoderFactory();
        }
        return this._decoderFactory;
    }
    
    protected TypedXMLStreamException _constructTypeException(final IllegalArgumentException iae, final String lexicalValue) {
        return new TypedXMLStreamException(lexicalValue, iae.getMessage(), this.getStartLocation(), iae);
    }
    
    protected void throwUnsupported() throws XMLStreamException {
        throw new XMLStreamException("Unsupported method");
    }
    
    protected void throwNotStartElem() {
        throw new IllegalStateException("Current state not START_ELEMENT");
    }
}
