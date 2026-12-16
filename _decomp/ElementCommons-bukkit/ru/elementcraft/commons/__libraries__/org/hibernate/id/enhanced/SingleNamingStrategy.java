// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.id.enhanced;

import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.QualifiedNameParser;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.QualifiedSequenceName;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.env.spi.JdbcEnvironment;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.QualifiedName;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.ServiceRegistry;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.naming.Identifier;

public class SingleNamingStrategy implements ImplicitDatabaseObjectNamingStrategy
{
    public static final String STRATEGY_NAME = "single";
    
    @Override
    public QualifiedName determineSequenceName(final Identifier catalogName, final Identifier schemaName, final Map<?, ?> configValues, final ServiceRegistry serviceRegistry) {
        return new QualifiedSequenceName(catalogName, schemaName, serviceRegistry.requireService(JdbcEnvironment.class).getIdentifierHelper().toIdentifier("hibernate_sequence"));
    }
    
    @Override
    public QualifiedName determineTableName(final Identifier catalogName, final Identifier schemaName, final Map<?, ?> configValues, final ServiceRegistry serviceRegistry) {
        return new QualifiedNameParser.NameParts(catalogName, schemaName, serviceRegistry.requireService(JdbcEnvironment.class).getIdentifierHelper().toIdentifier("hibernate_sequences"));
    }
}
