// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.model.chatboost.source;

import java.util.Objects;
import ru.elementcraft.commons.__libraries__.telegrambot.model.User;
import java.io.Serializable;

public class ChatBoostSource implements Serializable
{
    private static final long serialVersionUID = 0L;
    protected String source;
    protected User user;
    
    ChatBoostSource() {
    }
    
    public ChatBoostSource(final String source) {
        this.source = source;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final ChatBoostSource that = (ChatBoostSource)o;
        return Objects.equals(this.source, that.source) && Objects.equals(this.user, that.user);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.source, this.user);
    }
    
    @Override
    public String toString() {
        return "ChatBoostSource{source='" + this.source + "',user='" + this.user + "'" + '}';
    }
}
