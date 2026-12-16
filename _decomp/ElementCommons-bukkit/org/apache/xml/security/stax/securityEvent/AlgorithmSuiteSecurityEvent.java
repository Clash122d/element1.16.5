// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.stax.securityEvent;

import org.apache.xml.security.stax.ext.XMLSecurityConstants;

public class AlgorithmSuiteSecurityEvent extends SecurityEvent
{
    private int keyLength;
    private boolean derivedKey;
    private String algorithmURI;
    private XMLSecurityConstants.AlgorithmUsage algorithmUsage;
    
    public AlgorithmSuiteSecurityEvent() {
        super(SecurityEventConstants.AlgorithmSuite);
        this.derivedKey = false;
    }
    
    public int getKeyLength() {
        return this.keyLength;
    }
    
    public void setKeyLength(final int keyLength) {
        this.keyLength = keyLength;
    }
    
    public boolean isDerivedKey() {
        return this.derivedKey;
    }
    
    public void setDerivedKey(final boolean derivedKey) {
        this.derivedKey = derivedKey;
    }
    
    public String getAlgorithmURI() {
        return this.algorithmURI;
    }
    
    public void setAlgorithmURI(final String algorithmURI) {
        this.algorithmURI = algorithmURI;
    }
    
    public XMLSecurityConstants.AlgorithmUsage getAlgorithmUsage() {
        return this.algorithmUsage;
    }
    
    public void setAlgorithmUsage(final XMLSecurityConstants.AlgorithmUsage algorithmUsage) {
        this.algorithmUsage = algorithmUsage;
    }
}
