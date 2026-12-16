// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.stax.impl.processor.input;

import org.apache.xml.security.stax.securityEvent.EncryptedElementSecurityEvent;
import java.io.InputStream;
import javax.crypto.Cipher;
import javax.xml.namespace.QName;
import java.util.List;
import org.apache.xml.security.stax.ext.DocumentContext;
import org.apache.xml.security.stax.ext.stax.XMLSecEvent;
import org.apache.xml.security.stax.securityEvent.ContentEncryptedElementSecurityEvent;
import org.apache.xml.security.stax.ext.InputProcessorChain;
import org.apache.xml.security.stax.securityEvent.TokenSecurityEvent;
import org.apache.xml.security.stax.securityEvent.SecurityEvent;
import org.apache.xml.security.stax.ext.XMLSecurityUtils;
import org.apache.xml.security.stax.securityToken.SecurityTokenConstants;
import org.apache.xml.security.stax.ext.SecurePart;
import org.apache.xml.security.stax.ext.InboundSecurityContext;
import org.apache.xml.security.stax.securityToken.InboundSecurityToken;
import org.apache.xml.security.binding.xmlenc.EncryptedDataType;
import org.apache.xml.security.stax.ext.stax.XMLSecStartElement;
import org.apache.xml.security.exceptions.XMLSecurityException;
import org.apache.xml.security.stax.ext.XMLSecurityProperties;

public class XMLDecryptInputProcessor extends AbstractDecryptInputProcessor
{
    public XMLDecryptInputProcessor(final XMLSecurityProperties securityProperties) throws XMLSecurityException {
        super(securityProperties);
    }
    
    @Override
    protected AbstractDecryptedEventReaderInputProcessor newDecryptedEventReaderInputProcessor(final boolean encryptedHeader, final XMLSecStartElement xmlSecStartElement, final EncryptedDataType currentEncryptedDataType, final InboundSecurityToken inboundSecurityToken, final InboundSecurityContext inboundSecurityContext) throws XMLSecurityException {
        return new DecryptedEventReaderInputProcessor(this.getSecurityProperties(), SecurePart.Modifier.getModifier(currentEncryptedDataType.getType()), encryptedHeader, xmlSecStartElement, currentEncryptedDataType, this, inboundSecurityToken);
    }
    
    @Override
    protected void handleSecurityToken(final InboundSecurityToken inboundSecurityToken, final InboundSecurityContext inboundSecurityContext, final EncryptedDataType encryptedDataType) throws XMLSecurityException {
        inboundSecurityToken.addTokenUsage(SecurityTokenConstants.TokenUsage_Encryption);
        final TokenSecurityEvent<?> tokenSecurityEvent = XMLSecurityUtils.createTokenSecurityEvent(inboundSecurityToken, encryptedDataType.getId());
        inboundSecurityContext.registerSecurityEvent(tokenSecurityEvent);
    }
    
    @Override
    protected void handleEncryptedContent(final InputProcessorChain inputProcessorChain, final XMLSecStartElement parentXMLSecStartElement, final InboundSecurityToken inboundSecurityToken, final EncryptedDataType encryptedDataType) throws XMLSecurityException {
        final DocumentContext documentContext = inputProcessorChain.getDocumentContext();
        final List<QName> elementPath = parentXMLSecStartElement.getElementPath();
        final ContentEncryptedElementSecurityEvent contentEncryptedElementSecurityEvent = new ContentEncryptedElementSecurityEvent(inboundSecurityToken, true, documentContext.getProtectionOrder());
        contentEncryptedElementSecurityEvent.setElementPath(elementPath);
        contentEncryptedElementSecurityEvent.setXmlSecEvent(parentXMLSecStartElement);
        contentEncryptedElementSecurityEvent.setSecurityToken(inboundSecurityToken);
        contentEncryptedElementSecurityEvent.setCorrelationID(encryptedDataType.getId());
        inputProcessorChain.getSecurityContext().registerSecurityEvent(contentEncryptedElementSecurityEvent);
    }
    
    @Override
    protected void handleCipherReference(final InputProcessorChain inputProcessorChain, final EncryptedDataType encryptedDataType, final Cipher cipher, final InboundSecurityToken inboundSecurityToken) throws XMLSecurityException {
        throw new XMLSecurityException("errorMessages.NotYetImplementedException");
    }
    
    @Override
    protected InputStream handleXOPInclude(final InputProcessorChain inputProcessorChain, final EncryptedDataType encryptedDataType, final String href, final Cipher cipher, final InboundSecurityToken inboundSecurityToken) throws XMLSecurityException {
        throw new XMLSecurityException("errorMessages.NotYetImplementedException");
    }
    
    public class DecryptedEventReaderInputProcessor extends AbstractDecryptedEventReaderInputProcessor
    {
        public DecryptedEventReaderInputProcessor(final XMLSecurityProperties securityProperties, final SecurePart.Modifier encryptionModifier, final boolean encryptedHeader, final XMLSecStartElement xmlSecStartElement, final EncryptedDataType encryptedDataType, final XMLDecryptInputProcessor decryptInputProcessor, final InboundSecurityToken inboundSecurityToken) {
            super(securityProperties, encryptionModifier, encryptedHeader, xmlSecStartElement, encryptedDataType, decryptInputProcessor, inboundSecurityToken);
        }
        
        @Override
        protected void handleEncryptedElement(final InputProcessorChain inputProcessorChain, final XMLSecStartElement xmlSecStartElement, final InboundSecurityToken inboundSecurityToken, final EncryptedDataType encryptedDataType) throws XMLSecurityException {
            final DocumentContext documentContext = inputProcessorChain.getDocumentContext();
            final List<QName> elementPath = xmlSecStartElement.getElementPath();
            final EncryptedElementSecurityEvent encryptedElementSecurityEvent = new EncryptedElementSecurityEvent(inboundSecurityToken, true, documentContext.getProtectionOrder());
            encryptedElementSecurityEvent.setElementPath(elementPath);
            encryptedElementSecurityEvent.setXmlSecEvent(xmlSecStartElement);
            encryptedElementSecurityEvent.setSecurityToken(inboundSecurityToken);
            encryptedElementSecurityEvent.setCorrelationID(encryptedDataType.getId());
            inputProcessorChain.getSecurityContext().registerSecurityEvent(encryptedElementSecurityEvent);
        }
    }
}
