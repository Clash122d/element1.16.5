// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel.encryption;

public abstract class ProtectionPolicy
{
    private static final int DEFAULT_KEY_LENGTH = 40;
    private int encryptionKeyLength;
    private boolean preferAES;
    
    public ProtectionPolicy() {
        this.encryptionKeyLength = 40;
        this.preferAES = false;
    }
    
    public void setEncryptionKeyLength(final int l) {
        if (l != 40 && l != 128 && l != 256) {
            throw new IllegalArgumentException("Invalid key length '" + l + "' value must be 40, 128 or 256!");
        }
        this.encryptionKeyLength = l;
    }
    
    public int getEncryptionKeyLength() {
        return this.encryptionKeyLength;
    }
    
    public boolean isPreferAES() {
        return this.preferAES;
    }
    
    public void setPreferAES(final boolean preferAES) {
        this.preferAES = preferAES;
    }
}
