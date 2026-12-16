// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.id.enhanced;

import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.StringHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.config.ConfigurationHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.QualifiedSequenceName;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.env.spi.JdbcEnvironment;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.QualifiedNameParser;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.QualifiedName;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.ServiceRegistry;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.naming.Identifier;

public class LegacyNamingStrategy implements ImplicitDatabaseObjectNamingStrategy
{
    public static final String STRATEGY_NAME = "legacy";
    
    @Override
    public QualifiedName determineSequenceName(final Identifier catalogName, final Identifier schemaName, final Map<?, ?> configValues, final ServiceRegistry serviceRegistry) {
        final String sequenceName = this.implicitSequenceName(configValues);
        if (sequenceName.contains(".")) {
            return QualifiedNameParser.INSTANCE.parse(sequenceName);
        }
        return new QualifiedSequenceName(catalogName, schemaName, serviceRegistry.requireService(JdbcEnvironment.class).getIdentifierHelper().toIdentifier(sequenceName));
    }
    
    private String implicitSequenceName(final Map<?, ?> configValues) {
        final String explicitSuffix = ConfigurationHelper.getString("sequence_per_entity_suffix", configValues);
        if (StringHelper.isNotEmpty(explicitSuffix)) {
            final String rootTableName = ConfigurationHelper.getString("target_table", configValues);
            final String base = ConfigurationHelper.getString("implicit_name_base", configValues, rootTableName);
            if (StringHelper.isNotEmpty(base)) {
                return Identifier.isQuoted(base) ? ("`" + Identifier.unQuote(base) + explicitSuffix) : (base + explicitSuffix);
            }
        }
        final String annotationGeneratorName = ConfigurationHelper.getString("GENERATOR_NAME", configValues);
        return StringHelper.isNotEmpty(annotationGeneratorName) ? annotationGeneratorName : "hibernate_sequence";
    }
    
    @Override
    public QualifiedName determineTableName(final Identifier catalogName, final Identifier schemaName, final Map<?, ?> configValues, final ServiceRegistry serviceRegistry) {
        final String implicitName = this.implicitTableName(configValues);
        if (implicitName.contains(".")) {
            return QualifiedNameParser.INSTANCE.parse(implicitName);
        }
        return new QualifiedNameParser.NameParts(catalogName, schemaName, serviceRegistry.requireService(JdbcEnvironment.class).getIdentifierHelper().toIdentifier(implicitName));
    }
    
    private String implicitTableName(final Map<?, ?> configValues) {
        final String annotationName = ConfigurationHelper.getString("GENERATOR_NAME", configValues);
        return StringHelper.isNotEmpty(annotationName) ? annotationName : "hibernate_sequences";
    }
}
