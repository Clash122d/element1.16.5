// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.model;

import java.util.Objects;
import java.io.Serializable;

public class MessageId implements Serializable
{
    private static final long serialVersionUID = 0L;
    private Integer message_id;
    
    public Integer messageId() {
        return this.message_id;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final MessageId messageId = (MessageId)o;
        return Objects.equals(this.message_id, messageId.message_id);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.message_id);
    }
    
    @Override
    public String toString() {
        return "MessageId{message_id=" + this.message_id + '}';
    }
}
