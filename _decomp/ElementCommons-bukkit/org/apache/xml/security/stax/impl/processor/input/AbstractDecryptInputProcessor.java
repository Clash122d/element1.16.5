// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.stax.impl.processor.input;

import javax.security.auth.DestroyFailedException;
import javax.security.auth.Destroyable;
import java.io.OutputStreamWriter;
import java.nio.charset.Charset;
import ru.elementcraft.commons.__libraries__.org.apache.commons.codec.binary.Base64OutputStream;
import org.apache.xml.security.stax.impl.util.ReplaceableOuputStream;
import org.apache.xml.security.stax.impl.util.IVSplittingOutputStream;
import javax.crypto.BadPaddingException;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.CipherOutputStream;
import java.io.OutputStream;
import org.apache.xml.security.stax.impl.util.FullyBufferedOutputStream;
import java.io.PipedInputStream;
import java.io.PipedOutputStream;
import org.apache.xml.security.stax.ext.UncheckedXMLSecurityException;
import org.apache.xml.security.stax.config.ConfigurationProperties;
import org.slf4j.LoggerFactory;
import javax.xml.stream.events.Attribute;
import org.apache.xml.security.stax.ext.InboundSecurityContext;
import org.apache.xml.security.stax.securityToken.SecurityTokenProvider;
import org.apache.xml.security.stax.securityToken.SecurityTokenConstants;
import org.apache.xml.security.stax.securityToken.SecurityTokenFactory;
import org.apache.xml.security.binding.xmlenc.EncryptedKeyType;
import java.security.GeneralSecurityException;
import java.security.NoSuchProviderException;
import javax.crypto.NoSuchPaddingException;
import java.security.NoSuchAlgorithmException;
import org.apache.xml.security.utils.UnsyncByteArrayInputStream;
import org.apache.xml.security.stax.ext.stax.XMLSecNamespace;
import javax.xml.stream.XMLStreamReader;
import java.security.Key;
import javax.xml.bind.Unmarshaller;
import java.util.Deque;
import javax.crypto.Cipher;
import org.apache.xml.security.stax.securityToken.InboundSecurityToken;
import org.apache.xml.security.binding.xmlenc.EncryptedDataType;
import org.apache.xml.security.stax.ext.stax.XMLSecStartElement;
import java.nio.charset.StandardCharsets;
import org.apache.xml.security.stax.impl.util.MultiInputStream;
import java.io.InputStream;
import javax.xml.stream.XMLInputFactory;
import java.io.IOException;
import javax.xml.bind.JAXBException;
import org.apache.xml.security.binding.xop.Include;
import javax.xml.stream.XMLEventReader;
import org.apache.xml.security.stax.impl.XMLSecurityEventReader;
import org.apache.xml.security.stax.ext.stax.XMLSecEventFactory;
import org.apache.xml.security.stax.ext.SecurePart;
import org.apache.xml.security.algorithms.JCEMapper;
import org.apache.xml.security.stax.ext.InputProcessor;
import org.apache.xml.security.stax.ext.XMLSecurityConstants;
import javax.xml.stream.XMLStreamException;
import org.apache.xml.security.stax.ext.InputProcessorChain;
import java.util.Iterator;
import org.apache.xml.security.stax.ext.XMLSecurityUtils;
import javax.xml.bind.JAXBElement;
import java.util.ArrayList;
import java.util.HashMap;
import org.apache.xml.security.binding.xmlenc.ReferenceList;
import org.apache.xml.security.exceptions.XMLSecurityException;
import org.apache.xml.security.stax.impl.util.IDGenerator;
import org.apache.xml.security.stax.ext.XMLSecurityProperties;
import org.apache.xml.security.stax.ext.stax.XMLSecEvent;
import java.util.ArrayDeque;
import javax.xml.namespace.QName;
import java.util.List;
import org.apache.xml.security.binding.xmlenc.ReferenceType;
import java.util.Map;
import org.apache.xml.security.binding.xmldsig.KeyInfoType;
import org.slf4j.Logger;
import org.apache.xml.security.stax.ext.AbstractInputProcessor;

public abstract class AbstractDecryptInputProcessor extends AbstractInputProcessor
{
    private static final transient Logger LOG;
    protected static final Integer maximumAllowedXMLStructureDepth;
    protected static final Integer maximumAllowedEncryptedDataEvents;
    private final KeyInfoType keyInfoType;
    private final Map<String, ReferenceType> references;
    private final List<ReferenceType> processedReferences;
    private final String uuid;
    private final QName wrapperElementName;
    private final ArrayDeque<XMLSecEvent> tmpXmlEventList;
    
