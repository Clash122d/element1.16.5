// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational;

import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.naming.Identifier;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.env.spi.IdentifierHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.Dialect;

public interface SqlStringGenerationContext
{
    Dialect getDialect();
    
    @Deprecated
    IdentifierHelper getIdentifierHelper();
    
    Identifier toIdentifier(final String p0);
    
    Identifier getDefaultCatalog();
    
    Identifier catalogWithDefault(final Identifier p0);
    
    Identifier getDefaultSchema();
    
    Identifier schemaWithDefault(final Identifier p0);
    
    String format(final QualifiedTableName p0);
    
    String format(final QualifiedSequenceName p0);
    
    String format(final QualifiedName p0);
    
    String formatWithoutCatalog(final QualifiedSequenceName p0);
    
    boolean isMigration();
}
