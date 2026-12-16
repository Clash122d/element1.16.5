// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.persister.collection;

import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.EntityKey;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.FetchParent;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ModelPartContainer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.ColumnReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ast.ColumnWriteFragment;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ast.ColumnValueBinding;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ast.ColumnValueParameter;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.internal.TableDeleteStandard;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.collections.CollectionHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstTranslator;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ast.RestrictedTableMutation;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.mutation.internal.MutationQueryOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ast.TableMutation;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ForeignKeyDescriptor;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.JdbcParameterBinder;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.MutationTarget;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.SelectableConsumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ast.ColumnValueParameterList;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.mutation.ParameterUsage;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.jdbc.JdbcDeleteMutation;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ast.MutatingTableReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.jdbc.Expectation;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.TableMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.jdbc.Expectations;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.MutationType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EmbeddableMappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.internal.EmbeddedCollectionPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.internal.EntityCollectionPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.CollectionPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ManagedMappingType;
import java.util.HashSet;
import ru.elementcraft.commons.__libraries__.org.hibernate.TransientObjectException;
import java.sql.ResultSet;
import java.sql.PreparedStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.spi.JdbcCoordinator;
import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.org.hibernate.pretty.MessageHelper;
import java.sql.Statement;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.Alias;
import ru.elementcraft.commons.__libraries__.org.hibernate.metadata.CollectionMetadata;
import ru.elementcraft.commons.__libraries__.org.hibernate.collection.spi.PersistentCollection;
import ru.elementcraft.commons.__libraries__.org.hibernate.AssertionFailure;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.FilterAliasGenerator;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.internal.SqlFragmentPredicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.Joinable;
import ru.elementcraft.commons.__libraries__.org.hibernate.Filter;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate.Predicate;
import java.util.function.Consumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.QueryException;
import ru.elementcraft.commons.__libraries__.org.hibernate.id.IdentifierGenerator;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.SimpleSelect;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.select.SelectClause;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableGroup;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.JdbcParameterBindings;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.QueryOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.select.SelectStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.JdbcOperationQuerySelect;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Expression;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.internal.SqlSelectionImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.AliasedExpression;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlSelection;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResultCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAstCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAliasBase;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAliasBaseConstant;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAstCreationContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.FromClauseAccess;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.select.QueryPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.loader.ast.internal.LoaderSqlAstCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.internal.ImmutableFetchList;
import ru.elementcraft.commons.__libraries__.org.hibernate.LockOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SimpleFromClauseAccessImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAliasBaseManager;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.select.QuerySpec;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.CollectionClassification;
import ru.elementcraft.commons.__libraries__.org.hibernate.Remove;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.collection.mutation.RemoveCoordinator;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.collection.mutation.RowMutationOperations;
import ru.elementcraft.commons.__libraries__.org.hibernate.loader.ast.internal.CollectionLoaderSingleKey;
import ru.elementcraft.commons.__libraries__.org.hibernate.loader.ast.internal.CollectionLoaderNamedQuery;
import ru.elementcraft.commons.__libraries__.org.hibernate.loader.ast.spi.BatchLoaderFactory;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResult;
import ru.elementcraft.commons.__libraries__.org.hibernate.loader.ast.internal.CollectionLoaderSubSelectFetch;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SubselectFetch;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.PersistenceContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.jdbc.JdbcMutationOperation;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ModelMutationLogging;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.named.NamedQueryMemento;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.LoadQueryInfluencers;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.MetadataImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.internal.MappingModelCreationHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.SessionFactoryOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.CacheLayout;
import ru.elementcraft.commons.__libraries__.org.hibernate.generator.Generator;
import ru.elementcraft.commons.__libraries__.org.hibernate.id.Configurable;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.RootClass;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.BasicValue;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Property;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.PersistentClass;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Table;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Value;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.AbstractEntityPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.Metadata;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.CompositeType;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Array;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.IdentifierCollection;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.IndexedCollection;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.AnyType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.ComponentType;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.Mapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Formula;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Selectable;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Column;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.Template;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.StringHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.BasicType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.MetaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Any;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.EntityType;
import ru.elementcraft.commons.__libraries__.org.hibernate.cache.spi.entry.UnstructuredCacheEntry;
import ru.elementcraft.commons.__libraries__.org.hibernate.cache.spi.entry.StructuredCollectionCacheEntry;
import ru.elementcraft.commons.__libraries__.org.hibernate.cache.spi.entry.StructuredMapCacheEntry;
import java.util.HashMap;
import ru.elementcraft.commons.__libraries__.org.hibernate.cache.CacheException;
import ru.elementcraft.commons.__libraries__.org.hibernate.MappingException;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.spi.RuntimeModelCreationContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.spi.PersisterCreationContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Collection;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.Type;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.CollectionType;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.PluralAttributeMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.loader.ast.internal.CollectionElementLoaderByIndex;
import ru.elementcraft.commons.__libraries__.org.hibernate.loader.ast.spi.CollectionLoader;
import java.util.Comparator;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.FilterHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.cache.spi.entry.CacheEntryStructure;
import ru.elementcraft.commons.__libraries__.org.hibernate.cache.spi.access.CollectionDataAccess;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.PropertyMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.generator.BeforeExecutionGenerator;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.spi.SqlExceptionHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.Dialect;
import ru.elementcraft.commons.__libraries__.org.hibernate.FetchMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.collection.mutation.CollectionTableMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.EntityPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.collection.spi.CollectionSemantics;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.NavigableRole;
import ru.elementcraft.commons.__libraries__.org.hibernate.Internal;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.profile.internal.FetchProfileAffectee;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.internal.PluralAttributeMappingImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.collection.mutation.CollectionMutationTarget;

@Internal
public abstract class AbstractCollectionPersister implements CollectionPersister, CollectionMutationTarget, PluralAttributeMappingImpl.Aware, FetchProfileAffectee, DeprecatedCollectionStuff
{
    private final NavigableRole navigableRole;
    private final CollectionSemantics<?, ?> collectionSemantics;
    private final EntityPersister ownerPersister;
    private final SessionFactoryImplementor factory;
    protected final String qualifiedTableName;
    private final CollectionTableMapping tableMapping;
    private final String sqlSelectSizeString;
    private final String sqlDetectRowByIndexString;
    private final String sqlDetectRowByElementString;
    protected final boolean hasWhere;
    protected final String sqlWhereString;
    private final String sqlWhereStringTemplate;
    private final boolean hasOrder;
    private final boolean hasManyToManyOrder;
    private final String mappedByProperty;
    protected final boolean indexContainsFormula;
    protected final boolean elementIsPureFormula;
    protected final String[] keyColumnNames;
    protected final String[] indexColumnNames;
    protected final String[] indexFormulaTemplates;
    protected final String[] indexFormulas;
    protected final boolean[] indexColumnIsGettable;
    protected final boolean[] indexColumnIsSettable;
    protected final String[] elementColumnNames;
    protected final String[] elementColumnWriters;
    protected final String[] elementColumnReaders;
    protected final String[] elementColumnReaderTemplates;
    protected final String[] elementFormulaTemplates;
    protected final String[] elementFormulas;
    protected final boolean[] elementColumnIsGettable;
    protected final boolean[] elementColumnIsSettable;
    protected final String identifierColumnName;
    private final String queryLoaderName;
    private final boolean isPrimitiveArray;
    private final boolean isLazy;
    private final boolean isExtraLazy;
    protected final boolean isInverse;
    private final boolean keyIsUpdateable;
    private final boolean isMutable;
    private final boolean isVersioned;
    protected final int batchSize;
    private final FetchMode fetchMode;
    private final boolean hasOrphanDelete;
    private final boolean subselectLoadable;
    private final boolean cascadeDeleteEnabled;
    private final Class<?> elementClass;
    private final Dialect dialect;
    protected final SqlExceptionHelper sqlExceptionHelper;
    private final BeforeExecutionGenerator identifierGenerator;
    private final PropertyMapping elementPropertyMapping;
    private final EntityPersister elementPersister;
    private final CollectionDataAccess cacheAccessStrategy;
    private final CacheEntryStructure cacheEntryStructure;
    private final boolean useShallowQueryCacheLayout;
    private final FilterHelper filterHelper;
    private final FilterHelper manyToManyFilterHelper;
    private final String manyToManyWhereString;
    private final String manyToManyWhereTemplate;
    private final String[] spaces;
    private final Comparator<?> comparator;
    private CollectionLoader collectionLoader;
    private CollectionElementLoaderByIndex collectionElementLoaderByIndex;
    private PluralAttributeMapping attributeMapping;
    private volatile Set<String> affectingFetchProfiles;
    private String[] indexFragments;
    @Deprecated
    private final CollectionType collectionType;
    @Deprecated
    private final Type keyType;
    @Deprecated
    private final Type identifierType;
    @Deprecated
    private final Type indexType;
    @Deprecated
    protected final Type elementType;
    @Deprecated
    protected final String[] keyColumnAliases;
    @Deprecated
    private final String identifierColumnAlias;
    @Deprecated
    protected final String[] indexColumnAliases;
    @Deprecated
    protected final String[] elementColumnAliases;
    @Deprecated
    private final Map<String, String[]> collectionPropertyColumnAliases;
    
