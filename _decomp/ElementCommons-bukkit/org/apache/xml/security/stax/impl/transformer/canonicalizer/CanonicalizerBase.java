// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.stax.impl.transformer.canonicalizer;

import java.util.Iterator;
import java.util.ArrayDeque;
import java.util.WeakHashMap;
import org.apache.xml.security.utils.UnsyncByteArrayInputStream;
import org.apache.xml.security.stax.ext.InputProcessorChain;
import org.apache.xml.security.stax.ext.XMLSecurityProperties;
import org.apache.xml.security.stax.impl.processor.input.XMLEventReaderInputProcessor;
import java.io.InputStream;
import org.apache.xml.security.stax.ext.stax.XMLSecEndElement;
import java.io.IOException;
import org.apache.xml.security.stax.ext.XMLSecurityUtils;
import org.apache.xml.security.stax.ext.stax.XMLSecComment;
import org.apache.xml.security.stax.ext.stax.XMLSecProcessingInstruction;
import javax.xml.stream.XMLStreamException;
import org.apache.xml.security.c14n.implementations.UtfHelpper;
import org.apache.xml.security.stax.ext.stax.XMLSecEventFactory;
import org.apache.xml.security.stax.ext.XMLSecurityConstants;
import javax.xml.namespace.QName;
import java.util.Collection;
import org.apache.xml.security.stax.ext.stax.XMLSecAttribute;
import java.util.ArrayList;
import java.util.Collections;
import org.apache.xml.security.stax.ext.stax.XMLSecNamespace;
import java.util.List;
import org.apache.xml.security.stax.ext.stax.XMLSecStartElement;
import java.io.OutputStream;
import org.apache.xml.security.utils.UnsyncByteArrayOutputStream;
import org.apache.xml.security.stax.ext.Transformer;
import org.apache.xml.security.exceptions.XMLSecurityException;
import org.apache.xml.security.stax.ext.stax.XMLSecEvent;
import java.util.Map;
import org.apache.xml.security.stax.impl.transformer.TransformIdentity;

public abstract class CanonicalizerBase extends TransformIdentity
{
    static final byte[] _END_PI;
    static final byte[] _BEGIN_PI;
    static final byte[] _END_COMM;
    static final byte[] _BEGIN_COMM;
    static final byte[] __XA_;
    static final byte[] __X9_;
    static final byte[] _QUOT_;
    static final byte[] __XD_;
    static final byte[] _GT_;
    static final byte[] _LT_;
    static final byte[] _END_TAG;
    static final byte[] _AMP_;
    static final byte[] EQUAL_STRING;
    static final byte[] NEWLINE;
    protected static final String XML = "xml";
    protected static final String XMLNS = "xmlns";
    protected static final char DOUBLEPOINT = ':';
    private static final Map<String, byte[]> CACHE;
    private final C14NStack<XMLSecEvent> outputStack;
    private boolean includeComments;
    private DocumentLevel currentDocumentLevel;
    protected boolean firstCall;
    
    public CanonicalizerBase(final boolean includeComments) {
        this.outputStack = new C14NStack<XMLSecEvent>();
        this.includeComments = false;
        this.currentDocumentLevel = DocumentLevel.NODE_BEFORE_DOCUMENT_ELEMENT;
        this.firstCall = true;
        this.includeComments = includeComments;
    }
    
    @Override
    public void setProperties(final Map<String, Object> properties) throws XMLSecurityException {
        throw new UnsupportedOperationException("InclusiveNamespace-PrefixList not supported");
    }
    
    @Override
    public void setTransformer(final Transformer transformer) throws XMLSecurityException {
        this.setOutputStream(new UnsyncByteArrayOutputStream());
        super.setTransformer(transformer);
    }
    
