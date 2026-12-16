// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.stax.impl.securityToken;

import java.util.Collections;
import java.security.PrivateKey;
import org.apache.xml.security.exceptions.XMLSecurityException;
import java.util.ArrayList;
import java.util.HashMap;
import org.apache.xml.security.stax.securityToken.SecurityTokenConstants;
import java.util.List;
import java.security.Key;
import java.util.Map;
import java.security.cert.X509Certificate;
import java.security.PublicKey;
import org.apache.xml.security.stax.securityToken.SecurityToken;

public abstract class AbstractSecurityToken implements SecurityToken
{
    private final String id;
    private PublicKey publicKey;
    private X509Certificate[] x509Certificates;
    private boolean asymmetric;
    private String sha1Identifier;
    protected final Map<String, Key> keyTable;
    protected final List<SecurityTokenConstants.TokenUsage> tokenUsages;
    
    public AbstractSecurityToken(final String id) {
        this.asymmetric = false;
        this.keyTable = new HashMap<String, Key>();
        this.tokenUsages = new ArrayList<SecurityTokenConstants.TokenUsage>();
        if (id == null || id.isEmpty()) {
            throw new IllegalArgumentException("No id specified");
        }
        this.id = id;
    }
    
    @Override
    public String getId() {
        return this.id;
    }
    
    protected void setAsymmetric(final boolean asymmetric) {
        this.asymmetric = asymmetric;
    }
    
    @Override
    public boolean isAsymmetric() throws XMLSecurityException {
        return this.asymmetric;
    }
    
    public void setSecretKey(final String algorithmURI, final Key key) {
        if (algorithmURI == null) {
            throw new IllegalArgumentException("algorithmURI must not be null");
        }
        if (key != null) {
            this.keyTable.put(algorithmURI, key);
        }
        if (key instanceof PrivateKey) {
            this.asymmetric = true;
        }
    }
    
    @Override
    public Map<String, Key> getSecretKey() throws XMLSecurityException {
        return Collections.unmodifiableMap((Map<? extends String, ? extends Key>)this.keyTable);
    }
    
    public void setPublicKey(final PublicKey publicKey) {
        this.publicKey = publicKey;
        this.asymmetric = true;
    }
    
    @Override
    public PublicKey getPublicKey() throws XMLSecurityException {
        if (this.publicKey != null) {
            return this.publicKey;
        }
        final X509Certificate[] x509Certificates = this.getX509Certificates();
        if (x509Certificates != null && x509Certificates.length > 0) {
            this.publicKey = x509Certificates[0].getPublicKey();
        }
        return this.publicKey;
    }
    
    public void setX509Certificates(final X509Certificate[] x509Certificates) {
        this.x509Certificates = x509Certificates;
    }
    
    @Override
    public X509Certificate[] getX509Certificates() throws XMLSecurityException {
        return this.x509Certificates;
    }
    
    @Override
    public void addTokenUsage(final SecurityTokenConstants.TokenUsage tokenUsage) throws XMLSecurityException {
        this.tokenUsages.add(tokenUsage);
    }
    
    @Override
    public List<SecurityTokenConstants.TokenUsage> getTokenUsages() {
        return this.tokenUsages;
    }
    
    @Override
    public String getSha1Identifier() {
        return this.sha1Identifier;
    }
    
    public void setSha1Identifier(final String sha1Identifier) {
        this.sha1Identifier = sha1Identifier;
    }
}
