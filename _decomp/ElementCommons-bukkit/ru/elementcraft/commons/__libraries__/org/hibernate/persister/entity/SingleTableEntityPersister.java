// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity;

import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.SelectableConsumer;
import java.util.function.Consumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.Type;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.JdbcMappingContainer;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityIdentifierMapping;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.spi.MappingMetamodelImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.NamedTableReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityMappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableGroup;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.DynamicFilterAliasGenerator;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.FilterAliasGenerator;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ast.builder.TableInsertBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ast.builder.MutationGroupBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.Remove;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.TableDetails;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Value;
import java.util.Iterator;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Table;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.spi.TypeConfiguration;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.function.SqmFunctionRegistry;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.Dialect;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.Metadata;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.collections.CollectionHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Subclass;
import java.util.HashMap;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Property;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Formula;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Selectable;
import ru.elementcraft.commons.__libraries__.org.hibernate.MappingException;
import java.util.ArrayList;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Column;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.collections.ArrayHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Join;
import ru.elementcraft.commons.__libraries__.org.hibernate.jdbc.Expectations;
import ru.elementcraft.commons.__libraries__.org.hibernate.jdbc.Expectation;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.spi.RuntimeModelCreationContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.spi.PersisterCreationContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.cache.spi.access.NaturalIdDataAccess;
import ru.elementcraft.commons.__libraries__.org.hibernate.cache.spi.access.EntityDataAccess;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.PersistentClass;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.BasicType;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.Internal;

@Internal
public class SingleTableEntityPersister extends AbstractEntityPersister
{
    private final int joinSpan;
    private final boolean hasDuplicateTables;
    private final String[] qualifiedTableNames;
    private final boolean[] isInverseTable;
    private final boolean[] isNullableTable;
    private final String[][] keyColumnNames;
    private final boolean[] cascadeDeleteEnabled;
    private final String[] spaces;
    private final String[] subclassClosure;
    private final String[] subclassTableNameClosure;
    private final boolean[] isInverseSubclassTable;
    private final boolean[] isNullableSubclassTable;
    private final String[][] subclassTableKeyColumnClosure;
    private final boolean[] isClassOrSuperclassTable;
    private final boolean[] isClassOrSuperclassJoin;
    private final int[] propertyTableNumbers;
    private final int[] subclassPropertyTableNumberClosure;
    private final Map<Object, String> subclassesByDiscriminatorValue;
    private final boolean forceDiscriminator;
    private final String discriminatorColumnName;
    private final String discriminatorColumnReaders;
    private final String discriminatorColumnReaderTemplate;
    private final String discriminatorFormulaTemplate;
    private final BasicType<?> discriminatorType;
    private final Object discriminatorValue;
    private final String discriminatorSQLValue;
    private final boolean discriminatorInsertable;
    private final String[] constraintOrderedTableNames;
    private final String[][] constraintOrderedKeyColumnNames;
    @Deprecated
    private final String discriminatorAlias;
    
    @Deprecated(since = "6.0")
    public SingleTableEntityPersister(final PersistentClass persistentClass, final EntityDataAccess cacheAccessStrategy, final NaturalIdDataAccess naturalIdRegionAccessStrategy, final PersisterCreationContext creationContext) throws HibernateException {
        this(persistentClass, cacheAccessStrategy, naturalIdRegionAccessStrategy, (RuntimeModelCreationContext)creationContext);
    }
    
