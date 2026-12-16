// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity;

import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.SelectableConsumer;
import java.util.function.Consumer;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.spi.MappingMetamodelImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstJoinType;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableReferenceJoin;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.NamedTableReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.UnknownTableReferenceException;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableGroup;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.TableDetails;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.DynamicFilterAliasGenerator;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.FilterAliasGenerator;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityMappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.DiscriminatorType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.internal.CaseStatementDiscriminatorMappingImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityDiscriminatorMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.Type;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.internal.MappingModelCreationHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.internal.BasicEntityIdentifierMappingImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.CompositeType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityIdentifierMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityVersionMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.internal.MappingModelCreationProcess;
import java.util.function.Supplier;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ast.builder.TableInsertBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ast.builder.MutationGroupBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.JdbcMappingContainer;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.MappedSuperclass;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.SqlStringGenerationContext;
import java.util.Iterator;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Value;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.BasicTypeRegistry;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.spi.TypeConfiguration;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.function.SqmFunctionRegistry;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.Dialect;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.Metadata;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Subclass;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.collections.CollectionHelper;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Property;
import ru.elementcraft.commons.__libraries__.org.hibernate.AssertionFailure;
import ru.elementcraft.commons.__libraries__.org.hibernate.jdbc.Expectations;
import ru.elementcraft.commons.__libraries__.org.hibernate.jdbc.Expectation;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.collections.ArrayHelper;
import java.util.Collection;
import java.util.HashSet;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Join;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.KeyValue;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Table;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.BasicTypeReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.StandardBasicTypes;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Column;
import ru.elementcraft.commons.__libraries__.org.hibernate.MappingException;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Formula;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Selectable;
import java.util.HashMap;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.spi.RuntimeModelCreationContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.spi.PersisterCreationContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.cache.spi.access.NaturalIdDataAccess;
import ru.elementcraft.commons.__libraries__.org.hibernate.cache.spi.access.EntityDataAccess;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.PersistentClass;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.BasicType;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.Logger;
import ru.elementcraft.commons.__libraries__.org.hibernate.Internal;

@Internal
public class JoinedSubclassEntityPersister extends AbstractEntityPersister
{
    private static final Logger log;
    private static final String IMPLICIT_DISCRIMINATOR_ALIAS = "clazz_";
    private final int tableSpan;
    private final boolean hasDuplicateTables;
    private final String[] tableNames;
    private final String[] naturalOrderTableNames;
    private final String[][] tableKeyColumns;
    private final String[][] tableKeyColumnReaders;
    private final String[][] tableKeyColumnReaderTemplates;
    private final String[][] naturalOrderTableKeyColumns;
    private final boolean[] naturalOrderCascadeDeleteEnabled;
    private final String[] spaces;
    private final String[] subclassTableNameClosure;
    private final String[][] subclassTableKeyColumnClosure;
    private final boolean[] isClassOrSuperclassTable;
    private final int[] naturalOrderPropertyTableNumbers;
    private final int[] subclassPropertyTableNumberClosure;
    private final int[] subclassColumnNaturalOrderTableNumberClosure;
    private final String[] subclassColumnClosure;
    private final boolean[] isInverseSubclassTable;
    private final boolean[] isNullableSubclassTable;
    private final Map<Object, String> subclassesByDiscriminatorValue;
    private final String[] discriminatorValues;
    private final boolean[] discriminatorAbstract;
    private final String[] notNullColumnNames;
    private final int[] notNullColumnTableNumbers;
    private final String[] constraintOrderedTableNames;
    private final String[][] constraintOrderedKeyColumnNames;
    private final Object discriminatorValue;
    private final String discriminatorSQLString;
    private final BasicType<?> discriminatorType;
    private final String explicitDiscriminatorColumnName;
    private final String discriminatorAlias;
    private final boolean forceDiscriminator;
    private final int coreTableSpan;
    private final int subclassCoreTableSpan;
    private final boolean[] isNullableTable;
    private final boolean[] isInverseTable;
    private final Map<String, Object> discriminatorValuesByTableName;
    private final Map<String, String> discriminatorColumnNameByTableName;
    private final Map<String, String> subclassNameByTableName;
    private final String[][] subclassNamesBySubclassTable;
    
    @Deprecated(since = "6.0")
    public JoinedSubclassEntityPersister(final PersistentClass persistentClass, final EntityDataAccess cacheAccessStrategy, final NaturalIdDataAccess naturalIdRegionAccessStrategy, final PersisterCreationContext creationContext) throws HibernateException {
        this(persistentClass, cacheAccessStrategy, naturalIdRegionAccessStrategy, (RuntimeModelCreationContext)creationContext);
    }
    