    protected List<XMLSecNamespace> getCurrentUtilizedNamespaces(final XMLSecStartElement xmlSecStartElement, final C14NStack<XMLSecEvent> outputStack) {
        List<XMLSecNamespace> utilizedNamespaces = Collections.emptyList();
        final XMLSecNamespace elementNamespace = xmlSecStartElement.getElementNamespace();
        final XMLSecNamespace found = (XMLSecNamespace)outputStack.containsOnStack(elementNamespace);
        if (found == null || found.getNamespaceURI() == null || !found.getNamespaceURI().equals(elementNamespace.getNamespaceURI())) {
            utilizedNamespaces = new ArrayList<XMLSecNamespace>(2);
            utilizedNamespaces.add(elementNamespace);
            outputStack.peek().add(elementNamespace);
        }
        final List<XMLSecNamespace> declaredNamespaces = xmlSecStartElement.getOnElementDeclaredNamespaces();
        for (int i = 0; i < declaredNamespaces.size(); ++i) {
            final XMLSecNamespace comparableNamespace = declaredNamespaces.get(i);
            final XMLSecNamespace resultNamespace = (XMLSecNamespace)outputStack.containsOnStack(comparableNamespace);
            if (resultNamespace == null || resultNamespace.getNamespaceURI() == null || !resultNamespace.getNamespaceURI().equals(comparableNamespace.getNamespaceURI())) {
                if (utilizedNamespaces == Collections.emptyList()) {
                    utilizedNamespaces = new ArrayList<XMLSecNamespace>(2);
                }
                utilizedNamespaces.add(comparableNamespace);
                outputStack.peek().add(comparableNamespace);
            }
        }
        final List<XMLSecAttribute> comparableAttributes = xmlSecStartElement.getOnElementDeclaredAttributes();
        for (int j = 0; j < comparableAttributes.size(); ++j) {
            final XMLSecAttribute xmlSecAttribute = comparableAttributes.get(j);
            final XMLSecNamespace attributeNamespace = xmlSecAttribute.getAttributeNamespace();
            if (!"xml".equals(attributeNamespace.getPrefix())) {
                if (attributeNamespace.getNamespaceURI() != null) {
                    if (!attributeNamespace.getNamespaceURI().isEmpty()) {
                        final XMLSecNamespace resultNamespace2 = (XMLSecNamespace)outputStack.containsOnStack(attributeNamespace);
                        if (resultNamespace2 == null || resultNamespace2.getNamespaceURI() == null || !resultNamespace2.getNamespaceURI().equals(attributeNamespace.getNamespaceURI())) {
                            if (utilizedNamespaces == Collections.emptyList()) {
                                utilizedNamespaces = new ArrayList<XMLSecNamespace>(2);
                            }
                            utilizedNamespaces.add(attributeNamespace);
                            outputStack.peek().add(attributeNamespace);
                        }
                    }
                }
            }
        }
        return utilizedNamespaces;
    }
    
    protected List<XMLSecAttribute> getCurrentUtilizedAttributes(final XMLSecStartElement xmlSecStartElement, final C14NStack<XMLSecEvent> outputStack) {
        final List<XMLSecAttribute> comparableAttributes = xmlSecStartElement.getOnElementDeclaredAttributes();
        if (comparableAttributes.isEmpty()) {
            return Collections.emptyList();
        }
        return new ArrayList<XMLSecAttribute>(comparableAttributes);
    }
    
    protected List<XMLSecNamespace> getInitialUtilizedNamespaces(final XMLSecStartElement xmlSecStartElement, final C14NStack<XMLSecEvent> outputStack) {
        final List<XMLSecNamespace> utilizedNamespaces = new ArrayList<XMLSecNamespace>();
        final List<XMLSecNamespace> visibleNamespaces = new ArrayList<XMLSecNamespace>();
        xmlSecStartElement.getNamespacesFromCurrentScope(visibleNamespaces);
        for (int i = 0; i < visibleNamespaces.size(); ++i) {
            final XMLSecNamespace comparableNamespace = visibleNamespaces.get(i);
            final XMLSecNamespace found = (XMLSecNamespace)outputStack.containsOnStack(comparableNamespace);
            if (found != null) {
                utilizedNamespaces.remove(comparableNamespace);
            }
            outputStack.peek().add(comparableNamespace);
            if (!comparableNamespace.getNamespaceURI().isEmpty() || !comparableNamespace.getPrefix().isEmpty()) {
                utilizedNamespaces.add(comparableNamespace);
            }
        }
        return utilizedNamespaces;
    }
    
