// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.model;

import java.util.Objects;
import java.io.Serializable;

public class BotName implements Serializable
{
    private static final long serialVersionUID = 0L;
    private String name;
    
    BotName() {
    }
    
    public String name() {
        return this.name;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final BotName that = (BotName)o;
        return Objects.equals(this.name, that.name);
    }
    
    @Override
    public int hashCode() {
        return (this.name != null) ? this.name.hashCode() : 0;
    }
    
    @Override
    public String toString() {
        return "BotName{, name='" + this.name + '\'' + '}';
    }
}
