// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.model.chatbackground;

import java.util.Objects;

public class BackgroundFill
{
    private final String type;
    
    public BackgroundFill(final String type) {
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
        final BackgroundFill that = (BackgroundFill)o;
        return Objects.equals(this.type, that.type);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.type);
    }
    
    @Override
    public String toString() {
        return "BackgroundFill{type='" + this.type + '\'' + '}';
    }
}