    protected List<XMLSecAttribute> getInitialUtilizedAttributes(final XMLSecStartElement xmlSecStartElement, final C14NStack<XMLSecEvent> outputStack) {
        List<XMLSecAttribute> utilizedAttributes = Collections.emptyList();
        final List<XMLSecAttribute> comparableAttributes = new ArrayList<XMLSecAttribute>();
        xmlSecStartElement.getAttributesFromCurrentScope(comparableAttributes);
        for (int i = 0; i < comparableAttributes.size(); ++i) {
            final XMLSecAttribute comparableAttribute = comparableAttributes.get(i);
            if ("xml".equals(comparableAttribute.getName().getPrefix())) {
                if (outputStack.containsOnStack(comparableAttribute) == null) {
                    if (utilizedAttributes == Collections.emptyList()) {
                        utilizedAttributes = new ArrayList<XMLSecAttribute>(2);
                    }
                    utilizedAttributes.add(comparableAttribute);
                    outputStack.peek().add(comparableAttribute);
                }
            }
        }
        final List<XMLSecAttribute> elementAttributes = xmlSecStartElement.getOnElementDeclaredAttributes();
        for (int j = 0; j < elementAttributes.size(); ++j) {
            final XMLSecAttribute comparableAttribute2 = elementAttributes.get(j);
            final QName attributeName = comparableAttribute2.getName();
            if (!"xml".equals(attributeName.getPrefix())) {
                if (utilizedAttributes == Collections.emptyList()) {
                    utilizedAttributes = new ArrayList<XMLSecAttribute>(2);
                }
                utilizedAttributes.add(comparableAttribute2);
            }
        }
        return utilizedAttributes;
    }
    
    @Override
    public XMLSecurityConstants.TransformMethod getPreferredTransformMethod(final XMLSecurityConstants.TransformMethod forInput) {
        switch (forInput) {
            case XMLSecEvent: {
                return XMLSecurityConstants.TransformMethod.XMLSecEvent;
            }
            case InputStream: {
                return XMLSecurityConstants.TransformMethod.InputStream;
            }
            default: {
                throw new IllegalArgumentException("Unsupported class " + forInput.name());
            }
        }
    }
    
