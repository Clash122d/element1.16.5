// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.osgi.service.component.annotations;

public enum CollectionType
{
    SERVICE("service"), 
    REFERENCE("reference"), 
    SERVICEOBJECTS("serviceobjects"), 
    PROPERTIES("properties"), 
    TUPLE("tuple");
    
    private final String value;
    
    private CollectionType(final String value) {
        this.value = value;
    }
    
    @Override
    public String toString() {
        return this.value;
    }
}