    public AbstractDecryptInputProcessor(final XMLSecurityProperties securityProperties) throws XMLSecurityException {
        super(securityProperties);
        this.uuid = IDGenerator.generateID(null);
        this.wrapperElementName = new QName("http://dummy", "dummy", this.uuid);
        this.tmpXmlEventList = new ArrayDeque<XMLSecEvent>();
        this.keyInfoType = null;
        this.references = null;
        this.processedReferences = null;
    }
    
    public AbstractDecryptInputProcessor(final KeyInfoType keyInfoType, final ReferenceList referenceList, final XMLSecurityProperties securityProperties) throws XMLSecurityException {
        super(securityProperties);
        this.uuid = IDGenerator.generateID(null);
        this.wrapperElementName = new QName("http://dummy", "dummy", this.uuid);
        this.tmpXmlEventList = new ArrayDeque<XMLSecEvent>();
        this.keyInfoType = keyInfoType;
        final List<JAXBElement<ReferenceType>> dataReferenceOrKeyReference = referenceList.getDataReferenceOrKeyReference();
        this.references = new HashMap<String, ReferenceType>(dataReferenceOrKeyReference.size() + 1);
        this.processedReferences = new ArrayList<ReferenceType>(dataReferenceOrKeyReference.size());
        final Iterator<JAXBElement<ReferenceType>> referenceTypeIterator = dataReferenceOrKeyReference.iterator();
        while (referenceTypeIterator.hasNext()) {
            final ReferenceType referenceType = (ReferenceType)referenceTypeIterator.next().getValue();
            if (referenceType.getURI() == null) {
                throw new XMLSecurityException("stax.emptyReferenceURI");
            }
            this.references.put(XMLSecurityUtils.dropReferenceMarker(referenceType.getURI()), referenceType);
        }
    }
    
    public Map<String, ReferenceType> getReferences() {
        return this.references;
    }
    
    public List<ReferenceType> getProcessedReferences() {
        return this.processedReferences;
    }
    
    @Override
    public XMLSecEvent processHeaderEvent(final InputProcessorChain inputProcessorChain) throws XMLStreamException, XMLSecurityException {
        return this.processEvent(inputProcessorChain, true);
    }
    
    @Override
    public XMLSecEvent processEvent(final InputProcessorChain inputProcessorChain) throws XMLStreamException, XMLSecurityException {
        return this.processEvent(inputProcessorChain, false);
    }
    
