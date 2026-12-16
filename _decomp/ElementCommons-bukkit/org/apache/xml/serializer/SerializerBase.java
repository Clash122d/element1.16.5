// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.serializer;

import java.util.Set;
import org.apache.xml.serializer.dom3.DOM3SerializerImpl;
import org.xml.sax.SAXParseException;
import org.w3c.dom.Node;
import org.apache.xml.serializer.utils.Utils;
import java.io.IOException;
import org.xml.sax.ContentHandler;
import org.xml.sax.Locator;
import org.xml.sax.SAXException;
import org.xml.sax.Attributes;
import java.util.HashMap;
import java.util.Hashtable;
import java.io.Writer;
import javax.xml.transform.SourceLocator;
import javax.xml.transform.Transformer;

public abstract class SerializerBase implements SerializationHandler, SerializerConstants
{
    public static final String PKG_NAME;
    public static final String PKG_PATH;
    protected boolean m_needToCallStartDocument;
    protected boolean m_cdataTagOpen;
    protected AttributesImplSerializer m_attributes;
    protected boolean m_inEntityRef;
    protected boolean m_inExternalDTD;
    protected String m_doctypeSystem;
    protected String m_doctypePublic;
    boolean m_needToOutputDocTypeDecl;
    protected boolean m_shouldNotWriteXMLHeader;
    private String m_standalone;
    protected boolean m_standaloneWasSpecified;
    protected boolean m_doIndent;
    protected int m_indentAmount;
    protected String m_version;
    protected String m_mediatype;
    private Transformer m_transformer;
    protected NamespaceMappings m_prefixMap;
    protected SerializerTrace m_tracer;
    protected SourceLocator m_sourceLocator;
    protected Writer m_writer;
    protected ElemContext m_elemContext;
    protected char[] m_charsBuff;
    protected char[] m_attrBuff;
    protected String m_StringOfCDATASections;
    boolean m_docIsEmpty;
    protected Hashtable m_CdataElems;
    private HashMap m_OutputProps;
    private HashMap m_OutputPropsDefault;
    
    SerializerBase() {
        this.m_needToCallStartDocument = true;
        this.m_cdataTagOpen = false;
        this.m_attributes = new AttributesImplSerializer();
        this.m_inEntityRef = false;
        this.m_inExternalDTD = false;
        this.m_needToOutputDocTypeDecl = true;
        this.m_shouldNotWriteXMLHeader = false;
        this.m_standaloneWasSpecified = false;
        this.m_doIndent = false;
        this.m_indentAmount = 0;
        this.m_version = null;
        this.m_writer = null;
        this.m_elemContext = new ElemContext();
        this.m_charsBuff = new char[60];
        this.m_attrBuff = new char[30];
        this.m_StringOfCDATASections = null;
        this.m_docIsEmpty = true;
        this.m_CdataElems = null;
    }
    
    protected void fireEndElem(final String name) throws SAXException {
        if (this.m_tracer != null) {
            this.flushMyWriter();
            this.m_tracer.fireGenerateEvent(4, name, (Attributes)null);
        }
    }
    
    protected void fireCharEvent(final char[] chars, final int start, final int length) throws SAXException {
        if (this.m_tracer != null) {
            this.flushMyWriter();
            this.m_tracer.fireGenerateEvent(5, chars, start, length);
        }
    }
    
    public void comment(final String data) throws SAXException {
        this.m_docIsEmpty = false;
        final int length = data.length();
        if (length > this.m_charsBuff.length) {
            this.m_charsBuff = new char[length * 2 + 1];
        }
        data.getChars(0, length, this.m_charsBuff, 0);
        this.comment(this.m_charsBuff, 0, length);
    }
    
    protected String patchName(final String qname) {
        final int lastColon = qname.lastIndexOf(58);
        if (lastColon > 0) {
            final int firstColon = qname.indexOf(58);
            final String prefix = qname.substring(0, firstColon);
            final String localName = qname.substring(lastColon + 1);
            final String uri = this.m_prefixMap.lookupNamespace(prefix);
            if (uri != null && uri.length() == 0) {
                return localName;
            }
            if (firstColon != lastColon) {
                return prefix + ':' + localName;
            }
        }
        return qname;
    }
    
    protected static String getLocalName(final String qname) {
        final int col = qname.lastIndexOf(58);
        return (col > 0) ? qname.substring(col + 1) : qname;
    }
    
    public void setDocumentLocator(final Locator locator) {
    }
    
