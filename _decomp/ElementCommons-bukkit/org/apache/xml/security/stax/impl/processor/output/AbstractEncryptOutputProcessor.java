// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.stax.impl.processor.output;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import org.apache.xml.security.stax.ext.stax.XMLSecCharacters;
import org.apache.xml.security.stax.ext.OutputProcessor;
import java.security.spec.AlgorithmParameterSpec;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.io.IOException;
import java.security.NoSuchAlgorithmException;
import javax.crypto.NoSuchPaddingException;
import javax.xml.stream.events.XMLEvent;
import org.apache.xml.security.stax.impl.XMLSecurityEventWriter;
import java.nio.charset.StandardCharsets;
import org.apache.xml.security.stax.impl.util.TrimmerOutputStream;
import javax.crypto.CipherOutputStream;
import ru.elementcraft.commons.__libraries__.org.apache.commons.codec.binary.Base64OutputStream;
import org.apache.xml.security.utils.XMLUtils;
import org.apache.xml.security.encryption.XMLCipherUtil;
import org.apache.xml.security.stax.ext.XMLSecurityConstants;
import javax.crypto.Cipher;
import org.apache.xml.security.algorithms.JCEMapper;
import java.io.OutputStream;
import javax.xml.stream.XMLEventWriter;
import org.apache.xml.security.stax.ext.stax.XMLSecNamespace;
import org.apache.xml.security.stax.ext.stax.XMLSecAttribute;
import org.apache.xml.security.stax.ext.stax.XMLSecEventFactory;
import javax.xml.namespace.QName;
import java.util.Iterator;
import java.util.List;
import org.apache.xml.security.stax.ext.SecurePart;
import java.util.Map;
import org.apache.xml.security.stax.impl.EncryptionPartDef;
import javax.xml.stream.XMLStreamException;
import org.apache.xml.security.stax.ext.OutputProcessorChain;
import org.apache.xml.security.stax.ext.stax.XMLSecEvent;
import org.apache.xml.security.exceptions.XMLSecurityException;
import org.apache.xml.security.stax.ext.stax.XMLSecEndElement;
import org.apache.xml.security.stax.ext.stax.XMLSecStartElement;
import org.apache.xml.security.stax.ext.AbstractOutputProcessor;

public abstract class AbstractEncryptOutputProcessor extends AbstractOutputProcessor
{
    private static final XMLSecStartElement wrapperStartElement;
    private static final XMLSecEndElement wrapperEndElement;
    private AbstractInternalEncryptionOutputProcessor activeInternalEncryptionOutputProcessor;
    
    public AbstractEncryptOutputProcessor() throws XMLSecurityException {
    }
    
    @Override
    public abstract void processEvent(final XMLSecEvent p0, final OutputProcessorChain p1) throws XMLStreamException, XMLSecurityException;
    
    @Override
    public void doFinal(final OutputProcessorChain outputProcessorChain) throws XMLStreamException, XMLSecurityException {
        this.doFinalInternal(outputProcessorChain);
        super.doFinal(outputProcessorChain);
    }
    
    protected void doFinalInternal(final OutputProcessorChain outputProcessorChain) throws XMLSecurityException {
        this.verifyEncryptionParts(outputProcessorChain);
    }
    
    protected void verifyEncryptionParts(final OutputProcessorChain outputProcessorChain) throws XMLSecurityException {
        final List<EncryptionPartDef> encryptionPartDefs = outputProcessorChain.getSecurityContext().getAsList(EncryptionPartDef.class);
        final Map<Object, SecurePart> dynamicSecureParts = outputProcessorChain.getSecurityContext().getAsMap("encryptionParts");
    Label_0041:
        for (final Map.Entry<Object, SecurePart> securePartEntry : dynamicSecureParts.entrySet()) {
            final SecurePart securePart = securePartEntry.getValue();
            if (securePart.isRequired()) {
                for (int i = 0; encryptionPartDefs != null && i < encryptionPartDefs.size(); ++i) {
                    final EncryptionPartDef encryptionPartDef = encryptionPartDefs.get(i);
                    if (encryptionPartDef.getSecurePart() == securePart) {
                        continue Label_0041;
                    }
                }
                throw new XMLSecurityException("stax.encryption.securePartNotFound", new Object[] { securePart.getName() });
            }
        }
    }
    
