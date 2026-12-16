// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb;

import java.util.Locale;
import java.util.Objects;
import java.io.Serializable;

public class Origin implements Serializable
{
    public static final String UNKNOWN_FILE_PATH = "<unknown>";
    private final SourceType type;
    private final String name;
    
    public Origin(final SourceType type, final String name) {
        this.type = type;
        this.name = name;
    }
    
    public SourceType getType() {
        return this.type;
    }
    
    public String getName() {
        return this.name;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Origin)) {
            return false;
        }
        final Origin other = (Origin)o;
        return this.type == other.type && Objects.equals(this.name, other.name);
    }
    
    @Override
    public int hashCode() {
        int result = (this.type != null) ? this.type.hashCode() : 0;
        result = 31 * result + ((this.name != null) ? this.name.hashCode() : 0);
        return result;
    }
    
    @Override
    public String toString() {
        return String.format(Locale.ENGLISH, "Origin(name=%s,type=%s)", this.name, this.type);
    }
}
