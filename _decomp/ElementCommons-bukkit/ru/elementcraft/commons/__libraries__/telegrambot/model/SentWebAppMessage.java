// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.model;

import java.util.Objects;
import java.io.Serializable;

public class SentWebAppMessage implements Serializable
{
    private static final long serialVersionUID = 0L;
    private String inline_message_id;
    
    public SentWebAppMessage() {
        this.inline_message_id = null;
    }
    
    public SentWebAppMessage(final String inlineMessageId) {
        this.inline_message_id = inlineMessageId;
    }
    
    public String inlineMessageId() {
        return this.inline_message_id;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final SentWebAppMessage that = (SentWebAppMessage)o;
        return Objects.equals(this.inline_message_id, that.inline_message_id);
    }
    
    @Override
    public int hashCode() {
        return (this.inline_message_id != null) ? this.inline_message_id.hashCode() : 0;
    }
    
    @Override
    public String toString() {
        return "SentWebAppMessage{inline_message_id='" + this.inline_message_id + '\'' + '}';
    }
}
