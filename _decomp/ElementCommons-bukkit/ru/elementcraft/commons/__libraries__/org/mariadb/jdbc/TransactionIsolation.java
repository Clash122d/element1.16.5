// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.mariadb.jdbc;

public enum TransactionIsolation
{
    REPEATABLE_READ("REPEATABLE-READ", 4), 
    READ_COMMITTED("READ-COMMITTED", 2), 
    READ_UNCOMMITTED("READ-UNCOMMITTED", 1), 
    SERIALIZABLE("SERIALIZABLE", 8);
    
    private final String value;
    private final int level;
    
    private TransactionIsolation(final String value, final int level) {
        this.value = value;
        this.level = level;
    }
    
    public static TransactionIsolation from(final String value) {
        for (final TransactionIsolation transactionIsolation : values()) {
            if (transactionIsolation.value.replaceAll("[ \\-_]", "").equalsIgnoreCase(value.replaceAll("[ \\-_]", ""))) {
                return transactionIsolation;
            }
        }
        throw new IllegalArgumentException(String.format("Wrong argument value '%s' for TransactionIsolation", value));
    }
    
    public String getValue() {
        return this.value;
    }
    
    public int getLevel() {
        return this.level;
    }
}
