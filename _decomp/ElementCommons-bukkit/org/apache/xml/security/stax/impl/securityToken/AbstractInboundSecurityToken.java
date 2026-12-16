// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.stax.impl.securityToken;

import org.apache.xml.security.stax.securityToken.SecurityToken;
import java.security.PublicKey;
import org.apache.xml.security.stax.securityEvent.SecurityEvent;
import javax.crypto.SecretKey;
import java.security.interfaces.ECKey;
import java.security.interfaces.DSAKey;
import java.security.interfaces.RSAKey;
import org.apache.xml.security.stax.securityEvent.AlgorithmSuiteSecurityEvent;
import java.security.Key;
import org.apache.xml.security.stax.ext.XMLSecurityConstants;
import java.util.Collections;
import org.apache.xml.security.exceptions.XMLSecurityException;
import java.util.ArrayList;
import org.apache.xml.security.stax.securityToken.SecurityTokenConstants;
import org.apache.xml.security.stax.ext.stax.XMLSecEvent;
import javax.xml.namespace.QName;
import java.util.List;
import org.apache.xml.security.stax.ext.InboundSecurityContext;
import org.apache.xml.security.stax.securityToken.InboundSecurityToken;

public abstract class AbstractInboundSecurityToken extends AbstractSecurityToken implements InboundSecurityToken
{
    private boolean invoked;
    private InboundSecurityContext inboundSecurityContext;
    private List<QName> elementPath;
    private XMLSecEvent xmlSecEvent;
    private SecurityTokenConstants.KeyIdentifier keyIdentifier;
    private final List<InboundSecurityToken> wrappedTokens;
    private InboundSecurityToken keyWrappingToken;
    private boolean includedInMessage;
    
    public AbstractInboundSecurityToken(final InboundSecurityContext inboundSecurityContext, final String id, final SecurityTokenConstants.KeyIdentifier keyIdentifier, final boolean includedInMessage) {
        super(id);
        this.invoked = false;
        this.wrappedTokens = new ArrayList<InboundSecurityToken>();
        this.includedInMessage = false;
        if (keyIdentifier == null) {
            throw new IllegalArgumentException("No keyIdentifier specified");
        }
        this.inboundSecurityContext = inboundSecurityContext;
        this.keyIdentifier = keyIdentifier;
        this.includedInMessage = includedInMessage;
    }
    
    private void testAndSetInvocation() throws XMLSecurityException {
        if (this.invoked) {
            throw new XMLSecurityException("stax.recursiveKeyReference");
        }
        this.invoked = true;
    }
    
    private void unsetInvocation() {
        this.invoked = false;
    }
    
    @Override
    public SecurityTokenConstants.KeyIdentifier getKeyIdentifier() {
        return this.keyIdentifier;
    }
    
    @Override
    public List<QName> getElementPath() {
        return this.elementPath;
    }
    
    public void setElementPath(final List<QName> elementPath) {
        this.elementPath = Collections.unmodifiableList((List<? extends QName>)elementPath);
    }
    
    @Override
    public XMLSecEvent getXMLSecEvent() {
        return this.xmlSecEvent;
    }
    
    public void setXMLSecEvent(final XMLSecEvent xmlSecEvent) {
        this.xmlSecEvent = xmlSecEvent;
    }
    
    protected Key getKey(final String algorithmURI, final XMLSecurityConstants.AlgorithmUsage algorithmUsage, final String correlationID) throws XMLSecurityException {
        if (algorithmURI == null) {
            return null;
        }
        Key key = this.keyTable.get(algorithmURI);
        if (key == null) {
            key = this.keyTable.get("");
        }
        return key;
    }
    