    public JoinedSubclassEntityPersister(final PersistentClass persistentClass, final EntityDataAccess cacheAccessStrategy, final NaturalIdDataAccess naturalIdRegionAccessStrategy, final RuntimeModelCreationContext creationContext) throws HibernateException {
        super(persistentClass, cacheAccessStrategy, naturalIdRegionAccessStrategy, creationContext);
        this.subclassesByDiscriminatorValue = new HashMap<Object, String>();
        final Dialect dialect = creationContext.getDialect();
        final SqmFunctionRegistry functionRegistry = creationContext.getFunctionRegistry();
        final TypeConfiguration typeConfiguration = creationContext.getTypeConfiguration();
        final BasicTypeRegistry basicTypeRegistry = typeConfiguration.getBasicTypeRegistry();
        if (persistentClass.isPolymorphic()) {
            this.forceDiscriminator = persistentClass.isForceDiscriminator();
            final Value discriminatorMapping = persistentClass.getDiscriminator();
            if (discriminatorMapping != null) {
                JoinedSubclassEntityPersister.log.debug("Encountered explicit discriminator mapping for joined inheritance");
                final Selectable selectable = discriminatorMapping.getSelectables().get(0);
                if (selectable instanceof Formula) {
                    throw new MappingException("Discriminator formulas on joined inheritance hierarchies not supported at this time");
                }
                final Column column = (Column)selectable;
                this.explicitDiscriminatorColumnName = column.getQuotedName(dialect);
                this.discriminatorAlias = column.getAlias(dialect, persistentClass.getRootTable());
                this.discriminatorType = DiscriminatorHelper.getDiscriminatorType(persistentClass);
                this.discriminatorValue = DiscriminatorHelper.getDiscriminatorValue(persistentClass);
                this.discriminatorSQLString = DiscriminatorHelper.getDiscriminatorSQLValue(persistentClass, dialect);
            }
            else {
                this.explicitDiscriminatorColumnName = null;
                this.discriminatorAlias = "clazz_";
                this.discriminatorType = basicTypeRegistry.resolve((BasicTypeReference<?>)StandardBasicTypes.INTEGER);
                try {
                    this.discriminatorValue = persistentClass.getSubclassId();
                    this.discriminatorSQLString = this.discriminatorValue.toString();
                }
                catch (final Exception e) {
                    throw new MappingException("Could not format discriminator value to SQL string", e);
                }
            }
        }
        else {
            this.explicitDiscriminatorColumnName = null;
            this.discriminatorAlias = "clazz_";
            this.discriminatorType = basicTypeRegistry.resolve((BasicTypeReference<?>)StandardBasicTypes.INTEGER);
            this.discriminatorValue = null;
            this.discriminatorSQLString = null;
            this.forceDiscriminator = false;
        }
        if (this.optimisticLockStyle().isAllOrDirty()) {
            throw new MappingException("optimistic-lock=all|dirty not supported for joined-subclass mappings [" + this.getEntityName());
        }
        final int idColumnSpan = this.getIdentifierColumnSpan();
        final ArrayList<String> tableNames = new ArrayList<String>();
        final ArrayList<String[]> keyColumns = new ArrayList<String[]>();
        final ArrayList<String[]> keyColumnReaders = new ArrayList<String[]>();
        final ArrayList<String[]> keyColumnReaderTemplates = new ArrayList<String[]>();
        final ArrayList<Boolean> cascadeDeletes = new ArrayList<Boolean>();
        final List<Table> tableClosure = persistentClass.getTableClosure();
        final List<KeyValue> keyClosure = persistentClass.getKeyClosure();
        for (int i = 0; i < tableClosure.size() && i < keyClosure.size(); ++i) {
            tableNames.add(this.determineTableName(tableClosure.get(i)));
            final KeyValue key = keyClosure.get(i);
            final String[] keyCols = new String[idColumnSpan];
            final String[] keyColReaders = new String[idColumnSpan];
            final String[] keyColReaderTemplates = new String[idColumnSpan];
            final List<Column> columns = key.getColumns();
            for (int k = 0; k < idColumnSpan; ++k) {
                final Column column2 = columns.get(k);
                keyCols[k] = column2.getQuotedName(dialect);
                keyColReaders[k] = column2.getReadExpr(dialect);
                keyColReaderTemplates[k] = column2.getTemplate(dialect, typeConfiguration, functionRegistry);
            }
            keyColumns.add(keyCols);
            keyColumnReaders.add(keyColReaders);
            keyColumnReaderTemplates.add(keyColReaderTemplates);
            cascadeDeletes.add(key.isCascadeDeleteEnabled() && dialect.supportsCascadeDelete());
        }
        this.coreTableSpan = tableNames.size();
        this.subclassCoreTableSpan = persistentClass.getSubclassTableClosure().size();
        this.tableSpan = persistentClass.getJoinClosureSpan() + this.coreTableSpan;
        this.isNullableTable = new boolean[this.tableSpan];
        this.isInverseTable = new boolean[this.tableSpan];
        final List<Join> joinClosure = persistentClass.getJoinClosure();
        for (int j = 0; j < joinClosure.size(); ++j) {
            final Join join = joinClosure.get(j);
            this.isNullableTable[j] = join.isOptional();
            this.isInverseTable[j] = join.isInverse();
            tableNames.add(this.determineTableName(join.getTable()));
            final KeyValue key2 = join.getKey();
            final int joinIdColumnSpan = key2.getColumnSpan();
            final String[] keyCols2 = new String[joinIdColumnSpan];
            final String[] keyColReaders2 = new String[joinIdColumnSpan];
            final String[] keyColReaderTemplates2 = new String[joinIdColumnSpan];
            final List<Column> columns2 = key2.getColumns();
            for (int l = 0; l < joinIdColumnSpan; ++l) {
                final Column column3 = columns2.get(l);
                keyCols2[l] = column3.getQuotedName(dialect);
                keyColReaders2[l] = column3.getReadExpr(dialect);
                keyColReaderTemplates2[l] = column3.getTemplate(dialect, typeConfiguration, functionRegistry);
            }
            keyColumns.add(keyCols2);
            keyColumnReaders.add(keyColReaders2);
            keyColumnReaderTemplates.add(keyColReaderTemplates2);
            cascadeDeletes.add(key2.isCascadeDeleteEnabled() && dialect.supportsCascadeDelete());
        }
        this.hasDuplicateTables = (new HashSet(tableNames).size() == tableNames.size());
        this.naturalOrderTableNames = ArrayHelper.toStringArray(tableNames);
        this.naturalOrderTableKeyColumns = ArrayHelper.to2DStringArray(keyColumns);
        final String[][] naturalOrderTableKeyColumnReaders = ArrayHelper.to2DStringArray(keyColumnReaders);
        final String[][] naturalOrderTableKeyColumnReaderTemplates = ArrayHelper.to2DStringArray(keyColumnReaderTemplates);
        this.naturalOrderCascadeDeleteEnabled = ArrayHelper.toBooleanArray(cascadeDeletes);
        final ArrayList<String> subclassTableNames = new ArrayList<String>();
        final ArrayList<Boolean> isConcretes = new ArrayList<Boolean>();
        final ArrayList<Boolean> isInverses = new ArrayList<Boolean>();
        final ArrayList<Boolean> isNullables = new ArrayList<Boolean>();
        final ArrayList<String[]> allKeyColumns = new ArrayList<String[]>();
        for (final Table table : persistentClass.getSubclassTableClosure()) {
            isConcretes.add(persistentClass.isClassOrSuperclassTable(table));
            isInverses.add(false);
            isNullables.add(false);
            final String tableName = this.determineTableName(table);
            subclassTableNames.add(tableName);
            final String[] key3 = new String[idColumnSpan];
            final List<Column> columns3 = table.getPrimaryKey().getColumnsInOriginalOrder();
            for (int m = 0; m < idColumnSpan; ++m) {
                key3[m] = columns3.get(m).getQuotedName(dialect);
            }
            allKeyColumns.add(key3);
        }
        for (final Join join2 : persistentClass.getSubclassJoinClosure()) {
            final Table joinTable = join2.getTable();
            isConcretes.add(persistentClass.isClassOrSuperclassTable(joinTable));
            isInverses.add(join2.isInverse());
            isNullables.add(join2.isOptional());
            final String joinTableName = this.determineTableName(joinTable);
            subclassTableNames.add(joinTableName);
            final String[] key4 = new String[idColumnSpan];
            final List<Column> columns4 = joinTable.getPrimaryKey().getColumnsInOriginalOrder();
            for (int k2 = 0; k2 < idColumnSpan; ++k2) {
                key4[k2] = columns4.get(k2).getQuotedName(dialect);
            }
            allKeyColumns.add(key4);
        }
        final String[] naturalOrderSubclassTableNameClosure = ArrayHelper.toStringArray(subclassTableNames);
        final String[][] naturalOrderSubclassTableKeyColumnClosure = ArrayHelper.to2DStringArray(allKeyColumns);
        this.isClassOrSuperclassTable = ArrayHelper.toBooleanArray(isConcretes);
        this.isInverseSubclassTable = ArrayHelper.toBooleanArray(isInverses);
        this.isNullableSubclassTable = ArrayHelper.toBooleanArray(isNullables);
        this.constraintOrderedTableNames = new String[naturalOrderSubclassTableNameClosure.length];
        this.constraintOrderedKeyColumnNames = new String[naturalOrderSubclassTableNameClosure.length][];
        for (int currentPosition = 0, i2 = naturalOrderSubclassTableNameClosure.length - 1; i2 >= 0; --i2, ++currentPosition) {
            this.constraintOrderedTableNames[currentPosition] = naturalOrderSubclassTableNameClosure[i2];
            this.constraintOrderedKeyColumnNames[currentPosition] = naturalOrderSubclassTableKeyColumnClosure[i2];
        }
        this.tableNames = reverse(this.naturalOrderTableNames, this.coreTableSpan);
        this.tableKeyColumns = reverse(this.naturalOrderTableKeyColumns, this.coreTableSpan);
        this.tableKeyColumnReaders = reverse(naturalOrderTableKeyColumnReaders, this.coreTableSpan);
        this.tableKeyColumnReaderTemplates = reverse(naturalOrderTableKeyColumnReaderTemplates, this.coreTableSpan);
        this.subclassTableNameClosure = reverse(naturalOrderSubclassTableNameClosure, this.coreTableSpan);
        this.subclassTableKeyColumnClosure = reverse(naturalOrderSubclassTableKeyColumnClosure, this.coreTableSpan);
        this.spaces = ArrayHelper.join(this.tableNames, ArrayHelper.toStringArray(persistentClass.getSynchronizedTables()));
        this.customSQLInsert = new String[this.tableSpan];
        this.customSQLUpdate = new String[this.tableSpan];
        this.customSQLDelete = new String[this.tableSpan];
        this.insertCallable = new boolean[this.tableSpan];
        this.updateCallable = new boolean[this.tableSpan];
        this.deleteCallable = new boolean[this.tableSpan];
        this.insertExpectations = new Expectation[this.tableSpan];
        this.updateExpectations = new Expectation[this.tableSpan];
        this.deleteExpectations = new Expectation[this.tableSpan];
        PersistentClass currentClass = persistentClass;
        int jk = this.coreTableSpan - 1;
        while (currentClass != null) {
            this.isNullableTable[jk] = false;
            this.isInverseTable[jk] = false;
            this.customSQLInsert[jk] = currentClass.getCustomSQLInsert();
            this.insertCallable[jk] = currentClass.isCustomInsertCallable();
            this.insertExpectations[jk] = Expectations.createExpectation(currentClass.getInsertExpectation(), this.insertCallable[jk]);
            this.customSQLUpdate[jk] = currentClass.getCustomSQLUpdate();
            this.updateCallable[jk] = currentClass.isCustomUpdateCallable();
            this.updateExpectations[jk] = Expectations.createExpectation(currentClass.getUpdateExpectation(), this.updateCallable[jk]);
            this.customSQLDelete[jk] = currentClass.getCustomSQLDelete();
            this.deleteCallable[jk] = currentClass.isCustomDeleteCallable();
            this.deleteExpectations[jk] = Expectations.createExpectation(currentClass.getDeleteExpectation(), this.deleteCallable[jk]);
            --jk;
            currentClass = currentClass.getSuperclass();
        }
        if (jk != -1) {
            throw new AssertionFailure("Tablespan does not match height of joined-subclass hierarchy.");
        }
        int j2 = this.coreTableSpan;
        for (final Join join3 : persistentClass.getJoinClosure()) {
            this.isInverseTable[j2] = join3.isInverse();
            this.isNullableTable[j2] = join3.isOptional();
            this.customSQLInsert[j2] = join3.getCustomSQLInsert();
            this.insertCallable[j2] = join3.isCustomInsertCallable();
            this.insertExpectations[j2] = Expectations.createExpectation(join3.getInsertExpectation(), this.insertCallable[j2]);
            this.customSQLUpdate[j2] = join3.getCustomSQLUpdate();
            this.updateCallable[j2] = join3.isCustomUpdateCallable();
            this.updateExpectations[j2] = Expectations.createExpectation(join3.getUpdateExpectation(), this.updateCallable[j2]);
            this.customSQLDelete[j2] = join3.getCustomSQLDelete();
            this.deleteCallable[j2] = join3.isCustomDeleteCallable();
            this.deleteExpectations[j2] = Expectations.createExpectation(join3.getDeleteExpectation(), this.deleteCallable[j2]);
            ++j2;
        }
        final int hydrateSpan = this.getPropertySpan();
        this.naturalOrderPropertyTableNumbers = new int[hydrateSpan];
        final List<Property> propertyClosure = persistentClass.getPropertyClosure();
        for (int i3 = 0; i3 < propertyClosure.size(); ++i3) {
            final String tableName2 = propertyClosure.get(i3).getValue().getTable().getQualifiedName(creationContext.getSqlStringGenerationContext());
            this.naturalOrderPropertyTableNumbers[i3] = AbstractEntityPersister.getTableId(tableName2, this.naturalOrderTableNames);
        }
        final ArrayList<Integer> columnTableNumbers = new ArrayList<Integer>();
        final ArrayList<Integer> propTableNumbers = new ArrayList<Integer>();
        final ArrayList<String> columns5 = new ArrayList<String>();
        for (final Property property : persistentClass.getSubclassPropertyClosure()) {
            final String tableName3 = property.getValue().getTable().getQualifiedName(creationContext.getSqlStringGenerationContext());
            final Integer tableNumber = AbstractEntityPersister.getTableId(tableName3, this.subclassTableNameClosure);
            final Integer naturalTableNumber = AbstractEntityPersister.getTableId(tableName3, naturalOrderSubclassTableNameClosure);
            propTableNumbers.add(tableNumber);
            for (final Selectable selectable2 : property.getSelectables()) {
                if (!selectable2.isFormula()) {
                    columnTableNumbers.add(naturalTableNumber);
                    final Column column4 = (Column)selectable2;
                    columns5.add(column4.getQuotedName(dialect));
                }
            }
        }
        this.subclassColumnNaturalOrderTableNumberClosure = ArrayHelper.toIntArray(columnTableNumbers);
        this.subclassPropertyTableNumberClosure = ArrayHelper.toIntArray(propTableNumbers);
        this.subclassColumnClosure = ArrayHelper.toStringArray(columns5);
        final int subclassSpan = persistentClass.getSubclassSpan() + 1;
        final int subclassSpanMinusOne = subclassSpan - 1;
        if (!persistentClass.isPolymorphic()) {
            this.subclassNameByTableName = Collections.emptyMap();
            this.discriminatorValuesByTableName = Collections.emptyMap();
            this.discriminatorColumnNameByTableName = Collections.emptyMap();
            this.discriminatorValues = null;
            this.discriminatorAbstract = null;
            this.notNullColumnTableNumbers = null;
            this.notNullColumnNames = null;
        }
        else {
            this.subclassesByDiscriminatorValue.put(this.discriminatorValue, this.getEntityName());
            this.discriminatorValuesByTableName = (Map<String, Object>)CollectionHelper.linkedMapOfSize(subclassSpan + 1);
            this.discriminatorColumnNameByTableName = (Map<String, String>)CollectionHelper.linkedMapOfSize(subclassSpan + 1);
            this.subclassNameByTableName = (Map<String, String>)CollectionHelper.mapOfSize(subclassSpan + 1);
            final Table table2 = persistentClass.getTable();
            this.discriminatorValues = new String[subclassSpan];
            this.discriminatorAbstract = new boolean[subclassSpan];
            this.initDiscriminatorProperties(dialect, subclassSpanMinusOne, table2, this.discriminatorValue, AbstractEntityPersister.isAbstract(persistentClass));
            this.notNullColumnTableNumbers = new int[subclassSpan];
            final int id = AbstractEntityPersister.getTableId(table2.getQualifiedName(creationContext.getSqlStringGenerationContext()), this.subclassTableNameClosure);
            this.notNullColumnTableNumbers[subclassSpanMinusOne] = id;
            (this.notNullColumnNames = new String[subclassSpan])[subclassSpanMinusOne] = this.subclassTableKeyColumnClosure[id][0];
            final List<Subclass> subclasses = persistentClass.getSubclasses();
            for (int k3 = 0; k3 < subclasses.size(); ++k3) {
                final Subclass subclass = subclasses.get(k3);
                final Table subclassTable = subclass.getTable();
                this.subclassNameByTableName.put(subclassTable.getName(), subclass.getEntityName());
                if (persistentClass.isPolymorphic()) {
                    final Object discriminatorValue = (this.explicitDiscriminatorColumnName != null) ? DiscriminatorHelper.getDiscriminatorValue(subclass) : Integer.valueOf(subclass.getSubclassId());
                    this.initDiscriminatorProperties(dialect, k3, subclassTable, discriminatorValue, AbstractEntityPersister.isAbstract(subclass));
                    this.subclassesByDiscriminatorValue.put(discriminatorValue, subclass.getEntityName());
                    final int tableId = AbstractEntityPersister.getTableId(subclassTable.getQualifiedName(creationContext.getSqlStringGenerationContext()), this.subclassTableNameClosure);
                    this.notNullColumnTableNumbers[k3] = tableId;
                    this.notNullColumnNames[k3] = this.subclassTableKeyColumnClosure[tableId][0];
                }
            }
        }
        this.subclassNamesBySubclassTable = this.buildSubclassNamesBySubclassTableMapping(persistentClass, creationContext.getSqlStringGenerationContext());
        this.initSubclassPropertyAliasesMap(persistentClass);
        this.postConstruct(creationContext.getMetadata());
    }
    
