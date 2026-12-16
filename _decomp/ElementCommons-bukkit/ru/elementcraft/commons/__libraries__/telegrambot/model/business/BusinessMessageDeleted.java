// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.model.business;

import java.util.Arrays;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.telegrambot.model.Chat;

public class BusinessMessageDeleted
{
    private String business_connection_id;
    private Chat chat;
    private Integer[] message_ids;
    
    public String businessConnectionId() {
        return this.business_connection_id;
    }
    
    public Chat chat() {
        return this.chat;
    }
    
    public Integer[] messageIds() {
        return this.message_ids;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final BusinessMessageDeleted that = (BusinessMessageDeleted)o;
        return Objects.equals(this.business_connection_id, that.business_connection_id) && Objects.equals(this.chat, that.chat) && Objects.deepEquals(this.message_ids, that.message_ids);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.business_connection_id, this.chat, Arrays.hashCode(this.message_ids));
    }
    
    @Override
    public String toString() {
        return "BusinessMessageDeleted{business_connection_id='" + this.business_connection_id + '\'' + ", chat=" + this.chat + ", message_ids=" + Arrays.toString(this.message_ids) + '}';
    }
}
