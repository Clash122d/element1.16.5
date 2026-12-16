// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.jcp.xml.dsig.internal.dom;

import javax.xml.crypto.dsig.spec.SignatureMethodParameterSpec;

public class RSAPSSParameterSpec implements SignatureMethodParameterSpec
{
    private int trailerField;
    private int saltLength;
    private String digestName;
    
    public int getTrailerField() {
        return this.trailerField;
    }
    
    public void setTrailerField(final int trailerField) {
        this.trailerField = trailerField;
    }
    
    public int getSaltLength() {
        return this.saltLength;
    }
    
    public void setSaltLength(final int saltLength) {
        this.saltLength = saltLength;
    }
    
    public String getDigestName() {
        return this.digestName;
    }
    
    public void setDigestName(final String digestName) {
        this.digestName = digestName;
    }
    
    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = 31 * result + ((this.digestName == null) ? 0 : this.digestName.hashCode());
        result = 31 * result + this.saltLength;
        result = 31 * result + this.trailerField;
        return result;
    }
    
    @Override
    public boolean equals(final Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (this.getClass() != obj.getClass()) {
            return false;
        }
        final RSAPSSParameterSpec other = (RSAPSSParameterSpec)obj;
        if (this.digestName == null) {
            if (other.digestName != null) {
                return false;
            }
        }
        else if (!this.digestName.equals(other.digestName)) {
            return false;
        }
        return this.saltLength == other.saltLength && this.trailerField == other.trailerField;
    }
}
