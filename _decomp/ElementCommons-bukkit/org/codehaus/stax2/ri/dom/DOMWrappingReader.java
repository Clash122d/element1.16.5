// 
// Decompiled by Procyon v0.6.0
// 

package org.codehaus.stax2.ri.dom;

import java.util.ArrayList;
import java.util.Collections;
import org.codehaus.stax2.validation.ValidationProblemHandler;
import org.codehaus.stax2.validation.XMLValidator;
import org.codehaus.stax2.validation.XMLValidationSchema;
import org.codehaus.stax2.XMLStreamLocation2;
import org.codehaus.stax2.validation.DTDValidationSchema;
import org.w3c.dom.DocumentType;
import org.codehaus.stax2.ri.EmptyNamespaceContext;
import java.io.IOException;
import java.io.Writer;
import org.codehaus.stax2.typed.TypedXMLStreamException;
import org.codehaus.stax2.typed.TypedArrayDecoder;
import org.codehaus.stax2.typed.Base64Variant;
import org.codehaus.stax2.typed.Base64Variants;
import java.math.BigDecimal;
import java.math.BigInteger;
import org.codehaus.stax2.typed.TypedValueDecoder;
import org.codehaus.stax2.ri.SingletonIterator;
import org.codehaus.stax2.ri.EmptyIterator;
import java.util.Iterator;
import java.util.NoSuchElementException;
import org.w3c.dom.NamedNodeMap;
import org.w3c.dom.Element;
import javax.xml.namespace.QName;
import org.w3c.dom.Attr;
import javax.xml.stream.Location;
import javax.xml.stream.XMLStreamException;
import javax.xml.transform.dom.DOMSource;
import org.codehaus.stax2.ri.typed.StringBase64Decoder;
import org.codehaus.stax2.ri.typed.ValueDecoderFactory;
import java.util.List;
import org.codehaus.stax2.ri.Stax2Util;
import org.w3c.dom.Node;
import javax.xml.stream.XMLStreamConstants;
import javax.xml.namespace.NamespaceContext;
import org.codehaus.stax2.LocationInfo;
import org.codehaus.stax2.DTDInfo;
import org.codehaus.stax2.AttributeInfo;
import org.codehaus.stax2.XMLStreamReader2;

public abstract class DOMWrappingReader implements XMLStreamReader2, AttributeInfo, DTDInfo, LocationInfo, NamespaceContext, XMLStreamConstants
{
    protected static final int INT_SPACE = 32;
    private static final int MASK_GET_TEXT = 6768;
    private static final int MASK_GET_TEXT_XXX = 4208;
    private static final int MASK_GET_ELEMENT_TEXT = 4688;
    protected static final int MASK_TYPED_ACCESS_BINARY = 4178;
    protected static final int ERR_STATE_NOT_START_ELEM = 1;
    protected static final int ERR_STATE_NOT_ELEM = 2;
    protected static final int ERR_STATE_NOT_PI = 3;
    protected static final int ERR_STATE_NOT_TEXTUAL = 4;
    protected static final int ERR_STATE_NOT_TEXTUAL_XXX = 5;
    protected static final int ERR_STATE_NOT_TEXTUAL_OR_ELEM = 6;
    protected static final int ERR_STATE_NO_LOCALNAME = 7;
    protected final String _systemId;
    protected final Node _rootNode;
    protected final boolean _cfgNsAware;
    protected final boolean _coalescing;
    protected boolean _cfgInternNames;
    protected boolean _cfgInternNsURIs;
    protected int _currEvent;
    protected Node _currNode;
    protected int _depth;
    protected String _coalescedText;
    protected Stax2Util.TextBuffer _textBuffer;
    protected List<Node> _attrList;
    protected List<String> _nsDeclList;
    protected ValueDecoderFactory _decoderFactory;
    protected StringBase64Decoder _base64Decoder;
    
    protected DOMWrappingReader(final DOMSource src, final boolean nsAware, final boolean coalescing) throws XMLStreamException {
        this._cfgInternNames = false;
        this._cfgInternNsURIs = false;
        this._currEvent = 7;
        this._depth = 0;
        this._textBuffer = new Stax2Util.TextBuffer();
        this._attrList = null;
        this._nsDeclList = null;
        this._base64Decoder = null;
        final Node treeRoot = src.getNode();
        if (treeRoot == null) {
            throw new IllegalArgumentException("Can not pass null Node for constructing a DOM-based XMLStreamReader");
        }
        this._cfgNsAware = nsAware;
        this._coalescing = coalescing;
        this._systemId = src.getSystemId();
        switch (treeRoot.getNodeType()) {
            case 1:
            case 9:
            case 11: {
                final Node node = treeRoot;
                this._currNode = node;
                this._rootNode = node;
                return;
            }
            default: {
                throw new XMLStreamException("Can not create an XMLStreamReader for a DOM node of type " + treeRoot.getClass());
            }
        }
    }
    
