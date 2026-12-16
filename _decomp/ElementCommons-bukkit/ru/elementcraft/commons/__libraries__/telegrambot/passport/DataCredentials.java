// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.passport;

import java.io.Serializable;

public class DataCredentials implements Serializable
{
    private static final long serialVersionUID = 0L;
    private String data_hash;
    private String secret;
    
    public String dataHash() {
        return this.data_hash;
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
        final DataCredentials that = (DataCredentials)o;
        if (this.data_hash != null) {
            if (this.data_hash.equals(that.data_hash)) {
                return (this.secret != null) ? this.secret.equals(that.secret) : (that.secret == null);
            }
        }
        else if (that.data_hash == null) {
            return (this.secret != null) ? this.secret.equals(that.secret) : (that.secret == null);
        }
        return false;
    }
    
    @Override
    public int hashCode() {
        int result = (this.data_hash != null) ? this.data_hash.hashCode() : 0;
        result = 31 * result + ((this.secret != null) ? this.secret.hashCode() : 0);
        return result;
    }
    
    @Override
    public String toString() {
        return "DataCredentials{data_hash='" + this.data_hash + '\'' + ", secret='" + this.secret + '\'' + '}';
    }
}