    @Deprecated(since = "6.0")
    public AbstractCollectionPersister(final Collection collectionBootDescriptor, final CollectionDataAccess cacheAccessStrategy, final PersisterCreationContext creationContext) throws MappingException, CacheException {
        this(collectionBootDescriptor, cacheAccessStrategy, (RuntimeModelCreationContext)creationContext);
    }
    
    public AbstractCollectionPersister(final Collection collectionBootDescriptor, final CollectionDataAccess cacheAccessStrategy, final RuntimeModelCreationContext creationContext) throws MappingException, CacheException {
        this.collectionPropertyColumnAliases = new HashMap<String, String[]>();
        this.factory = creationContext.getSessionFactory();
        this.collectionSemantics = creationContext.getBootstrapContext().getMetadataBuildingOptions().getPersistentCollectionRepresentationResolver().resolveRepresentation(collectionBootDescriptor);
        this.cacheAccessStrategy = cacheAccessStrategy;
        if (creationContext.getSessionFactoryOptions().isStructuredCacheEntriesEnabled()) {
            this.cacheEntryStructure = (collectionBootDescriptor.isMap() ? StructuredMapCacheEntry.INSTANCE : StructuredCollectionCacheEntry.INSTANCE);
        }
        else {
            this.cacheEntryStructure = UnstructuredCacheEntry.INSTANCE;
        }
        this.useShallowQueryCacheLayout = this.shouldUseShallowCacheLayout(collectionBootDescriptor.getQueryCacheLayout(), creationContext.getSessionFactoryOptions());
        this.dialect = creationContext.getDialect();
        this.sqlExceptionHelper = creationContext.getJdbcServices().getSqlExceptionHelper();
        this.collectionType = collectionBootDescriptor.getCollectionType();
        this.navigableRole = new NavigableRole(collectionBootDescriptor.getRole());
        this.ownerPersister = creationContext.getDomainModel().getEntityDescriptor(collectionBootDescriptor.getOwnerEntityName());
        this.queryLoaderName = collectionBootDescriptor.getLoaderName();
        this.isMutable = collectionBootDescriptor.isMutable();
        this.mappedByProperty = collectionBootDescriptor.getMappedByProperty();
        final Value elementBootDescriptor = collectionBootDescriptor.getElement();
        final Table table = collectionBootDescriptor.getCollectionTable();
        this.fetchMode = elementBootDescriptor.getFetchMode();
        this.elementType = elementBootDescriptor.getType();
        this.isPrimitiveArray = collectionBootDescriptor.isPrimitiveArray();
        this.subselectLoadable = collectionBootDescriptor.isSubselectLoadable();
        this.qualifiedTableName = this.determineTableName(table);
        final int spacesSize = 1 + collectionBootDescriptor.getSynchronizedTables().size();
        this.spaces = new String[spacesSize];
        final Iterator<String> tables = collectionBootDescriptor.getSynchronizedTables().iterator();
        for (int i = 1; i < spacesSize; ++i) {
            this.spaces[i] = tables.next();
        }
        String where = collectionBootDescriptor.getWhere();
        if (this.mappedByProperty != null && this.elementType.isEntityType()) {
            final String entityName = ((EntityType)this.elementType).getAssociatedEntityName();
            final PersistentClass persistentClass = creationContext.getBootModel().getEntityBinding(entityName);
            final Property property = persistentClass.getRecursiveProperty(this.mappedByProperty);
            final Value propertyValue = property.getValue();
            if (propertyValue instanceof Any) {
                final Any any = (Any)propertyValue;
                final BasicValue discriminatorDescriptor = any.getDiscriminatorDescriptor();
                final AnyType anyType = any.getType();
                final MetaType metaType = (MetaType)anyType.getDiscriminatorType();
                final Object discriminatorValue = metaType.getEntityNameToDiscriminatorValueMap().get(this.ownerPersister.getEntityName());
                final BasicType<Object> discriminatorBaseType = (BasicType<Object>)metaType.getBaseType();
                final String discriminatorLiteral = discriminatorBaseType.getJdbcLiteralFormatter().toJdbcLiteral(discriminatorValue, creationContext.getDialect(), creationContext.getSessionFactory().getWrapperOptions());
                where = StringHelper.getNonEmptyOrConjunctionIfBothNonEmpty(where, discriminatorDescriptor.getColumn().getText() + "=" + discriminatorLiteral);
            }
        }
        if (StringHelper.isNotEmpty(where)) {
            this.hasWhere = true;
            this.sqlWhereString = "(" + where;
            this.sqlWhereStringTemplate = Template.renderWhereStringTemplate(this.sqlWhereString, this.dialect, creationContext.getTypeConfiguration(), creationContext.getFunctionRegistry());
        }
        else {
            this.hasWhere = false;
            this.sqlWhereString = null;
            this.sqlWhereStringTemplate = null;
        }
        this.hasOrphanDelete = collectionBootDescriptor.hasOrphanDelete();
        this.batchSize = ((collectionBootDescriptor.getBatchSize() < 0) ? this.factory.getSessionFactoryOptions().getDefaultBatchFetchSize() : collectionBootDescriptor.getBatchSize());
        this.isVersioned = collectionBootDescriptor.isOptimisticLocked();
        this.keyType = collectionBootDescriptor.getKey().getType();
        final int keySpan = collectionBootDescriptor.getKey().getColumnSpan();
        this.keyColumnNames = new String[keySpan];
        this.keyColumnAliases = new String[keySpan];
        int k = 0;
        for (final Column column : collectionBootDescriptor.getKey().getColumns()) {
            this.keyColumnNames[k] = column.getQuotedName(this.dialect);
            this.keyColumnAliases[k] = column.getAlias(this.dialect, table);
            ++k;
        }
        if (this.elementType instanceof EntityType) {
            final String entityName2 = ((EntityType)this.elementType).getAssociatedEntityName();
            this.elementPersister = creationContext.getDomainModel().getEntityDescriptor(entityName2);
        }
        else {
            this.elementPersister = null;
        }
        this.spaces[0] = this.getTableName();
        final int elementSpan = elementBootDescriptor.getColumnSpan();
        this.elementColumnAliases = new String[elementSpan];
        this.elementColumnNames = new String[elementSpan];
        this.elementColumnWriters = new String[elementSpan];
        this.elementColumnReaders = new String[elementSpan];
        this.elementColumnReaderTemplates = new String[elementSpan];
        this.elementFormulaTemplates = new String[elementSpan];
        this.elementFormulas = new String[elementSpan];
        this.elementColumnIsSettable = new boolean[elementSpan];
        this.elementColumnIsGettable = new boolean[elementSpan];
        boolean isPureFormula = true;
        final boolean oneToMany = collectionBootDescriptor.isOneToMany();
        boolean[] columnInsertability = null;
        if (!oneToMany) {
            columnInsertability = elementBootDescriptor.getColumnInsertability();
        }
        int j = 0;
        for (final Selectable selectable : elementBootDescriptor.getSelectables()) {
            this.elementColumnAliases[j] = selectable.getAlias(this.dialect, table);
            if (selectable.isFormula()) {
                final Formula form = (Formula)selectable;
                this.elementFormulaTemplates[j] = form.getTemplate(this.dialect, creationContext.getTypeConfiguration(), creationContext.getFunctionRegistry());
                this.elementFormulas[j] = form.getFormula();
            }
            else {
                final Column col = (Column)selectable;
                this.elementColumnNames[j] = col.getQuotedName(this.dialect);
                this.elementColumnWriters[j] = col.getWriteExpr(elementBootDescriptor.getSelectableType(this.factory, j), this.dialect);
                this.elementColumnReaders[j] = col.getReadExpr(this.dialect);
                this.elementColumnReaderTemplates[j] = col.getTemplate(this.dialect, creationContext.getTypeConfiguration(), creationContext.getFunctionRegistry());
                this.elementColumnIsGettable[j] = true;
                if (this.elementType instanceof ComponentType || this.elementType instanceof AnyType) {
                    this.elementColumnIsSettable[j] = columnInsertability[j];
                }
                else {
                    this.elementColumnIsSettable[j] = true;
                }
                isPureFormula = false;
            }
            ++j;
        }
        this.elementIsPureFormula = isPureFormula;
        final boolean hasIndex = collectionBootDescriptor.isIndexed();
        if (hasIndex) {
            final IndexedCollection indexedCollection = (IndexedCollection)collectionBootDescriptor;
            this.indexType = indexedCollection.getIndex().getType();
            final int indexSpan = indexedCollection.getIndex().getColumnSpan();
            final boolean[] indexColumnInsertability = indexedCollection.getIndex().getColumnInsertability();
            final boolean[] indexColumnUpdatability = indexedCollection.getIndex().getColumnUpdateability();
            this.indexColumnNames = new String[indexSpan];
            this.indexFormulaTemplates = new String[indexSpan];
            this.indexFormulas = new String[indexSpan];
            this.indexColumnIsGettable = new boolean[indexSpan];
            this.indexColumnIsSettable = new boolean[indexSpan];
            this.indexColumnAliases = new String[indexSpan];
            int l = 0;
            boolean hasFormula = false;
            for (Selectable s : indexedCollection.getIndex().getSelectables()) {
                this.indexColumnAliases[l] = s.getAlias(this.dialect);
                if (s.isFormula()) {
                    final Formula indexForm = (Formula)s;
                    this.indexFormulaTemplates[l] = indexForm.getTemplate(this.dialect, creationContext.getTypeConfiguration(), creationContext.getFunctionRegistry());
                    this.indexFormulas[l] = indexForm.getFormula();
                    hasFormula = true;
                }
                else if (indexedCollection instanceof ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Map && ((ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Map)indexedCollection).getMapKeyPropertyName() != null) {
                    final Column indexCol = (Column)s;
                    this.indexFormulaTemplates[l] = "$PlaceHolder$" + indexCol.getQuotedName(this.dialect);
                    this.indexFormulas[l] = indexCol.getQuotedName(this.dialect);
                    hasFormula = true;
                }
                else {
                    final Column indexCol = (Column)s;
                    this.indexColumnNames[l] = indexCol.getQuotedName(this.dialect);
                    this.indexColumnIsGettable[l] = true;
                    this.indexColumnIsSettable[l] = (indexColumnInsertability[l] || indexColumnUpdatability[l]);
                }
                ++l;
            }
            this.indexContainsFormula = hasFormula;
        }
        else {
            this.indexContainsFormula = false;
            this.indexColumnIsGettable = null;
            this.indexColumnIsSettable = null;
            this.indexFormulaTemplates = null;
            this.indexFormulas = null;
            this.indexType = null;
            this.indexColumnNames = null;
            this.indexColumnAliases = null;
        }
        final boolean hasIdentifier = collectionBootDescriptor.isIdentified();
        if (hasIdentifier) {
            if (collectionBootDescriptor.isOneToMany()) {
                throw new MappingException("one-to-many collections with identifiers are not supported");
            }
            final IdentifierCollection idColl = (IdentifierCollection)collectionBootDescriptor;
            this.identifierType = idColl.getIdentifier().getType();
            final Column col2 = idColl.getIdentifier().getColumns().get(0);
            this.identifierColumnName = col2.getQuotedName(this.dialect);
            this.identifierColumnAlias = col2.getAlias(this.dialect);
            this.identifierGenerator = this.createGenerator(creationContext, idColl);
        }
        else {
            this.identifierType = null;
            this.identifierColumnName = null;
            this.identifierColumnAlias = null;
            this.identifierGenerator = null;
        }
        this.sqlSelectSizeString = this.generateSelectSizeString(collectionBootDescriptor.isIndexed() && !collectionBootDescriptor.isMap());
        this.sqlDetectRowByIndexString = this.generateDetectRowByIndexString();
        this.sqlDetectRowByElementString = this.generateDetectRowByElementString();
        this.isLazy = collectionBootDescriptor.isLazy();
        this.isExtraLazy = collectionBootDescriptor.isExtraLazy();
        this.isInverse = collectionBootDescriptor.isInverse();
        this.keyIsUpdateable = collectionBootDescriptor.getKey().isUpdateable();
        if (collectionBootDescriptor.isArray()) {
            this.elementClass = ((Array)collectionBootDescriptor).getElementClass();
        }
        else {
            this.elementClass = null;
        }
        if (this.elementType instanceof ComponentType || this.elementType instanceof AnyType) {
            this.elementPropertyMapping = new CompositeElementPropertyMapping(this.elementColumnNames, this.elementColumnReaders, this.elementColumnReaderTemplates, this.elementFormulaTemplates, (CompositeType)this.elementType, creationContext.getMetadata());
        }
        else if (!(this.elementType instanceof EntityType)) {
            this.elementPropertyMapping = new ElementPropertyMapping(this.elementColumnNames, this.elementType);
        }
        else if (this.elementPersister instanceof PropertyMapping) {
            this.elementPropertyMapping = (PropertyMapping)this.elementPersister;
        }
        else {
            this.elementPropertyMapping = new ElementPropertyMapping(this.elementColumnNames, this.elementType);
        }
        this.hasOrder = (collectionBootDescriptor.getOrderBy() != null);
        this.hasManyToManyOrder = (collectionBootDescriptor.getManyToManyOrdering() != null);
        if (collectionBootDescriptor.getFilters().isEmpty()) {
            this.filterHelper = null;
        }
        else {
            Map<String, String> entityNameByTableNameMap;
            if (this.elementPersister == null) {
                entityNameByTableNameMap = null;
            }
            else {
                entityNameByTableNameMap = AbstractEntityPersister.getEntityNameByTableNameMap(creationContext.getBootModel().getEntityBinding(this.elementPersister.getEntityName()), this.factory.getSqlStringGenerationContext());
            }
            this.filterHelper = new FilterHelper(collectionBootDescriptor.getFilters(), entityNameByTableNameMap, this.factory);
        }
        if (collectionBootDescriptor.getManyToManyFilters().isEmpty()) {
            this.manyToManyFilterHelper = null;
        }
        else {
            this.manyToManyFilterHelper = new FilterHelper(collectionBootDescriptor.getManyToManyFilters(), this.factory);
        }
        if (StringHelper.isEmpty(collectionBootDescriptor.getManyToManyWhere())) {
            this.manyToManyWhereString = null;
            this.manyToManyWhereTemplate = null;
        }
        else {
            this.manyToManyWhereString = "( " + collectionBootDescriptor.getManyToManyWhere();
            this.manyToManyWhereTemplate = Template.renderWhereStringTemplate(this.manyToManyWhereString, creationContext.getDialect(), creationContext.getTypeConfiguration(), creationContext.getFunctionRegistry());
        }
        this.comparator = collectionBootDescriptor.getComparator();
        this.initCollectionPropertyMap();
        if (this.hasNamedQueryLoader()) {
            this.getNamedQueryMemento(collectionBootDescriptor.getMetadata());
        }
        this.tableMapping = buildCollectionTableMapping(collectionBootDescriptor, this.getTableName(), this.getCollectionSpaces());
        this.cascadeDeleteEnabled = (collectionBootDescriptor.getKey().isCascadeDeleteEnabled() && creationContext.getDialect().supportsCascadeDelete());
    }
    
