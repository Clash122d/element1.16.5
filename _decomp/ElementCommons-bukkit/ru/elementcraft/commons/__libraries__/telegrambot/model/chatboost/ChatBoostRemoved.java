// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.model.chatboost;

import java.util.Objects;
import ru.elementcraft.commons.__libraries__.telegrambot.model.chatboost.source.ChatBoostSource;
import ru.elementcraft.commons.__libraries__.telegrambot.model.Chat;

public class ChatBoostRemoved
{
    private Chat chat;
    private String boost_id;
    private Integer remove_date;
    private ChatBoostSource source;
    
    public Chat chat() {
        return this.chat;
    }
    
    public String boostId() {
        return this.boost_id;
    }
    
    public Integer removeDate() {
        return this.remove_date;
    }
    
    public ChatBoostSource source() {
        return this.source;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final ChatBoostRemoved that = (ChatBoostRemoved)o;
        return Objects.equals(this.chat, that.chat) && Objects.equals(this.boost_id, that.boost_id) && Objects.equals(this.remove_date, that.remove_date) && Objects.equals(this.source, that.source);
    }
    
    @Override
    public int hashCode() {
        return (this.boost_id != null) ? this.boost_id.hashCode() : 0;
    }
    
    @Override
    public String toString() {
        return "ChatBoostRemoved{chat=" + this.chat + ", boost_id='" + this.boost_id + '\'' + ", remove_date=" + this.remove_date + ", source=" + this.source + '}';
    }
}
