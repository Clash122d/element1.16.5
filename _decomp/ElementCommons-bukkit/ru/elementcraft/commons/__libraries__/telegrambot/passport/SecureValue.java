// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.passport;

import java.util.Arrays;
import java.io.Serializable;

public class SecureValue implements Serializable
{
    private static final long serialVersionUID = 0L;
    private DataCredentials data;
    private FileCredentials front_side;
    private FileCredentials reverse_side;
    private FileCredentials selfie;
    private FileCredentials[] translation;
    private FileCredentials[] files;
    
    public DataCredentials data() {
        return this.data;
    }
    
    public FileCredentials frontSide() {
        return this.front_side;
    }
    
    public FileCredentials reverseSide() {
        return this.reverse_side;
    }
    
    public FileCredentials selfie() {
        return this.selfie;
    }
    
    public FileCredentials[] translation() {
        return this.translation;
    }
    
    public FileCredentials[] files() {
        return this.files;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final SecureValue that = (SecureValue)o;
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
        Label_0095: {
            if (this.front_side != null) {
                if (this.front_side.equals(that.front_side)) {
                    break Label_0095;
                }
            }
            else if (that.front_side == null) {
                break Label_0095;
            }
            return false;
        }
        Label_0128: {
            if (this.reverse_side != null) {
                if (this.reverse_side.equals(that.reverse_side)) {
                    break Label_0128;
                }
            }
            else if (that.reverse_side == null) {
                break Label_0128;
            }
            return false;
        }
        if (this.selfie != null) {
            if (this.selfie.equals(that.selfie)) {
                return Arrays.equals(this.translation, that.translation) && Arrays.equals(this.files, that.files);
            }
        }
        else if (that.selfie == null) {
            return Arrays.equals(this.translation, that.translation) && Arrays.equals(this.files, that.files);
        }
        return false;
    }
    
    @Override
    public int hashCode() {
        int result = (this.data != null) ? this.data.hashCode() : 0;
        result = 31 * result + ((this.front_side != null) ? this.front_side.hashCode() : 0);
        result = 31 * result + ((this.reverse_side != null) ? this.reverse_side.hashCode() : 0);
        result = 31 * result + ((this.selfie != null) ? this.selfie.hashCode() : 0);
        result = 31 * result + Arrays.hashCode(this.translation);
        result = 31 * result + Arrays.hashCode(this.files);
        return result;
    }
    
    @Override
    public String toString() {
        return "SecureValue{data=" + this.data + ", front_side=" + this.front_side + ", reverse_side=" + this.reverse_side + ", selfie=" + this.selfie + ", translation=" + Arrays.toString(this.translation) + ", files=" + Arrays.toString(this.files) + '}';
    }
}