    protected AbstractInternalEncryptionOutputProcessor getActiveInternalEncryptionOutputProcessor() {
        return this.activeInternalEncryptionOutputProcessor;
    }
    
    protected void setActiveInternalEncryptionOutputProcessor(final AbstractInternalEncryptionOutputProcessor activeInternalEncryptionOutputProcessor) {
        this.activeInternalEncryptionOutputProcessor = activeInternalEncryptionOutputProcessor;
    }
    
    private char[] byteToCharArray(final byte[] bytes, final int off, final int len) {
        final char[] chars = new char[len - off];
        for (int i = off; i < len; ++i) {
            chars[i] = (char)bytes[i];
        }
        return chars;
    }
    
    static {
        wrapperStartElement = XMLSecEventFactory.createXmlSecStartElement(new QName("a"), null, null);
        wrapperEndElement = XMLSecEventFactory.createXmlSecEndElement(new QName("a"));
    }
    
    public abstract class AbstractInternalEncryptionOutputProcessor extends AbstractOutputProcessor
    {
        private EncryptionPartDef encryptionPartDef;
        private CharacterEventGeneratorOutputStream characterEventGeneratorOutputStream;
        private XMLEventWriter xmlEventWriter;
        private OutputStream cipherOutputStream;
        private String encoding;
        private XMLSecStartElement xmlSecStartElement;
        private int elementCounter;
        
        public AbstractInternalEncryptionOutputProcessor(final EncryptionPartDef encryptionPartDef, final XMLSecStartElement xmlSecStartElement, final String encoding) throws XMLSecurityException {
            this.addBeforeProcessor(AbstractEncryptEndingOutputProcessor.class.getName());
            this.addBeforeProcessor(AbstractInternalEncryptionOutputProcessor.class.getName());
            this.addAfterProcessor(AbstractEncryptOutputProcessor.class.getName());
            this.setEncryptionPartDef(encryptionPartDef);
            this.setXmlSecStartElement(xmlSecStartElement);
            this.setEncoding(encoding);
        }
        
        @Override
        public void init(final OutputProcessorChain outputProcessorChain) throws XMLSecurityException {
            final String encryptionSymAlgorithm = this.securityProperties.getEncryptionSymAlgorithm();
            try {
                final String jceAlgorithm = JCEMapper.translateURItoJCEID(encryptionSymAlgorithm);
                if (jceAlgorithm == null) {
                    throw new XMLSecurityException("algorithms.NoSuchMap", new Object[] { encryptionSymAlgorithm });
                }
                final Cipher symmetricCipher = Cipher.getInstance(jceAlgorithm);
                final int ivLen = JCEMapper.getIVLengthFromURI(encryptionSymAlgorithm) / 8;
                final byte[] iv = XMLSecurityConstants.generateBytes(ivLen);
                final AlgorithmParameterSpec parameterSpec = XMLCipherUtil.constructBlockCipherParameters(encryptionSymAlgorithm, iv);
                symmetricCipher.init(1, this.encryptionPartDef.getSymmetricKey(), parameterSpec);
                this.characterEventGeneratorOutputStream = new CharacterEventGeneratorOutputStream();
                Base64OutputStream base64EncoderStream = null;
                if (XMLUtils.isIgnoreLineBreaks()) {
                    base64EncoderStream = new Base64OutputStream(this.characterEventGeneratorOutputStream, true, 0, null);
                }
                else {
                    base64EncoderStream = new Base64OutputStream(this.characterEventGeneratorOutputStream, true);
                }
                base64EncoderStream.write(iv);
                OutputStream outputStream = new CipherOutputStream(base64EncoderStream, symmetricCipher);
                outputStream = this.applyTransforms(outputStream);
                this.cipherOutputStream = new TrimmerOutputStream(outputStream, 81920, 3, 4);
                (this.xmlEventWriter = new XMLSecurityEventWriter(XMLSecurityConstants.xmlOutputFactoryNonRepairingNs.createXMLStreamWriter(this.cipherOutputStream, StandardCharsets.UTF_8.name()))).add(AbstractEncryptOutputProcessor.wrapperStartElement);
            }
            catch (final NoSuchPaddingException e) {
                throw new XMLSecurityException(e);
            }
            catch (final NoSuchAlgorithmException e2) {
                throw new XMLSecurityException(e2);
            }
            catch (final IOException e3) {
                throw new XMLSecurityException(e3);
            }
            catch (final XMLStreamException e4) {
                throw new XMLSecurityException(e4);
            }
            catch (final InvalidKeyException e5) {
                throw new XMLSecurityException(e5);
            }
            catch (final InvalidAlgorithmParameterException e6) {
                throw new XMLSecurityException(e6);
            }
            super.init(outputProcessorChain);
        }
        
