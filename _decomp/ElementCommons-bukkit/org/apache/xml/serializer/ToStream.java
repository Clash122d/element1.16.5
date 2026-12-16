// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.serializer;

import java.util.StringTokenizer;
import java.util.Vector;
import org.xml.sax.Attributes;
import java.io.OutputStreamWriter;
import java.io.UnsupportedEncodingException;
import java.util.Iterator;
import java.util.Set;
import java.util.Enumeration;
import java.util.Properties;
import javax.xml.transform.ErrorListener;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerException;
import org.apache.xml.serializer.utils.Utils;
import java.io.Writer;
import org.apache.xml.serializer.utils.WrappedRuntimeException;
import org.xml.sax.ContentHandler;
import org.w3c.dom.Node;
import java.io.IOException;
import org.xml.sax.SAXException;
import java.io.OutputStream;

public abstract class ToStream extends SerializerBase
{
    private static final String COMMENT_BEGIN = "<!--";
    private static final String COMMENT_END = "-->";
    protected BoolStack m_disableOutputEscapingStates;
    EncodingInfo m_encodingInfo;
    protected BoolStack m_preserves;
    protected boolean m_ispreserve;
    protected boolean m_isprevtext;
    private static final char[] s_systemLineSep;
    protected char[] m_lineSep;
    protected boolean m_lineSepUse;
    protected int m_lineSepLen;
    protected CharInfo m_charInfo;
    boolean m_shouldFlush;
    protected boolean m_spaceBeforeClose;
    boolean m_startNewLine;
    protected boolean m_inDoctype;
    boolean m_isUTF8;
    protected boolean m_cdataStartCalled;
    private boolean m_expandDTDEntities;
    protected boolean m_escaping;
    OutputStream m_outputStream;
    private boolean m_writer_set_by_user;
    
    public ToStream() {
        this.m_disableOutputEscapingStates = new BoolStack();
        this.m_encodingInfo = new EncodingInfo(null, null, '\0');
        this.m_preserves = new BoolStack();
        this.m_ispreserve = false;
        this.m_isprevtext = false;
        this.m_lineSep = ToStream.s_systemLineSep;
        this.m_lineSepUse = true;
        this.m_lineSepLen = this.m_lineSep.length;
        this.m_shouldFlush = true;
        this.m_spaceBeforeClose = false;
        this.m_inDoctype = false;
        this.m_isUTF8 = false;
        this.m_cdataStartCalled = false;
        this.m_expandDTDEntities = true;
        this.m_escaping = true;
    }
    
    protected void closeCDATA() throws SAXException {
        try {
            this.m_writer.write("]]>");
            this.m_cdataTagOpen = false;
        }
        catch (final IOException e) {
            throw new SAXException(e);
        }
    }
    
    public void serialize(final Node node) throws IOException {
        try {
            final TreeWalker walker = new TreeWalker(this);
            walker.traverse(node);
        }
        catch (final SAXException se) {
            throw new WrappedRuntimeException(se);
        }
    }
    
    protected final void flushWriter() throws SAXException {
        final Writer writer = this.m_writer;
        if (null != writer) {
            try {
                if (writer instanceof WriterToUTF8Buffered) {
                    if (this.m_shouldFlush) {
                        ((WriterToUTF8Buffered)writer).flush();
                    }
                    else {
                        ((WriterToUTF8Buffered)writer).flushBuffer();
                    }
                }
                if (writer instanceof WriterToASCI) {
                    if (this.m_shouldFlush) {
                        writer.flush();
                    }
                }
                else {
                    writer.flush();
                }
            }
            catch (final IOException ioe) {
                throw new SAXException(ioe);
            }
        }
    }
    
    public OutputStream getOutputStream() {
        return this.m_outputStream;
    }
    
    public void elementDecl(final String name, final String model) throws SAXException {
        if (this.m_inExternalDTD) {
            return;
        }
        try {
            final Writer writer = this.m_writer;
            this.DTDprolog();
            writer.write("<!ELEMENT ");
            writer.write(name);
            writer.write(32);
            writer.write(model);
            writer.write(62);
            writer.write(this.m_lineSep, 0, this.m_lineSepLen);
        }
        catch (final IOException e) {
            throw new SAXException(e);
        }
    }
    
    public void internalEntityDecl(final String name, final String value) throws SAXException {
        if (this.m_inExternalDTD) {
            return;
        }
        try {
            this.DTDprolog();
            this.outputEntityDecl(name, value);
        }
        catch (final IOException e) {
            throw new SAXException(e);
        }
    }
    
    void outputEntityDecl(final String name, final String value) throws IOException {
        final Writer writer = this.m_writer;
        writer.write("<!ENTITY ");
        writer.write(name);
        writer.write(" \"");
        writer.write(value);
        writer.write("\">");
        writer.write(this.m_lineSep, 0, this.m_lineSepLen);
    }
    
    protected final void outputLineSep() throws IOException {
        this.m_writer.write(this.m_lineSep, 0, this.m_lineSepLen);
    }
    