    public SingleTableEntityPersister(final PersistentClass persistentClass, final EntityDataAccess cacheAccessStrategy, final NaturalIdDataAccess naturalIdRegionAccessStrategy, final RuntimeModelCreationContext creationContext) throws HibernateException {
        super(persistentClass, cacheAccessStrategy, naturalIdRegionAccessStrategy, creationContext);
        final Dialect dialect = creationContext.getDialect();
        final SqmFunctionRegistry functionRegistry = creationContext.getFunctionRegistry();
        final TypeConfiguration typeConfiguration = creationContext.getTypeConfiguration();
        this.joinSpan = persistentClass.getJoinClosureSpan() + 1;
        this.qualifiedTableNames = new String[this.joinSpan];
        final Table table = persistentClass.getRootTable();
        final String rootTableName = this.determineTableName(table);
        this.qualifiedTableNames[0] = rootTableName;
        this.isInverseTable = new boolean[this.joinSpan];
        this.isNullableTable = new boolean[this.joinSpan];
        this.keyColumnNames = new String[this.joinSpan][];
        this.isInverseTable[0] = false;
        this.isNullableTable[0] = false;
        this.keyColumnNames[0] = this.getIdentifierColumnNames();
        this.cascadeDeleteEnabled = new boolean[this.joinSpan];
        this.customSQLInsert = new String[this.joinSpan];
        this.customSQLUpdate = new String[this.joinSpan];
        this.customSQLDelete = new String[this.joinSpan];
        this.insertCallable = new boolean[this.joinSpan];
        this.updateCallable = new boolean[this.joinSpan];
        this.deleteCallable = new boolean[this.joinSpan];
        this.insertExpectations = new Expectation[this.joinSpan];
        this.updateExpectations = new Expectation[this.joinSpan];
        this.deleteExpectations = new Expectation[this.joinSpan];
        this.customSQLInsert[0] = persistentClass.getCustomSQLInsert();
        this.insertCallable[0] = persistentClass.isCustomInsertCallable();
        this.insertExpectations[0] = Expectations.createExpectation(persistentClass.getInsertExpectation(), this.insertCallable[0]);
        this.customSQLUpdate[0] = persistentClass.getCustomSQLUpdate();
        this.updateCallable[0] = persistentClass.isCustomUpdateCallable();
        this.updateExpectations[0] = Expectations.createExpectation(persistentClass.getUpdateExpectation(), this.updateCallable[0]);
        this.customSQLDelete[0] = persistentClass.getCustomSQLDelete();
        this.deleteCallable[0] = persistentClass.isCustomDeleteCallable();
        this.deleteExpectations[0] = Expectations.createExpectation(persistentClass.getDeleteExpectation(), this.deleteCallable[0]);
        final List<Join> joinClosure = persistentClass.getJoinClosure();
        boolean hasDuplicateTableName = false;
        for (int j = 1; j - 1 < joinClosure.size(); ++j) {
            final Join join = joinClosure.get(j - 1);
            this.qualifiedTableNames[j] = this.determineTableName(join.getTable());
            hasDuplicateTableName = (hasDuplicateTableName || ArrayHelper.indexOf(this.qualifiedTableNames, j, this.qualifiedTableNames[j]) != -1);
            this.isInverseTable[j] = join.isInverse();
            this.isNullableTable[j] = join.isOptional();
            this.cascadeDeleteEnabled[j] = (join.getKey().isCascadeDeleteEnabled() && dialect.supportsCascadeDelete());
            this.customSQLInsert[j] = join.getCustomSQLInsert();
            this.insertCallable[j] = join.isCustomInsertCallable();
            this.insertExpectations[j] = Expectations.createExpectation(join.getInsertExpectation(), this.insertCallable[j]);
            this.customSQLUpdate[j] = join.getCustomSQLUpdate();
            this.updateCallable[j] = join.isCustomUpdateCallable();
            this.updateExpectations[j] = Expectations.createExpectation(join.getUpdateExpectation(), this.updateCallable[j]);
            this.customSQLDelete[j] = join.getCustomSQLDelete();
            this.deleteCallable[j] = join.isCustomDeleteCallable();
            this.deleteExpectations[j] = Expectations.createExpectation(join.getDeleteExpectation(), this.deleteCallable[j]);
            this.keyColumnNames[j] = new String[join.getKey().getColumnSpan()];
            final List<Column> columns = join.getKey().getColumns();
            for (int i = 0; i < columns.size(); ++i) {
                this.keyColumnNames[j][i] = columns.get(i).getQuotedName(dialect);
            }
        }
        this.hasDuplicateTables = hasDuplicateTableName;
        this.constraintOrderedTableNames = new String[this.qualifiedTableNames.length];
        this.constraintOrderedKeyColumnNames = new String[this.qualifiedTableNames.length][];
        for (int k = this.qualifiedTableNames.length - 1, position = 0; k >= 0; --k, ++position) {
            this.constraintOrderedTableNames[position] = this.qualifiedTableNames[k];
            this.constraintOrderedKeyColumnNames[position] = this.keyColumnNames[k];
        }
        this.spaces = ArrayHelper.join(this.qualifiedTableNames, ArrayHelper.toStringArray(persistentClass.getSynchronizedTables()));
        final ArrayList<String> subclassTables = new ArrayList<String>();
        final ArrayList<String[]> joinKeyColumns = new ArrayList<String[]>();
        final ArrayList<Boolean> isConcretes = new ArrayList<Boolean>();
        final ArrayList<Boolean> isClassOrSuperclassJoins = new ArrayList<Boolean>();
        final ArrayList<Boolean> isInverses = new ArrayList<Boolean>();
        final ArrayList<Boolean> isNullables = new ArrayList<Boolean>();
        subclassTables.add(this.qualifiedTableNames[0]);
        joinKeyColumns.add(this.getIdentifierColumnNames());
        isConcretes.add(true);
        isClassOrSuperclassJoins.add(true);
        isInverses.add(false);
        isNullables.add(false);
        for (final Join join2 : persistentClass.getSubclassJoinClosure()) {
            isConcretes.add(persistentClass.isClassOrSuperclassTable(join2.getTable()));
            isClassOrSuperclassJoins.add(persistentClass.isClassOrSuperclassJoin(join2));
            isInverses.add(join2.isInverse());
            isNullables.add(join2.isOptional());
            final String joinTableName = this.determineTableName(join2.getTable());
            subclassTables.add(joinTableName);
            final String[] keyCols = new String[join2.getKey().getColumnSpan()];
            final List<Column> columns2 = join2.getKey().getColumns();
            for (int l = 0; l < columns2.size(); ++l) {
                keyCols[l] = columns2.get(l).getQuotedName(dialect);
            }
            joinKeyColumns.add(keyCols);
        }
        this.subclassTableNameClosure = ArrayHelper.toStringArray(subclassTables);
        this.subclassTableKeyColumnClosure = ArrayHelper.to2DStringArray(joinKeyColumns);
        this.isClassOrSuperclassTable = ArrayHelper.toBooleanArray(isConcretes);
        this.isClassOrSuperclassJoin = ArrayHelper.toBooleanArray(isClassOrSuperclassJoins);
        this.isInverseSubclassTable = ArrayHelper.toBooleanArray(isInverses);
        this.isNullableSubclassTable = ArrayHelper.toBooleanArray(isNullables);
        if (persistentClass.isPolymorphic()) {
            final Value discriminator = persistentClass.getDiscriminator();
            if (discriminator == null) {
                throw new MappingException("discriminator mapping required for single table polymorphic persistence");
            }
            this.forceDiscriminator = persistentClass.isForceDiscriminator();
            final Selectable selectable = discriminator.getSelectables().get(0);
            this.discriminatorType = DiscriminatorHelper.getDiscriminatorType(persistentClass);
            this.discriminatorValue = DiscriminatorHelper.getDiscriminatorValue(persistentClass);
            this.discriminatorSQLValue = DiscriminatorHelper.getDiscriminatorSQLValue(persistentClass, dialect);
            this.discriminatorInsertable = isDiscriminatorInsertable(persistentClass);
            if (discriminator.hasFormula()) {
                final Formula formula = (Formula)selectable;
                this.discriminatorFormulaTemplate = formula.getTemplate(dialect, typeConfiguration, functionRegistry);
                this.discriminatorColumnName = null;
                this.discriminatorColumnReaders = null;
                this.discriminatorColumnReaderTemplate = null;
                this.discriminatorAlias = "clazz_";
            }
            else {
                final Column column = (Column)selectable;
                this.discriminatorColumnName = column.getQuotedName(dialect);
                this.discriminatorColumnReaders = column.getReadExpr(dialect);
                this.discriminatorColumnReaderTemplate = column.getTemplate(dialect, typeConfiguration, functionRegistry);
                this.discriminatorAlias = column.getAlias(dialect, persistentClass.getRootTable());
                this.discriminatorFormulaTemplate = null;
            }
        }
        else {
            this.forceDiscriminator = false;
            this.discriminatorInsertable = false;
            this.discriminatorColumnName = null;
            this.discriminatorColumnReaders = null;
            this.discriminatorColumnReaderTemplate = null;
            this.discriminatorAlias = null;
            this.discriminatorType = null;
            this.discriminatorValue = null;
            this.discriminatorSQLValue = null;
            this.discriminatorFormulaTemplate = null;
        }
        this.propertyTableNumbers = new int[this.getPropertySpan()];
        final List<Property> propertyClosure = persistentClass.getPropertyClosure();
        for (int m = 0; m < propertyClosure.size(); ++m) {
            this.propertyTableNumbers[m] = persistentClass.getJoinNumber(propertyClosure.get(m));
        }
        final ArrayList<Integer> propertyJoinNumbers = new ArrayList<Integer>();
        final Map<Object, String> subclassesByDiscriminatorValueLocal = new HashMap<Object, String>();
        for (final Property property : persistentClass.getSubclassPropertyClosure()) {
            propertyJoinNumbers.add(persistentClass.getJoinNumber(property));
        }
        this.subclassPropertyTableNumberClosure = ArrayHelper.toIntArray(propertyJoinNumbers);
        final int subclassSpan = persistentClass.getSubclassSpan() + 1;
        (this.subclassClosure = new String[subclassSpan])[0] = this.getEntityName();
        if (persistentClass.isPolymorphic()) {
            addSubclassByDiscriminatorValue(subclassesByDiscriminatorValueLocal, this.discriminatorValue, this.getEntityName());
            final List<Subclass> subclasses = persistentClass.getSubclasses();
            for (int k2 = 0; k2 < subclasses.size(); ++k2) {
                final Subclass subclass = subclasses.get(k2);
                this.subclassClosure[k2] = subclass.getEntityName();
                final Object subclassDiscriminatorValue = DiscriminatorHelper.getDiscriminatorValue(subclass);
                addSubclassByDiscriminatorValue(subclassesByDiscriminatorValueLocal, subclassDiscriminatorValue, subclass.getEntityName());
            }
        }
        this.subclassesByDiscriminatorValue = CollectionHelper.toSmallMap(subclassesByDiscriminatorValueLocal);
        this.initSubclassPropertyAliasesMap(persistentClass);
        this.postConstruct(creationContext.getMetadata());
    }
    
