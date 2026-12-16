// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi;

import org.checkerframework.dataflow.qual.Pure;
import org.checkerframework.checker.nullness.qual.EnsuresNonNullIf;
import java.io.Serializable;

public final class AssociationKey implements Serializable
{
    private final EntityKey ownerKey;
    private final String propertyName;
    
    public AssociationKey(final EntityKey ownerKey, final String propertyName) {
        this.ownerKey = ownerKey;
        this.propertyName = propertyName;
    }
    
    @EnsuresNonNullIf(expression = { "#1" }, result = true)
    @Pure
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final AssociationKey that = (AssociationKey)o;
        return this.ownerKey.equals(that.ownerKey) && this.propertyName.equals(that.propertyName);
    }
    
    @Pure
    @Override
    public int hashCode() {
        int result = this.ownerKey.hashCode();
        result = 31 * result + this.propertyName.hashCode();
        return result;
    }
}
