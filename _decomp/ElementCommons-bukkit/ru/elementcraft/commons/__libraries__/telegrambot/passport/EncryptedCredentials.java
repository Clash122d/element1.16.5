// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.passport;

import ru.elementcraft.commons.__libraries__.telegrambot.passport.decrypt.Decrypt;
import java.io.Serializable;

public class EncryptedCredentials implements Serializable
{
    private static final long serialVersionUID = 0L;
    private String data;
    private String hash;
    private String secret;
    
    public Credentials decrypt(final String privateKey) throws Exception {
        return Decrypt.decryptCredentials(privateKey, this.data, this.hash, this.secret);
    }
    
    public String data() {
        return this.data;
    }
    
    public String hash() {
        return this.hash;
    }
    
    public String secret() {
        return this.secret;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final EncryptedCredentials that = (EncryptedCredentials)o;
        Label_0062: {
            if (this.data != null) {
                if (this.data.equals(that.data)) {
                    break Label_0062;
                }
            }
            else if (that.data == null) {
                break Label_0062;
            }
            return false;
        }
        if (this.hash != null) {
            if (this.hash.equals(that.hash)) {
                return (this.secret != null) ? this.secret.equals(that.secret) : (that.secret == null);
            }
        }
        else if (that.hash == null) {
            return (this.secret != null) ? this.secret.equals(that.secret) : (that.secret == null);
        }
        return false;
    }
    
    @Override
    public int hashCode() {
        int result = (this.data != null) ? this.data.hashCode() : 0;
        result = 31 * result + ((this.hash != null) ? this.hash.hashCode() : 0);
        result = 31 * result + ((this.secret != null) ? this.secret.hashCode() : 0);
        return result;
    }
    
    @Override
    public String toString() {
        return "EncryptedCredentials{data='" + this.data + '\'' + ", hash='" + this.hash + '\'' + ", secret='" + this.secret + '\'' + '}';
    }
}
