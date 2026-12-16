// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.model;

import java.io.Serializable;

public class ResponseParameters implements Serializable
{
    private static final long serialVersionUID = 0L;
    private Long migrate_to_chat_id;
    private Integer retry_after;
    
    public Long migrateToChatId() {
        return this.migrate_to_chat_id;
    }
    
    public Integer retryAfter() {
        return this.retry_after;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final ResponseParameters that = (ResponseParameters)o;
        if (this.migrate_to_chat_id != null) {
            if (this.migrate_to_chat_id.equals(that.migrate_to_chat_id)) {
                return (this.retry_after != null) ? this.retry_after.equals(that.retry_after) : (that.retry_after == null);
            }
        }
        else if (that.migrate_to_chat_id == null) {
            return (this.retry_after != null) ? this.retry_after.equals(that.retry_after) : (that.retry_after == null);
        }
        return false;
    }
    
    @Override
    public int hashCode() {
        int result = (this.migrate_to_chat_id != null) ? this.migrate_to_chat_id.hashCode() : 0;
        result = 31 * result + ((this.retry_after != null) ? this.retry_after.hashCode() : 0);
        return result;
    }
    
    @Override
    public String toString() {
        return "ResponseParameters{migrate_to_chat_id=" + this.migrate_to_chat_id + ", retry_after=" + this.retry_after + '}';
    }
}
