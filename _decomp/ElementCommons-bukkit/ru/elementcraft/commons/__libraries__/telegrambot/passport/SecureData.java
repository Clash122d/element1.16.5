// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.passport;

import java.lang.reflect.Field;
import java.io.Serializable;

public class SecureData implements Serializable
{
    private static final long serialVersionUID = 0L;
    private SecureValue personal_details;
    private SecureValue passport;
    private SecureValue internal_passport;
    private SecureValue driver_license;
    private SecureValue identity_card;
    private SecureValue address;
    private SecureValue utility_bill;
    private SecureValue bank_statement;
    private SecureValue rental_agreement;
    private SecureValue passport_registration;
    private SecureValue temporary_registration;
    
    public SecureValue ofType(final EncryptedPassportElement.Type type) {
        try {
            final Field field = this.getClass().getDeclaredField(type.name());
            return (SecureValue)field.get(this);
        }
        catch (final Exception e) {
            return null;
        }
    }
    
    public SecureValue personalDetails() {
        return this.personal_details;
    }
    
    public SecureValue passport() {
        return this.passport;
    }
    
    public SecureValue internalPassport() {
        return this.internal_passport;
    }
    
    public SecureValue driverLicense() {
        return this.driver_license;
    }
    
    public SecureValue identityCard() {
        return this.identity_card;
    }
    
    public SecureValue address() {
        return this.address;
    }
    
    public SecureValue utilityBill() {
        return this.utility_bill;
    }
    
    public SecureValue bankStatement() {
        return this.bank_statement;
    }
    
    public SecureValue rentalAgreement() {
        return this.rental_agreement;
    }
    
    public SecureValue passportRegistration() {
        return this.passport_registration;
    }
    
    public SecureValue temporaryRegistration() {
        return this.temporary_registration;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final SecureData that = (SecureData)o;
        Label_0062: {
            if (this.personal_details != null) {
                if (this.personal_details.equals(that.personal_details)) {
                    break Label_0062;
                }
            }
            else if (that.personal_details == null) {
                break Label_0062;
            }
            return false;
        }
        Label_0095: {
            if (this.passport != null) {
                if (this.passport.equals(that.passport)) {
                    break Label_0095;
                }
            }
            else if (that.passport == null) {
                break Label_0095;
            }
            return false;
        }
        Label_0128: {
            if (this.internal_passport != null) {
                if (this.internal_passport.equals(that.internal_passport)) {
                    break Label_0128;
                }
            }
            else if (that.internal_passport == null) {
                break Label_0128;
            }
            return false;
        }
        Label_0161: {
            if (this.driver_license != null) {
                if (this.driver_license.equals(that.driver_license)) {
                    break Label_0161;
                }
            }
            else if (that.driver_license == null) {
                break Label_0161;
            }
            return false;
        }
        Label_0194: {
            if (this.identity_card != null) {
                if (this.identity_card.equals(that.identity_card)) {
                    break Label_0194;
                }
            }
            else if (that.identity_card == null) {
                break Label_0194;
            }
            return false;
        }
        Label_0227: {
            if (this.address != null) {
                if (this.address.equals(that.address)) {
                    break Label_0227;
                }
            }
            else if (that.address == null) {
                break Label_0227;
            }
            return false;
        }
        Label_0260: {
            if (this.utility_bill != null) {
                if (this.utility_bill.equals(that.utility_bill)) {
                    break Label_0260;
                }
            }
            else if (that.utility_bill == null) {
                break Label_0260;
            }
            return false;
        }
        Label_0293: {
            if (this.bank_statement != null) {
                if (this.bank_statement.equals(that.bank_statement)) {
                    break Label_0293;
                }
            }
            else if (that.bank_statement == null) {
                break Label_0293;
            }
            return false;
        }
        Label_0326: {
            if (this.rental_agreement != null) {
                if (this.rental_agreement.equals(that.rental_agreement)) {
                    break Label_0326;
                }
            }
            else if (that.rental_agreement == null) {
                break Label_0326;
            }
            return false;
        }
        if (this.passport_registration != null) {
            if (this.passport_registration.equals(that.passport_registration)) {
                return (this.temporary_registration != null) ? this.temporary_registration.equals(that.temporary_registration) : (that.temporary_registration == null);
            }
        }
        else if (that.passport_registration == null) {
            return (this.temporary_registration != null) ? this.temporary_registration.equals(that.temporary_registration) : (that.temporary_registration == null);
        }
        return false;
    }
    
    @Override
    public int hashCode() {
        int result = (this.personal_details != null) ? this.personal_details.hashCode() : 0;
        result = 31 * result + ((this.passport != null) ? this.passport.hashCode() : 0);
        result = 31 * result + ((this.internal_passport != null) ? this.internal_passport.hashCode() : 0);
        result = 31 * result + ((this.driver_license != null) ? this.driver_license.hashCode() : 0);
        result = 31 * result + ((this.identity_card != null) ? this.identity_card.hashCode() : 0);
        result = 31 * result + ((this.address != null) ? this.address.hashCode() : 0);
        result = 31 * result + ((this.utility_bill != null) ? this.utility_bill.hashCode() : 0);
        result = 31 * result + ((this.bank_statement != null) ? this.bank_statement.hashCode() : 0);
        result = 31 * result + ((this.rental_agreement != null) ? this.rental_agreement.hashCode() : 0);
        result = 31 * result + ((this.passport_registration != null) ? this.passport_registration.hashCode() : 0);
        result = 31 * result + ((this.temporary_registration != null) ? this.temporary_registration.hashCode() : 0);
        return result;
    }
    
    @Override
    public String toString() {
        return "SecureData{personal_details=" + this.personal_details + ", passport=" + this.passport + ", internal_passport=" + this.internal_passport + ", driver_license=" + this.driver_license + ", identity_card=" + this.identity_card + ", address=" + this.address + ", utility_bill=" + this.utility_bill + ", bank_statement=" + this.bank_statement + ", rental_agreement=" + this.rental_agreement + ", passport_registration=" + this.passport_registration + ", temporary_registration=" + this.temporary_registration + '}';
    }
}
