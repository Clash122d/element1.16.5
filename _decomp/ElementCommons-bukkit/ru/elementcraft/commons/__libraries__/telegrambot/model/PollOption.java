// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.model;

import java.util.Arrays;
import java.io.Serializable;

public class PollOption implements Serializable
{
    private static final long serialVersionUID = 0L;
    private String text;
    private Integer voter_count;
    private MessageEntity[] text_entities;
    
    public String text() {
        return this.text;
    }
    
    public Integer voterCount() {
        return this.voter_count;
    }
    
    public MessageEntity[] textEntities() {
        return this.text_entities;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final PollOption that = (PollOption)o;
        if (!Arrays.equals(this.text_entities, that.text_entities)) {
            return false;
        }
        if (this.text != null) {
            if (this.text.equals(that.text)) {
                return (this.voter_count != null) ? this.voter_count.equals(that.voter_count) : (that.voter_count == null);
            }
        }
        else if (that.text == null) {
            return (this.voter_count != null) ? this.voter_count.equals(that.voter_count) : (that.voter_count == null);
        }
        return false;
    }
    
    @Override
    public int hashCode() {
        int result = (this.text != null) ? this.text.hashCode() : 0;
        result = 31 * result + ((this.voter_count != null) ? this.voter_count.hashCode() : 0);
        return result;
    }
    
    @Override
    public String toString() {
        return "PollOption{text='" + this.text + '\'' + ", voter_count=" + this.voter_count + ", text_entities=" + Arrays.toString(this.text_entities) + '}';
    }
}
