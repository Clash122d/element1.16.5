// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.model;

import java.util.Arrays;
import java.util.Objects;
import java.io.Serializable;

public class TextQuote implements Serializable
{
    private static final long serialVersionUID = 0L;
    private String text;
    private MessageEntity[] entities;
    private Integer position;
    private Boolean is_manual;
    
    public String text() {
        return this.text;
    }
    
    public MessageEntity[] entities() {
        return this.entities;
    }
    
    public Integer position() {
        return this.position;
    }
    
    public Boolean isManual() {
        return this.is_manual;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final TextQuote textQuote = (TextQuote)o;
        return Objects.equals(this.text, textQuote.text) && Arrays.equals(this.entities, textQuote.entities) && Objects.equals(this.position, textQuote.position) && Objects.equals(this.is_manual, textQuote.is_manual);
    }
    
    @Override
    public int hashCode() {
        int result = Objects.hash(this.text, this.position, this.is_manual);
        result = 31 * result + Arrays.hashCode(this.entities);
        return result;
    }
    
    @Override
    public String toString() {
        return "TextQuote{text='" + this.text + '\'' + ", entities=" + Arrays.toString(this.entities) + ", position=" + this.position + ", is_manual=" + this.is_manual + '}';
    }
}