    @Override
    public void transform(final XMLSecEvent xmlSecEvent) throws XMLStreamException {
        try {
            final OutputStream outputStream = this.getOutputStream();
            switch (xmlSecEvent.getEventType()) {
                case 1: {
                    final XMLSecStartElement xmlSecStartElement = xmlSecEvent.asStartElement();
                    this.currentDocumentLevel = DocumentLevel.NODE_NOT_BEFORE_OR_AFTER_DOCUMENT_ELEMENT;
                    this.outputStack.push((List<Comparable>)Collections.emptyList());
                    List<XMLSecNamespace> utilizedNamespaces;
                    List<XMLSecAttribute> utilizedAttributes;
                    if (this.firstCall) {
                        utilizedNamespaces = new ArrayList<XMLSecNamespace>();
                        utilizedAttributes = new ArrayList<XMLSecAttribute>();
                        this.outputStack.peek().add(XMLSecEventFactory.createXMLSecNamespace(null, ""));
                        this.outputStack.push((List<Comparable>)Collections.emptyList());
                        utilizedNamespaces.addAll(this.getInitialUtilizedNamespaces(xmlSecStartElement, this.outputStack));
                        utilizedAttributes.addAll(this.getInitialUtilizedAttributes(xmlSecStartElement, this.outputStack));
                        this.firstCall = false;
                    }
                    else {
                        utilizedNamespaces = this.getCurrentUtilizedNamespaces(xmlSecStartElement, this.outputStack);
                        utilizedAttributes = this.getCurrentUtilizedAttributes(xmlSecStartElement, this.outputStack);
                    }
                    outputStream.write(60);
                    final String prefix = xmlSecStartElement.getName().getPrefix();
                    if (prefix != null && !prefix.isEmpty()) {
                        UtfHelpper.writeByte(prefix, outputStream, CanonicalizerBase.CACHE);
                        outputStream.write(58);
                    }
                    final String name = xmlSecStartElement.getName().getLocalPart();
                    UtfHelpper.writeByte(name, outputStream, CanonicalizerBase.CACHE);
                    if (!utilizedNamespaces.isEmpty()) {
                        Collections.sort(utilizedNamespaces);
                        for (int i = 0; i < utilizedNamespaces.size(); ++i) {
                            final XMLSecNamespace xmlSecNamespace = utilizedNamespaces.get(i);
                            if (!this.namespaceIsAbsolute(xmlSecNamespace.getNamespaceURI())) {
                                throw new XMLStreamException("namespace is relative encountered: " + xmlSecNamespace.getNamespaceURI());
                            }
                            if (xmlSecNamespace.isDefaultNamespaceDeclaration()) {
                                outputAttrToWriter(null, "xmlns", xmlSecNamespace.getNamespaceURI(), outputStream, CanonicalizerBase.CACHE);
                            }
                            else {
                                outputAttrToWriter("xmlns", xmlSecNamespace.getPrefix(), xmlSecNamespace.getNamespaceURI(), outputStream, CanonicalizerBase.CACHE);
                            }
                        }
                    }
                    if (!utilizedAttributes.isEmpty()) {
                        Collections.sort(utilizedAttributes);
                        for (int i = 0; i < utilizedAttributes.size(); ++i) {
                            final XMLSecAttribute xmlSecAttribute = utilizedAttributes.get(i);
                            final QName attributeName = xmlSecAttribute.getName();
                            final String attributeNamePrefix = attributeName.getPrefix();
                            if (attributeNamePrefix != null && !attributeNamePrefix.isEmpty()) {
                                outputAttrToWriter(attributeNamePrefix, attributeName.getLocalPart(), xmlSecAttribute.getValue(), outputStream, CanonicalizerBase.CACHE);
                            }
                            else {
                                outputAttrToWriter(null, attributeName.getLocalPart(), xmlSecAttribute.getValue(), outputStream, CanonicalizerBase.CACHE);
                            }
                        }
                    }
                    outputStream.write(62);
                    break;
                }
                case 2: {
                    final XMLSecEndElement xmlSecEndElement = xmlSecEvent.asEndElement();
                    final String localPrefix = xmlSecEndElement.getName().getPrefix();
                    outputStream.write(CanonicalizerBase._END_TAG);
                    if (localPrefix != null && !localPrefix.isEmpty()) {
                        UtfHelpper.writeByte(localPrefix, outputStream, CanonicalizerBase.CACHE);
                        outputStream.write(58);
                    }
                    UtfHelpper.writeByte(xmlSecEndElement.getName().getLocalPart(), outputStream, CanonicalizerBase.CACHE);
                    outputStream.write(62);
                    this.outputStack.pop();
                    if (this.outputStack.size() == 1) {
                        this.currentDocumentLevel = DocumentLevel.NODE_AFTER_DOCUMENT_ELEMENT;
                        break;
                    }
                    break;
                }
                case 3: {
                    outputPItoWriter((XMLSecProcessingInstruction)xmlSecEvent, outputStream, this.currentDocumentLevel);
                    break;
                }
                case 4: {
                    if (this.currentDocumentLevel == DocumentLevel.NODE_NOT_BEFORE_OR_AFTER_DOCUMENT_ELEMENT) {
                        outputTextToWriter(xmlSecEvent.asCharacters().getText(), outputStream);
                        break;
                    }
                    break;
                }
                case 5: {
                    if (this.includeComments) {
                        outputCommentToWriter((XMLSecComment)xmlSecEvent, outputStream, this.currentDocumentLevel);
                        break;
                    }
                    break;
                }
                case 6: {
                    if (this.currentDocumentLevel == DocumentLevel.NODE_NOT_BEFORE_OR_AFTER_DOCUMENT_ELEMENT) {
                        outputTextToWriter(xmlSecEvent.asCharacters().getText(), outputStream);
                        break;
                    }
                    break;
                }
                case 7: {
                    this.currentDocumentLevel = DocumentLevel.NODE_BEFORE_DOCUMENT_ELEMENT;
                }
                case 9: {
                    throw new XMLStreamException("illegal event :" + XMLSecurityUtils.getXMLEventAsString(xmlSecEvent));
                }
                case 10: {
                    throw new XMLStreamException("illegal event :" + XMLSecurityUtils.getXMLEventAsString(xmlSecEvent));
                }
                case 12: {
                    outputTextToWriter(xmlSecEvent.asCharacters().getData(), outputStream);
                    break;
                }
                case 13: {
                    throw new XMLStreamException("illegal event :" + XMLSecurityUtils.getXMLEventAsString(xmlSecEvent));
                }
                case 14: {
                    throw new XMLStreamException("illegal event :" + XMLSecurityUtils.getXMLEventAsString(xmlSecEvent));
                }
                case 15: {
                    throw new XMLStreamException("illegal event :" + XMLSecurityUtils.getXMLEventAsString(xmlSecEvent));
                }
            }
        }
        catch (final IOException e) {
            throw new XMLStreamException(e);
        }
    }
    
