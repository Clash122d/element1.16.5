// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity;

import ru.elementcraft.commons.__libraries__.org.hibernate.type.Type;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.StaticFilterAliasGenerator;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.FilterAliasGenerator;
import ru.elementcraft.commons.__libraries__.org.hibernate.AssertionFailure;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.AttributeMappingsList;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.SelectableConsumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.spi.MappingMetamodelImplementor;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.Mapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.collections.JoinedList;
import java.util.LinkedHashSet;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityDiscriminatorMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.JdbcMappingContainer;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityIdentifierMapping;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityMappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.UnknownTableReferenceException;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.NamedTableReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.SelectableMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.TableDetails;
import java.io.Serializable;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.UnionTableGroup;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableGroup;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate.Predicate;
import java.util.function.Consumer;
import java.util.function.Supplier;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableGroupProducer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.UnionTableReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAstCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAliasBase;
import ru.elementcraft.commons.__libraries__.org.hibernate.MappingException;
import ru.elementcraft.commons.__libraries__.org.hibernate.id.IdentityGenerator;
import java.util.List;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.Dialect;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Column;
import java.util.Collections;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.Metadata;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.collections.ArrayHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Table;
import java.util.HashSet;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Subclass;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.BasicTypeReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.StandardBasicTypes;
import ru.elementcraft.commons.__libraries__.org.hibernate.jdbc.Expectations;
import ru.elementcraft.commons.__libraries__.org.hibernate.jdbc.Expectation;
import java.util.HashMap;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.spi.RuntimeModelCreationContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.spi.PersisterCreationContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.cache.spi.access.NaturalIdDataAccess;
import ru.elementcraft.commons.__libraries__.org.hibernate.cache.spi.access.EntityDataAccess;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.PersistentClass;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.BasicType;
import ru.elementcraft.commons.__libraries__.org.hibernate.Internal;

@Internal
public class UnionSubclassEntityPersister extends AbstractEntityPersister
{
    private final String subquery;
    private final String tableName;
    private final String[] subclassTableNames;
    private final String[] spaces;
    private final String[] subclassSpaces;
    private final String[] subclassTableExpressions;
    private final Object discriminatorValue;
    private final String discriminatorSQLValue;
    private final BasicType<?> discriminatorType;
    private final Map<Object, String> subclassByDiscriminatorValue;
    private final String[] constraintOrderedTableNames;
    private final String[][] constraintOrderedKeyColumnNames;
    
    @Deprecated(since = "6.0")
    public UnionSubclassEntityPersister(final PersistentClass persistentClass, final EntityDataAccess cacheAccessStrategy, final NaturalIdDataAccess naturalIdRegionAccessStrategy, final PersisterCreationContext creationContext) throws HibernateException {
        this(persistentClass, cacheAccessStrategy, naturalIdRegionAccessStrategy, (RuntimeModelCreationContext)creationContext);
    }
    