    protected void setInternNames(final boolean state) {
        this._cfgInternNames = state;
    }
    
    protected void setInternNsURIs(final boolean state) {
        this._cfgInternNsURIs = state;
    }
    
    protected abstract void throwStreamException(final String p0, final Location p1) throws XMLStreamException;
    
    @Override
    public String getCharacterEncodingScheme() {
        return null;
    }
    
    @Override
    public String getEncoding() {
        return this.getCharacterEncodingScheme();
    }
    
    @Override
    public String getVersion() {
        return null;
    }
    
    @Override
    public boolean isStandalone() {
        return false;
    }
    
    @Override
    public boolean standaloneSet() {
        return false;
    }
    
    @Override
    public abstract Object getProperty(final String p0);
    
    @Override
    public abstract boolean isPropertySupported(final String p0);
    
    @Override
    public abstract boolean setProperty(final String p0, final Object p1);
    
    @Override
    public int getAttributeCount() {
        if (this._currEvent != 1) {
            this.reportWrongState(1);
        }
        if (this._attrList == null) {
            this._calcNsAndAttrLists(true);
        }
        return this._attrList.size();
    }
    
    @Override
    public String getAttributeLocalName(final int index) {
        if (this._currEvent != 1) {
            this.reportWrongState(1);
        }
        if (this._attrList == null) {
            this._calcNsAndAttrLists(true);
        }
        if (index >= this._attrList.size() || index < 0) {
            this.handleIllegalAttrIndex(index);
            return null;
        }
        final Attr attr = this._attrList.get(index);
        return this._internName(this._safeGetLocalName(attr));
    }
    
    @Override
    public QName getAttributeName(final int index) {
        if (this._currEvent != 1) {
            this.reportWrongState(1);
        }
        if (this._attrList == null) {
            this._calcNsAndAttrLists(true);
        }
        if (index >= this._attrList.size() || index < 0) {
            this.handleIllegalAttrIndex(index);
            return null;
        }
        final Attr attr = this._attrList.get(index);
        return this._constructQName(attr.getNamespaceURI(), this._safeGetLocalName(attr), attr.getPrefix());
    }
    
    @Override
    public String getAttributeNamespace(final int index) {
        if (this._currEvent != 1) {
            this.reportWrongState(1);
        }
        if (this._attrList == null) {
            this._calcNsAndAttrLists(true);
        }
        if (index >= this._attrList.size() || index < 0) {
            this.handleIllegalAttrIndex(index);
            return null;
        }
        final Attr attr = this._attrList.get(index);
        return this._internNsURI(attr.getNamespaceURI());
    }
    
    @Override
    public String getAttributePrefix(final int index) {
        if (this._currEvent != 1) {
            this.reportWrongState(1);
        }
        if (this._attrList == null) {
            this._calcNsAndAttrLists(true);
        }
        if (index >= this._attrList.size() || index < 0) {
            this.handleIllegalAttrIndex(index);
            return null;
        }
        final Attr attr = this._attrList.get(index);
        return this._internName(attr.getPrefix());
    }
    
    @Override
    public String getAttributeType(final int index) {
        if (this._currEvent != 1) {
            this.reportWrongState(1);
        }
        if (this._attrList == null) {
            this._calcNsAndAttrLists(true);
        }
        if (index >= this._attrList.size() || index < 0) {
            this.handleIllegalAttrIndex(index);
            return null;
        }
        return "CDATA";
    }
    
    @Override
    public String getAttributeValue(final int index) {
        if (this._currEvent != 1) {
            this.reportWrongState(1);
        }
        if (this._attrList == null) {
            this._calcNsAndAttrLists(true);
        }
        if (index >= this._attrList.size() || index < 0) {
            this.handleIllegalAttrIndex(index);
            return null;
        }
        final Attr attr = this._attrList.get(index);
        return attr.getValue();
    }
    
