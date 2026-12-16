// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.context.spi;

public interface CurrentTenantIdentifierResolver<T>
{
    T resolveCurrentTenantIdentifier();
    
    boolean validateExistingCurrentSessions();
    
    default boolean isRoot(final T tenantId) {
        return false;
    }
}