    private void initDiscriminatorProperties(final Dialect dialect, final int k, final Table table, final Object discriminatorValue, final boolean isAbstract) {
        final String tableName = this.determineTableName(table);
        final String columnName = table.getPrimaryKey().getColumn(0).getQuotedName(dialect);
        this.discriminatorValuesByTableName.put(tableName, discriminatorValue);
        this.discriminatorColumnNameByTableName.put(tableName, columnName);
        this.discriminatorValues[k] = discriminatorValue.toString();
        this.discriminatorAbstract[k] = isAbstract;
    }
    
    @Override
    public Map<Object, String> getSubclassByDiscriminatorValue() {
        return this.subclassesByDiscriminatorValue;
    }
    
    private String[][] buildSubclassNamesBySubclassTableMapping(final PersistentClass persistentClass, final SqlStringGenerationContext context) {
        final int numberOfSubclassTables = this.subclassTableNameClosure.length - this.coreTableSpan;
        if (numberOfSubclassTables == 0) {
            return new String[0][];
        }
        final String[][] mapping = new String[numberOfSubclassTables][];
        this.processPersistentClassHierarchy(persistentClass, true, mapping, context);
        return mapping;
    }
    
    private Set<String> processPersistentClassHierarchy(final PersistentClass persistentClass, final boolean isBase, final String[][] mapping, final SqlStringGenerationContext context) {
        final Set<String> classNames = new HashSet<String>();
        for (final Subclass subclass : persistentClass.getDirectSubclasses()) {
            final Set<String> subclassSubclassNames = this.processPersistentClassHierarchy(subclass, false, mapping, context);
            classNames.addAll(subclassSubclassNames);
        }
        classNames.add(persistentClass.getEntityName());
        if (!isBase) {
            for (MappedSuperclass msc = persistentClass.getSuperMappedSuperclass(); msc != null; msc = msc.getSuperMappedSuperclass()) {
                classNames.add(msc.getMappedClass().getName());
            }
            this.associateSubclassNamesToSubclassTableIndexes(persistentClass, classNames, mapping, context);
        }
        return classNames;
    }
    
