// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.model;

import java.util.Objects;
import java.util.List;
import java.io.Serializable;

public class VideoChatParticipantsInvited implements Serializable
{
    private static final long serialVersionUID = 0L;
    private List<User> users;
    
    public List<User> users() {
        return this.users;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final VideoChatParticipantsInvited that = (VideoChatParticipantsInvited)o;
        return Objects.equals(this.users, that.users);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.users);
    }
    
    @Override
    public String toString() {
        return "VideoChatParticipantsInvited{users=" + this.users + '}';
    }
}
