// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.osgi.service.component.annotations;

public enum ReferenceCardinality
{
    OPTIONAL("0..1"), 
    MANDATORY("1..1"), 
    MULTIPLE("0..n"), 
    AT_LEAST_ONE("1..n");
    
    private final String value;
    
    private ReferenceCardinality(final String value) {
        this.value = value;
    }
    
    @Override
    public String toString() {
        return this.value;
    }
}