    private void associateSubclassNamesToSubclassTableIndexes(final PersistentClass persistentClass, final Set<String> classNames, final String[][] mapping, final SqlStringGenerationContext context) {
        final String tableName = persistentClass.getTable().getQualifiedName(context);
        this.associateSubclassNamesToSubclassTableIndex(tableName, classNames, mapping);
        for (final Join join : persistentClass.getJoins()) {
            final String secondaryTableName = join.getTable().getQualifiedName(context);
            this.associateSubclassNamesToSubclassTableIndex(secondaryTableName, classNames, mapping);
        }
    }
    
    private void associateSubclassNamesToSubclassTableIndex(final String tableName, final Set<String> classNames, final String[][] mapping) {
        boolean found = false;
        int i = 1;
        while (i < this.subclassTableNameClosure.length) {
            if (this.subclassTableNameClosure[i].equals(tableName)) {
                found = true;
                final int index = i - this.coreTableSpan;
                if (index < 0 || index >= mapping.length) {
                    throw new IllegalStateException(String.format("Encountered 'subclass table index' [%s] was outside expected range ( [%s] < i < [%s] )", index, 0, mapping.length));
                }
                mapping[index] = ArrayHelper.toStringArray(classNames);
                break;
            }
            else {
                ++i;
            }
        }
        if (!found) {
            throw new IllegalStateException(String.format("Was unable to locate subclass table [%s] in 'subclassTableNameClosure'", tableName));
        }
    }
    