    private XMLSecEvent processEvent(final InputProcessorChain inputProcessorChain, final boolean isSecurityHeaderEvent) throws XMLStreamException, XMLSecurityException {
        if (!this.tmpXmlEventList.isEmpty()) {
            return this.tmpXmlEventList.pollLast();
        }
        XMLSecEvent xmlSecEvent = isSecurityHeaderEvent ? inputProcessorChain.processHeaderEvent() : inputProcessorChain.processEvent();
        boolean encryptedHeader = false;
        if (xmlSecEvent.getEventType() == 1) {
            XMLSecStartElement xmlSecStartElement = xmlSecEvent.asStartElement();
            if (xmlSecStartElement.getName().equals(XMLSecurityConstants.TAG_wsse11_EncryptedHeader)) {
                xmlSecEvent = this.readAndBufferEncryptedHeader(inputProcessorChain, isSecurityHeaderEvent, xmlSecEvent);
                xmlSecStartElement = xmlSecEvent.asStartElement();
                encryptedHeader = true;
            }
            if (xmlSecStartElement.getName().equals(XMLSecurityConstants.TAG_xenc_EncryptedData)) {
                ReferenceType referenceType = null;
                if (this.references != null) {
                    referenceType = this.matchesReferenceId(xmlSecStartElement);
                    if (referenceType == null) {
                        if (!this.tmpXmlEventList.isEmpty()) {
                            return this.tmpXmlEventList.pollLast();
                        }
                        return xmlSecEvent;
                    }
                    else {
                        if (this.processedReferences.contains(referenceType)) {
                            throw new XMLSecurityException("signature.Verification.MultipleIDs");
                        }
                        this.processedReferences.add(referenceType);
                    }
                }
                this.tmpXmlEventList.clear();
                final InputProcessorChain subInputProcessorChain = inputProcessorChain.createSubChain(this);
                final EncryptedDataType encryptedDataType = this.parseEncryptedDataStructure(isSecurityHeaderEvent, xmlSecEvent, subInputProcessorChain);
                if (encryptedDataType.getId() == null) {
                    encryptedDataType.setId(IDGenerator.generateID(null));
                }
                final InboundSecurityToken inboundSecurityToken = this.getSecurityToken(inputProcessorChain, xmlSecStartElement, encryptedDataType);
                this.handleSecurityToken(inboundSecurityToken, inputProcessorChain.getSecurityContext(), encryptedDataType);
                final String algorithmURI = encryptedDataType.getEncryptionMethod().getAlgorithm();
                final int ivLength = JCEMapper.getIVLengthFromURI(algorithmURI) / 8;
                final Cipher symCipher = this.getCipher(algorithmURI);
                if (encryptedDataType.getCipherData().getCipherReference() != null) {
                    this.handleCipherReference(inputProcessorChain, encryptedDataType, symCipher, inboundSecurityToken);
                    subInputProcessorChain.reset();
                    return isSecurityHeaderEvent ? subInputProcessorChain.processHeaderEvent() : subInputProcessorChain.processEvent();
                }
                XMLSecStartElement parentXMLSecStartElement = xmlSecStartElement.getParentXMLSecStartElement();
                if (encryptedHeader) {
                    parentXMLSecStartElement = parentXMLSecStartElement.getParentXMLSecStartElement();
                }
                final AbstractDecryptedEventReaderInputProcessor decryptedEventReaderInputProcessor = this.newDecryptedEventReaderInputProcessor(encryptedHeader, parentXMLSecStartElement, encryptedDataType, inboundSecurityToken, inputProcessorChain.getSecurityContext());
                inputProcessorChain.addProcessor(decryptedEventReaderInputProcessor);
                inputProcessorChain.getDocumentContext().setIsInEncryptedContent(inputProcessorChain.getProcessors().indexOf(decryptedEventReaderInputProcessor), decryptedEventReaderInputProcessor);
                if (SecurePart.Modifier.Content.getModifier().equals(encryptedDataType.getType())) {
                    this.handleEncryptedContent(inputProcessorChain, xmlSecStartElement.getParentXMLSecStartElement(), inboundSecurityToken, encryptedDataType);
                }
                XMLSecEvent nextEvent = null;
                subInputProcessorChain.reset();
                if (isSecurityHeaderEvent) {
                    nextEvent = subInputProcessorChain.processHeaderEvent();
                }
                else {
                    nextEvent = subInputProcessorChain.processEvent();
                }
                InputStream decryptInputStream = null;
                InputStream prologInputStream = null;
                InputStream epilogInputStream = null;
                Label_0764: {
                    if (nextEvent.isStartElement() && nextEvent.asStartElement().getName().equals(XMLSecurityConstants.TAG_XOP_INCLUDE)) {
                        try {
                            final Deque<XMLSecEvent> xmlSecEvents = new ArrayDeque<XMLSecEvent>();
                            xmlSecEvents.push(nextEvent);
                            xmlSecEvents.push(XMLSecEventFactory.createXmlSecEndElement(XMLSecurityConstants.TAG_XOP_INCLUDE));
                            final Unmarshaller unmarshaller = XMLSecurityConstants.getJaxbUnmarshaller(this.getSecurityProperties().isDisableSchemaValidation());
                            final JAXBElement<Include> includeJAXBElement = (JAXBElement<Include>)unmarshaller.unmarshal((XMLEventReader)new XMLSecurityEventReader(xmlSecEvents, 0));
                            final Include include = (Include)includeJAXBElement.getValue();
                            final String href = include.getHref();
                            decryptInputStream = this.handleXOPInclude(inputProcessorChain, encryptedDataType, href, symCipher, inboundSecurityToken);
                            break Label_0764;
                        }
                        catch (final JAXBException e) {
                            throw new XMLSecurityException((Exception)e);
                        }
                    }
                    final DecryptionThread decryptionThread = new DecryptionThread(subInputProcessorChain, isSecurityHeaderEvent, nextEvent);
                    Key decryptionKey = inboundSecurityToken.getSecretKey(algorithmURI, XMLSecurityConstants.Enc, encryptedDataType.getId());
                    decryptionKey = XMLSecurityUtils.prepareSecretKey(algorithmURI, decryptionKey.getEncoded());
                    decryptionThread.setSecretKey(decryptionKey);
                    decryptionThread.setSymmetricCipher(symCipher);
                    decryptionThread.setIvLength(ivLength);
                    final Thread thread = new Thread(decryptionThread);
                    thread.setPriority(6);
                    thread.setName("decryption thread");
                    thread.setUncaughtExceptionHandler(decryptedEventReaderInputProcessor);
                    decryptedEventReaderInputProcessor.setDecryptionThread(thread);
                    AbstractDecryptInputProcessor.LOG.debug("Starting decryption thread");
                    thread.start();
                    decryptInputStream = decryptionThread.getPipedInputStream();
                    try {
                        prologInputStream = this.writeWrapperStartElement(xmlSecStartElement);
                        epilogInputStream = this.writeWrapperEndElement();
                    }
                    catch (final IOException e2) {
                        throw new XMLSecurityException(e2);
                    }
                }
                decryptInputStream = this.applyTransforms(referenceType, decryptInputStream);
                final XMLStreamReader xmlStreamReader = inputProcessorChain.getSecurityContext().get("XMLInputFactory").createXMLStreamReader(new MultiInputStream(new InputStream[] { prologInputStream, decryptInputStream, epilogInputStream }), StandardCharsets.UTF_8.name());
                this.forwardToWrapperElement(xmlStreamReader);
                decryptedEventReaderInputProcessor.setXmlStreamReader(xmlStreamReader);
                if (isSecurityHeaderEvent) {
                    return decryptedEventReaderInputProcessor.processHeaderEvent(inputProcessorChain);
                }
                return decryptedEventReaderInputProcessor.processEvent(inputProcessorChain);
            }
        }
        return xmlSecEvent;
    }
    
