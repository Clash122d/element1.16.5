// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.model;

import java.util.Arrays;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.telegrambot.model.reaction.ReactionType;

public class MessageReactionUpdated
{
    private Chat chat;
    private Integer message_id;
    private User user;
    private Chat actor_chat;
    private Integer date;
    private ReactionType[] old_reaction;
    private ReactionType[] new_reaction;
    
    public Chat chat() {
        return this.chat;
    }
    
    public Integer messageId() {
        return this.message_id;
    }
    
    public User user() {
        return this.user;
    }
    
    public Chat actorChat() {
        return this.actor_chat;
    }
    
    public Integer date() {
        return this.date;
    }
    
    public ReactionType[] oldReaction() {
        return this.old_reaction;
    }
    
    public ReactionType[] newReaction() {
        return this.new_reaction;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final MessageReactionUpdated that = (MessageReactionUpdated)o;
        return Objects.equals(this.chat, that.chat) && Objects.equals(this.message_id, that.message_id) && Objects.equals(this.user, that.user) && Objects.equals(this.actor_chat, that.actor_chat) && Objects.equals(this.date, that.date) && Arrays.equals(this.old_reaction, that.old_reaction) && Arrays.equals(this.new_reaction, that.new_reaction);
    }
    
    @Override
    public int hashCode() {
        int result = Objects.hash(this.chat, this.message_id, this.user, this.actor_chat, this.date);
        result = 31 * result + Arrays.hashCode(this.old_reaction);
        result = 31 * result + Arrays.hashCode(this.new_reaction);
        return result;
    }
    
    @Override
    public String toString() {
        return "MessageReactionUpdated{chat=" + this.chat + ", message_id=" + this.message_id + ", user=" + this.user + ", actor_chat=" + this.actor_chat + ", date=" + this.date + ", old_reaction=" + Arrays.toString(this.old_reaction) + ", new_reaction=" + Arrays.toString(this.new_reaction) + '}';
    }
}