    void setProp(final String name, String val, final boolean defaultVal) {
        if (val != null) {
            final char first = SerializerBase.getFirstCharLocName(name);
            switch (first) {
                case 'c': {
                    if ("cdata-section-elements".equals(name)) {
                        final String cdataSectionNames = val;
                        this.addCdataSectionElements(cdataSectionNames);
                        break;
                    }
                    break;
                }
                case 'd': {
                    if ("doctype-system".equals(name)) {
                        this.m_doctypeSystem = val;
                        break;
                    }
                    if (!"doctype-public".equals(name)) {
                        break;
                    }
                    this.m_doctypePublic = val;
                    if (val.startsWith("-//W3C//DTD XHTML")) {
                        this.m_spaceBeforeClose = true;
                        break;
                    }
                    break;
                }
                case 'e': {
                    String newEncoding = val;
                    if ("encoding".equals(name)) {
                        final String possible_encoding = Encodings.getMimeEncoding(val);
                        if (possible_encoding != null) {
                            super.setProp("mime-name", possible_encoding, defaultVal);
                        }
                        final String oldExplicitEncoding = this.getOutputPropertyNonDefault("encoding");
                        final String oldDefaultEncoding = this.getOutputPropertyDefault("encoding");
                        if ((defaultVal && (oldDefaultEncoding == null || !oldDefaultEncoding.equalsIgnoreCase(newEncoding))) || (!defaultVal && (oldExplicitEncoding == null || !oldExplicitEncoding.equalsIgnoreCase(newEncoding)))) {
                            EncodingInfo encodingInfo = Encodings.getEncodingInfo(newEncoding);
                            if (newEncoding != null && encodingInfo.name == null) {
                                final String msg = Utils.messages.createMessage("ER_ENCODING_NOT_SUPPORTED", new Object[] { newEncoding });
                                final String msg2 = "Warning: encoding \"" + newEncoding + "\" not supported, using " + "UTF-8";
                                try {
                                    final Transformer tran = super.getTransformer();
                                    if (tran != null) {
                                        final ErrorListener errHandler = tran.getErrorListener();
                                        if (null != errHandler && this.m_sourceLocator != null) {
                                            errHandler.warning(new TransformerException(msg, this.m_sourceLocator));
                                            errHandler.warning(new TransformerException(msg2, this.m_sourceLocator));
                                        }
                                        else {
                                            System.out.println(msg);
                                            System.out.println(msg2);
                                        }
                                    }
                                    else {
                                        System.out.println(msg);
                                        System.out.println(msg2);
                                    }
                                }
                                catch (final Exception ex) {}
                                newEncoding = "UTF-8";
                                val = "UTF-8";
                                encodingInfo = Encodings.getEncodingInfo(newEncoding);
                            }
                            if (!defaultVal || oldExplicitEncoding == null) {
                                this.m_encodingInfo = encodingInfo;
                                if (newEncoding != null) {
                                    this.m_isUTF8 = newEncoding.equals("UTF-8");
                                }
                                final OutputStream os = this.getOutputStream();
                                if (os != null) {
                                    final Writer w = this.getWriter();
                                    final String oldEncoding = this.getOutputProperty("encoding");
                                    if ((w == null || !this.m_writer_set_by_user) && !newEncoding.equalsIgnoreCase(oldEncoding)) {
                                        super.setProp(name, val, defaultVal);
                                        this.setOutputStreamInternal(os, false);
                                    }
                                }
                            }
                        }
                        break;
                    }
                    break;
                }
                case 'i': {
                    if ("{http://xml.apache.org/xalan}indent-amount".equals(name)) {
                        this.setIndentAmount(Integer.parseInt(val));
                        break;
                    }
                    if ("indent".equals(name)) {
                        final boolean b = "yes".equals(val);
                        this.m_doIndent = b;
                        break;
                    }
                    break;
                }
                case 'l': {
                    if ("{http://xml.apache.org/xalan}line-separator".equals(name)) {
                        this.m_lineSep = val.toCharArray();
                        this.m_lineSepLen = this.m_lineSep.length;
                        break;
                    }
                    break;
                }
                case 'm': {
                    if ("media-type".equals(name)) {
                        this.m_mediatype = val;
                        break;
                    }
                    break;
                }
                case 'o': {
                    if ("omit-xml-declaration".equals(name)) {
                        final boolean b = "yes".equals(val);
                        this.m_shouldNotWriteXMLHeader = b;
                        break;
                    }
                    break;
                }
                case 's': {
                    if (!"standalone".equals(name)) {
                        break;
                    }
                    if (defaultVal) {
                        this.setStandaloneInternal(val);
                        break;
                    }
                    this.m_standaloneWasSpecified = true;
                    this.setStandaloneInternal(val);
                    break;
                }
                case 'v': {
                    if ("version".equals(name)) {
                        this.m_version = val;
                        break;
                    }
                    break;
                }
            }
            super.setProp(name, val, defaultVal);
        }
    }
    
    public void setOutputFormat(final Properties format) {
        final boolean shouldFlush = this.m_shouldFlush;
        if (format != null) {
            final Enumeration propNames = format.propertyNames();
            while (propNames.hasMoreElements()) {
                final String key = propNames.nextElement();
                final String value = format.getProperty(key);
                final String explicitValue = (String)format.get(key);
                if (explicitValue == null && value != null) {
                    this.setOutputPropertyDefault(key, value);
                }
                if (explicitValue != null) {
                    this.setOutputProperty(key, explicitValue);
                }
            }
        }
        final String entitiesFileName = (String)format.get("{http://xml.apache.org/xalan}entities");
        if (null != entitiesFileName) {
            final String method = (String)format.get("method");
            this.m_charInfo = CharInfo.getCharInfo(entitiesFileName, method);
        }
        this.m_shouldFlush = shouldFlush;
    }
    
    public Properties getOutputFormat() {
        final Properties def = new Properties();
        final Set s = this.getOutputPropDefaultKeys();
        final Iterator i = s.iterator();
        while (i.hasNext()) {
            final String key = i.next();
            final String val = this.getOutputPropertyDefault(key);
            def.put(key, val);
        }
        final Properties props = new Properties(def);
        final Set s2 = this.getOutputPropKeys();
        final Iterator j = s2.iterator();
        while (j.hasNext()) {
            final String key2 = j.next();
            final String val2 = this.getOutputPropertyNonDefault(key2);
            if (val2 != null) {
                props.put(key2, val2);
            }
        }
        return props;
    }
    
    public void setWriter(final Writer writer) {
        this.setWriterInternal(writer, true);
    }
    
    private void setWriterInternal(final Writer writer, final boolean setByUser) {
        this.m_writer_set_by_user = setByUser;
        this.m_writer = writer;
        if (this.m_tracer != null) {
            boolean noTracerYet = true;
            for (Writer w2 = this.m_writer; w2 instanceof WriterChain; w2 = ((WriterChain)w2).getWriter()) {
                if (w2 instanceof SerializerTraceWriter) {
                    noTracerYet = false;
                    break;
                }
            }
            if (noTracerYet) {
                this.m_writer = new SerializerTraceWriter(this.m_writer, this.m_tracer);
            }
        }
    }
    
    public boolean setLineSepUse(final boolean use_sytem_line_break) {
        final boolean oldValue = this.m_lineSepUse;
        this.m_lineSepUse = use_sytem_line_break;
        return oldValue;
    }
    
    public void setOutputStream(final OutputStream output) {
        this.setOutputStreamInternal(output, true);
    }
    
    private void setOutputStreamInternal(final OutputStream output, final boolean setByUser) {
        this.m_outputStream = output;
        String encoding = this.getOutputProperty("encoding");
        if ("UTF-8".equalsIgnoreCase(encoding)) {
            this.setWriterInternal(new WriterToUTF8Buffered(output), false);
        }
        else if ("WINDOWS-1250".equals(encoding) || "US-ASCII".equals(encoding) || "ASCII".equals(encoding)) {
            this.setWriterInternal(new WriterToASCI(output), false);
        }
        else if (encoding != null) {
            Writer osw = null;
            try {
                osw = Encodings.getWriter(output, encoding);
            }
            catch (final UnsupportedEncodingException uee) {
                osw = null;
            }
            if (osw == null) {
                System.out.println("Warning: encoding \"" + encoding + "\" not supported" + ", using " + "UTF-8");
                encoding = "UTF-8";
                this.setEncoding(encoding);
                try {
                    osw = Encodings.getWriter(output, encoding);
                }
                catch (final UnsupportedEncodingException e) {
                    e.printStackTrace();
                }
            }
            this.setWriterInternal(osw, false);
        }
        else {
            final Writer osw = new OutputStreamWriter(output);
            this.setWriterInternal(osw, false);
        }
    }
    
    public boolean setEscaping(final boolean escape) {
        final boolean temp = this.m_escaping;
        this.m_escaping = escape;
        return temp;
    }
    
    protected void indent(final int depth) throws IOException {
        if (this.m_startNewLine) {
            this.outputLineSep();
        }
        if (this.m_indentAmount > 0) {
            this.printSpace(depth * this.m_indentAmount);
        }
    }
    