    public void addAttribute(final String uri, final String localName, final String rawName, final String type, final String value, final boolean XSLAttribute) throws SAXException {
        if (this.m_elemContext.m_startTagOpen) {
            this.addAttributeAlways(uri, localName, rawName, type, value, XSLAttribute);
        }
    }
    
    public boolean addAttributeAlways(final String uri, final String localName, final String rawName, final String type, final String value, final boolean XSLAttribute) {
        int index;
        if (localName == null || uri == null || uri.length() == 0) {
            index = this.m_attributes.getIndex(rawName);
        }
        else {
            index = this.m_attributes.getIndex(uri, localName);
        }
        boolean was_added;
        if (index >= 0) {
            this.m_attributes.setValue(index, value);
            was_added = false;
        }
        else {
            this.m_attributes.addAttribute(uri, localName, rawName, type, value);
            was_added = true;
        }
        return was_added;
    }
    
    public void addAttribute(final String name, final String value) {
        if (this.m_elemContext.m_startTagOpen) {
            final String patchedName = this.patchName(name);
            final String localName = getLocalName(patchedName);
            final String uri = this.getNamespaceURI(patchedName, false);
            this.addAttributeAlways(uri, localName, patchedName, "CDATA", value, false);
        }
    }
    
    public void addXSLAttribute(final String name, final String value, final String uri) {
        if (this.m_elemContext.m_startTagOpen) {
            final String patchedName = this.patchName(name);
            final String localName = getLocalName(patchedName);
            this.addAttributeAlways(uri, localName, patchedName, "CDATA", value, true);
        }
    }
    
    public void addAttributes(final Attributes atts) throws SAXException {
        for (int nAtts = atts.getLength(), i = 0; i < nAtts; ++i) {
            String uri = atts.getURI(i);
            if (null == uri) {
                uri = "";
            }
            this.addAttributeAlways(uri, atts.getLocalName(i), atts.getQName(i), atts.getType(i), atts.getValue(i), false);
        }
    }
    
    public ContentHandler asContentHandler() throws IOException {
        return this;
    }
    
    public void endEntity(final String name) throws SAXException {
        if (name.equals("[dtd]")) {
            this.m_inExternalDTD = false;
        }
        this.m_inEntityRef = false;
        if (this.m_tracer != null) {
            this.fireEndEntity(name);
        }
    }
    
    public void close() {
    }
    
    protected void initCDATA() {
    }
    
    public String getEncoding() {
        return this.getOutputProperty("encoding");
    }
    
    public void setEncoding(final String encoding) {
        this.setOutputProperty("encoding", encoding);
    }
    
    public void setOmitXMLDeclaration(final boolean b) {
        final String val = b ? "yes" : "no";
        this.setOutputProperty("omit-xml-declaration", val);
    }
    
    public boolean getOmitXMLDeclaration() {
        return this.m_shouldNotWriteXMLHeader;
    }
    
    public String getDoctypePublic() {
        return this.m_doctypePublic;
    }
    
    public void setDoctypePublic(final String doctypePublic) {
        this.setOutputProperty("doctype-public", doctypePublic);
    }
    
    public String getDoctypeSystem() {
        return this.m_doctypeSystem;
    }
    
    public void setDoctypeSystem(final String doctypeSystem) {
        this.setOutputProperty("doctype-system", doctypeSystem);
    }
    
    public void setDoctype(final String doctypeSystem, final String doctypePublic) {
        this.setOutputProperty("doctype-system", doctypeSystem);
        this.setOutputProperty("doctype-public", doctypePublic);
    }
    
    public void setStandalone(final String standalone) {
        this.setOutputProperty("standalone", standalone);
    }
    
    protected void setStandaloneInternal(final String standalone) {
        if ("yes".equals(standalone)) {
            this.m_standalone = "yes";
        }
        else {
            this.m_standalone = "no";
        }
    }
    
    public String getStandalone() {
        return this.m_standalone;
    }
    
    public boolean getIndent() {
        return this.m_doIndent;
    }
    
    public String getMediaType() {
        return this.m_mediatype;
    }
    
    public String getVersion() {
        return this.m_version;
    }
    
    public void setVersion(final String version) {
        this.setOutputProperty("version", version);
    }
    
    public void setMediaType(final String mediaType) {
        this.setOutputProperty("media-type", mediaType);
    }
    
    public int getIndentAmount() {
        return this.m_indentAmount;
    }
    
    public void setIndentAmount(final int m_indentAmount) {
        this.m_indentAmount = m_indentAmount;
    }
    
    public void setIndent(final boolean doIndent) {
        final String val = doIndent ? "yes" : "no";
        this.setOutputProperty("indent", val);
    }
    
