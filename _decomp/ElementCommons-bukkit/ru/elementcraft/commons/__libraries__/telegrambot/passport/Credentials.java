// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.passport;

import java.io.Serializable;

public class Credentials implements Serializable
{
    private static final long serialVersionUID = 0L;
    private SecureData secure_data;
    private String nonce;
    
    public SecureData secureData() {
        return this.secure_data;
    }
    
    public String nonce() {
        return this.nonce;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final Credentials that = (Credentials)o;
        if (this.secure_data != null) {
            if (this.secure_data.equals(that.secure_data)) {
                return (this.nonce != null) ? this.nonce.equals(that.nonce) : (that.nonce == null);
            }
        }
        else if (that.secure_data == null) {
            return (this.nonce != null) ? this.nonce.equals(that.nonce) : (that.nonce == null);
        }
        return false;
    }
    
    @Override
    public int hashCode() {
        int result = (this.secure_data != null) ? this.secure_data.hashCode() : 0;
        result = 31 * result + ((this.nonce != null) ? this.nonce.hashCode() : 0);
        return result;
    }
    
    @Override
    public String toString() {
        return "Credentials{secure_data=" + this.secure_data + ", nonce='" + this.nonce + '\'' + '}';
    }
}