    protected void indent() throws IOException {
        this.indent(this.m_elemContext.m_currentElemDepth);
    }
    
    private void printSpace(final int n) throws IOException {
        final Writer writer = this.m_writer;
        for (int i = 0; i < n; ++i) {
            writer.write(32);
        }
    }
    
    public void attributeDecl(final String eName, final String aName, final String type, final String valueDefault, final String value) throws SAXException {
        if (this.m_inExternalDTD) {
            return;
        }
        try {
            final Writer writer = this.m_writer;
            this.DTDprolog();
            writer.write("<!ATTLIST ");
            writer.write(eName);
            writer.write(32);
            writer.write(aName);
            writer.write(32);
            writer.write(type);
            if (valueDefault != null) {
                writer.write(32);
                writer.write(valueDefault);
            }
            writer.write(62);
            writer.write(this.m_lineSep, 0, this.m_lineSepLen);
        }
        catch (final IOException e) {
            throw new SAXException(e);
        }
    }
    
    public Writer getWriter() {
        return this.m_writer;
    }
    
    public void externalEntityDecl(final String name, final String publicId, final String systemId) throws SAXException {
        try {
            this.DTDprolog();
            this.m_writer.write("<!ENTITY ");
            this.m_writer.write(name);
            if (publicId != null) {
                this.m_writer.write(" PUBLIC \"");
                this.m_writer.write(publicId);
            }
            else {
                this.m_writer.write(" SYSTEM \"");
                this.m_writer.write(systemId);
            }
            this.m_writer.write("\" >");
            this.m_writer.write(this.m_lineSep, 0, this.m_lineSepLen);
        }
        catch (final IOException e) {
            e.printStackTrace();
        }
    }
    
    protected boolean escapingNotNeeded(final char ch) {
        boolean ret;
        if (ch < '\u007f') {
            ret = (ch >= ' ' || '\n' == ch || '\r' == ch || '\t' == ch);
        }
        else {
            ret = this.m_encodingInfo.isInEncoding(ch);
        }
        return ret;
    }
    
    protected int writeUTF16Surrogate(final char c, final char[] ch, final int i, final int end) throws IOException {
        int codePoint = 0;
        if (i + 1 >= end) {
            throw new IOException(Utils.messages.createMessage("ER_INVALID_UTF16_SURROGATE", new Object[] { Integer.toHexString(c) }));
        }
        final char high = c;
        final char low = ch[i + 1];
        if (!Encodings.isLowUTF16Surrogate(low)) {
            throw new IOException(Utils.messages.createMessage("ER_INVALID_UTF16_SURROGATE", new Object[] { Integer.toHexString(c) + " " + Integer.toHexString(low) }));
        }
        final Writer writer = this.m_writer;
        if (this.m_encodingInfo.isInEncoding(c, low)) {
            writer.write(ch, i, 2);
        }
        else {
            final String encoding = this.getEncoding();
            if (encoding != null) {
                codePoint = Encodings.toCodePoint(high, low);
                writer.write(38);
                writer.write(35);
                writer.write(Integer.toString(codePoint));
                writer.write(59);
            }
            else {
                writer.write(ch, i, 2);
            }
        }
        return codePoint;
    }
    
    int accumDefaultEntity(final Writer writer, final char ch, final int i, final char[] chars, final int len, final boolean fromTextNode, final boolean escLF) throws IOException {
        if (!escLF && '\n' == ch) {
            writer.write(this.m_lineSep, 0, this.m_lineSepLen);
        }
        else {
            if ((!fromTextNode || !this.m_charInfo.shouldMapTextChar(ch)) && (fromTextNode || !this.m_charInfo.shouldMapAttrChar(ch))) {
                return i;
            }
            final String outputStringForChar = this.m_charInfo.getOutputStringForChar(ch);
            if (null == outputStringForChar) {
                return i;
            }
            writer.write(outputStringForChar);
        }
        return i + 1;
    }
    
    void writeNormalizedChars(final char[] ch, final int start, final int length, final boolean isCData, final boolean useSystemLineSeparator) throws IOException, SAXException {
        final Writer writer = this.m_writer;
        for (int end = start + length, i = start; i < end; ++i) {
            final char c = ch[i];
            if ('\n' == c && useSystemLineSeparator) {
                writer.write(this.m_lineSep, 0, this.m_lineSepLen);
            }
            else if (isCData && !this.escapingNotNeeded(c)) {
                if (this.m_cdataTagOpen) {
                    this.closeCDATA();
                }
                if (Encodings.isHighUTF16Surrogate(c)) {
                    this.writeUTF16Surrogate(c, ch, i, end);
                    ++i;
                }
                else {
                    writer.write("&#");
                    final String intStr = Integer.toString(c);
                    writer.write(intStr);
                    writer.write(59);
                }
            }
            else if (isCData && i < end - 2 && ']' == c && ']' == ch[i + 1] && '>' == ch[i + 2]) {
                writer.write("]]]]><![CDATA[>");
                i += 2;
            }
            else if (this.escapingNotNeeded(c)) {
                if (isCData && !this.m_cdataTagOpen) {
                    writer.write("<![CDATA[");
                    this.m_cdataTagOpen = true;
                }
                writer.write(c);
            }
            else if (Encodings.isHighUTF16Surrogate(c)) {
                if (this.m_cdataTagOpen) {
                    this.closeCDATA();
                }
                this.writeUTF16Surrogate(c, ch, i, end);
                ++i;
            }
            else {
                if (this.m_cdataTagOpen) {
                    this.closeCDATA();
                }
                writer.write("&#");
                final String intStr = Integer.toString(c);
                writer.write(intStr);
                writer.write(59);
            }
        }
    }
    
    public void endNonEscaping() throws SAXException {
        this.m_disableOutputEscapingStates.pop();
    }
    
    public void startNonEscaping() throws SAXException {
        this.m_disableOutputEscapingStates.push(true);
    }
    
    protected void cdata(final char[] ch, final int start, final int length) throws SAXException {
        try {
            final int old_start = start;
            if (this.m_elemContext.m_startTagOpen) {
                this.closeStartTag();
                this.m_elemContext.m_startTagOpen = false;
            }
            this.m_ispreserve = true;
            if (this.shouldIndent()) {
                this.indent();
            }
            final boolean writeCDataBrackets = length >= 1 && this.escapingNotNeeded(ch[start]);
            if (writeCDataBrackets && !this.m_cdataTagOpen) {
                this.m_writer.write("<![CDATA[");
                this.m_cdataTagOpen = true;
            }
            if (this.isEscapingDisabled()) {
                this.charactersRaw(ch, start, length);
            }
            else {
                this.writeNormalizedChars(ch, start, length, true, this.m_lineSepUse);
            }
            if (writeCDataBrackets && ch[start + length - 1] == ']') {
                this.closeCDATA();
            }
            if (this.m_tracer != null) {
                super.fireCDATAEvent(ch, old_start, length);
            }
        }
        catch (final IOException ioe) {
            throw new SAXException(Utils.messages.createMessage("ER_OIERROR", null), ioe);
        }
    }
    
