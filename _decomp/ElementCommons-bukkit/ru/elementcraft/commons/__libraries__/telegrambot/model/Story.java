// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.model;

import java.util.Objects;
import java.io.Serializable;

public class Story implements Serializable
{
    private static final long serialVersionUID = 0L;
    private Chat chat;
    private Integer id;
    
    public Chat chat() {
        return this.chat;
    }
    
    public Integer id() {
        return this.id;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final Story story = (Story)o;
        return Objects.equals(this.chat, story.chat) && Objects.equals(this.id, story.id);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.chat, this.id);
    }
    
    @Override
    public String toString() {
        return "Story{chat=" + this.chat + ", id=" + this.id + '}';
    }
}
