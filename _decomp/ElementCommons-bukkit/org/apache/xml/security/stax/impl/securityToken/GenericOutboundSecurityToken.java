// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.stax.impl.securityToken;

import org.apache.xml.security.stax.securityToken.SecurityToken;
import java.util.Collections;
import org.apache.xml.security.exceptions.XMLSecurityException;
import java.util.ArrayList;
import java.security.PublicKey;
import java.security.cert.X509Certificate;
import java.security.Key;
import org.w3c.dom.Element;
import java.util.List;
import org.apache.xml.security.stax.securityToken.SecurityTokenConstants;
import org.apache.xml.security.stax.securityToken.OutboundSecurityToken;

public class GenericOutboundSecurityToken extends AbstractSecurityToken implements OutboundSecurityToken
{
    private SecurityTokenConstants.TokenType tokenType;
    private Object processor;
    private final List<OutboundSecurityToken> wrappedTokens;
    private OutboundSecurityToken keyWrappingToken;
    private Element customTokenReference;
    
    public GenericOutboundSecurityToken(final String id, final SecurityTokenConstants.TokenType tokenType, final Key key, final X509Certificate[] x509Certificates) {
        this(id, tokenType, key);
        this.setX509Certificates(x509Certificates);
    }
    
    public GenericOutboundSecurityToken(final String id, final SecurityTokenConstants.TokenType tokenType, final Key key) {
        this(id, tokenType);
        this.setSecretKey("", key);
        if (key instanceof PublicKey) {
            this.setPublicKey((PublicKey)key);
        }
    }
    
    public GenericOutboundSecurityToken(final String id, final SecurityTokenConstants.TokenType tokenType) {
        super(id);
        this.wrappedTokens = new ArrayList<OutboundSecurityToken>();
        this.tokenType = tokenType;
    }
    
    @Override
    public Object getProcessor() {
        return this.processor;
    }
    
    public void setProcessor(final Object processor) {
        this.processor = processor;
    }
    
    @Override
    public Key getSecretKey(final String algorithmURI) throws XMLSecurityException {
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
    public OutboundSecurityToken getKeyWrappingToken() throws XMLSecurityException {
        return this.keyWrappingToken;
    }
    
    public void setKeyWrappingToken(final OutboundSecurityToken keyWrappingToken) {
        this.keyWrappingToken = keyWrappingToken;
    }
    
    @Override
    public List<OutboundSecurityToken> getWrappedTokens() throws XMLSecurityException {
        return Collections.unmodifiableList((List<? extends OutboundSecurityToken>)this.wrappedTokens);
    }
    
    @Override
    public void addWrappedToken(final OutboundSecurityToken securityToken) {
        this.wrappedTokens.add(securityToken);
    }
    
    public void setTokenType(final SecurityTokenConstants.TokenType tokenType) {
        this.tokenType = tokenType;
    }
    
    @Override
    public SecurityTokenConstants.TokenType getTokenType() {
        return this.tokenType;
    }
    
    @Override
    public SecurityTokenConstants.KeyIdentifier getKeyIdentifier() {
        return null;
    }
    
    @Override
    public Element getCustomTokenReference() {
        return this.customTokenReference;
    }
    
    public void setCustomTokenReference(final Element customTokenReference) {
        this.customTokenReference = customTokenReference;
    }
}
