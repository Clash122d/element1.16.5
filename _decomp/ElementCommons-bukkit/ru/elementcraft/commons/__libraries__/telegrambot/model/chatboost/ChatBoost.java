// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.model.chatboost;

import java.util.Objects;
import ru.elementcraft.commons.__libraries__.telegrambot.model.chatboost.source.ChatBoostSource;

public class ChatBoost
{
    private String boost_id;
    private Integer add_date;
    private Integer expiration_date;
    private ChatBoostSource source;
    
    public String boostId() {
        return this.boost_id;
    }
    
    public Integer addDate() {
        return this.add_date;
    }
    
    public Integer expirationDate() {
        return this.expiration_date;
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
        final ChatBoost chatBoost = (ChatBoost)o;
        return Objects.equals(this.boost_id, chatBoost.boost_id) && Objects.equals(this.add_date, chatBoost.add_date) && Objects.equals(this.expiration_date, chatBoost.expiration_date) && Objects.equals(this.source, chatBoost.source);
    }
    
    @Override
    public int hashCode() {
        return (this.boost_id != null) ? this.boost_id.hashCode() : 0;
    }
    
    @Override
    public String toString() {
        return "ChatBoost{boost_id='" + this.boost_id + '\'' + ", add_date=" + this.add_date + ", expiration_date=" + this.expiration_date + ", source=" + this.source + '}';
    }
}