    private BeforeExecutionGenerator createGenerator(final RuntimeModelCreationContext context, final IdentifierCollection collection) {
        final Generator generator = collection.getIdentifier().createGenerator(context.getBootstrapContext().getIdentifierGeneratorFactory(), context.getDialect(), null);
        if (generator.generatedOnExecution()) {
            throw new MappingException("must be an BeforeExecutionGenerator");
        }
        if (generator instanceof Configurable) {
            ((Configurable)generator).initialize(context.getSqlStringGenerationContext());
        }
        return (BeforeExecutionGenerator)generator;
    }
    
    private boolean shouldUseShallowCacheLayout(final CacheLayout collectionQueryCacheLayout, final SessionFactoryOptions options) {
        CacheLayout queryCacheLayout;
        if (collectionQueryCacheLayout == null) {
            queryCacheLayout = options.getQueryCacheLayout();
        }
        else {
            queryCacheLayout = collectionQueryCacheLayout;
        }
        return queryCacheLayout == CacheLayout.SHALLOW || (queryCacheLayout == CacheLayout.AUTO && this.cacheAccessStrategy != null);
    }
    
    @Override
    public NavigableRole getNavigableRole() {
        return this.navigableRole;
    }
    
    @Override
    public Comparator<?> getSortingComparator() {
        return this.comparator;
    }
    
