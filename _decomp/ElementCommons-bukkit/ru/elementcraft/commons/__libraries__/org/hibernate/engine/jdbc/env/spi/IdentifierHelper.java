// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.env.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.naming.Identifier;

public interface IdentifierHelper
{
    Identifier normalizeQuoting(final Identifier p0);
    
    Identifier toIdentifier(final String p0);
    
    Identifier toIdentifier(final String p0, final boolean p1);
    
    Identifier applyGlobalQuoting(final String p0);
    
    boolean isReservedWord(final String p0);
    
    String toMetaDataCatalogName(final Identifier p0);
    
    String toMetaDataSchemaName(final Identifier p0);
    
    String toMetaDataObjectName(final Identifier p0);
}
