// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate;

import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.StringHelper;

public class TransientPropertyValueException extends TransientObjectException
{
    private final String transientEntityName;
    private final String propertyOwnerEntityName;
    private final String propertyName;
    
    public TransientPropertyValueException(final String message, final String transientEntityName, final String propertyOwnerEntityName, final String propertyName) {
        super(message);
        this.transientEntityName = transientEntityName;
        this.propertyOwnerEntityName = propertyOwnerEntityName;
        this.propertyName = propertyName;
    }
    
    public String getTransientEntityName() {
        return this.transientEntityName;
    }
    
    public String getPropertyOwnerEntityName() {
        return this.propertyOwnerEntityName;
    }
    
    public String getPropertyName() {
        return this.propertyName;
    }
    
    @Override
    public String getMessage() {
        return super.getMessage() + ": " + StringHelper.qualify(this.propertyOwnerEntityName, this.propertyName) + " -> " + this.transientEntityName;
    }
}