    @Override
    public String getAttributeValue(String nsURI, final String localName) {
        if (this._currEvent != 1) {
            this.reportWrongState(1);
        }
        final Element elem = (Element)this._currNode;
        final NamedNodeMap attrs = elem.getAttributes();
        if (nsURI != null && nsURI.length() == 0) {
            nsURI = null;
        }
        final Attr attr = (Attr)attrs.getNamedItemNS(nsURI, localName);
        return (attr == null) ? null : attr.getValue();
    }
    
    @Override
    public String getElementText() throws XMLStreamException {
        if (this._currEvent != 1) {
            this.reportParseProblem(1);
        }
        if (this._coalescing) {
            String text = null;
            while (true) {
                final int type = this.next();
                if (type == 2) {
                    break;
                }
                if (type == 5) {
                    continue;
                }
                if (type == 3) {
                    continue;
                }
                if ((1 << type & 0x1250) == 0x0) {
                    this.reportParseProblem(4);
                }
                if (text == null) {
                    text = this.getText();
                }
                else {
                    text += this.getText();
                }
            }
            return (text == null) ? "" : text;
        }
        this._textBuffer.reset();
        while (true) {
            final int type2 = this.next();
            if (type2 == 2) {
                break;
            }
            if (type2 == 5) {
                continue;
            }
            if (type2 == 3) {
                continue;
            }
            if ((1 << type2 & 0x1250) == 0x0) {
                this.reportParseProblem(4);
            }
            this._textBuffer.append(this.getText());
        }
        return this._textBuffer.get();
    }
    
    @Override
    public int getEventType() {
        return this._currEvent;
    }
    
    @Override
    public String getLocalName() {
        if (this._currEvent == 1 || this._currEvent == 2) {
            return this._internName(this._safeGetLocalName(this._currNode));
        }
        if (this._currEvent != 9) {
            this.reportWrongState(7);
        }
        return this._internName(this._currNode.getNodeName());
    }
    
    @Override
    public final Location getLocation() {
        return this.getStartLocation();
    }
    
    @Override
    public QName getName() {
        if (this._currEvent != 1 && this._currEvent != 2) {
            this.reportWrongState(1);
        }
        return this._constructQName(this._currNode.getNamespaceURI(), this._safeGetLocalName(this._currNode), this._currNode.getPrefix());
    }
    
    @Override
    public NamespaceContext getNamespaceContext() {
        return this;
    }
    
    @Override
    public int getNamespaceCount() {
        if (this._currEvent != 1 && this._currEvent != 2) {
            this.reportWrongState(2);
        }
        if (this._nsDeclList == null) {
            if (!this._cfgNsAware) {
                return 0;
            }
            this._calcNsAndAttrLists(this._currEvent == 1);
        }
        return this._nsDeclList.size() / 2;
    }
    
    @Override
    public String getNamespacePrefix(final int index) {
        if (this._currEvent != 1 && this._currEvent != 2) {
            this.reportWrongState(2);
        }
        if (this._nsDeclList == null) {
            if (!this._cfgNsAware) {
                this.handleIllegalNsIndex(index);
            }
            this._calcNsAndAttrLists(this._currEvent == 1);
        }
        if (index < 0 || index + index >= this._nsDeclList.size()) {
            this.handleIllegalNsIndex(index);
        }
        return this._nsDeclList.get(index + index);
    }
    
    @Override
    public String getNamespaceURI() {
        if (this._currEvent != 1 && this._currEvent != 2) {
            this.reportWrongState(2);
        }
        return this._internNsURI(this._currNode.getNamespaceURI());
    }
    
    @Override
    public String getNamespaceURI(final int index) {
        if (this._currEvent != 1 && this._currEvent != 2) {
            this.reportWrongState(2);
        }
        if (this._nsDeclList == null) {
            if (!this._cfgNsAware) {
                this.handleIllegalNsIndex(index);
            }
            this._calcNsAndAttrLists(this._currEvent == 1);
        }
        if (index < 0 || index + index >= this._nsDeclList.size()) {
            this.handleIllegalNsIndex(index);
        }
        return this._nsDeclList.get(index + index + 1);
    }
    
    @Override
    public String getPIData() {
        if (this._currEvent != 3) {
            this.reportWrongState(3);
        }
        return this._currNode.getNodeValue();
    }
    
    @Override
    public String getPITarget() {
        if (this._currEvent != 3) {
            this.reportWrongState(3);
        }
        return this._internName(this._currNode.getNodeName());
    }
    