    protected InputStream applyTransforms(final ReferenceType referenceType, final InputStream inputStream) throws XMLSecurityException {
        return inputStream;
    }
    
    private InputStream writeWrapperStartElement(final XMLSecStartElement xmlSecStartElement) throws IOException {
        final StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append('<');
        stringBuilder.append(this.wrapperElementName.getPrefix());
        stringBuilder.append(':');
        stringBuilder.append(this.wrapperElementName.getLocalPart());
        stringBuilder.append(" xmlns:");
        stringBuilder.append(this.wrapperElementName.getPrefix());
        stringBuilder.append("=\"");
        stringBuilder.append(this.wrapperElementName.getNamespaceURI());
        stringBuilder.append('\"');
        final List<XMLSecNamespace> comparableNamespacesToApply = new ArrayList<XMLSecNamespace>();
        final List<XMLSecNamespace> comparableNamespaceList = new ArrayList<XMLSecNamespace>();
        xmlSecStartElement.getNamespacesFromCurrentScope(comparableNamespaceList);
        for (int i = comparableNamespaceList.size() - 1; i >= 0; --i) {
            final XMLSecNamespace comparableNamespace = comparableNamespaceList.get(i);
            if (!comparableNamespacesToApply.contains(comparableNamespace)) {
                comparableNamespacesToApply.add(comparableNamespace);
                stringBuilder.append(' ');
                final String prefix = comparableNamespace.getPrefix();
                final String uri = comparableNamespace.getNamespaceURI();
                if (prefix == null || prefix.isEmpty()) {
                    stringBuilder.append("xmlns=\"");
                    stringBuilder.append(uri);
                    stringBuilder.append('\"');
                }
                else {
                    stringBuilder.append("xmlns:");
                    stringBuilder.append(prefix);
                    stringBuilder.append("=\"");
                    stringBuilder.append(uri);
                    stringBuilder.append('\"');
                }
            }
        }
        stringBuilder.append('>');
        return new UnsyncByteArrayInputStream(stringBuilder.toString().getBytes(StandardCharsets.UTF_8));
    }
    
    private InputStream writeWrapperEndElement() throws IOException {
        final StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("</");
        stringBuilder.append(this.wrapperElementName.getPrefix());
        stringBuilder.append(':');
        stringBuilder.append(this.wrapperElementName.getLocalPart());
        stringBuilder.append('>');
        return new UnsyncByteArrayInputStream(stringBuilder.toString().getBytes(StandardCharsets.UTF_8));
    }
    
    private void forwardToWrapperElement(final XMLStreamReader xmlStreamReader) throws XMLStreamException {
        while (xmlStreamReader.getEventType() != 1 || !xmlStreamReader.getName().equals(this.wrapperElementName)) {
            xmlStreamReader.next();
            if (!xmlStreamReader.hasNext()) {
                return;
            }
        }
        xmlStreamReader.next();
    }
    
    private Cipher getCipher(final String algorithmURI) throws XMLSecurityException {
        Cipher symCipher;
        try {
            final String jceName = JCEMapper.translateURItoJCEID(algorithmURI);
            final String jceProvider = JCEMapper.getJCEProviderFromURI(algorithmURI);
            if (jceName == null) {
                throw new XMLSecurityException("algorithms.NoSuchMap", new Object[] { algorithmURI });
            }
            if (jceProvider != null) {
                symCipher = Cipher.getInstance(jceName, jceProvider);
            }
            else {
                symCipher = Cipher.getInstance(jceName);
            }
        }
        catch (final NoSuchAlgorithmException | NoSuchPaddingException | NoSuchProviderException e) {
            throw new XMLSecurityException(e);
        }
        return symCipher;
    }
    
