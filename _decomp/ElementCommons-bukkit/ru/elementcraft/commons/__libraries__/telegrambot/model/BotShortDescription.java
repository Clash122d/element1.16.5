// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.model;

import java.util.Objects;
import java.io.Serializable;

public class BotShortDescription implements Serializable
{
    private static final long serialVersionUID = 0L;
    private String short_description;
    
    BotShortDescription() {
    }
    
    public String shortDescription() {
        return this.short_description;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final BotShortDescription that = (BotShortDescription)o;
        return Objects.equals(this.short_description, that.short_description);
    }
    
    @Override
    public int hashCode() {
        return (this.short_description != null) ? this.short_description.hashCode() : 0;
    }
    
    @Override
    public String toString() {
        return "BotShortDescription{, short_description='" + this.short_description + '\'' + '}';
    }
}