    protected String determineTableName(final Table table) {
        return MappingModelCreationHelper.getTableIdentifierExpression(table, this.factory);
    }
    
    @Override
    public void postInstantiate() throws MappingException {
        if (this.hasNamedQueryLoader()) {
            this.collectionLoader = this.createNamedQueryCollectionLoader(this, this.getNamedQueryMemento(null));
        }
        else {
            this.collectionLoader = this.createCollectionLoader(new LoadQueryInfluencers(this.factory));
        }
        if (this.attributeMapping.getIndexDescriptor() != null) {
            this.collectionElementLoaderByIndex = new CollectionElementLoaderByIndex(this.attributeMapping, new LoadQueryInfluencers(this.factory), this.factory);
        }
        this.logStaticSQL();
    }
    
    private NamedQueryMemento getNamedQueryMemento(final MetadataImplementor bootModel) {
        final NamedQueryMemento memento = this.factory.getQueryEngine().getNamedObjectRepository().resolve(this.factory, bootModel, this.queryLoaderName);
        if (memento == null) {
            throw new IllegalArgumentException("Could not resolve named query '" + this.queryLoaderName + "' for loading collection '" + this.getName());
        }
        return memento;
    }
    
    protected void logStaticSQL() {
        if (!ModelMutationLogging.MODEL_MUTATION_LOGGER.isDebugEnabled()) {
            return;
        }
        ModelMutationLogging.MODEL_MUTATION_LOGGER.debugf("Static SQL for collection: %s", this.getRole());
        final JdbcMutationOperation insertRowOperation = this.getRowMutationOperations().getInsertRowOperation();
        final String insertRowSql = (insertRowOperation != null) ? insertRowOperation.getSqlString() : null;
        if (insertRowSql != null) {
            ModelMutationLogging.MODEL_MUTATION_LOGGER.debugf(" Row insert: %s", insertRowSql);
        }
        final JdbcMutationOperation updateRowOperation = this.getRowMutationOperations().getUpdateRowOperation();
        final String updateRowSql = (updateRowOperation != null) ? updateRowOperation.getSqlString() : null;
        if (updateRowSql != null) {
            ModelMutationLogging.MODEL_MUTATION_LOGGER.debugf(" Row update: %s", updateRowSql);
        }
        final JdbcMutationOperation deleteRowOperation = this.getRowMutationOperations().getDeleteRowOperation();
        final String deleteRowSql = (deleteRowOperation != null) ? deleteRowOperation.getSqlString() : null;
        if (deleteRowSql != null) {
            ModelMutationLogging.MODEL_MUTATION_LOGGER.debugf(" Row delete: %s", deleteRowSql);
        }
        final String deleteAllSql = this.getRemoveCoordinator().getSqlString();
        if (deleteAllSql != null) {
            ModelMutationLogging.MODEL_MUTATION_LOGGER.debugf(" One-shot delete: %s", deleteAllSql);
        }
    }
    
    @Override
    public void initialize(final Object key, final SharedSessionContractImplementor session) throws HibernateException {
        this.determineLoaderToUse(key, session).load(key, session);
    }
    
    private boolean hasNamedQueryLoader() {
        return this.queryLoaderName != null;
    }
    
    public CollectionLoader getCollectionLoader() {
        return this.collectionLoader;
    }
    
    protected CollectionLoader determineLoaderToUse(final Object key, final SharedSessionContractImplementor session) {
        if (this.hasNamedQueryLoader()) {
            return this.getCollectionLoader();
        }
        final LoadQueryInfluencers influencers = session.getLoadQueryInfluencers();
        if (influencers.effectiveSubselectFetchEnabled(this)) {
            final CollectionLoader subSelectLoader = this.resolveSubSelectLoader(key, session);
            if (subSelectLoader != null) {
                return subSelectLoader;
            }
        }
        return this.attributeMapping.isAffectedByInfluencers(influencers, true) ? this.createCollectionLoader(influencers) : this.getCollectionLoader();
    }
    
    private CollectionLoader resolveSubSelectLoader(final Object key, final SharedSessionContractImplementor session) {
        final PersistenceContext persistenceContext = session.getPersistenceContextInternal();
        final SubselectFetch subselect = persistenceContext.getBatchFetchQueue().getSubselect(session.generateEntityKey(key, this.getOwnerEntityPersister()));
        if (subselect == null) {
            return null;
        }
        subselect.getResultingEntityKeys().removeIf(entityKey -> !persistenceContext.containsEntity(entityKey));
        return this.createSubSelectLoader(subselect, session);
    }
    
    protected CollectionLoader createSubSelectLoader(final SubselectFetch subselect, final SharedSessionContractImplementor session) {
        return new CollectionLoaderSubSelectFetch(this.attributeMapping, null, subselect, session);
    }
    
    private CollectionLoader createCollectionLoader(final LoadQueryInfluencers loadQueryInfluencers) {
        if (loadQueryInfluencers.effectivelyBatchLoadable(this)) {
            final int batchSize = loadQueryInfluencers.effectiveBatchSize(this);
            return this.factory.getServiceRegistry().requireService(BatchLoaderFactory.class).createCollectionBatchLoader(batchSize, loadQueryInfluencers, this.attributeMapping, this.factory);
        }
        return this.createSingleKeyCollectionLoader(loadQueryInfluencers);
    }
    
    protected CollectionLoader createNamedQueryCollectionLoader(final CollectionPersister persister, final NamedQueryMemento namedQueryMemento) {
        return new CollectionLoaderNamedQuery(persister, namedQueryMemento);
    }
    
    protected CollectionLoader createSingleKeyCollectionLoader(final LoadQueryInfluencers loadQueryInfluencers) {
        return new CollectionLoaderSingleKey(this.attributeMapping, loadQueryInfluencers, this.factory);
    }
    
    @Override
    public CollectionDataAccess getCacheAccessStrategy() {
        return this.cacheAccessStrategy;
    }
    
    @Override
    public boolean hasCache() {
        return this.cacheAccessStrategy != null;
    }
    
    @Override
    public boolean useShallowQueryCacheLayout() {
        return this.useShallowQueryCacheLayout;
    }
    
    protected abstract RowMutationOperations getRowMutationOperations();
    
    protected abstract RemoveCoordinator getRemoveCoordinator();
    
    @Override
    public String getSQLOrderByString(final String alias) {
        if (this.hasOrdering()) {
            throw new UnsupportedOperationException();
        }
        return "";
    }
    
    @Override
    public String getManyToManyOrderByString(final String alias) {
        if (this.hasManyToManyOrdering()) {
            throw new UnsupportedOperationException();
        }
        return "";
    }
    
    @Override
    public FetchMode getFetchMode() {
        return this.fetchMode;
    }
    
    @Override
    public boolean hasOrdering() {
        return this.hasOrder;
    }
    
    @Override
    public boolean hasManyToManyOrdering() {
        return this.isManyToMany() && this.hasManyToManyOrder;
    }
    
    @Override
    public boolean hasWhere() {
        return this.hasWhere;
    }
    
    @Override
    public Class<?> getElementClass() {
        return this.elementClass;
    }
    
    @Deprecated(forRemoval = true)
    @Remove
    protected Object decrementIndexByBase(Object index) {
        final int baseIndex = this.attributeMapping.getIndexMetadata().getListIndexBase();
        if (baseIndex > 0) {
            index = (int)index - baseIndex;
        }
        return index;
    }
    
    protected Object incrementIndexByBase(Object index) {
        final int baseIndex = this.attributeMapping.getIndexMetadata().getListIndexBase();
        if (baseIndex > 0) {
            index = (int)index + baseIndex;
        }
        return index;
    }
    
