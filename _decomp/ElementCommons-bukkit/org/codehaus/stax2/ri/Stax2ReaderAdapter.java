// 
// Decompiled by Procyon v0.6.0
// 

package org.codehaus.stax2.ri;

import org.codehaus.stax2.validation.ValidationProblemHandler;
import org.codehaus.stax2.validation.XMLValidator;
import org.codehaus.stax2.validation.XMLValidationSchema;
import org.codehaus.stax2.XMLStreamLocation2;
import org.codehaus.stax2.validation.DTDValidationSchema;
import javax.xml.namespace.NamespaceContext;
import java.io.IOException;
import java.io.Writer;
import javax.xml.stream.Location;
import org.codehaus.stax2.typed.TypedXMLStreamException;
import org.codehaus.stax2.typed.TypedArrayDecoder;
import org.codehaus.stax2.typed.Base64Variant;
import org.codehaus.stax2.typed.Base64Variants;
import javax.xml.namespace.QName;
import java.math.BigDecimal;
import java.math.BigInteger;
import org.codehaus.stax2.typed.TypedValueDecoder;
import javax.xml.stream.XMLStreamException;
import javax.xml.stream.XMLStreamReader;
import org.codehaus.stax2.ri.typed.StringBase64Decoder;
import org.codehaus.stax2.ri.typed.ValueDecoderFactory;
import org.codehaus.stax2.LocationInfo;
import org.codehaus.stax2.DTDInfo;
import org.codehaus.stax2.AttributeInfo;
import org.codehaus.stax2.XMLStreamReader2;
import javax.xml.stream.util.StreamReaderDelegate;

public class Stax2ReaderAdapter extends StreamReaderDelegate implements XMLStreamReader2, AttributeInfo, DTDInfo, LocationInfo
{
    static final int INT_SPACE = 32;
    private static final int MASK_GET_ELEMENT_TEXT = 4688;
    protected static final int MASK_TYPED_ACCESS_BINARY = 4178;
    protected ValueDecoderFactory _decoderFactory;
    protected StringBase64Decoder _base64Decoder;
    protected int _depth;
    protected String _typedContent;
    
    protected Stax2ReaderAdapter(final XMLStreamReader sr) {
        super(sr);
        this._base64Decoder = null;
        this._depth = 0;
    }
    
    public static XMLStreamReader2 wrapIfNecessary(final XMLStreamReader sr) {
        if (sr instanceof XMLStreamReader2) {
            return (XMLStreamReader2)sr;
        }
        return new Stax2ReaderAdapter(sr);
    }
    
    @Override
    public int next() throws XMLStreamException {
        if (this._typedContent != null) {
            this._typedContent = null;
            return 2;
        }
        final int type = super.next();
        if (type == 1) {
            ++this._depth;
        }
        else if (type == 2) {
            --this._depth;
        }
        return type;
    }
    
    @Override
    public String getElementText() throws XMLStreamException {
        final boolean hadStart = this.getEventType() == 1;
        final String text = super.getElementText();
        if (hadStart) {
            --this._depth;
        }
        return text;
    }
    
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
    public byte[] getElementAsBinary(final Base64Variant v) throws XMLStreamException {
        final Stax2Util.ByteAggregator aggr = this._base64Decoder().getByteAggregator();
        byte[] buffer = aggr.startAggregation();
        int offset = 0;
    Block_1:
        while (true) {
            offset = 0;
            int len = buffer.length;
            do {
                final int readCount = this.readElementAsBinary(buffer, offset, len, v);
                if (readCount < 1) {
                    break Block_1;
                }
                offset += readCount;
                len -= readCount;
            } while (len > 0);
            buffer = aggr.addFullBlock(buffer);
        }
        return aggr.aggregateAll(buffer, offset);
    }
    
