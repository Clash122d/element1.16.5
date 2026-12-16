// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.passport;

import java.io.Serializable;

public class FileCredentials implements Serializable
{
    private static final long serialVersionUID = 0L;
    private String file_hash;
    private String secret;
    
    public String fileHash() {
        return this.file_hash;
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
        final FileCredentials that = (FileCredentials)o;
        if (this.file_hash != null) {
            if (this.file_hash.equals(that.file_hash)) {
                return (this.secret != null) ? this.secret.equals(that.secret) : (that.secret == null);
            }
        }
        else if (that.file_hash == null) {
            return (this.secret != null) ? this.secret.equals(that.secret) : (that.secret == null);
        }
        return false;
    }
    
    @Override
    public int hashCode() {
        int result = (this.file_hash != null) ? this.file_hash.hashCode() : 0;
        result = 31 * result + ((this.secret != null) ? this.secret.hashCode() : 0);
        return result;
    }
    
    @Override
    public String toString() {
        return "FileCredentials{file_hash='" + this.file_hash + '\'' + ", secret='" + this.secret + '\'' + '}';
    }
}