    private boolean isEscapingDisabled() {
        return this.m_disableOutputEscapingStates.peekOrFalse();
    }
    
    protected void charactersRaw(final char[] ch, final int start, final int length) throws SAXException {
        if (this.m_inEntityRef) {
            return;
        }
        try {
            if (this.m_elemContext.m_startTagOpen) {
                this.closeStartTag();
                this.m_elemContext.m_startTagOpen = false;
            }
            this.m_ispreserve = true;
            this.m_writer.write(ch, start, length);
        }
        catch (final IOException e) {
            throw new SAXException(e);
        }
    }
    
    public void characters(final char[] chars, final int start, final int length) throws SAXException {
        if (length == 0 || (this.m_inEntityRef && !this.m_expandDTDEntities)) {
            return;
        }
        this.m_docIsEmpty = false;
        if (this.m_elemContext.m_startTagOpen) {
            this.closeStartTag();
            this.m_elemContext.m_startTagOpen = false;
        }
        else if (this.m_needToCallStartDocument) {
            this.startDocumentInternal();
        }
        if (this.m_cdataStartCalled || this.m_elemContext.m_isCdataSection) {
            this.cdata(chars, start, length);
            return;
        }
        if (this.m_cdataTagOpen) {
            this.closeCDATA();
        }
        if (this.m_disableOutputEscapingStates.peekOrFalse() || !this.m_escaping) {
            this.charactersRaw(chars, start, length);
            if (this.m_tracer != null) {
                super.fireCharEvent(chars, start, length);
            }
            return;
        }
        if (this.m_elemContext.m_startTagOpen) {
            this.closeStartTag();
            this.m_elemContext.m_startTagOpen = false;
        }
        try {
            final int end = start + length;
            int lastDirtyCharProcessed = start - 1;
            final Writer writer = this.m_writer;
            boolean isAllWhitespace = true;
            int i = start;
            while (i < end && isAllWhitespace) {
                final char ch1 = chars[i];
                if (this.m_charInfo.shouldMapTextChar(ch1)) {
                    this.writeOutCleanChars(chars, i, lastDirtyCharProcessed);
                    final String outputStringForChar = this.m_charInfo.getOutputStringForChar(ch1);
                    writer.write(outputStringForChar);
                    isAllWhitespace = false;
                    lastDirtyCharProcessed = i;
                    ++i;
                }
                else {
                    switch (ch1) {
                        case ' ': {
                            ++i;
                            continue;
                        }
                        case '\n': {
                            lastDirtyCharProcessed = this.processLineFeed(chars, i, lastDirtyCharProcessed, writer);
                            ++i;
                            continue;
                        }
                        case '\r': {
                            this.writeOutCleanChars(chars, i, lastDirtyCharProcessed);
                            writer.write("&#13;");
                            lastDirtyCharProcessed = i;
                            ++i;
                            continue;
                        }
                        case '\t': {
                            ++i;
                            continue;
                        }
                        default: {
                            isAllWhitespace = false;
                            continue;
                        }
                    }
                }
            }
            if (i < end || !isAllWhitespace) {
                this.m_ispreserve = true;
            }
            while (i < end) {
                final char ch2 = chars[i];
                if (this.m_charInfo.shouldMapTextChar(ch2)) {
                    this.writeOutCleanChars(chars, i, lastDirtyCharProcessed);
                    final String outputStringForChar = this.m_charInfo.getOutputStringForChar(ch2);
                    writer.write(outputStringForChar);
                    lastDirtyCharProcessed = i;
                }
                else if (ch2 <= '\u001f') {
                    switch (ch2) {
                        case '\t': {
                            break;
                        }
                        case '\n': {
                            lastDirtyCharProcessed = this.processLineFeed(chars, i, lastDirtyCharProcessed, writer);
                            break;
                        }
                        case '\r': {
                            this.writeOutCleanChars(chars, i, lastDirtyCharProcessed);
                            writer.write("&#13;");
                            lastDirtyCharProcessed = i;
                            break;
                        }
                        default: {
                            this.writeOutCleanChars(chars, i, lastDirtyCharProcessed);
                            writer.write("&#");
                            writer.write(Integer.toString(ch2));
                            writer.write(59);
                            lastDirtyCharProcessed = i;
                            break;
                        }
                    }
                }
                else if (ch2 >= '\u007f') {
                    if (ch2 <= '\u009f') {
                        this.writeOutCleanChars(chars, i, lastDirtyCharProcessed);
                        writer.write("&#");
                        writer.write(Integer.toString(ch2));
                        writer.write(59);
                        lastDirtyCharProcessed = i;
                    }
                    else if (ch2 == '\u2028') {
                        this.writeOutCleanChars(chars, i, lastDirtyCharProcessed);
                        writer.write("&#8232;");
                        lastDirtyCharProcessed = i;
                    }
                    else if (!this.m_encodingInfo.isInEncoding(ch2)) {
                        this.writeOutCleanChars(chars, i, lastDirtyCharProcessed);
                        writer.write("&#");
                        writer.write(Integer.toString(ch2));
                        writer.write(59);
                        lastDirtyCharProcessed = i;
                    }
                }
                ++i;
            }
            final int startClean = lastDirtyCharProcessed + 1;
            if (i > startClean) {
                final int lengthClean = i - startClean;
                this.m_writer.write(chars, startClean, lengthClean);
            }
            this.m_isprevtext = true;
        }
        catch (final IOException e) {
            throw new SAXException(e);
        }
        if (this.m_tracer != null) {
            super.fireCharEvent(chars, start, length);
        }
    }
    
    private int processLineFeed(final char[] chars, final int i, int lastProcessed, final Writer writer) throws IOException {
        if (this.m_lineSepUse) {
            if (this.m_lineSepLen != 1 || this.m_lineSep[0] != '\n') {
                this.writeOutCleanChars(chars, i, lastProcessed);
                writer.write(this.m_lineSep, 0, this.m_lineSepLen);
                lastProcessed = i;
            }
        }
        return lastProcessed;
    }
    
    private void writeOutCleanChars(final char[] chars, final int i, final int lastProcessed) throws IOException {
        final int startClean = lastProcessed + 1;
        if (startClean < i) {
            final int lengthClean = i - startClean;
            this.m_writer.write(chars, startClean, lengthClean);
        }
    }
    
    private static boolean isCharacterInC0orC1Range(final char ch) {
        return ch != '\t' && ch != '\n' && ch != '\r' && ((ch >= '\u007f' && ch <= '\u009f') || (ch >= '\u0001' && ch <= '\u001f'));
    }
    
    private static boolean isNELorLSEPCharacter(final char ch) {
        return ch == '\u0085' || ch == '\u2028';
    }
    