    @Override
    public void getElementAs(final TypedValueDecoder tvd) throws XMLStreamException {
        String value = this.getElementText();
        value = Stax2Util.trimSpaces(value);
        try {
            if (value == null) {
                tvd.handleEmptyValue();
            }
            else {
                tvd.decode(value);
            }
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
    public int readElementAsArray(final TypedArrayDecoder tad) throws XMLStreamException {
        if (this._typedContent == null) {
            final int type = this.getEventType();
            if (type == 2) {
                return -1;
            }
            if (type != 1) {
                throw new IllegalStateException("First call to readElementAsArray() must be for a START_ELEMENT");
            }
            this._typedContent = this.getElementText();
        }
        final String input = this._typedContent;
        final int end = input.length();
        int ptr = 0;
        int count = 0;
        String value = null;
        try {
        Label_0152:
            while (ptr < end) {
                while (input.charAt(ptr) <= ' ') {
                    if (++ptr >= end) {
                        break Label_0152;
                    }
                }
                final int start = ptr;
                ++ptr;
                while (ptr < end && input.charAt(ptr) > ' ') {
                    ++ptr;
                }
                ++count;
                value = input.substring(start, ptr);
                ++ptr;
                if (tad.decodeValue(value)) {
                    break;
                }
            }
        }
        catch (final IllegalArgumentException iae) {
            final Location loc = this.getLocation();
            throw new TypedXMLStreamException(value, iae.getMessage(), loc, iae);
        }
        finally {
            final int len = end - ptr;
            this._typedContent = ((len < 1) ? null : input.substring(ptr));
        }
        return (count < 1) ? -1 : count;
    }
    
    @Override
    public int readElementAsBinary(final byte[] resultBuffer, final int offset, final int maxLength) throws XMLStreamException {
        return this.readElementAsBinary(resultBuffer, offset, maxLength, Base64Variants.getDefaultVariant());
    }
    
    @Override
    public int readElementAsBinary(final byte[] resultBuffer, int offset, int maxLength, final Base64Variant v) throws XMLStreamException {
        if (resultBuffer == null) {
            throw new IllegalArgumentException("resultBuffer is null");
        }
        if (offset < 0) {
            throw new IllegalArgumentException("Illegal offset (" + offset + "), must be [0, " + resultBuffer.length + "[");
        }
        if (maxLength >= 1 && offset + maxLength <= resultBuffer.length) {
            final StringBase64Decoder dec = this._base64Decoder();
            int type = this.getEventType();
            if ((1 << type & 0x1052) == 0x0) {
                if (type == 2) {
                    if (!dec.hasData()) {
                        return -1;
                    }
                }
                else {
                    this.throwNotStartElemOrTextual(type);
                }
            }
            if (type == 1) {
                while (true) {
                    type = this.next();
                    if (type == 2) {
                        return -1;
                    }
                    if (type == 5) {
                        continue;
                    }
                    if (type == 3) {
                        continue;
                    }
                    if ((1 << type & 0x1250) == 0x0) {
                        this.throwNotStartElemOrTextual(type);
                    }
                    dec.init(v, true, this.getText());
                    break;
                }
            }
            int totalCount = 0;
            while (true) {
                int count;
                try {
                    count = dec.decode(resultBuffer, offset, maxLength);
                }
                catch (final IllegalArgumentException iae) {
                    throw this._constructTypeException(iae, "");
                }
                offset += count;
                totalCount += count;
                maxLength -= count;
                if (maxLength < 1) {
                    break;
                }
                if (this.getEventType() == 2) {
                    break;
                }
                while (true) {
                    type = this.next();
                    if (type != 5 && type != 3) {
                        if (type == 6) {
                            continue;
                        }
                        break;
                    }
                }
                if (type == 2) {
                    final int left = dec.endOfContent();
                    if (left < 0) {
                        throw this._constructTypeException("Incomplete base64 triplet at the end of decoded content", "");
                    }
                    if (left > 0) {
                        continue;
                    }
                    break;
                }
                else {
                    if ((1 << type & 0x1250) == 0x0) {
                        this.throwNotStartElemOrTextual(type);
                    }
                    dec.init(v, false, this.getText());
                }
            }
            return (totalCount > 0) ? totalCount : -1;
        }
        if (maxLength == 0) {
            return 0;
        }
        throw new IllegalArgumentException("Illegal maxLength (" + maxLength + "), has to be positive number, and offset+maxLength can not exceed" + resultBuffer.length);
    }
    
    @Override
    public int getAttributeIndex(final String namespaceURI, final String localName) {
        return this.findAttributeIndex(namespaceURI, localName);
    }
    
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
        String value = this.getAttributeValue(index);
        value = Stax2Util.trimSpaces(value);
        try {
            if (value == null) {
                tvd.handleEmptyValue();
            }
            else {
                tvd.decode(value);
            }
        }
        catch (final IllegalArgumentException iae) {
            throw this._constructTypeException(iae, value);
        }
    }
    
    @Override
    public int[] getAttributeAsIntArray(final int index) throws XMLStreamException {
        final ValueDecoderFactory.IntArrayDecoder dec = this._decoderFactory().getIntArrayDecoder();
        this._getAttributeAsArray(dec, this.getAttributeValue(index));
        return dec.getValues();
    }
    
    @Override
    public long[] getAttributeAsLongArray(final int index) throws XMLStreamException {
        final ValueDecoderFactory.LongArrayDecoder dec = this._decoderFactory().getLongArrayDecoder();
        this._getAttributeAsArray(dec, this.getAttributeValue(index));
        return dec.getValues();
    }
    
    @Override
    public float[] getAttributeAsFloatArray(final int index) throws XMLStreamException {
        final ValueDecoderFactory.FloatArrayDecoder dec = this._decoderFactory().getFloatArrayDecoder();
        this._getAttributeAsArray(dec, this.getAttributeValue(index));
        return dec.getValues();
    }
    
    @Override
    public double[] getAttributeAsDoubleArray(final int index) throws XMLStreamException {
        final ValueDecoderFactory.DoubleArrayDecoder dec = this._decoderFactory().getDoubleArrayDecoder();
        this._getAttributeAsArray(dec, this.getAttributeValue(index));
        return dec.getValues();
    }
    
    @Override
    public int getAttributeAsArray(final int index, final TypedArrayDecoder tad) throws XMLStreamException {
        return this._getAttributeAsArray(tad, this.getAttributeValue(index));
    }
    
    protected int _getAttributeAsArray(final TypedArrayDecoder tad, final String attrValue) throws XMLStreamException {
        int ptr = 0;
        int start = 0;
        final int end = attrValue.length();
        String lexical = null;
        int count = 0;
        try {
        Label_0115:
            while (ptr < end) {
                while (attrValue.charAt(ptr) <= ' ') {
                    if (++ptr >= end) {
                        break Label_0115;
                    }
                }
                start = ptr;
                ++ptr;
                while (ptr < end && attrValue.charAt(ptr) > ' ') {
                    ++ptr;
                }
                final int tokenEnd = ptr;
                ++ptr;
                lexical = attrValue.substring(start, tokenEnd);
                ++count;
                if (tad.decodeValue(lexical) && !this.checkExpand(tad)) {
                    break;
                }
            }
        }
        catch (final IllegalArgumentException iae) {
            final Location loc = this.getLocation();
            throw new TypedXMLStreamException(lexical, iae.getMessage(), loc, iae);
        }
        return count;
    }
    
    private final boolean checkExpand(final TypedArrayDecoder tad) {
        if (tad instanceof ValueDecoderFactory.BaseArrayDecoder) {
            ((ValueDecoderFactory.BaseArrayDecoder)tad).expand();
            return true;
        }
        return false;
    }
    
    @Override
    public byte[] getAttributeAsBinary(final int index) throws XMLStreamException {
        return this.getAttributeAsBinary(index, Base64Variants.getDefaultVariant());
    }
    
    @Override
    public byte[] getAttributeAsBinary(final int index, final Base64Variant v) throws XMLStreamException {
        final String lexical = this.getAttributeValue(index);
        final StringBase64Decoder dec = this._base64Decoder();
        dec.init(v, true, lexical);
        try {
            return dec.decodeCompletely();
        }
        catch (final IllegalArgumentException iae) {
            throw new TypedXMLStreamException(lexical, iae.getMessage(), this.getLocation(), iae);
        }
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
            this.throwNotStartElem(this.getEventType());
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
            this.throwNotStartElem(this.getEventType());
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
    public int getDepth() {
        if (this.getEventType() == 2) {
            return this._depth + 1;
        }
        return this._depth;
    }
    
    @Override
    public boolean isEmptyElement() throws XMLStreamException {
        return false;
    }
    
    @Override
    public NamespaceContext getNonTransientNamespaceContext() {
        return null;
    }
    
    @Override
    public String getPrefixedName() {
        switch (this.getEventType()) {
            case 1:
            case 2: {
                final String prefix = this.getPrefix();
                final String ln = this.getLocalName();
                if (prefix == null || prefix.length() == 0) {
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
    public int findAttributeIndex(String nsURI, final String localName) {
        if ("".equals(nsURI)) {
            nsURI = null;
        }
        for (int i = 0, len = this.getAttributeCount(); i < len; ++i) {
            if (this.getAttributeLocalName(i).equals(localName)) {
                final String otherUri = this.getAttributeNamespace(i);
                if (nsURI == null) {
                    if (otherUri == null || otherUri.length() == 0) {
                        return i;
                    }
                }
                else if (nsURI.equals(otherUri)) {
                    return i;
                }
            }
        }
        return -1;
    }
    
    @Override
    public int getIdAttributeIndex() {
        for (int i = 0, len = this.getAttributeCount(); i < len; ++i) {
            if ("ID".equals(this.getAttributeType(i))) {
                return i;
            }
        }
        return -1;
    }
    
    @Override
    public int getNotationAttributeIndex() {
        for (int i = 0, len = this.getAttributeCount(); i < len; ++i) {
            if ("NOTATION".equals(this.getAttributeType(i))) {
                return i;
            }
        }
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
        if (this.getEventType() == 11) {
            return this.getText();
        }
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
    public XMLStreamLocation2 getStartLocation() {
        return this.getCurrentLocation();
    }
    
    @Override
    public XMLStreamLocation2 getCurrentLocation() {
        return new Stax2LocationAdapter(this.getLocation());
    }
    
    @Override
    public final XMLStreamLocation2 getEndLocation() throws XMLStreamException {
        return this.getCurrentLocation();
    }
    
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
    public ValidationProblemHandler setValidationProblemHandler(final ValidationProblemHandler h) {
        return null;
    }
    
    protected ValueDecoderFactory _decoderFactory() {
        if (this._decoderFactory == null) {
            this._decoderFactory = new ValueDecoderFactory();
        }
        return this._decoderFactory;
    }
    
    protected StringBase64Decoder _base64Decoder() {
        if (this._base64Decoder == null) {
            this._base64Decoder = new StringBase64Decoder();
        }
        return this._base64Decoder;
    }
    
    protected void throwUnsupported() throws XMLStreamException {
        throw new XMLStreamException("Unsupported method");
    }
    
    protected void throwNotStartElem(final int type) {
        throw new IllegalStateException("Current event (" + Stax2Util.eventTypeDesc(type) + ") not START_ELEMENT");
    }
    
    protected void throwNotStartElemOrTextual(final int type) {
        throw new IllegalStateException("Current event (" + Stax2Util.eventTypeDesc(type) + ") not START_ELEMENT, END_ELEMENT, CHARACTERS or CDATA");
    }
    
    protected TypedXMLStreamException _constructTypeException(final IllegalArgumentException iae, final String lexicalValue) {
        String msg = iae.getMessage();
        if (msg == null) {
            msg = "";
        }
        final Location loc = this.getStartLocation();
        if (loc == null) {
            return new TypedXMLStreamException(lexicalValue, msg, iae);
        }
        return new TypedXMLStreamException(lexicalValue, msg, loc, iae);
    }
    
    protected TypedXMLStreamException _constructTypeException(final String msg, final String lexicalValue) {
        final Location loc = this.getStartLocation();
        if (loc == null) {
            return new TypedXMLStreamException(lexicalValue, msg);
        }
        return new TypedXMLStreamException(lexicalValue, msg, loc);
    }
}