    @Override
    public boolean isPrimitiveArray() {
        return this.isPrimitiveArray;
    }
    
    @Override
    public boolean isArray() {
        return this.collectionSemantics.getCollectionClassification() == CollectionClassification.ARRAY;
    }
    
    @Override
    public String getIdentifierColumnName() {
        if (this.collectionSemantics.getCollectionClassification() == CollectionClassification.ID_BAG) {
            return this.identifierColumnName;
        }
        return null;
    }
    
    @Override
    public String selectFragment(final String alias, final String columnSuffix) {
        final PluralAttributeMapping attributeMapping = this.getAttributeMapping();
        final QuerySpec rootQuerySpec = new QuerySpec(true);
        final LoaderSqlAstCreationState sqlAstCreationState = new LoaderSqlAstCreationState(rootQuerySpec, new SqlAliasBaseManager(), new SimpleFromClauseAccessImpl(), LockOptions.NONE, (fetchParent, creationState) -> ImmutableFetchList.EMPTY, true, new LoadQueryInfluencers(this.factory), this.factory);
        final NavigablePath entityPath = new NavigablePath(attributeMapping.getRootPathName());
        final TableGroup rootTableGroup = attributeMapping.createRootTableGroup(true, entityPath, (String)null, (SqlAliasBase)new SqlAliasBaseConstant(alias), () -> p -> {}, (SqlAstCreationState)sqlAstCreationState);
        rootQuerySpec.getFromClause().addRoot(rootTableGroup);
        sqlAstCreationState.getFromClauseAccess().registerTableGroup(entityPath, rootTableGroup);
        attributeMapping.createDomainResult(entityPath, rootTableGroup, null, sqlAstCreationState);
        final SelectClause selectClause = rootQuerySpec.getSelectClause();
        final List<SqlSelection> sqlSelections = selectClause.getSqlSelections();
        int i = 0;
        final String[] keyColumnAliases = this.keyColumnAliases;
        for (int length = keyColumnAliases.length, j = 0; j < length; ++j) {
            final String keyAlias = keyColumnAliases[j];
            sqlSelections.set(i, new SqlSelectionImpl(i, new AliasedExpression(sqlSelections.get(i).getExpression(), keyAlias + columnSuffix)));
            ++i;
        }
        if (this.hasIndex()) {
            final String[] indexColumnAliases = this.indexColumnAliases;
            for (int length2 = indexColumnAliases.length, k = 0; k < length2; ++k) {
                final String indexAlias = indexColumnAliases[k];
                sqlSelections.set(i, new SqlSelectionImpl(i, new AliasedExpression(sqlSelections.get(i).getExpression(), indexAlias + columnSuffix)));
                ++i;
            }
        }
        if (this.collectionSemantics.getCollectionClassification() == CollectionClassification.ID_BAG) {
            sqlSelections.set(i, new SqlSelectionImpl(i, new AliasedExpression(sqlSelections.get(i).getExpression(), this.identifierColumnAlias + columnSuffix)));
            ++i;
        }
        for (int columnIndex = 0; i < sqlSelections.size(); ++i, ++columnIndex) {
            final SqlSelection sqlSelection = sqlSelections.get(i);
            sqlSelections.set(i, new SqlSelectionImpl(sqlSelection.getValuesArrayPosition(), new AliasedExpression(sqlSelection.getExpression(), this.elementColumnAliases[columnIndex] + columnSuffix)));
        }
        final String sql = this.getFactory().getJdbcServices().getDialect().getSqlAstTranslatorFactory().buildSelectTranslator(this.getFactory(), new SelectStatement(rootQuerySpec)).translate(null, QueryOptions.NONE).getSqlString();
        final int fromIndex = sql.lastIndexOf(" from");
        String expression;
        if (fromIndex != -1) {
            expression = sql.substring("select ".length(), fromIndex);
        }
        else {
            expression = sql.substring("select ".length());
        }
        return expression;
    }
    
    protected String generateSelectSizeString(final boolean isIntegerIndexed) {
        final String selectValue = isIntegerIndexed ? ("max(" + this.getIndexColumnNames()[0] + ") + 1") : ("count(" + this.getElementColumnNames()[0]);
        return new SimpleSelect(this.getFactory()).setTableName(this.getTableName()).addRestriction(this.getKeyColumnNames()).addWhereToken(this.sqlWhereString).addColumn(selectValue).toStatementString();
    }
    
    protected String generateDetectRowByIndexString() {
        if (!this.hasIndex()) {
            return null;
        }
        return new SimpleSelect(this.getFactory()).setTableName(this.getTableName()).addRestriction(this.getKeyColumnNames()).addRestriction(this.getIndexColumnNames()).addRestriction(this.indexFormulas).addWhereToken(this.sqlWhereString).addColumn("1").toStatementString();
    }
    
    protected String generateDetectRowByElementString() {
        return new SimpleSelect(this.getFactory()).setTableName(this.getTableName()).addRestriction(this.getKeyColumnNames()).addRestriction(this.getElementColumnNames()).addRestriction(this.elementFormulas).addWhereToken(this.sqlWhereString).addColumn("1").toStatementString();
    }
    
    @Override
    public String[] getIndexColumnNames() {
        return this.indexColumnNames;
    }
    
    @Override
    public String[] getIndexFormulas() {
        return this.indexFormulas;
    }
    
    @Override
    public String[] getIndexColumnNames(final String alias) {
        return qualify(alias, this.indexColumnNames, this.indexFormulaTemplates);
    }
    
    @Override
    public String[] getElementColumnNames(final String alias) {
        return qualify(alias, this.elementColumnNames, this.elementFormulaTemplates);
    }
    
    private static String[] qualify(final String alias, final String[] columnNames, final String[] formulaTemplates) {
        final int span = columnNames.length;
        final String[] result = new String[span];
        for (int i = 0; i < span; ++i) {
            if (columnNames[i] == null) {
                result[i] = StringHelper.replace(formulaTemplates[i], "$PlaceHolder$", alias);
            }
            else {
                result[i] = StringHelper.qualify(alias, columnNames[i]);
            }
        }
        return result;
    }
    
    @Override
    public String[] getElementColumnNames() {
        return this.elementColumnNames;
    }
    
    @Override
    public String[] getKeyColumnNames() {
        return this.keyColumnNames;
    }
    
    @Override
    public boolean hasIndex() {
        return this.collectionSemantics.getCollectionClassification().isIndexed();
    }
    
    @Override
    public boolean isLazy() {
        return this.isLazy;
    }
    
    @Override
    public boolean isInverse() {
        return this.isInverse;
    }
    
    @Override
    public boolean isCascadeDeleteEnabled() {
        return this.cascadeDeleteEnabled;
    }
    
    @Override
    public String getTableName() {
        return this.qualifiedTableName;
    }
    
    @Override
    public void remove(final Object id, final SharedSessionContractImplementor session) throws HibernateException {
        this.getRemoveCoordinator().deleteAllRows(id, session);
    }
    
    protected boolean isRowDeleteEnabled() {
        return this.keyIsUpdateable;
    }
    
    @Override
    public boolean needsRemove() {
        return !this.isInverse() && this.isRowDeleteEnabled();
    }
    
    protected boolean isRowInsertEnabled() {
        return this.keyIsUpdateable;
    }
    
    public String getOwnerEntityName() {
        return this.ownerPersister.getEntityName();
    }
    
    @Override
    public EntityPersister getOwnerEntityPersister() {
        return this.ownerPersister;
    }
    
    @Deprecated
    @Override
    public IdentifierGenerator getIdentifierGenerator() {
        return (IdentifierGenerator)this.identifierGenerator;
    }
    
    @Override
    public BeforeExecutionGenerator getGenerator() {
        return this.identifierGenerator;
    }
    
    @Override
    public boolean hasOrphanDelete() {
        return this.hasOrphanDelete;
    }
    
    @Override
    public Type toType(final String propertyName) throws QueryException {
        if ("index".equals(propertyName)) {
            return this.indexType;
        }
        return this.elementPropertyMapping.toType(propertyName);
    }
    
    @Override
    public void applyBaseRestrictions(final Consumer<Predicate> predicateConsumer, final TableGroup tableGroup, final boolean useQualifier, final Map<String, Filter> enabledFilters, final Set<String> treatAsDeclarations, final SqlAstCreationState creationState) {
        this.applyBaseRestrictions(predicateConsumer, tableGroup, useQualifier, enabledFilters, false, treatAsDeclarations, creationState);
    }
    
