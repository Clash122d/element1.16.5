// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.model.message.origin;

import java.util.Objects;
import java.io.Serializable;

public class MessageOrigin implements Serializable
{
    private static final long serialVersionUID = 0L;
    protected String type;
    protected Integer date;
    
    public MessageOrigin(final String type) {
        this.type = type;
    }
    
    public String type() {
        return this.type;
    }
    
    public Integer date() {
        return this.date;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final MessageOrigin that = (MessageOrigin)o;
        return Objects.equals(this.type, that.type) && Objects.equals(this.date, that.date);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.type, this.date);
    }
    
    @Override
    public String toString() {
        return "MessageOrigin{type='" + this.type + "',date='" + this.date + "'" + '}';
    }
}
