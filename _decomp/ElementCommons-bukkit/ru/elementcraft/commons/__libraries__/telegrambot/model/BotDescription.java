// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.model;

import java.util.Objects;
import java.io.Serializable;

public class BotDescription implements Serializable
{
    private static final long serialVersionUID = 0L;
    private String description;
    
    BotDescription() {
    }
    
    public String description() {
        return this.description;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final BotDescription that = (BotDescription)o;
        return Objects.equals(this.description, that.description);
    }
    
    @Override
    public int hashCode() {
        return (this.description != null) ? this.description.hashCode() : 0;
    }
    
    @Override
    public String toString() {
        return "BotDescription{, description='" + this.description + '\'' + '}';
    }
}
