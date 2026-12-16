// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.model.chatboost;

import java.util.Objects;
import ru.elementcraft.commons.__libraries__.telegrambot.model.Chat;

public class ChatBoostUpdated
{
    private Chat chat;
    private ChatBoost boost;
    
    public Chat chat() {
        return this.chat;
    }
    
    public ChatBoost boost() {
        return this.boost;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final ChatBoostUpdated that = (ChatBoostUpdated)o;
        return Objects.equals(this.chat, that.chat) && Objects.equals(this.boost, that.boost);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.chat, this.boost);
    }
    
    @Override
    public String toString() {
        return "ChatBoostUpdated{chat=" + this.chat + ", boost=" + this.boost + '}';
    }
}
