// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.naming;

import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.AttributePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.MetadataBuildingContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.StringHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import java.io.Serializable;

public class ImplicitNamingStrategyJpaCompliantImpl implements ImplicitNamingStrategy, Serializable
{
    public static final ImplicitNamingStrategy INSTANCE;
    
    @Override
    public Identifier determinePrimaryTableName(final ImplicitEntityNameSource source) {
        if (source == null) {
            throw new HibernateException("Entity naming information was not provided.");
        }
        final String tableName = this.transformEntityName(source.getEntityNaming());
        if (tableName == null) {
            throw new HibernateException("Could not determine primary table name for entity");
        }
        return this.toIdentifier(tableName, source.getBuildingContext());
    }
    
    protected String transformEntityName(final EntityNaming entityNaming) {
        if (StringHelper.isNotEmpty(entityNaming.getJpaEntityName())) {
            return entityNaming.getJpaEntityName();
        }
        return StringHelper.unqualify(entityNaming.getEntityName());
    }
    
    @Override
    public Identifier determineJoinTableName(final ImplicitJoinTableNameSource source) {
        final String name = source.getOwningPhysicalTableName() + "_" + source.getNonOwningPhysicalTableName();
        return this.toIdentifier(name, source.getBuildingContext());
    }
    
    @Override
    public Identifier determineCollectionTableName(final ImplicitCollectionTableNameSource source) {
        final String name = this.transformEntityName(source.getOwningEntityNaming()) + "_" + this.transformAttributePath(source.getOwningAttributePath());
        return this.toIdentifier(name, source.getBuildingContext());
    }
    
    @Override
    public Identifier determineIdentifierColumnName(final ImplicitIdentifierColumnNameSource source) {
        return this.toIdentifier(this.transformAttributePath(source.getIdentifierAttributePath()), source.getBuildingContext());
    }
    
    @Override
    public Identifier determineDiscriminatorColumnName(final ImplicitDiscriminatorColumnNameSource source) {
        return this.toIdentifier(source.getBuildingContext().getMappingDefaults().getImplicitDiscriminatorColumnName(), source.getBuildingContext());
    }
    
    @Override
    public Identifier determineTenantIdColumnName(final ImplicitTenantIdColumnNameSource source) {
        return this.toIdentifier(source.getBuildingContext().getMappingDefaults().getImplicitTenantIdColumnName(), source.getBuildingContext());
    }
    
    @Override
    public Identifier determineBasicColumnName(final ImplicitBasicColumnNameSource source) {
        return this.toIdentifier(this.transformAttributePath(source.getAttributePath()), source.getBuildingContext());
    }
    
    @Override
    public Identifier determineJoinColumnName(final ImplicitJoinColumnNameSource source) {
        final String referencedColumnName = source.getReferencedColumnName().getText();
        String name;
        if (source.getNature() == ImplicitJoinColumnNameSource.Nature.ELEMENT_COLLECTION || source.getAttributePath() == null) {
            name = this.transformEntityName(source.getEntityNaming()) + "_" + referencedColumnName;
        }
        else {
            name = this.transformAttributePath(source.getAttributePath()) + "_" + referencedColumnName;
        }
        return this.toIdentifier(name, source.getBuildingContext());
    }
    
    @Override
    public Identifier determinePrimaryKeyJoinColumnName(final ImplicitPrimaryKeyJoinColumnNameSource source) {
        return source.getReferencedPrimaryKeyColumnName();
    }
    
    @Override
    public Identifier determineAnyDiscriminatorColumnName(final ImplicitAnyDiscriminatorColumnNameSource source) {
        final MetadataBuildingContext buildingContext = source.getBuildingContext();
        return this.toIdentifier(this.transformAttributePath(source.getAttributePath()) + "_" + buildingContext.getMappingDefaults().getImplicitDiscriminatorColumnName(), buildingContext);
    }
    
    @Override
    public Identifier determineAnyKeyColumnName(final ImplicitAnyKeyColumnNameSource source) {
        final MetadataBuildingContext buildingContext = source.getBuildingContext();
        return this.toIdentifier(this.transformAttributePath(source.getAttributePath()) + "_" + buildingContext.getMappingDefaults().getImplicitIdColumnName(), buildingContext);
    }
    
    @Override
    public Identifier determineMapKeyColumnName(final ImplicitMapKeyColumnNameSource source) {
        return this.toIdentifier(this.transformAttributePath(source.getPluralAttributePath()) + "_KEY", source.getBuildingContext());
    }
    
    @Override
    public Identifier determineListIndexColumnName(final ImplicitIndexColumnNameSource source) {
        return this.toIdentifier(this.transformAttributePath(source.getPluralAttributePath()) + "_ORDER", source.getBuildingContext());
    }
    
    @Override
    public Identifier determineForeignKeyName(final ImplicitForeignKeyNameSource source) {
        final Identifier userProvidedIdentifier = source.getUserProvidedIdentifier();
        final MetadataBuildingContext buildingContext = source.getBuildingContext();
        return (userProvidedIdentifier != null) ? userProvidedIdentifier : this.toIdentifier(NamingHelper.withCharset(buildingContext.getBuildingOptions().getSchemaCharset()).generateHashedFkName("FK", source.getTableName(), source.getReferencedTableName(), source.getColumnNames()), buildingContext);
    }
    
    @Override
    public Identifier determineUniqueKeyName(final ImplicitUniqueKeyNameSource source) {
        final Identifier userProvidedIdentifier = source.getUserProvidedIdentifier();
        final MetadataBuildingContext buildingContext = source.getBuildingContext();
        return (userProvidedIdentifier != null) ? userProvidedIdentifier : this.toIdentifier(NamingHelper.withCharset(buildingContext.getBuildingOptions().getSchemaCharset()).generateHashedConstraintName("UK", source.getTableName(), source.getColumnNames()), buildingContext);
    }
    
    @Override
    public Identifier determineIndexName(final ImplicitIndexNameSource source) {
        final Identifier userProvidedIdentifier = source.getUserProvidedIdentifier();
        final MetadataBuildingContext buildingContext = source.getBuildingContext();
        return (userProvidedIdentifier != null) ? userProvidedIdentifier : this.toIdentifier(NamingHelper.withCharset(buildingContext.getBuildingOptions().getSchemaCharset()).generateHashedConstraintName("IDX", source.getTableName(), source.getColumnNames()), buildingContext);
    }
    
    protected String transformAttributePath(final AttributePath attributePath) {
        return attributePath.getProperty();
    }
    
    protected Identifier toIdentifier(final String stringForm, final MetadataBuildingContext buildingContext) {
        return buildingContext.getMetadataCollector().getDatabase().getJdbcEnvironment().getIdentifierHelper().toIdentifier(stringForm);
    }
    
    static {
        INSTANCE = new ImplicitNamingStrategyJpaCompliantImpl();
    }
}