    @Override
    public void applyBaseRestrictions(final Consumer<Predicate> predicateConsumer, final TableGroup tableGroup, final boolean useQualifier, final Map<String, Filter> enabledFilters, final boolean onlyApplyLoadByKeyFilters, final Set<String> treatAsDeclarations, final SqlAstCreationState creationState) {
        this.applyFilterRestrictions(predicateConsumer, tableGroup, useQualifier, enabledFilters, onlyApplyLoadByKeyFilters, creationState);
        this.applyWhereRestrictions(predicateConsumer, tableGroup, useQualifier, creationState);
    }
    
    @Override
    public boolean hasWhereRestrictions() {
        return this.hasWhere() || this.manyToManyWhereTemplate != null;
    }
    
    @Override
    public void applyWhereRestrictions(final Consumer<Predicate> predicateConsumer, final TableGroup tableGroup, final boolean useQualifier, final SqlAstCreationState creationState) {
        TableReference tableReference;
        if (this.isManyToMany()) {
            tableReference = tableGroup.getPrimaryTableReference();
        }
        else if (this.elementPersister instanceof Joinable) {
            tableReference = tableGroup.getTableReference(tableGroup.getNavigablePath(), ((Joinable)this.elementPersister).getTableName());
        }
        else {
            tableReference = tableGroup.getTableReference(tableGroup.getNavigablePath(), this.qualifiedTableName);
        }
        String alias;
        if (tableReference == null) {
            alias = null;
        }
        else if (useQualifier && tableReference.getIdentificationVariable() != null) {
            alias = tableReference.getIdentificationVariable();
        }
        else {
            alias = tableReference.getTableId();
        }
        this.applyWhereFragments(predicateConsumer, alias, tableGroup, creationState);
    }
    
    protected void applyWhereFragments(final Consumer<Predicate> predicateConsumer, final String alias, final TableGroup tableGroup, final SqlAstCreationState astCreationState) {
        applyWhereFragments(predicateConsumer, alias, this.sqlWhereStringTemplate);
    }
    
    private static void applyWhereFragments(final Consumer<Predicate> predicateConsumer, final String alias, final String template) {
        if (template == null) {
            return;
        }
        final String fragment = StringHelper.replace(template, "$PlaceHolder$", alias);
        if (StringHelper.isEmpty(fragment)) {
            return;
        }
        predicateConsumer.accept(new SqlFragmentPredicate(fragment));
    }
    
    @Override
    public void applyFilterRestrictions(final Consumer<Predicate> predicateConsumer, final TableGroup tableGroup, final boolean useQualifier, final Map<String, Filter> enabledFilters, final boolean onlyApplyLoadByKeyFilters, final SqlAstCreationState creationState) {
        if (this.filterHelper != null) {
            this.filterHelper.applyEnabledFilters(predicateConsumer, this.getFilterAliasGenerator(tableGroup), enabledFilters, onlyApplyLoadByKeyFilters, tableGroup, creationState);
        }
    }
    
    @Override
    public abstract boolean isManyToMany();
    
    @Override
    public void applyBaseManyToManyRestrictions(final Consumer<Predicate> predicateConsumer, final TableGroup tableGroup, final boolean useQualifier, final Map<String, Filter> enabledFilters, final Set<String> treatAsDeclarations, final SqlAstCreationState creationState) {
        if (this.manyToManyFilterHelper == null && this.manyToManyWhereTemplate == null) {
            return;
        }
        if (this.manyToManyFilterHelper != null) {
            final FilterAliasGenerator aliasGenerator = this.elementPersister.getFilterAliasGenerator(tableGroup);
            this.manyToManyFilterHelper.applyEnabledFilters(predicateConsumer, aliasGenerator, enabledFilters, false, tableGroup, creationState);
        }
        if (this.manyToManyWhereString != null) {
            final TableReference tableReference = tableGroup.resolveTableReference(((Joinable)this.elementPersister).getTableName());
            String alias;
            if (tableReference == null) {
                alias = null;
            }
            else if (useQualifier && tableReference.getIdentificationVariable() != null) {
                alias = tableReference.getIdentificationVariable();
            }
            else {
                alias = tableReference.getTableId();
            }
            applyWhereFragments(predicateConsumer, alias, this.manyToManyWhereTemplate);
        }
    }
    
    @Override
    public String getManyToManyFilterFragment(final TableGroup tableGroup, final Map<String, Filter> enabledFilters) {
        final StringBuilder fragment = new StringBuilder();
        if (this.manyToManyFilterHelper != null) {
            this.manyToManyFilterHelper.render(fragment, this.elementPersister.getFilterAliasGenerator(tableGroup), enabledFilters);
        }
        if (this.manyToManyWhereString != null) {
            if (fragment.length() > 0) {
                fragment.append(" and ");
            }
            assert this.elementPersister instanceof Joinable;
            final TableReference tableReference = tableGroup.resolveTableReference(((Joinable)this.elementPersister).getTableName());
            fragment.append(StringHelper.replace(this.manyToManyWhereTemplate, "$PlaceHolder$", tableReference.getIdentificationVariable()));
        }
        return fragment.toString();
    }
    
    @Override
    public String[] toColumns(final String propertyName) throws QueryException {
        if ("index".equals(propertyName)) {
            if (this.indexFragments == null) {
                final String[] tmp = new String[this.indexColumnNames.length];
                for (int i = 0; i < this.indexColumnNames.length; ++i) {
                    tmp[i] = ((this.indexColumnNames[i] == null) ? this.indexFormulas[i] : this.indexColumnNames[i]);
                    this.indexFragments = tmp;
                }
            }
            return this.indexFragments;
        }
        return this.elementPropertyMapping.toColumns(propertyName);
    }
    
    @Override
    public String getName() {
        return this.getRole();
    }
    
    @Override
    public EntityPersister getElementPersister() {
        if (this.elementPersister == null) {
            throw new AssertionFailure("not an association");
        }
        return this.elementPersister;
    }
    
    protected EntityPersister getElementPersisterInternal() {
        return this.elementPersister;
    }
    
    @Override
    public boolean isCollection() {
        return true;
    }
    
    @Override
    public String[] getCollectionSpaces() {
        return this.spaces;
    }
    
    @Override
    public void processQueuedOps(final PersistentCollection<?> collection, final Object key, final SharedSessionContractImplementor session) {
        if (collection.hasQueuedOperations()) {
            this.doProcessQueuedOps(collection, key, session);
        }
    }
    
    protected abstract void doProcessQueuedOps(final PersistentCollection<?> p0, final Object p1, final SharedSessionContractImplementor p2) throws HibernateException;
    
    @Deprecated
    @Override
    public CollectionMetadata getCollectionMetadata() {
        return this;
    }
    
    @Override
    public SessionFactoryImplementor getFactory() {
        return this.factory;
    }
    
    @Override
    public String toString() {
        return StringHelper.unqualify(this.getClass().getName()) + "(" + this.navigableRole.getFullPath();
    }
    
    @Override
    public boolean isVersioned() {
        return this.isVersioned && this.getOwnerEntityPersister().isVersioned();
    }
    
    protected SqlExceptionHelper getSQLExceptionHelper() {
        return this.sqlExceptionHelper;
    }
    
    @Override
    public CacheEntryStructure getCacheEntryStructure() {
        return this.cacheEntryStructure;
    }
    
    @Override
    public boolean isAffectedByEnabledFilters(final SharedSessionContractImplementor session) {
        return this.isAffectedByEnabledFilters(session.getLoadQueryInfluencers());
    }
    
    @Override
    public boolean isSubselectLoadable() {
        return this.subselectLoadable;
    }
    
    @Override
    public boolean isMutable() {
        return this.isMutable;
    }
    
    @Override
    public String[] getCollectionPropertyColumnAliases(final String propertyName, final String suffix) {
        final String[] rawAliases = this.collectionPropertyColumnAliases.get(propertyName);
        if (rawAliases == null) {
            return null;
        }
        final String[] result = new String[rawAliases.length];
        final Alias alias = new Alias(suffix);
        for (int i = 0; i < rawAliases.length; ++i) {
            result[i] = alias.toUnquotedAliasString(rawAliases[i]);
        }
        return result;
    }
    