        protected OutputStream applyTransforms(final OutputStream outputStream) throws XMLSecurityException {
            return outputStream;
        }
        
        @Override
        public void processEvent(final XMLSecEvent xmlSecEvent, final OutputProcessorChain outputProcessorChain) throws XMLStreamException, XMLSecurityException {
            switch (xmlSecEvent.getEventType()) {
                case 1: {
                    final XMLSecStartElement xmlSecStartElement = xmlSecEvent.asStartElement();
                    if (this.elementCounter == 0 && xmlSecStartElement.getName().equals(this.getXmlSecStartElement().getName())) {
                        if (SecurePart.Modifier.Element == this.getEncryptionPartDef().getModifier()) {
                            final OutputProcessorChain subOutputProcessorChain = outputProcessorChain.createSubChain(this);
                            this.processEventInternal(xmlSecStartElement, subOutputProcessorChain);
                            this.encryptEvent(xmlSecEvent);
                        }
                        else if (SecurePart.Modifier.Content == this.getEncryptionPartDef().getModifier()) {
                            OutputProcessorChain subOutputProcessorChain = outputProcessorChain.createSubChain(this);
                            outputProcessorChain.processEvent(xmlSecEvent);
                            subOutputProcessorChain = outputProcessorChain.createSubChain(this);
                            this.processEventInternal(xmlSecStartElement, subOutputProcessorChain);
                        }
                    }
                    else {
                        this.encryptEvent(xmlSecEvent);
                    }
                    ++this.elementCounter;
                    break;
                }
                case 2: {
                    --this.elementCounter;
                    if (this.elementCounter == 0 && xmlSecEvent.asEndElement().getName().equals(this.getXmlSecStartElement().getName())) {
                        final OutputProcessorChain subOutputProcessorChain = outputProcessorChain.createSubChain(this);
                        if (SecurePart.Modifier.Element == this.getEncryptionPartDef().getModifier()) {
                            this.encryptEvent(xmlSecEvent);
                            this.doFinalInternal(subOutputProcessorChain);
                        }
                        else if (SecurePart.Modifier.Content == this.getEncryptionPartDef().getModifier()) {
                            this.doFinalInternal(subOutputProcessorChain);
                            this.outputAsEvent(subOutputProcessorChain, xmlSecEvent);
                        }
                        subOutputProcessorChain.removeProcessor(this);
                        AbstractEncryptOutputProcessor.this.setActiveInternalEncryptionOutputProcessor(null);
                        break;
                    }
                    this.encryptEvent(xmlSecEvent);
                    break;
                }
                default: {
                    this.encryptEvent(xmlSecEvent);
                    final Deque<XMLSecCharacters> charactersBuffer = this.characterEventGeneratorOutputStream.getCharactersBuffer();
                    if (charactersBuffer.size() > 5) {
                        final OutputProcessorChain subOutputProcessorChain2 = outputProcessorChain.createSubChain(this);
                        final Iterator<XMLSecCharacters> charactersIterator = charactersBuffer.iterator();
                        while (charactersIterator.hasNext()) {
                            final XMLSecCharacters characters = charactersIterator.next();
                            this.outputAsEvent(subOutputProcessorChain2, characters);
                            charactersIterator.remove();
                        }
                        break;
                    }
                    break;
                }
            }
        }
        
        private void encryptEvent(final XMLSecEvent xmlSecEvent) throws XMLStreamException {
            this.xmlEventWriter.add(xmlSecEvent);
        }
        
