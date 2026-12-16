// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api.search.query;

public class ReturnAttribute
{
    private final String identifier;
    private final String property;
    
    public ReturnAttribute(final String identifier) {
        this(identifier, null);
    }
    
    public ReturnAttribute(final String identifier, final String property) {
        this.identifier = identifier;
        this.property = property;
    }
    
    public String getIdentifier() {
        return this.identifier;
    }
    
    public String getProperty() {
        return this.property;
    }
}