    @Override
    public boolean needsDiscriminator() {
        return this.forceDiscriminator;
    }
    
    @Override
    public boolean isNullableTable(final int j) {
        return this.isNullableTable[j];
    }
    
    @Override
    protected void visitMutabilityOrderedTables(final MutabilityOrderedTableConsumer consumer) {
        for (int i = 0; i < this.naturalOrderTableNames.length; ++i) {
            final String tableName = this.naturalOrderTableNames[i];
            final int tableIndex = i;
            consumer.consume(tableName, tableIndex, () -> columnConsumer -> columnConsumer.accept(tableName, this.getIdentifierMapping(), this.naturalOrderTableKeyColumns[tableIndex]));
        }
    }
    
    @Override
    protected boolean isIdentifierTable(final String tableExpression) {
        return tableExpression.equals(this.getRootTableName());
    }
    
    @Override
    public boolean hasSkippableTables() {
        return this.hasAnySkippableTables(this.isNullableTable, this.isInverseTable);
    }
    
    @Override
    public boolean isInverseTable(final int j) {
        return this.isInverseTable[j];
    }
    
    @Override
    public String getSubclassPropertyTableName(final int i) {
        return this.subclassTableNameClosure[this.subclassPropertyTableNumberClosure[i]];
    }
    
    @Override
    protected boolean isInverseSubclassTable(final int j) {
        return this.isInverseSubclassTable[j];
    }
    
    @Override
    protected boolean isNullableSubclassTable(final int j) {
        return this.isNullableSubclassTable[j];
    }
    
    @Override
    public BasicType<?> getDiscriminatorType() {
        return this.discriminatorType;
    }
    
    @Override
    public Object getDiscriminatorValue() {
        return this.discriminatorValue;
    }
    
    @Override
    public String getDiscriminatorSQLValue() {
        return this.discriminatorSQLString;
    }
    
    @Override
    public String getDiscriminatorColumnName() {
        return (this.explicitDiscriminatorColumnName == null) ? super.getDiscriminatorColumnName() : this.explicitDiscriminatorColumnName;
    }
    
    @Override
    public String getDiscriminatorColumnReaders() {
        return this.getDiscriminatorColumnName();
    }
    
    @Override
    public String getDiscriminatorColumnReaderTemplate() {
        return this.getDiscriminatorColumnName();
    }
    
    @Override
    public String getDiscriminatorAlias() {
        return this.discriminatorAlias;
    }
    
    @Override
    public String getSubclassForDiscriminatorValue(final Object value) {
        if (value == null) {
            return this.subclassesByDiscriminatorValue.get(DiscriminatorHelper.NULL_DISCRIMINATOR);
        }
        final String result = this.subclassesByDiscriminatorValue.get(value);
        return (result == null) ? this.subclassesByDiscriminatorValue.get(DiscriminatorHelper.NOT_NULL_DISCRIMINATOR) : result;
    }
    
    @Override
    public void addDiscriminatorToInsertGroup(final MutationGroupBuilder insertGroupBuilder) {
        if (this.explicitDiscriminatorColumnName != null) {
            final TableInsertBuilder tableInsertBuilder = insertGroupBuilder.getTableDetailsBuilder(this.getRootTableName());
            String discriminatorValueToUse;
            if (this.discriminatorValue == DiscriminatorHelper.NULL_DISCRIMINATOR) {
                discriminatorValueToUse = "null";
            }
            else if (this.discriminatorValue == DiscriminatorHelper.NOT_NULL_DISCRIMINATOR) {
                discriminatorValueToUse = "not null";
            }
            else {
                discriminatorValueToUse = this.discriminatorSQLString;
            }
            tableInsertBuilder.addValueColumn(this.explicitDiscriminatorColumnName, discriminatorValueToUse, this.getDiscriminatorMapping().getJdbcMapping());
        }
    }
    
    @Override
    public String[] getPropertySpaces() {
        return this.spaces;
    }
    
    @Override
    public boolean hasDuplicateTables() {
        return this.hasDuplicateTables;
    }
    