    private InboundSecurityToken getSecurityToken(final InputProcessorChain inputProcessorChain, final XMLSecStartElement xmlSecStartElement, final EncryptedDataType encryptedDataType) throws XMLSecurityException {
        KeyInfoType keyInfoType = this.keyInfoType;
        if (keyInfoType == null) {
            keyInfoType = encryptedDataType.getKeyInfo();
        }
        if (keyInfoType != null) {
            final EncryptedKeyType encryptedKeyType = XMLSecurityUtils.getQNameType(keyInfoType.getContent(), XMLSecurityConstants.TAG_xenc_EncryptedKey);
            if (encryptedKeyType != null) {
                final XMLEncryptedKeyInputHandler handler = new XMLEncryptedKeyInputHandler();
                handler.handle(inputProcessorChain, encryptedKeyType, xmlSecStartElement, this.getSecurityProperties());
                final SecurityTokenProvider<? extends InboundSecurityToken> securityTokenProvider = inputProcessorChain.getSecurityContext().getSecurityTokenProvider(encryptedKeyType.getId());
                return (InboundSecurityToken)securityTokenProvider.getSecurityToken();
            }
        }
        return SecurityTokenFactory.getInstance().getSecurityToken(keyInfoType, SecurityTokenConstants.KeyUsage_Decryption, this.getSecurityProperties(), inputProcessorChain.getSecurityContext());
    }
    
    private EncryptedDataType parseEncryptedDataStructure(final boolean isSecurityHeaderEvent, final XMLSecEvent xmlSecEvent, final InputProcessorChain subInputProcessorChain) throws XMLStreamException, XMLSecurityException {
        final Deque<XMLSecEvent> xmlSecEvents = new ArrayDeque<XMLSecEvent>();
        xmlSecEvents.push(xmlSecEvent);
        int count = 0;
        int keyInfoCount = 0;
        XMLSecEvent encryptedDataXMLSecEvent;
        do {
            subInputProcessorChain.reset();
            if (isSecurityHeaderEvent) {
                encryptedDataXMLSecEvent = subInputProcessorChain.processHeaderEvent();
            }
            else {
                encryptedDataXMLSecEvent = subInputProcessorChain.processEvent();
            }
            xmlSecEvents.push(encryptedDataXMLSecEvent);
            if (++count >= AbstractDecryptInputProcessor.maximumAllowedEncryptedDataEvents) {
                throw new XMLSecurityException("stax.xmlStructureSizeExceeded", new Object[] { AbstractDecryptInputProcessor.maximumAllowedEncryptedDataEvents });
            }
            if (encryptedDataXMLSecEvent.getEventType() == 1 && encryptedDataXMLSecEvent.asStartElement().getName().equals(XMLSecurityConstants.TAG_dsig_KeyInfo)) {
                ++keyInfoCount;
            }
            else {
                if (encryptedDataXMLSecEvent.getEventType() != 2 || !encryptedDataXMLSecEvent.asEndElement().getName().equals(XMLSecurityConstants.TAG_dsig_KeyInfo)) {
                    continue;
                }
                --keyInfoCount;
            }
        } while (((encryptedDataXMLSecEvent.getEventType() != 1 || !encryptedDataXMLSecEvent.asStartElement().getName().equals(XMLSecurityConstants.TAG_xenc_CipherValue)) && (encryptedDataXMLSecEvent.getEventType() != 2 || !encryptedDataXMLSecEvent.asEndElement().getName().equals(XMLSecurityConstants.TAG_xenc_EncryptedData))) || keyInfoCount != 0);
        xmlSecEvents.push(XMLSecEventFactory.createXmlSecEndElement(XMLSecurityConstants.TAG_xenc_CipherValue));
        xmlSecEvents.push(XMLSecEventFactory.createXmlSecEndElement(XMLSecurityConstants.TAG_xenc_CipherData));
        xmlSecEvents.push(XMLSecEventFactory.createXmlSecEndElement(XMLSecurityConstants.TAG_xenc_EncryptedData));
        EncryptedDataType encryptedDataType;
        try {
            final Unmarshaller unmarshaller = XMLSecurityConstants.getJaxbUnmarshaller(this.getSecurityProperties().isDisableSchemaValidation());
            final JAXBElement<EncryptedDataType> encryptedDataTypeJAXBElement = (JAXBElement<EncryptedDataType>)unmarshaller.unmarshal((XMLEventReader)new XMLSecurityEventReader(xmlSecEvents, 0));
            encryptedDataType = (EncryptedDataType)encryptedDataTypeJAXBElement.getValue();
        }
        catch (final JAXBException e) {
            throw new XMLSecurityException((Exception)e);
        }
        return encryptedDataType;
    }
    