        protected void processEventInternal(final XMLSecStartElement xmlSecStartElement, final OutputProcessorChain outputProcessorChain) throws XMLStreamException, XMLSecurityException {
            List<XMLSecAttribute> attributes = new ArrayList<XMLSecAttribute>(2);
            attributes.add(this.createAttribute(XMLSecurityConstants.ATT_NULL_Id, this.getEncryptionPartDef().getEncRefId()));
            attributes.add(this.createAttribute(XMLSecurityConstants.ATT_NULL_Type, this.getEncryptionPartDef().getModifier().getModifier()));
            this.createStartElementAndOutputAsEvent(outputProcessorChain, XMLSecurityConstants.TAG_xenc_EncryptedData, true, attributes);
            attributes = new ArrayList<XMLSecAttribute>(1);
            attributes.add(this.createAttribute(XMLSecurityConstants.ATT_NULL_Algorithm, this.securityProperties.getEncryptionSymAlgorithm()));
            this.createStartElementAndOutputAsEvent(outputProcessorChain, XMLSecurityConstants.TAG_xenc_EncryptionMethod, false, attributes);
            this.createEndElementAndOutputAsEvent(outputProcessorChain, XMLSecurityConstants.TAG_xenc_EncryptionMethod);
            this.createKeyInfoStructure(outputProcessorChain);
            this.createStartElementAndOutputAsEvent(outputProcessorChain, XMLSecurityConstants.TAG_xenc_CipherData, false, null);
            this.createStartElementAndOutputAsEvent(outputProcessorChain, XMLSecurityConstants.TAG_xenc_CipherValue, false, null);
        }
        
        protected abstract void createKeyInfoStructure(final OutputProcessorChain p0) throws XMLStreamException, XMLSecurityException;
        
        protected void doFinalInternal(final OutputProcessorChain outputProcessorChain) throws XMLStreamException, XMLSecurityException {
            try {
                this.xmlEventWriter.add(AbstractEncryptOutputProcessor.wrapperEndElement);
                this.xmlEventWriter.close();
                this.cipherOutputStream.close();
            }
            catch (final IOException e) {
                throw new XMLStreamException(e);
            }
            final Deque<XMLSecCharacters> charactersBuffer = this.characterEventGeneratorOutputStream.getCharactersBuffer();
            if (!charactersBuffer.isEmpty()) {
                final Iterator<XMLSecCharacters> charactersIterator = charactersBuffer.iterator();
                while (charactersIterator.hasNext()) {
                    final XMLSecCharacters characters = charactersIterator.next();
                    this.outputAsEvent(outputProcessorChain, characters);
                    charactersIterator.remove();
                }
            }
            this.createEndElementAndOutputAsEvent(outputProcessorChain, XMLSecurityConstants.TAG_xenc_CipherValue);
            this.createEndElementAndOutputAsEvent(outputProcessorChain, XMLSecurityConstants.TAG_xenc_CipherData);
            this.createEndElementAndOutputAsEvent(outputProcessorChain, XMLSecurityConstants.TAG_xenc_EncryptedData);
        }
        
        protected EncryptionPartDef getEncryptionPartDef() {
            return this.encryptionPartDef;
        }
        
        protected void setEncryptionPartDef(final EncryptionPartDef encryptionPartDef) {
            this.encryptionPartDef = encryptionPartDef;
        }
        
        protected XMLSecStartElement getXmlSecStartElement() {
            return this.xmlSecStartElement;
        }
        
        protected void setXmlSecStartElement(final XMLSecStartElement xmlSecStartElement) {
            this.xmlSecStartElement = xmlSecStartElement;
        }
        
        public String getEncoding() {
            return this.encoding;
        }
        
        public void setEncoding(final String encoding) {
            this.encoding = encoding;
        }
    }
    
    public class CharacterEventGeneratorOutputStream extends OutputStream
    {
        private final Deque<XMLSecCharacters> charactersBuffer;
        
        public CharacterEventGeneratorOutputStream() {
            this.charactersBuffer = new ArrayDeque<XMLSecCharacters>();
        }
        
        public Deque<XMLSecCharacters> getCharactersBuffer() {
            return this.charactersBuffer;
        }
        
        @Override
        public void write(final int b) throws IOException {
            this.charactersBuffer.offer(AbstractEncryptOutputProcessor.this.createCharacters(new char[] { (char)b }));
        }
        
        @Override
        public void write(final byte[] b) throws IOException {
            this.charactersBuffer.offer(AbstractEncryptOutputProcessor.this.createCharacters(AbstractEncryptOutputProcessor.this.byteToCharArray(b, 0, b.length)));
        }
        
        @Override
        public void write(final byte[] b, final int off, final int len) throws IOException {
            this.charactersBuffer.offer(AbstractEncryptOutputProcessor.this.createCharacters(AbstractEncryptOutputProcessor.this.byteToCharArray(b, off, len)));
        }
    }
}
