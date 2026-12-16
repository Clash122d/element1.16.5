// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.jdbc.spi;

public interface JdbcValuesSourceProcessingOptions
{
    Object getEffectiveOptionalObject();
    
    String getEffectiveOptionalEntityName();
    
    Object getEffectiveOptionalId();
    
    boolean shouldReturnProxies();
}
