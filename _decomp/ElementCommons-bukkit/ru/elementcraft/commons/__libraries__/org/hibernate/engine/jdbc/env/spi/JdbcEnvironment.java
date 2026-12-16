// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.env.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.spi.SqlExceptionHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.naming.Identifier;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstTranslatorFactory;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.Dialect;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.Service;

public interface JdbcEnvironment extends Service
{
    Dialect getDialect();
    
    SqlAstTranslatorFactory getSqlAstTranslatorFactory();
    
    ExtractedDatabaseMetaData getExtractedDatabaseMetaData();
    
    Identifier getCurrentCatalog();
    
    Identifier getCurrentSchema();
    
    @Deprecated
    QualifiedObjectNameFormatter getQualifiedObjectNameFormatter();
    
    IdentifierHelper getIdentifierHelper();
    
    NameQualifierSupport getNameQualifierSupport();
    
    SqlExceptionHelper getSqlExceptionHelper();
    
    LobCreatorBuilder getLobCreatorBuilder();
}
