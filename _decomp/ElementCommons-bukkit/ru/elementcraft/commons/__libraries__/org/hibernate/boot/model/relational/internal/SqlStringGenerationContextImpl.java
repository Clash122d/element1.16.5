// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.QualifiedName;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.QualifiedSequenceName;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.QualifiedTableName;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.env.spi.NameQualifierSupport;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.Namespace;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.Database;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.env.spi.JdbcEnvironment;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.naming.Identifier;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.env.spi.QualifiedObjectNameFormatter;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.env.spi.IdentifierHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.Dialect;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.SqlStringGenerationContext;

public class SqlStringGenerationContextImpl implements SqlStringGenerationContext
{
    private final Dialect dialect;
    private final IdentifierHelper identifierHelper;
    private final QualifiedObjectNameFormatter qualifiedObjectNameFormatter;
    private final Identifier defaultCatalog;
    private final Identifier defaultSchema;
    private final boolean migration;
    
    public static SqlStringGenerationContext fromConfigurationMap(final JdbcEnvironment jdbcEnvironment, final Database database, final Map<String, Object> configurationMap) {
        final String defaultCatalog = configurationMap.get("hibernate.default_catalog");
        final String defaultSchema = configurationMap.get("hibernate.default_schema");
        return create(jdbcEnvironment, database, defaultCatalog, defaultSchema, false);
    }
    
    public static SqlStringGenerationContext fromConfigurationMapForMigration(final JdbcEnvironment jdbcEnvironment, final Database database, final Map<String, Object> configurationMap) {
        final String defaultCatalog = configurationMap.get("hibernate.default_catalog");
        final String defaultSchema = configurationMap.get("hibernate.default_schema");
        return create(jdbcEnvironment, database, defaultCatalog, defaultSchema, true);
    }
    
    public static SqlStringGenerationContext fromExplicit(final JdbcEnvironment jdbcEnvironment, final Database database, final String defaultCatalog, final String defaultSchema) {
        return create(jdbcEnvironment, database, defaultCatalog, defaultSchema, false);
    }
    
    private static SqlStringGenerationContext create(final JdbcEnvironment jdbcEnvironment, final Database database, final String defaultCatalog, final String defaultSchema, final boolean forMigration) {
        final Namespace.Name implicitNamespaceName = database.getPhysicalImplicitNamespaceName();
        final IdentifierHelper identifierHelper = jdbcEnvironment.getIdentifierHelper();
        final NameQualifierSupport nameQualifierSupport = jdbcEnvironment.getNameQualifierSupport();
        Identifier actualDefaultCatalog = null;
        if (nameQualifierSupport.supportsCatalogs()) {
            actualDefaultCatalog = identifierHelper.toIdentifier(defaultCatalog);
            if (actualDefaultCatalog == null) {
                actualDefaultCatalog = implicitNamespaceName.getCatalog();
            }
        }
        Identifier actualDefaultSchema = null;
        if (nameQualifierSupport.supportsSchemas()) {
            actualDefaultSchema = identifierHelper.toIdentifier(defaultSchema);
            if (defaultSchema == null) {
                actualDefaultSchema = implicitNamespaceName.getSchema();
            }
        }
        return new SqlStringGenerationContextImpl(jdbcEnvironment, actualDefaultCatalog, actualDefaultSchema, forMigration);
    }
    
    public static SqlStringGenerationContext forTests(final JdbcEnvironment jdbcEnvironment) {
        return forTests(jdbcEnvironment, null, null);
    }
    
    public static SqlStringGenerationContext forTests(final JdbcEnvironment jdbcEnvironment, final String defaultCatalog, final String defaultSchema) {
        final IdentifierHelper identifierHelper = jdbcEnvironment.getIdentifierHelper();
        return new SqlStringGenerationContextImpl(jdbcEnvironment, identifierHelper.toIdentifier(defaultCatalog), identifierHelper.toIdentifier(defaultSchema), false);
    }
    