    public UnionSubclassEntityPersister(final PersistentClass persistentClass, final EntityDataAccess cacheAccessStrategy, final NaturalIdDataAccess naturalIdRegionAccessStrategy, final RuntimeModelCreationContext creationContext) throws HibernateException {
        super(persistentClass, cacheAccessStrategy, naturalIdRegionAccessStrategy, creationContext);
        this.subclassByDiscriminatorValue = new HashMap<Object, String>();
        this.validateGenerator();
        final Dialect dialect = creationContext.getDialect();
        this.tableName = this.determineTableName(persistentClass.getTable());
        this.subclassTableNames = new String[] { this.tableName };
        this.customSQLInsert = new String[] { persistentClass.getCustomSQLInsert() };
        this.insertCallable = new boolean[] { persistentClass.isCustomInsertCallable() };
        this.insertExpectations = new Expectation[] { Expectations.createExpectation(persistentClass.getInsertExpectation(), persistentClass.isCustomInsertCallable()) };
        this.customSQLUpdate = new String[] { persistentClass.getCustomSQLUpdate() };
        this.updateCallable = new boolean[] { persistentClass.isCustomUpdateCallable() };
        this.updateExpectations = new Expectation[] { Expectations.createExpectation(persistentClass.getUpdateExpectation(), persistentClass.isCustomUpdateCallable()) };
        this.customSQLDelete = new String[] { persistentClass.getCustomSQLDelete() };
        this.deleteCallable = new boolean[] { persistentClass.isCustomDeleteCallable() };
        this.deleteExpectations = new Expectation[] { Expectations.createExpectation(persistentClass.getDeleteExpectation(), persistentClass.isCustomDeleteCallable()) };
        this.discriminatorValue = persistentClass.getSubclassId();
        this.discriminatorSQLValue = String.valueOf(persistentClass.getSubclassId());
        this.discriminatorType = creationContext.getTypeConfiguration().getBasicTypeRegistry().resolve((BasicTypeReference<?>)StandardBasicTypes.INTEGER);
        this.subclassByDiscriminatorValue.put(persistentClass.getSubclassId(), persistentClass.getEntityName());
        if (persistentClass.isPolymorphic()) {
            for (final Subclass subclass : persistentClass.getSubclasses()) {
                this.subclassByDiscriminatorValue.put(subclass.getSubclassId(), subclass.getEntityName());
            }
        }
        final int spacesSize = 1 + persistentClass.getSynchronizedTables().size();
        (this.spaces = new String[spacesSize])[0] = this.tableName;
        final Iterator<String> iter = persistentClass.getSynchronizedTables().iterator();
        for (int i = 1; i < spacesSize; ++i) {
            this.spaces[i] = iter.next();
        }
        final HashSet<String> subclassTables = new HashSet<String>();
        for (final Table table : persistentClass.getSubclassTableClosure()) {
            subclassTables.add(this.determineTableName(table));
        }
        this.subclassSpaces = ArrayHelper.toStringArray(subclassTables);
        this.subquery = this.generateSubquery(persistentClass, creationContext.getMetadata());
        final List<String> tableExpressions = new ArrayList<String>(this.subclassSpaces.length * 2);
        Collections.addAll(tableExpressions, this.subclassSpaces);
        tableExpressions.add(this.subquery);
        for (PersistentClass parentPersistentClass = persistentClass.getSuperclass(); parentPersistentClass != null; parentPersistentClass = parentPersistentClass.getSuperclass()) {
            tableExpressions.add(this.generateSubquery(parentPersistentClass, creationContext.getMetadata()));
        }
        for (final PersistentClass subPersistentClass : persistentClass.getSubclassClosure()) {
            if (subPersistentClass.hasSubclasses()) {
                tableExpressions.add(this.generateSubquery(subPersistentClass, creationContext.getMetadata()));
            }
        }
        this.subclassTableExpressions = ArrayHelper.toStringArray(tableExpressions);
        if (this.hasMultipleTables()) {
            final int idColumnSpan = this.getIdentifierColumnSpan();
            final ArrayList<String> tableNames = new ArrayList<String>();
            final ArrayList<String[]> keyColumns = new ArrayList<String[]>();
            for (final Table table2 : persistentClass.getSubclassTableClosure()) {
                if (!table2.isAbstractUnionTable()) {
                    tableNames.add(this.determineTableName(table2));
                    final String[] key = new String[idColumnSpan];
                    final List<Column> columns = table2.getPrimaryKey().getColumnsInOriginalOrder();
                    for (int k = 0; k < idColumnSpan; ++k) {
                        key[k] = columns.get(k).getQuotedName(dialect);
                    }
                    keyColumns.add(key);
                }
            }
            this.constraintOrderedTableNames = ArrayHelper.toStringArray(tableNames);
            this.constraintOrderedKeyColumnNames = ArrayHelper.to2DStringArray(keyColumns);
        }
        else {
            this.constraintOrderedTableNames = new String[] { this.tableName };
            this.constraintOrderedKeyColumnNames = new String[][] { this.getIdentifierColumnNames() };
        }
        this.initSubclassPropertyAliasesMap(persistentClass);
        this.postConstruct(creationContext.getMetadata());
    }
    
    protected void validateGenerator() {
        if (this.getGenerator() instanceof IdentityGenerator) {
            throw new MappingException("Cannot use identity column key generation with <union-subclass> mapping for: " + this.getEntityName());
        }
    }
    
    @Override
    public boolean containsTableReference(final String tableExpression) {
        for (final String subclassTableExpression : this.subclassTableExpressions) {
            if (subclassTableExpression.equals(tableExpression)) {
                return true;
            }
        }
        return false;
    }
    
    @Override
    public UnionTableReference createPrimaryTableReference(SqlAliasBase sqlAliasBase, final SqlAstCreationState creationState) {
        sqlAliasBase = SqlAliasBase.from(sqlAliasBase, null, this, creationState.getSqlAliasBaseGenerator());
        return new UnionTableReference(this.getTableName(), this.subclassTableExpressions, sqlAliasBase.generateNewAlias());
    }
    
