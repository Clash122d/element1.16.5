// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.id.enhanced;

import ru.elementcraft.commons.__libraries__.org.hibernate.MappingException;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.StringHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.QualifiedSequenceName;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.env.spi.JdbcEnvironment;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.QualifiedNameParser;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.config.ConfigurationHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.QualifiedName;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.ServiceRegistry;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.naming.Identifier;

public class StandardNamingStrategy implements ImplicitDatabaseObjectNamingStrategy
{
    public static final String STRATEGY_NAME = "standard";
    
    @Override
    public QualifiedName determineSequenceName(final Identifier catalogName, final Identifier schemaName, final Map<?, ?> configValues, final ServiceRegistry serviceRegistry) {
        final String rootTableName = ConfigurationHelper.getString("target_table", configValues);
        final String implicitName = implicitSequenceName(rootTableName, configValues, serviceRegistry);
        if (implicitName.contains(".")) {
            return QualifiedNameParser.INSTANCE.parse(implicitName);
        }
        return new QualifiedSequenceName(catalogName, schemaName, serviceRegistry.requireService(JdbcEnvironment.class).getIdentifierHelper().toIdentifier(implicitName));
    }
    
    private static String implicitSequenceName(final String rootTableName, final Map<?, ?> configValues, final ServiceRegistry serviceRegistry) {
        final String explicitSuffix = ConfigurationHelper.getString("sequence_per_entity_suffix", configValues);
        final String base = ConfigurationHelper.getString("implicit_name_base", configValues, rootTableName);
        if (StringHelper.isNotEmpty(explicitSuffix) && StringHelper.isNotEmpty(base)) {
            return Identifier.isQuoted(base) ? ("`" + Identifier.unQuote(base) + explicitSuffix) : (base + explicitSuffix);
        }
        final String annotationGeneratorName = ConfigurationHelper.getString("GENERATOR_NAME", configValues);
        if (StringHelper.isNotEmpty(annotationGeneratorName)) {
            return annotationGeneratorName;
        }
        if (StringHelper.isNotEmpty(base)) {
            return Identifier.isQuoted(base) ? ("`" + Identifier.unQuote(base) + "_SEQ`") : (base + "_SEQ");
        }
        throw new MappingException("Unable to determine implicit sequence name; target table - " + rootTableName);
    }
    
    @Override
    public QualifiedName determineTableName(final Identifier catalogName, final Identifier schemaName, final Map<?, ?> configValues, final ServiceRegistry serviceRegistry) {
        final String tableName = implicitTableName(configValues);
        if (tableName.contains(".")) {
            return QualifiedNameParser.INSTANCE.parse(tableName);
        }
        return new QualifiedNameParser.NameParts(catalogName, schemaName, serviceRegistry.requireService(JdbcEnvironment.class).getIdentifierHelper().toIdentifier(tableName));
    }
    
    private static String implicitTableName(final Map<?, ?> configValues) {
        final String generatorName = ConfigurationHelper.getString("GENERATOR_NAME", configValues);
        return StringHelper.isNotEmpty(generatorName) ? generatorName : "hibernate_sequences";
    }
}