    @Override
    public String getPrefix() {
        if (this._currEvent != 1 && this._currEvent != 2) {
            this.reportWrongState(2);
        }
        return this._internName(this._currNode.getPrefix());
    }
    
    @Override
    public String getText() {
        if (this._coalescedText != null) {
            return this._coalescedText;
        }
        if ((1 << this._currEvent & 0x1A70) == 0x0) {
            this.reportWrongState(4);
        }
        return this._currNode.getNodeValue();
    }
    
    @Override
    public char[] getTextCharacters() {
        final String text = this.getText();
        return text.toCharArray();
    }
    
    @Override
    public int getTextCharacters(final int sourceStart, final char[] target, final int targetStart, int len) {
        if ((1 << this._currEvent & 0x1070) == 0x0) {
            this.reportWrongState(5);
        }
        final String text = this.getText();
        if (len > text.length()) {
            len = text.length();
        }
        text.getChars(sourceStart, sourceStart + len, target, targetStart);
        return len;
    }
    
    @Override
    public int getTextLength() {
        if ((1 << this._currEvent & 0x1070) == 0x0) {
            this.reportWrongState(5);
        }
        return this.getText().length();
    }
    
    @Override
    public int getTextStart() {
        if ((1 << this._currEvent & 0x1070) == 0x0) {
            this.reportWrongState(5);
        }
        return 0;
    }
    
    @Override
    public boolean hasName() {
        return this._currEvent == 1 || this._currEvent == 2;
    }
    
    @Override
    public boolean hasNext() {
        return this._currEvent != 8;
    }
    
    @Override
    public boolean hasText() {
        return (1 << this._currEvent & 0x1A70) != 0x0;
    }
    
    @Override
    public boolean isAttributeSpecified(final int index) {
        if (this._currEvent != 1) {
            this.reportWrongState(1);
        }
        final Element elem = (Element)this._currNode;
        final Attr attr = (Attr)elem.getAttributes().item(index);
        if (attr == null) {
            this.handleIllegalAttrIndex(index);
            return false;
        }
        return attr.getSpecified();
    }
    
    @Override
    public boolean isCharacters() {
        return this._currEvent == 4;
    }
    
    @Override
    public boolean isEndElement() {
        return this._currEvent == 2;
    }
    
    @Override
    public boolean isStartElement() {
        return this._currEvent == 1;
    }
    
    @Override
    public boolean isWhiteSpace() {
        if (this._currEvent == 4 || this._currEvent == 12) {
            final String text = this.getText();
            for (int i = 0, len = text.length(); i < len; ++i) {
                if (text.charAt(i) > ' ') {
                    return false;
                }
            }
            return true;
        }
        return this._currEvent == 6;
    }
    
    @Override
    public void require(final int type, final String nsUri, final String localName) throws XMLStreamException {
        int curr = this._currEvent;
        if (curr != type) {
            if (curr == 12) {
                curr = 4;
            }
            else if (curr == 6) {
                curr = 4;
            }
        }
        if (type != curr) {
            this.throwStreamException("Required type " + Stax2Util.eventTypeDesc(type) + ", current type " + Stax2Util.eventTypeDesc(curr));
        }
        if (localName != null) {
            if (curr != 1 && curr != 2 && curr != 9) {
                this.throwStreamException("Required a non-null local name, but current token not a START_ELEMENT, END_ELEMENT or ENTITY_REFERENCE (was " + Stax2Util.eventTypeDesc(this._currEvent) + ")");
            }
            final String n = this.getLocalName();
            if (n != localName && !n.equals(localName)) {
                this.throwStreamException("Required local name '" + localName + "'; current local name '" + n + "'.");
            }
        }
        if (nsUri != null) {
            if (curr != 1 && curr != 2) {
                this.throwStreamException("Required non-null NS URI, but current token not a START_ELEMENT or END_ELEMENT (was " + Stax2Util.eventTypeDesc(curr) + ")");
            }
            final String uri = this.getNamespaceURI();
            if (nsUri.length() == 0) {
                if (uri != null && uri.length() > 0) {
                    this.throwStreamException("Required empty namespace, instead have '" + uri + "'.");
                }
            }
            else if (nsUri != uri && !nsUri.equals(uri)) {
                this.throwStreamException("Required namespace '" + nsUri + "'; have '" + uri + "'.");
            }
        }
    }
    
