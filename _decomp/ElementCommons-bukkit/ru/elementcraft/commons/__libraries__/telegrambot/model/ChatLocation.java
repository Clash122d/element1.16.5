// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.model;

import java.util.Objects;
import java.io.Serializable;

public class ChatLocation implements Serializable
{
    private static final long serialVersionUID = 0L;
    private Location location;
    private String address;
    
    public Location location() {
        return this.location;
    }
    
    public String address() {
        return this.address;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final ChatLocation that = (ChatLocation)o;
        return Objects.equals(this.location, that.location) && Objects.equals(this.address, that.address);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.location, this.address);
    }
    
    @Override
    public String toString() {
        return "ChatLocation{location=" + this.location + ", address='" + this.address + '\'' + '}';
    }
}
