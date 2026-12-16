// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.api.jnbt;

public abstract class Tag
{
    private final String name;
    
    public Tag(final String name) {
        this.name = name;
    }
    
    public final String getName() {
        return this.name;
    }
    
    public abstract Object getValue();
}