    @Override
    public void transform(final InputStream inputStream) throws XMLStreamException {
        final XMLEventReaderInputProcessor xmlEventReaderInputProcessor = new XMLEventReaderInputProcessor(null, TransformIdentity.getXmlInputFactory().createXMLStreamReader(inputStream));
        try {
            XMLSecEvent xmlSecEvent;
            do {
                xmlSecEvent = xmlEventReaderInputProcessor.processEvent(null);
                this.transform(xmlSecEvent);
            } while (xmlSecEvent.getEventType() != 8);
        }
        catch (final XMLSecurityException e) {
            throw new XMLStreamException(e);
        }
    }
    
    @Override
    public void doFinal() throws XMLStreamException {
        if (this.getTransformer() != null) {
            final UnsyncByteArrayOutputStream baos = (UnsyncByteArrayOutputStream)this.getOutputStream();
            try {
                final InputStream is = new UnsyncByteArrayInputStream(baos.toByteArray());
                Throwable t = null;
                try {
                    this.getTransformer().transform(is);
                    this.getTransformer().doFinal();
                }
                catch (final Throwable t2) {
                    t = t2;
                    throw t2;
                }
                finally {
                    if (t != null) {
                        try {
                            is.close();
                        }
                        catch (final Throwable exception) {
                            t.addSuppressed(exception);
                        }
                    }
                    else {
                        is.close();
                    }
                }
            }
            catch (final IOException ex) {
                throw new XMLStreamException(ex);
            }
        }
    }
    