    public void namespaceAfterStartElement(final String uri, final String prefix) throws SAXException {
    }
    
    public DOMSerializer asDOMSerializer() throws IOException {
        return this;
    }
    
    private static final boolean subPartMatch(final String p, final String t) {
        return p == t || (null != p && p.equals(t));
    }
    
    protected static final String getPrefixPart(final String qname) {
        final int col = qname.indexOf(58);
        return (col > 0) ? qname.substring(0, col) : null;
    }
    
    public NamespaceMappings getNamespaceMappings() {
        return this.m_prefixMap;
    }
    
    public String getPrefix(final String namespaceURI) {
        final String prefix = this.m_prefixMap.lookupPrefix(namespaceURI);
        return prefix;
    }
    
    public String getNamespaceURI(final String qname, final boolean isElement) {
        String uri = "";
        final int col = qname.lastIndexOf(58);
        final String prefix = (col > 0) ? qname.substring(0, col) : "";
        if ((!"".equals(prefix) || isElement) && this.m_prefixMap != null) {
            uri = this.m_prefixMap.lookupNamespace(prefix);
            if (uri == null && !prefix.equals("xmlns")) {
                throw new RuntimeException(Utils.messages.createMessage("ER_NAMESPACE_PREFIX", new Object[] { qname.substring(0, col) }));
            }
        }
        return uri;
    }
    
    public String getNamespaceURIFromPrefix(final String prefix) {
        String uri = null;
        if (this.m_prefixMap != null) {
            uri = this.m_prefixMap.lookupNamespace(prefix);
        }
        return uri;
    }
    
    public void entityReference(final String name) throws SAXException {
        this.flushPending();
        this.startEntity(name);
        this.endEntity(name);
        if (this.m_tracer != null) {
            this.fireEntityReference(name);
        }
    }
    
    public void setTransformer(final Transformer t) {
        this.m_transformer = t;
        if (this.m_transformer instanceof SerializerTrace && ((SerializerTrace)this.m_transformer).hasTraceListeners()) {
            this.m_tracer = (SerializerTrace)this.m_transformer;
        }
        else {
            this.m_tracer = null;
        }
    }
    
    public Transformer getTransformer() {
        return this.m_transformer;
    }
    
    public void characters(final Node node) throws SAXException {
        this.flushPending();
        final String data = node.getNodeValue();
        if (data != null) {
            final int length = data.length();
            if (length > this.m_charsBuff.length) {
                this.m_charsBuff = new char[length * 2 + 1];
            }
            data.getChars(0, length, this.m_charsBuff, 0);
            this.characters(this.m_charsBuff, 0, length);
        }
    }
    
    public void error(final SAXParseException exc) throws SAXException {
    }
    
    public void fatalError(final SAXParseException exc) throws SAXException {
        this.m_elemContext.m_startTagOpen = false;
    }
    
    public void warning(final SAXParseException exc) throws SAXException {
    }
    
    protected void fireStartEntity(final String name) throws SAXException {
        if (this.m_tracer != null) {
            this.flushMyWriter();
            this.m_tracer.fireGenerateEvent(9, name);
        }
    }
    
    private void flushMyWriter() {
        if (this.m_writer != null) {
            try {
                this.m_writer.flush();
            }
            catch (final IOException ex) {}
        }
    }
    
    protected void fireCDATAEvent(final char[] chars, final int start, final int length) throws SAXException {
        if (this.m_tracer != null) {
            this.flushMyWriter();
            this.m_tracer.fireGenerateEvent(10, chars, start, length);
        }
    }
    
    protected void fireCommentEvent(final char[] chars, final int start, final int length) throws SAXException {
        if (this.m_tracer != null) {
            this.flushMyWriter();
            this.m_tracer.fireGenerateEvent(8, new String(chars, start, length));
        }
    }
    
    public void fireEndEntity(final String name) throws SAXException {
        if (this.m_tracer != null) {
            this.flushMyWriter();
        }
    }
    
    protected void fireStartDoc() throws SAXException {
        if (this.m_tracer != null) {
            this.flushMyWriter();
            this.m_tracer.fireGenerateEvent(1);
        }
    }
    
    protected void fireEndDoc() throws SAXException {
        if (this.m_tracer != null) {
            this.flushMyWriter();
            this.m_tracer.fireGenerateEvent(2);
        }
    }
    
    protected void fireStartElem(final String elemName) throws SAXException {
        if (this.m_tracer != null) {
            this.flushMyWriter();
            this.m_tracer.fireGenerateEvent(3, elemName, this.m_attributes);
        }
    }
    