    private int processDirty(final char[] chars, final int end, int i, final char ch, final int lastDirty, final boolean fromTextNode) throws IOException {
        int startClean = lastDirty + 1;
        if (i > startClean) {
            final int lengthClean = i - startClean;
            this.m_writer.write(chars, startClean, lengthClean);
        }
        if ('\n' == ch && fromTextNode) {
            this.m_writer.write(this.m_lineSep, 0, this.m_lineSepLen);
        }
        else {
            startClean = this.accumDefaultEscape(this.m_writer, ch, i, chars, end, fromTextNode, false);
            i = startClean - 1;
        }
        return i;
    }
    
    public void characters(final String s) throws SAXException {
        if (this.m_inEntityRef && !this.m_expandDTDEntities) {
            return;
        }
        final int length = s.length();
        if (length > this.m_charsBuff.length) {
            this.m_charsBuff = new char[length * 2 + 1];
        }
        s.getChars(0, length, this.m_charsBuff, 0);
        this.characters(this.m_charsBuff, 0, length);
    }
    
    private int accumDefaultEscape(final Writer writer, final char ch, int i, final char[] chars, final int len, final boolean fromTextNode, final boolean escLF) throws IOException {
        int pos = this.accumDefaultEntity(writer, ch, i, chars, len, fromTextNode, escLF);
        if (i == pos) {
            if (Encodings.isHighUTF16Surrogate(ch)) {
                int codePoint = 0;
                if (i + 1 >= len) {
                    throw new IOException(Utils.messages.createMessage("ER_INVALID_UTF16_SURROGATE", new Object[] { Integer.toHexString(ch) }));
                }
                final char next = chars[++i];
                if (!Encodings.isLowUTF16Surrogate(next)) {
                    throw new IOException(Utils.messages.createMessage("ER_INVALID_UTF16_SURROGATE", new Object[] { Integer.toHexString(ch) + " " + Integer.toHexString(next) }));
                }
                codePoint = Encodings.toCodePoint(ch, next);
                writer.write("&#");
                writer.write(Integer.toString(codePoint));
                writer.write(59);
                pos += 2;
            }
            else {
                if (isCharacterInC0orC1Range(ch) || isNELorLSEPCharacter(ch)) {
                    writer.write("&#");
                    writer.write(Integer.toString(ch));
                    writer.write(59);
                }
                else if ((!this.escapingNotNeeded(ch) || (fromTextNode && this.m_charInfo.shouldMapTextChar(ch)) || (!fromTextNode && this.m_charInfo.shouldMapAttrChar(ch))) && this.m_elemContext.m_currentElemDepth > 0) {
                    writer.write("&#");
                    writer.write(Integer.toString(ch));
                    writer.write(59);
                }
                else {
                    writer.write(ch);
                }
                ++pos;
            }
        }
        return pos;
    }
    
    public void startElement(final String namespaceURI, final String localName, final String name, final Attributes atts) throws SAXException {
        if (this.m_inEntityRef) {
            return;
        }
        if (this.m_needToCallStartDocument) {
            this.startDocumentInternal();
            this.m_needToCallStartDocument = false;
            this.m_docIsEmpty = false;
        }
        else if (this.m_cdataTagOpen) {
            this.closeCDATA();
        }
        try {
            if (this.m_needToOutputDocTypeDecl) {
                if (null != this.getDoctypeSystem()) {
                    this.outputDocTypeDecl(name, true);
                }
                this.m_needToOutputDocTypeDecl = false;
            }
            if (this.m_elemContext.m_startTagOpen) {
                this.closeStartTag();
                this.m_elemContext.m_startTagOpen = false;
            }
            if (namespaceURI != null) {
                this.ensurePrefixIsDeclared(namespaceURI, name);
            }
            this.m_ispreserve = false;
            if (this.shouldIndent() && this.m_startNewLine) {
                this.indent();
            }
            this.m_startNewLine = true;
            final Writer writer = this.m_writer;
            writer.write(60);
            writer.write(name);
        }
        catch (final IOException e) {
            throw new SAXException(e);
        }
        if (atts != null) {
            this.addAttributes(atts);
        }
        this.m_elemContext = this.m_elemContext.push(namespaceURI, localName, name);
        this.m_isprevtext = false;
        if (this.m_tracer != null) {
            this.firePseudoAttributes();
        }
    }
    
    public void startElement(final String elementNamespaceURI, final String elementLocalName, final String elementName) throws SAXException {
        this.startElement(elementNamespaceURI, elementLocalName, elementName, null);
    }
    
    public void startElement(final String elementName) throws SAXException {
        this.startElement(null, null, elementName, null);
    }
    
    void outputDocTypeDecl(final String name, boolean closeDecl) throws SAXException {
        if (this.m_cdataTagOpen) {
            this.closeCDATA();
        }
        try {
            final Writer writer = this.m_writer;
            writer.write("<!DOCTYPE ");
            writer.write(name);
            final String doctypePublic = this.getDoctypePublic();
            if (null != doctypePublic) {
                writer.write(" PUBLIC \"");
                writer.write(doctypePublic);
                writer.write(34);
            }
            final String doctypeSystem = this.getDoctypeSystem();
            if (null != doctypeSystem) {
                if (null == doctypePublic) {
                    writer.write(" SYSTEM \"");
                }
                else {
                    writer.write(" \"");
                }
                writer.write(doctypeSystem);
                if (closeDecl) {
                    writer.write("\">");
                    writer.write(this.m_lineSep, 0, this.m_lineSepLen);
                    closeDecl = false;
                }
                else {
                    writer.write(34);
                }
            }
        }
        catch (final IOException e) {
            throw new SAXException(e);
        }
    }
    
    public void processAttributes(final Writer writer, final int nAttrs) throws IOException, SAXException {
        final String encoding = this.getEncoding();
        for (int i = 0; i < nAttrs; ++i) {
            final String name = this.m_attributes.getQName(i);
            final String value = this.m_attributes.getValue(i);
            writer.write(32);
            writer.write(name);
            writer.write("=\"");
            this.writeAttrString(writer, value, encoding);
            writer.write(34);
        }
    }
    
    public void writeAttrString(final Writer writer, final String string, final String encoding) throws IOException {
        final int len = string.length();
        if (len > this.m_attrBuff.length) {
            this.m_attrBuff = new char[len * 2 + 1];
        }
        string.getChars(0, len, this.m_attrBuff, 0);
        final char[] stringChars = this.m_attrBuff;
        for (int i = 0; i < len; ++i) {
            final char ch = stringChars[i];
            if (this.m_charInfo.shouldMapAttrChar(ch)) {
                this.accumDefaultEscape(writer, ch, i, stringChars, len, false, true);
            }
            else if ('\0' <= ch && ch <= '\u001f') {
                switch (ch) {
                    case '\t': {
                        writer.write("&#9;");
                        break;
                    }
                    case '\n': {
                        writer.write("&#10;");
                        break;
                    }
                    case '\r': {
                        writer.write("&#13;");
                        break;
                    }
                    default: {
                        writer.write("&#");
                        writer.write(Integer.toString(ch));
                        writer.write(59);
                        break;
                    }
                }
            }
            else if (ch < '\u007f') {
                writer.write(ch);
            }
            else if (ch <= '\u009f') {
                writer.write("&#");
                writer.write(Integer.toString(ch));
                writer.write(59);
            }
            else if (ch == '\u2028') {
                writer.write("&#8232;");
            }
            else if (this.m_encodingInfo.isInEncoding(ch)) {
                writer.write(ch);
            }
            else {
                writer.write("&#");
                writer.write(Integer.toString(ch));
                writer.write(59);
            }
        }
    }
    
