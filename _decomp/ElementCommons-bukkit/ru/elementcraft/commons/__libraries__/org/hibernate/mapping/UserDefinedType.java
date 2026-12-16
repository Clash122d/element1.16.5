// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.mapping;

import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.QualifiedTableName;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.Dialect;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.naming.Identifier;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.SqlStringGenerationContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.Incubating;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.ContributableDatabaseObject;
import java.io.Serializable;

@Incubating
public interface UserDefinedType extends Serializable, ContributableDatabaseObject
{
    String getQualifiedName(final SqlStringGenerationContext p0);
    
    String getName();
    
    Identifier getNameIdentifier();
    
    String getQuotedName();
    
    String getQuotedName(final Dialect p0);
    
    QualifiedTableName getQualifiedTableName();
    
    boolean isQuoted();
    
    String getSchema();
    
    String getQuotedSchema();
    
    String getQuotedSchema(final Dialect p0);
    
    boolean isSchemaQuoted();
    
    String getCatalog();
    
    String getQuotedCatalog();
    
    boolean isCatalogQuoted();
}
