// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.jpa.internal.util;

import ru.elementcraft.commons.__libraries__.jakarta.persistence.PersistenceException;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.spi.PersistenceUnitTransactionType;

public class PersistenceUnitTransactionTypeHelper
{
    private PersistenceUnitTransactionTypeHelper() {
    }
    
    public static PersistenceUnitTransactionType interpretTransactionType(final Object value) {
        if (value == null) {
            return null;
        }
        if (value instanceof PersistenceUnitTransactionType) {
            return (PersistenceUnitTransactionType)value;
        }
        final String stringValue = value.toString().trim();
        if (stringValue.isEmpty()) {
            return null;
        }
        if (stringValue.equalsIgnoreCase("JTA")) {
            return PersistenceUnitTransactionType.JTA;
        }
        if (stringValue.equalsIgnoreCase("RESOURCE_LOCAL")) {
            return PersistenceUnitTransactionType.RESOURCE_LOCAL;
        }
        throw new PersistenceException("Unknown TransactionType: '" + stringValue);
    }
}