    public void endElement(final String namespaceURI, final String localName, final String name) throws SAXException {
        if (this.m_inEntityRef) {
            return;
        }
        this.m_prefixMap.popNamespaces(this.m_elemContext.m_currentElemDepth, null);
        try {
            final Writer writer = this.m_writer;
            if (this.m_elemContext.m_startTagOpen) {
                if (this.m_tracer != null) {
                    super.fireStartElem(this.m_elemContext.m_elementName);
                }
                final int nAttrs = this.m_attributes.getLength();
                if (nAttrs > 0) {
                    this.processAttributes(this.m_writer, nAttrs);
                    this.m_attributes.clear();
                }
                if (this.m_spaceBeforeClose) {
                    writer.write(" />");
                }
                else {
                    writer.write("/>");
                }
            }
            else {
                if (this.m_cdataTagOpen) {
                    this.closeCDATA();
                }
                if (this.shouldIndent()) {
                    this.indent(this.m_elemContext.m_currentElemDepth - 1);
                }
                writer.write(60);
                writer.write(47);
                writer.write(name);
                writer.write(62);
            }
        }
        catch (final IOException e) {
            throw new SAXException(e);
        }
        if (!this.m_elemContext.m_startTagOpen && this.m_doIndent) {
            this.m_ispreserve = (!this.m_preserves.isEmpty() && this.m_preserves.pop());
        }
        this.m_isprevtext = false;
        if (this.m_tracer != null) {
            super.fireEndElem(name);
        }
        this.m_elemContext = this.m_elemContext.m_prev;
    }
    
    public void endElement(final String name) throws SAXException {
        this.endElement(null, null, name);
    }
    
    public void startPrefixMapping(final String prefix, final String uri) throws SAXException {
        this.startPrefixMapping(prefix, uri, true);
    }
    
    public boolean startPrefixMapping(final String prefix, final String uri, final boolean shouldFlush) throws SAXException {
        int pushDepth;
        if (shouldFlush) {
            this.flushPending();
            pushDepth = this.m_elemContext.m_currentElemDepth + 1;
        }
        else {
            pushDepth = this.m_elemContext.m_currentElemDepth;
        }
        final boolean pushed = this.m_prefixMap.pushNamespace(prefix, uri, pushDepth);
        if (pushed) {
            if ("".equals(prefix)) {
                final String name = "xmlns";
                this.addAttributeAlways("http://www.w3.org/2000/xmlns/", name, name, "CDATA", uri, false);
            }
            else if (!"".equals(uri)) {
                final String name = "xmlns:" + prefix;
                this.addAttributeAlways("http://www.w3.org/2000/xmlns/", prefix, name, "CDATA", uri, false);
            }
        }
        return pushed;
    }
    
    public void comment(final char[] ch, int start, final int length) throws SAXException {
        final int start_old = start;
        if (this.m_inEntityRef) {
            return;
        }
        if (this.m_elemContext.m_startTagOpen) {
            this.closeStartTag();
            this.m_elemContext.m_startTagOpen = false;
        }
        else if (this.m_needToCallStartDocument) {
            this.startDocumentInternal();
            this.m_needToCallStartDocument = false;
        }
        try {
            final int limit = start + length;
            boolean wasDash = false;
            if (this.m_cdataTagOpen) {
                this.closeCDATA();
            }
            if (this.shouldIndent()) {
                this.indent();
            }
            final Writer writer = this.m_writer;
            writer.write("<!--");
            for (int i = start; i < limit; ++i) {
                if (wasDash && ch[i] == '-') {
                    writer.write(ch, start, i - start);
                    writer.write(" -");
                    start = i + 1;
                }
                wasDash = (ch[i] == '-');
            }
            if (length > 0) {
                final int remainingChars = limit - start;
                if (remainingChars > 0) {
                    writer.write(ch, start, remainingChars);
                }
                if (ch[limit - 1] == '-') {
                    writer.write(32);
                }
            }
            writer.write("-->");
        }
        catch (final IOException e) {
            throw new SAXException(e);
        }
        this.m_startNewLine = true;
        if (this.m_tracer != null) {
            super.fireCommentEvent(ch, start_old, length);
        }
    }
    
    public void endCDATA() throws SAXException {
        if (this.m_cdataTagOpen) {
            this.closeCDATA();
        }
        this.m_cdataStartCalled = false;
    }
    
    public void endDTD() throws SAXException {
        try {
            if (this.m_needToOutputDocTypeDecl) {
                this.outputDocTypeDecl(this.m_elemContext.m_elementName, false);
                this.m_needToOutputDocTypeDecl = false;
            }
            final Writer writer = this.m_writer;
            if (!this.m_inDoctype) {
                writer.write("]>");
            }
            else {
                writer.write(62);
            }
            writer.write(this.m_lineSep, 0, this.m_lineSepLen);
        }
        catch (final IOException e) {
            throw new SAXException(e);
        }
    }
    
    public void endPrefixMapping(final String prefix) throws SAXException {
    }
    
    public void ignorableWhitespace(final char[] ch, final int start, final int length) throws SAXException {
        if (0 == length) {
            return;
        }
        this.characters(ch, start, length);
    }
    
    public void skippedEntity(final String name) throws SAXException {
    }
    
    public void startCDATA() throws SAXException {
        this.m_cdataStartCalled = true;
    }
    
    public void startEntity(final String name) throws SAXException {
        if (name.equals("[dtd]")) {
            this.m_inExternalDTD = true;
        }
        if (!this.m_expandDTDEntities && !this.m_inExternalDTD) {
            this.startNonEscaping();
            this.characters("&" + name + ';');
            this.endNonEscaping();
        }
        this.m_inEntityRef = true;
    }
    
    protected void closeStartTag() throws SAXException {
        if (this.m_elemContext.m_startTagOpen) {
            try {
                if (this.m_tracer != null) {
                    super.fireStartElem(this.m_elemContext.m_elementName);
                }
                final int nAttrs = this.m_attributes.getLength();
                if (nAttrs > 0) {
                    this.processAttributes(this.m_writer, nAttrs);
                    this.m_attributes.clear();
                }
                this.m_writer.write(62);
            }
            catch (final IOException e) {
                throw new SAXException(e);
            }
            if (this.m_CdataElems != null) {
                this.m_elemContext.m_isCdataSection = this.isCdataSection();
            }
            if (this.m_doIndent) {
                this.m_isprevtext = false;
                this.m_preserves.push(this.m_ispreserve);
            }
        }
    }
    
