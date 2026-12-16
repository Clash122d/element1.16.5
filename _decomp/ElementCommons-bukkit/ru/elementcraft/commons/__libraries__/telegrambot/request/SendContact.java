// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.request;

public class SendContact extends AbstractSendRequest<SendContact>
{
    public SendContact(final Object chatId, final String phoneNumber, final String firstName) {
        super(chatId);
        this.add("phone_number", phoneNumber);
        this.add("first_name", firstName);
    }
    
    public SendContact lastName(final String lastName) {
        return ((BaseRequest<SendContact, R>)this).add("last_name", lastName);
    }
    
    public SendContact vcard(final String vcard) {
        return ((BaseRequest<SendContact, R>)this).add("vcard", vcard);
    }
}
