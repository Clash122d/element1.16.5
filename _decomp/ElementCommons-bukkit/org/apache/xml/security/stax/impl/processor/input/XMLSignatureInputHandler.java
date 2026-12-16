// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.stax.impl.processor.input;

import org.apache.xml.security.stax.securityEvent.TokenSecurityEvent;
import org.apache.xml.security.stax.ext.XMLSecurityUtils;
import org.apache.xml.security.stax.securityToken.SecurityTokenConstants;
import org.apache.xml.security.stax.securityToken.SecurityTokenFactory;
import org.apache.xml.security.stax.ext.InputProcessor;
import org.apache.xml.security.stax.securityToken.InboundSecurityToken;
import org.apache.xml.security.exceptions.XMLSecurityException;
import org.apache.xml.security.stax.ext.InboundSecurityContext;
import org.apache.xml.security.stax.securityEvent.SignatureValueSecurityEvent;
import org.apache.xml.security.stax.securityEvent.SecurityEvent;
import org.apache.xml.security.stax.ext.XMLSecurityConstants;
import org.apache.xml.security.stax.securityEvent.AlgorithmSuiteSecurityEvent;
import org.apache.xml.security.binding.xmldsig.SignatureType;
import org.apache.xml.security.stax.ext.XMLSecurityProperties;
import org.apache.xml.security.stax.ext.InputProcessorChain;

public class XMLSignatureInputHandler extends AbstractSignatureInputHandler
{
    @Override
    protected SignatureVerifier newSignatureVerifier(final InputProcessorChain inputProcessorChain, final XMLSecurityProperties securityProperties, final SignatureType signatureType) throws XMLSecurityException {
        final InboundSecurityContext inboundSecurityContext = inputProcessorChain.getSecurityContext();
        final AlgorithmSuiteSecurityEvent algorithmSuiteSecurityEvent = new AlgorithmSuiteSecurityEvent();
        algorithmSuiteSecurityEvent.setAlgorithmURI(signatureType.getSignedInfo().getCanonicalizationMethod().getAlgorithm());
        algorithmSuiteSecurityEvent.setAlgorithmUsage(XMLSecurityConstants.SigC14n);
        algorithmSuiteSecurityEvent.setCorrelationID(signatureType.getId());
        inboundSecurityContext.registerSecurityEvent(algorithmSuiteSecurityEvent);
        final SignatureValueSecurityEvent signatureValueSecurityEvent = new SignatureValueSecurityEvent();
        signatureValueSecurityEvent.setSignatureValue(signatureType.getSignatureValue().getValue());
        signatureValueSecurityEvent.setCorrelationID(signatureType.getId());
        inboundSecurityContext.registerSecurityEvent(signatureValueSecurityEvent);
        return new XMLSignatureVerifier(signatureType, inboundSecurityContext, securityProperties);
    }
    
    @Override
    protected void addSignatureReferenceInputProcessorToChain(final InputProcessorChain inputProcessorChain, final XMLSecurityProperties securityProperties, final SignatureType signatureType, final InboundSecurityToken inboundSecurityToken) throws XMLSecurityException {
        inputProcessorChain.addProcessor(new XMLSignatureReferenceVerifyInputProcessor(inputProcessorChain, signatureType, inboundSecurityToken, securityProperties));
    }
    
    public class XMLSignatureVerifier extends SignatureVerifier
    {
        public XMLSignatureVerifier(final SignatureType signatureType, final InboundSecurityContext inboundSecurityContext, final XMLSecurityProperties securityProperties) throws XMLSecurityException {
            super(signatureType, inboundSecurityContext, securityProperties);
        }
        
        @Override
        protected InboundSecurityToken retrieveSecurityToken(final SignatureType signatureType, final XMLSecurityProperties securityProperties, final InboundSecurityContext inboundSecurityContext) throws XMLSecurityException {
            final InboundSecurityToken inboundSecurityToken = SecurityTokenFactory.getInstance().getSecurityToken(signatureType.getKeyInfo(), SecurityTokenConstants.KeyUsage_Signature_Verification, securityProperties, inboundSecurityContext);
            inboundSecurityToken.verify();
            inboundSecurityToken.addTokenUsage(SecurityTokenConstants.TokenUsage_Signature);
            final TokenSecurityEvent<?> tokenSecurityEvent = XMLSecurityUtils.createTokenSecurityEvent(inboundSecurityToken, signatureType.getId());
            inboundSecurityContext.registerSecurityEvent(tokenSecurityEvent);
            return inboundSecurityToken;
        }
    }
}