    private static boolean isDiscriminatorInsertable(final PersistentClass persistentClass) {
        return !persistentClass.isDiscriminatorValueNull() && !persistentClass.isDiscriminatorValueNotNull() && persistentClass.isDiscriminatorInsertable() && !persistentClass.getDiscriminator().hasFormula();
    }
    
    private static void addSubclassByDiscriminatorValue(final Map<Object, String> subclassesByDiscriminatorValue, final Object discriminatorValue, final String entityName) {
        final String mappedEntityName = subclassesByDiscriminatorValue.put(discriminatorValue, entityName);
        if (mappedEntityName != null) {
            throw new MappingException("Entities [" + entityName + "] and [" + mappedEntityName + "] are mapped with the same discriminator value '" + discriminatorValue + "'.");
        }
    }
    
    @Override
    public boolean isInverseTable(final int j) {
        return this.isInverseTable[j];
    }
    
    @Override
    protected boolean isInverseSubclassTable(final int j) {
        return this.isInverseSubclassTable[j];
    }
    
    @Override
    public String getDiscriminatorColumnName() {
        return this.discriminatorColumnName;
    }
    
    @Override
    public String getDiscriminatorColumnReaders() {
        return this.discriminatorColumnReaders;
    }
    
    @Override
    public String getDiscriminatorColumnReaderTemplate() {
        return this.discriminatorColumnReaderTemplate;
    }
    
