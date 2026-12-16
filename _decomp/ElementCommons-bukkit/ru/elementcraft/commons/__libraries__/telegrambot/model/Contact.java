// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.model;

import java.io.Serializable;

public class Contact implements Serializable
{
    private static final long serialVersionUID = 0L;
    private String phone_number;
    private String first_name;
    private String last_name;
    private Long user_id;
    private String vcard;
    
    public String phoneNumber() {
        return this.phone_number;
    }
    
    public String firstName() {
        return this.first_name;
    }
    
    public String lastName() {
        return this.last_name;
    }
    
    public Long userId() {
        return this.user_id;
    }
    
    public String vcard() {
        return this.vcard;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final Contact contact = (Contact)o;
        Label_0062: {
            if (this.phone_number != null) {
                if (this.phone_number.equals(contact.phone_number)) {
                    break Label_0062;
                }
            }
            else if (contact.phone_number == null) {
                break Label_0062;
            }
            return false;
        }
        Label_0095: {
            if (this.first_name != null) {
                if (this.first_name.equals(contact.first_name)) {
                    break Label_0095;
                }
            }
            else if (contact.first_name == null) {
                break Label_0095;
            }
            return false;
        }
        Label_0128: {
            if (this.last_name != null) {
                if (this.last_name.equals(contact.last_name)) {
                    break Label_0128;
                }
            }
            else if (contact.last_name == null) {
                break Label_0128;
            }
            return false;
        }
        if (this.user_id != null) {
            if (this.user_id.equals(contact.user_id)) {
                return (this.vcard != null) ? this.vcard.equals(contact.vcard) : (contact.vcard == null);
            }
        }
        else if (contact.user_id == null) {
            return (this.vcard != null) ? this.vcard.equals(contact.vcard) : (contact.vcard == null);
        }
        return false;
    }
    
    @Override
    public int hashCode() {
        return (this.phone_number != null) ? this.phone_number.hashCode() : 0;
    }
    
    @Override
    public String toString() {
        return "Contact{phone_number='" + this.phone_number + '\'' + ", first_name='" + this.first_name + '\'' + ", last_name='" + this.last_name + '\'' + ", user_id=" + this.user_id + ", vcard='" + this.vcard + '\'' + '}';
    }
}