    public void initCollectionPropertyMap() {
        this.initCollectionPropertyMap("key", this.keyType, this.keyColumnAliases);
        this.initCollectionPropertyMap("element", this.elementType, this.elementColumnAliases);
        if (this.hasIndex()) {
            this.initCollectionPropertyMap("index", this.indexType, this.indexColumnAliases);
        }
        if (this.collectionSemantics.getCollectionClassification() == CollectionClassification.ID_BAG) {
            this.initCollectionPropertyMap("id", this.identifierType, new String[] { this.identifierColumnAlias });
        }
    }
    
    private void initCollectionPropertyMap(final String aliasName, final Type type, final String[] columnAliases) {
        this.collectionPropertyColumnAliases.put(aliasName, columnAliases);
        if (type instanceof ComponentType || type instanceof AnyType) {
            final CompositeType ct = (CompositeType)type;
            final String[] propertyNames = ct.getPropertyNames();
            for (int i = 0; i < propertyNames.length; ++i) {
                final String name = propertyNames[i];
                this.collectionPropertyColumnAliases.put(aliasName + "." + name, new String[] { columnAliases[i] });
            }
        }
    }
    
    @Override
    public int getSize(final Object key, final SharedSessionContractImplementor session) {
        try {
            final JdbcCoordinator jdbcCoordinator = session.getJdbcCoordinator();
            final PreparedStatement st = jdbcCoordinator.getStatementPreparer().prepareStatement(this.sqlSelectSizeString);
            try {
                this.getKeyType().nullSafeSet(st, key, 1, session);
                final ResultSet rs = jdbcCoordinator.getResultSetReturn().extract(st, this.sqlSelectSizeString);
                try {
                    final int baseIndex = Math.max(this.attributeMapping.getIndexMetadata().getListIndexBase(), 0);
                    return rs.next() ? (rs.getInt(1) - baseIndex) : 0;
                }
                finally {
                    jdbcCoordinator.getLogicalConnection().getResourceRegistry().release(rs, st);
                }
            }
            finally {
                jdbcCoordinator.getLogicalConnection().getResourceRegistry().release(st);
                jdbcCoordinator.afterStatementExecution();
            }
        }
        catch (final SQLException sqle) {
            throw this.getSQLExceptionHelper().convert(sqle, "could not retrieve collection size: " + MessageHelper.collectionInfoString(this, key, this.getFactory()), this.sqlSelectSizeString);
        }
    }
    
    @Override
    public boolean indexExists(final Object key, final Object index, final SharedSessionContractImplementor session) {
        return this.exists(key, this.incrementIndexByBase(index), this.getIndexType(), this.sqlDetectRowByIndexString, session);
    }
    
    @Override
    public boolean elementExists(final Object key, final Object element, final SharedSessionContractImplementor session) {
        return this.exists(key, element, this.getElementType(), this.sqlDetectRowByElementString, session);
    }
    
    private boolean exists(final Object key, final Object indexOrElement, final Type indexOrElementType, final String sql, final SharedSessionContractImplementor session) {
        try {
            final JdbcCoordinator jdbcCoordinator = session.getJdbcCoordinator();
            final PreparedStatement st = jdbcCoordinator.getStatementPreparer().prepareStatement(sql);
            try {
                this.getKeyType().nullSafeSet(st, key, 1, session);
                indexOrElementType.nullSafeSet(st, indexOrElement, this.keyColumnNames.length + 1, session);
                final ResultSet rs = jdbcCoordinator.getResultSetReturn().extract(st, sql);
                try {
                    return rs.next();
                }
                finally {
                    jdbcCoordinator.getLogicalConnection().getResourceRegistry().release(rs, st);
                }
            }
            catch (final TransientObjectException e) {
                return false;
            }
            finally {
                jdbcCoordinator.getLogicalConnection().getResourceRegistry().release(st);
                jdbcCoordinator.afterStatementExecution();
            }
        }
        catch (final SQLException sqle) {
            throw this.getSQLExceptionHelper().convert(sqle, "could not check row existence: " + MessageHelper.collectionInfoString(this, key, this.getFactory()), this.sqlSelectSizeString);
        }
    }
    
    @Override
    public Object getElementByIndex(final Object key, final Object index, final SharedSessionContractImplementor session, final Object owner) {
        if (this.isAffectedByFilters(new HashSet<ManagedMappingType>(), this.attributeMapping.getElementDescriptor(), session.getLoadQueryInfluencers(), true)) {
            return new CollectionElementLoaderByIndex(this.attributeMapping, session.getLoadQueryInfluencers(), this.factory).load(key, index, session);
        }
        return this.collectionElementLoaderByIndex.load(key, index, session);
    }
    
    @Override
    public boolean isExtraLazy() {
        return this.isExtraLazy;
    }
    
    protected Dialect getDialect() {
        return this.dialect;
    }
    
    @Override
    public int getBatchSize() {
        return this.batchSize;
    }
    
    @Override
    public boolean isBatchLoadable() {
        return this.batchSize > 1;
    }
    
    @Override
    public String getMappedByProperty() {
        return this.mappedByProperty;
    }
    
    public abstract FilterAliasGenerator getFilterAliasGenerator(final String p0);
    
    public abstract FilterAliasGenerator getFilterAliasGenerator(final TableGroup p0);
    
    @Override
    public void injectAttributeMapping(final PluralAttributeMapping attributeMapping) {
        this.attributeMapping = attributeMapping;
    }
    
    @Override
    public PluralAttributeMapping getAttributeMapping() {
        return this.attributeMapping;
    }
    
    @Override
    public void registerAffectingFetchProfile(final String fetchProfileName) {
        if (this.affectingFetchProfiles == null) {
            this.affectingFetchProfiles = new HashSet<String>();
        }
        this.affectingFetchProfiles.add(fetchProfileName);
    }
    
    @Override
    public boolean isAffectedByEnabledFetchProfiles(final LoadQueryInfluencers influencers) {
        if (this.affectingFetchProfiles != null && influencers.hasEnabledFetchProfiles()) {
            for (final String profileName : this.affectingFetchProfiles) {
                if (influencers.isFetchProfileEnabled(profileName)) {
                    return true;
                }
            }
        }
        return false;
    }
    
    @Override
    public boolean isAffectedByEnabledFilters(final LoadQueryInfluencers influencers) {
        return this.isAffectedByEnabledFilters(influencers, false);
    }
    
    @Override
    public boolean isAffectedByEnabledFilters(final LoadQueryInfluencers influencers, final boolean onlyApplyForLoadByKeyFilters) {
        if (influencers.hasEnabledFilters()) {
            final Map<String, Filter> enabledFilters = influencers.getEnabledFilters();
            return (this.filterHelper != null && this.filterHelper.isAffectedBy(enabledFilters)) || (this.manyToManyFilterHelper != null && this.manyToManyFilterHelper.isAffectedBy(enabledFilters)) || this.isKeyOrElementAffectedByFilters(new HashSet<ManagedMappingType>(), influencers, onlyApplyForLoadByKeyFilters);
        }
        return false;
    }
    
    @Override
    public boolean isAffectedByEnabledFilters(final Set<ManagedMappingType> visitedTypes, final LoadQueryInfluencers influencers, final boolean onlyApplyForLoadByKeyFilters) {
        if (influencers.hasEnabledFilters()) {
            final Map<String, Filter> enabledFilters = influencers.getEnabledFilters();
            return (this.filterHelper != null && this.filterHelper.isAffectedBy(enabledFilters)) || (this.manyToManyFilterHelper != null && this.manyToManyFilterHelper.isAffectedBy(enabledFilters)) || this.isKeyOrElementAffectedByFilters(visitedTypes, influencers, onlyApplyForLoadByKeyFilters);
        }
        return false;
    }
    
    private boolean isKeyOrElementAffectedByFilters(final Set<ManagedMappingType> visitedTypes, final LoadQueryInfluencers influencers, final boolean onlyApplyForLoadByKey) {
        return this.isAffectedByFilters(visitedTypes, this.attributeMapping.getIndexDescriptor(), influencers, onlyApplyForLoadByKey) || this.isAffectedByFilters(visitedTypes, this.attributeMapping.getElementDescriptor(), influencers, onlyApplyForLoadByKey);
    }
    
