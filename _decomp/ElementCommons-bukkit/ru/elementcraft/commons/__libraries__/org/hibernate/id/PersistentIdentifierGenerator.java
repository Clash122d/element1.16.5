// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.id;

public interface PersistentIdentifierGenerator extends OptimizableGenerator
{
    public static final String CATALOG = "catalog";
    public static final String SCHEMA = "schema";
    public static final String TABLE = "target_table";
    public static final String TABLES = "identity_tables";
    public static final String PK = "target_column";
    public static final String IDENTIFIER_NORMALIZER = "identifier_normalizer";
}