    public void startDTD(final String name, final String publicId, final String systemId) throws SAXException {
        this.setDoctypeSystem(systemId);
        this.setDoctypePublic(publicId);
        this.m_elemContext.m_elementName = name;
        this.m_inDoctype = true;
    }
    
    public int getIndentAmount() {
        return this.m_indentAmount;
    }
    
    public void setIndentAmount(final int m_indentAmount) {
        this.m_indentAmount = m_indentAmount;
    }
    
    protected boolean shouldIndent() {
        return this.m_doIndent && !this.m_ispreserve && !this.m_isprevtext && this.m_elemContext.m_currentElemDepth > 0;
    }
    
    private void setCdataSectionElements(final String key, final Properties props) {
        final String s = props.getProperty(key);
        if (null != s) {
            final Vector v = new Vector();
            final int l = s.length();
            boolean inCurly = false;
            final StringBuffer buf = new StringBuffer();
            for (int i = 0; i < l; ++i) {
                final char c = s.charAt(i);
                if (Character.isWhitespace(c)) {
                    if (!inCurly) {
                        if (buf.length() > 0) {
                            this.addCdataSectionElement(buf.toString(), v);
                            buf.setLength(0);
                        }
                        continue;
                    }
                }
                else if ('{' == c) {
                    inCurly = true;
                }
                else if ('}' == c) {
                    inCurly = false;
                }
                buf.append(c);
            }
            if (buf.length() > 0) {
                this.addCdataSectionElement(buf.toString(), v);
                buf.setLength(0);
            }
            this.setCdataSectionElements(v);
        }
    }
    
    private void addCdataSectionElement(final String URI_and_localName, final Vector v) {
        final StringTokenizer tokenizer = new StringTokenizer(URI_and_localName, "{}", false);
        final String s1 = tokenizer.nextToken();
        final String s2 = tokenizer.hasMoreTokens() ? tokenizer.nextToken() : null;
        if (null == s2) {
            v.addElement(null);
            v.addElement(s1);
        }
        else {
            v.addElement(s1);
            v.addElement(s2);
        }
    }
    
    public void setCdataSectionElements(final Vector URI_and_localNames) {
        if (URI_and_localNames != null) {
            final int len = URI_and_localNames.size() - 1;
            if (len > 0) {
                final StringBuffer sb = new StringBuffer();
                for (int i = 0; i < len; i += 2) {
                    if (i != 0) {
                        sb.append(' ');
                    }
                    final String uri = URI_and_localNames.elementAt(i);
                    final String localName = URI_and_localNames.elementAt(i + 1);
                    if (uri != null) {
                        sb.append('{');
                        sb.append(uri);
                        sb.append('}');
                    }
                    sb.append(localName);
                }
                this.m_StringOfCDATASections = sb.toString();
            }
        }
        this.initCdataElems(this.m_StringOfCDATASections);
    }
    
    protected String ensureAttributesNamespaceIsDeclared(final String ns, final String localName, final String rawName) throws SAXException {
        if (ns == null || ns.length() <= 0) {
            return null;
        }
        int index = 0;
        final String prefixFromRawName = ((index = rawName.indexOf(":")) < 0) ? "" : rawName.substring(0, index);
        if (index <= 0) {
            String prefix = this.m_prefixMap.lookupPrefix(ns);
            if (prefix == null) {
                prefix = this.m_prefixMap.generateNextPrefix();
                this.startPrefixMapping(prefix, ns, false);
                this.addAttribute("http://www.w3.org/2000/xmlns/", prefix, "xmlns:" + prefix, "CDATA", ns, false);
            }
            return prefix;
        }
        final String uri = this.m_prefixMap.lookupNamespace(prefixFromRawName);
        if (uri != null && uri.equals(ns)) {
            return null;
        }
        this.startPrefixMapping(prefixFromRawName, ns, false);
        this.addAttribute("http://www.w3.org/2000/xmlns/", prefixFromRawName, "xmlns:" + prefixFromRawName, "CDATA", ns, false);
        return prefixFromRawName;
    }
    
    void ensurePrefixIsDeclared(final String ns, final String rawName) throws SAXException {
        if (ns != null && ns.length() > 0) {
            final int index;
            final boolean no_prefix = (index = rawName.indexOf(":")) < 0;
            final String prefix = no_prefix ? "" : rawName.substring(0, index);
            if (null != prefix) {
                final String foundURI = this.m_prefixMap.lookupNamespace(prefix);
                if (null == foundURI || !foundURI.equals(ns)) {
                    this.startPrefixMapping(prefix, ns);
                    this.addAttributeAlways("http://www.w3.org/2000/xmlns/", no_prefix ? "xmlns" : prefix, no_prefix ? "xmlns" : ("xmlns:" + prefix), "CDATA", ns, false);
                }
            }
        }
    }
    
    public void flushPending() throws SAXException {
        if (this.m_needToCallStartDocument) {
            this.startDocumentInternal();
            this.m_needToCallStartDocument = false;
        }
        if (this.m_elemContext.m_startTagOpen) {
            this.closeStartTag();
            this.m_elemContext.m_startTagOpen = false;
        }
        if (this.m_cdataTagOpen) {
            this.closeCDATA();
            this.m_cdataTagOpen = false;
        }
        if (this.m_writer != null) {
            try {
                this.m_writer.flush();
            }
            catch (final IOException ex) {}
        }
    }
    
    public void setContentHandler(final ContentHandler ch) {
    }
    
    public boolean addAttributeAlways(final String uri, final String localName, String rawName, final String type, final String value, final boolean xslAttribute) {
        int index;
        if (uri == null || localName == null || uri.length() == 0) {
            index = this.m_attributes.getIndex(rawName);
        }
        else {
            index = this.m_attributes.getIndex(uri, localName);
        }
        boolean was_added;
        if (index >= 0) {
            String old_value = null;
            if (this.m_tracer != null) {
                old_value = this.m_attributes.getValue(index);
                if (value.equals(old_value)) {
                    old_value = null;
                }
            }
            this.m_attributes.setValue(index, value);
            was_added = false;
            if (old_value != null) {
                this.firePseudoAttributes();
            }
        }
        else {
            if (xslAttribute) {
                final int colonIndex = rawName.indexOf(58);
                if (colonIndex > 0) {
                    String prefix = rawName.substring(0, colonIndex);
                    final NamespaceMappings.MappingRecord existing_mapping = this.m_prefixMap.getMappingFromPrefix(prefix);
                    if (existing_mapping != null && existing_mapping.m_declarationDepth == this.m_elemContext.m_currentElemDepth && !existing_mapping.m_uri.equals(uri)) {
                        prefix = this.m_prefixMap.lookupPrefix(uri);
                        if (prefix == null) {
                            prefix = this.m_prefixMap.generateNextPrefix();
                        }
                        rawName = prefix + ':' + localName;
                    }
                }
                try {
                    final String prefixUsed = this.ensureAttributesNamespaceIsDeclared(uri, localName, rawName);
                }
                catch (final SAXException e) {
                    e.printStackTrace();
                }
            }
            this.m_attributes.addAttribute(uri, localName, rawName, type, value);
            was_added = true;
            if (this.m_tracer != null) {
                this.firePseudoAttributes();
            }
        }
        return was_added;
    }
    
