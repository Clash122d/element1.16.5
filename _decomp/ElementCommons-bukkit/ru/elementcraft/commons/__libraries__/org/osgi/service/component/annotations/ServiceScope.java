// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.osgi.service.component.annotations;

public enum ServiceScope
{
    SINGLETON("singleton"), 
    BUNDLE("bundle"), 
    PROTOTYPE("prototype"), 
    DEFAULT("<<default>>");
    
    private final String value;
    
    private ServiceScope(final String value) {
        this.value = value;
    }
    
    @Override
    public String toString() {
        return this.value;
    }
}