    protected void fireEscapingEvent(final String name, final String data) throws SAXException {
        if (this.m_tracer != null) {
            this.flushMyWriter();
            this.m_tracer.fireGenerateEvent(7, name, data);
        }
    }
    
    protected void fireEntityReference(final String name) throws SAXException {
        if (this.m_tracer != null) {
            this.flushMyWriter();
            this.m_tracer.fireGenerateEvent(9, name, (Attributes)null);
        }
    }
    
    public void startDocument() throws SAXException {
        this.startDocumentInternal();
        this.m_needToCallStartDocument = false;
    }
    
    protected void startDocumentInternal() throws SAXException {
        if (this.m_tracer != null) {
            this.fireStartDoc();
        }
    }
    
    public void setSourceLocator(final SourceLocator locator) {
        this.m_sourceLocator = locator;
    }
    
    public void setNamespaceMappings(final NamespaceMappings mappings) {
        this.m_prefixMap = mappings;
    }
    
    public boolean reset() {
        this.resetSerializerBase();
        return true;
    }
    
    private void resetSerializerBase() {
        this.m_attributes.clear();
        this.m_CdataElems = null;
        this.m_cdataTagOpen = false;
        this.m_docIsEmpty = true;
        this.m_doctypePublic = null;
        this.m_doctypeSystem = null;
        this.m_doIndent = false;
        this.m_elemContext = new ElemContext();
        this.m_indentAmount = 0;
        this.m_inEntityRef = false;
        this.m_inExternalDTD = false;
        this.m_mediatype = null;
        this.m_needToCallStartDocument = true;
        this.m_needToOutputDocTypeDecl = false;
        if (this.m_OutputProps != null) {
            this.m_OutputProps.clear();
        }
        if (this.m_OutputPropsDefault != null) {
            this.m_OutputPropsDefault.clear();
        }
        if (this.m_prefixMap != null) {
            this.m_prefixMap.reset();
        }
        this.m_shouldNotWriteXMLHeader = false;
        this.m_sourceLocator = null;
        this.m_standalone = null;
        this.m_standaloneWasSpecified = false;
        this.m_StringOfCDATASections = null;
        this.m_tracer = null;
        this.m_transformer = null;
        this.m_version = null;
    }
    
    final boolean inTemporaryOutputState() {
        return this.getEncoding() == null;
    }
    
    public void addAttribute(final String uri, final String localName, final String rawName, final String type, final String value) throws SAXException {
        if (this.m_elemContext.m_startTagOpen) {
            this.addAttributeAlways(uri, localName, rawName, type, value, false);
        }
    }
    
    public void notationDecl(final String arg0, final String arg1, final String arg2) throws SAXException {
    }
    
    public void unparsedEntityDecl(final String arg0, final String arg1, final String arg2, final String arg3) throws SAXException {
    }
    
    public void setDTDEntityExpansion(final boolean expand) {
    }
    
    void initCdataElems(final String s) {
        if (s != null) {
            final int max = s.length();
            boolean inCurly = false;
            boolean foundURI = false;
            final StringBuffer buf = new StringBuffer();
            String uri = null;
            String localName = null;
            for (int i = 0; i < max; ++i) {
                final char c = s.charAt(i);
                if (Character.isWhitespace(c)) {
                    if (!inCurly) {
                        if (buf.length() > 0) {
                            localName = buf.toString();
                            if (!foundURI) {
                                uri = "";
                            }
                            this.addCDATAElement(uri, localName);
                            buf.setLength(0);
                            foundURI = false;
                        }
                    }
                    else {
                        buf.append(c);
                    }
                }
                else if ('{' == c) {
                    inCurly = true;
                }
                else if ('}' == c) {
                    foundURI = true;
                    uri = buf.toString();
                    buf.setLength(0);
                    inCurly = false;
                }
                else {
                    buf.append(c);
                }
            }
            if (buf.length() > 0) {
                localName = buf.toString();
                if (!foundURI) {
                    uri = "";
                }
                this.addCDATAElement(uri, localName);
            }
        }
    }
    
    private void addCDATAElement(final String uri, final String localName) {
        if (this.m_CdataElems == null) {
            this.m_CdataElems = new Hashtable();
        }
        Hashtable h = this.m_CdataElems.get(localName);
        if (h == null) {
            h = new Hashtable();
            this.m_CdataElems.put(localName, h);
        }
        h.put(uri, uri);
    }
    
    public boolean documentIsEmpty() {
        return this.m_docIsEmpty && this.m_elemContext.m_currentElemDepth == 0;
    }
    
