// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm;

public class EntityTypeException extends IllegalArgumentException
{
    private final String reference;
    
    public EntityTypeException(final String message, final String reference) {
        super(message);
        this.reference = reference;
    }
    
    public String getReference() {
        return this.reference;
    }
}
