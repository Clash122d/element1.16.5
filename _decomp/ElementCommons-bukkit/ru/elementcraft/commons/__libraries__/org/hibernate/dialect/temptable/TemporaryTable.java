// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.dialect.temptable;

import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.JdbcMappingContainer;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreLogging;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.SelectableMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityDiscriminatorMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.id.enhanced.Optimizer;
import ru.elementcraft.commons.__libraries__.org.hibernate.generator.Generator;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.SimpleValue;
import ru.elementcraft.commons.__libraries__.org.hibernate.id.OptimizableGenerator;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.internal.EmbeddedAttributeMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.AttributeMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.PluralAttributeMapping;
import java.util.function.BiConsumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityIdentifierMapping;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Property;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.PersistentClass;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ForeignKeyDescriptor;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Selectable;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.internal.BinderHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.Mapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Column;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.Size;
import java.util.UUID;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.BasicType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.spi.TypeConfiguration;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.EntityPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.Metadata;
import java.util.Collection;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.JdbcMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.Type;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.StandardBasicTypes;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.QualifiedTableName;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.naming.Identifier;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.collections.ArrayHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.SingleTableEntityPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.QualifiedNameParser;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.spi.RuntimeModelCreationContext;
import java.util.function.Function;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.Dialect;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityMappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreMessageLogger;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Contributable;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.Exportable;

public class TemporaryTable implements Exportable, Contributable
{
    public static final String ID_TABLE_PREFIX = "HT_";
    public static final String ENTITY_TABLE_PREFIX = "HTE_";
    public static final String DEFAULT_ALIAS = "temptable_";
    public static final String ENTITY_TABLE_IDENTITY_COLUMN = "HTE_IDENTITY";
    private static final CoreMessageLogger LOG;
    private final EntityMappingType entityDescriptor;
    private final String qualifiedTableName;
    private final TemporaryTableSessionUidColumn sessionUidColumn;
    private final List<TemporaryTableColumn> columns;
    private final List<TemporaryTableColumn> columnsForExport;
    private final Dialect dialect;
    static final /* synthetic */ boolean $assertionsDisabled;
    
    private TemporaryTable(final EntityMappingType entityDescriptor, final Function<String, String> temporaryTableNameAdjuster, final Dialect dialect, final RuntimeModelCreationContext creationContext, final Function<TemporaryTable, List<TemporaryTableColumn>> columnInitializer) {
        this.entityDescriptor = entityDescriptor;
        final EntityPersister entityPersister = entityDescriptor.getEntityPersister();
        final EntityPersister rootEntityPersister = entityDescriptor.getRootEntityDescriptor().getEntityPersister();
        final String persisterQuerySpace = entityPersister.getSynchronizedQuerySpaces()[0];
        final QualifiedNameParser.NameParts nameParts = QualifiedNameParser.INSTANCE.parse(persisterQuerySpace);
        String tableBaseName;
        if (rootEntityPersister != entityPersister && rootEntityPersister instanceof SingleTableEntityPersister) {
            tableBaseName = nameParts.getObjectName().getText() + ArrayHelper.indexOf(((SingleTableEntityPersister)rootEntityPersister).getSubclassClosure(), entityPersister.getEntityName());
        }
        else {
            tableBaseName = nameParts.getObjectName().getText();
        }
        final QualifiedNameParser.NameParts adjustedNameParts = QualifiedNameParser.INSTANCE.parse(temporaryTableNameAdjuster.apply(tableBaseName));
        final String temporaryTableName = adjustedNameParts.getObjectName().getText();
        Identifier tableNameIdentifier;
        if (temporaryTableName.length() > dialect.getMaxIdentifierLength()) {
            tableNameIdentifier = new Identifier(temporaryTableName.substring(0, dialect.getMaxIdentifierLength()), nameParts.getObjectName().isQuoted());
        }
        else {
            tableNameIdentifier = new Identifier(temporaryTableName, nameParts.getObjectName().isQuoted());
        }
        this.qualifiedTableName = creationContext.getSqlStringGenerationContext().format(new QualifiedTableName((adjustedNameParts.getCatalogName() != null) ? adjustedNameParts.getCatalogName() : nameParts.getCatalogName(), (adjustedNameParts.getSchemaName() != null) ? adjustedNameParts.getSchemaName() : nameParts.getSchemaName(), tableNameIdentifier));
        this.dialect = dialect;
        if (dialect.getSupportedTemporaryTableKind() == TemporaryTableKind.PERSISTENT) {
            final TypeConfiguration typeConfiguration = entityPersister.getFactory().getTypeConfiguration();
            final BasicType<UUID> uuidType = typeConfiguration.getBasicTypeRegistry().resolve(StandardBasicTypes.UUID_CHAR);
            final Size size = dialect.getSizeStrategy().resolveSize(uuidType.getJdbcType(), uuidType.getJavaTypeDescriptor(), null, null, null);
            this.sessionUidColumn = new TemporaryTableSessionUidColumn(this, uuidType, typeConfiguration.getDdlTypeRegistry().getTypeName(uuidType.getJdbcType().getDdlTypeCode(), size, uuidType), size);
        }
        else {
            this.sessionUidColumn = null;
        }
        final List<TemporaryTableColumn> columns = columnInitializer.apply(this);
        if (this.sessionUidColumn != null) {
            columns.add(this.sessionUidColumn);
        }
        this.columns = columns;
        if (columns.size() > 1) {
            final ArrayList<TemporaryTableColumn> columnsForExport = new ArrayList<TemporaryTableColumn>(columns);
            creationContext.getBootModel().getMetadataBuildingOptions().getColumnOrderingStrategy().orderTemporaryTableColumns(columnsForExport, creationContext.getMetadata());
            this.columnsForExport = columnsForExport;
        }
        else {
            this.columnsForExport = columns;
        }
    }
    
