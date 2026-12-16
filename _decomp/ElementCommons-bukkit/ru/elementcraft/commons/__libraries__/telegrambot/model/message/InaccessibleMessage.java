// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.model.message;

public class InaccessibleMessage extends MaybeInaccessibleMessage
{
    public static final Integer INACCESSIBLE_MESSAGE_DATE;
    
    @Override
    public String toString() {
        return "InaccessibleMessage{chat=" + this.chat + ", message_id=" + this.message_id + ", date=" + this.date + '}';
    }
    
    static {
        INACCESSIBLE_MESSAGE_DATE = 0;
    }
}
