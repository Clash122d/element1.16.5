// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.stax.securityToken;

import java.util.List;
import java.security.cert.X509Certificate;
import java.security.PublicKey;
import java.security.Key;
import java.util.Map;
import org.apache.xml.security.exceptions.XMLSecurityException;

public interface SecurityToken
{
    String getId();
    
    boolean isAsymmetric() throws XMLSecurityException;
    
    Map<String, Key> getSecretKey() throws XMLSecurityException;
    
    PublicKey getPublicKey() throws XMLSecurityException;
    
    X509Certificate[] getX509Certificates() throws XMLSecurityException;
    
    SecurityToken getKeyWrappingToken() throws XMLSecurityException;
    
    List<? extends SecurityToken> getWrappedTokens() throws XMLSecurityException;
    
    SecurityTokenConstants.KeyIdentifier getKeyIdentifier();
    
    SecurityTokenConstants.TokenType getTokenType();
    
    List<SecurityTokenConstants.TokenUsage> getTokenUsages();
    
    void addTokenUsage(final SecurityTokenConstants.TokenUsage p0) throws XMLSecurityException;
    
    String getSha1Identifier();
}