    protected static void outputAttrToWriter(final String prefix, final String name, final String value, final OutputStream writer, final Map<String, byte[]> CACHE) throws IOException {
        writer.write(32);
        if (prefix != null) {
            UtfHelpper.writeByte(prefix, writer, CACHE);
            UtfHelpper.writeCodePointToUtf8(58, writer);
        }
        UtfHelpper.writeByte(name, writer, CACHE);
        writer.write(CanonicalizerBase.EQUAL_STRING);
        final int length = value.length();
        int i = 0;
        while (i < length) {
            final int c = value.codePointAt(i);
            i += Character.charCount(c);
            byte[] toWrite = null;
            switch (c) {
                case 38: {
                    toWrite = CanonicalizerBase._AMP_;
                    break;
                }
                case 60: {
                    toWrite = CanonicalizerBase._LT_;
                    break;
                }
                case 34: {
                    toWrite = CanonicalizerBase._QUOT_;
                    break;
                }
                case 9: {
                    toWrite = CanonicalizerBase.__X9_;
                    break;
                }
                case 10: {
                    toWrite = CanonicalizerBase.__XA_;
                    break;
                }
                case 13: {
                    toWrite = CanonicalizerBase.__XD_;
                    break;
                }
                default: {
                    if (c < 128) {
                        writer.write(c);
                        continue;
                    }
                    UtfHelpper.writeCodePointToUtf8(c, writer);
                    continue;
                }
            }
            writer.write(toWrite);
        }
        writer.write(34);
    }
    
    protected static void outputTextToWriter(final String text, final OutputStream writer) throws IOException {
        final int length = text.length();
        int i = 0;
        while (i < length) {
            final int c = text.codePointAt(i);
            i += Character.charCount(c);
            byte[] toWrite = null;
            switch (c) {
                case 38: {
                    toWrite = CanonicalizerBase._AMP_;
                    break;
                }
                case 60: {
                    toWrite = CanonicalizerBase._LT_;
                    break;
                }
                case 62: {
                    toWrite = CanonicalizerBase._GT_;
                    break;
                }
                case 13: {
                    toWrite = CanonicalizerBase.__XD_;
                    break;
                }
                default: {
                    if (c < 128) {
                        writer.write(c);
                        continue;
                    }
                    UtfHelpper.writeCodePointToUtf8(c, writer);
                    continue;
                }
            }
            writer.write(toWrite);
        }
    }
    
    protected static void outputTextToWriter(final char[] text, final OutputStream writer) throws IOException {
        for (int length = text.length, i = 0; i < length; ++i) {
            int c;
            if (Character.isHighSurrogate(text[i]) && i + 1 != length && Character.isLowSurrogate(text[i + 1])) {
                c = Character.toCodePoint(text[i], text[++i]);
            }
            else {
                c = text[i];
            }
            byte[] toWrite = null;
            switch (c) {
                case 38: {
                    toWrite = CanonicalizerBase._AMP_;
                    break;
                }
                case 60: {
                    toWrite = CanonicalizerBase._LT_;
                    break;
                }
                case 62: {
                    toWrite = CanonicalizerBase._GT_;
                    break;
                }
                case 13: {
                    toWrite = CanonicalizerBase.__XD_;
                    break;
                }
                default: {
                    if (c < 128) {
                        writer.write(c);
                        continue;
                    }
                    UtfHelpper.writeCodePointToUtf8(c, writer);
                    continue;
                }
            }
            writer.write(toWrite);
        }
    }
    
    protected static void outputPItoWriter(final XMLSecProcessingInstruction currentPI, final OutputStream writer, final DocumentLevel position) throws IOException {
        if (position == DocumentLevel.NODE_AFTER_DOCUMENT_ELEMENT) {
            writer.write(CanonicalizerBase.NEWLINE);
        }
        writer.write(CanonicalizerBase._BEGIN_PI);
        final String target = currentPI.getTarget();
        int length = target.length();
        int i = 0;
        while (i < length) {
            final int c = target.codePointAt(i);
            i += Character.charCount(c);
            if (c == 13) {
                writer.write(CanonicalizerBase.__XD_);
            }
            else if (c < 128) {
                writer.write(c);
            }
            else {
                UtfHelpper.writeCodePointToUtf8(c, writer);
            }
        }
        final String data = currentPI.getData();
        length = data.length();
        if (length > 0) {
            writer.write(32);
            int j = 0;
            while (j < length) {
                final int c2 = data.codePointAt(j);
                j += Character.charCount(c2);
                if (c2 == 13) {
                    writer.write(CanonicalizerBase.__XD_);
                }
                else {
                    UtfHelpper.writeCodePointToUtf8(c2, writer);
                }
            }
        }
        writer.write(CanonicalizerBase._END_PI);
        if (position == DocumentLevel.NODE_BEFORE_DOCUMENT_ELEMENT) {
            writer.write(CanonicalizerBase.NEWLINE);
        }
    }
    