    @Override
    public int next() throws XMLStreamException {
        this._coalescedText = null;
        Label_0411: {
            switch (this._currEvent) {
                case 7: {
                    switch (this._currNode.getNodeType()) {
                        case 9:
                        case 11: {
                            this._currNode = this._currNode.getFirstChild();
                            if (this._currNode == null) {
                                return this._currEvent = 8;
                            }
                            break Label_0411;
                        }
                        case 1: {
                            return this._currEvent = 1;
                        }
                        default: {
                            throw new XMLStreamException("Internal error: unexpected DOM root node type " + this._currNode.getNodeType() + " for node '" + this._currNode + "'");
                        }
                    }
                    break;
                }
                case 8: {
                    throw new NoSuchElementException("Can not call next() after receiving END_DOCUMENT");
                }
                case 1: {
                    ++this._depth;
                    this._attrList = null;
                    final Node firstChild = this._currNode.getFirstChild();
                    if (firstChild == null) {
                        return this._currEvent = 2;
                    }
                    this._nsDeclList = null;
                    this._currNode = firstChild;
                    break Label_0411;
                }
                case 2: {
                    --this._depth;
                    this._attrList = null;
                    this._nsDeclList = null;
                    if (this._currNode == this._rootNode) {
                        return this._currEvent = 8;
                    }
                    break;
                }
            }
            final Node next = this._currNode.getNextSibling();
            if (next != null) {
                this._currNode = next;
            }
            else {
                this._currNode = this._currNode.getParentNode();
                final int type = this._currNode.getNodeType();
                if (type == 1) {
                    return this._currEvent = 2;
                }
                if (this._currNode != this._rootNode || (type != 9 && type != 11)) {
                    throw new XMLStreamException("Internal error: non-element parent node (" + type + ") that is not the initial root node");
                }
                return this._currEvent = 8;
            }
        }
        switch (this._currNode.getNodeType()) {
            case 4: {
                if (this._coalescing) {
                    this.coalesceText(12);
                    break;
                }
                this._currEvent = 12;
                break;
            }
            case 8: {
                this._currEvent = 5;
                break;
            }
            case 10: {
                this._currEvent = 11;
                break;
            }
            case 1: {
                this._currEvent = 1;
                break;
            }
            case 5: {
                this._currEvent = 9;
                break;
            }
            case 7: {
                this._currEvent = 3;
                break;
            }
            case 3: {
                if (this._coalescing) {
                    this.coalesceText(4);
                    break;
                }
                this._currEvent = 4;
                break;
            }
            case 2:
            case 6:
            case 12: {
                throw new XMLStreamException("Internal error: unexpected DOM node type " + this._currNode.getNodeType() + " (attr/entity/notation?), for node '" + this._currNode + "'");
            }
            default: {
                throw new XMLStreamException("Internal error: unrecognized DOM node type " + this._currNode.getNodeType() + ", for node '" + this._currNode + "'");
            }
        }
        return this._currEvent;
    }
    
    @Override
    public int nextTag() throws XMLStreamException {
        int next = 0;
    Label_0091:
        while (true) {
            next = this.next();
            switch (next) {
                case 3:
                case 5:
                case 6: {
                    continue;
                }
                case 4:
                case 12: {
                    if (this.isWhiteSpace()) {
                        continue;
                    }
                    this.throwStreamException("Received non-all-whitespace CHARACTERS or CDATA event in nextTag().");
                    break;
                }
                case 1:
                case 2: {
                    break Label_0091;
                }
            }
            this.throwStreamException("Received event " + Stax2Util.eventTypeDesc(next) + ", instead of START_ELEMENT or END_ELEMENT.");
        }
        return next;
    }
    
    @Override
    public void close() throws XMLStreamException {
    }
    
    @Override
    public String getNamespaceURI(final String prefix) {
        Node n = this._currNode;
        final boolean defaultNs = prefix == null || prefix.length() == 0;
        while (n != null) {
            final NamedNodeMap attrs = n.getAttributes();
            if (attrs != null) {
                for (int i = 0, len = attrs.getLength(); i < len; ++i) {
                    final Node attr = attrs.item(i);
                    final String thisPrefix = attr.getPrefix();
                    if (thisPrefix == null || thisPrefix.length() == 0) {
                        if (defaultNs && "xmlns".equals(attr.getLocalName())) {
                            return attr.getNodeValue();
                        }
                    }
                    else if (!defaultNs && "xmlns".equals(thisPrefix) && prefix.equals(attr.getLocalName())) {
                        return attr.getNodeValue();
                    }
                }
            }
            n = n.getParentNode();
        }
        return null;
    }
    