    private XMLSecEvent readAndBufferEncryptedHeader(final InputProcessorChain inputProcessorChain, final boolean isSecurityHeaderEvent, XMLSecEvent xmlSecEvent) throws XMLStreamException, XMLSecurityException {
        final InputProcessorChain subInputProcessorChain = inputProcessorChain.createSubChain(this);
        do {
            this.tmpXmlEventList.push(xmlSecEvent);
            subInputProcessorChain.reset();
            if (isSecurityHeaderEvent) {
                xmlSecEvent = subInputProcessorChain.processHeaderEvent();
            }
            else {
                xmlSecEvent = subInputProcessorChain.processEvent();
            }
        } while (xmlSecEvent.getEventType() != 1 || !xmlSecEvent.asStartElement().getName().equals(XMLSecurityConstants.TAG_xenc_EncryptedData));
        this.tmpXmlEventList.push(xmlSecEvent);
        return xmlSecEvent;
    }
    
    protected abstract AbstractDecryptedEventReaderInputProcessor newDecryptedEventReaderInputProcessor(final boolean p0, final XMLSecStartElement p1, final EncryptedDataType p2, final InboundSecurityToken p3, final InboundSecurityContext p4) throws XMLSecurityException;
    
    protected abstract void handleSecurityToken(final InboundSecurityToken p0, final InboundSecurityContext p1, final EncryptedDataType p2) throws XMLSecurityException;
    
    protected abstract void handleEncryptedContent(final InputProcessorChain p0, final XMLSecStartElement p1, final InboundSecurityToken p2, final EncryptedDataType p3) throws XMLSecurityException;
    
    protected abstract void handleCipherReference(final InputProcessorChain p0, final EncryptedDataType p1, final Cipher p2, final InboundSecurityToken p3) throws XMLSecurityException;
    
    protected abstract InputStream handleXOPInclude(final InputProcessorChain p0, final EncryptedDataType p1, final String p2, final Cipher p3, final InboundSecurityToken p4) throws XMLSecurityException;
    
    protected ReferenceType matchesReferenceId(final XMLSecStartElement xmlSecStartElement) {
        final Attribute refId = this.getReferenceIDAttribute(xmlSecStartElement);
        if (refId != null) {
            return this.references.get(refId.getValue());
        }
        return null;
    }
    
    @Override
    public void doFinal(final InputProcessorChain inputProcessorChain) throws XMLStreamException, XMLSecurityException {
        inputProcessorChain.doFinal();
        if (this.references != null) {
            for (final Map.Entry<String, ReferenceType> referenceTypeEntry : this.references.entrySet()) {
                if (!this.processedReferences.contains(referenceTypeEntry.getValue())) {
                    throw new XMLSecurityException("stax.encryption.unprocessedReferences");
                }
            }
        }
    }
    
    static {
        LOG = LoggerFactory.getLogger((Class)AbstractDecryptInputProcessor.class);
        maximumAllowedXMLStructureDepth = Integer.valueOf(ConfigurationProperties.getProperty("MaximumAllowedXMLStructureDepth"));
        maximumAllowedEncryptedDataEvents = Integer.valueOf(ConfigurationProperties.getProperty("MaximumAllowedEncryptedDataEvents"));
    }
    
    public abstract class AbstractDecryptedEventReaderInputProcessor extends AbstractInputProcessor implements Thread.UncaughtExceptionHandler
    {
        private int currentXMLStructureDepth;
        private XMLStreamReader xmlStreamReader;
        private XMLSecStartElement parentXmlSecStartElement;
        private boolean encryptedHeader;
        private final InboundSecurityToken inboundSecurityToken;
        private boolean rootElementProcessed;
        private EncryptedDataType encryptedDataType;
        private Thread decryptionThread;
        private volatile Throwable thrownException;
        
        public AbstractDecryptedEventReaderInputProcessor(final XMLSecurityProperties securityProperties, final SecurePart.Modifier encryptionModifier, final boolean encryptedHeader, final XMLSecStartElement xmlSecStartElement, final EncryptedDataType encryptedDataType, final AbstractDecryptInputProcessor abstractDecryptInputProcessor, final InboundSecurityToken inboundSecurityToken) {
            super(securityProperties);
            this.encryptedHeader = false;
            this.addAfterProcessor(abstractDecryptInputProcessor);
            this.rootElementProcessed = (encryptionModifier == SecurePart.Modifier.Content);
            this.encryptedHeader = encryptedHeader;
            this.inboundSecurityToken = inboundSecurityToken;
            this.parentXmlSecStartElement = xmlSecStartElement;
            this.encryptedDataType = encryptedDataType;
            if (xmlSecStartElement != null) {
                this.currentXMLStructureDepth = xmlSecStartElement.getDocumentLevel();
            }
        }
        