    @Override
    public String getDiscriminatorFormulaTemplate() {
        return this.discriminatorFormulaTemplate;
    }
    
    @Override
    public String getTableName() {
        return this.qualifiedTableNames[0];
    }
    
    @Override
    public BasicType<?> getDiscriminatorType() {
        return this.discriminatorType;
    }
    
    @Override
    public Map<Object, String> getSubclassByDiscriminatorValue() {
        return this.subclassesByDiscriminatorValue;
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
    
    @Deprecated(forRemoval = true)
    @Remove
    public String[] getSubclassClosure() {
        return this.subclassClosure;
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
    public String[] getPropertySpaces() {
        return this.spaces;
    }
    
    @Override
    protected boolean isDiscriminatorFormula() {
        return this.discriminatorColumnName == null;
    }
    
    @Override
    public boolean hasDuplicateTables() {
        return this.hasDuplicateTables;
    }
    
    @Override
    public String getTableName(final int j) {
        return this.qualifiedTableNames[j];
    }
    
    @Override
    public String[] getKeyColumns(final int j) {
        return this.keyColumnNames[j];
    }
    
    @Override
    public boolean isTableCascadeDeleteEnabled(final int j) {
        return this.cascadeDeleteEnabled[j];
    }
    
    @Override
    public boolean isPropertyOfTable(final int property, final int j) {
        return this.propertyTableNumbers[property] == j;
    }
    
    @Override
    public String fromTableFragment(final String name) {
        return this.getTableName() + " " + name;
    }
    
    @Override
    public boolean needsDiscriminator() {
        return this.forceDiscriminator || this.isInherited();
    }
    
    @Override
    public String getSubclassPropertyTableName(final int i) {
        return this.subclassTableNameClosure[this.subclassPropertyTableNumberClosure[i]];
    }
    
    @Override
    protected int getSubclassPropertyTableNumber(final int i) {
        return this.subclassPropertyTableNumberClosure[i];
    }
    
    @Override
    public int getTableSpan() {
        return this.joinSpan;
    }
    
    @Override
    public void addDiscriminatorToInsertGroup(final MutationGroupBuilder insertGroupBuilder) {
        if (this.discriminatorInsertable) {
            final TableInsertBuilder tableInsertBuilder = insertGroupBuilder.getTableDetailsBuilder(this.getRootTableName());
            tableInsertBuilder.addValueColumn(this.discriminatorColumnName, (this.discriminatorValue == DiscriminatorHelper.NULL_DISCRIMINATOR) ? "null" : this.discriminatorSQLValue, this.getDiscriminatorMapping().getJdbcMapping());
        }
    }
    
    @Override
    protected int[] getPropertyTableNumbers() {
        return this.propertyTableNumbers;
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
    protected boolean isClassOrSuperclassTable(final int j) {
        return this.isClassOrSuperclassTable[j];
    }
    
    @Override
    protected boolean isClassOrSuperclassJoin(final int j) {
        return this.isClassOrSuperclassJoin[j];
    }
    
    @Override
    public boolean isNullableTable(final int j) {
        return this.isNullableTable[j];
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
    protected boolean isNullableSubclassTable(final int j) {
        return this.isNullableSubclassTable[j];
    }
    
    @Override
    protected boolean hasMultipleTables() {
        return this.getTableSpan() > 1;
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
        return new DynamicFilterAliasGenerator(this.qualifiedTableNames, rootAlias);
    }
    
    @Override
    public void pruneForSubclasses(final TableGroup tableGroup, final Map<String, EntityNameUse> entityNameUses) {
        if (!this.needsDiscriminator() && entityNameUses.isEmpty()) {
            return;
        }
        final MappingMetamodelImplementor mappingMetamodel = this.getFactory().getRuntimeMetamodels().getMappingMetamodel();
        boolean containsTreatUse = false;
        for (final Map.Entry<String, EntityNameUse> entry : entityNameUses.entrySet()) {
            final EntityNameUse.UseKind useKind = entry.getValue().getKind();
            if (useKind != EntityNameUse.UseKind.PROJECTION) {
                if (useKind == EntityNameUse.UseKind.EXPRESSION) {
                    continue;
                }
                final EntityPersister persister = mappingMetamodel.getEntityDescriptor(entry.getKey());
                if (useKind == EntityNameUse.UseKind.TREAT && !persister.isAbstract() && (this.getSuperMappingType() == null || !this.getSuperMappingType().isTypeOrSuperType(persister))) {
                    containsTreatUse = true;
                    break;
                }
                continue;
            }
        }
        if (!containsTreatUse) {
            return;
        }
        final String discriminatorPredicate = this.getPrunedDiscriminatorPredicate(entityNameUses, mappingMetamodel, "t");
        if (discriminatorPredicate != null) {
            final NamedTableReference tableReference = (NamedTableReference)tableGroup.getPrimaryTableReference();
            tableReference.setPrunedTableExpression("(select * from " + this.getTableName() + " t where " + discriminatorPredicate);
        }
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
        for (int i = 0; i < this.qualifiedTableNames.length; ++i) {
            final String tableName = this.qualifiedTableNames[i];
            final int tableIndex = i;
            consumer.consume(tableName, tableIndex, () -> columnConsumer -> columnConsumer.accept(tableName, this.getIdentifierMapping(), this.keyColumnNames[tableIndex]));
        }
    }
    
    @Override
    public String getDiscriminatorAlias() {
        return this.discriminatorAlias;
    }
}