    @Override
    public String getPrefix(String namespaceURI) {
        Node n = this._currNode;
        if (namespaceURI == null) {
            namespaceURI = "";
        }
        while (n != null) {
            final NamedNodeMap attrs = n.getAttributes();
            for (int i = 0, len = attrs.getLength(); i < len; ++i) {
                final Node attr = attrs.item(i);
                final String thisPrefix = attr.getPrefix();
                if (thisPrefix == null || thisPrefix.length() == 0) {
                    if ("xmlns".equals(attr.getLocalName()) && namespaceURI.equals(attr.getNodeValue())) {
                        return "";
                    }
                }
                else if ("xmlns".equals(thisPrefix) && namespaceURI.equals(attr.getNodeValue())) {
                    return attr.getLocalName();
                }
            }
            n = n.getParentNode();
        }
        return null;
    }
    
    @Override
    public Iterator<String> getPrefixes(final String namespaceURI) {
        final String prefix = this.getPrefix(namespaceURI);
        if (prefix == null) {
            return EmptyIterator.getInstance();
        }
        return SingletonIterator.create(prefix);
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
        if (this._currEvent == 1) {
            final Node fc = this._currNode.getFirstChild();
            if (fc == null) {
                this._currEvent = 2;
                return -1;
            }
            this._coalescedText = this.coalesceTypedText(fc);
            this._currEvent = 4;
            this._currNode = this._currNode.getLastChild();
        }
        else {
            if (this._currEvent != 4 && this._currEvent != 12) {
                if (this._currEvent == 2) {
                    return -1;
                }
                this.reportWrongState(6);
            }
            if (this._coalescedText == null) {
                throw new IllegalStateException("First call to readElementAsArray() must be for a START_ELEMENT, not directly for a textual event");
            }
        }
        final String input = this._coalescedText;
        final int end = input.length();
        int ptr = 0;
        int count = 0;
        String value = null;
        try {
        Label_0219:
            while (ptr < end) {
                while (input.charAt(ptr) <= ' ') {
                    if (++ptr >= end) {
                        break Label_0219;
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
            this._coalescedText = ((len < 1) ? "" : input.substring(ptr));
        }
        if (count < 1) {
            this._currEvent = 2;
            this._currNode = this._currNode.getParentNode();
            return -1;
        }
        return count;
    }
    
    private String coalesceTypedText(final Node firstNode) throws XMLStreamException {
        this._textBuffer.reset();
        this._attrList = null;
        for (Node n = firstNode; n != null; n = n.getNextSibling()) {
            switch (n.getNodeType()) {
                case 1: {
                    this.throwStreamException("Element content can not contain child START_ELEMENT when using Typed Access methods");
                }
                case 3:
                case 4: {
                    this._textBuffer.append(n.getNodeValue());
                    break;
                }
                case 7:
                case 8: {
                    break;
                }
                default: {
                    this.throwStreamException("Unexpected DOM node type (" + n.getNodeType() + ") when trying to decode Typed content");
                    break;
                }
            }
        }
        return this._textBuffer.get();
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
            int type = this._currEvent;
            if ((1 << type & 0x1052) == 0x0) {
                if (type == 2) {
                    if (!dec.hasData()) {
                        return -1;
                    }
                }
                else {
                    this.reportWrongState(6);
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
                        this.reportParseProblem(4);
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
                if (this._currEvent == 2) {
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
                        this.reportParseProblem(4);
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
    public final void getAttributeAs(final int index, final TypedValueDecoder tvd) throws XMLStreamException {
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
            throw this._constructTypeException(iae, lexical);
        }
    }
    
    @Deprecated
    @Override
    public Object getFeature(final String name) {
        throw new IllegalArgumentException("Unrecognized feature \"" + name + "\"");
    }
    
    @Deprecated
    @Override
    public void setFeature(final String name, final Object value) {
        throw new IllegalArgumentException("Unrecognized feature \"" + name + "\"");
    }
    
    @Override
    public void skipElement() throws XMLStreamException {
        if (this._currEvent != 1) {
            this.reportWrongState(1);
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
        if (this._currEvent != 1) {
            this.reportWrongState(1);
        }
        return this;
    }
    
    @Override
    public int findAttributeIndex(String nsURI, final String localName) {
        if (this._currEvent != 1) {
            this.reportWrongState(1);
        }
        final Element elem = (Element)this._currNode;
        final NamedNodeMap attrs = elem.getAttributes();
        if (nsURI != null && nsURI.length() == 0) {
            nsURI = null;
        }
        for (int i = 0, len = attrs.getLength(); i < len; ++i) {
            final Node attr = attrs.item(i);
            final String ln = this._safeGetLocalName(attr);
            if (localName.equals(ln)) {
                final String thisUri = attr.getNamespaceURI();
                final boolean isEmpty = thisUri == null || thisUri.length() == 0;
                if (nsURI == null) {
                    if (isEmpty) {
                        return i;
                    }
                }
                else if (!isEmpty && nsURI.equals(thisUri)) {
                    return i;
                }
            }
        }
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
    public DTDInfo getDTDInfo() throws XMLStreamException {
        if (this._currEvent != 11) {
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
        final String text = this.getText();
        w.write(text);
        return text.length();
    }
    
    @Override
    public int getDepth() {
        return this._depth;
    }
    
    @Override
    public boolean isEmptyElement() throws XMLStreamException {
        return false;
    }
    
    @Override
    public NamespaceContext getNonTransientNamespaceContext() {
        return EmptyNamespaceContext.getInstance();
    }
    
    @Override
    public String getPrefixedName() {
        switch (this._currEvent) {
            case 1:
            case 2: {
                final String prefix = this._currNode.getPrefix();
                final String ln = this._safeGetLocalName(this._currNode);
                if (prefix == null) {
                    return this._internName(ln);
                }
                final StringBuffer sb = new StringBuffer(ln.length() + 1 + prefix.length());
                sb.append(prefix);
                sb.append(':');
                sb.append(ln);
                return this._internName(sb.toString());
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
                throw new IllegalStateException("Current state (" + Stax2Util.eventTypeDesc(this._currEvent) + ") not START_ELEMENT, END_ELEMENT, ENTITY_REFERENCE, PROCESSING_INSTRUCTION or DTD");
            }
        }
    }
    
    @Override
    public void closeCompletely() throws XMLStreamException {
    }
    
    @Override
    public Object getProcessedDTD() {
        return null;
    }
    
    @Override
    public String getDTDRootName() {
        if (this._currEvent == 11) {
            return this._internName(((DocumentType)this._currNode).getName());
        }
        return null;
    }
    
    @Override
    public String getDTDPublicId() {
        if (this._currEvent == 11) {
            return ((DocumentType)this._currNode).getPublicId();
        }
        return null;
    }
    
    @Override
    public String getDTDSystemId() {
        if (this._currEvent == 11) {
            return ((DocumentType)this._currNode).getSystemId();
        }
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
    public XMLStreamLocation2 getStartLocation() {
        return XMLStreamLocation2.NOT_AVAILABLE;
    }
    
    @Override
    public XMLStreamLocation2 getCurrentLocation() {
        return XMLStreamLocation2.NOT_AVAILABLE;
    }
    
    @Override
    public final XMLStreamLocation2 getEndLocation() throws XMLStreamException {
        return XMLStreamLocation2.NOT_AVAILABLE;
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
    
    protected void coalesceText(final int initialType) {
        this._textBuffer.reset();
        this._textBuffer.append(this._currNode.getNodeValue());
        Node n;
        while ((n = this._currNode.getNextSibling()) != null) {
            final int type = n.getNodeType();
            if (type != 3 && type != 4) {
                break;
            }
            this._currNode = n;
            this._textBuffer.append(this._currNode.getNodeValue());
        }
        this._coalescedText = this._textBuffer.get();
        this._currEvent = 4;
    }
    
    private QName _constructQName(final String uri, final String ln, final String prefix) {
        return new QName(this._internNsURI(uri), this._internName(ln), this._internName(prefix));
    }
    
    private void _calcNsAndAttrLists(final boolean attrsToo) {
        final NamedNodeMap attrsIn = this._currNode.getAttributes();
        final int len = attrsIn.getLength();
        if (len == 0) {
            this._attrList = Collections.emptyList();
            this._nsDeclList = Collections.emptyList();
            return;
        }
        if (!this._cfgNsAware) {
            this._attrList = new ArrayList<Node>(len);
            for (int i = 0; i < len; ++i) {
                this._attrList.add(attrsIn.item(i));
            }
            this._nsDeclList = Collections.emptyList();
            return;
        }
        ArrayList<Node> attrsOut = null;
        ArrayList<String> nsOut = null;
        for (int j = 0; j < len; ++j) {
            final Node attr = attrsIn.item(j);
            String prefix = attr.getPrefix();
            if (prefix == null || prefix.length() == 0) {
                if (!"xmlns".equals(attr.getLocalName())) {
                    if (attrsToo) {
                        if (attrsOut == null) {
                            attrsOut = new ArrayList<Node>(len - j);
                        }
                        attrsOut.add(attr);
                    }
                    continue;
                }
                else {
                    prefix = null;
                }
            }
            else if (!"xmlns".equals(prefix)) {
                if (attrsToo) {
                    if (attrsOut == null) {
                        attrsOut = new ArrayList<Node>(len - j);
                    }
                    attrsOut.add(attr);
                }
                continue;
            }
            else {
                prefix = attr.getLocalName();
            }
            if (nsOut == null) {
                nsOut = new ArrayList<String>((len - j) * 2);
            }
            nsOut.add(this._internName(prefix));
            nsOut.add(this._internNsURI(attr.getNodeValue()));
        }
        this._attrList = ((attrsOut == null) ? Collections.emptyList() : attrsOut);
        this._nsDeclList = ((nsOut == null) ? Collections.emptyList() : nsOut);
    }
    
    private void handleIllegalAttrIndex(final int index) {
        final Element elem = (Element)this._currNode;
        final NamedNodeMap attrs = elem.getAttributes();
        final int len = attrs.getLength();
        final String msg = "Illegal attribute index " + index + "; element <" + elem.getNodeName() + "> has " + ((len == 0) ? "no" : String.valueOf(len)) + " attributes";
        throw new IllegalArgumentException(msg);
    }
    
    private void handleIllegalNsIndex(final int index) {
        final String msg = "Illegal namespace declaration index " + index + " (has " + this.getNamespaceCount() + " ns declarations)";
        throw new IllegalArgumentException(msg);
    }
    
    private String _safeGetLocalName(final Node n) {
        String ln = n.getLocalName();
        if (ln == null) {
            ln = n.getNodeName();
        }
        return ln;
    }
    
    protected void reportWrongState(final int errorType) {
        throw new IllegalStateException(this.findErrorDesc(errorType, this._currEvent));
    }
    
    protected void reportParseProblem(final int errorType) throws XMLStreamException {
        this.throwStreamException(this.findErrorDesc(errorType, this._currEvent));
    }
    
    protected void throwStreamException(final String msg) throws XMLStreamException {
        this.throwStreamException(msg, this.getErrorLocation());
    }
    
    protected Location getErrorLocation() {
        Location loc = this.getCurrentLocation();
        if (loc == null) {
            loc = this.getLocation();
        }
        return loc;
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
        return new TypedXMLStreamException(lexicalValue, msg, loc);
    }
    
    protected TypedXMLStreamException _constructTypeException(final String msg, final String lexicalValue) {
        final Location loc = this.getStartLocation();
        if (loc == null) {
            return new TypedXMLStreamException(lexicalValue, msg);
        }
        return new TypedXMLStreamException(lexicalValue, msg, loc);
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
    
    protected String findErrorDesc(final int errorType, final int currEvent) {
        final String evtDesc = Stax2Util.eventTypeDesc(currEvent);
        switch (errorType) {
            case 1: {
                return "Current event " + evtDesc + ", needs to be START_ELEMENT";
            }
            case 2: {
                return "Current event " + evtDesc + ", needs to be START_ELEMENT or END_ELEMENT";
            }
            case 7: {
                return "Current event (" + evtDesc + ") has no local name";
            }
            case 3: {
                return "Current event (" + evtDesc + ") needs to be PROCESSING_INSTRUCTION";
            }
            case 4: {
                return "Current event (" + evtDesc + ") not a textual event";
            }
            case 6: {
                return "Current event (" + evtDesc + " not START_ELEMENT, END_ELEMENT, CHARACTERS or CDATA";
            }
            case 5: {
                return "Current event " + evtDesc + ", needs to be one of CHARACTERS, CDATA, SPACE or COMMENT";
            }
            default: {
                return "Internal error (unrecognized error type: " + errorType + ")";
            }
        }
    }
    
    protected String _internName(final String name) {
        if (name == null) {
            return "";
        }
        return this._cfgInternNames ? name.intern() : name;
    }
    
    protected String _internNsURI(final String uri) {
        if (uri == null) {
            return "";
        }
        return this._cfgInternNsURIs ? uri.intern() : uri;
    }
}