    @Override
    public String getTableName(final int j) {
        return this.naturalOrderTableNames[j];
    }
    
    @Override
    public String[] getKeyColumns(final int j) {
        return this.naturalOrderTableKeyColumns[j];
    }
    
    @Override
    public boolean isTableCascadeDeleteEnabled(final int j) {
        return this.naturalOrderCascadeDeleteEnabled[j];
    }
    
    @Override
    public boolean isPropertyOfTable(final int property, final int j) {
        return this.naturalOrderPropertyTableNumbers[property] == j;
    }
    
    private static String[] reverse(final String[] objects, final int n) {
        final int size = objects.length;
        final String[] temp = new String[size];
        for (int i = 0; i < n; ++i) {
            temp[i] = objects[n - i - 1];
        }
        for (int i = n; i < size; ++i) {
            temp[i] = objects[i];
        }
        return temp;
    }
    
    private static String[][] reverse(final String[][] objects, final int n) {
        final int size = objects.length;
        final String[][] temp = new String[size][];
        for (int i = 0; i < n; ++i) {
            temp[i] = objects[n - i - 1];
        }
        for (int i = n; i < size; ++i) {
            temp[i] = objects[i];
        }
        return temp;
    }
    
    @Override
    public String fromTableFragment(final String alias) {
        return this.getTableName() + " " + alias;
    }
    
    @Override
    public String getTableName() {
        return this.tableNames[0];
    }
    
    @Override
    public String generateFilterConditionAlias(final String rootAlias) {
        return AbstractEntityPersister.generateTableAlias(rootAlias, this.tableSpan - 1);
    }
    
    @Override
    public String[] getIdentifierColumnNames() {
        return this.tableKeyColumns[0];
    }
    
    @Override
    public String[] getIdentifierColumnReaderTemplates() {
        return this.tableKeyColumnReaderTemplates[0];
    }
    
    @Override
    public String getRootTableName() {
        return this.naturalOrderTableNames[0];
    }
    
    @Override
    public String[] getIdentifierColumnReaders() {
        return this.tableKeyColumnReaders[0];
    }
    
    @Override
    protected int getSubclassPropertyTableNumber(final int i) {
        return this.subclassPropertyTableNumberClosure[i];
    }
    
    @Override
    public int getTableSpan() {
        return this.tableSpan;
    }
    
    @Override
    protected boolean hasMultipleTables() {
        return true;
    }
    
    @Override
    protected int[] getPropertyTableNumbers() {
        return this.naturalOrderPropertyTableNumbers;
    }
    
    @Override
    protected String[] getSubclassTableKeyColumns(final int j) {
        return this.subclassTableKeyColumnClosure[j];
    }
    
    @Override
    public String getSubclassTableName(final int j) {
        return this.subclassTableNameClosure[j];
    }
    
    @Override
    protected String[] getSubclassTableNames() {
        return this.subclassTableNameClosure;
    }
    
    @Override
    public int getSubclassTableSpan() {
        return this.subclassTableNameClosure.length;
    }
    
    @Override
    protected boolean shouldProcessSuperMapping() {
        return false;
    }
    
    @Override
    protected boolean isClassOrSuperclassTable(final int j) {
        return this.isClassOrSuperclassTable[j];
    }
    
    @Override
    protected boolean isSubclassTableIndicatedByTreatAsDeclarations(final int subclassTableNumber, final Set<String> treatAsDeclarations) {
        if (treatAsDeclarations == null || treatAsDeclarations.isEmpty()) {
            return false;
        }
        final String[] inclusionSubclassNameClosure = this.getSubclassNameClosureBySubclassTable(subclassTableNumber);
        for (final String subclassName : treatAsDeclarations) {
            for (final String inclusionSubclassName : inclusionSubclassNameClosure) {
                if (inclusionSubclassName.equals(subclassName)) {
                    return true;
                }
            }
        }
        return false;
    }
    
