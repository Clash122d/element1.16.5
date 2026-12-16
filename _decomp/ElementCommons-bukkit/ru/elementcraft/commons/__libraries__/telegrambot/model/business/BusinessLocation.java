// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.model.business;

import java.util.Objects;
import ru.elementcraft.commons.__libraries__.telegrambot.model.Location;

public class BusinessLocation
{
    private String address;
    private Location location;
    
    public String address() {
        return this.address;
    }
    
    public Location location() {
        return this.location;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final BusinessLocation that = (BusinessLocation)o;
        return Objects.equals(this.address, that.address) && Objects.equals(this.location, that.location);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.address, this.location);
    }
    
    @Override
    public String toString() {
        return "BusinessLocation{address='" + this.address + '\'' + ", location=" + this.location + '}';
    }
}