    @Override
    public TableGroup createRootTableGroup(final boolean canUseInnerJoins, final NavigablePath navigablePath, final String explicitSourceAlias, final SqlAliasBase sqlAliasBase, final Supplier<Consumer<Predicate>> additionalPredicateCollectorAccess, final SqlAstCreationState creationState) {
        return new UnionTableGroup(canUseInnerJoins, navigablePath, this.createPrimaryTableReference(sqlAliasBase, creationState), this, explicitSourceAlias);
    }
    
    @Override
    public boolean needsDiscriminator() {
        return false;
    }
    
    @Override
    public Serializable[] getQuerySpaces() {
        return this.subclassSpaces;
    }
    
    @Override
    public String getRootTableName() {
        return this.tableName;
    }
    
    @Override
    public String getTableName() {
        return this.hasSubclasses() ? this.subquery : this.tableName;
    }
    
    @Override
    public BasicType<?> getDiscriminatorType() {
        return this.discriminatorType;
    }
    
    @Override
    public Map<Object, String> getSubclassByDiscriminatorValue() {
        return this.subclassByDiscriminatorValue;
    }
    
    @Override
    public TableDetails getMappedTableDetails() {
        return this.getTableMapping(0);
    }
    
    @Override
    public TableDetails getIdentifierTableDetails() {
        return this.getTableMapping(0);
    }
    
    @Override
    public Object getDiscriminatorValue() {
        return this.discriminatorValue;
    }
    
    @Override
    public String getDiscriminatorSQLValue() {
        return this.discriminatorSQLValue;
    }
    
    @Override
    public String getSubclassForDiscriminatorValue(final Object value) {
        return this.subclassByDiscriminatorValue.get(value);
    }
    
    @Override
    public String[] getPropertySpaces() {
        return this.spaces;
    }
    
    @Override
    protected boolean shouldProcessSuperMapping() {
        return false;
    }
    
    @Override
    public boolean hasDuplicateTables() {
        return false;
    }
    
    @Override
    public String getTableName(final int j) {
        return this.tableName;
    }
    
    @Override
    public String[] getKeyColumns(final int j) {
        return this.getIdentifierColumnNames();
    }
    
    @Override
    public boolean isTableCascadeDeleteEnabled(final int j) {
        return false;
    }
    
    @Override
    public boolean isPropertyOfTable(final int property, final int j) {
        return true;
    }
    
    @Override
    public String fromTableFragment(final String name) {
        return this.getTableName() + " " + name;
    }
    
    @Override
    public String getSubclassPropertyTableName(final int i) {
        return this.getTableName();
    }
    
    @Override
    public String getAttributeMutationTableName(final int attributeIndex) {
        return this.getRootTableName();
    }
    
    @Override
    protected int getSubclassPropertyTableNumber(final int i) {
        return 0;
    }
    
    @Override
    public int getSubclassPropertyTableNumber(final String propertyName) {
        return 0;
    }
    
    @Override
    public String physicalTableNameForMutation(final SelectableMapping selectableMapping) {
        assert !selectableMapping.isFormula();
        return this.tableName;
    }
    
    @Override
    protected boolean isIdentifierTable(final String tableExpression) {
        return tableExpression.equals(this.getRootTableName());
    }
    
    @Override
    protected boolean hasMultipleTables() {
        return this.isAbstract() || this.hasSubclasses();
    }
    
    @Override
    public void pruneForSubclasses(final TableGroup tableGroup, final Map<String, EntityNameUse> entityNameUses) {
        final NamedTableReference tableReference = (NamedTableReference)tableGroup.getTableReference(this.getRootTableName());
        if (tableReference == null) {
            throw new UnknownTableReferenceException(this.getRootTableName(), "Couldn't find table reference");
        }
        tableReference.setPrunedTableExpression(this.generateSubquery(entityNameUses));
    }
    
    @Override
    public void visitConstraintOrderedTables(final EntityMappingType.ConstraintOrderedTableConsumer consumer) {
        for (int i = 0; i < this.constraintOrderedTableNames.length; ++i) {
            final String tableName = this.constraintOrderedTableNames[i];
            final int tablePosition = i;
            consumer.consume(tableName, () -> columnConsumer -> {
                final String[] columnNames = this.constraintOrderedKeyColumnNames[tablePosition];
                this.getIdentifierMapping();
                final JdbcMappingContainer obj;
                Objects.requireNonNull(obj);
                columnConsumer.accept(tableName, columnNames, obj::getJdbcMapping);
                return;
            });
        }
    }
    