    protected boolean isCdataSection() {
        boolean b = false;
        if (null != this.m_StringOfCDATASections) {
            if (this.m_elemContext.m_elementLocalName == null) {
                final String localName = getLocalName(this.m_elemContext.m_elementName);
                this.m_elemContext.m_elementLocalName = localName;
            }
            if (this.m_elemContext.m_elementURI == null) {
                this.m_elemContext.m_elementURI = this.getElementURI();
            }
            else if (this.m_elemContext.m_elementURI.length() == 0) {
                if (this.m_elemContext.m_elementName == null) {
                    this.m_elemContext.m_elementName = this.m_elemContext.m_elementLocalName;
                }
                else if (this.m_elemContext.m_elementLocalName.length() < this.m_elemContext.m_elementName.length()) {
                    this.m_elemContext.m_elementURI = this.getElementURI();
                }
            }
            final Hashtable h = this.m_CdataElems.get(this.m_elemContext.m_elementLocalName);
            if (h != null) {
                final Object obj = h.get(this.m_elemContext.m_elementURI);
                if (obj != null) {
                    b = true;
                }
            }
        }
        return b;
    }
    
    private String getElementURI() {
        String uri = null;
        final String prefix = getPrefixPart(this.m_elemContext.m_elementName);
        if (prefix == null) {
            uri = this.m_prefixMap.lookupNamespace("");
        }
        else {
            uri = this.m_prefixMap.lookupNamespace(prefix);
        }
        if (uri == null) {
            uri = "";
        }
        return uri;
    }
    
    public String getOutputProperty(final String name) {
        String val = this.getOutputPropertyNonDefault(name);
        if (val == null) {
            val = this.getOutputPropertyDefault(name);
        }
        return val;
    }
    
    public String getOutputPropertyNonDefault(final String name) {
        return this.getProp(name, false);
    }
    
    public Object asDOM3Serializer() throws IOException {
        return new DOM3SerializerImpl(this);
    }
    
    public String getOutputPropertyDefault(final String name) {
        return this.getProp(name, true);
    }
    
    public void setOutputProperty(final String name, final String val) {
        this.setProp(name, val, false);
    }
    
    public void setOutputPropertyDefault(final String name, final String val) {
        this.setProp(name, val, true);
    }
    
    Set getOutputPropDefaultKeys() {
        return this.m_OutputPropsDefault.keySet();
    }
    
    Set getOutputPropKeys() {
        return this.m_OutputProps.keySet();
    }
    
    private String getProp(final String name, final boolean defaultVal) {
        if (this.m_OutputProps == null) {
            this.m_OutputProps = new HashMap();
            this.m_OutputPropsDefault = new HashMap();
        }
        String val;
        if (defaultVal) {
            val = this.m_OutputPropsDefault.get(name);
        }
        else {
            val = this.m_OutputProps.get(name);
        }
        return val;
    }
    
    void setProp(final String name, final String val, final boolean defaultVal) {
        if (this.m_OutputProps == null) {
            this.m_OutputProps = new HashMap();
            this.m_OutputPropsDefault = new HashMap();
        }
        if (defaultVal) {
            this.m_OutputPropsDefault.put(name, val);
        }
        else if ("cdata-section-elements".equals(name) && val != null) {
            this.initCdataElems(val);
            final String oldVal = this.m_OutputProps.get(name);
            String newVal;
            if (oldVal == null) {
                newVal = oldVal + ' ' + val;
            }
            else {
                newVal = val;
            }
            this.m_OutputProps.put(name, newVal);
        }
        else {
            this.m_OutputProps.put(name, val);
        }
    }
    
    static char getFirstCharLocName(final String name) {
        final int i = name.indexOf(125);
        char first;
        if (i < 0) {
            first = name.charAt(0);
        }
        else {
            first = name.charAt(i + 1);
        }
        return first;
    }
    
    static {
        final String fullyQualifiedName = SerializerBase.class.getName();
        final int lastDot = fullyQualifiedName.lastIndexOf(46);
        if (lastDot < 0) {
            PKG_NAME = "";
        }
        else {
            PKG_NAME = fullyQualifiedName.substring(0, lastDot);
        }
        final StringBuffer sb = new StringBuffer();
        for (int i = 0; i < SerializerBase.PKG_NAME.length(); ++i) {
            final char ch = SerializerBase.PKG_NAME.charAt(i);
            if (ch == '.') {
                sb.append('/');
            }
            else {
                sb.append(ch);
            }
        }
        PKG_PATH = sb.toString();
    }
}