    public static TemporaryTable createIdTable(final EntityMappingType entityDescriptor, final Function<String, String> temporaryTableNameAdjuster, final Dialect dialect, final RuntimeModelCreationContext runtimeModelCreationContext) {
        return new TemporaryTable(entityDescriptor, temporaryTableNameAdjuster, dialect, runtimeModelCreationContext, temporaryTable -> {
            final List<TemporaryTableColumn> columns = new ArrayList<TemporaryTableColumn>();
            final PersistentClass entityBinding = runtimeModelCreationContext.getBootModel().getEntityBinding(entityDescriptor.getEntityName());
            final EntityIdentifierMapping identifierMapping = entityDescriptor.getIdentifierMapping();
            int idIdx = 0;
            entityBinding.getKey().getColumns().iterator();
            final Iterator iterator;
            while (iterator.hasNext()) {
                final Column column = iterator.next();
                idIdx++;
                final Object o;
                final int n;
                final JdbcMapping jdbcMapping = ((JdbcMappingContainer)o).getJdbcMapping(n);
                columns.add(new TemporaryTableColumn(temporaryTable, column.getText(dialect), jdbcMapping, column.getSqlType(runtimeModelCreationContext.getMetadata()), column.getColumnSize(dialect, runtimeModelCreationContext.getMetadata()), column.isNullable(), true));
            }
            visitPluralAttributes(entityDescriptor, (pluralAttribute, attributeName) -> {
                if (pluralAttribute.getSeparateCollectionTable() != null) {
                    final ForeignKeyDescriptor keyDescriptor = pluralAttribute.getKeyDescriptor();
                    if (keyDescriptor == null) {
                        throw new IllegalStateException("Not yet ready: " + pluralAttribute);
                    }
                    else {
                        final ModelPart fkTarget = keyDescriptor.getTargetPart();
                        if (!fkTarget.isEntityIdentifierMapping()) {
                            final PersistentClass declaringClass = runtimeModelCreationContext.getBootModel().getEntityBinding(pluralAttribute.findContainingEntityMapping().getEntityName());
                            final Property property = BinderHelper.findPropertyByName(declaringClass, attributeName);
                            if (!TemporaryTable.$assertionsDisabled && property == null) {
                                throw new AssertionError();
                            }
                            else {
                                final Iterator<Selectable> columnIterator = ((ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Collection)property.getValue()).getKey().getSelectables().iterator();
                                fkTarget.forEachSelectable((columnIndex, selection) -> {
                                    final Selectable selectable = columnIterator.next();
                                    if (selectable instanceof Column) {
                                        final Column column2 = (Column)selectable;
                                        columns.add(new TemporaryTableColumn(temporaryTable, column2.getText(dialect), selection.getJdbcMapping(), column2.getSqlType(runtimeModelCreationContext.getMetadata()), column2.getColumnSize(dialect, runtimeModelCreationContext.getMetadata()), column2.isNullable()));
                                    }
                                });
                            }
                        }
                    }
                }
                return;
            });
            return columns;
        });
    }
    
