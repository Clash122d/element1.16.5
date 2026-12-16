// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.model;

import java.util.Objects;
import java.io.Serializable;

public class MessageAutoDeleteTimerChanged implements Serializable
{
    private static final long serialVersionUID = 0L;
    private Integer message_auto_delete_time;
    
    public Integer messageAutoDeleteTime() {
        return this.message_auto_delete_time;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final MessageAutoDeleteTimerChanged that = (MessageAutoDeleteTimerChanged)o;
        return Objects.equals(this.message_auto_delete_time, that.message_auto_delete_time);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.message_auto_delete_time);
    }
    
    @Override
    public String toString() {
        return "MessageAutoDeleteTimerChanged{message_auto_delete_time=" + this.message_auto_delete_time + '}';
    }
}