        public void setDecryptionThread(final Thread decryptionThread) {
            this.decryptionThread = decryptionThread;
        }
        
        public void setXmlStreamReader(final XMLStreamReader xmlStreamReader) {
            this.xmlStreamReader = xmlStreamReader;
        }
        
        @Override
        public XMLSecEvent processHeaderEvent(final InputProcessorChain inputProcessorChain) throws XMLStreamException, XMLSecurityException {
            return this.processEvent(inputProcessorChain, true);
        }
        
        @Override
        public XMLSecEvent processEvent(final InputProcessorChain inputProcessorChain) throws XMLStreamException, XMLSecurityException {
            return this.processEvent(inputProcessorChain, false);
        }
        
        private XMLSecEvent processEvent(final InputProcessorChain inputProcessorChain, final boolean headerEvent) throws XMLStreamException, XMLSecurityException {
            this.testAndThrowUncaughtException();
            XMLSecEvent xmlSecEvent = XMLSecEventFactory.allocate(this.xmlStreamReader, this.parentXmlSecStartElement);
            if (1 == xmlSecEvent.getEventType()) {
                ++this.currentXMLStructureDepth;
                if (this.currentXMLStructureDepth > AbstractDecryptInputProcessor.maximumAllowedXMLStructureDepth) {
                    throw new XMLSecurityException("secureProcessing.MaximumAllowedXMLStructureDepth", new Object[] { AbstractDecryptInputProcessor.maximumAllowedXMLStructureDepth });
                }
                this.parentXmlSecStartElement = xmlSecEvent.asStartElement();
                if (!this.rootElementProcessed) {
                    this.handleEncryptedElement(inputProcessorChain, this.parentXmlSecStartElement, this.inboundSecurityToken, this.encryptedDataType);
                    this.rootElementProcessed = true;
                }
            }
            else if (2 == xmlSecEvent.getEventType()) {
                --this.currentXMLStructureDepth;
                if (this.parentXmlSecStartElement != null) {
                    this.parentXmlSecStartElement = this.parentXmlSecStartElement.getParentXMLSecStartElement();
                }
                if (xmlSecEvent.asEndElement().getName().equals(AbstractDecryptInputProcessor.this.wrapperElementName)) {
                    final InputProcessorChain subInputProcessorChain = inputProcessorChain.createSubChain(this);
                    QName endElement;
                    if (this.encryptedHeader) {
                        endElement = XMLSecurityConstants.TAG_wsse11_EncryptedHeader;
                    }
                    else {
                        endElement = XMLSecurityConstants.TAG_xenc_EncryptedData;
                    }
                    XMLSecEvent endEvent;
                    do {
                        subInputProcessorChain.reset();
                        if (headerEvent) {
                            endEvent = subInputProcessorChain.processHeaderEvent();
                        }
                        else {
                            endEvent = subInputProcessorChain.processEvent();
                        }
                    } while (endEvent.getEventType() != 2 || !endEvent.asEndElement().getName().equals(endElement));
                    inputProcessorChain.getDocumentContext().unsetIsInEncryptedContent(this);
                    if (headerEvent) {
                        xmlSecEvent = inputProcessorChain.processHeaderEvent();
                    }
                    else {
                        xmlSecEvent = inputProcessorChain.processEvent();
                    }
                    if (this.decryptionThread != null) {
                        try {
                            this.decryptionThread.join();
                        }
                        catch (final InterruptedException e) {
                            throw new XMLStreamException(e);
                        }
                        this.testAndThrowUncaughtException();
                    }
                    inputProcessorChain.removeProcessor(this);
                }
            }
            this.xmlStreamReader.next();
            return xmlSecEvent;
        }
        
        protected abstract void handleEncryptedElement(final InputProcessorChain p0, final XMLSecStartElement p1, final InboundSecurityToken p2, final EncryptedDataType p3) throws XMLSecurityException;
        
        @Override
        public void uncaughtException(final Thread t, final Throwable e) {
            this.thrownException = e;
        }
        
        private void testAndThrowUncaughtException() throws XMLStreamException {
            if (this.thrownException == null) {
                return;
            }
            if (this.thrownException instanceof UncheckedXMLSecurityException) {
                final UncheckedXMLSecurityException uxse = (UncheckedXMLSecurityException)this.thrownException;
                throw new XMLStreamException(uxse.getCause());
            }
            throw new XMLStreamException(this.thrownException.getCause());
        }
    }
    
