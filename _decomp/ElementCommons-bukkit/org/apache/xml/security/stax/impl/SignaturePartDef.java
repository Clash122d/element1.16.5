// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.stax.impl;

import org.apache.xml.security.stax.ext.SecurePart;

public class SignaturePartDef
{
    private SecurePart securePart;
    private String sigRefId;
    private String digestValue;
    private String[] transforms;
    private String digestAlgo;
    private String inclusiveNamespacesPrefixes;
    private boolean excludeVisibleC14Nprefixes;
    private boolean externalResource;
    private boolean generateXPointer;
    
    public SecurePart getSecurePart() {
        return this.securePart;
    }
    
    public void setSecurePart(final SecurePart securePart) {
        this.securePart = securePart;
    }
    
    public String getSigRefId() {
        return this.sigRefId;
    }
    
    public void setSigRefId(final String sigRefId) {
        this.sigRefId = sigRefId;
    }
    
    public String getDigestValue() {
        return this.digestValue;
    }
    
    public void setDigestValue(final String digestValue) {
        this.digestValue = digestValue;
    }
    
    public String[] getTransforms() {
        return this.transforms;
    }
    
    public void setTransforms(final String[] transforms) {
        this.transforms = transforms;
    }
    
    public String getDigestAlgo() {
        return this.digestAlgo;
    }
    
    public void setDigestAlgo(final String digestAlgo) {
        this.digestAlgo = digestAlgo;
    }
    
    public String getInclusiveNamespacesPrefixes() {
        return this.inclusiveNamespacesPrefixes;
    }
    
    public void setInclusiveNamespacesPrefixes(final String inclusiveNamespacesPrefixes) {
        this.inclusiveNamespacesPrefixes = inclusiveNamespacesPrefixes;
    }
    
    public boolean isExcludeVisibleC14Nprefixes() {
        return this.excludeVisibleC14Nprefixes;
    }
    
    public void setExcludeVisibleC14Nprefixes(final boolean excludeVisibleC14Nprefixes) {
        this.excludeVisibleC14Nprefixes = excludeVisibleC14Nprefixes;
    }
    
    public boolean isExternalResource() {
        return this.externalResource;
    }
    
    public void setExternalResource(final boolean externalResource) {
        this.externalResource = externalResource;
    }
    
    public boolean isGenerateXPointer() {
        return this.generateXPointer;
    }
    
    public void setGenerateXPointer(final boolean generateXPointer) {
        this.generateXPointer = generateXPointer;
    }
}
