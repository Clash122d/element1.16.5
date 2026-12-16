// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.osgi.service.component.annotations;

public enum ReferencePolicy
{
    STATIC("static"), 
    DYNAMIC("dynamic");
    
    private final String value;
    
    private ReferencePolicy(final String value) {
        this.value = value;
    }
    
    @Override
    public String toString() {
        return this.value;
    }
}