    static class DecryptionThread implements Runnable
    {
        private final InputProcessorChain inputProcessorChain;
        private final boolean header;
        private final PipedOutputStream pipedOutputStream;
        private final PipedInputStream pipedInputStream;
        private Cipher symmetricCipher;
        private int ivLength;
        private Key secretKey;
        private final XMLSecEvent firstEvent;
        
        protected DecryptionThread(final InputProcessorChain inputProcessorChain, final boolean header, final XMLSecEvent firstEvent) throws XMLStreamException, XMLSecurityException {
            this.inputProcessorChain = inputProcessorChain;
            this.header = header;
            this.firstEvent = firstEvent;
            this.pipedInputStream = new PipedInputStream(40960);
            try {
                this.pipedOutputStream = new PipedOutputStream(this.pipedInputStream);
            }
            catch (final IOException e) {
                throw new XMLStreamException(e);
            }
        }
        
        public PipedInputStream getPipedInputStream() {
            return this.pipedInputStream;
        }
        
        private XMLSecEvent processNextEvent() throws XMLSecurityException, XMLStreamException {
            this.inputProcessorChain.reset();
            if (this.header) {
                return this.inputProcessorChain.processHeaderEvent();
            }
            return this.inputProcessorChain.processEvent();
        }
        
        @Override
        public void run() {
            Label_0307: {
                try {
                    final Cipher cipher = this.getSymmetricCipher();
                    OutputStream outputStream;
                    if (cipher.getAlgorithm().toUpperCase().contains("GCM")) {
                        outputStream = new FullyBufferedOutputStream(this.pipedOutputStream);
                    }
                    else {
                        outputStream = this.pipedOutputStream;
                    }
                    final CipherOutputStream cipherOutputStream = new CipherOutputStream(outputStream, cipher) {
                        @Override
                        public void close() throws IOException {
                            super.flush();
                            try {
                                final byte[] bytes = cipher.doFinal();
                                outputStream.write(bytes);
                                outputStream.close();
                            }
                            catch (final IllegalBlockSizeException | BadPaddingException e) {
                                throw new IOException(e);
                            }
                        }
                    };
                    final IVSplittingOutputStream ivSplittingOutputStream = new IVSplittingOutputStream(cipherOutputStream, cipher, this.getSecretKey(), this.getIvLength());
                    final ReplaceableOuputStream replaceableOuputStream = new ReplaceableOuputStream(ivSplittingOutputStream);
                    final OutputStream base64OutputStream = new Base64OutputStream(replaceableOuputStream, false);
                    ivSplittingOutputStream.setParentOutputStream(replaceableOuputStream);
                    final OutputStreamWriter outputStreamWriter = new OutputStreamWriter(base64OutputStream, Charset.forName(this.inputProcessorChain.getDocumentContext().getEncoding()));
                    XMLSecEvent xmlSecEvent = this.firstEvent;
                    while (true) {
                        switch (xmlSecEvent.getEventType()) {
                            case 2: {
                                outputStreamWriter.close();
                                if (this.secretKey instanceof Destroyable) {
                                    try {
                                        ((Destroyable)this.secretKey).destroy();
                                    }
                                    catch (final DestroyFailedException e) {
                                        AbstractDecryptInputProcessor.LOG.debug("Error destroying key: {}", (Object)e.getMessage());
                                    }
                                }
                                AbstractDecryptInputProcessor.LOG.debug("Decryption thread finished");
                                break Label_0307;
                            }
                            case 4: {
                                final char[] data = xmlSecEvent.asCharacters().getText();
                                outputStreamWriter.write(data);
                                xmlSecEvent = this.processNextEvent();
                                continue;
                            }
                            default: {
                                throw new XMLSecurityException("stax.unexpectedXMLEvent", new Object[] { XMLSecurityUtils.getXMLEventAsString(xmlSecEvent) });
                            }
                        }
                    }
                }
                catch (final Exception e2) {
                    try {
                        this.pipedOutputStream.close();
                    }
                    catch (final IOException ex) {}
                    throw new UncheckedXMLSecurityException(e2);
                }
            }
        }
        
        protected Cipher getSymmetricCipher() {
            return this.symmetricCipher;
        }
        
        protected void setSymmetricCipher(final Cipher symmetricCipher) {
            this.symmetricCipher = symmetricCipher;
        }
        
        int getIvLength() {
            return this.ivLength;
        }
        
        void setIvLength(final int ivLength) {
            this.ivLength = ivLength;
        }
        
        protected Key getSecretKey() {
            return this.secretKey;
        }
        
        protected void setSecretKey(final Key secretKey) {
            this.secretKey = secretKey;
        }
    }
}