    private static void visitPluralAttributes(final EntityMappingType entityDescriptor, final BiConsumer<PluralAttributeMapping, String> consumer) {
        entityDescriptor.visitSubTypeAttributeMappings(attribute -> {
            if (attribute instanceof PluralAttributeMapping) {
                consumer.accept(attribute, attribute.getAttributeName());
            }
            else if (attribute instanceof EmbeddedAttributeMapping) {
                visitPluralAttributes((EmbeddedAttributeMapping)attribute, attribute.getAttributeName(), consumer);
            }
        });
    }
    
    private static void visitPluralAttributes(final EmbeddedAttributeMapping attributeMapping, final String attributeName, final BiConsumer<PluralAttributeMapping, String> consumer) {
        attributeMapping.visitSubParts(modelPart -> {
            if (modelPart instanceof PluralAttributeMapping) {
                final PluralAttributeMapping pluralAttribute = (PluralAttributeMapping)modelPart;
                consumer.accept(pluralAttribute, attributeName + "." + pluralAttribute.getAttributeName());
            }
            else if (modelPart instanceof EmbeddedAttributeMapping) {
                final EmbeddedAttributeMapping embeddedAttribute = (EmbeddedAttributeMapping)modelPart;
                visitPluralAttributes(embeddedAttribute, attributeName + "." + embeddedAttribute.getAttributeName(), (BiConsumer<PluralAttributeMapping, String>)consumer);
            }
        }, null);
    }
    
