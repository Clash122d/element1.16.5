// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.model;

import java.util.Arrays;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.telegrambot.model.reaction.ReactionCount;

public class MessageReactionCountUpdated
{
    private Chat chat;
    private Integer message_id;
    private Integer date;
    private ReactionCount[] reactions;
    
    public Chat chat() {
        return this.chat;
    }
    
    public Integer messageId() {
        return this.message_id;
    }
    
    public Integer date() {
        return this.date;
    }
    
    public ReactionCount[] reactions() {
        return this.reactions;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final MessageReactionCountUpdated that = (MessageReactionCountUpdated)o;
        return Objects.equals(this.chat, that.chat) && Objects.equals(this.message_id, that.message_id) && Objects.equals(this.date, that.date) && Arrays.equals(this.reactions, that.reactions);
    }
    
    @Override
    public int hashCode() {
        int result = Objects.hash(this.chat, this.message_id, this.date);
        result = 31 * result + Arrays.hashCode(this.reactions);
        return result;
    }
    
    @Override
    public String toString() {
        return "MessageReactionCountUpdated{chat=" + this.chat + ", message_id=" + this.message_id + ", date=" + this.date + ", reactions=" + Arrays.toString(this.reactions) + '}';
    }
}
