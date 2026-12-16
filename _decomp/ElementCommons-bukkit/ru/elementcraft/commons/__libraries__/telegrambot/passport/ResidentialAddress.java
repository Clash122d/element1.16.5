// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.passport;

import java.io.Serializable;

public class ResidentialAddress extends DecryptedData implements Serializable
{
    private static final long serialVersionUID = 0L;
    private String street_line1;
    private String street_line2;
    private String city;
    private String state;
    private String country_code;
    private String post_code;
    
    public String streetLine1() {
        return this.street_line1;
    }
    
    public String streetLine2() {
        return this.street_line2;
    }
    
    public String city() {
        return this.city;
    }
    
    public String state() {
        return this.state;
    }
    
    public String countryCode() {
        return this.country_code;
    }
    
    public String postCode() {
        return this.post_code;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final ResidentialAddress that = (ResidentialAddress)o;
        Label_0062: {
            if (this.street_line1 != null) {
                if (this.street_line1.equals(that.street_line1)) {
                    break Label_0062;
                }
            }
            else if (that.street_line1 == null) {
                break Label_0062;
            }
            return false;
        }
        Label_0095: {
            if (this.street_line2 != null) {
                if (this.street_line2.equals(that.street_line2)) {
                    break Label_0095;
                }
            }
            else if (that.street_line2 == null) {
                break Label_0095;
            }
            return false;
        }
        Label_0128: {
            if (this.city != null) {
                if (this.city.equals(that.city)) {
                    break Label_0128;
                }
            }
            else if (that.city == null) {
                break Label_0128;
            }
            return false;
        }
        Label_0161: {
            if (this.state != null) {
                if (this.state.equals(that.state)) {
                    break Label_0161;
                }
            }
            else if (that.state == null) {
                break Label_0161;
            }
            return false;
        }
        if (this.country_code != null) {
            if (this.country_code.equals(that.country_code)) {
                return (this.post_code != null) ? this.post_code.equals(that.post_code) : (that.post_code == null);
            }
        }
        else if (that.country_code == null) {
            return (this.post_code != null) ? this.post_code.equals(that.post_code) : (that.post_code == null);
        }
        return false;
    }
    
    @Override
    public int hashCode() {
        int result = (this.street_line1 != null) ? this.street_line1.hashCode() : 0;
        result = 31 * result + ((this.street_line2 != null) ? this.street_line2.hashCode() : 0);
        result = 31 * result + ((this.city != null) ? this.city.hashCode() : 0);
        result = 31 * result + ((this.state != null) ? this.state.hashCode() : 0);
        result = 31 * result + ((this.country_code != null) ? this.country_code.hashCode() : 0);
        result = 31 * result + ((this.post_code != null) ? this.post_code.hashCode() : 0);
        return result;
    }
    
    @Override
    public String toString() {
        return "ResidentialAddress{street_line1='" + this.street_line1 + '\'' + ", street_line2='" + this.street_line2 + '\'' + ", city='" + this.city + '\'' + ", state='" + this.state + '\'' + ", country_code='" + this.country_code + '\'' + ", post_code='" + this.post_code + '\'' + '}';
    }
}