    private boolean isAffectedByFilters(final Set<ManagedMappingType> visitedTypes, final CollectionPart collectionPart, final LoadQueryInfluencers influencers, final boolean onlyApplyForLoadByKey) {
        if (collectionPart instanceof EntityCollectionPart) {
            return ((EntityCollectionPart)collectionPart).getEntityMappingType().isAffectedByEnabledFilters(visitedTypes, influencers, onlyApplyForLoadByKey);
        }
        if (collectionPart instanceof EmbeddedCollectionPart) {
            final EmbeddableMappingType type = ((EmbeddedCollectionPart)collectionPart).getEmbeddableTypeDescriptor();
            return type.isAffectedByEnabledFilters(visitedTypes, influencers, onlyApplyForLoadByKey);
        }
        return false;
    }
    
    @Override
    public boolean isAffectedByEntityGraph(final LoadQueryInfluencers influencers) {
        return false;
    }
    
    @Override
    public CollectionSemantics<?, ?> getCollectionSemantics() {
        return this.collectionSemantics;
    }
    
    @Override
    public PluralAttributeMapping getTargetPart() {
        return this.attributeMapping;
    }
    
    @Override
    public String getIdentifierTableName() {
        return this.tableMapping.getTableName();
    }
    
    @Override
    public CollectionTableMapping getCollectionTableMapping() {
        return this.tableMapping;
    }
    
    @Override
    public boolean hasPhysicalIndexColumn() {
        return this.hasIndex() && !this.indexContainsFormula;
    }
    
    @Override
    public void forEachMutableTable(final Consumer<CollectionTableMapping> consumer) {
        consumer.accept(this.tableMapping);
    }
    
    @Override
    public void forEachMutableTableReverse(final Consumer<CollectionTableMapping> consumer) {
        consumer.accept(this.tableMapping);
    }
    
    private static CollectionTableMapping buildCollectionTableMapping(final Collection collectionBootDescriptor, final String qualifiedTableName, final String[] spaces) {
        return new CollectionTableMapping(qualifiedTableName, spaces, !collectionBootDescriptor.isOneToMany(), collectionBootDescriptor.isInverse(), new TableMapping.MutationDetails(MutationType.INSERT, Expectations.createExpectation(collectionBootDescriptor.getInsertExpectation(), collectionBootDescriptor.isCustomInsertCallable()), collectionBootDescriptor.getCustomSQLInsert(), collectionBootDescriptor.isCustomInsertCallable()), new TableMapping.MutationDetails(MutationType.UPDATE, Expectations.createExpectation(collectionBootDescriptor.getUpdateExpectation(), collectionBootDescriptor.isCustomUpdateCallable()), collectionBootDescriptor.getCustomSQLUpdate(), collectionBootDescriptor.isCustomUpdateCallable()), collectionBootDescriptor.getKey().isCascadeDeleteEnabled(), new TableMapping.MutationDetails(MutationType.DELETE, (collectionBootDescriptor.isCustomDeleteAllCallable() || collectionBootDescriptor.getDeleteAllExpectation() != null) ? Expectations.createExpectation(collectionBootDescriptor.getDeleteAllExpectation(), collectionBootDescriptor.isCustomDeleteAllCallable()) : new Expectation.None(), collectionBootDescriptor.getCustomSQLDeleteAll(), collectionBootDescriptor.isCustomDeleteAllCallable()), new TableMapping.MutationDetails(MutationType.DELETE, Expectations.createExpectation(collectionBootDescriptor.getDeleteExpectation(), collectionBootDescriptor.isCustomDeleteCallable()), collectionBootDescriptor.getCustomSQLDelete(), collectionBootDescriptor.isCustomDeleteCallable()));
    }
    
    protected JdbcMutationOperation buildDeleteAllOperation(final MutatingTableReference tableReference) {
        if (this.tableMapping.getDeleteDetails().getCustomSql() != null) {
            return this.buildCustomSqlDeleteAllOperation(tableReference);
        }
        return this.buildGeneratedDeleteAllOperation(tableReference);
    }
    
    private JdbcDeleteMutation buildCustomSqlDeleteAllOperation(final MutatingTableReference tableReference) {
        final PluralAttributeMapping attributeMapping = this.getAttributeMapping();
        final ForeignKeyDescriptor keyDescriptor = attributeMapping.getKeyDescriptor();
        final ColumnValueParameterList parameterBinders = new ColumnValueParameterList(tableReference, ParameterUsage.RESTRICT, keyDescriptor.getJdbcTypeCount());
        keyDescriptor.getKeyPart().forEachSelectable(parameterBinders);
        final TableMapping tableMapping = tableReference.getTableMapping();
        return new JdbcDeleteMutation(tableMapping, this, tableMapping.getDeleteDetails().getCustomSql(), tableMapping.getDeleteDetails().isCallable(), tableMapping.getDeleteDetails().getExpectation(), parameterBinders);
    }
    
    private JdbcMutationOperation buildGeneratedDeleteAllOperation(final MutatingTableReference tableReference) {
        final RestrictedTableMutation<JdbcMutationOperation> sqlAst = this.generateDeleteAllAst(tableReference);
        final SqlAstTranslator<JdbcMutationOperation> translator = this.getFactory().getJdbcServices().getDialect().getSqlAstTranslatorFactory().buildModelMutationTranslator(sqlAst, this.getFactory());
        return translator.translate(null, MutationQueryOptions.INSTANCE);
    }
    
    public RestrictedTableMutation<JdbcMutationOperation> generateDeleteAllAst(final MutatingTableReference tableReference) {
        assert this.getAttributeMapping() != null;
        final ForeignKeyDescriptor fkDescriptor = this.getAttributeMapping().getKeyDescriptor();
        assert fkDescriptor != null;
        final int keyColumnCount = fkDescriptor.getJdbcTypeCount();
        final ColumnValueParameterList parameterBinders = new ColumnValueParameterList(tableReference, ParameterUsage.RESTRICT, keyColumnCount);
        final List<ColumnValueBinding> restrictionBindings = (List<ColumnValueBinding>)CollectionHelper.arrayList(keyColumnCount);
        this.applyKeyRestrictions(tableReference, parameterBinders, restrictionBindings);
        return (RestrictedTableMutation<JdbcMutationOperation>)new TableDeleteStandard(tableReference, (MutationTarget<?>)this, "one-shot delete for " + this.getRolePath(), restrictionBindings, Collections.emptyList(), (List<ColumnValueParameter>)parameterBinders, this.sqlWhereString);
    }
    
    protected void applyKeyRestrictions(final MutatingTableReference tableReference, final ColumnValueParameterList parameterList, final List<ColumnValueBinding> restrictionBindings) {
        final ForeignKeyDescriptor fkDescriptor = this.getAttributeMapping().getKeyDescriptor();
        assert fkDescriptor != null;
        final int keyColumnCount = fkDescriptor.getJdbcTypeCount();
        fkDescriptor.getKeyPart().forEachSelectable(parameterList);
        for (final ColumnValueParameter columnValueParameter : parameterList) {
            final ColumnReference columnReference = columnValueParameter.getColumnReference();
            restrictionBindings.add(new ColumnValueBinding(columnReference, new ColumnWriteFragment("?", columnValueParameter, columnReference.getJdbcMapping())));
        }
    }
    
    @Override
    public CollectionType getCollectionType() {
        return this.collectionType;
    }
    
    @Override
    public Type getKeyType() {
        return this.keyType;
    }
    
    @Override
    public Type getIdentifierType() {
        return this.identifierType;
    }
    
    @Override
    public Type getIndexType() {
        return this.indexType;
    }
    
    @Override
    public Type getElementType() {
        return this.elementType;
    }
    
    @Override
    public String[] getKeyColumnAliases(final String suffix) {
        return new Alias(suffix).toAliasStrings(this.keyColumnAliases);
    }
    
    @Override
    public String[] getElementColumnAliases(final String suffix) {
        return new Alias(suffix).toAliasStrings(this.elementColumnAliases);
    }
    
    @Override
    public String[] getIndexColumnAliases(final String suffix) {
        if (this.hasIndex()) {
            return new Alias(suffix).toAliasStrings(this.indexColumnAliases);
        }
        return null;
    }
    
    @Override
    public String getIdentifierColumnAlias(final String suffix) {
        if (this.collectionSemantics.getCollectionClassification() == CollectionClassification.ID_BAG) {
            return new Alias(suffix).toAliasString(this.identifierColumnAlias);
        }
        return null;
    }
}