    private SqlStringGenerationContextImpl(final JdbcEnvironment jdbcEnvironment, final Identifier defaultCatalog, final Identifier defaultSchema, final boolean migration) {
        this.dialect = jdbcEnvironment.getDialect();
        this.identifierHelper = jdbcEnvironment.getIdentifierHelper();
        this.qualifiedObjectNameFormatter = jdbcEnvironment.getQualifiedObjectNameFormatter();
        this.defaultCatalog = defaultCatalog;
        this.defaultSchema = defaultSchema;
        this.migration = migration;
    }
    
    @Override
    public Dialect getDialect() {
        return this.dialect;
    }
    
    @Override
    public IdentifierHelper getIdentifierHelper() {
        return this.identifierHelper;
    }
    
    @Override
    public Identifier toIdentifier(final String text) {
        return (this.identifierHelper != null) ? this.identifierHelper.toIdentifier(text) : Identifier.toIdentifier(text);
    }
    
    @Override
    public Identifier getDefaultCatalog() {
        return this.defaultCatalog;
    }
    
    @Override
    public Identifier catalogWithDefault(final Identifier explicitCatalogOrNull) {
        return (explicitCatalogOrNull != null) ? explicitCatalogOrNull : this.defaultCatalog;
    }
    
    @Override
    public Identifier getDefaultSchema() {
        return this.defaultSchema;
    }
    
    @Override
    public Identifier schemaWithDefault(final Identifier explicitSchemaOrNull) {
        return (explicitSchemaOrNull != null) ? explicitSchemaOrNull : this.defaultSchema;
    }
    
    private QualifiedTableName withDefaults(final QualifiedTableName name) {
        if ((name.getCatalogName() == null && this.defaultCatalog != null) || (name.getSchemaName() == null && this.defaultSchema != null)) {
            return new QualifiedTableName(this.catalogWithDefault(name.getCatalogName()), this.schemaWithDefault(name.getSchemaName()), name.getTableName());
        }
        return name;
    }
    
    private QualifiedSequenceName withDefaults(final QualifiedSequenceName name) {
        if ((name.getCatalogName() == null && this.defaultCatalog != null) || (name.getSchemaName() == null && this.defaultSchema != null)) {
            return new QualifiedSequenceName(this.catalogWithDefault(name.getCatalogName()), this.schemaWithDefault(name.getSchemaName()), name.getSequenceName());
        }
        return name;
    }
    
    private QualifiedName withDefaults(final QualifiedName name) {
        if ((name.getCatalogName() == null && this.defaultCatalog != null) || (name.getSchemaName() == null && this.defaultSchema != null)) {
            return new QualifiedSequenceName(this.catalogWithDefault(name.getCatalogName()), this.schemaWithDefault(name.getSchemaName()), name.getObjectName());
        }
        return name;
    }
    
    @Override
    public String format(final QualifiedTableName qualifiedName) {
        return this.qualifiedObjectNameFormatter.format(this.withDefaults(qualifiedName), this.dialect);
    }
    
    @Override
    public String format(final QualifiedSequenceName qualifiedName) {
        return this.qualifiedObjectNameFormatter.format(this.withDefaults(qualifiedName), this.dialect);
    }
    
    @Override
    public String format(final QualifiedName qualifiedName) {
        return this.qualifiedObjectNameFormatter.format(this.withDefaults(qualifiedName), this.dialect);
    }
    
    @Override
    public String formatWithoutCatalog(final QualifiedSequenceName qualifiedName) {
        QualifiedSequenceName nameToFormat;
        if (qualifiedName.getCatalogName() != null || (qualifiedName.getSchemaName() == null && this.defaultSchema != null)) {
            nameToFormat = new QualifiedSequenceName(null, this.schemaWithDefault(qualifiedName.getSchemaName()), qualifiedName.getSequenceName());
        }
        else {
            nameToFormat = qualifiedName;
        }
        return this.qualifiedObjectNameFormatter.format(nameToFormat, this.dialect);
    }
    
    @Override
    public boolean isMigration() {
        return this.migration;
    }
}