    @Override
    protected void visitMutabilityOrderedTables(final MutabilityOrderedTableConsumer consumer) {
        consumer.consume(this.tableName, 0, () -> columnConsumer -> columnConsumer.accept(this.tableName, this.getIdentifierMapping(), this.getIdentifierColumnNames()));
    }
    
    @Override
    protected boolean isPhysicalDiscriminator() {
        return false;
    }
    
    @Override
    protected EntityDiscriminatorMapping generateDiscriminatorMapping(final PersistentClass bootEntityDescriptor) {
        return this.hasSubclasses() ? super.generateDiscriminatorMapping(bootEntityDescriptor) : null;
    }
    
    @Override
    public int getTableSpan() {
        return 1;
    }
    
    @Override
    protected boolean[] getTableHasColumns() {
        return ArrayHelper.TRUE;
    }
    
    @Override
    protected int[] getPropertyTableNumbers() {
        return new int[this.getPropertySpan()];
    }
    
    protected String generateSubquery(final PersistentClass model, final Metadata mapping) {
        final Dialect dialect = this.getFactory().getJdbcServices().getDialect();
        if (!model.hasSubclasses()) {
            return model.getTable().getQualifiedName(this.getFactory().getSqlStringGenerationContext());
        }
        final Set<Column> columns = new LinkedHashSet<Column>();
        for (final Table table : model.getSubclassTableClosure()) {
            if (!table.isAbstractUnionTable()) {
                columns.addAll(table.getColumns());
            }
        }
        final StringBuilder subquery = new StringBuilder().append("(");
        final List<PersistentClass> classes = new JoinedList<PersistentClass>((List<PersistentClass>[])new List[] { List.of(model), Collections.unmodifiableList((List<?>)model.getSubclasses()) });
        for (final PersistentClass clazz : classes) {
            final Table table2 = clazz.getTable();
            if (!table2.isAbstractUnionTable()) {
                if (subquery.length() > 1) {
                    subquery.append(" union ");
                    if (dialect.supportsUnionAll()) {
                        subquery.append("all ");
                    }
                }
                subquery.append("select ");
                for (final Column col : columns) {
                    if (!table2.containsColumn(col)) {
                        final int sqlType = col.getSqlTypeCode(mapping);
                        subquery.append(dialect.getSelectClauseNullString(sqlType, this.getFactory().getTypeConfiguration())).append(" as ");
                    }
                    subquery.append(col.getQuotedName(dialect)).append(", ");
                }
                subquery.append(clazz.getSubclassId()).append(" as clazz_ from ").append(table2.getQualifiedName(this.getFactory().getSqlStringGenerationContext()));
            }
        }
        return subquery.append(")").toString();
    }
    