    private String[] getSubclassNameClosureBySubclassTable(final int subclassTableNumber) {
        final int index = subclassTableNumber - this.getTableSpan();
        if (index >= this.subclassNamesBySubclassTable.length) {
            throw new IllegalArgumentException("Given subclass table number is outside expected range [" + (this.subclassNamesBySubclassTable.length - 1) + "] as defined by subclassTableNameClosure/subclassClosure");
        }
        return this.subclassNamesBySubclassTable[index];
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
    public String getRootTableAlias(final String drivingAlias) {
        return AbstractEntityPersister.generateTableAlias(drivingAlias, AbstractEntityPersister.getTableId(this.getRootTableName(), this.tableNames));
    }
    
    @Override
    public Queryable.Declarer getSubclassPropertyDeclarer(final String propertyPath) {
        if ("class".equals(propertyPath)) {
            return Queryable.Declarer.SUBCLASS;
        }
        return super.getSubclassPropertyDeclarer(propertyPath);
    }
    
    @Override
    public int determineTableNumberForColumn(final String columnName) {
        for (int i = 0, max = this.naturalOrderTableKeyColumns.length; i < max; ++i) {
            final String[] keyColumns = this.naturalOrderTableKeyColumns[i];
            if (ArrayHelper.contains(keyColumns, columnName)) {
                return this.naturalOrderPropertyTableNumbers[i];
            }
        }
        for (int i = 0, max = this.subclassColumnClosure.length; i < max; ++i) {
            final boolean quoted = this.subclassColumnClosure[i].startsWith("\"") && this.subclassColumnClosure[i].endsWith("\"");
            if (quoted) {
                if (this.subclassColumnClosure[i].equals(columnName)) {
                    return this.subclassColumnNaturalOrderTableNumberClosure[i];
                }
            }
            else if (this.subclassColumnClosure[i].equalsIgnoreCase(columnName)) {
                return this.subclassColumnNaturalOrderTableNumberClosure[i];
            }
        }
        throw new HibernateException("Could not locate table which owns column [" + columnName + "] referenced in order-by mapping - " + this.getEntityName());
    }
    
    @Override
    public Object forceVersionIncrement(final Object id, final Object currentVersion, final SharedSessionContractImplementor session) {
        if (this.getSuperMappingType() != null) {
            return this.getSuperMappingType().getEntityPersister().forceVersionIncrement(id, currentVersion, session);
        }
        return super.forceVersionIncrement(id, currentVersion, session);
    }
    
    @Override
    public Object forceVersionIncrement(final Object id, final Object currentVersion, final boolean batching, final SharedSessionContractImplementor session) throws HibernateException {
        if (this.getSuperMappingType() != null) {
            return this.getSuperMappingType().getEntityPersister().forceVersionIncrement(id, currentVersion, session);
        }
        return super.forceVersionIncrement(id, currentVersion, batching, session);
    }
    
    @Override
    protected EntityVersionMapping generateVersionMapping(final Supplier<?> templateInstanceCreator, final PersistentClass bootEntityDescriptor, final MappingModelCreationProcess creationProcess) {
        if (this.getVersionType() == null) {
            return null;
        }
        if (this.getTableName().equals(this.getVersionedTableName())) {
            final int versionPropertyIndex = this.getVersionProperty();
            final String versionPropertyName = this.getPropertyNames()[versionPropertyIndex];
            return creationProcess.processSubPart(versionPropertyName, (role, process) -> AbstractEntityPersister.generateVersionMapping(this, templateInstanceCreator, bootEntityDescriptor, process));
        }
        if (this.getSuperMappingType() != null) {
            return this.getSuperMappingType().getVersionMapping();
        }
        return null;
    }
    
    @Override
    protected EntityIdentifierMapping generateIdentifierMapping(final Supplier<?> templateInstanceCreator, final PersistentClass bootEntityDescriptor, final MappingModelCreationProcess creationProcess) {
        final Type idType = this.getIdentifierType();
        if (!(idType instanceof CompositeType)) {
            String columnDefinition;
            Long length;
            Integer precision;
            Integer scale;
            if (bootEntityDescriptor.getIdentifier() == null) {
                columnDefinition = null;
                length = null;
                precision = null;
                scale = null;
            }
            else {
                final Column column = bootEntityDescriptor.getIdentifier().getColumns().get(0);
                columnDefinition = column.getSqlType();
                length = column.getLength();
                precision = column.getPrecision();
                scale = column.getScale();
            }
            final Value value = bootEntityDescriptor.getIdentifierProperty().getValue();
            return new BasicEntityIdentifierMappingImpl(this, templateInstanceCreator, bootEntityDescriptor.getIdentifierProperty().getName(), this.getTableName(), this.tableKeyColumns[0][0], columnDefinition, length, precision, scale, value.isColumnInsertable(0), value.isColumnUpdateable(0), (BasicType<?>)idType, creationProcess);
        }
        final CompositeType cidType = (CompositeType)idType;
        final boolean encapsulated = !cidType.isEmbedded();
        if (encapsulated) {
            return MappingModelCreationHelper.buildEncapsulatedCompositeIdentifierMapping(this, bootEntityDescriptor.getIdentifierProperty(), bootEntityDescriptor.getIdentifierProperty().getName(), this.getTableName(), this.tableKeyColumns[0], cidType, creationProcess);
        }
        return this.generateNonEncapsulatedCompositeIdentifierMapping(creationProcess, bootEntityDescriptor);
    }
    
    @Override
    protected boolean isPhysicalDiscriminator() {
        return this.explicitDiscriminatorColumnName != null;
    }
    
    @Override
    protected EntityDiscriminatorMapping generateDiscriminatorMapping(final PersistentClass bootEntityDescriptor) {
        final EntityMappingType superMappingType = this.getSuperMappingType();
        if (superMappingType != null) {
            return superMappingType.getDiscriminatorMapping();
        }
        if (!this.hasSubclasses()) {
            return null;
        }
        final String formula = this.getDiscriminatorFormulaTemplate();
        if (this.explicitDiscriminatorColumnName != null || formula != null) {
            return super.generateDiscriminatorMapping(bootEntityDescriptor);
        }
        return new CaseStatementDiscriminatorMappingImpl(this, this.subclassTableNameClosure, this.notNullColumnTableNumbers, this.notNullColumnNames, this.discriminatorValues, this.discriminatorAbstract, this.resolveDiscriminatorType());
    }
    
    @Override
    protected EntityIdentifierMapping generateNonEncapsulatedCompositeIdentifierMapping(final MappingModelCreationProcess creationProcess, final PersistentClass bootEntityDescriptor) {
        assert this.declaredAttributeMappings != null;
        return MappingModelCreationHelper.buildNonEncapsulatedCompositeIdentifierMapping(this, this.getTableName(), this.tableKeyColumns[0], bootEntityDescriptor, creationProcess);
    }
    
    @Override
    public FilterAliasGenerator getFilterAliasGenerator(final String rootAlias) {
        return new DynamicFilterAliasGenerator(this.subclassTableNameClosure, rootAlias);
    }
    
    @Override
    public TableDetails getMappedTableDetails() {
        return this.getTableMapping(this.getTableMappings().length - (this.tableSpan - this.coreTableSpan) - 1);
    }
    
    @Override
    public TableDetails getIdentifierTableDetails() {
        final EntityMappingType superMappingType = this.getSuperMappingType();
        return (superMappingType == null) ? this.getMappedTableDetails() : this.getRootEntityDescriptor().getIdentifierTableDetails();
    }
    
    @Override
    public void pruneForSubclasses(final TableGroup tableGroup, final Map<String, EntityNameUse> entityNameUses) {
        final Set<TableReference> retainedTableReferences = new HashSet<TableReference>(entityNameUses.size());
        final MappingMetamodelImplementor metamodel = this.getFactory().getRuntimeMetamodels().getMappingMetamodel();
        final boolean innerJoinOptimization = tableGroup.canUseInnerJoins() || tableGroup.isRealTableGroup();
        final Set<String> tablesToInnerJoin = innerJoinOptimization ? new HashSet<String>() : null;
        boolean needsTreatDiscriminator = false;
        for (final Map.Entry<String, EntityNameUse> entry : entityNameUses.entrySet()) {
            final EntityNameUse.UseKind useKind = entry.getValue().getKind();
            final JoinedSubclassEntityPersister persister = (JoinedSubclassEntityPersister)metamodel.findEntityDescriptor(entry.getKey());
            if (innerJoinOptimization && (useKind == EntityNameUse.UseKind.TREAT || useKind == EntityNameUse.UseKind.FILTER)) {
                final String[] subclassTableNames = persister.getSubclassTableNames();
                final Set<String> classOrSuperclassTables = new HashSet<String>(subclassTableNames.length);
                for (int i = 0; i < subclassTableNames.length; ++i) {
                    if (persister.isClassOrSuperclassTable[i]) {
                        classOrSuperclassTables.add(subclassTableNames[i]);
                    }
                }
                if (tablesToInnerJoin.isEmpty()) {
                    tablesToInnerJoin.addAll(classOrSuperclassTables);
                }
                else {
                    tablesToInnerJoin.retainAll(classOrSuperclassTables);
                }
                if (useKind == EntityNameUse.UseKind.FILTER && this.explicitDiscriminatorColumnName == null) {
                    for (int i = 0; i < subclassTableNames.length; ++i) {
                        if (!persister.isClassOrSuperclassTable[i]) {
                            final String subclassTableName = subclassTableNames[i];
                            final TableReference mainTableReference = tableGroup.getTableReference(null, subclassTableName, false);
                            if (mainTableReference == null) {
                                throw new UnknownTableReferenceException(subclassTableName, "Couldn't find table reference");
                            }
                            retainedTableReferences.add(mainTableReference);
                        }
                    }
                }
            }
            final String tableName = persister.getTableName();
            final TableReference mainTableReference2 = tableGroup.getTableReference(null, tableName, false);
            if (mainTableReference2 != null) {
                retainedTableReferences.add(mainTableReference2);
            }
            final String sqlWhereStringTableExpression = persister.getSqlWhereStringTableExpression();
            if (sqlWhereStringTableExpression != null) {
                final TableReference tableReference = tableGroup.getTableReference(sqlWhereStringTableExpression);
                if (tableReference != null) {
                    retainedTableReferences.add(tableReference);
                }
            }
            if (this.needsDiscriminator()) {
                needsTreatDiscriminator = (needsTreatDiscriminator || (!persister.isAbstract() && useKind == EntityNameUse.UseKind.TREAT && (this.isInherited() || !this.isTypeOrSuperType(persister))));
            }
        }
        if (innerJoinOptimization && tablesToInnerJoin.isEmpty()) {
            final String[] subclassTableNames2 = this.getSubclassTableNames();
            for (int j = 0; j < subclassTableNames2.length; ++j) {
                if (this.isClassOrSuperclassTable[j]) {
                    tablesToInnerJoin.add(subclassTableNames2[j]);
                }
            }
        }
        final List<TableReferenceJoin> tableReferenceJoins = tableGroup.getTableReferenceJoins();
        TableReferenceJoin join = null;
        if (needsTreatDiscriminator) {
            if (tableReferenceJoins.isEmpty()) {
                final String discriminatorPredicate = this.getPrunedDiscriminatorPredicate(entityNameUses, metamodel, "t");
                if (discriminatorPredicate != null) {
                    final NamedTableReference tableReference2 = (NamedTableReference)tableGroup.getPrimaryTableReference();
                    tableReference2.setPrunedTableExpression("(select * from " + this.getRootTableName() + " t where " + discriminatorPredicate);
                }
            }
            else {
                boolean applied;
                int k;
                for (applied = this.applyDiscriminatorPredicate(tableReferenceJoins.get(0), (NamedTableReference)tableGroup.getPrimaryTableReference(), entityNameUses, metamodel), k = 0; !applied && k < tableReferenceJoins.size(); applied = this.applyDiscriminatorPredicate(join, join.getJoinedTableReference(), entityNameUses, metamodel), ++k) {
                    join = tableReferenceJoins.get(k);
                }
                assert applied : "Could not apply treat discriminator predicate to root table join";
                if (k != 0) {
                    retainedTableReferences.add(tableReferenceJoins.get(k - 1).getJoinedTableReference());
                }
            }
        }
        if (tableReferenceJoins.isEmpty()) {
            return;
        }
        if (innerJoinOptimization) {
            final TableReferenceJoin[] oldJoins = tableReferenceJoins.toArray(new TableReferenceJoin[0]);
            tableReferenceJoins.clear();
            for (final TableReferenceJoin oldJoin : oldJoins) {
                final NamedTableReference joinedTableReference = oldJoin.getJoinedTableReference();
                if (retainedTableReferences.contains(joinedTableReference)) {
                    final TableReferenceJoin join2 = (oldJoin.getJoinType() != SqlAstJoinType.INNER && tablesToInnerJoin.contains(joinedTableReference.getTableExpression())) ? new TableReferenceJoin(true, joinedTableReference, oldJoin.getPredicate()) : oldJoin;
                    tableReferenceJoins.add(join2);
                }
                else {
                    for (int l = this.subclassCoreTableSpan; l < this.subclassTableNameClosure.length; ++l) {
                        if (joinedTableReference.getTableExpression().equals(this.subclassTableNameClosure[l])) {
                            tableReferenceJoins.add(oldJoin);
                            break;
                        }
                    }
                }
            }
        }
        else {
            tableReferenceJoins.removeIf(join -> !retainedTableReferences.contains(join.getJoinedTableReference()));
        }
    }
    
    @Override
    public EntityIdentifierMapping getIdentifierMappingForJoin() {
        return (this.isPhysicalDiscriminator() && !this.getSubMappingTypes().isEmpty()) ? this.getRootEntityDescriptor().getIdentifierMapping() : super.getIdentifierMappingForJoin();
    }
    
    private boolean applyDiscriminatorPredicate(final TableReferenceJoin join, final NamedTableReference tableReference, final Map<String, EntityNameUse> entityNameUses, final MappingMetamodelImplementor metamodel) {
        if (!tableReference.getTableExpression().equals(this.getRootTableName())) {
            return false;
        }
        assert join.getJoinType() == SqlAstJoinType.INNER : "Found table reference join with root table of non-INNER type: " + join.getJoinType();
        final String discriminatorPredicate = this.getPrunedDiscriminatorPredicate(entityNameUses, metamodel, "t");
        tableReference.setPrunedTableExpression("(select * from " + this.getRootTableName() + " t where " + discriminatorPredicate);
        return true;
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
    
    static {
        log = Logger.getLogger(JoinedSubclassEntityPersister.class);
    }
}