    public static TemporaryTable createEntityTable(final EntityMappingType entityDescriptor, final Function<String, String> temporaryTableNameAdjuster, final Dialect dialect, final RuntimeModelCreationContext runtimeModelCreationContext) {
        return new TemporaryTable(entityDescriptor, temporaryTableNameAdjuster, dialect, runtimeModelCreationContext, temporaryTable -> {
            final List<TemporaryTableColumn> columns = new ArrayList<TemporaryTableColumn>();
            final PersistentClass entityBinding = runtimeModelCreationContext.getBootModel().getEntityBinding(entityDescriptor.getEntityName());
            final Generator identifierGenerator = entityDescriptor.getEntityPersister().getGenerator();
            final boolean identityColumn = identifierGenerator.generatedOnExecution();
            boolean hasOptimizer;
            if (identityColumn) {
                hasOptimizer = false;
                final EntityIdentifierMapping identifierMapping = entityDescriptor.getIdentifierMapping();
                int idIdx = 0;
                entityBinding.getKey().getColumns().iterator();
                final Iterator iterator;
                while (iterator.hasNext()) {
                    final Column column = iterator.next();
                    idIdx++;
                    final Object o;
                    final int n;
                    final JdbcMapping jdbcMapping = ((JdbcMappingContainer)o).getJdbcMapping(n);
                    String sqlTypeName = "";
                    if (dialect.getIdentityColumnSupport().hasDataTypeInIdentityColumn()) {
                        sqlTypeName = column.getSqlType(runtimeModelCreationContext.getMetadata());
                    }
                    final String sqlTypeName2 = sqlTypeName + dialect.getIdentityColumnSupport().getIdentityColumnString(column.getSqlTypeCode(runtimeModelCreationContext.getMetadata()));
                    columns.add(new TemporaryTableColumn(temporaryTable, "HTE_IDENTITY", jdbcMapping, sqlTypeName2, column.getColumnSize(dialect, runtimeModelCreationContext.getMetadata()), true, true));
                }
            }
            else if (identifierGenerator instanceof OptimizableGenerator) {
                final Optimizer optimizer = ((OptimizableGenerator)identifierGenerator).getOptimizer();
                hasOptimizer = (optimizer != null && optimizer.getIncrementSize() > 1);
            }
            else {
                hasOptimizer = false;
            }
            final EntityIdentifierMapping identifierMapping2 = entityDescriptor.getIdentifierMapping();
            int idIdx2 = 0;
            entityBinding.getKey().getColumns().iterator();
            final Iterator iterator2;
            while (iterator2.hasNext()) {
                final Column column2 = iterator2.next();
                idIdx2++;
                final Object o2;
                final int n2;
                final JdbcMapping jdbcMapping2 = ((JdbcMappingContainer)o2).getJdbcMapping(n2);
                new TemporaryTableColumn(temporaryTable, column2.getText(dialect), jdbcMapping2, column2.getSqlType(runtimeModelCreationContext.getMetadata()), column2.getColumnSize(dialect, runtimeModelCreationContext.getMetadata()), column2.isNullable() || identityColumn || hasOptimizer, !identityColumn && !hasOptimizer);
                final TemporaryTableColumn temporaryTableColumn;
                final Object o3;
                ((List<TemporaryTableColumn>)o3).add(temporaryTableColumn);
            }
            final EntityDiscriminatorMapping discriminatorMapping = entityDescriptor.getDiscriminatorMapping();
            if (entityBinding.getDiscriminator() != null && !discriminatorMapping.isFormula()) {
                final Column discriminator = entityBinding.getDiscriminator().getColumns().get(0);
                columns.add(new TemporaryTableColumn(temporaryTable, discriminator.getText(dialect), discriminatorMapping.getJdbcMapping(), discriminator.getSqlType(runtimeModelCreationContext.getMetadata()), discriminator.getColumnSize(dialect, runtimeModelCreationContext.getMetadata()), discriminator.isNullable()));
            }
            entityDescriptor.visitSubTypeAttributeMappings(attribute -> {
                if (!(attribute instanceof PluralAttributeMapping)) {
                    final PersistentClass declaringClass = runtimeModelCreationContext.getBootModel().getEntityBinding(attribute.findContainingEntityMapping().getEntityName());
                    final SimpleValue value = (SimpleValue)declaringClass.getProperty(attribute.getAttributeName()).getValue();
                    final Iterator<Selectable> columnIterator = value.getConstraintColumnIterator();
                    attribute.forEachSelectable((columnIndex, selection) -> {
                        final Selectable selectable = columnIterator.next();
                        if (selectable instanceof Column) {
                            final Column column3 = (Column)selectable;
                            columns.add(new TemporaryTableColumn(temporaryTable, selectable.getText(dialect), selection.getJdbcMapping(), column3.getSqlType(runtimeModelCreationContext.getMetadata()), column3.getColumnSize(dialect, runtimeModelCreationContext.getMetadata()), true));
                        }
                    });
                }
                return;
            });
            if (hasOptimizer) {
                final TypeConfiguration typeConfiguration = runtimeModelCreationContext.getTypeConfiguration();
                final BasicType<Integer> integerBasicType = typeConfiguration.getBasicTypeForJavaType(Integer.class);
                String rowNumberType;
                if (dialect.supportsWindowFunctions()) {
                    rowNumberType = typeConfiguration.getDdlTypeRegistry().getTypeName(integerBasicType.getJdbcType().getDdlTypeCode(), dialect.getSizeStrategy().resolveSize(integerBasicType.getJdbcType(), integerBasicType.getJavaTypeDescriptor(), null, null, null), integerBasicType);
                }
                else if (dialect.getIdentityColumnSupport().supportsIdentityColumns()) {
                    rowNumberType = typeConfiguration.getDdlTypeRegistry().getTypeName(integerBasicType.getJdbcType().getDdlTypeCode(), dialect.getSizeStrategy().resolveSize(integerBasicType.getJdbcType(), integerBasicType.getJavaTypeDescriptor(), null, null, null), integerBasicType) + " " + dialect.getIdentityColumnSupport().getIdentityColumnString(integerBasicType.getJdbcType().getDdlTypeCode());
                }
                else {
                    TemporaryTable.LOG.multiTableInsertNotAvailable(entityBinding.getEntityName());
                    rowNumberType = typeConfiguration.getDdlTypeRegistry().getTypeName(integerBasicType.getJdbcType().getDdlTypeCode(), dialect.getSizeStrategy().resolveSize(integerBasicType.getJdbcType(), integerBasicType.getJavaTypeDescriptor(), null, null, null), integerBasicType);
                }
                columns.add(new TemporaryTableColumn(temporaryTable, "rn_", integerBasicType, rowNumberType, Size.nil(), false, true));
            }
            return columns;
        });
    }
    
    public EntityMappingType getEntityDescriptor() {
        return this.entityDescriptor;
    }
    
    public String getQualifiedTableName() {
        return this.qualifiedTableName;
    }
    
    public List<TemporaryTableColumn> getColumns() {
        return this.columns;
    }
    
    public List<TemporaryTableColumn> getColumnsForExport() {
        return this.columnsForExport;
    }
    
    public TemporaryTableSessionUidColumn getSessionUidColumn() {
        return this.sessionUidColumn;
    }
    
    public String getTableExpression() {
        return this.qualifiedTableName;
    }
    
    @Override
    public String getContributor() {
        return this.entityDescriptor.getContributor();
    }
    
    @Override
    public String getExportIdentifier() {
        return this.getQualifiedTableName();
    }
    
    public Dialect getDialect() {
        return this.dialect;
    }
    
    static {
        LOG = CoreLogging.messageLogger(TemporaryTable.class);
    }
}