    protected String generateSubquery(final Map<String, EntityNameUse> entityNameUses) {
        if (!this.hasSubclasses()) {
            return this.getTableName();
        }
        final Dialect dialect = this.getFactory().getJdbcServices().getDialect();
        final MappingMetamodelImplementor metamodel = this.getFactory().getRuntimeMetamodels().getMappingMetamodel();
        final LinkedHashMap<String, Map<String, SelectableMapping>> selectables = new LinkedHashMap<String, Map<String, SelectableMapping>>();
        final Set<String> tablesToUnion = new HashSet<String>(entityNameUses.size());
        for (final Map.Entry<String, EntityNameUse> entry : entityNameUses.entrySet()) {
            final UnionSubclassEntityPersister persister = (UnionSubclassEntityPersister)metamodel.getEntityDescriptor(entry.getKey());
            if (entry.getValue().getKind() == EntityNameUse.UseKind.FILTER && !persister.isAbstract()) {
                tablesToUnion.add(persister.getRootTableName());
            }
            persister.collectSelectableOwners(selectables);
        }
        if (tablesToUnion.isEmpty()) {
            for (final Map.Entry<String, EntityNameUse> entry : entityNameUses.entrySet()) {
                if (entry.getValue().getKind() == EntityNameUse.UseKind.TREAT) {
                    final UnionSubclassEntityPersister persister = (UnionSubclassEntityPersister)metamodel.getEntityDescriptor(entry.getKey());
                    tablesToUnion.addAll(Arrays.asList(persister.getConstraintOrderedTableNameClosure()));
                }
            }
            if (tablesToUnion.isEmpty()) {
                return this.getTableName();
            }
        }
        final StringBuilder buf = new StringBuilder(this.subquery.length()).append("(");
        final Collection<EntityMappingType> subMappingTypes = this.getSubMappingTypes();
        final ArrayList<EntityMappingType> subMappingTypesAndThis = new ArrayList<EntityMappingType>(subMappingTypes.size() + 1);
        subMappingTypesAndThis.add(this);
        subMappingTypesAndThis.addAll(subMappingTypes);
        for (final EntityMappingType mappingType : subMappingTypesAndThis) {
            final AbstractEntityPersister persister2 = (AbstractEntityPersister)mappingType;
            String subclassTableName;
            if (persister2.hasSubclasses()) {
                subclassTableName = persister2.getRootTableName();
            }
            else {
                subclassTableName = persister2.getTableName();
            }
            if (tablesToUnion.contains(subclassTableName)) {
                if (buf.length() > 1) {
                    buf.append(" union ");
                    if (dialect.supportsUnionAll()) {
                        buf.append("all ");
                    }
                }
                buf.append("select ");
                for (final Map<String, SelectableMapping> selectableMappings : selectables.values()) {
                    SelectableMapping selectableMapping = selectableMappings.get(subclassTableName);
                    if (selectableMapping == null) {
                        selectableMapping = selectableMappings.values().iterator().next();
                        final int sqlType = selectableMapping.getJdbcMapping().getJdbcType().getDdlTypeCode();
                        buf.append(dialect.getSelectClauseNullString(sqlType, this.getFactory().getTypeConfiguration())).append(" as ");
                    }
                    if (selectableMapping.isFormula()) {
                        buf.append(selectableMapping.getSelectableName());
                    }
                    else {
                        buf.append(selectableMapping.getSelectionExpression());
                    }
                    buf.append(", ");
                }
                buf.append(persister2.getDiscriminatorSQLValue()).append(" as clazz_ from ").append(subclassTableName);
            }
        }
        return buf.append(")").toString();
    }
    
    private void collectSelectableOwners(final LinkedHashMap<String, Map<String, SelectableMapping>> selectables) {
        if (!this.isAbstract()) {
            final SelectableConsumer selectableConsumer = (i, selectable) -> {
                final Map<String, SelectableMapping> selectableMapping = (Map<String, SelectableMapping>)selectables.computeIfAbsent(selectable.getSelectionExpression(), k -> new HashMap());
                String subclassTableName;
                if (this.hasSubclasses()) {
                    subclassTableName = this.getRootTableName();
                }
                else {
                    subclassTableName = this.getTableName();
                }
                selectableMapping.put(subclassTableName, selectable);
                return;
            };
            this.getIdentifierMapping().forEachSelectable(selectableConsumer);
            if (this.getVersionMapping() != null) {
                this.getVersionMapping().forEachSelectable(selectableConsumer);
            }
            final AttributeMappingsList attributeMappings = this.getAttributeMappings();
            for (int size = attributeMappings.size(), i = 0; i < size; ++i) {
                attributeMappings.get(i).forEachSelectable(selectableConsumer);
            }
        }
    }
    
    @Override
    protected String[] getSubclassTableKeyColumns(final int j) {
        if (j != 0) {
            throw new AssertionFailure("only one table");
        }
        return this.getIdentifierColumnNames();
    }
    
    @Override
    public String getSubclassTableName(final int j) {
        if (j != 0) {
            throw new AssertionFailure("only one table");
        }
        return this.tableName;
    }
    
    @Override
    protected String[] getSubclassTableNames() {
        return this.subclassTableNames;
    }
    
    @Override
    public int getSubclassTableSpan() {
        return 1;
    }
    
    @Override
    protected boolean isClassOrSuperclassTable(final int j) {
        if (j != 0) {
            throw new AssertionFailure("only one table");
        }
        return true;
    }
    
    @Override
    public String[] getConstraintOrderedTableNameClosure() {
        return this.constraintOrderedTableNames;
    }
    
    @Override
    public String[][] getContraintOrderedTableKeyColumnClosure() {
        return this.constraintOrderedKeyColumnNames;
    }
    
    @Override
    public FilterAliasGenerator getFilterAliasGenerator(final String rootAlias) {
        return new StaticFilterAliasGenerator(rootAlias);
    }
}
