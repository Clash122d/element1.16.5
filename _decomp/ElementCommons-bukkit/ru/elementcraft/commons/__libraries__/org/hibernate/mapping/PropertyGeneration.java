// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.mapping;

import ru.elementcraft.commons.__libraries__.org.hibernate.Remove;
import java.io.Serializable;

@Deprecated
@Remove
public class PropertyGeneration implements Serializable
{
    public static final PropertyGeneration NEVER;
    public static final PropertyGeneration INSERT;
    public static final PropertyGeneration ALWAYS;
    private final String name;
    
    private PropertyGeneration(final String name) {
        this.name = name;
    }
    
    public String getName() {
        return this.name;
    }
    
    public static PropertyGeneration parse(final String name) {
        if ("insert".equalsIgnoreCase(name)) {
            return PropertyGeneration.INSERT;
        }
        if ("always".equalsIgnoreCase(name)) {
            return PropertyGeneration.ALWAYS;
        }
        return PropertyGeneration.NEVER;
    }
    
    private Object readResolve() {
        return parse(this.name);
    }
    
    @Override
    public String toString() {
        return this.getClass().getSimpleName() + "(" + this.getName();
    }
    
    static {
        NEVER = new PropertyGeneration("never");
        INSERT = new PropertyGeneration("insert");
        ALWAYS = new PropertyGeneration("always");
    }
}
