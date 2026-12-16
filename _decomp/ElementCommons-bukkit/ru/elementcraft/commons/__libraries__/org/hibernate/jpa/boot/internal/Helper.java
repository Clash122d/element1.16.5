// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.jpa.boot.internal;

import ru.elementcraft.commons.__libraries__.jakarta.persistence.PersistenceException;
import ru.elementcraft.commons.__libraries__.org.hibernate.jpa.boot.spi.PersistenceUnitDescriptor;

public class Helper
{
    public static PersistenceException persistenceException(final PersistenceUnitDescriptor persistenceUnit, final String message) {
        return persistenceException(persistenceUnit, message, null);
    }
    
    public static PersistenceException persistenceException(final PersistenceUnitDescriptor persistenceUnit, final String message, final Exception cause) {
        return new PersistenceException(getExceptionHeader(persistenceUnit) + message, (Throwable)cause);
    }
    
    private static String getExceptionHeader(final PersistenceUnitDescriptor persistenceUnit) {
        return "[PersistenceUnit: " + persistenceUnit.getName() + "] ";
    }
}
