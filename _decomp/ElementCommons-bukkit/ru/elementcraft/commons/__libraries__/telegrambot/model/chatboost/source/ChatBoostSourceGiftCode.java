// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.model.chatboost.source;

import java.util.Objects;
import java.io.Serializable;

public class ChatBoostSourceGiftCode extends ChatBoostSource implements Serializable
{
    private static final long serialVersionUID = 0L;
    public static final String CHAT_BOOST_TYPE = "gift_code";
    
    @Override
    public int hashCode() {
        return Objects.hash(this.source, this.user);
    }
    
    @Override
    public String toString() {
        return "ChatBoostSourceGiftCode{source='" + this.source + "',user='" + this.user + "'" + '}';
    }
}
