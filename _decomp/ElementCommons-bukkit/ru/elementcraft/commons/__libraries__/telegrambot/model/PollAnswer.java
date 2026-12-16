// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.model;

import java.util.Arrays;
import java.util.Objects;
import java.io.Serializable;

public class PollAnswer implements Serializable
{
    private static final long serialVersionUID = 0L;
    private String poll_id;
    private Chat voter_chat;
    private User user;
    private Integer[] option_ids;
    
    public String pollId() {
        return this.poll_id;
    }
    
    public Chat voterChat() {
        return this.voter_chat;
    }
    
    public User user() {
        return this.user;
    }
    
    public Integer[] optionIds() {
        return this.option_ids;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final PollAnswer that = (PollAnswer)o;
        return Objects.equals(this.poll_id, that.poll_id) && Objects.equals(this.voter_chat, that.voter_chat) && Objects.equals(this.user, that.user) && Arrays.equals(this.option_ids, that.option_ids);
    }
    
    @Override
    public int hashCode() {
        int result = Objects.hash(this.poll_id, this.voter_chat, this.user);
        result = 31 * result + Arrays.hashCode(this.option_ids);
        return result;
    }
    
    @Override
    public String toString() {
        return "PollAnswer{poll_id='" + this.poll_id + '\'' + ", voter_chat=" + this.voter_chat + ", user=" + this.user + ", option_ids=" + Arrays.toString(this.option_ids) + '}';
    }
}
