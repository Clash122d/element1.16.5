// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.osgi.service.component.annotations;

public enum ReferenceScope
{
    BUNDLE("bundle"), 
    PROTOTYPE("prototype"), 
    PROTOTYPE_REQUIRED("prototype_required");
    
    private final String value;
    
    private ReferenceScope(final String value) {
        this.value = value;
    }
    
    @Override
    public String toString() {
        return this.value;
    }
}
