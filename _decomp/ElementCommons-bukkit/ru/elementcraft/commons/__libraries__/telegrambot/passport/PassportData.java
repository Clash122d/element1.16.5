// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.passport;

import java.util.Arrays;
import java.io.Serializable;

public class PassportData implements Serializable
{
    private static final long serialVersionUID = 0L;
    private EncryptedPassportElement[] data;
    private EncryptedCredentials credentials;
    
    public EncryptedPassportElement[] data() {
        return this.data;
    }
    
    public EncryptedCredentials credentials() {
        return this.credentials;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final PassportData that = (PassportData)o;
        return Arrays.equals(this.data, that.data) && ((this.credentials != null) ? this.credentials.equals(that.credentials) : (that.credentials == null));
    }
    
    @Override
    public int hashCode() {
        int result = Arrays.hashCode(this.data);
        result = 31 * result + ((this.credentials != null) ? this.credentials.hashCode() : 0);
        return result;
    }
    
    @Override
    public String toString() {
        return "PassportData{data=" + Arrays.toString(this.data) + ", credentials=" + this.credentials + '}';
    }
}
