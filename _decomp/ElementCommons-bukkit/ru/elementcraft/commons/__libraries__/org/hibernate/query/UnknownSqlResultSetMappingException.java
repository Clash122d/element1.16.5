// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query;

import ru.elementcraft.commons.__libraries__.org.hibernate.MappingException;

public class UnknownSqlResultSetMappingException extends MappingException
{
    private final String unknownSqlResultSetMappingName;
    
    public UnknownSqlResultSetMappingException(final String unknownSqlResultSetMappingName) {
        super("The given SqlResultSetMapping name [" + unknownSqlResultSetMappingName + "] is unknown");
        this.unknownSqlResultSetMappingName = unknownSqlResultSetMappingName;
    }
    
    public String getUnknownSqlResultSetMappingName() {
        return this.unknownSqlResultSetMappingName;
    }
}
