// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.model.request;

import java.io.Serializable;

public class InputContactMessageContent extends InputMessageContent implements Serializable
{
    private static final long serialVersionUID = 0L;
    private String phone_number;
    private String first_name;
    private String last_name;
    private String vcard;
    
    public InputContactMessageContent(final String phoneNumber, final String firstName) {
        this.phone_number = phoneNumber;
        this.first_name = firstName;
    }
    
    public InputContactMessageContent lastName(final String lastName) {
        this.last_name = lastName;
        return this;
    }
    
    public InputContactMessageContent vcard(final String vcard) {
        this.vcard = vcard;
        return this;
    }
}