    protected static void outputCommentToWriter(final XMLSecComment currentComment, final OutputStream writer, final DocumentLevel position) throws IOException {
        if (position == DocumentLevel.NODE_AFTER_DOCUMENT_ELEMENT) {
            writer.write(CanonicalizerBase.NEWLINE);
        }
        writer.write(CanonicalizerBase._BEGIN_COMM);
        final String data = currentComment.getText();
        final int length = data.length();
        int i = 0;
        while (i < length) {
            final int c = data.codePointAt(i);
            i += Character.charCount(c);
            if (c == 13) {
                writer.write(CanonicalizerBase.__XD_);
            }
            else if (c < 128) {
                writer.write(c);
            }
            else {
                UtfHelpper.writeCodePointToUtf8(c, writer);
            }
        }
        writer.write(CanonicalizerBase._END_COMM);
        if (position == DocumentLevel.NODE_BEFORE_DOCUMENT_ELEMENT) {
            writer.write(CanonicalizerBase.NEWLINE);
        }
    }
    
    private boolean namespaceIsAbsolute(final String namespaceValue) {
        return namespaceValue.isEmpty() || namespaceValue.indexOf(58) > 0;
    }
    
    static {
        _END_PI = new byte[] { 63, 62 };
        _BEGIN_PI = new byte[] { 60, 63 };
        _END_COMM = new byte[] { 45, 45, 62 };
        _BEGIN_COMM = new byte[] { 60, 33, 45, 45 };
        __XA_ = new byte[] { 38, 35, 120, 65, 59 };
        __X9_ = new byte[] { 38, 35, 120, 57, 59 };
        _QUOT_ = new byte[] { 38, 113, 117, 111, 116, 59 };
        __XD_ = new byte[] { 38, 35, 120, 68, 59 };
        _GT_ = new byte[] { 38, 103, 116, 59 };
        _LT_ = new byte[] { 38, 108, 116, 59 };
        _END_TAG = new byte[] { 60, 47 };
        _AMP_ = new byte[] { 38, 97, 109, 112, 59 };
        EQUAL_STRING = new byte[] { 61, 34 };
        NEWLINE = new byte[] { 10 };
        CACHE = Collections.synchronizedMap(new WeakHashMap<String, byte[]>());
    }
    
    private enum DocumentLevel
    {
        NODE_BEFORE_DOCUMENT_ELEMENT, 
        NODE_NOT_BEFORE_OR_AFTER_DOCUMENT_ELEMENT, 
        NODE_AFTER_DOCUMENT_ELEMENT;
    }
    
    public static class C14NStack<E> extends ArrayDeque<List<Comparable>>
    {
        public Object containsOnStack(final Object o) {
            for (final List list : this) {
                if (list.isEmpty()) {
                    continue;
                }
                final int idx = list.lastIndexOf(o);
                if (idx != -1) {
                    return list.get(idx);
                }
            }
            return null;
        }
        
        @Override
        public List<Comparable> peek() {
            List<Comparable> list = super.peekFirst();
            if (list == Collections.emptyList()) {
                super.removeFirst();
                list = new ArrayList<Comparable>();
                super.addFirst(list);
            }
            return list;
        }
        
        @Override
        public List<Comparable> peekFirst() {
            throw new UnsupportedOperationException("Use peek()");
        }
    }
}
