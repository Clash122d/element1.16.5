// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.model.reaction;

import java.util.Objects;
import java.io.Serializable;

public class ReactionType implements Serializable
{
    private static final long serialVersionUID = 0L;
    private final String type;
    
    public ReactionType(final String type) {
        this.type = type;
    }
    
    public String type() {
        return this.type;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final ReactionType that = (ReactionType)o;
        return Objects.equals(this.type, that.type);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.type);
    }
    
    @Override
    public String toString() {
        return "ReactionType{type='" + this.type + '\'' + '}';
    }
}