    @Override
    public final Key getSecretKey(final String algorithmURI, final XMLSecurityConstants.AlgorithmUsage algorithmUsage, final String correlationID) throws XMLSecurityException {
        if (correlationID == null) {
            throw new IllegalArgumentException("correlationID must not be null");
        }
        this.testAndSetInvocation();
        final Key key = this.getKey(algorithmURI, algorithmUsage, correlationID);
        if (key != null && this.inboundSecurityContext != null) {
            final AlgorithmSuiteSecurityEvent algorithmSuiteSecurityEvent = new AlgorithmSuiteSecurityEvent();
            algorithmSuiteSecurityEvent.setAlgorithmURI(algorithmURI);
            algorithmSuiteSecurityEvent.setAlgorithmUsage(algorithmUsage);
            algorithmSuiteSecurityEvent.setCorrelationID(correlationID);
            if (SecurityTokenConstants.DerivedKeyToken.equals(this.getTokenType())) {
                algorithmSuiteSecurityEvent.setDerivedKey(true);
            }
            if (key instanceof RSAKey) {
                algorithmSuiteSecurityEvent.setKeyLength(((RSAKey)key).getModulus().bitLength());
            }
            else if (key instanceof DSAKey) {
                algorithmSuiteSecurityEvent.setKeyLength(((DSAKey)key).getParams().getP().bitLength());
            }
            else if (key instanceof ECKey) {
                algorithmSuiteSecurityEvent.setKeyLength(((ECKey)key).getParams().getOrder().bitLength());
            }
            else {
                if (!(key instanceof SecretKey)) {
                    throw new XMLSecurityException("java.security.UnknownKeyType", new Object[] { key.getClass().getName() });
                }
                algorithmSuiteSecurityEvent.setKeyLength(key.getEncoded().length * 8);
            }
            this.inboundSecurityContext.registerSecurityEvent(algorithmSuiteSecurityEvent);
        }
        this.unsetInvocation();
        return key;
    }
    
    protected PublicKey getPubKey(final String algorithmURI, final XMLSecurityConstants.AlgorithmUsage algorithmUsage, final String correlationID) throws XMLSecurityException {
        return this.getPublicKey();
    }
    
    @Override
    public final PublicKey getPublicKey(final String algorithmURI, final XMLSecurityConstants.AlgorithmUsage algorithmUsage, final String correlationID) throws XMLSecurityException {
        if (correlationID == null) {
            throw new IllegalArgumentException("correlationID must not be null");
        }
        this.testAndSetInvocation();
        final PublicKey publicKey = this.getPubKey(algorithmURI, algorithmUsage, correlationID);
        if (publicKey != null && this.inboundSecurityContext != null) {
            final AlgorithmSuiteSecurityEvent algorithmSuiteSecurityEvent = new AlgorithmSuiteSecurityEvent();
            algorithmSuiteSecurityEvent.setAlgorithmURI(algorithmURI);
            algorithmSuiteSecurityEvent.setAlgorithmUsage(algorithmUsage);
            algorithmSuiteSecurityEvent.setCorrelationID(correlationID);
            if (publicKey instanceof RSAKey) {
                algorithmSuiteSecurityEvent.setKeyLength(((RSAKey)publicKey).getModulus().bitLength());
            }
            else if (publicKey instanceof DSAKey) {
                algorithmSuiteSecurityEvent.setKeyLength(((DSAKey)publicKey).getParams().getP().bitLength());
            }
            else {
                if (!(publicKey instanceof ECKey)) {
                    throw new XMLSecurityException("java.security.UnknownKeyType", new Object[] { publicKey.getClass().getName() });
                }
                algorithmSuiteSecurityEvent.setKeyLength(((ECKey)publicKey).getParams().getOrder().bitLength());
            }
            this.inboundSecurityContext.registerSecurityEvent(algorithmSuiteSecurityEvent);
        }
        this.unsetInvocation();
        return publicKey;
    }
    
    @Override
    public void verify() throws XMLSecurityException {
    }
    
    @Override
    public List<InboundSecurityToken> getWrappedTokens() {
        return Collections.unmodifiableList((List<? extends InboundSecurityToken>)this.wrappedTokens);
    }
    
    @Override
    public void addWrappedToken(final InboundSecurityToken inboundSecurityToken) {
        this.wrappedTokens.add(inboundSecurityToken);
    }
    
    @Override
    public void addTokenUsage(final SecurityTokenConstants.TokenUsage tokenUsage) throws XMLSecurityException {
        this.testAndSetInvocation();
        if (!this.tokenUsages.contains(tokenUsage)) {
            this.tokenUsages.add(tokenUsage);
        }
        if (this.getKeyWrappingToken() != null) {
            this.getKeyWrappingToken().addTokenUsage(tokenUsage);
        }
        this.unsetInvocation();
    }
    
    @Override
    public InboundSecurityToken getKeyWrappingToken() throws XMLSecurityException {
        return this.keyWrappingToken;
    }
    
    public void setKeyWrappingToken(final InboundSecurityToken keyWrappingToken) {
        this.keyWrappingToken = keyWrappingToken;
    }
    
    @Override
    public boolean isIncludedInMessage() {
        return this.includedInMessage;
    }
}