    protected void firePseudoAttributes() {
        if (this.m_tracer != null) {
            try {
                this.m_writer.flush();
                final StringBuffer sb = new StringBuffer();
                final int nAttrs = this.m_attributes.getLength();
                if (nAttrs > 0) {
                    final Writer writer = new WritertoStringBuffer(sb);
                    this.processAttributes(writer, nAttrs);
                }
                sb.append('>');
                final char[] ch = sb.toString().toCharArray();
                this.m_tracer.fireGenerateEvent(11, ch, 0, ch.length);
            }
            catch (final IOException ioe) {}
            catch (final SAXException ex) {}
        }
    }
    
    public void setTransformer(final Transformer transformer) {
        super.setTransformer(transformer);
        if (this.m_tracer != null && !(this.m_writer instanceof SerializerTraceWriter)) {
            this.setWriterInternal(new SerializerTraceWriter(this.m_writer, this.m_tracer), false);
        }
    }
    
    public boolean reset() {
        boolean wasReset = false;
        if (super.reset()) {
            this.resetToStream();
            wasReset = true;
        }
        return wasReset;
    }
    
    private void resetToStream() {
        this.m_cdataStartCalled = false;
        this.m_disableOutputEscapingStates.clear();
        this.m_escaping = true;
        this.m_expandDTDEntities = true;
        this.m_inDoctype = false;
        this.m_ispreserve = false;
        this.m_isprevtext = false;
        this.m_isUTF8 = false;
        this.m_lineSep = ToStream.s_systemLineSep;
        this.m_lineSepLen = ToStream.s_systemLineSep.length;
        this.m_lineSepUse = true;
        this.m_preserves.clear();
        this.m_shouldFlush = true;
        this.m_spaceBeforeClose = false;
        this.m_startNewLine = false;
        this.m_writer_set_by_user = false;
    }
    
    public void setEncoding(final String encoding) {
        this.setOutputProperty("encoding", encoding);
    }
    
    public void notationDecl(final String name, final String pubID, final String sysID) throws SAXException {
        try {
            this.DTDprolog();
            this.m_writer.write("<!NOTATION ");
            this.m_writer.write(name);
            if (pubID != null) {
                this.m_writer.write(" PUBLIC \"");
                this.m_writer.write(pubID);
            }
            else {
                this.m_writer.write(" SYSTEM \"");
                this.m_writer.write(sysID);
            }
            this.m_writer.write("\" >");
            this.m_writer.write(this.m_lineSep, 0, this.m_lineSepLen);
        }
        catch (final IOException e) {
            e.printStackTrace();
        }
    }
    
    public void unparsedEntityDecl(final String name, final String pubID, final String sysID, final String notationName) throws SAXException {
        try {
            this.DTDprolog();
            this.m_writer.write("<!ENTITY ");
            this.m_writer.write(name);
            if (pubID != null) {
                this.m_writer.write(" PUBLIC \"");
                this.m_writer.write(pubID);
            }
            else {
                this.m_writer.write(" SYSTEM \"");
                this.m_writer.write(sysID);
            }
            this.m_writer.write("\" NDATA ");
            this.m_writer.write(notationName);
            this.m_writer.write(" >");
            this.m_writer.write(this.m_lineSep, 0, this.m_lineSepLen);
        }
        catch (final IOException e) {
            e.printStackTrace();
        }
    }
    
    private void DTDprolog() throws SAXException, IOException {
        final Writer writer = this.m_writer;
        if (this.m_needToOutputDocTypeDecl) {
            this.outputDocTypeDecl(this.m_elemContext.m_elementName, false);
            this.m_needToOutputDocTypeDecl = false;
        }
        if (this.m_inDoctype) {
            writer.write(" [");
            writer.write(this.m_lineSep, 0, this.m_lineSepLen);
            this.m_inDoctype = false;
        }
    }
    
    public void setDTDEntityExpansion(final boolean expand) {
        this.m_expandDTDEntities = expand;
    }
    
    public void setNewLine(final char[] eolChars) {
        this.m_lineSep = eolChars;
        this.m_lineSepLen = eolChars.length;
    }
    
    public void addCdataSectionElements(final String URI_and_localNames) {
        if (URI_and_localNames != null) {
            this.initCdataElems(URI_and_localNames);
        }
        if (this.m_StringOfCDATASections == null) {
            this.m_StringOfCDATASections = URI_and_localNames;
        }
        else {
            this.m_StringOfCDATASections = this.m_StringOfCDATASections + " " + URI_and_localNames;
        }
    }
    
    static {
        s_systemLineSep = SecuritySupport.getSystemProperty("line.separator").toCharArray();
    }
    
    private static class WritertoStringBuffer extends Writer
    {
        private final StringBuffer m_stringbuf;
        
        WritertoStringBuffer(final StringBuffer sb) {
            this.m_stringbuf = sb;
        }
        
        public void write(final char[] arg0, final int arg1, final int arg2) throws IOException {
            this.m_stringbuf.append(arg0, arg1, arg2);
        }
        
        public void flush() throws IOException {
        }
        
        public void close() throws IOException {
        }
        
        public void write(final int i) {
            this.m_stringbuf.append((char)i);
        }
        
        public void write(final String s) {
            this.m_stringbuf.append(s);
        }
    }
    
    static final class BoolStack
    {
        private boolean[] m_values;
        private int m_allocatedSize;
        private int m_index;
        
        public BoolStack() {
            this(32);
        }
        
        public BoolStack(final int size) {
            this.m_allocatedSize = size;
            this.m_values = new boolean[size];
            this.m_index = -1;
        }
        
        public final int size() {
            return this.m_index + 1;
        }
        
        public final void clear() {
            this.m_index = -1;
        }
        
        public final boolean push(final boolean val) {
            if (this.m_index == this.m_allocatedSize - 1) {
                this.grow();
            }
            return this.m_values[++this.m_index] = val;
        }
        
        public final boolean pop() {
            return this.m_values[this.m_index--];
        }
        
        public final boolean popAndTop() {
            --this.m_index;
            return this.m_index >= 0 && this.m_values[this.m_index];
        }
        
        public final void setTop(final boolean b) {
            this.m_values[this.m_index] = b;
        }
        
        public final boolean peek() {
            return this.m_values[this.m_index];
        }
        
        public final boolean peekOrFalse() {
            return this.m_index > -1 && this.m_values[this.m_index];
        }
        
        public final boolean peekOrTrue() {
            return this.m_index <= -1 || this.m_values[this.m_index];
        }
        
        public boolean isEmpty() {
            return this.m_index == -1;
        }
        
        private void grow() {
            this.m_allocatedSize *= 2;
            final boolean[] newVector = new boolean[this.m_allocatedSize];
            System.arraycopy(this.m_values, 0, newVector, 0, this.m_index + 1);
            this.m_values = newVector;
        }
    }
}
