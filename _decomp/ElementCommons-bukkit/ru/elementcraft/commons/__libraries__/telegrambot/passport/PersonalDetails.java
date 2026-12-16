// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.passport;

import java.io.Serializable;

public class PersonalDetails extends DecryptedData implements Serializable
{
    private static final long serialVersionUID = 0L;
    private String first_name;
    private String last_name;
    private String middle_name;
    private String birth_date;
    private String gender;
    private String country_code;
    private String residence_country_code;
    private String first_name_native;
    private String last_name_native;
    private String middle_name_native;
    
    public String firstName() {
        return this.first_name;
    }
    
    public String lastName() {
        return this.last_name;
    }
    
    public String middleName() {
        return this.middle_name;
    }
    
    public String birthDate() {
        return this.birth_date;
    }
    
    public String gender() {
        return this.gender;
    }
    
    public String countryCode() {
        return this.country_code;
    }
    
    public String residenceCountryCode() {
        return this.residence_country_code;
    }
    
    public String firstNameNative() {
        return this.first_name_native;
    }
    
    public String lastNameNative() {
        return this.last_name_native;
    }
    
    public String middleNameNative() {
        return this.middle_name_native;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final PersonalDetails that = (PersonalDetails)o;
        Label_0062: {
            if (this.first_name != null) {
                if (this.first_name.equals(that.first_name)) {
                    break Label_0062;
                }
            }
            else if (that.first_name == null) {
                break Label_0062;
            }
            return false;
        }
        Label_0095: {
            if (this.last_name != null) {
                if (this.last_name.equals(that.last_name)) {
                    break Label_0095;
                }
            }
            else if (that.last_name == null) {
                break Label_0095;
            }
            return false;
        }
        Label_0128: {
            if (this.middle_name != null) {
                if (this.middle_name.equals(that.middle_name)) {
                    break Label_0128;
                }
            }
            else if (that.middle_name == null) {
                break Label_0128;
            }
            return false;
        }
        Label_0161: {
            if (this.birth_date != null) {
                if (this.birth_date.equals(that.birth_date)) {
                    break Label_0161;
                }
            }
            else if (that.birth_date == null) {
                break Label_0161;
            }
            return false;
        }
        Label_0194: {
            if (this.gender != null) {
                if (this.gender.equals(that.gender)) {
                    break Label_0194;
                }
            }
            else if (that.gender == null) {
                break Label_0194;
            }
            return false;
        }
        Label_0227: {
            if (this.country_code != null) {
                if (this.country_code.equals(that.country_code)) {
                    break Label_0227;
                }
            }
            else if (that.country_code == null) {
                break Label_0227;
            }
            return false;
        }
        Label_0260: {
            if (this.residence_country_code != null) {
                if (this.residence_country_code.equals(that.residence_country_code)) {
                    break Label_0260;
                }
            }
            else if (that.residence_country_code == null) {
                break Label_0260;
            }
            return false;
        }
        Label_0293: {
            if (this.first_name_native != null) {
                if (this.first_name_native.equals(that.first_name_native)) {
                    break Label_0293;
                }
            }
            else if (that.first_name_native == null) {
                break Label_0293;
            }
            return false;
        }
        if (this.last_name_native != null) {
            if (this.last_name_native.equals(that.last_name_native)) {
                return (this.middle_name_native != null) ? this.middle_name_native.equals(that.middle_name_native) : (that.middle_name_native == null);
            }
        }
        else if (that.last_name_native == null) {
            return (this.middle_name_native != null) ? this.middle_name_native.equals(that.middle_name_native) : (that.middle_name_native == null);
        }
        return false;
    }
    
    @Override
    public int hashCode() {
        int result = (this.first_name != null) ? this.first_name.hashCode() : 0;
        result = 31 * result + ((this.last_name != null) ? this.last_name.hashCode() : 0);
        result = 31 * result + ((this.middle_name != null) ? this.middle_name.hashCode() : 0);
        result = 31 * result + ((this.birth_date != null) ? this.birth_date.hashCode() : 0);
        result = 31 * result + ((this.gender != null) ? this.gender.hashCode() : 0);
        result = 31 * result + ((this.country_code != null) ? this.country_code.hashCode() : 0);
        result = 31 * result + ((this.residence_country_code != null) ? this.residence_country_code.hashCode() : 0);
        result = 31 * result + ((this.first_name_native != null) ? this.first_name_native.hashCode() : 0);
        result = 31 * result + ((this.last_name_native != null) ? this.last_name_native.hashCode() : 0);
        result = 31 * result + ((this.middle_name_native != null) ? this.middle_name_native.hashCode() : 0);
        return result;
    }
    
    @Override
    public String toString() {
        return "PersonalDetails{first_name='" + this.first_name + '\'' + ", last_name='" + this.last_name + '\'' + ", middle_name='" + this.middle_name + '\'' + ", birth_date='" + this.birth_date + '\'' + ", gender='" + this.gender + '\'' + ", country_code='" + this.country_code + '\'' + ", residence_country_code='" + this.residence_country_code + '\'' + ", first_name_native='" + this.first_name_native + '\'' + ", last_name_native='" + this.last_name_native + '\'' + ", middle_name_native='" + this.middle_name_native + '\'' + '}';
    }
}
