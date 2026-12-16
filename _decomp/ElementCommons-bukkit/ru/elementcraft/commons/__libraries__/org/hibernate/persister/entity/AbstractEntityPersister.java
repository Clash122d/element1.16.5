// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity;

import ru.elementcraft.commons.__libraries__.org.hibernate.cache.spi.entry.StructuredCacheEntry;
import ru.elementcraft.commons.__libraries__.org.hibernate.cache.spi.entry.ReferenceCacheEntryImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.cache.spi.entry.StandardCacheEntryImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.cache.spi.entry.UnstructuredCacheEntry;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreLogging;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAstProcessingState;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ModelPartContainer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.TableMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.DiscriminatorMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Component;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.ComponentType;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.Delete;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.internal.Versioning;
import ru.elementcraft.commons.__libraries__.org.hibernate.Remove;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.Bindable;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.VirtualModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.PathException;
import java.util.Locale;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.MappingModelHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.TableDetails;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.internal.EmbeddedAttributeMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.property.access.spi.PropertyAccess;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.AttributeMetadata;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Any;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.MutabilityPlan;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.internal.SimpleAttributeMetadata;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.internal.DiscriminatedAssociationAttributeMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.DependantValue;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.SelectablePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.internal.EntityVersionMappingImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.BasicValue;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Value;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.internal.BasicEntityIdentifierMappingImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.CompositeType;
import java.util.TreeMap;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.internal.ExplicitColumnDiscriminatorMappingImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.ServiceRegistry;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.mutation.spi.SqmMultiTableMutationStrategyProvider;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.internal.CompoundNaturalIdMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.internal.SimpleNaturalIdMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.RootClass;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.SoftDeletable;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.SoftDeletableModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.spi.EntityInstantiator;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.UnsupportedMappingException;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.internal.EntityRowIdMappingImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.LazyValue;
import ru.elementcraft.commons.__libraries__.org.hibernate.id.enhanced.Optimizer;
import ru.elementcraft.commons.__libraries__.org.hibernate.tuple.NonIdentifierAttribute;
import ru.elementcraft.commons.__libraries__.org.hibernate.id.OptimizableGenerator;
import ru.elementcraft.commons.__libraries__.org.hibernate.id.BulkInsertionCapableIdentifierGenerator;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.internal.ImmutableAttributeMappingList;
import ru.elementcraft.commons.__libraries__.org.hibernate.generator.internal.VersionGeneration;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.internal.MappingModelCreationProcess;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.IndexedConsumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.internal.MappingModelCreationHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Table;
import ru.elementcraft.commons.__libraries__.org.hibernate.generator.values.GeneratedValues;
import ru.elementcraft.commons.__libraries__.org.hibernate.id.Assigned;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.PersistentAttributeInterceptable;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.MergeContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.NonAggregatedIdentifierMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.ManagedEntity;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SelfDirtinessTracker;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.OptimisticLockStyle;
import ru.elementcraft.commons.__libraries__.org.hibernate.metadata.ClassMetadata;
import ru.elementcraft.commons.__libraries__.org.hibernate.id.IdentifierGenerator;
import ru.elementcraft.commons.__libraries__.org.hibernate.generator.Generator;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.EntityHolder;
import ru.elementcraft.commons.__libraries__.org.hibernate.PropertyValueException;
import ru.elementcraft.commons.__libraries__.org.hibernate.id.ForeignGenerator;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.NaturalIdResolutions;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.CachedNaturalIdValueSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.internal.StatefulPersistenceContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.cache.spi.entry.CacheEntryStructure;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ManagedMappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.graph.spi.RootGraphImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.loader.ast.spi.MultiIdLoadOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.bytecode.enhance.spi.interceptor.LazyAttributeLoadingInterceptor;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.EntityKey;
import ru.elementcraft.commons.__libraries__.org.hibernate.bytecode.enhance.spi.interceptor.BytecodeLazyAttributeInterceptor;
import ru.elementcraft.commons.__libraries__.org.hibernate.loader.ast.internal.CacheEntityLoaderHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.LoadEvent;
import ru.elementcraft.commons.__libraries__.org.hibernate.bytecode.enhance.spi.interceptor.EnhancementAsProxyLazinessInterceptor;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sql.internal.SQLQueryParser;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ast.builder.TableInsertBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ast.builder.MutationGroupBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.mutation.DeleteCoordinatorSoft;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.mutation.DeleteCoordinatorStandard;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.mutation.MergeCoordinator;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.mutation.UpdateCoordinatorNoOp;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.mutation.UpdateCoordinatorStandard;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.mutation.InsertCoordinatorStandard;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.SelectableConsumer;
import java.util.LinkedHashMap;
import ru.elementcraft.commons.__libraries__.org.hibernate.generator.values.internal.GeneratedValuesHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.generator.OnExecutionGenerator;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.internal.SqlFragmentPredicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.FilterAliasGenerator;
import ru.elementcraft.commons.__libraries__.org.hibernate.Filter;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.InFragment;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.spi.MappingMetamodelImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate.InListPredicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.SqlExpressible;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.QueryLiteral;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate.NegatedPredicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate.NullnessPredicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.internal.SoftDeleteHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.StandardTableGroup;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableGroupProducer;
import java.util.function.Supplier;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.MutationOperation;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.MutationOperationGroup;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.JdbcOperation;
import java.util.function.Consumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.stat.spi.StatisticsImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.jdbc.TooManyRowsAffectedException;
import ru.elementcraft.commons.__libraries__.org.hibernate.StaleStateException;
import ru.elementcraft.commons.__libraries__.org.hibernate.StaleObjectStateException;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.Metadata;
import ru.elementcraft.commons.__libraries__.org.hibernate.loader.ast.internal.SingleUniqueKeyEntityLoaderStandard;
import java.util.BitSet;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionImplementor;
import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.DiscriminatorConverter;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.spi.JavaTypeRegistry;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.internal.DiscriminatorTypeImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.MappedDiscriminatorConverter;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.RepresentationMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.internal.ToOneAttributeMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.DiscriminatedAssociationModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EmbeddableValuedModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.SelectableMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.QueryException;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.EventSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.LockMode;
import java.sql.ResultSet;
import java.sql.PreparedStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.spi.JdbcCoordinator;
import java.sql.SQLException;
import java.sql.Statement;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.WrapperOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.generator.EventType;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.SimpleSelect;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.Alias;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.Fetch;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.Fetchable;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.FetchableContainer;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ForeignKeyDescriptor;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.Association;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.FetchTiming;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.PluralAttributeMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.internal.ImmutableFetchList;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.select.SelectClause;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.JdbcParameterBindings;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.QueryOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.JdbcOperationQuerySelect;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.internal.SqlSelectionImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.AliasedExpression;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAliasBaseConstant;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAstCreationContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.FromClauseAccess;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.select.QueryPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.loader.ast.internal.LoaderSqlAstCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SimpleFromClauseAccessImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAliasBaseManager;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.select.QuerySpec;
import java.io.Serializable;
import ru.elementcraft.commons.__libraries__.org.hibernate.AssertionFailure;
import ru.elementcraft.commons.__libraries__.org.hibernate.JDBCException;
import ru.elementcraft.commons.__libraries__.org.hibernate.collection.spi.PersistentCollection;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.collection.CollectionPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.PersistentAttributeInterceptor;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.EntityEntry;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.PersistenceContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.cache.spi.entry.CacheEntry;
import ru.elementcraft.commons.__libraries__.org.hibernate.cache.spi.access.CachedDomainDataAccess;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.internal.CacheHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.pretty.MessageHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.LazyInitializationException;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.CollectionKey;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.internal.ManagedTypeHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Expression;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate.ComparisonPredicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.ComparisonOperator;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.ColumnReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlExpressionResolver;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate.Junction;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate.Predicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableReferenceJoin;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.NamedTableReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAstCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAliasBase;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.JdbcMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlSelection;
import java.util.function.BiConsumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.FetchParent;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityValuedModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.entity.internal.EntityResultImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResultCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableGroup;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.select.SelectStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResult;
import ru.elementcraft.commons.__libraries__.org.hibernate.loader.ast.spi.Loadable;
import ru.elementcraft.commons.__libraries__.org.hibernate.loader.ast.internal.LoaderSelectBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.LockOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.JdbcParametersList;
import ru.elementcraft.commons.__libraries__.org.hibernate.bytecode.enhance.spi.interceptor.LazyAttributeDescriptor;
import ru.elementcraft.commons.__libraries__.org.hibernate.bytecode.enhance.spi.interceptor.LazyAttributesMetadata;
import ru.elementcraft.commons.__libraries__.org.hibernate.bytecode.spi.BytecodeEnhancementMetadata;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.AttributeMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.ManyToOneType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.AssociationType;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.CacheLayout;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.EntityType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.CollectionType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.AnyType;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.ReflectHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.MappingException;
import ru.elementcraft.commons.__libraries__.org.hibernate.loader.ast.internal.MultiIdEntityLoaderStandard;
import ru.elementcraft.commons.__libraries__.org.hibernate.loader.ast.internal.MultiIdEntityLoaderArrayParam;
import ru.elementcraft.commons.__libraries__.org.hibernate.loader.ast.internal.MultiKeyLoadHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.BasicType;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Join;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.SqlStringGenerationContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.loader.ast.internal.SingleIdEntityLoaderStandardImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.loader.ast.spi.BatchLoaderFactory;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.LoadQueryInfluencers;
import ru.elementcraft.commons.__libraries__.org.hibernate.loader.ast.internal.SingleIdEntityLoaderProvidedQueryImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.named.NamedQueryMemento;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.MetadataImplementor;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.function.SqmFunctionRegistry;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.spi.TypeConfiguration;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.Dialect;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.SessionFactoryOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Subclass;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.collections.ArrayHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.bytecode.enhance.spi.interceptor.EnhancementHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.Mapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Formula;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Selectable;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Property;
import java.util.HashSet;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.Template;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.StringHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Column;
import ru.elementcraft.commons.__libraries__.org.hibernate.classic.Lifecycle;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.collections.CollectionHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.internal.ImmutableEntityEntryFactory;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.internal.MutableEntityEntryFactory;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAliasStemHelper;
import java.util.HashMap;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.spi.RuntimeModelCreationContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.spi.PersisterCreationContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.PersistentClass;
import ru.elementcraft.commons.__libraries__.org.hibernate.tuple.entity.EntityMetamodel;
import ru.elementcraft.commons.__libraries__.org.hibernate.jdbc.Expectation;
import ru.elementcraft.commons.__libraries__.org.hibernate.loader.ast.spi.SingleUniqueKeyEntityLoader;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.SingularAttributeMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.DiscriminatorType;
import java.util.concurrent.ConcurrentHashMap;
import ru.elementcraft.commons.__libraries__.org.hibernate.bytecode.spi.ReflectionOptimizer;
import ru.elementcraft.commons.__libraries__.org.hibernate.generator.BeforeExecutionGenerator;
import ru.elementcraft.commons.__libraries__.org.hibernate.property.access.spi.Setter;
import ru.elementcraft.commons.__libraries__.org.hibernate.property.access.spi.Getter;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.AttributeMappingsMap;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.AttributeMappingsList;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.SoftDeleteMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityDiscriminatorMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityRowIdMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityVersionMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.NaturalIdMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityIdentifierMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.loader.ast.internal.EntityConcreteTypeLoader;
import java.util.SortedMap;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityMappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.spi.EntityRepresentationStrategy;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.generator.values.GeneratedValuesMutationDelegate;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.internal.GeneratedValuesProcessor;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.FilterHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.cache.spi.access.NaturalIdDataAccess;
import ru.elementcraft.commons.__libraries__.org.hibernate.cache.spi.access.EntityDataAccess;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.mutation.spi.SqmMultiTableInsertStrategy;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.mutation.spi.SqmMultiTableMutationStrategy;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.mutation.DeleteCoordinator;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.mutation.UpdateCoordinator;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.mutation.InsertCoordinator;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.mutation.EntityTableMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.lock.LockingStrategy;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.collections.LockModeEnumMap;
import ru.elementcraft.commons.__libraries__.org.hibernate.loader.ast.internal.SingleIdArrayLoadPlan;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.CascadeStyle;
import ru.elementcraft.commons.__libraries__.org.hibernate.FetchMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.Type;
import java.util.List;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.org.hibernate.loader.ast.spi.MultiNaturalIdLoader;
import ru.elementcraft.commons.__libraries__.org.hibernate.loader.ast.spi.NaturalIdLoader;
import ru.elementcraft.commons.__libraries__.org.hibernate.loader.ast.spi.MultiIdEntityLoader;
import ru.elementcraft.commons.__libraries__.org.hibernate.loader.ast.spi.SingleIdEntityLoader;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.EntityEntryFactory;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.NavigableRole;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreMessageLogger;
import ru.elementcraft.commons.__libraries__.org.hibernate.Internal;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.profile.internal.FetchProfileAffectee;
import ru.elementcraft.commons.__libraries__.org.hibernate.id.PostInsertIdentityPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.bytecode.enhance.spi.LazyPropertyInitializer;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.mutation.EntityMutationTarget;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.internal.InFlightEntityMappingType;

@Internal
public abstract class AbstractEntityPersister implements InFlightEntityMappingType, EntityMutationTarget, LazyPropertyInitializer, PostInsertIdentityPersister, FetchProfileAffectee, DeprecatedEntityStuff
{
    private static final CoreMessageLogger LOG;
    public static final String ENTITY_CLASS = "class";
    public static final String VERSION_COLUMN_ALIAS = "version_";
    private final NavigableRole navigableRole;
    private final SessionFactoryImplementor factory;
    private final EntityEntryFactory entityEntryFactory;
    private final String sqlAliasStem;
    private SingleIdEntityLoader<?> singleIdLoader;
    private MultiIdEntityLoader<?> multiIdLoader;
    private NaturalIdLoader<?> naturalIdLoader;
    private MultiNaturalIdLoader<?> multiNaturalIdLoader;
    private final String[] rootTableKeyColumnNames;
    private final String[] rootTableKeyColumnReaders;
    private final String[] rootTableKeyColumnReaderTemplates;
    private final String[] identifierAliases;
    private final int identifierColumnSpan;
    private final String versionColumnName;
    private final boolean hasFormulaProperties;
    protected final int batchSize;
    private final boolean hasSubselectLoadableCollections;
    private final boolean hasPartitionedSelectionMapping;
    private final boolean hasCollectionNotReferencingPK;
    protected final String rowIdName;
    private final String sqlWhereStringTableExpression;
    private final String sqlWhereStringTemplate;
    private final int[] propertyColumnSpans;
    private final String[][] propertyColumnAliases;
    private final String[][] propertyColumnNames;
    private final String[][] propertyColumnFormulaTemplates;
    private final String[][] propertyColumnWriters;
    private final boolean[][] propertyColumnUpdateable;
    private final boolean[][] propertyColumnInsertable;
    private final Set<String> sharedColumnNames;
    private final List<Integer> lobProperties;
    private final String[] lazyPropertyNames;
    private final int[] lazyPropertyNumbers;
    private final Type[] lazyPropertyTypes;
    private final String[][] lazyPropertyColumnAliases;
    private final Set<String> nonLazyPropertyNames;
    private final String[] subclassPropertyNameClosure;
    private final Type[] subclassPropertyTypeClosure;
    private final String[][] subclassPropertyFormulaTemplateClosure;
    private final String[][] subclassPropertyColumnNameClosure;
    private final String[][] subclassPropertyColumnReaderClosure;
    private final String[][] subclassPropertyColumnReaderTemplateClosure;
    private final FetchMode[] subclassPropertyFetchModeClosure;
    private final boolean[] subclassPropertyNullabilityClosure;
    private final boolean[] propertyDefinedOnSubclass;
    private final CascadeStyle[] subclassPropertyCascadeStyleClosure;
    private Map<String, SingleIdArrayLoadPlan> lazyLoadPlanByFetchGroup;
    private final LockModeEnumMap<LockingStrategy> lockers;
    private String sqlVersionSelectString;
    private EntityTableMapping[] tableMappings;
    private InsertCoordinator insertCoordinator;
    private UpdateCoordinator updateCoordinator;
    private DeleteCoordinator deleteCoordinator;
    private UpdateCoordinator mergeCoordinator;
    private SqmMultiTableMutationStrategy sqmMultiTableMutationStrategy;
    private SqmMultiTableInsertStrategy sqmMultiTableInsertStrategy;
    private final EntityDataAccess cacheAccessStrategy;
    private final NaturalIdDataAccess naturalIdRegionAccessStrategy;
    private final CacheEntryHelper cacheEntryHelper;
    private final boolean canReadFromCache;
    private final boolean canWriteToCache;
    private final boolean invalidateCache;
    private final boolean isLazyPropertiesCacheable;
    private final boolean useReferenceCacheEntries;
    private final boolean useShallowQueryCacheLayout;
    private final boolean storeDiscriminatorInShallowQueryCacheLayout;
    private final FilterHelper filterHelper;
    private volatile Set<String> affectingFetchProfileNames;
    protected List<? extends ModelPart> insertGeneratedProperties;
    protected List<? extends ModelPart> updateGeneratedProperties;
    private GeneratedValuesProcessor insertGeneratedValuesProcessor;
    private GeneratedValuesProcessor updateGeneratedValuesProcessor;
    private GeneratedValuesMutationDelegate insertDelegate;
    private GeneratedValuesMutationDelegate updateDelegate;
    private String identitySelectString;
    private boolean[] tableHasColumns;
    private final Map<String, String[]> subclassPropertyColumnNames;
    private final JavaType<?> javaType;
    private final EntityRepresentationStrategy representationStrategy;
    private EntityMappingType superMappingType;
    private SortedMap<String, EntityMappingType> subclassMappingTypes;
    private final boolean concreteProxy;
    private EntityConcreteTypeLoader concreteTypeLoader;
    private EntityIdentifierMapping identifierMapping;
    private NaturalIdMapping naturalIdMapping;
    private EntityVersionMapping versionMapping;
    private EntityRowIdMapping rowIdMapping;
    private EntityDiscriminatorMapping discriminatorMapping;
    private SoftDeleteMapping softDeleteMapping;
    private AttributeMappingsList attributeMappings;
    protected AttributeMappingsMap declaredAttributeMappings;
    protected AttributeMappingsList staticFetchableList;
    private Getter[] getterCache;
    private Setter[] setterCache;
    private final String queryLoaderName;
    private BeforeExecutionGenerator versionGenerator;
    protected ReflectionOptimizer.AccessOptimizer accessOptimizer;
    protected final String[] fullDiscriminatorSQLValues;
    private final Object[] fullDiscriminatorValues;
    protected final BasicEntityPropertyMapping propertyMapping;
    private final boolean implementsLifecycle;
    private List<UniqueKeyEntry> uniqueKeyEntries;
    private ConcurrentHashMap<String, SingleIdArrayLoadPlan> nonLazyPropertyLoadPlansByName;
    private static final String DISCRIMINATOR_ALIAS = "clazz_";
    private DiscriminatorType discriminatorType;
    private Map<SingularAttributeMapping, SingleUniqueKeyEntityLoader<?>> uniqueKeyLoadersNew;
    @Deprecated
    protected Expectation[] insertExpectations;
    @Deprecated
    protected Expectation[] updateExpectations;
    @Deprecated
    protected Expectation[] deleteExpectations;
    @Deprecated
    protected boolean[] insertCallable;
    @Deprecated
    protected boolean[] updateCallable;
    @Deprecated
    protected boolean[] deleteCallable;
    @Deprecated
    protected String[] customSQLInsert;
    @Deprecated
    protected String[] customSQLUpdate;
    @Deprecated
    protected String[] customSQLDelete;
    @Deprecated
    private final EntityMetamodel entityMetamodel;
    @Deprecated
    private final String[] subclassColumnAliasClosure;
    @Deprecated
    private final String[] subclassFormulaAliasClosure;
    @Deprecated
    private final Map<String, String[]> subclassPropertyAliases;
    static final /* synthetic */ boolean $assertionsDisabled;
    
    @Deprecated(since = "6.0")
    public AbstractEntityPersister(final PersistentClass persistentClass, final EntityDataAccess cacheAccessStrategy, final NaturalIdDataAccess naturalIdRegionAccessStrategy, final PersisterCreationContext creationContext) throws HibernateException {
        this(persistentClass, cacheAccessStrategy, naturalIdRegionAccessStrategy, (RuntimeModelCreationContext)creationContext);
    }
    
    public AbstractEntityPersister(final PersistentClass persistentClass, final EntityDataAccess cacheAccessStrategy, final NaturalIdDataAccess naturalIdRegionAccessStrategy, final RuntimeModelCreationContext creationContext) throws HibernateException {
        this.lockers = new LockModeEnumMap<LockingStrategy>();
        this.subclassPropertyColumnNames = new HashMap<String, String[]>();
        this.declaredAttributeMappings = AttributeMappingsMap.builder().build();
        this.uniqueKeyEntries = null;
        this.subclassPropertyAliases = new HashMap<String, String[]>();
        this.factory = creationContext.getSessionFactory();
        this.sqlAliasStem = SqlAliasStemHelper.INSTANCE.generateStemFromEntityName(persistentClass.getEntityName());
        this.navigableRole = new NavigableRole(persistentClass.getEntityName());
        final SessionFactoryOptions sessionFactoryOptions = creationContext.getSessionFactoryOptions();
        if (sessionFactoryOptions.isSecondLevelCacheEnabled()) {
            this.cacheAccessStrategy = cacheAccessStrategy;
            this.naturalIdRegionAccessStrategy = naturalIdRegionAccessStrategy;
            this.canWriteToCache = this.determineCanWriteToCache(persistentClass, cacheAccessStrategy);
            this.canReadFromCache = this.determineCanReadFromCache(persistentClass, cacheAccessStrategy);
            this.isLazyPropertiesCacheable = persistentClass.getRootClass().isLazyPropertiesCacheable();
        }
        else {
            this.cacheAccessStrategy = null;
            this.naturalIdRegionAccessStrategy = null;
            this.canWriteToCache = false;
            this.canReadFromCache = false;
            this.isLazyPropertiesCacheable = true;
        }
        this.entityMetamodel = new EntityMetamodel(persistentClass, this, creationContext);
        this.entityEntryFactory = (this.entityMetamodel.isMutable() ? MutableEntityEntryFactory.INSTANCE : ImmutableEntityEntryFactory.INSTANCE);
        this.filterHelper = (CollectionHelper.isNotEmpty(persistentClass.getFilters()) ? new FilterHelper(persistentClass.getFilters(), getEntityNameByTableNameMap(persistentClass, this.factory.getSqlStringGenerationContext()), this.factory) : null);
        this.representationStrategy = creationContext.getBootstrapContext().getRepresentationStrategySelector().resolveStrategy(persistentClass, this, creationContext);
        this.javaType = this.representationStrategy.getLoadJavaType();
        assert this.javaType != null;
        this.implementsLifecycle = Lifecycle.class.isAssignableFrom(this.javaType.getJavaTypeClass());
        this.concreteProxy = (this.isPolymorphic() && (this.getBytecodeEnhancementMetadata().isEnhancedForLazyLoading() || this.hasProxy()) && persistentClass.isConcreteProxy());
        final Dialect dialect = creationContext.getDialect();
        this.batchSize = ((persistentClass.getBatchSize() < 0) ? this.factory.getSessionFactoryOptions().getDefaultBatchFetchSize() : persistentClass.getBatchSize());
        this.hasSubselectLoadableCollections = persistentClass.hasSubselectLoadableCollections();
        this.hasPartitionedSelectionMapping = persistentClass.hasPartitionedSelectionMapping();
        this.hasCollectionNotReferencingPK = persistentClass.hasCollectionNotReferencingPK();
        this.propertyMapping = new BasicEntityPropertyMapping(this);
        this.identifierColumnSpan = persistentClass.getIdentifier().getColumnSpan();
        this.rootTableKeyColumnNames = new String[this.identifierColumnSpan];
        this.rootTableKeyColumnReaders = new String[this.identifierColumnSpan];
        this.rootTableKeyColumnReaderTemplates = new String[this.identifierColumnSpan];
        this.identifierAliases = new String[this.identifierColumnSpan];
        final String rowId = persistentClass.getRootTable().getRowId();
        this.rowIdName = ((rowId == null) ? null : dialect.rowId(rowId));
        this.queryLoaderName = persistentClass.getLoaderName();
        final TypeConfiguration typeConfiguration = creationContext.getTypeConfiguration();
        final SqmFunctionRegistry functionRegistry = creationContext.getFunctionRegistry();
        final List<Column> columns = persistentClass.getIdentifier().getColumns();
        for (int i = 0; i < columns.size(); ++i) {
            final Column column = columns.get(i);
            this.rootTableKeyColumnNames[i] = column.getQuotedName(dialect);
            this.rootTableKeyColumnReaders[i] = column.getReadExpr(dialect);
            this.rootTableKeyColumnReaderTemplates[i] = column.getTemplate(dialect, typeConfiguration, functionRegistry);
            this.identifierAliases[i] = column.getAlias(dialect, persistentClass.getRootTable());
        }
        this.versionColumnName = (persistentClass.isVersioned() ? persistentClass.getVersion().getColumns().get(0).getQuotedName(dialect) : null);
        if (StringHelper.isEmpty(persistentClass.getWhere())) {
            this.sqlWhereStringTableExpression = null;
            this.sqlWhereStringTemplate = null;
        }
        else {
            PersistentClass containingClass;
            PersistentClass superclass;
            for (containingClass = persistentClass; containingClass.getSuperclass() != null; containingClass = superclass) {
                superclass = containingClass.getSuperclass();
                if (!Objects.equals(persistentClass.getWhere(), superclass.getWhere())) {
                    break;
                }
            }
            this.sqlWhereStringTableExpression = this.determineTableName(containingClass.getTable());
            this.sqlWhereStringTemplate = Template.renderWhereStringTemplate("(" + persistentClass.getWhere(), dialect, typeConfiguration, functionRegistry);
        }
        final int hydrateSpan = this.entityMetamodel.getPropertySpan();
        this.propertyColumnSpans = new int[hydrateSpan];
        this.propertyColumnAliases = new String[hydrateSpan][];
        this.propertyColumnNames = new String[hydrateSpan][];
        this.propertyColumnFormulaTemplates = new String[hydrateSpan][];
        this.propertyColumnWriters = new String[hydrateSpan][];
        this.propertyColumnUpdateable = new boolean[hydrateSpan][];
        this.propertyColumnInsertable = new boolean[hydrateSpan][];
        this.sharedColumnNames = new HashSet<String>();
        this.nonLazyPropertyNames = new HashSet<String>();
        final HashSet<Property> thisClassProperties = new HashSet<Property>();
        final ArrayList<String> lazyNames = new ArrayList<String>();
        final ArrayList<Integer> lazyNumbers = new ArrayList<Integer>();
        final ArrayList<Type> lazyTypes = new ArrayList<Type>();
        final ArrayList<String[]> lazyColAliases = new ArrayList<String[]>();
        final ArrayList<Integer> lobPropertiesLocalCollector = new ArrayList<Integer>();
        final List<Property> propertyClosure = persistentClass.getPropertyClosure();
        boolean foundFormula = false;
        for (int j = 0; j < propertyClosure.size(); ++j) {
            final Property prop = propertyClosure.get(j);
            thisClassProperties.add(prop);
            final int span = prop.getColumnSpan();
            this.propertyColumnSpans[j] = span;
            final String[] colNames = new String[span];
            final String[] colAliases = new String[span];
            final String[] colWriters = new String[span];
            final String[] formulaTemplates = new String[span];
            final List<Selectable> selectables = prop.getSelectables();
            for (int k = 0; k < selectables.size(); ++k) {
                final Selectable selectable = selectables.get(k);
                colAliases[k] = selectable.getAlias(dialect, prop.getValue().getTable());
                if (selectable.isFormula()) {
                    foundFormula = true;
                    final Formula formula = (Formula)selectable;
                    formula.setFormula(this.substituteBrackets(formula.getFormula()));
                    formulaTemplates[k] = selectable.getTemplate(dialect, typeConfiguration, functionRegistry);
                }
                else {
                    final Column column2 = (Column)selectable;
                    colNames[k] = column2.getQuotedName(dialect);
                    colWriters[k] = column2.getWriteExpr(prop.getValue().getSelectableType(creationContext.getMetadata(), k), dialect);
                }
            }
            this.propertyColumnNames[j] = colNames;
            this.propertyColumnFormulaTemplates[j] = formulaTemplates;
            this.propertyColumnWriters[j] = colWriters;
            this.propertyColumnAliases[j] = colAliases;
            final boolean lazy = !EnhancementHelper.includeInBaseFetchGroup(prop, this.entityMetamodel.isInstrumented(), entityName -> {
                final PersistentClass entityBinding = creationContext.getMetadata().getEntityBinding(entityName);
                if (!AbstractEntityPersister.$assertionsDisabled && entityBinding == null) {
                    throw new AssertionError();
                }
                else {
                    return entityBinding.hasSubclasses();
                }
            }, sessionFactoryOptions.isCollectionsInDefaultFetchGroupEnabled());
            if (lazy) {
                lazyNames.add(prop.getName());
                lazyNumbers.add(j);
                lazyTypes.add(prop.getValue().getType());
                lazyColAliases.add(colAliases);
            }
            else {
                this.nonLazyPropertyNames.add(prop.getName());
            }
            this.propertyColumnUpdateable[j] = prop.getValue().getColumnUpdateability();
            this.propertyColumnInsertable[j] = prop.getValue().getColumnInsertability();
            if (prop.isLob() && dialect.forceLobAsLastValue()) {
                lobPropertiesLocalCollector.add(j);
            }
        }
        this.lobProperties = CollectionHelper.toSmallList(lobPropertiesLocalCollector);
        this.hasFormulaProperties = foundFormula;
        this.lazyPropertyColumnAliases = ArrayHelper.to2DStringArray(lazyColAliases);
        this.lazyPropertyNames = ArrayHelper.toStringArray(lazyNames);
        this.lazyPropertyNumbers = ArrayHelper.toIntArray(lazyNumbers);
        this.lazyPropertyTypes = ArrayHelper.toTypeArray(lazyTypes);
        final ArrayList<String> aliases = new ArrayList<String>();
        final ArrayList<String> formulaAliases = new ArrayList<String>();
        final ArrayList<Type> types = new ArrayList<Type>();
        final ArrayList<String> names = new ArrayList<String>();
        final ArrayList<String[]> templates = new ArrayList<String[]>();
        final ArrayList<String[]> propColumns = new ArrayList<String[]>();
        final ArrayList<String[]> propColumnReaders = new ArrayList<String[]>();
        final ArrayList<String[]> propColumnReaderTemplates = new ArrayList<String[]>();
        final ArrayList<FetchMode> joinedFetchesList = new ArrayList<FetchMode>();
        final ArrayList<CascadeStyle> cascades = new ArrayList<CascadeStyle>();
        final ArrayList<Boolean> definedBySubclass = new ArrayList<Boolean>();
        final ArrayList<Boolean> propNullables = new ArrayList<Boolean>();
        if (persistentClass.hasSubclasses()) {
            for (final Selectable selectable2 : persistentClass.getIdentifier().getSelectables()) {
                if (!selectable2.isFormula()) {
                    this.sharedColumnNames.add(((Column)selectable2).getQuotedName(dialect));
                }
            }
        }
        for (final Property prop2 : persistentClass.getSubclassPropertyClosure()) {
            names.add(prop2.getName());
            types.add(prop2.getType());
            final boolean isDefinedBySubclass = !thisClassProperties.contains(prop2);
            definedBySubclass.add(isDefinedBySubclass);
            propNullables.add(prop2.isOptional() || isDefinedBySubclass);
            final String[] cols = new String[prop2.getColumnSpan()];
            final String[] readers = new String[prop2.getColumnSpan()];
            final String[] readerTemplates = new String[prop2.getColumnSpan()];
            final String[] forms = new String[prop2.getColumnSpan()];
            final List<Selectable> selectables2 = prop2.getSelectables();
            for (int l = 0; l < selectables2.size(); ++l) {
                final Selectable selectable3 = selectables2.get(l);
                if (selectable3.isFormula()) {
                    final String template = selectable3.getTemplate(dialect, typeConfiguration, functionRegistry);
                    forms[l] = template;
                    final String formulaAlias = selectable3.getAlias(dialect);
                    if (prop2.isSelectable() && !formulaAliases.contains(formulaAlias)) {
                        formulaAliases.add(formulaAlias);
                    }
                }
                else {
                    final Column column3 = (Column)selectable3;
                    final String colName = column3.getQuotedName(dialect);
                    cols[l] = colName;
                    final String columnAlias = selectable3.getAlias(dialect, prop2.getValue().getTable());
                    if (prop2.isSelectable() && !aliases.contains(columnAlias)) {
                        aliases.add(columnAlias);
                    }
                    readers[l] = column3.getReadExpr(dialect);
                    readerTemplates[l] = column3.getTemplate(dialect, typeConfiguration, functionRegistry);
                    if ((isDefinedBySubclass && persistentClass.isDefinedOnMultipleSubclasses(column3)) || (!isDefinedBySubclass && persistentClass.hasSubclasses())) {
                        this.sharedColumnNames.add(colName);
                    }
                }
            }
            propColumns.add(cols);
            propColumnReaders.add(readers);
            propColumnReaderTemplates.add(readerTemplates);
            templates.add(forms);
            joinedFetchesList.add(prop2.getValue().getFetchMode());
            cascades.add(prop2.getCascadeStyle());
        }
        this.subclassColumnAliasClosure = ArrayHelper.toStringArray(aliases);
        this.subclassFormulaAliasClosure = ArrayHelper.toStringArray(formulaAliases);
        this.subclassPropertyNameClosure = ArrayHelper.toStringArray(names);
        this.subclassPropertyTypeClosure = ArrayHelper.toTypeArray(types);
        this.subclassPropertyNullabilityClosure = ArrayHelper.toBooleanArray(propNullables);
        this.subclassPropertyFormulaTemplateClosure = ArrayHelper.to2DStringArray(templates);
        this.subclassPropertyColumnNameClosure = ArrayHelper.to2DStringArray(propColumns);
        this.subclassPropertyColumnReaderClosure = ArrayHelper.to2DStringArray(propColumnReaders);
        this.subclassPropertyColumnReaderTemplateClosure = ArrayHelper.to2DStringArray(propColumnReaderTemplates);
        this.subclassPropertyCascadeStyleClosure = new CascadeStyle[cascades.size()];
        int m = 0;
        for (final CascadeStyle cascade : cascades) {
            this.subclassPropertyCascadeStyleClosure[m++] = cascade;
        }
        this.subclassPropertyFetchModeClosure = new FetchMode[joinedFetchesList.size()];
        m = 0;
        for (final FetchMode fetchMode : joinedFetchesList) {
            this.subclassPropertyFetchModeClosure[m++] = fetchMode;
        }
        this.propertyDefinedOnSubclass = ArrayHelper.toBooleanArray(definedBySubclass);
        this.useReferenceCacheEntries = this.shouldUseReferenceCacheEntries(creationContext.getSessionFactoryOptions());
        this.useShallowQueryCacheLayout = this.shouldUseShallowCacheLayout(persistentClass.getQueryCacheLayout(), creationContext.getSessionFactoryOptions());
        this.storeDiscriminatorInShallowQueryCacheLayout = this.shouldStoreDiscriminatorInShallowQueryCacheLayout(persistentClass.getQueryCacheLayout(), creationContext.getSessionFactoryOptions());
        this.cacheEntryHelper = this.buildCacheEntryHelper(creationContext.getSessionFactoryOptions());
        this.invalidateCache = (sessionFactoryOptions.isSecondLevelCacheEnabled() && this.canWriteToCache && this.shouldInvalidateCache(persistentClass, creationContext));
        final List<Object> values = new ArrayList<Object>();
        final List<String> sqlValues = new ArrayList<String>();
        if (persistentClass.isPolymorphic() && persistentClass.getDiscriminator() != null) {
            if (!this.getEntityMetamodel().isAbstract()) {
                values.add(DiscriminatorHelper.getDiscriminatorValue(persistentClass));
                sqlValues.add(DiscriminatorHelper.getDiscriminatorSQLValue(persistentClass, dialect));
            }
            final List<Subclass> subclasses = persistentClass.getSubclasses();
            for (int k2 = 0; k2 < subclasses.size(); ++k2) {
                final Subclass subclass = subclasses.get(k2);
                if (!isAbstract(subclass)) {
                    values.add(DiscriminatorHelper.getDiscriminatorValue(subclass));
                    sqlValues.add(DiscriminatorHelper.getDiscriminatorSQLValue(subclass, dialect));
                }
            }
        }
        this.fullDiscriminatorSQLValues = ArrayHelper.toStringArray(sqlValues);
        this.fullDiscriminatorValues = ArrayHelper.toObjectArray(values);
        if (this.hasNamedQueryLoader()) {
            this.getNamedQueryMemento(creationContext.getBootModel());
        }
    }
    
    private NamedQueryMemento getNamedQueryMemento(final MetadataImplementor bootModel) {
        final NamedQueryMemento memento = this.factory.getQueryEngine().getNamedObjectRepository().resolve(this.factory, bootModel, this.queryLoaderName);
        if (memento == null) {
            throw new IllegalArgumentException("Could not resolve named query '" + this.queryLoaderName + "' for loading entity '" + this.getEntityName());
        }
        return memento;
    }
    
    protected SingleIdEntityLoader<?> buildSingleIdEntityLoader() {
        if (this.hasNamedQueryLoader()) {
            final NamedQueryMemento memento = this.getNamedQueryMemento(null);
            return new SingleIdEntityLoaderProvidedQueryImpl<Object>(this, memento);
        }
        return this.buildSingleIdEntityLoader(new LoadQueryInfluencers(this.factory));
    }
    
    private SingleIdEntityLoader<?> buildSingleIdEntityLoader(final LoadQueryInfluencers loadQueryInfluencers) {
        if (loadQueryInfluencers.effectivelyBatchLoadable(this)) {
            final int batchSize = loadQueryInfluencers.effectiveBatchSize(this);
            return this.factory.getServiceRegistry().requireService(BatchLoaderFactory.class).createEntityBatchLoader(batchSize, this, loadQueryInfluencers);
        }
        return new SingleIdEntityLoaderStandardImpl<Object>(this, loadQueryInfluencers);
    }
    
    public static Map<String, String> getEntityNameByTableNameMap(final PersistentClass persistentClass, final SqlStringGenerationContext stringGenerationContext) {
        final Map<String, String> entityNameByTableNameMap = new HashMap<String, String>();
        for (PersistentClass superType = persistentClass.getSuperPersistentClass(); superType != null; superType = superType.getSuperPersistentClass()) {
            entityNameByTableNameMap.put(superType.getTable().getQualifiedName(stringGenerationContext), superType.getEntityName());
            for (final Join join : superType.getJoins()) {
                entityNameByTableNameMap.put(join.getTable().getQualifiedName(stringGenerationContext), superType.getEntityName());
            }
        }
        for (final PersistentClass subclass : persistentClass.getSubclassClosure()) {
            entityNameByTableNameMap.put(subclass.getTable().getQualifiedName(stringGenerationContext), subclass.getEntityName());
            for (final Join join2 : subclass.getJoins()) {
                entityNameByTableNameMap.put(join2.getTable().getQualifiedName(stringGenerationContext), subclass.getEntityName());
            }
        }
        return entityNameByTableNameMap;
    }
    
    protected MultiIdEntityLoader<Object> buildMultiIdLoader() {
        if (this.getIdentifierType() instanceof BasicType && MultiKeyLoadHelper.supportsSqlArrayType(this.factory.getJdbcServices().getDialect())) {
            return new MultiIdEntityLoaderArrayParam<Object>(this, this.factory);
        }
        return new MultiIdEntityLoaderStandard<Object>(this, this.identifierColumnSpan, this.factory);
    }
    
    private String getIdentitySelectString(final Dialect dialect) {
        try {
            return dialect.getIdentityColumnSupport().getIdentitySelectString(this.getTableName(0), this.getKeyColumns(0)[0], ((BasicType)this.getIdentifierType()).getJdbcType().getDdlTypeCode());
        }
        catch (final MappingException ex) {
            return null;
        }
    }
    
    static boolean isAbstract(final PersistentClass subclass) {
        final Boolean knownAbstract = subclass.isAbstract();
        return (knownAbstract == null) ? (subclass.hasPojoRepresentation() && ReflectHelper.isAbstractClass(subclass.getMappedClass())) : knownAbstract;
    }
    
    private boolean shouldUseReferenceCacheEntries(final SessionFactoryOptions options) {
        if (!options.isDirectReferenceCacheEntriesEnabled()) {
            return false;
        }
        if (this.entityMetamodel.isMutable()) {
            return false;
        }
        for (final Type type : this.getSubclassPropertyTypeClosure()) {
            if (type instanceof AnyType || type instanceof CollectionType || type instanceof EntityType) {
                return false;
            }
        }
        return true;
    }
    
    private boolean shouldUseShallowCacheLayout(final CacheLayout entityQueryCacheLayout, final SessionFactoryOptions options) {
        CacheLayout queryCacheLayout;
        if (entityQueryCacheLayout == null) {
            queryCacheLayout = options.getQueryCacheLayout();
        }
        else {
            queryCacheLayout = entityQueryCacheLayout;
        }
        return queryCacheLayout == CacheLayout.SHALLOW || queryCacheLayout == CacheLayout.SHALLOW_WITH_DISCRIMINATOR || (queryCacheLayout == CacheLayout.AUTO && (this.canUseReferenceCacheEntries() || this.canReadFromCache()));
    }
    
    private boolean shouldStoreDiscriminatorInShallowQueryCacheLayout(final CacheLayout entityQueryCacheLayout, final SessionFactoryOptions options) {
        CacheLayout queryCacheLayout;
        if (entityQueryCacheLayout == null) {
            queryCacheLayout = options.getQueryCacheLayout();
        }
        else {
            queryCacheLayout = entityQueryCacheLayout;
        }
        return queryCacheLayout == CacheLayout.SHALLOW_WITH_DISCRIMINATOR;
    }
    
    @Override
    public abstract String getSubclassTableName(final int p0);
    
    protected abstract String[] getSubclassTableNames();
    
    protected abstract String[] getSubclassTableKeyColumns(final int p0);
    
    protected abstract boolean isClassOrSuperclassTable(final int p0);
    
    protected boolean isClassOrSuperclassJoin(final int j) {
        return this.isClassOrSuperclassTable(j);
    }
    
    public abstract int getSubclassTableSpan();
    
    public abstract int getTableSpan();
    
    public abstract boolean hasDuplicateTables();
    
    @Deprecated(since = "6.2")
    public abstract String getTableName(final int p0);
    
    public abstract String[] getKeyColumns(final int p0);
    
    public abstract boolean isPropertyOfTable(final int p0, final int p1);
    
    protected abstract int[] getPropertyTableNumbers();
    
    protected abstract int getSubclassPropertyTableNumber(final int p0);
    
    @Override
    public String getDiscriminatorColumnName() {
        return "clazz_";
    }
    
    public String getDiscriminatorColumnReaders() {
        return "clazz_";
    }
    
    public String getDiscriminatorColumnReaderTemplate() {
        return (this.getSubclassEntityNames().size() == 1) ? this.getDiscriminatorSQLValue() : "$PlaceHolder$.clazz_";
    }
    
    public String getDiscriminatorFormulaTemplate() {
        return null;
    }
    
    public boolean isInverseTable(final int j) {
        return false;
    }
    
    public boolean isNullableTable(final int j) {
        return false;
    }
    
    protected boolean isNullableSubclassTable(final int j) {
        return false;
    }
    
    @Override
    public boolean isSubclassEntityName(final String entityName) {
        return this.entityMetamodel.getSubclassEntityNames().contains(entityName);
    }
    
    public boolean isSharedColumn(final String columnExpression) {
        return this.sharedColumnNames.contains(columnExpression);
    }
    
    protected boolean[] getTableHasColumns() {
        return this.tableHasColumns;
    }
    
    @Override
    public String[] getRootTableKeyColumnNames() {
        return this.rootTableKeyColumnNames;
    }
    
    SingleIdArrayLoadPlan getSQLLazySelectLoadPlan(final String fetchGroup) {
        return this.lazyLoadPlanByFetchGroup.get(fetchGroup);
    }
    
    @Override
    public InsertCoordinator getInsertCoordinator() {
        return this.insertCoordinator;
    }
    
    @Override
    public UpdateCoordinator getUpdateCoordinator() {
        return this.updateCoordinator;
    }
    
    @Override
    public DeleteCoordinator getDeleteCoordinator() {
        return this.deleteCoordinator;
    }
    
    @Override
    public UpdateCoordinator getMergeCoordinator() {
        return this.mergeCoordinator;
    }
    
    public String getVersionSelectString() {
        return this.sqlVersionSelectString;
    }
    
    @Internal
    public GeneratedValuesProcessor getInsertGeneratedValuesProcessor() {
        return this.insertGeneratedValuesProcessor;
    }
    
    @Internal
    public GeneratedValuesProcessor getUpdateGeneratedValuesProcessor() {
        return this.updateGeneratedValuesProcessor;
    }
    
    @Override
    public boolean hasRowId() {
        return this.rowIdName != null;
    }
    
    public boolean[][] getPropertyColumnUpdateable() {
        return this.propertyColumnUpdateable;
    }
    
    public boolean[][] getPropertyColumnInsertable() {
        return this.propertyColumnInsertable;
    }
    
    public String[] getTableNames() {
        final String[] tableNames = new String[this.getTableSpan()];
        for (int i = 0; i < tableNames.length; ++i) {
            tableNames[i] = this.getTableName(i);
        }
        return tableNames;
    }
    
    private boolean shouldInvalidateCache(final PersistentClass persistentClass, final RuntimeModelCreationContext creationContext) {
        return this.hasFormulaProperties() || (!this.isVersioned() && (this.entityMetamodel.isDynamicUpdate() || (!this.isCacheComplianceEnabled(creationContext) && persistentClass.getJoinClosureSpan() >= 1)));
    }
    
    private boolean isCacheComplianceEnabled(final RuntimeModelCreationContext creationContext) {
        return creationContext.getSessionFactoryOptions().getJpaCompliance().isJpaCacheComplianceEnabled();
    }
    
    private boolean determineCanWriteToCache(final PersistentClass persistentClass, final EntityDataAccess cacheAccessStrategy) {
        return cacheAccessStrategy != null && persistentClass.isCached();
    }
    
    private boolean determineCanReadFromCache(final PersistentClass persistentClass, final EntityDataAccess cacheAccessStrategy) {
        if (cacheAccessStrategy == null) {
            return false;
        }
        if (persistentClass.isCached()) {
            return true;
        }
        for (final Subclass subclass : persistentClass.getSubclasses()) {
            if (subclass.isCached()) {
                return true;
            }
        }
        return false;
    }
    
    protected CacheEntryHelper buildCacheEntryHelper(final SessionFactoryOptions options) {
        if (this.cacheAccessStrategy == null) {
            return NoopCacheEntryHelper.INSTANCE;
        }
        if (this.canUseReferenceCacheEntries()) {
            this.entityMetamodel.setLazy(false);
            return new ReferenceCacheEntryHelper(this);
        }
        return options.isStructuredCacheEntriesEnabled() ? new StructuredCacheEntryHelper(this) : new StandardCacheEntryHelper(this);
    }
    
    @Override
    public boolean canUseReferenceCacheEntries() {
        return this.useReferenceCacheEntries;
    }
    
    @Override
    public boolean useShallowQueryCacheLayout() {
        return this.useShallowQueryCacheLayout;
    }
    
    @Override
    public boolean storeDiscriminatorInShallowQueryCacheLayout() {
        return this.storeDiscriminatorInShallowQueryCacheLayout;
    }
    
    @Override
    public boolean hasFilterForLoadByKey() {
        if (this.filterHelper != null) {
            for (final String filterName : this.filterHelper.getFilterNames()) {
                if (this.factory.getFilterDefinition(filterName).isAppliedToLoadByKey()) {
                    return true;
                }
            }
        }
        return false;
    }
    
    @Override
    public Iterable<UniqueKeyEntry> uniqueKeyEntries() {
        if (this.uniqueKeyEntries == null) {
            this.uniqueKeyEntries = initUniqueKeyEntries(this);
        }
        return this.uniqueKeyEntries;
    }
    
    private static List<UniqueKeyEntry> initUniqueKeyEntries(final AbstractEntityPersister aep) {
        final ArrayList<UniqueKeyEntry> uniqueKeys = new ArrayList<UniqueKeyEntry>();
        for (final Type propertyType : aep.getPropertyTypes()) {
            if (propertyType instanceof AssociationType) {
                final AssociationType associationType = (AssociationType)propertyType;
                final String ukName = associationType.getLHSPropertyName();
                if (ukName != null) {
                    final AttributeMapping attributeMapping = aep.findAttributeMapping(ukName);
                    if (attributeMapping != null) {
                        final int index = attributeMapping.getStateArrayPosition();
                        final Type type = aep.getPropertyTypes()[index];
                        uniqueKeys.add(new UniqueKeyEntry(ukName, index, type));
                    }
                }
                else if (associationType instanceof ManyToOneType) {
                    final ManyToOneType manyToOneType = (ManyToOneType)associationType;
                    if (manyToOneType.isLogicalOneToOne() && manyToOneType.isReferenceToPrimaryKey()) {
                        final AttributeMapping attributeMapping2 = aep.findAttributeMapping(manyToOneType.getPropertyName());
                        if (attributeMapping2 != null) {
                            final int index2 = attributeMapping2.getStateArrayPosition();
                            final Type type2 = aep.getPropertyTypes()[index2];
                            uniqueKeys.add(new UniqueKeyEntry(manyToOneType.getPropertyName(), index2, type2));
                        }
                    }
                }
            }
        }
        return CollectionHelper.toSmallList(uniqueKeys);
    }
    
    protected Map<String, SingleIdArrayLoadPlan> getLazyLoadPlanByFetchGroup() {
        final BytecodeEnhancementMetadata metadata = this.entityMetamodel.getBytecodeEnhancementMetadata();
        return (metadata.isEnhancedForLazyLoading() && metadata.getLazyAttributesMetadata().hasLazyAttributes()) ? this.createLazyLoadPlanByFetchGroup(metadata) : Collections.emptyMap();
    }
    
    private Map<String, SingleIdArrayLoadPlan> createLazyLoadPlanByFetchGroup(final BytecodeEnhancementMetadata metadata) {
        final Map<String, SingleIdArrayLoadPlan> result = new HashMap<String, SingleIdArrayLoadPlan>();
        final LazyAttributesMetadata attributesMetadata = metadata.getLazyAttributesMetadata();
        for (final String groupName : attributesMetadata.getFetchGroupNames()) {
            final SingleIdArrayLoadPlan loadPlan = this.createLazyLoadPlan(attributesMetadata.getFetchGroupAttributeDescriptors(groupName));
            if (loadPlan != null) {
                result.put(groupName, loadPlan);
            }
        }
        return result;
    }
    
    private SingleIdArrayLoadPlan createLazyLoadPlan(final List<LazyAttributeDescriptor> fetchGroupAttributeDescriptors) {
        final List<ModelPart> partsToSelect = new ArrayList<ModelPart>(fetchGroupAttributeDescriptors.size());
        for (final LazyAttributeDescriptor lazyAttributeDescriptor : fetchGroupAttributeDescriptors) {
            partsToSelect.add(this.getAttributeMapping(this.getSubclassPropertyIndex(lazyAttributeDescriptor.getName())));
        }
        return this.createLazyLoanPlan(partsToSelect);
    }
    
    private SingleIdArrayLoadPlan createLazyLoanPlan(final List<ModelPart> partsToSelect) {
        if (partsToSelect.isEmpty()) {
            return null;
        }
        final JdbcParametersList.Builder jdbcParametersBuilder = JdbcParametersList.newBuilder();
        final EntityIdentifierMapping identifierMapping = this.getIdentifierMapping();
        final DomainResult<?> cachedDomainResult = null;
        final int numberOfKeysToLoad = 1;
        final LoadQueryInfluencers loadQueryInfluencers = new LoadQueryInfluencers(this.factory);
        final LockOptions none = LockOptions.NONE;
        final JdbcParametersList.Builder obj = jdbcParametersBuilder;
        Objects.requireNonNull(obj);
        final SelectStatement select = LoaderSelectBuilder.createSelect(this, partsToSelect, identifierMapping, cachedDomainResult, numberOfKeysToLoad, loadQueryInfluencers, none, obj::add, this.factory);
        final JdbcParametersList jdbcParameters = jdbcParametersBuilder.build();
        return new SingleIdArrayLoadPlan(this, this.getIdentifierMapping(), select, jdbcParameters, LockOptions.NONE, this.factory);
    }
    
    @Override
    public String getSqlAliasStem() {
        return this.sqlAliasStem;
    }
    
    @Override
    public boolean containsTableReference(final String tableExpression) {
        return ArrayHelper.contains(this.getSubclassTableNames(), tableExpression);
    }
    
    @Override
    public String getPartName() {
        return this.getEntityName();
    }
    
    @Override
    public <T> DomainResult<T> createDomainResult(final NavigablePath navigablePath, final TableGroup tableGroup, final String resultVariable, final DomainResultCreationState creationState) {
        final EntityResultImpl entityResult = new EntityResultImpl(navigablePath, this, tableGroup, resultVariable);
        entityResult.afterInitialize(entityResult, creationState);
        return entityResult;
    }
    
    @Override
    public void applySqlSelections(final NavigablePath navigablePath, final TableGroup tableGroup, final DomainResultCreationState creationState) {
        this.identifierMapping.applySqlSelections(navigablePath.append(this.identifierMapping.getPartName()), tableGroup, creationState);
    }
    
    @Override
    public void applySqlSelections(final NavigablePath navigablePath, final TableGroup tableGroup, final DomainResultCreationState creationState, final BiConsumer<SqlSelection, JdbcMapping> selectionConsumer) {
        this.identifierMapping.applySqlSelections(navigablePath.append(this.identifierMapping.getPartName()), tableGroup, creationState, selectionConsumer);
    }
    
    @Override
    public NaturalIdMapping getNaturalIdMapping() {
        return this.naturalIdMapping;
    }
    
    @Override
    public TableReference createPrimaryTableReference(final SqlAliasBase sqlAliasBase, final SqlAstCreationState sqlAstCreationState) {
        return new NamedTableReference(this.getTableName(), sqlAliasBase.generateNewAlias());
    }
    
    @Override
    public TableReferenceJoin createTableReferenceJoin(final String joinTableExpression, final SqlAliasBase sqlAliasBase, final TableReference lhs, final SqlAstCreationState creationState) {
        for (int i = 1; i < this.getSubclassTableSpan(); ++i) {
            final String subclassTableName = this.getSubclassTableName(i);
            if (subclassTableName.equals(joinTableExpression)) {
                return this.generateTableReferenceJoin(lhs, joinTableExpression, sqlAliasBase, this.shouldInnerJoinSubclassTable(i, Collections.emptySet()), this.getSubclassTableKeyColumns(i), creationState);
            }
        }
        return null;
    }
    
    protected TableReferenceJoin generateTableReferenceJoin(final TableReference lhs, final String joinTableExpression, final SqlAliasBase sqlAliasBase, final boolean innerJoin, final String[] targetColumns, final SqlAstCreationState creationState) {
        final NamedTableReference joinedTableReference = new NamedTableReference(joinTableExpression, sqlAliasBase.generateNewAlias(), !innerJoin);
        return new TableReferenceJoin(innerJoin, joinedTableReference, this.generateJoinPredicate(lhs, joinedTableReference, this.getKeyColumnNames(), targetColumns, creationState));
    }
    
    protected Predicate generateJoinPredicate(final TableReference rootTableReference, final TableReference joinedTableReference, final String[] pkColumnNames, final String[] fkColumnNames, final SqlAstCreationState creationState) {
        final EntityIdentifierMapping identifierMapping = this.getIdentifierMapping();
        final Junction conjunction = new Junction(Junction.Nature.CONJUNCTION);
        assert pkColumnNames.length == fkColumnNames.length;
        assert pkColumnNames.length == identifierMapping.getJdbcTypeCount();
        identifierMapping.forEachSelectable((columnIndex, selection) -> {
            final String rootPkColumnName = pkColumnNames[columnIndex];
            final Expression pkColumnExpression = creationState.getSqlExpressionResolver().resolveSqlExpression(SqlExpressionResolver.createColumnReferenceKey(rootTableReference, rootPkColumnName, selection.getJdbcMapping()), sqlAstProcessingState -> new ColumnReference(rootTableReference.getIdentificationVariable(), rootPkColumnName, false, null, selection.getJdbcMapping()));
            final String fkColumnName = fkColumnNames[columnIndex];
            final Expression fkColumnExpression = creationState.getSqlExpressionResolver().resolveSqlExpression(SqlExpressionResolver.createColumnReferenceKey(joinedTableReference, fkColumnName, selection.getJdbcMapping()), sqlAstProcessingState -> new ColumnReference(joinedTableReference.getIdentificationVariable(), fkColumnName, false, null, selection.getJdbcMapping()));
            conjunction.add(new ComparisonPredicate(pkColumnExpression, ComparisonOperator.EQUAL, fkColumnExpression));
            return;
        });
        return conjunction;
    }
    
    @Override
    public Object initializeLazyProperty(final String fieldName, final Object entity, final SharedSessionContractImplementor session) {
        final PersistenceContext persistenceContext = session.getPersistenceContextInternal();
        final EntityEntry entry = persistenceContext.getEntry(entity);
        final PersistentAttributeInterceptor interceptor = ManagedTypeHelper.asPersistentAttributeInterceptable(entity).$$_hibernate_getInterceptor();
        assert interceptor != null : "Expecting bytecode interceptor to be non-null";
        if (this.hasCollections()) {
            final Type type = this.getPropertyType(fieldName);
            if (type instanceof CollectionType) {
                final CollectionType collectionType = (CollectionType)type;
                final CollectionPersister persister = this.factory.getRuntimeMetamodels().getMappingMetamodel().getCollectionDescriptor(collectionType.getRole());
                final Object key = this.getCollectionKey(persister, entity, entry, session);
                assert key != null;
                PersistentCollection<?> collection = persistenceContext.getCollection(new CollectionKey(persister, key));
                if (collection == null) {
                    collection = collectionType.instantiate(session, persister, key);
                    collection.setOwner(entity);
                    persistenceContext.addUninitializedCollection(persister, collection, key);
                }
                interceptor.attributeInitialized(fieldName);
                if (collectionType.isArrayType()) {
                    persistenceContext.addCollectionHolder(collection);
                }
                final EntityEntry ownerEntry = persistenceContext.getEntry(entity);
                if (ownerEntry == null) {
                    throw new LazyInitializationException("Could not locate EntityEntry for the collection owner in the PersistenceContext");
                }
                ownerEntry.overwriteLoadedStateCollectionValue(fieldName, collection);
                return collection;
            }
        }
        final Object id = session.getContextEntityIdentifier(entity);
        if (entry == null) {
            throw new HibernateException("entity is not associated with the session: " + id);
        }
        if (AbstractEntityPersister.LOG.isTraceEnabled()) {
            AbstractEntityPersister.LOG.tracev("Initializing lazy properties of: {0}, field access: {1}", MessageHelper.infoString(this, id, this.getFactory()), fieldName);
        }
        if (session.getCacheMode().isGetEnabled() && this.canReadFromCache() && this.isLazyPropertiesCacheable()) {
            final EntityDataAccess cacheAccess = this.getCacheAccessStrategy();
            final Object cacheKey = cacheAccess.generateCacheKey(id, this, session.getFactory(), session.getTenantIdentifier());
            final Object ce = CacheHelper.fromSharedCache(session, cacheKey, this, cacheAccess);
            if (ce != null) {
                final CacheEntry cacheEntry = (CacheEntry)this.getCacheEntryStructure().destructure(ce, this.factory);
                final Object initializedValue = this.initializeLazyPropertiesFromCache(fieldName, entity, session, entry, cacheEntry);
                if (initializedValue != LazyPropertyInitializer.UNFETCHED_PROPERTY) {
                    return initializedValue;
                }
            }
        }
        return this.initializeLazyPropertiesFromDatastore(entity, id, entry, fieldName, session);
    }
    
    public Object getCollectionKey(final CollectionPersister persister, final Object owner, final EntityEntry ownerEntry, final SharedSessionContractImplementor session) {
        final CollectionType collectionType = persister.getCollectionType();
        if (ownerEntry != null) {
            return collectionType.getKeyOfOwner(owner, session);
        }
        final EntityPersister ownerPersister = persister.getOwnerEntityPersister();
        if (collectionType.getLHSPropertyName() == null) {
            return ownerPersister.getIdentifier(owner, session);
        }
        return ownerPersister.getPropertyValue(owner, collectionType.getLHSPropertyName());
    }
    
    protected Object initializeLazyPropertiesFromDatastore(final Object entity, final Object id, final EntityEntry entry, final String fieldName, final SharedSessionContractImplementor session) {
        if (this.nonLazyPropertyNames.contains(fieldName)) {
            final List<ModelPart> partsToSelect = new ArrayList<ModelPart>(1);
            final int propertyIndex = this.getPropertyIndex(fieldName);
            partsToSelect.add(this.getAttributeMapping(propertyIndex));
            ConcurrentHashMap<String, SingleIdArrayLoadPlan> propertyLoadPlansByName = this.nonLazyPropertyLoadPlansByName;
            SingleIdArrayLoadPlan lazyLoanPlan;
            if (propertyLoadPlansByName == null) {
                propertyLoadPlansByName = new ConcurrentHashMap<String, SingleIdArrayLoadPlan>();
                lazyLoanPlan = this.createLazyLoanPlan(partsToSelect);
                propertyLoadPlansByName.put(fieldName, lazyLoanPlan);
                this.nonLazyPropertyLoadPlansByName = propertyLoadPlansByName;
            }
            else {
                lazyLoanPlan = this.nonLazyPropertyLoadPlansByName.get(fieldName);
                if (lazyLoanPlan == null) {
                    lazyLoanPlan = this.createLazyLoanPlan(partsToSelect);
                    this.nonLazyPropertyLoadPlansByName.put(fieldName, lazyLoanPlan);
                }
            }
            try {
                final Object[] values = lazyLoanPlan.load(id, session);
                final Object selectedValue = values[0];
                this.initializeLazyProperty(entity, entry, selectedValue, propertyIndex, this.getPropertyTypes()[propertyIndex]);
                return selectedValue;
            }
            catch (final JDBCException ex) {
                throw session.getJdbcServices().getSqlExceptionHelper().convert(ex.getSQLException(), "could not initialize lazy properties: " + MessageHelper.infoString(this, id, this.getFactory()), lazyLoanPlan.getJdbcSelect().getSqlString());
            }
        }
        if (!this.hasLazyProperties()) {
            throw new AssertionFailure("no lazy properties");
        }
        final PersistentAttributeInterceptor interceptor = ManagedTypeHelper.asPersistentAttributeInterceptable(entity).$$_hibernate_getInterceptor();
        assert interceptor != null : "Expecting bytecode interceptor to be non-null";
        AbstractEntityPersister.LOG.tracef("Initializing lazy properties from datastore (triggered for `%s`)", fieldName);
        final String fetchGroup = this.getEntityMetamodel().getBytecodeEnhancementMetadata().getLazyAttributesMetadata().getFetchGroupName(fieldName);
        final List<LazyAttributeDescriptor> fetchGroupAttributeDescriptors = this.getEntityMetamodel().getBytecodeEnhancementMetadata().getLazyAttributesMetadata().getFetchGroupAttributeDescriptors(fetchGroup);
        final Set<String> initializedLazyAttributeNames = interceptor.getInitializedLazyAttributeNames();
        final SingleIdArrayLoadPlan lazySelect = this.getSQLLazySelectLoadPlan(fetchGroup);
        try {
            Object result = null;
            final Object[] values2 = lazySelect.load(id, session);
            int i = 0;
            for (final LazyAttributeDescriptor fetchGroupAttributeDescriptor : fetchGroupAttributeDescriptors) {
                final boolean previousInitialized = initializedLazyAttributeNames.contains(fetchGroupAttributeDescriptor.getName());
                if (previousInitialized) {
                    ++i;
                }
                else {
                    final Object selectedValue2 = values2[i++];
                    final boolean set = this.initializeLazyProperty(fieldName, entity, entry, fetchGroupAttributeDescriptor, selectedValue2);
                    if (!set) {
                        continue;
                    }
                    result = selectedValue2;
                    interceptor.attributeInitialized(fetchGroupAttributeDescriptor.getName());
                }
            }
            AbstractEntityPersister.LOG.trace("Done initializing lazy properties");
            return result;
        }
        catch (final JDBCException ex2) {
            throw session.getJdbcServices().getSqlExceptionHelper().convert(ex2.getSQLException(), "could not initialize lazy properties: " + MessageHelper.infoString(this, id, this.getFactory()), lazySelect.getJdbcSelect().getSqlString());
        }
    }
    
    protected Object initializeLazyPropertiesFromCache(final String fieldName, final Object entity, final SharedSessionContractImplementor session, final EntityEntry entry, final CacheEntry cacheEntry) {
        AbstractEntityPersister.LOG.trace("Initializing lazy properties from second-level cache");
        Object result = null;
        final Serializable[] disassembledValues = cacheEntry.getDisassembledState();
        for (int j = 0; j < this.lazyPropertyNames.length; ++j) {
            final Serializable cachedValue = disassembledValues[this.lazyPropertyNumbers[j]];
            final Type lazyPropertyType = this.lazyPropertyTypes[j];
            final String propertyName = this.lazyPropertyNames[j];
            if (cachedValue == LazyPropertyInitializer.UNFETCHED_PROPERTY) {
                if (fieldName.equals(propertyName)) {
                    result = LazyPropertyInitializer.UNFETCHED_PROPERTY;
                }
            }
            else {
                final Object propValue = lazyPropertyType.assemble(cachedValue, session, entity);
                if (this.initializeLazyProperty(fieldName, entity, entry, j, propValue)) {
                    result = propValue;
                }
            }
        }
        AbstractEntityPersister.LOG.trace("Done initializing lazy properties");
        return result;
    }
    
    protected boolean initializeLazyProperty(final String fieldName, final Object entity, final EntityEntry entry, final int index, final Object propValue) {
        this.setPropertyValue(entity, this.lazyPropertyNumbers[index], propValue);
        if (entry.getLoadedState() != null) {
            entry.getLoadedState()[this.lazyPropertyNumbers[index]] = this.lazyPropertyTypes[index].deepCopy(propValue, this.factory);
        }
        if (entry.getDeletedState() != null) {
            entry.getDeletedState()[this.lazyPropertyNumbers[index]] = this.lazyPropertyTypes[index].deepCopy(propValue, this.factory);
        }
        return fieldName.equals(this.lazyPropertyNames[index]);
    }
    
    protected boolean initializeLazyProperty(final String fieldName, final Object entity, final EntityEntry entry, final LazyAttributeDescriptor fetchGroupAttributeDescriptor, final Object propValue) {
        final String name = fetchGroupAttributeDescriptor.getName();
        this.initializeLazyProperty(entity, entry, propValue, this.getPropertyIndex(name), fetchGroupAttributeDescriptor.getType());
        return fieldName.equals(name);
    }
    
    private void initializeLazyProperty(final Object entity, final EntityEntry entry, final Object propValue, final int index, final Type type) {
        this.setPropertyValue(entity, index, propValue);
        if (entry.getLoadedState() != null) {
            entry.getLoadedState()[index] = type.deepCopy(propValue, this.factory);
        }
        if (entry.getDeletedState() != null) {
            entry.getDeletedState()[index] = type.deepCopy(propValue, this.factory);
        }
    }
    
    @Override
    public NavigableRole getNavigableRole() {
        return this.navigableRole;
    }
    
    @Override
    public Serializable[] getQuerySpaces() {
        return this.getPropertySpaces();
    }
    
    @Override
    public boolean isBatchLoadable() {
        return this.batchSize > 1;
    }
    
    @Override
    public int getBatchSize() {
        return this.batchSize;
    }
    
    @Override
    public String[] getIdentifierColumnNames() {
        return this.rootTableKeyColumnNames;
    }
    
    public String[] getIdentifierColumnReaders() {
        return this.rootTableKeyColumnReaders;
    }
    
    public String[] getIdentifierColumnReaderTemplates() {
        return this.rootTableKeyColumnReaderTemplates;
    }
    
    public int getIdentifierColumnSpan() {
        return this.identifierColumnSpan;
    }
    
    public String[] getIdentifierAliases() {
        return this.identifierAliases;
    }
    
    @Override
    public String getVersionColumnName() {
        return this.versionColumnName;
    }
    
    public String getVersionedTableName() {
        return this.getTableName(0);
    }
    
    @Override
    public boolean isCacheInvalidationRequired() {
        return this.invalidateCache;
    }
    
    @Override
    public boolean isLazyPropertiesCacheable() {
        return this.isLazyPropertiesCacheable;
    }
    
    @Override
    public String selectFragment(final String alias, final String suffix) {
        final QuerySpec rootQuerySpec = new QuerySpec(true);
        final LoaderSqlAstCreationState sqlAstCreationState = new LoaderSqlAstCreationState(rootQuerySpec, new SqlAliasBaseManager(), new SimpleFromClauseAccessImpl(), LockOptions.NONE, this::fetchProcessor, true, new LoadQueryInfluencers(this.factory), this.factory);
        final NavigablePath entityPath = new NavigablePath(this.getRootPathName());
        final TableGroup rootTableGroup = this.createRootTableGroup(true, entityPath, (String)null, (SqlAliasBase)new SqlAliasBaseConstant(alias), () -> p -> {}, (SqlAstCreationState)sqlAstCreationState);
        rootQuerySpec.getFromClause().addRoot(rootTableGroup);
        sqlAstCreationState.getFromClauseAccess().registerTableGroup(entityPath, rootTableGroup);
        this.createDomainResult(entityPath, rootTableGroup, null, sqlAstCreationState);
        final SelectClause selectClause = rootQuerySpec.getSelectClause();
        final List<SqlSelection> sqlSelections = selectClause.getSqlSelections();
        int i = 0;
        int columnIndex = 0;
        final String[] columnAliases = this.getSubclassColumnAliasClosure();
        final int columnAliasesSize = columnAliases.length;
        final String[] identifierAliases = this.identifierAliases;
        for (int length = identifierAliases.length, j = 0; j < length; ++j) {
            final String identifierAlias = identifierAliases[j];
            sqlSelections.set(i, new SqlSelectionImpl(i, new AliasedExpression(sqlSelections.get(i).getExpression(), identifierAlias + suffix)));
            if (i < columnAliasesSize && columnAliases[i].equals(identifierAlias)) {
                ++columnIndex;
            }
            ++i;
        }
        if (this.entityMetamodel.hasSubclasses()) {
            sqlSelections.set(i, new SqlSelectionImpl(i, new AliasedExpression(sqlSelections.get(i).getExpression(), this.getDiscriminatorAlias() + suffix)));
            ++i;
        }
        if (this.hasRowId()) {
            sqlSelections.set(i, new SqlSelectionImpl(i, new AliasedExpression(sqlSelections.get(i).getExpression(), "rowid_" + suffix)));
            ++i;
        }
        final String[] formulaAliases = this.getSubclassFormulaAliasClosure();
        int formulaIndex = 0;
        while (i < sqlSelections.size()) {
            final SqlSelection sqlSelection = sqlSelections.get(i);
            final ColumnReference columnReference = (ColumnReference)sqlSelection.getExpression();
            final String selectAlias = columnReference.isColumnExpressionFormula() ? (formulaAliases[formulaIndex++] + suffix) : (columnAliases[columnIndex++] + suffix);
            sqlSelections.set(i, new SqlSelectionImpl(sqlSelection.getValuesArrayPosition(), new AliasedExpression(sqlSelection.getExpression(), selectAlias)));
            ++i;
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
    
    private ImmutableFetchList fetchProcessor(final FetchParent fetchParent, final LoaderSqlAstCreationState creationState) {
        final FetchableContainer fetchableContainer = fetchParent.getReferencedMappingContainer();
        final int size = fetchableContainer.getNumberOfFetchables();
        final ImmutableFetchList.Builder fetches = new ImmutableFetchList.Builder(fetchableContainer);
        for (int i = 0; i < size; ++i) {
            final Fetchable fetchable = fetchableContainer.getFetchable(i);
            if (!(fetchable instanceof PluralAttributeMapping)) {
                final FetchTiming fetchTiming = fetchable.getMappedFetchOptions().getTiming();
                if (fetchable.asBasicValuedModelPart() != null) {
                    if (fetchTiming == FetchTiming.DELAYED) {
                        continue;
                    }
                }
                else if (fetchable instanceof Association) {
                    final Association association = (Association)fetchable;
                    if (association.getSideNature() == ForeignKeyDescriptor.Nature.TARGET) {
                        continue;
                    }
                    if (!this.getRootTableName().equals(association.getForeignKeyDescriptor().getKeyTable())) {
                        continue;
                    }
                }
                if (fetchTiming == null) {
                    throw new AssertionFailure("fetchTiming was null");
                }
                if (fetchable.isSelectable()) {
                    final Fetch fetch = fetchParent.generateFetchableFetch(fetchable, fetchParent.resolveNavigablePath(fetchable), fetchTiming, false, null, creationState);
                    fetches.add(fetch);
                }
            }
        }
        return fetches.build();
    }
    
    @Deprecated
    public boolean isSelectable(final FetchParent fetchParent, final Fetchable fetchable) {
        return fetchable.isSelectable();
    }
    
    @Override
    public String[] getIdentifierAliases(final String suffix) {
        return new Alias(suffix).toAliasStrings(this.getIdentifierAliases());
    }
    
    @Override
    public String[] getPropertyAliases(final String suffix, final int i) {
        return new Alias(suffix).toUnquotedAliasStrings(this.propertyColumnAliases[i]);
    }
    
    @Override
    public String getDiscriminatorAlias(final String suffix) {
        return this.entityMetamodel.hasSubclasses() ? new Alias(suffix).toAliasString(this.getDiscriminatorAlias()) : null;
    }
    
    @Override
    public Object[] getDatabaseSnapshot(final Object id, final SharedSessionContractImplementor session) throws HibernateException {
        return this.singleIdLoader.loadDatabaseSnapshot(id, session);
    }
    
    @Override
    public Object getIdByUniqueKey(final Object key, final String uniquePropertyName, final SharedSessionContractImplementor session) {
        if (AbstractEntityPersister.LOG.isTraceEnabled()) {
            AbstractEntityPersister.LOG.tracef("resolving unique key [%s] to identifier for entity [%s]", key, this.getEntityName());
        }
        return this.getUniqueKeyLoader(uniquePropertyName, session).resolveId(key, session);
    }
    
    public String generateSelectVersionString() {
        final SimpleSelect select = new SimpleSelect(this.getFactory()).setTableName(this.getVersionedTableName());
        if (this.isVersioned()) {
            select.addColumn(this.getVersionColumnName(), "version_");
        }
        else {
            select.addColumns(this.rootTableKeyColumnNames);
        }
        if (this.getFactory().getSessionFactoryOptions().isCommentsEnabled()) {
            select.setComment("get version " + this.getEntityName());
        }
        return select.addRestriction(this.rootTableKeyColumnNames).toStatementString();
    }
    
    protected GeneratedValuesProcessor createGeneratedValuesProcessor(final EventType timing, final List<AttributeMapping> generatedAttributes) {
        return new GeneratedValuesProcessor(this, generatedAttributes, timing, this.getFactory());
    }
    
    @Override
    public Object forceVersionIncrement(final Object id, final Object currentVersion, final SharedSessionContractImplementor session) {
        assert this.getMappedTableDetails().getTableName().equals(this.getVersionedTableName());
        final Object nextVersion = this.calculateNextVersion(id, currentVersion, session);
        this.updateCoordinator.forceVersionIncrement(id, currentVersion, nextVersion, session);
        return nextVersion;
    }
    
    @Override
    public Object forceVersionIncrement(final Object id, final Object currentVersion, final boolean batching, final SharedSessionContractImplementor session) throws HibernateException {
        assert this.getMappedTableDetails().getTableName().equals(this.getVersionedTableName());
        final Object nextVersion = this.calculateNextVersion(id, currentVersion, session);
        this.updateCoordinator.forceVersionIncrement(id, currentVersion, nextVersion, batching, session);
        return nextVersion;
    }
    
    private Object calculateNextVersion(final Object id, final Object currentVersion, final SharedSessionContractImplementor session) {
        if (!this.isVersioned()) {
            throw new AssertionFailure("cannot force version increment on non-versioned entity");
        }
        if (this.isVersionGeneratedOnExecution()) {
            throw new HibernateException("LockMode.FORCE is currently not supported for generated version properties");
        }
        final EntityVersionMapping versionMapping = this.getVersionMapping();
        final Object nextVersion = this.getVersionJavaType().next(currentVersion, versionMapping.getLength(), (versionMapping.getTemporalPrecision() != null) ? versionMapping.getTemporalPrecision() : versionMapping.getPrecision(), versionMapping.getScale(), session);
        if (AbstractEntityPersister.LOG.isTraceEnabled()) {
            AbstractEntityPersister.LOG.trace("Forcing version increment [" + MessageHelper.infoString(this, id, this.getFactory()) + "; " + this.getVersionType().toLoggableString(currentVersion, this.getFactory()) + " -> " + this.getVersionType().toLoggableString(nextVersion, this.getFactory()));
        }
        return nextVersion;
    }
    
    @Override
    public Object getCurrentVersion(final Object id, final SharedSessionContractImplementor session) throws HibernateException {
        if (AbstractEntityPersister.LOG.isTraceEnabled()) {
            AbstractEntityPersister.LOG.tracev("Getting version: {0}", MessageHelper.infoString(this, id, this.getFactory()));
        }
        final String versionSelectString = this.getVersionSelectString();
        try {
            final JdbcCoordinator jdbcCoordinator = session.getJdbcCoordinator();
            final PreparedStatement st = jdbcCoordinator.getStatementPreparer().prepareStatement(versionSelectString);
            try {
                this.getIdentifierType().nullSafeSet(st, id, 1, session);
                final ResultSet rs = jdbcCoordinator.getResultSetReturn().extract(st, versionSelectString);
                try {
                    if (!rs.next()) {
                        return null;
                    }
                    if (!this.isVersioned()) {
                        return this;
                    }
                    return this.getVersionMapping().getJdbcMapping().getJdbcValueExtractor().extract(rs, 1, session);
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
        catch (final SQLException e) {
            throw session.getJdbcServices().getSqlExceptionHelper().convert(e, "could not retrieve version: " + MessageHelper.infoString(this, id, this.getFactory()), versionSelectString);
        }
    }
    
    @Override
    public JdbcMapping getJdbcMapping(final int index) {
        return this.getIdentifierMapping().getJdbcMapping(index);
    }
    
    protected LockingStrategy generateLocker(final LockMode lockMode) {
        return this.factory.getJdbcServices().getDialect().getLockingStrategy(this, lockMode);
    }
    
    private LockingStrategy getLocker(final LockMode lockMode) {
        return this.lockers.computeIfAbsent(lockMode, this::generateLocker);
    }
    
    @Override
    public void lock(final Object id, final Object version, final Object object, final LockMode lockMode, final EventSource session) throws HibernateException {
        this.getLocker(lockMode).lock(id, version, object, -1, session);
    }
    
    @Override
    public void lock(final Object id, final Object version, final Object object, final LockOptions lockOptions, final EventSource session) throws HibernateException {
        this.getLocker(lockOptions.getLockMode()).lock(id, version, object, lockOptions.getTimeOut(), session);
    }
    
    @Override
    public String getRootTableName() {
        return this.getSubclassTableName(0);
    }
    
    @Override
    public String getRootTableAlias(final String drivingAlias) {
        return drivingAlias;
    }
    
    @Override
    public String[] getRootTableIdentifierColumnNames() {
        return this.getRootTableKeyColumnNames();
    }
    
    @Override
    public String[] toColumns(final String propertyName) throws QueryException {
        return this.propertyMapping.getColumnNames(propertyName);
    }
    
    @Override
    public Type toType(final String propertyName) throws QueryException {
        return this.propertyMapping.toType(propertyName);
    }
    
    @Override
    public String[] getPropertyColumnNames(final String propertyName) {
        return this.propertyMapping.getColumnNames(propertyName);
    }
    
    @Override
    public int getSubclassPropertyTableNumber(final String propertyPath) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public Queryable.Declarer getSubclassPropertyDeclarer(final String propertyPath) {
        final int tableIndex = this.getSubclassPropertyTableNumber(propertyPath);
        if (tableIndex == 0) {
            return Queryable.Declarer.CLASS;
        }
        if (this.isClassOrSuperclassTable(tableIndex)) {
            return Queryable.Declarer.SUPERCLASS;
        }
        return Queryable.Declarer.SUBCLASS;
    }
    
    @Override
    public String getPropertyTableName(final String propertyName) {
        final AttributeMapping attributeMapping = this.findAttributeMapping(propertyName);
        if (attributeMapping instanceof SelectableMapping) {
            return ((SelectableMapping)attributeMapping).getContainingTableExpression();
        }
        if (attributeMapping instanceof EmbeddableValuedModelPart) {
            return attributeMapping.getContainingTableExpression();
        }
        if (attributeMapping instanceof DiscriminatedAssociationModelPart) {
            return ((DiscriminatedAssociationModelPart)attributeMapping).getDiscriminatorPart().getContainingTableExpression();
        }
        if (attributeMapping instanceof ToOneAttributeMapping) {
            final ToOneAttributeMapping toOneAttributeMapping = (ToOneAttributeMapping)attributeMapping;
            if (toOneAttributeMapping.getSideNature() == ForeignKeyDescriptor.Nature.KEY) {
                return toOneAttributeMapping.getForeignKeyDescriptor().getKeyTable();
            }
            return toOneAttributeMapping.getForeignKeyDescriptor().getTargetTable();
        }
        else {
            assert attributeMapping instanceof PluralAttributeMapping;
            return ((PluralAttributeMapping)attributeMapping).getKeyDescriptor().getKeyTable();
        }
    }
    
    protected DiscriminatorType resolveDiscriminatorType() {
        if (this.discriminatorType == null) {
            this.discriminatorType = this.buildDiscriminatorType();
        }
        return this.discriminatorType;
    }
    
    private DiscriminatorType buildDiscriminatorType() {
        final BasicType<?> underlingJdbcMapping = this.getDiscriminatorType();
        if (underlingJdbcMapping == null) {
            return null;
        }
        final JavaTypeRegistry javaTypeRegistry = this.factory.getTypeConfiguration().getJavaTypeRegistry();
        JavaType<Object> domainJavaType;
        if (this.representationStrategy.getMode() == RepresentationMode.POJO && this.getEntityName().equals(this.getJavaType().getJavaTypeClass().getName())) {
            domainJavaType = javaTypeRegistry.resolveDescriptor(Class.class);
        }
        else {
            domainJavaType = javaTypeRegistry.resolveDescriptor(String.class);
        }
        final DiscriminatorConverter converter = MappedDiscriminatorConverter.fromValueMappings(this.getNavigableRole().append("{discriminator}"), domainJavaType, underlingJdbcMapping, this.getSubclassByDiscriminatorValue(), this.factory.getMappingMetamodel());
        return new DiscriminatorTypeImpl(underlingJdbcMapping, converter);
    }
    
    @Override
    public DiscriminatorMetadata getTypeDiscriminatorMetadata() {
        return this::buildDiscriminatorType;
    }
    
    public static String generateTableAlias(final String rootAlias, final int tableNumber) {
        if (tableNumber == 0) {
            return rootAlias;
        }
        final StringBuilder alias = new StringBuilder().append(rootAlias);
        if (!rootAlias.endsWith("_")) {
            alias.append('_');
        }
        return alias.append(tableNumber).append('_').toString();
    }
    
    @Override
    public String[] toColumns(final String name, final int i) {
        final String alias = generateTableAlias(name, this.getSubclassPropertyTableNumber(i));
        final String[] cols = this.getSubclassPropertyColumnNames(i);
        final String[] templates = this.getSubclassPropertyFormulaTemplateClosure()[i];
        final String[] result = new String[cols.length];
        for (int j = 0; j < cols.length; ++j) {
            result[j] = ((cols[j] == null) ? StringHelper.replace(templates[j], "$PlaceHolder$", alias) : StringHelper.qualify(alias, cols[j]));
        }
        return result;
    }
    
    private int getSubclassPropertyIndex(final String propertyName) {
        return ArrayHelper.indexOf(this.subclassPropertyNameClosure, propertyName);
    }
    
    @Override
    public String[] getPropertyColumnNames(final int i) {
        return this.propertyColumnNames[i];
    }
    
    public String[] getPropertyColumnWriters(final int i) {
        return this.propertyColumnWriters[i];
    }
    
    public int getPropertyColumnSpan(final int i) {
        return this.propertyColumnSpans[i];
    }
    
    public boolean hasFormulaProperties() {
        return this.hasFormulaProperties;
    }
    
    @Override
    public FetchMode getFetchMode(final int i) {
        return this.subclassPropertyFetchModeClosure[i];
    }
    
    @Override
    public CascadeStyle getCascadeStyle(final int i) {
        return this.subclassPropertyCascadeStyleClosure[i];
    }
    
    @Override
    public Type getSubclassPropertyType(final int i) {
        return this.subclassPropertyTypeClosure[i];
    }
    
    @Override
    public String getSubclassPropertyName(final int i) {
        return this.subclassPropertyNameClosure[i];
    }
    
    @Override
    public int countSubclassProperties() {
        return this.subclassPropertyTypeClosure.length;
    }
    
    @Override
    public String[] getSubclassPropertyColumnNames(final int i) {
        return this.subclassPropertyColumnNameClosure[i];
    }
    
    @Override
    public boolean isDefinedOnSubclass(final int i) {
        return this.propertyDefinedOnSubclass[i];
    }
    
    @Override
    public String[][] getSubclassPropertyFormulaTemplateClosure() {
        return this.subclassPropertyFormulaTemplateClosure;
    }
    
    protected Type[] getSubclassPropertyTypeClosure() {
        return this.subclassPropertyTypeClosure;
    }
    
    protected String[][] getSubclassPropertyColumnNameClosure() {
        return this.subclassPropertyColumnNameClosure;
    }
    
    public String[][] getSubclassPropertyColumnReaderClosure() {
        return this.subclassPropertyColumnReaderClosure;
    }
    
    public String[][] getSubclassPropertyColumnReaderTemplateClosure() {
        return this.subclassPropertyColumnReaderTemplateClosure;
    }
    
    protected String[] getSubclassPropertyNameClosure() {
        return this.subclassPropertyNameClosure;
    }
    
    private static boolean isPrefix(final AttributeMapping attributeMapping, final String currentAttributeName) {
        final String attributeName = attributeMapping.getAttributeName();
        final int nameLength = attributeName.length();
        return currentAttributeName.startsWith(attributeName) && (currentAttributeName.length() == nameLength || currentAttributeName.charAt(nameLength) == '.');
    }
    
    @Override
    public int[] resolveAttributeIndexes(final String[] attributeNames) {
        if (attributeNames == null || attributeNames.length == 0) {
            return ArrayHelper.EMPTY_INT_ARRAY;
        }
        final List<Integer> fields = new ArrayList<Integer>(attributeNames.length);
        Arrays.sort(attributeNames);
        int index = 0;
        for (int i = 0; i < this.attributeMappings.size(); ++i) {
            final AttributeMapping attributeMapping = this.attributeMappings.get(i);
            if (isPrefix(attributeMapping, attributeNames[index])) {
                fields.add(attributeMapping.getStateArrayPosition());
                if (++index >= attributeNames.length) {
                    break;
                }
                while (attributeNames[index].equals(attributeMapping.getAttributeName()) && ++index < attributeNames.length) {}
            }
        }
        return ArrayHelper.toIntArray(fields);
    }
    
    @Override
    public int[] resolveDirtyAttributeIndexes(final Object[] currentState, final Object[] previousState, final String[] attributeNames, final SessionImplementor session) {
        final BitSet mutablePropertiesIndexes = this.entityMetamodel.getMutablePropertiesIndexes();
        final int estimatedSize = (attributeNames == null) ? 0 : (attributeNames.length + mutablePropertiesIndexes.cardinality());
        final List<Integer> fields = new ArrayList<Integer>(estimatedSize);
        if (estimatedSize == 0) {
            return ArrayHelper.EMPTY_INT_ARRAY;
        }
        if (!mutablePropertiesIndexes.isEmpty()) {
            final Type[] propertyTypes = this.entityMetamodel.getPropertyTypes();
            final boolean[] propertyCheckability = this.entityMetamodel.getPropertyCheckability();
            for (int i = mutablePropertiesIndexes.nextSetBit(0); i >= 0; i = mutablePropertiesIndexes.nextSetBit(i + 1)) {
                if (this.isDirty(currentState, previousState, propertyTypes, propertyCheckability, i, session)) {
                    fields.add(i);
                }
            }
        }
        if (attributeNames.length != 0) {
            final boolean[] propertyUpdateability = this.entityMetamodel.getPropertyUpdateability();
            if (this.superMappingType == null) {
                Arrays.sort(attributeNames);
                int index = 0;
                for (int i = 0; i < this.attributeMappings.size(); ++i) {
                    final AttributeMapping attributeMapping = this.attributeMappings.get(i);
                    final String attributeName = attributeMapping.getAttributeName();
                    if (isPrefix(attributeMapping, attributeNames[index])) {
                        final int position = attributeMapping.getStateArrayPosition();
                        if (propertyUpdateability[position] && !fields.contains(position)) {
                            fields.add(position);
                        }
                        if (++index >= attributeNames.length) {
                            break;
                        }
                        while (attributeNames[index].equals(attributeName) && ++index < attributeNames.length) {}
                    }
                }
            }
            else {
                for (final String attributeName : attributeNames) {
                    final Integer index2 = this.entityMetamodel.getPropertyIndexOrNull(attributeName);
                    if (index2 != null && propertyUpdateability[index2] && !fields.contains(index2)) {
                        fields.add(index2);
                    }
                }
            }
        }
        return ArrayHelper.toIntArray(fields);
    }
    
    private boolean isDirty(final Object[] currentState, final Object[] previousState, final Type[] propertyTypes, final boolean[] propertyCheckability, final int i, final SessionImplementor session) {
        return currentState[i] != LazyPropertyInitializer.UNFETCHED_PROPERTY && (previousState == null || previousState[i] == LazyPropertyInitializer.UNFETCHED_PROPERTY || (propertyCheckability[i] && propertyTypes[i].isDirty(previousState[i], currentState[i], this.propertyColumnUpdateable[i], session)));
    }
    
    @Override
    public String[] getSubclassPropertyColumnNames(final String propertyName) {
        return this.subclassPropertyColumnNames.get(propertyName);
    }
    
    @Override
    public Object loadByUniqueKey(final String propertyName, final Object uniqueKey, final SharedSessionContractImplementor session) throws HibernateException {
        return this.loadByUniqueKey(propertyName, uniqueKey, null, session);
    }
    
    public Object loadByUniqueKey(final String propertyName, final Object uniqueKey, final Boolean readOnly, final SharedSessionContractImplementor session) throws HibernateException {
        return this.getUniqueKeyLoader(propertyName, session).load(uniqueKey, LockOptions.NONE, readOnly, session);
    }
    
    protected SingleUniqueKeyEntityLoader<?> getUniqueKeyLoader(final String attributeName, final SharedSessionContractImplementor session) {
        final SingularAttributeMapping attribute = (SingularAttributeMapping)this.findByPath(attributeName);
        final LoadQueryInfluencers influencers = session.getLoadQueryInfluencers();
        if (this.isAffectedByInfluencers(influencers, true)) {
            return new SingleUniqueKeyEntityLoaderStandard<Object>(this, attribute, influencers);
        }
        SingleUniqueKeyEntityLoader<?> existing;
        if (this.uniqueKeyLoadersNew == null) {
            this.uniqueKeyLoadersNew = new ConcurrentHashMap<SingularAttributeMapping, SingleUniqueKeyEntityLoader<?>>();
            existing = null;
        }
        else {
            existing = this.uniqueKeyLoadersNew.get(attribute);
        }
        if (existing != null) {
            return existing;
        }
        final SingleUniqueKeyEntityLoader<?> loader = new SingleUniqueKeyEntityLoaderStandard<Object>(this, attribute, new LoadQueryInfluencers(this.factory));
        this.uniqueKeyLoadersNew.put(attribute, loader);
        return loader;
    }
    
    @Override
    public int getPropertyIndex(final String propertyName) {
        return this.entityMetamodel.getPropertyIndex(propertyName);
    }
    
    private void initOrdinaryPropertyPaths(final Metadata mapping) throws MappingException {
        for (int i = 0; i < this.getSubclassPropertyNameClosure().length; ++i) {
            this.propertyMapping.initPropertyPaths(this.getSubclassPropertyNameClosure()[i], this.getSubclassPropertyTypeClosure()[i], this.getSubclassPropertyColumnNameClosure()[i], this.getSubclassPropertyColumnReaderClosure()[i], this.getSubclassPropertyColumnReaderTemplateClosure()[i], this.getSubclassPropertyFormulaTemplateClosure()[i], mapping);
        }
    }
    
    private void initIdentifierPropertyPaths(final Metadata mapping) throws MappingException {
        final String idProp = this.getIdentifierPropertyName();
        if (idProp != null) {
            this.propertyMapping.initPropertyPaths(idProp, this.getIdentifierType(), this.getIdentifierColumnNames(), this.getIdentifierColumnReaders(), this.getIdentifierColumnReaderTemplates(), null, mapping);
        }
        if (this.entityMetamodel.getIdentifierProperty().isEmbedded()) {
            this.propertyMapping.initPropertyPaths(null, this.getIdentifierType(), this.getIdentifierColumnNames(), this.getIdentifierColumnReaders(), this.getIdentifierColumnReaderTemplates(), null, mapping);
        }
        if (!this.entityMetamodel.hasNonIdentifierPropertyNamedId()) {
            this.propertyMapping.initPropertyPaths("id", this.getIdentifierType(), this.getIdentifierColumnNames(), this.getIdentifierColumnReaders(), this.getIdentifierColumnReaderTemplates(), null, mapping);
        }
    }
    
    private void initDiscriminatorPropertyPath(final Metadata mapping) {
        this.propertyMapping.initPropertyPaths("class", this.getDiscriminatorType(), new String[] { this.getDiscriminatorColumnName() }, new String[] { this.getDiscriminatorColumnReaders() }, new String[] { this.getDiscriminatorColumnReaderTemplate() }, new String[] { this.getDiscriminatorFormulaTemplate() }, mapping);
    }
    
    protected void initPropertyPaths(final Metadata mapping) throws MappingException {
        this.initOrdinaryPropertyPaths(mapping);
        this.initOrdinaryPropertyPaths(mapping);
        this.initIdentifierPropertyPaths(mapping);
        if (this.entityMetamodel.isPolymorphic()) {
            this.initDiscriminatorPropertyPath(mapping);
        }
    }
    
    protected boolean check(final int rows, final Object id, final int tableNumber, final Expectation expectation, final PreparedStatement statement, final String statementSQL) throws HibernateException {
        try {
            expectation.verifyOutcome(rows, statement, -1, statementSQL);
        }
        catch (final StaleStateException e) {
            if (!this.isNullableTable(tableNumber)) {
                final StatisticsImplementor statistics = this.getFactory().getStatistics();
                if (statistics.isStatisticsEnabled()) {
                    statistics.optimisticFailure(this.getEntityName());
                }
                throw new StaleObjectStateException(this.getEntityName(), id);
            }
            return false;
        }
        catch (final TooManyRowsAffectedException e2) {
            throw new HibernateException("Duplicate identifier in table for: " + MessageHelper.infoString(this, id, this.getFactory()));
        }
        catch (final Throwable t) {
            return false;
        }
        return true;
    }
    
    public final boolean checkVersion(final boolean[] includeProperty) {
        return includeProperty[this.getVersionProperty()] || this.isVersionGeneratedOnExecution();
    }
    
    @Override
    public String getIdentitySelectString() {
        return this.identitySelectString;
    }
    
    @Override
    public String getSelectByUniqueKeyString(final String propertyName) {
        return this.getSelectByUniqueKeyString(new String[] { propertyName });
    }
    
    @Override
    public String getSelectByUniqueKeyString(final String[] propertyNames) {
        final SimpleSelect select = new SimpleSelect(this.getFactory()).setTableName(this.getTableName(0)).addColumns(this.getKeyColumns(0));
        for (int i = 0; i < propertyNames.length; ++i) {
            select.addRestriction(this.getPropertyColumnNames(propertyNames[i]));
        }
        return select.toStatementString();
    }
    
    @Override
    public String getSelectByUniqueKeyString(final String[] propertyNames, final String[] columnNames) {
        final SimpleSelect select = new SimpleSelect(this.getFactory()).setTableName(this.getTableName(0)).addColumns(columnNames);
        for (final String propertyName : propertyNames) {
            select.addRestriction(this.getPropertyColumnNames(propertyName));
        }
        return select.toStatementString();
    }
    
    @Internal
    public boolean hasLazyDirtyFields(final int[] dirtyFields) {
        final boolean[] propertyLaziness = this.getPropertyLaziness();
        for (int i = 0; i < dirtyFields.length; ++i) {
            if (propertyLaziness[dirtyFields[i]]) {
                return true;
            }
        }
        return false;
    }
    
    @Override
    public GeneratedValuesMutationDelegate getInsertDelegate() {
        return this.insertDelegate;
    }
    
    @Override
    public GeneratedValuesMutationDelegate getUpdateDelegate() {
        return this.updateDelegate;
    }
    
    protected EntityTableMapping[] getTableMappings() {
        return this.tableMappings;
    }
    
    @Deprecated(since = "6", forRemoval = true)
    public int getTableMappingsCount() {
        return this.tableMappings.length;
    }
    
    public EntityTableMapping getTableMapping(final int i) {
        return this.tableMappings[i];
    }
    
    public String physicalTableNameForMutation(final SelectableMapping selectableMapping) {
        assert !selectableMapping.isFormula();
        return selectableMapping.getContainingTableExpression();
    }
    
    public EntityTableMapping getPhysicalTableMappingForMutation(final SelectableMapping selectableMapping) {
        final String tableNameForMutation = this.physicalTableNameForMutation(selectableMapping);
        for (int i = 0; i < this.tableMappings.length; ++i) {
            if (tableNameForMutation.equals(this.tableMappings[i].getTableName())) {
                return this.tableMappings[i];
            }
        }
        throw new IllegalArgumentException("Unable to resolve TableMapping for selectable - " + selectableMapping);
    }
    
    @Override
    public EntityMappingType getTargetPart() {
        return this;
    }
    
    @Override
    public void forEachMutableTable(final Consumer<EntityTableMapping> consumer) {
        for (int i = 0; i < this.tableMappings.length; ++i) {
            if (!this.tableMappings[i].isInverse()) {
                consumer.accept(this.tableMappings[i]);
            }
        }
    }
    
    @Override
    public void forEachMutableTableReverse(final Consumer<EntityTableMapping> consumer) {
        for (int i = this.tableMappings.length - 1; i >= 0; --i) {
            if (!this.tableMappings[i].isInverse()) {
                consumer.accept(this.tableMappings[i]);
            }
        }
    }
    
    @Override
    public String getIdentifierTableName() {
        return this.getTableName(0);
    }
    
    @Override
    public EntityTableMapping getIdentifierTableMapping() {
        return this.tableMappings[0];
    }
    
    @Override
    public ModelPart getIdentifierDescriptor() {
        return this.identifierMapping;
    }
    
    @Override
    public boolean hasSkippableTables() {
        return false;
    }
    
    protected boolean hasAnySkippableTables(final boolean[] optionalTables, final boolean[] inverseTables) {
        for (int i = 0; i < optionalTables.length; ++i) {
            if (optionalTables[i]) {
                return true;
            }
        }
        for (int i = 0; i < inverseTables.length; ++i) {
            if (inverseTables[i]) {
                return true;
            }
        }
        return false;
    }
    
    @Override
    public void delete(final Object id, final Object version, final Object object, final SharedSessionContractImplementor session) {
        this.deleteCoordinator.delete(object, id, version, session);
    }
    
    @Deprecated(since = "6", forRemoval = true)
    protected boolean isAllOrDirtyOptLocking() {
        return this.entityMetamodel.getOptimisticLockStyle().isAllOrDirty();
    }
    
    protected void logStaticSQL() {
        if (AbstractEntityPersister.LOG.isDebugEnabled()) {
            AbstractEntityPersister.LOG.debugf("Static SQL for entity: %s", this.getEntityName());
            for (final Map.Entry<String, SingleIdArrayLoadPlan> entry : this.lazyLoadPlanByFetchGroup.entrySet()) {
                AbstractEntityPersister.LOG.debugf(" Lazy select (%s) : %s", entry.getKey(), entry.getValue().getJdbcSelect().getSqlString());
            }
            if (this.sqlVersionSelectString != null) {
                AbstractEntityPersister.LOG.debugf(" Version select: %s", this.sqlVersionSelectString);
            }
            final MutationOperationGroup staticInsertGroup = this.insertCoordinator.getStaticMutationOperationGroup();
            if (staticInsertGroup != null) {
                for (int i = 0; i < staticInsertGroup.getNumberOfOperations(); ++i) {
                    final MutationOperation mutation = staticInsertGroup.getOperation(i);
                    if (mutation instanceof JdbcOperation) {
                        AbstractEntityPersister.LOG.debugf(" Insert (%s): %s", i, ((JdbcOperation)mutation).getSqlString());
                    }
                }
            }
            final MutationOperationGroup staticUpdateGroup = this.updateCoordinator.getStaticMutationOperationGroup();
            if (staticUpdateGroup != null) {
                for (int i = 0; i < staticUpdateGroup.getNumberOfOperations(); ++i) {
                    final MutationOperation mutation = staticUpdateGroup.getOperation(i);
                    if (mutation instanceof JdbcOperation) {
                        AbstractEntityPersister.LOG.debugf(" Update (%s): %s", i, ((JdbcOperation)mutation).getSqlString());
                    }
                }
            }
            final MutationOperationGroup staticDeleteGroup = this.deleteCoordinator.getStaticMutationOperationGroup();
            if (staticDeleteGroup != null) {
                for (int i = 0; i < staticDeleteGroup.getNumberOfOperations(); ++i) {
                    final MutationOperation mutation = staticDeleteGroup.getOperation(i);
                    if (mutation instanceof JdbcOperation) {
                        AbstractEntityPersister.LOG.debugf(" Delete (%s): %s", i, ((JdbcOperation)mutation).getSqlString());
                    }
                }
            }
        }
    }
    
    public abstract Map<Object, String> getSubclassByDiscriminatorValue();
    
    public abstract boolean needsDiscriminator();
    
    protected boolean isDiscriminatorFormula() {
        return false;
    }
    
    @Override
    public TableGroup createRootTableGroup(final boolean canUseInnerJoins, final NavigablePath navigablePath, final String explicitSourceAlias, final SqlAliasBase explicitSqlAliasBase, final Supplier<Consumer<Predicate>> additionalPredicateCollectorAccess, final SqlAstCreationState creationState) {
        final SqlAliasBase sqlAliasBase = SqlAliasBase.from(explicitSqlAliasBase, explicitSourceAlias, this, creationState.getSqlAliasBaseGenerator());
        final NamedTableReference primaryTableReference;
        final TableReference rootTableReference = primaryTableReference = new NamedTableReference(this.needsDiscriminator() ? this.getRootTableName() : this.getTableName(), sqlAliasBase.generateNewAlias());
        final boolean realTableGroup = true;
        final SqlAliasBase sqlAliasBase2 = sqlAliasBase;
        final EntityMappingType rootEntityDescriptor = this.getRootEntityDescriptor();
        Objects.requireNonNull(rootEntityDescriptor);
        final TableGroup tableGroup = new StandardTableGroup(canUseInnerJoins, navigablePath, (TableGroupProducer)this, explicitSourceAlias, (TableReference)primaryTableReference, realTableGroup, sqlAliasBase2, rootEntityDescriptor::containsTableReference, (tableExpression, tg) -> {
            final String[] subclassTableNames = this.getSubclassTableNames();
            int i = 0;
            while (i < subclassTableNames.length) {
                if (tableExpression.equals(subclassTableNames[i])) {
                    final NamedTableReference joinedTableReference = new NamedTableReference(tableExpression, sqlAliasBase.generateNewAlias(), this.isNullableSubclassTable(i));
                    new(ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableReferenceJoin.class)();
                    this.shouldInnerJoinSubclassTable(i, Collections.emptySet());
                    Predicate generateJoinPredicate;
                    if (additionalPredicateCollectorAccess == null) {
                        generateJoinPredicate = null;
                    }
                    else {
                        generateJoinPredicate = this.generateJoinPredicate(rootTableReference, joinedTableReference, this.needsDiscriminator() ? this.getRootTableKeyColumnNames() : this.getKeyColumnNames(), this.getSubclassTableKeyColumns(i), creationState);
                    }
                    final boolean innerJoin;
                    final NamedTableReference joinedTableBinding;
                    new TableReferenceJoin(innerJoin, joinedTableBinding, generateJoinPredicate);
                    return;
                }
                else {
                    ++i;
                }
            }
            return null;
        }, this.getFactory());
        if (additionalPredicateCollectorAccess != null) {
            if (this.needsDiscriminator()) {
                final String alias = tableGroup.getPrimaryTableReference().getIdentificationVariable();
                final Predicate discriminatorPredicate = this.createDiscriminatorPredicate(alias, tableGroup, creationState);
                additionalPredicateCollectorAccess.get().accept(discriminatorPredicate);
            }
            if (this.softDeleteMapping != null) {
                final TableReference tableReference = tableGroup.resolveTableReference(this.getSoftDeleteTableDetails().getTableName());
                final Predicate softDeletePredicate = SoftDeleteHelper.createNonSoftDeletedRestriction(tableReference, this.softDeleteMapping, creationState.getSqlExpressionResolver());
                additionalPredicateCollectorAccess.get().accept(softDeletePredicate);
                if (tableReference != rootTableReference && creationState.supportsEntityNameUsage()) {
                    creationState.registerEntityNameUsage(tableGroup, EntityNameUse.EXPRESSION, this.getRootEntityName());
                }
            }
        }
        return tableGroup;
    }
    
    @Override
    public void applyDiscriminator(final Consumer<Predicate> predicateConsumer, final String alias, final TableGroup tableGroup, final SqlAstCreationState creationState) {
        if (this.needsDiscriminator()) {
            assert !creationState.supportsEntityNameUsage() : "Entity name usage should have been used instead";
            final Collection<EntityMappingType> subMappingTypes = this.getSubMappingTypes();
            final Map<String, EntityNameUse> entityNameUseMap = new HashMap<String, EntityNameUse>(1 + subMappingTypes.size() + (this.isInherited() ? 1 : 0));
            if (subMappingTypes.isEmpty()) {
                entityNameUseMap.put(this.getEntityName(), EntityNameUse.TREAT);
            }
            else {
                entityNameUseMap.put(this.getEntityName(), EntityNameUse.TREAT);
                for (final EntityMappingType subMappingType : subMappingTypes) {
                    entityNameUseMap.put(subMappingType.getEntityName(), EntityNameUse.TREAT);
                }
            }
            if (this.isInherited()) {
                tableGroup.resolveTableReference(this.getRootTableName());
                entityNameUseMap.put(this.getRootEntityName(), EntityNameUse.EXPRESSION);
            }
            this.pruneForSubclasses(tableGroup, entityNameUseMap);
        }
    }
    
    private Predicate createDiscriminatorPredicate(final String alias, final TableGroup tableGroup, final SqlAstCreationState creationState) {
        String discriminatorExpression;
        SqlExpressionResolver.ColumnReferenceKey columnReferenceKey;
        if (this.isDiscriminatorFormula()) {
            discriminatorExpression = this.getDiscriminatorFormulaTemplate();
            columnReferenceKey = SqlExpressionResolver.createColumnReferenceKey(tableGroup.getPrimaryTableReference(), this.getDiscriminatorFormulaTemplate(), this.getDiscriminatorType());
        }
        else {
            discriminatorExpression = this.getDiscriminatorColumnName();
            columnReferenceKey = SqlExpressionResolver.createColumnReferenceKey(tableGroup.getPrimaryTableReference(), this.getDiscriminatorColumnName(), this.getDiscriminatorType());
        }
        final BasicType<?> discriminatorType = (BasicType<?>)this.getDiscriminatorMapping().getJdbcMapping();
        final Expression sqlExpression = creationState.getSqlExpressionResolver().resolveSqlExpression(columnReferenceKey, sqlAstProcessingState -> new ColumnReference(alias, discriminatorExpression, this.isDiscriminatorFormula(), null, discriminatorType.getJdbcMapping()));
        return this.createDisciminatorPredicate(discriminatorType, sqlExpression);
    }
    
    private Predicate createDisciminatorPredicate(final BasicType<?> discriminatorType, final Expression sqlExpression) {
        if (this.hasSubclasses()) {
            return this.createInListPredicate(discriminatorType, sqlExpression);
        }
        final Object value = this.getDiscriminatorValue();
        if (value == DiscriminatorHelper.NULL_DISCRIMINATOR) {
            return new NullnessPredicate(sqlExpression);
        }
        if (value == DiscriminatorHelper.NOT_NULL_DISCRIMINATOR) {
            return new NegatedPredicate(new NullnessPredicate(sqlExpression));
        }
        final QueryLiteral<Object> literal = new QueryLiteral<Object>(value, discriminatorType);
        return new ComparisonPredicate(sqlExpression, ComparisonOperator.EQUAL, literal);
    }
    
    private Predicate createInListPredicate(final BasicType<?> discriminatorType, final Expression sqlExpression) {
        final List<Expression> values = new ArrayList<Expression>(this.fullDiscriminatorValues.length);
        boolean hasNull = false;
        boolean hasNonNull = false;
        for (final Object discriminatorValue : this.fullDiscriminatorValues) {
            if (discriminatorValue == DiscriminatorHelper.NULL_DISCRIMINATOR) {
                hasNull = true;
            }
            else if (discriminatorValue == DiscriminatorHelper.NOT_NULL_DISCRIMINATOR) {
                hasNonNull = true;
            }
            else {
                values.add(new QueryLiteral<Object>(discriminatorValue, discriminatorType));
            }
        }
        final Predicate predicate = new InListPredicate(sqlExpression, values);
        if (!hasNull && !hasNonNull) {
            return predicate;
        }
        final Junction junction = new Junction(Junction.Nature.DISJUNCTION);
        if (hasNull && hasNonNull) {
            return junction;
        }
        if (hasNonNull) {
            return new NullnessPredicate(sqlExpression, true);
        }
        if (hasNull) {
            junction.add(new NullnessPredicate(sqlExpression));
        }
        junction.add(predicate);
        return junction;
    }
    
    protected String getPrunedDiscriminatorPredicate(final Map<String, EntityNameUse> entityNameUses, final MappingMetamodelImplementor mappingMetamodel, final String alias) {
        final InFragment frag = new InFragment();
        if (this.isDiscriminatorFormula()) {
            frag.setFormula(alias, this.getDiscriminatorFormulaTemplate());
        }
        else {
            frag.setColumn(alias, this.getDiscriminatorColumnName());
        }
        boolean containsNotNull = false;
        for (final Map.Entry<String, EntityNameUse> entry : entityNameUses.entrySet()) {
            final EntityNameUse.UseKind useKind = entry.getValue().getKind();
            if (useKind != EntityNameUse.UseKind.PROJECTION) {
                if (useKind == EntityNameUse.UseKind.EXPRESSION) {
                    continue;
                }
                final EntityPersister persister = mappingMetamodel.getEntityDescriptor(entry.getKey());
                if (persister.isAbstract() || (this != persister && this.isTypeOrSuperType(persister))) {
                    continue;
                }
                containsNotNull = (containsNotNull || "not null".equals(persister.getDiscriminatorSQLValue()));
                frag.addValue(persister.getDiscriminatorSQLValue());
            }
        }
        final List<String> discriminatorSQLValues = Arrays.asList(((AbstractEntityPersister)this.getRootEntityDescriptor()).fullDiscriminatorSQLValues);
        if (frag.getValues().size() == discriminatorSQLValues.size()) {
            return null;
        }
        if (containsNotNull) {
            String lhs;
            if (this.isDiscriminatorFormula()) {
                lhs = StringHelper.replace(this.getDiscriminatorFormulaTemplate(), "$PlaceHolder$", alias);
            }
            else {
                lhs = StringHelper.qualifyConditionally(alias, this.getDiscriminatorColumnName());
            }
            final List<String> actualDiscriminatorSQLValues = new ArrayList<String>(discriminatorSQLValues.size());
            for (final String value : discriminatorSQLValues) {
                if (!frag.getValues().contains(value) && !"null".equals(value)) {
                    actualDiscriminatorSQLValues.add(value);
                }
            }
            final StringBuilder sb = new StringBuilder(70 + actualDiscriminatorSQLValues.size() * 10).append(" or ");
            if (!actualDiscriminatorSQLValues.isEmpty()) {
                sb.append(lhs).append(" is not in (");
                sb.append(String.join(",", actualDiscriminatorSQLValues));
                sb.append(") and ");
            }
            sb.append(lhs).append(" is not null");
            frag.getValues().remove("not null");
            return frag.toFragmentString() + sb;
        }
        return frag.toFragmentString();
    }
    
    @Override
    public void applyFilterRestrictions(final Consumer<Predicate> predicateConsumer, final TableGroup tableGroup, final boolean useQualifier, final Map<String, Filter> enabledFilters, final boolean onlyApplyLoadByKeyFilters, final SqlAstCreationState creationState) {
        if (this.filterHelper != null) {
            final FilterAliasGenerator filterAliasGenerator = (useQualifier && tableGroup != null) ? this.getFilterAliasGenerator(tableGroup) : null;
            this.filterHelper.applyEnabledFilters(predicateConsumer, filterAliasGenerator, enabledFilters, onlyApplyLoadByKeyFilters, tableGroup, creationState);
        }
    }
    
    @Override
    public void applyBaseRestrictions(final Consumer<Predicate> predicateConsumer, final TableGroup tableGroup, final boolean useQualifier, final Map<String, Filter> enabledFilters, final boolean onlyApplyLoadByKeyFilters, final Set<String> treatAsDeclarations, final SqlAstCreationState creationState) {
        this.applyFilterRestrictions(predicateConsumer, tableGroup, useQualifier, enabledFilters, onlyApplyLoadByKeyFilters, creationState);
        this.applyWhereRestrictions(predicateConsumer, tableGroup, useQualifier, creationState);
    }
    
    @Override
    public boolean hasWhereRestrictions() {
        return this.sqlWhereStringTemplate != null;
    }
    
    @Override
    public void applyWhereRestrictions(final Consumer<Predicate> predicateConsumer, final TableGroup tableGroup, final boolean useQualifier, final SqlAstCreationState creationState) {
        if (this.sqlWhereStringTemplate != null) {
            final String alias = this.getAliasInWhere(tableGroup, useQualifier);
            final String fragment = StringHelper.replace(this.sqlWhereStringTemplate, "$PlaceHolder$", alias);
            predicateConsumer.accept(new SqlFragmentPredicate(fragment));
        }
    }
    
    private String getAliasInWhere(final TableGroup tableGroup, final boolean useQualifier) {
        if (tableGroup == null) {
            return null;
        }
        final TableReference tableReference = tableGroup.resolveTableReference(this.sqlWhereStringTableExpression);
        if (tableReference == null) {
            return null;
        }
        return (useQualifier && tableReference.getIdentificationVariable() != null) ? tableReference.getIdentificationVariable() : tableReference.getTableId();
    }
    
    @Override
    public String generateFilterConditionAlias(final String rootAlias) {
        return rootAlias;
    }
    
    protected boolean shouldInnerJoinSubclassTable(final int subclassTableNumber, final Set<String> treatAsDeclarations) {
        if (this.isClassOrSuperclassJoin(subclassTableNumber)) {
            return !this.isInverseTable(subclassTableNumber) && !this.isNullableTable(subclassTableNumber);
        }
        return this.isSubclassTableIndicatedByTreatAsDeclarations(subclassTableNumber, treatAsDeclarations);
    }
    
    protected boolean isSubclassTableIndicatedByTreatAsDeclarations(final int subclassTableNumber, final Set<String> treatAsDeclarations) {
        return false;
    }
    
    protected void postConstruct(final Metadata mapping) throws MappingException {
        this.initPropertyPaths(mapping);
    }
    
    @Override
    public void prepareLoaders() {
        this.singleIdLoader = this.buildSingleIdEntityLoader();
        this.multiIdLoader = this.buildMultiIdLoader();
        this.lazyLoadPlanByFetchGroup = this.getLazyLoadPlanByFetchGroup();
        this.logStaticSQL();
    }
    
    private void doLateInit() {
        this.tableMappings = this.buildTableMappings();
        final List<AttributeMapping> insertGeneratedAttributes = this.hasInsertGeneratedProperties() ? GeneratedValuesProcessor.getGeneratedAttributes(this, EventType.INSERT) : Collections.emptyList();
        final List<AttributeMapping> updateGeneratedAttributes = this.hasUpdateGeneratedProperties() ? GeneratedValuesProcessor.getGeneratedAttributes(this, EventType.UPDATE) : Collections.emptyList();
        this.insertGeneratedProperties = this.initInsertGeneratedProperties(insertGeneratedAttributes);
        this.updateGeneratedProperties = this.initUpdateGeneratedProperties(updateGeneratedAttributes);
        this.insertDelegate = this.createInsertDelegate();
        this.updateDelegate = this.createUpdateDelegate();
        if (this.isIdentifierAssignedByInsert()) {
            this.identitySelectString = this.getIdentitySelectString(this.factory.getJdbcServices().getDialect());
        }
        if (this.hasInsertGeneratedProperties()) {
            this.insertGeneratedValuesProcessor = this.createGeneratedValuesProcessor(EventType.INSERT, insertGeneratedAttributes);
        }
        if (this.hasUpdateGeneratedProperties()) {
            this.updateGeneratedValuesProcessor = this.createGeneratedValuesProcessor(EventType.UPDATE, updateGeneratedAttributes);
        }
        this.insertCoordinator = this.buildInsertCoordinator();
        this.updateCoordinator = this.buildUpdateCoordinator();
        this.deleteCoordinator = this.buildDeleteCoordinator();
        this.mergeCoordinator = this.buildMergeCoordinator();
        final int joinSpan = this.getTableSpan();
        this.tableHasColumns = new boolean[joinSpan];
        for (int j = 0; j < joinSpan; ++j) {
            final String tableName = this.getTableName(j);
            final EntityTableMapping tableMapping = this.findTableMapping(tableName);
            this.tableHasColumns[j] = tableMapping.hasColumns();
        }
        this.sqlVersionSelectString = this.generateSelectVersionString();
    }
    
    protected GeneratedValuesMutationDelegate createInsertDelegate() {
        if (this.isIdentifierAssignedByInsert()) {
            final OnExecutionGenerator generator = (OnExecutionGenerator)this.getGenerator();
            return generator.getGeneratedIdentifierDelegate(this);
        }
        return GeneratedValuesHelper.getGeneratedValuesDelegate(this, EventType.INSERT);
    }
    
    protected GeneratedValuesMutationDelegate createUpdateDelegate() {
        return GeneratedValuesHelper.getGeneratedValuesDelegate(this, EventType.UPDATE);
    }
    
    private EntityTableMapping findTableMapping(final String tableName) {
        for (int i = 0; i < this.tableMappings.length; ++i) {
            if (this.tableMappings[i].getTableName().equals(tableName)) {
                return this.tableMappings[i];
            }
        }
        throw new IllegalArgumentException("Unknown table : " + tableName);
    }
    
    protected EntityTableMapping[] buildTableMappings() {
        final LinkedHashMap<String, TableMappingBuilder> tableBuilderMap = new LinkedHashMap<String, TableMappingBuilder>();
        this.visitMutabilityOrderedTables((tableExpression, relativePosition, tableKeyColumnVisitationSupplier) -> {
            final TableMappingBuilder existing = tableBuilderMap.get(tableExpression);
            final boolean inverseTable = this.isInverseTable(relativePosition);
            TableMappingBuilder tableMappingBuilder;
            if (existing == null) {
                final Consumer<SelectableConsumer> selectableConsumerConsumer = tableKeyColumnVisitationSupplier.get();
                final List<EntityTableMapping.KeyColumn> keyColumns = new ArrayList<EntityTableMapping.KeyColumn>();
                selectableConsumerConsumer.accept((selectionIndex, selectableMapping) -> keyColumns.add(new EntityTableMapping.KeyColumn(tableExpression, selectableMapping.getSelectionExpression(), selectableMapping.getWriteExpression(), selectableMapping.isFormula(), selectableMapping.getJdbcMapping())));
                final boolean isIdentifierTable = this.isIdentifierTable(tableExpression);
                final String customInsertSql = (this.customSQLInsert[relativePosition] == null) ? null : this.substituteBrackets(this.customSQLInsert[relativePosition]);
                final String customUpdateSql = (this.customSQLUpdate[relativePosition] == null) ? null : this.substituteBrackets(this.customSQLUpdate[relativePosition]);
                final String customDeleteSql = (this.customSQLDelete[relativePosition] == null) ? null : this.substituteBrackets(this.customSQLDelete[relativePosition]);
                new TableMappingBuilder(tableExpression, relativePosition, new EntityTableMapping.KeyMapping(keyColumns, this.identifierMapping), !isIdentifierTable && this.isNullableTable(relativePosition), inverseTable, isIdentifierTable, this.insertExpectations[relativePosition], customInsertSql, this.insertCallable[relativePosition], this.updateExpectations[relativePosition], customUpdateSql, this.updateCallable[relativePosition], this.isTableCascadeDeleteEnabled(relativePosition), this.deleteExpectations[relativePosition], customDeleteSql, this.deleteCallable[relativePosition], this.entityMetamodel.isDynamicUpdate(), this.entityMetamodel.isDynamicInsert());
                final TableMappingBuilder tableMappingBuilder2;
                tableMappingBuilder = tableMappingBuilder2;
                tableBuilderMap.put(tableExpression, tableMappingBuilder);
            }
            else {
                tableMappingBuilder = existing;
            }
            if (!inverseTable) {
                final List<Integer> attributeIndexes = tableMappingBuilder.attributeIndexes;
                Objects.requireNonNull(attributeIndexes);
                this.collectAttributesIndexesForTable(relativePosition, (Consumer<Integer>)attributeIndexes::add);
            }
            return;
        });
        final EntityTableMapping[] list = new EntityTableMapping[tableBuilderMap.size()];
        int i = 0;
        for (final Map.Entry<String, TableMappingBuilder> entry : tableBuilderMap.entrySet()) {
            list[i++] = entry.getValue().build();
        }
        return list;
    }
    
    protected abstract void visitMutabilityOrderedTables(final MutabilityOrderedTableConsumer p0);
    
    private void collectAttributesIndexesForTable(final int naturalTableIndex, final Consumer<Integer> indexConsumer) {
        this.forEachAttributeMapping((attributeIndex, attributeMapping) -> {
            if (this.isPropertyOfTable(attributeIndex, naturalTableIndex)) {
                indexConsumer.accept(attributeIndex);
            }
        });
    }
    
    protected abstract boolean isIdentifierTable(final String p0);
    
    protected InsertCoordinator buildInsertCoordinator() {
        return new InsertCoordinatorStandard(this, this.factory);
    }
    
    protected UpdateCoordinator buildUpdateCoordinator() {
        for (int i = 0; i < this.attributeMappings.size(); ++i) {
            final AttributeMapping attributeMapping = this.attributeMappings.get(i);
            if (attributeMapping instanceof SingularAttributeMapping) {
                return new UpdateCoordinatorStandard(this, this.factory);
            }
        }
        return new UpdateCoordinatorNoOp(this);
    }
    
    protected UpdateCoordinator buildMergeCoordinator() {
        for (int i = 0; i < this.attributeMappings.size(); ++i) {
            final AttributeMapping attributeMapping = this.attributeMappings.get(i);
            if (attributeMapping instanceof SingularAttributeMapping) {
                return new MergeCoordinator(this, this.factory);
            }
        }
        return new UpdateCoordinatorNoOp(this);
    }
    
    protected DeleteCoordinator buildDeleteCoordinator() {
        if (this.softDeleteMapping == null) {
            return new DeleteCoordinatorStandard(this, this.factory);
        }
        return new DeleteCoordinatorSoft(this, this.factory);
    }
    
    public void addDiscriminatorToInsertGroup(final MutationGroupBuilder insertGroupBuilder) {
    }
    
    public void addSoftDeleteToInsertGroup(final MutationGroupBuilder insertGroupBuilder) {
        if (this.softDeleteMapping != null) {
            final TableInsertBuilder insertBuilder = insertGroupBuilder.getTableDetailsBuilder(this.getIdentifierTableName());
            insertBuilder.addValueColumn(this.softDeleteMapping);
        }
    }
    
    protected String substituteBrackets(final String sql) {
        return new SQLQueryParser(sql, null, this.getFactory()).process();
    }
    
    @Override
    public final void postInstantiate() throws MappingException {
        this.doLateInit();
    }
    
    @Override
    public Object load(final Object id, final Object optionalObject, final LockMode lockMode, final SharedSessionContractImplementor session) {
        return this.load(id, optionalObject, lockMode.toLockOptions(), session);
    }
    
    @Override
    public Object load(final Object id, final Object optionalObject, final LockOptions lockOptions, final SharedSessionContractImplementor session) throws HibernateException {
        return this.doLoad(id, optionalObject, lockOptions, null, session);
    }
    
    @Override
    public Object load(final Object id, final Object optionalObject, final LockOptions lockOptions, final SharedSessionContractImplementor session, final Boolean readOnly) throws HibernateException {
        return this.doLoad(id, optionalObject, lockOptions, readOnly, session);
    }
    
    private Object doLoad(final Object id, final Object optionalObject, final LockOptions lockOptions, final Boolean readOnly, final SharedSessionContractImplementor session) throws HibernateException {
        if (AbstractEntityPersister.LOG.isTraceEnabled()) {
            AbstractEntityPersister.LOG.tracev("Fetching entity: {0}", MessageHelper.infoString(this, id, this.getFactory()));
        }
        final SingleIdEntityLoader<?> loader = this.determineLoaderToUse(session);
        return (optionalObject == null) ? loader.load(id, lockOptions, readOnly, session) : loader.load(id, optionalObject, lockOptions, readOnly, session);
    }
    
    protected SingleIdEntityLoader<?> determineLoaderToUse(final SharedSessionContractImplementor session) {
        if (this.hasNamedQueryLoader()) {
            return this.getSingleIdLoader();
        }
        final LoadQueryInfluencers influencers = session.getLoadQueryInfluencers();
        return this.isAffectedByInfluencers(influencers, true) ? this.buildSingleIdEntityLoader(influencers) : this.getSingleIdLoader();
    }
    
    private boolean hasNamedQueryLoader() {
        return this.queryLoaderName != null;
    }
    
    public SingleIdEntityLoader<?> getSingleIdLoader() {
        return this.singleIdLoader;
    }
    
    @Override
    public Object initializeEnhancedEntityUsedAsProxy(final Object entity, final String nameOfAttributeBeingAccessed, final SharedSessionContractImplementor session) {
        final BytecodeEnhancementMetadata enhancementMetadata = this.getEntityMetamodel().getBytecodeEnhancementMetadata();
        final BytecodeLazyAttributeInterceptor currentInterceptor = enhancementMetadata.extractLazyInterceptor(entity);
        if (!(currentInterceptor instanceof EnhancementAsProxyLazinessInterceptor)) {
            throw new IllegalStateException();
        }
        final EnhancementAsProxyLazinessInterceptor proxyInterceptor = (EnhancementAsProxyLazinessInterceptor)currentInterceptor;
        final EntityKey entityKey = proxyInterceptor.getEntityKey();
        final Object identifier = entityKey.getIdentifier();
        Object loaded = null;
        if (this.canReadFromCache && session.isEventSource()) {
            final LoadEvent loadEvent = new LoadEvent(identifier, entity, session.asEventSource(), false);
            loaded = CacheEntityLoaderHelper.INSTANCE.loadFromSecondLevelCache(loadEvent, this, entityKey);
        }
        if (loaded == null) {
            loaded = this.determineLoaderToUse(session).load(identifier, entity, LockOptions.NONE, session);
        }
        if (loaded == null) {
            final PersistenceContext persistenceContext = session.getPersistenceContext();
            persistenceContext.removeEntry(entity);
            persistenceContext.removeEntity(entityKey);
            this.factory.getEntityNotFoundDelegate().handleEntityNotFound(entityKey.getEntityName(), identifier);
        }
        final LazyAttributeLoadingInterceptor interceptor = enhancementMetadata.injectInterceptor(entity, identifier, session);
        if (nameOfAttributeBeingAccessed == null) {
            return null;
        }
        Object value;
        if (interceptor.isAttributeLoaded(nameOfAttributeBeingAccessed)) {
            value = this.getPropertyValue(entity, nameOfAttributeBeingAccessed);
        }
        else {
            value = this.initializeLazyProperty(nameOfAttributeBeingAccessed, entity, session);
        }
        return interceptor.readObject(entity, nameOfAttributeBeingAccessed, value);
    }
    
    @Override
    public List<?> multiLoad(final Object[] ids, final EventSource session, final MultiIdLoadOptions loadOptions) {
        return this.multiIdLoader.load(ids, loadOptions, session);
    }
    
    @Override
    public void registerAffectingFetchProfile(final String fetchProfileName) {
        if (this.affectingFetchProfileNames == null) {
            this.affectingFetchProfileNames = new HashSet<String>();
        }
        this.affectingFetchProfileNames.add(fetchProfileName);
    }
    
    @Override
    public boolean isAffectedByEntityGraph(final LoadQueryInfluencers loadQueryInfluencers) {
        final RootGraphImplementor<?> graph = loadQueryInfluencers.getEffectiveEntityGraph().getGraph();
        return graph != null && graph.appliesTo(this.getFactory().getJpaMetamodel().entity(this.getEntityName()));
    }
    
    @Override
    public boolean isAffectedByEnabledFetchProfiles(final LoadQueryInfluencers loadQueryInfluencers) {
        if (this.affectingFetchProfileNames != null && loadQueryInfluencers.hasEnabledFetchProfiles()) {
            for (final String profileName : loadQueryInfluencers.getEnabledFetchProfileNames()) {
                if (this.affectingFetchProfileNames.contains(profileName)) {
                    return true;
                }
            }
        }
        return false;
    }
    
    @Override
    public boolean isAffectedByEnabledFilters(final LoadQueryInfluencers loadQueryInfluencers, final boolean onlyApplyForLoadByKeyFilters) {
        return this.filterHelper != null && loadQueryInfluencers.hasEnabledFilters() && (this.filterHelper.isAffectedBy(loadQueryInfluencers.getEnabledFilters(), onlyApplyForLoadByKeyFilters) || this.isAffectedByEnabledFilters(new HashSet<ManagedMappingType>(), loadQueryInfluencers, onlyApplyForLoadByKeyFilters));
    }
    
    @Override
    public boolean isSubclassPropertyNullable(final int i) {
        return this.subclassPropertyNullabilityClosure[i];
    }
    
    @Override
    public int[] findDirty(final Object[] currentState, final Object[] previousState, final Object entity, final SharedSessionContractImplementor session) throws HibernateException {
        final int[] props = DirtyHelper.findDirty(this.entityMetamodel.getDirtyCheckablePropertyTypes(), currentState, previousState, this.propertyColumnUpdateable, session);
        if (props == null) {
            return null;
        }
        this.logDirtyProperties(props);
        return props;
    }
    
    @Override
    public int[] findModified(final Object[] old, final Object[] current, final Object entity, final SharedSessionContractImplementor session) throws HibernateException {
        final int[] props = DirtyHelper.findModified(this.entityMetamodel.getProperties(), current, old, this.propertyColumnUpdateable, this.getPropertyUpdateability(), session);
        if (props == null) {
            return null;
        }
        this.logDirtyProperties(props);
        return props;
    }
    
    public boolean[] getPropertyUpdateability(final Object entity) {
        return this.hasUninitializedLazyProperties(entity) ? this.getNonLazyPropertyUpdateability() : this.getPropertyUpdateability();
    }
    
    private void logDirtyProperties(final int[] props) {
        if (AbstractEntityPersister.LOG.isTraceEnabled()) {
            for (int length = props.length, i = 0; i < length; ++i) {
                final int prop = props[i];
                final String propertyName = this.getAttributeMapping(prop).getAttributeName();
                AbstractEntityPersister.LOG.trace(StringHelper.qualify(this.getEntityName(), propertyName) + " is dirty");
            }
        }
    }
    
    @Override
    public SessionFactoryImplementor getFactory() {
        return this.factory;
    }
    
    @Override
    public EntityMetamodel getEntityMetamodel() {
        return this.entityMetamodel;
    }
    
    @Override
    public boolean canReadFromCache() {
        return this.canReadFromCache;
    }
    
    @Override
    public boolean canWriteToCache() {
        return this.canWriteToCache;
    }
    
    @Override
    public boolean hasCache() {
        return this.canWriteToCache;
    }
    
    @Override
    public EntityDataAccess getCacheAccessStrategy() {
        return this.cacheAccessStrategy;
    }
    
    @Override
    public CacheEntryStructure getCacheEntryStructure() {
        return this.cacheEntryHelper.getCacheEntryStructure();
    }
    
    @Override
    public CacheEntry buildCacheEntry(final Object entity, final Object[] state, final Object version, final SharedSessionContractImplementor session) {
        return this.cacheEntryHelper.buildCacheEntry(entity, state, version, session);
    }
    
    @Override
    public boolean hasNaturalIdCache() {
        return this.naturalIdRegionAccessStrategy != null;
    }
    
    @Override
    public NaturalIdDataAccess getNaturalIdCacheAccessStrategy() {
        return this.naturalIdRegionAccessStrategy;
    }
    
    @Override
    public final String getEntityName() {
        return this.entityMetamodel.getName();
    }
    
    @Override
    public EntityType getEntityType() {
        return this.entityMetamodel.getEntityType();
    }
    
    public boolean isPolymorphic() {
        return this.entityMetamodel.isPolymorphic();
    }
    
    @Override
    public boolean isInherited() {
        return this.entityMetamodel.isInherited();
    }
    
    @Override
    public boolean hasCascades() {
        return this.entityMetamodel.hasCascades();
    }
    
    @Override
    public boolean hasCascadeDelete() {
        return this.entityMetamodel.hasCascadeDelete();
    }
    
    @Override
    public boolean hasOwnedCollections() {
        return this.entityMetamodel.hasOwnedCollections();
    }
    
    @Override
    public boolean hasIdentifierProperty() {
        return !this.entityMetamodel.getIdentifierProperty().isVirtual();
    }
    
    @Override
    public BasicType<?> getVersionType() {
        return (this.entityMetamodel.getVersionProperty() == null) ? null : ((BasicType)this.entityMetamodel.getVersionProperty().getType());
    }
    
    @Override
    public int getVersionProperty() {
        return this.entityMetamodel.getVersionPropertyIndex();
    }
    
    @Override
    public boolean isVersioned() {
        return this.entityMetamodel.isVersioned();
    }
    
    @Override
    public boolean isIdentifierAssignedByInsert() {
        return this.entityMetamodel.getIdentifierProperty().isIdentifierAssignedByInsert();
    }
    
    @Override
    public boolean hasLazyProperties() {
        return this.entityMetamodel.hasLazyProperties();
    }
    
    @Override
    public void afterReassociate(final Object entity, final SharedSessionContractImplementor session) {
        final BytecodeEnhancementMetadata metadata = this.getEntityMetamodel().getBytecodeEnhancementMetadata();
        if (metadata.isEnhancedForLazyLoading()) {
            final BytecodeLazyAttributeInterceptor interceptor = metadata.extractLazyInterceptor(entity);
            if (interceptor == null) {
                metadata.injectInterceptor(entity, this.getIdentifier(entity, session), session);
            }
            else {
                interceptor.setSession(session);
            }
        }
        this.handleNaturalIdReattachment(entity, session);
    }
    
    private void handleNaturalIdReattachment(final Object entity, final SharedSessionContractImplementor session) {
        if (this.naturalIdMapping == null) {
            return;
        }
        if (!this.naturalIdMapping.isMutable()) {
            return;
        }
        final PersistenceContext persistenceContext = session.getPersistenceContextInternal();
        final NaturalIdResolutions naturalIdResolutions = persistenceContext.getNaturalIdResolutions();
        final Object id = this.getIdentifier(entity, session);
        final Object[] entitySnapshot = persistenceContext.getDatabaseSnapshot(id, this);
        final Object naturalIdSnapshot = (entitySnapshot == StatefulPersistenceContext.NO_ROW) ? null : this.naturalIdMapping.extractNaturalIdFromEntityState(entitySnapshot);
        naturalIdResolutions.removeSharedResolution(id, naturalIdSnapshot, this, false);
        final Object naturalId = this.naturalIdMapping.extractNaturalIdFromEntity(entity);
        naturalIdResolutions.manageLocalResolution(id, naturalId, this, CachedNaturalIdValueSource.UPDATE);
    }
    
    @Override
    public Boolean isTransient(final Object entity, final SharedSessionContractImplementor session) throws HibernateException {
        final Object id = this.getIdentifier(entity, session);
        if (id == null) {
            return true;
        }
        if (this.isVersioned()) {
            final Object version = this.getVersion(entity);
            final Boolean isUnsaved = this.versionMapping.getUnsavedStrategy().isUnsaved(version);
            if (isUnsaved != null) {
                if (isUnsaved) {
                    final PersistenceContext persistenceContext;
                    if (version == null && (persistenceContext = session.getPersistenceContext()).hasLoadContext() && !persistenceContext.getLoadContexts().isLoadingFinished()) {
                        final EntityHolder holder = persistenceContext.getEntityHolder(new EntityKey(id, this));
                        if (holder != null && holder.isEventuallyInitialized() && holder.getEntity() == entity) {
                            return false;
                        }
                    }
                    final Generator identifierGenerator = this.getGenerator();
                    if (identifierGenerator != null && !(identifierGenerator instanceof ForeignGenerator)) {
                        final Boolean unsaved = this.identifierMapping.getUnsavedStrategy().isUnsaved(id);
                        if (unsaved != null && !unsaved) {
                            throw new PropertyValueException("Detached entity with generated id '" + id + "' has an uninitialized version value '" + version, this.getEntityName(), this.getVersionColumnName());
                        }
                    }
                }
                return isUnsaved;
            }
        }
        final Boolean result = this.identifierMapping.getUnsavedStrategy().isUnsaved(id);
        if (result != null) {
            return result;
        }
        if (session.getCacheMode().isGetEnabled() && this.canReadFromCache()) {
            final EntityDataAccess cache = this.getCacheAccessStrategy();
            final Object ck = cache.generateCacheKey(id, this, session.getFactory(), session.getTenantIdentifier());
            final Object ce = CacheHelper.fromSharedCache(session, ck, this, this.getCacheAccessStrategy());
            if (ce != null) {
                return false;
            }
        }
        return null;
    }
    
    @Override
    public boolean hasCollections() {
        return this.entityMetamodel.hasCollections();
    }
    
    @Override
    public boolean hasMutableProperties() {
        return this.entityMetamodel.hasMutableProperties();
    }
    
    @Override
    public boolean isMutable() {
        return this.entityMetamodel.isMutable();
    }
    
    @Override
    public boolean isAbstract() {
        return this.entityMetamodel.isAbstract();
    }
    
    @Override
    public boolean hasSubclasses() {
        return this.entityMetamodel.hasSubclasses();
    }
    
    @Override
    public boolean hasProxy() {
        return this.entityMetamodel.isLazy() && !this.entityMetamodel.getBytecodeEnhancementMetadata().isEnhancedForLazyLoading();
    }
    
    @Deprecated
    @Override
    public IdentifierGenerator getIdentifierGenerator() throws HibernateException {
        return this.entityMetamodel.getIdentifierProperty().getIdentifierGenerator();
    }
    
    @Override
    public Generator getGenerator() {
        return this.entityMetamodel.getIdentifierProperty().getGenerator();
    }
    
    @Override
    public BeforeExecutionGenerator getVersionGenerator() {
        return this.versionGenerator;
    }
    
    @Override
    public String getRootEntityName() {
        return this.entityMetamodel.getRootName();
    }
    
    @Deprecated
    @Override
    public ClassMetadata getClassMetadata() {
        return this;
    }
    
    @Override
    public String getMappedSuperclass() {
        return this.entityMetamodel.getSuperclass();
    }
    
    @Override
    public boolean isExplicitPolymorphism() {
        return this.entityMetamodel.isExplicitPolymorphism();
    }
    
    @Override
    public boolean isConcreteProxy() {
        return this.concreteProxy;
    }
    
    @Override
    public EntityMappingType resolveConcreteProxyTypeForId(final Object id, final SharedSessionContractImplementor session) {
        if (!this.concreteProxy) {
            return this;
        }
        EntityConcreteTypeLoader concreteTypeLoader = this.concreteTypeLoader;
        if (concreteTypeLoader == null) {
            concreteTypeLoader = (this.concreteTypeLoader = new EntityConcreteTypeLoader(this, session.getFactory()));
        }
        return concreteTypeLoader.getConcreteType(id, session);
    }
    
    @Override
    public String[] getKeyColumnNames() {
        return this.getIdentifierColumnNames();
    }
    
    @Override
    public String getName() {
        return this.getEntityName();
    }
    
    @Override
    public boolean isCollection() {
        return false;
    }
    
    @Override
    public boolean consumesEntityAlias() {
        return true;
    }
    
    @Override
    public boolean consumesCollectionAlias() {
        return false;
    }
    
    @Deprecated
    @Override
    public Type getPropertyType(final String propertyName) throws MappingException {
        return this.propertyMapping.toType(propertyName);
    }
    
    @Override
    public Type getType() {
        return this.entityMetamodel.getEntityType();
    }
    
    @Override
    public boolean isSelectBeforeUpdateRequired() {
        return this.entityMetamodel.isSelectBeforeUpdate();
    }
    
    @Override
    public final OptimisticLockStyle optimisticLockStyle() {
        return this.entityMetamodel.getOptimisticLockStyle();
    }
    
    @Override
    public Object createProxy(final Object id, final SharedSessionContractImplementor session) throws HibernateException {
        return this.representationStrategy.getProxyFactory().getProxy(id, session);
    }
    
    @Override
    public String toString() {
        return StringHelper.unqualify(this.getClass().getName()) + "(" + this.entityMetamodel.getName();
    }
    
    @Override
    public boolean isInstrumented() {
        return this.entityMetamodel.getBytecodeEnhancementMetadata().isEnhancedForLazyLoading();
    }
    
    @Override
    public boolean hasInsertGeneratedProperties() {
        return this.entityMetamodel.hasInsertGeneratedValues();
    }
    
    @Override
    public boolean hasUpdateGeneratedProperties() {
        return this.entityMetamodel.hasUpdateGeneratedValues();
    }
    
    @Override
    public boolean isVersionPropertyGenerated() {
        return this.isVersioned() && (this.isVersionGeneratedOnExecution() || this.isVersionGeneratedBeforeExecution());
    }
    
    @Override
    public boolean isVersionPropertyInsertable() {
        return this.isVersioned() && this.getPropertyInsertability()[this.getVersionProperty()];
    }
    
    public boolean isVersionGeneratedOnExecution() {
        final Generator strategy = this.getEntityMetamodel().getGenerators()[this.getVersionProperty()];
        return strategy != null && strategy.generatesSometimes() && strategy.generatedOnExecution();
    }
    
    public boolean isVersionGeneratedBeforeExecution() {
        final Generator strategy = this.getEntityMetamodel().getGenerators()[this.getVersionProperty()];
        return strategy != null && strategy.generatesSometimes() && !strategy.generatedOnExecution();
    }
    
    @Override
    public void afterInitialize(final Object entity, final SharedSessionContractImplementor session) {
        if (ManagedTypeHelper.isPersistentAttributeInterceptable(entity) && this.getRepresentationStrategy().getMode() == RepresentationMode.POJO) {
            final BytecodeLazyAttributeInterceptor interceptor = this.getEntityMetamodel().getBytecodeEnhancementMetadata().extractLazyInterceptor(entity);
            assert interceptor != null;
            if (interceptor.getLinkedSession() == null) {
                interceptor.setSession(session);
            }
        }
        ManagedTypeHelper.processIfSelfDirtinessTracker(entity, AbstractEntityPersister::clearDirtyAttributes);
        ManagedTypeHelper.processIfManagedEntity(entity, AbstractEntityPersister::useTracker);
    }
    
    private static void clearDirtyAttributes(final SelfDirtinessTracker entity) {
        entity.$$_hibernate_clearDirtyAttributes();
    }
    
    private static void useTracker(final ManagedEntity entity) {
        entity.$$_hibernate_setUseTracker(true);
    }
    
    @Override
    public String[] getPropertyNames() {
        return this.entityMetamodel.getPropertyNames();
    }
    
    @Override
    public Type[] getPropertyTypes() {
        return this.entityMetamodel.getPropertyTypes();
    }
    
    @Override
    public boolean[] getPropertyLaziness() {
        return this.entityMetamodel.getPropertyLaziness();
    }
    
    @Override
    public boolean[] getPropertyUpdateability() {
        return this.entityMetamodel.getPropertyUpdateability();
    }
    
    @Override
    public boolean[] getPropertyCheckability() {
        return this.entityMetamodel.getPropertyCheckability();
    }
    
    public boolean[] getNonLazyPropertyUpdateability() {
        return this.entityMetamodel.getNonlazyPropertyUpdateability();
    }
    
    @Override
    public boolean[] getPropertyInsertability() {
        return this.entityMetamodel.getPropertyInsertability();
    }
    
    @Override
    public boolean[] getPropertyNullability() {
        return this.entityMetamodel.getPropertyNullability();
    }
    
    @Override
    public boolean[] getPropertyVersionability() {
        return this.entityMetamodel.getPropertyVersionability();
    }
    
    @Override
    public CascadeStyle[] getPropertyCascadeStyles() {
        return this.entityMetamodel.getCascadeStyles();
    }
    
    @Override
    public boolean isPropertySelectable(final int propertyNumber) {
        return this.getAttributeMapping(propertyNumber).getAttributeMetadata().isSelectable();
    }
    
    @Override
    public final Class<?> getMappedClass() {
        return this.getMappedJavaType().getJavaTypeClass();
    }
    
    @Override
    public boolean implementsLifecycle() {
        return this.implementsLifecycle;
    }
    
    @Override
    public Class<?> getConcreteProxyClass() {
        final JavaType<?> proxyJavaType = this.getRepresentationStrategy().getProxyJavaType();
        return (proxyJavaType != null) ? proxyJavaType.getJavaTypeClass() : this.javaType.getJavaTypeClass();
    }
    
    @Override
    public void setPropertyValues(final Object object, final Object[] values) {
        if (this.accessOptimizer != null) {
            this.accessOptimizer.setPropertyValues(object, values);
        }
        else {
            final BytecodeEnhancementMetadata enhancementMetadata = this.entityMetamodel.getBytecodeEnhancementMetadata();
            final AttributeMappingsList attributeMappings = this.getAttributeMappings();
            if (enhancementMetadata.isEnhancedForLazyLoading()) {
                for (int i = 0; i < attributeMappings.size(); ++i) {
                    final Object value = values[i];
                    if (value != AbstractEntityPersister.UNFETCHED_PROPERTY) {
                        this.setterCache[i].set(object, value);
                    }
                }
            }
            else {
                for (int i = 0; i < attributeMappings.size(); ++i) {
                    this.setterCache[i].set(object, values[i]);
                }
            }
        }
    }
    
    @Override
    public void setPropertyValue(final Object object, final int i, final Object value) {
        this.setterCache[i].set(object, value);
    }
    
    @Override
    public Object[] getPropertyValues(final Object object) {
        if (this.accessOptimizer != null) {
            return this.accessOptimizer.getPropertyValues(object);
        }
        final BytecodeEnhancementMetadata enhancementMetadata = this.entityMetamodel.getBytecodeEnhancementMetadata();
        final AttributeMappingsList attributeMappings = this.getAttributeMappings();
        final Object[] values = new Object[attributeMappings.size()];
        if (enhancementMetadata.isEnhancedForLazyLoading()) {
            final LazyAttributesMetadata lazyAttributesMetadata = enhancementMetadata.getLazyAttributesMetadata();
            for (int i = 0; i < attributeMappings.size(); ++i) {
                final AttributeMapping attributeMapping = attributeMappings.get(i);
                if (!lazyAttributesMetadata.isLazyAttribute(attributeMapping.getAttributeName()) || enhancementMetadata.isAttributeLoaded(object, attributeMapping.getAttributeName())) {
                    values[i] = this.getterCache[i].get(object);
                }
                else {
                    values[i] = LazyPropertyInitializer.UNFETCHED_PROPERTY;
                }
            }
        }
        else {
            for (int j = 0; j < attributeMappings.size(); ++j) {
                values[j] = this.getterCache[j].get(object);
            }
        }
        return values;
    }
    
    @Override
    public Object getPropertyValue(final Object object, final int i) {
        return this.getterCache[i].get(object);
    }
    
    @Override
    public Object getPropertyValue(final Object object, final String propertyName) {
        final int dotIndex = propertyName.indexOf(46);
        final String basePropertyName = (dotIndex == -1) ? propertyName : propertyName.substring(0, dotIndex);
        final AttributeMapping attributeMapping = this.findAttributeMapping(basePropertyName);
        ManagedMappingType baseValueType = null;
        Object baseValue = null;
        if (attributeMapping != null) {
            baseValue = this.getterCache[attributeMapping.getStateArrayPosition()].get(object);
            if (dotIndex != -1) {
                baseValueType = (ManagedMappingType)attributeMapping.getMappedType();
            }
        }
        else if (this.identifierMapping instanceof NonAggregatedIdentifierMapping) {
            final AttributeMapping mapping = ((NonAggregatedIdentifierMapping)this.identifierMapping).findSubPart(propertyName, null).asAttributeMapping();
            if (mapping != null) {
                baseValue = mapping.getValue(object);
                if (dotIndex != -1) {
                    baseValueType = (ManagedMappingType)mapping.getMappedType();
                }
            }
        }
        return this.getPropertyValue(baseValue, baseValueType, propertyName, dotIndex);
    }
    
    private Object getPropertyValue(Object baseValue, ManagedMappingType baseValueType, final String propertyName, final int dotIndex) {
        if (baseValueType == null) {
            return baseValue;
        }
        final int nextDotIndex = propertyName.indexOf(46, dotIndex + 1);
        final int endIndex = (nextDotIndex == -1) ? propertyName.length() : nextDotIndex;
        final AttributeMapping attributeMapping = baseValueType.findAttributeMapping(propertyName.substring(dotIndex + 1, endIndex));
        baseValue = attributeMapping.getValue(baseValue);
        baseValueType = ((nextDotIndex == -1) ? null : ((ManagedMappingType)attributeMapping.getMappedType()));
        return this.getPropertyValue(baseValue, baseValueType, propertyName, nextDotIndex);
    }
    
    @Override
    public Object getIdentifier(final Object entity, final SharedSessionContractImplementor session) {
        return this.identifierMapping.getIdentifier(entity);
    }
    
    @Override
    public Object getIdentifier(final Object entity, final MergeContext mergeContext) {
        return this.identifierMapping.getIdentifier(entity, mergeContext);
    }
    
    @Override
    public void setIdentifier(final Object entity, final Object id, final SharedSessionContractImplementor session) {
        this.identifierMapping.setIdentifier(entity, id, session);
    }
    
    @Override
    public Object getVersion(final Object object) {
        return (this.getVersionMapping() == null) ? null : this.getVersionMapping().getVersionAttribute().getPropertyAccess().getGetter().get(object);
    }
    
    @Override
    public Object instantiate(final Object id, final SharedSessionContractImplementor session) {
        final Object instance = this.getRepresentationStrategy().getInstantiator().instantiate(session.getFactory());
        this.linkToSession(instance, session);
        if (id != null) {
            this.setIdentifier(instance, id, session);
        }
        return instance;
    }
    
    protected void linkToSession(final Object entity, final SharedSessionContractImplementor session) {
        if (session != null) {
            ManagedTypeHelper.processIfPersistentAttributeInterceptable(entity, this::setSession, session);
        }
    }
    
    private void setSession(final PersistentAttributeInterceptable entity, final SharedSessionContractImplementor session) {
        final BytecodeLazyAttributeInterceptor interceptor = this.getEntityMetamodel().getBytecodeEnhancementMetadata().extractLazyInterceptor(entity);
        if (interceptor != null) {
            interceptor.setSession(session);
        }
    }
    
    @Override
    public boolean isInstance(final Object object) {
        return this.getRepresentationStrategy().getInstantiator().isInstance(object, this.getFactory());
    }
    
    @Override
    public boolean hasUninitializedLazyProperties(final Object object) {
        return this.entityMetamodel.getBytecodeEnhancementMetadata().hasUnFetchedAttributes(object);
    }
    
    @Override
    public void resetIdentifier(final Object entity, final Object currentId, final Object currentVersion, final SharedSessionContractImplementor session) {
        if (this.entityMetamodel.getIdentifierProperty().getGenerator() instanceof Assigned) {
            return;
        }
        final Object defaultIdentifier = this.identifierMapping.getUnsavedStrategy().getDefaultValue(currentId);
        this.setIdentifier(entity, defaultIdentifier, session);
        if (this.versionMapping != null) {
            final Object defaultVersion = this.versionMapping.getUnsavedStrategy().getDefaultValue(currentVersion);
            this.versionMapping.getVersionAttribute().getPropertyAccess().getSetter().set(entity, defaultVersion);
        }
    }
    
    @Override
    public EntityPersister getSubclassEntityPersister(final Object instance, final SessionFactoryImplementor factory) {
        if (instance != null && this.hasSubclasses() && !this.getRepresentationStrategy().getInstantiator().isSameClass(instance, factory)) {
            for (final EntityMappingType subclassMappingType : this.subclassMappingTypes.values()) {
                if (subclassMappingType.getEntityPersister().getRepresentationStrategy().getInstantiator().isSameClass(instance, factory)) {
                    return subclassMappingType.getEntityPersister();
                }
            }
        }
        return this;
    }
    
    @Deprecated(since = "6.0")
    @Override
    public boolean isMultiTable() {
        return this.hasMultipleTables();
    }
    
    protected boolean hasMultipleTables() {
        return false;
    }
    
    public int getPropertySpan() {
        return this.entityMetamodel.getPropertySpan();
    }
    
    @Override
    public Object[] getPropertyValuesToInsert(final Object entity, final Map<Object, Object> mergeMap, final SharedSessionContractImplementor session) throws HibernateException {
        if (this.shouldGetAllProperties(entity) && this.accessOptimizer != null) {
            return this.accessOptimizer.getPropertyValues(entity);
        }
        final Object[] result = new Object[this.attributeMappings.size()];
        for (int i = 0; i < this.attributeMappings.size(); ++i) {
            result[i] = this.getterCache[i].getForInsert(entity, mergeMap, session);
        }
        return result;
    }
    
    protected boolean shouldGetAllProperties(final Object entity) {
        final BytecodeEnhancementMetadata metadata = this.getEntityMetamodel().getBytecodeEnhancementMetadata();
        return !metadata.isEnhancedForLazyLoading() || !metadata.hasUnFetchedAttributes(entity);
    }
    
    @Override
    public void processInsertGeneratedProperties(final Object id, final Object entity, final Object[] state, final GeneratedValues generatedValues, final SharedSessionContractImplementor session) {
        if (this.insertGeneratedValuesProcessor == null) {
            throw new UnsupportedOperationException("Entity has no insert-generated properties - `" + this.getEntityName());
        }
        this.insertGeneratedValuesProcessor.processGeneratedValues(entity, id, state, generatedValues, session);
    }
    
    protected List<? extends ModelPart> initInsertGeneratedProperties(final List<AttributeMapping> generatedAttributes) {
        final int originalSize = generatedAttributes.size();
        final List<ModelPart> generatedBasicAttributes = new ArrayList<ModelPart>(originalSize);
        for (final AttributeMapping generatedAttribute : generatedAttributes) {
            if (generatedAttribute.asBasicValuedModelPart() != null && generatedAttribute.getContainingTableExpression().equals(this.getRootTableName())) {
                generatedBasicAttributes.add(generatedAttribute);
            }
        }
        final List<ModelPart> identifierList = (List<ModelPart>)(this.isIdentifierAssignedByInsert() ? List.of(this.getIdentifierMapping()) : Collections.emptyList());
        if (originalSize > 0 && generatedBasicAttributes.size() == originalSize) {
            return Collections.unmodifiableList((List<? extends ModelPart>)CollectionHelper.combine((List<? extends T>)identifierList, (List<? extends T>)generatedBasicAttributes));
        }
        return identifierList;
    }
    
    @Override
    public List<? extends ModelPart> getInsertGeneratedProperties() {
        return this.insertGeneratedProperties;
    }
    
    @Override
    public void processUpdateGeneratedProperties(final Object id, final Object entity, final Object[] state, final GeneratedValues generatedValues, final SharedSessionContractImplementor session) {
        if (this.updateGeneratedValuesProcessor == null) {
            throw new AssertionFailure("Entity has no update-generated properties - `" + this.getEntityName());
        }
        this.updateGeneratedValuesProcessor.processGeneratedValues(entity, id, state, generatedValues, session);
    }
    
    protected List<? extends ModelPart> initUpdateGeneratedProperties(final List<AttributeMapping> generatedAttributes) {
        final int originalSize = generatedAttributes.size();
        final List<ModelPart> generatedBasicAttributes = new ArrayList<ModelPart>(originalSize);
        for (final AttributeMapping generatedAttribute : generatedAttributes) {
            if (generatedAttribute instanceof SelectableMapping && ((SelectableMapping)generatedAttribute).getContainingTableExpression().equals(this.getSubclassTableName(0))) {
                generatedBasicAttributes.add(generatedAttribute);
            }
        }
        if (generatedBasicAttributes.size() == originalSize) {
            return Collections.unmodifiableList((List<? extends ModelPart>)generatedBasicAttributes);
        }
        return Collections.emptyList();
    }
    
    @Override
    public List<? extends ModelPart> getUpdateGeneratedProperties() {
        return this.updateGeneratedProperties;
    }
    
    @Override
    public String getIdentifierPropertyName() {
        return this.entityMetamodel.getIdentifierProperty().getName();
    }
    
    @Override
    public Type getIdentifierType() {
        return this.entityMetamodel.getIdentifierProperty().getType();
    }
    
    @Override
    public boolean hasSubselectLoadableCollections() {
        return this.hasSubselectLoadableCollections;
    }
    
    @Override
    public boolean hasCollectionNotReferencingPK() {
        return this.hasCollectionNotReferencingPK;
    }
    
    @Override
    public int[] getNaturalIdentifierProperties() {
        return this.entityMetamodel.getNaturalIdentifierProperties();
    }
    
    protected void verifyHasNaturalId() {
        if (!this.hasNaturalIdentifier()) {
            throw new HibernateException("Entity does not define a natural id : " + this.getEntityName());
        }
    }
    
    @Override
    public Object getNaturalIdentifierSnapshot(final Object id, final SharedSessionContractImplementor session) {
        this.verifyHasNaturalId();
        if (AbstractEntityPersister.LOG.isTraceEnabled()) {
            AbstractEntityPersister.LOG.tracef("Getting current natural-id snapshot state for `%s#%s", this.getEntityName(), id);
        }
        return this.getNaturalIdLoader().resolveIdToNaturalId(id, session);
    }
    
    @Override
    public NaturalIdLoader<?> getNaturalIdLoader() {
        this.verifyHasNaturalId();
        if (this.naturalIdLoader == null) {
            this.naturalIdLoader = this.naturalIdMapping.makeLoader(this);
        }
        return this.naturalIdLoader;
    }
    
    @Override
    public MultiNaturalIdLoader<?> getMultiNaturalIdLoader() {
        this.verifyHasNaturalId();
        if (this.multiNaturalIdLoader == null) {
            this.multiNaturalIdLoader = this.naturalIdMapping.makeMultiLoader(this);
        }
        return this.multiNaturalIdLoader;
    }
    
    @Override
    public Object loadEntityIdByNaturalId(final Object[] naturalIdValues, final LockOptions lockOptions, final SharedSessionContractImplementor session) {
        this.verifyHasNaturalId();
        if (AbstractEntityPersister.LOG.isTraceEnabled()) {
            AbstractEntityPersister.LOG.tracef("Resolving natural-id [%s] to id : %s ", Arrays.asList(naturalIdValues), MessageHelper.infoString(this));
        }
        return this.getNaturalIdLoader().resolveNaturalIdToId(naturalIdValues, session);
    }
    
    @Override
    public boolean hasNaturalIdentifier() {
        return this.entityMetamodel.hasNaturalIdentifier();
    }
    
    @Override
    public void setPropertyValue(final Object object, final String propertyName, final Object value) {
        final AttributeMapping attributeMapping = this.findSubPart(propertyName, this).asAttributeMapping();
        this.setterCache[attributeMapping.getStateArrayPosition()].set(object, value);
    }
    
    public static int getTableId(final String tableName, final String[] tables) {
        for (int j = 0; j < tables.length; ++j) {
            if (tableName.equalsIgnoreCase(tables[j])) {
                return j;
            }
        }
        throw new AssertionFailure("Table " + tableName + " not found");
    }
    
    @Override
    public EntityRepresentationStrategy getRepresentationStrategy() {
        return this.representationStrategy;
    }
    
    @Override
    public BytecodeEnhancementMetadata getInstrumentationMetadata() {
        return this.getBytecodeEnhancementMetadata();
    }
    
    @Override
    public BytecodeEnhancementMetadata getBytecodeEnhancementMetadata() {
        return this.entityMetamodel.getBytecodeEnhancementMetadata();
    }
    
    @Override
    public String getTableAliasForColumn(final String columnName, final String rootAlias) {
        return generateTableAlias(rootAlias, this.determineTableNumberForColumn(columnName));
    }
    
    public int determineTableNumberForColumn(final String columnName) {
        return 0;
    }
    
    protected String determineTableName(final Table table) {
        return MappingModelCreationHelper.getTableIdentifierExpression(table, this.factory);
    }
    
    @Override
    public EntityEntryFactory getEntityEntryFactory() {
        return this.entityEntryFactory;
    }
    
    @Override
    public void forEachAttributeMapping(final Consumer<? super AttributeMapping> action) {
        this.attributeMappings.forEach(action);
    }
    
    @Override
    public void forEachAttributeMapping(final IndexedConsumer<? super AttributeMapping> consumer) {
        this.attributeMappings.indexedForEach(consumer);
    }
    
    @Override
    public void prepareMappingModel(final MappingModelCreationProcess creationProcess) {
        if (this.identifierMapping != null) {
            return;
        }
        final RuntimeModelCreationContext creationContext = creationProcess.getCreationContext();
        final PersistentClass bootEntityDescriptor = creationContext.getBootModel().getEntityBinding(this.getEntityName());
        if (this.superMappingType != null) {
            ((InFlightEntityMappingType)this.superMappingType).prepareMappingModel(creationProcess);
            if (this.shouldProcessSuperMapping()) {
                this.discriminatorMapping = this.superMappingType.getDiscriminatorMapping();
                this.identifierMapping = this.superMappingType.getIdentifierMapping();
                this.naturalIdMapping = this.superMappingType.getNaturalIdMapping();
                this.versionMapping = this.superMappingType.getVersionMapping();
                this.rowIdMapping = this.superMappingType.getRowIdMapping();
                this.softDeleteMapping = this.superMappingType.getSoftDeleteMapping();
            }
            else {
                this.prepareMappingModel(creationProcess, bootEntityDescriptor);
            }
        }
        else {
            this.prepareMappingModel(creationProcess, bootEntityDescriptor);
        }
        final EntityMetamodel currentEntityMetamodel = this.getEntityMetamodel();
        if (currentEntityMetamodel.isVersioned()) {
            final BeforeExecutionGenerator generator = currentEntityMetamodel.getVersionGenerator();
            this.versionGenerator = ((generator == null) ? new VersionGeneration(this.versionMapping) : generator);
        }
        int stateArrayPosition = this.getStateArrayInitialPosition(creationProcess);
        final NonIdentifierAttribute[] properties = currentEntityMetamodel.getProperties();
        final AttributeMappingsMap.Builder mappingsBuilder = AttributeMappingsMap.builder();
        int fetchableIndex = this.getFetchableIndexOffset();
        for (int i = 0; i < currentEntityMetamodel.getPropertySpan(); ++i) {
            final NonIdentifierAttribute runtimeAttrDefinition = properties[i];
            final Property bootProperty = bootEntityDescriptor.getProperty(runtimeAttrDefinition.getName());
            if (this.superMappingType == null || this.superMappingType.findAttributeMapping(bootProperty.getName()) == null) {
                mappingsBuilder.put(runtimeAttrDefinition.getName(), this.generateNonIdAttributeMapping(runtimeAttrDefinition, bootProperty, stateArrayPosition++, fetchableIndex++, creationProcess));
            }
            this.declaredAttributeMappings = mappingsBuilder.build();
        }
        this.getAttributeMappings();
        this.postProcessAttributeMappings(creationProcess, bootEntityDescriptor);
        final ReflectionOptimizer reflectionOptimizer = this.representationStrategy.getReflectionOptimizer();
        this.accessOptimizer = ((reflectionOptimizer != null) ? reflectionOptimizer.getAccessOptimizer() : null);
        creationProcess.registerInitializationCallback("Entity(" + this.getEntityName() + ") `staticFetchableList` generator", () -> {
            final ImmutableAttributeMappingList.Builder obj;
            final ImmutableAttributeMappingList.Builder builder = obj = new ImmutableAttributeMappingList.Builder(this.attributeMappings.size());
            Objects.requireNonNull(obj);
            this.visitSubTypeAttributeMappings(obj::add);
            if (!AbstractEntityPersister.$assertionsDisabled && this.superMappingType == null && !builder.assertFetchableIndexes()) {
                throw new AssertionError();
            }
            else {
                this.staticFetchableList = builder.build();
                return true;
            }
        });
        boolean needsMultiTableInsert = this.hasMultipleTables();
        if (needsMultiTableInsert) {
            creationProcess.registerInitializationCallback("Entity(" + this.getEntityName() + ") `sqmMultiTableMutationStrategy` interpretation", () -> {
                this.sqmMultiTableMutationStrategy = interpretSqmMultiTableStrategy(this, creationProcess);
                if (this.sqmMultiTableMutationStrategy == null) {
                    return false;
                }
                else {
                    this.sqmMultiTableMutationStrategy.prepare(creationProcess, creationContext.getJdbcServices().getBootstrapJdbcConnectionAccess());
                    return true;
                }
            });
        }
        else {
            this.sqmMultiTableMutationStrategy = null;
        }
        if (!needsMultiTableInsert && this.getGenerator() instanceof BulkInsertionCapableIdentifierGenerator && this.getGenerator() instanceof OptimizableGenerator) {
            final Optimizer optimizer = ((OptimizableGenerator)this.getGenerator()).getOptimizer();
            needsMultiTableInsert = (optimizer != null && optimizer.getIncrementSize() > 1);
        }
        if (needsMultiTableInsert) {
            creationProcess.registerInitializationCallback("Entity(" + this.getEntityName() + ") `sqmMultiTableInsertStrategy` interpretation", () -> {
                this.sqmMultiTableInsertStrategy = interpretSqmMultiTableInsertStrategy(this, creationProcess);
                if (this.sqmMultiTableInsertStrategy == null) {
                    return false;
                }
                else {
                    this.sqmMultiTableInsertStrategy.prepare(creationProcess, creationContext.getJdbcServices().getBootstrapJdbcConnectionAccess());
                    return true;
                }
            });
        }
        else {
            this.sqmMultiTableInsertStrategy = null;
        }
    }
    
    private int getFetchableIndexOffset() {
        if (this.superMappingType != null) {
            final EntityMappingType rootEntityDescriptor = this.getRootEntityDescriptor();
            int offset = rootEntityDescriptor.getNumberOfDeclaredAttributeMappings();
            for (final EntityMappingType subMappingType : rootEntityDescriptor.getSubMappingTypes()) {
                if (subMappingType == this) {
                    break;
                }
                final int propertySpan = subMappingType.getEntityPersister().getEntityMetamodel().getPropertySpan();
                final int superPropertySpan = subMappingType.getSuperMappingType().getEntityPersister().getEntityMetamodel().getPropertySpan();
                final int numberOfDeclaredAttributeMappings = propertySpan - superPropertySpan;
                offset += numberOfDeclaredAttributeMappings;
            }
            return offset;
        }
        return 0;
    }
    
    private void prepareMappingModel(final MappingModelCreationProcess creationProcess, final PersistentClass bootEntityDescriptor) {
        final EntityInstantiator instantiator = this.getRepresentationStrategy().getInstantiator();
        Supplier<?> templateInstanceCreator;
        if (!instantiator.canBeInstantiated()) {
            templateInstanceCreator = null;
        }
        else {
            final SessionFactoryImplementor sessionFactory = creationProcess.getCreationContext().getSessionFactory();
            templateInstanceCreator = new LazyValue<Object>(() -> instantiator.instantiate(sessionFactory))::getValue;
        }
        this.identifierMapping = creationProcess.processSubPart("{id}", (role, process) -> this.generateIdentifierMapping(templateInstanceCreator, bootEntityDescriptor, process));
        this.versionMapping = this.generateVersionMapping(templateInstanceCreator, bootEntityDescriptor, creationProcess);
        if (this.rowIdName == null) {
            this.rowIdMapping = null;
        }
        else {
            this.rowIdMapping = creationProcess.processSubPart(this.rowIdName, (role, process) -> new EntityRowIdMappingImpl(this.rowIdName, this.getTableName(), this));
        }
        this.discriminatorMapping = this.generateDiscriminatorMapping(bootEntityDescriptor);
        this.softDeleteMapping = resolveSoftDeleteMapping(this, bootEntityDescriptor, this.getIdentifierTableName(), creationProcess);
        if (this.softDeleteMapping != null && bootEntityDescriptor.getRootClass().getCustomSQLDelete() != null) {
            throw new UnsupportedMappingException("Entity may not define both @SoftDelete and @SQLDelete");
        }
    }
    
    private static SoftDeleteMapping resolveSoftDeleteMapping(final AbstractEntityPersister persister, final PersistentClass bootEntityDescriptor, final String identifierTableName, final MappingModelCreationProcess creationProcess) {
        final RootClass rootClass = bootEntityDescriptor.getRootClass();
        return SoftDeleteHelper.resolveSoftDeleteMapping(persister, rootClass, identifierTableName, creationProcess.getCreationContext().getJdbcServices().getDialect());
    }
    
    private void postProcessAttributeMappings(final MappingModelCreationProcess creationProcess, final PersistentClass bootEntityDescriptor) {
        if (this.superMappingType != null) {
            this.naturalIdMapping = this.superMappingType.getNaturalIdMapping();
        }
        else if (bootEntityDescriptor.hasNaturalId()) {
            this.naturalIdMapping = this.generateNaturalIdMapping(creationProcess, bootEntityDescriptor);
        }
        else {
            this.naturalIdMapping = null;
        }
    }
    
    protected NaturalIdMapping generateNaturalIdMapping(final MappingModelCreationProcess creationProcess, final PersistentClass bootEntityDescriptor) {
        assert bootEntityDescriptor.hasNaturalId();
        final int[] naturalIdAttributeIndexes = this.entityMetamodel.getNaturalIdentifierProperties();
        assert naturalIdAttributeIndexes.length > 0;
        if (naturalIdAttributeIndexes.length == 1) {
            final String propertyName = this.entityMetamodel.getPropertyNames()[naturalIdAttributeIndexes[0]];
            final AttributeMapping attributeMapping = this.findAttributeMapping(propertyName);
            final SingularAttributeMapping singularAttributeMapping = (SingularAttributeMapping)attributeMapping;
            return new SimpleNaturalIdMapping(singularAttributeMapping, this, creationProcess);
        }
        final Set<String> attributeNames = (Set<String>)CollectionHelper.setOfSize(naturalIdAttributeIndexes.length);
        for (final int naturalIdAttributeIndex : naturalIdAttributeIndexes) {
            attributeNames.add(this.getPropertyNames()[naturalIdAttributeIndex]);
        }
        final List<SingularAttributeMapping> collectedAttrMappings = new ArrayList<SingularAttributeMapping>();
        for (int i = 0; i < this.attributeMappings.size(); ++i) {
            final AttributeMapping attributeMapping2 = this.attributeMappings.get(i);
            if (attributeNames.contains(attributeMapping2.getAttributeName())) {
                collectedAttrMappings.add((SingularAttributeMapping)attributeMapping2);
            }
        }
        if (collectedAttrMappings.size() <= 1) {
            throw new MappingException("Expected multiple natural-id attributes, but found only one: " + this.getEntityName());
        }
        return new CompoundNaturalIdMapping(this, collectedAttrMappings, creationProcess);
    }
    
    protected static SqmMultiTableMutationStrategy interpretSqmMultiTableStrategy(final AbstractEntityPersister entityMappingDescriptor, final MappingModelCreationProcess creationProcess) {
        assert entityMappingDescriptor.hasMultipleTables();
        final EntityMappingType superMappingType = entityMappingDescriptor.getSuperMappingType();
        if (superMappingType != null) {
            final SqmMultiTableMutationStrategy sqmMultiTableMutationStrategy = superMappingType.getSqmMultiTableMutationStrategy();
            if (sqmMultiTableMutationStrategy != null) {
                return sqmMultiTableMutationStrategy;
            }
        }
        final ServiceRegistry serviceRegistry = creationProcess.getCreationContext().getServiceRegistry();
        return serviceRegistry.requireService(SqmMultiTableMutationStrategyProvider.class).createMutationStrategy(entityMappingDescriptor, creationProcess);
    }
    
    protected static SqmMultiTableInsertStrategy interpretSqmMultiTableInsertStrategy(final AbstractEntityPersister entityMappingDescriptor, final MappingModelCreationProcess creationProcess) {
        final ServiceRegistry serviceRegistry = creationProcess.getCreationContext().getServiceRegistry();
        return serviceRegistry.requireService(SqmMultiTableMutationStrategyProvider.class).createInsertStrategy(entityMappingDescriptor, creationProcess);
    }
    
    @Override
    public SqmMultiTableMutationStrategy getSqmMultiTableMutationStrategy() {
        return this.sqmMultiTableMutationStrategy;
    }
    
    @Override
    public SqmMultiTableInsertStrategy getSqmMultiTableInsertStrategy() {
        return this.sqmMultiTableInsertStrategy;
    }
    
    protected int getStateArrayInitialPosition(final MappingModelCreationProcess creationProcess) {
        if (this.superMappingType == null) {
            return 0;
        }
        ((InFlightEntityMappingType)this.superMappingType).prepareMappingModel(creationProcess);
        return this.superMappingType.getNumberOfAttributeMappings();
    }
    
    protected boolean isPhysicalDiscriminator() {
        return this.getDiscriminatorFormulaTemplate() == null;
    }
    
    protected EntityDiscriminatorMapping generateDiscriminatorMapping(final PersistentClass bootEntityDescriptor) {
        if (this.getDiscriminatorType() == null) {
            return null;
        }
        String discriminatorColumnExpression;
        String columnDefinition;
        Long length;
        Integer precision;
        Integer scale;
        if (this.getDiscriminatorFormulaTemplate() == null) {
            final Column column = (bootEntityDescriptor.getDiscriminator() == null) ? null : bootEntityDescriptor.getDiscriminator().getColumns().get(0);
            discriminatorColumnExpression = this.getDiscriminatorColumnReaders();
            if (column == null) {
                columnDefinition = null;
                length = null;
                precision = null;
                scale = null;
            }
            else {
                columnDefinition = column.getSqlType();
                length = column.getLength();
                precision = column.getPrecision();
                scale = column.getScale();
            }
        }
        else {
            discriminatorColumnExpression = this.getDiscriminatorFormulaTemplate();
            columnDefinition = null;
            length = null;
            precision = null;
            scale = null;
        }
        return new ExplicitColumnDiscriminatorMappingImpl(this, discriminatorColumnExpression, this.getTableName(), discriminatorColumnExpression, this.getDiscriminatorFormulaTemplate() != null, this.isPhysicalDiscriminator(), false, columnDefinition, null, length, precision, scale, (DiscriminatorType<?>)this.getTypeDiscriminatorMetadata().getResolutionType());
    }
    
    @Override
    public abstract BasicType<?> getDiscriminatorType();
    
    protected EntityVersionMapping generateVersionMapping(final Supplier<?> templateInstanceCreator, final PersistentClass bootEntityDescriptor, final MappingModelCreationProcess creationProcess) {
        if (this.getVersionType() == null) {
            return null;
        }
        return creationProcess.processSubPart(this.getPropertyNames()[this.getVersionProperty()], (role, process) -> generateVersionMapping(this, templateInstanceCreator, bootEntityDescriptor, creationProcess));
    }
    
    protected boolean shouldProcessSuperMapping() {
        return true;
    }
    
    @Override
    public void linkWithSuperType(final MappingModelCreationProcess creationProcess) {
        if (this.getMappedSuperclass() != null) {
            this.superMappingType = creationProcess.getEntityPersister(this.getMappedSuperclass());
            final InFlightEntityMappingType inFlightEntityMappingType = (InFlightEntityMappingType)this.superMappingType;
            inFlightEntityMappingType.linkWithSubType(this, creationProcess);
            if (this.subclassMappingTypes != null) {
                this.subclassMappingTypes.values().forEach(sub -> inFlightEntityMappingType.linkWithSubType(sub, creationProcess));
            }
        }
    }
    
    @Override
    public void linkWithSubType(final EntityMappingType sub, final MappingModelCreationProcess creationProcess) {
        if (this.subclassMappingTypes == null) {
            this.subclassMappingTypes = new TreeMap<String, EntityMappingType>();
        }
        this.subclassMappingTypes.put(sub.getEntityName(), sub);
        if (this.superMappingType != null) {
            ((InFlightEntityMappingType)this.superMappingType).linkWithSubType(sub, creationProcess);
        }
    }
    
    @Override
    public int getNumberOfAttributeMappings() {
        if (this.attributeMappings == null) {
            this.getAttributeMappings();
        }
        return this.attributeMappings.size();
    }
    
    @Override
    public AttributeMapping getAttributeMapping(final int position) {
        return this.attributeMappings.get(position);
    }
    
    @Override
    public int getNumberOfDeclaredAttributeMappings() {
        return this.declaredAttributeMappings.size();
    }
    
    @Override
    public AttributeMappingsMap getDeclaredAttributeMappings() {
        return this.declaredAttributeMappings;
    }
    
    @Override
    public void visitDeclaredAttributeMappings(final Consumer<? super AttributeMapping> action) {
        this.declaredAttributeMappings.forEachValue(action);
    }
    
    @Override
    public EntityMappingType getSuperMappingType() {
        return this.superMappingType;
    }
    
    @Override
    public Collection<EntityMappingType> getSubMappingTypes() {
        return (Collection<EntityMappingType>)((this.subclassMappingTypes == null) ? Collections.emptyList() : this.subclassMappingTypes.values());
    }
    
    @Override
    public boolean isTypeOrSuperType(final EntityMappingType targetType) {
        return targetType == null || targetType == this || (this.superMappingType != null && this.superMappingType.isTypeOrSuperType(targetType));
    }
    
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
            return new BasicEntityIdentifierMappingImpl(this, templateInstanceCreator, bootEntityDescriptor.getIdentifierProperty().getName(), this.getTableName(), this.rootTableKeyColumnNames[0], columnDefinition, length, precision, scale, value.isColumnInsertable(0), value.isColumnUpdateable(0), (BasicType<?>)idType, creationProcess);
        }
        final CompositeType cidType = (CompositeType)idType;
        final boolean encapsulated = !cidType.isEmbedded();
        if (encapsulated) {
            return MappingModelCreationHelper.buildEncapsulatedCompositeIdentifierMapping(this, bootEntityDescriptor.getIdentifierProperty(), bootEntityDescriptor.getIdentifierProperty().getName(), this.getTableName(), this.rootTableKeyColumnNames, cidType, creationProcess);
        }
        return this.generateNonEncapsulatedCompositeIdentifierMapping(creationProcess, bootEntityDescriptor);
    }
    
    protected EntityIdentifierMapping generateNonEncapsulatedCompositeIdentifierMapping(final MappingModelCreationProcess creationProcess, final PersistentClass bootEntityDescriptor) {
        return MappingModelCreationHelper.buildNonEncapsulatedCompositeIdentifierMapping(this, this.getTableName(), this.getRootTableKeyColumnNames(), bootEntityDescriptor, creationProcess);
    }
    
    protected static EntityVersionMapping generateVersionMapping(final AbstractEntityPersister entityPersister, final Supplier<?> templateInstanceCreator, final PersistentClass bootModelRootEntityDescriptor, final MappingModelCreationProcess creationProcess) {
        final Property versionProperty = bootModelRootEntityDescriptor.getVersion();
        final BasicValue bootModelVersionValue = (BasicValue)versionProperty.getValue();
        final BasicValue.Resolution<?> basicTypeResolution = bootModelVersionValue.resolve();
        final Column column = (Column)bootModelVersionValue.getColumn();
        final Dialect dialect = creationProcess.getCreationContext().getDialect();
        return new EntityVersionMappingImpl(bootModelRootEntityDescriptor.getRootClass(), templateInstanceCreator, bootModelRootEntityDescriptor.getVersion().getName(), entityPersister.getTableName(), column.getText(dialect), column.getSqlType(), column.getLength(), column.getPrecision(), column.getScale(), column.getTemporalPrecision(), basicTypeResolution.getLegacyResolvedBasicType(), entityPersister, creationProcess);
    }
    
    protected AttributeMapping generateNonIdAttributeMapping(final NonIdentifierAttribute tupleAttrDefinition, final Property bootProperty, final int stateArrayPosition, final int fetchableIndex, final MappingModelCreationProcess creationProcess) {
        final RuntimeModelCreationContext creationContext = creationProcess.getCreationContext();
        final String attrName = tupleAttrDefinition.getName();
        final Type attrType = tupleAttrDefinition.getType();
        final int propertyIndex = this.getPropertyIndex(bootProperty.getName());
        final String tableExpression = this.getTableName(this.getPropertyTableNumbers()[propertyIndex]);
        final String[] attrColumnNames = this.getPropertyColumnNames(propertyIndex);
        final PropertyAccess propertyAccess = this.getRepresentationStrategy().resolvePropertyAccess(bootProperty);
        final Value value = bootProperty.getValue();
        if (propertyIndex == this.getVersionProperty()) {
            final Column column = value.getColumns().get(0);
            return MappingModelCreationHelper.buildBasicAttributeMapping(attrName, this.getNavigableRole().append(bootProperty.getName()), stateArrayPosition, fetchableIndex, bootProperty, this, (BasicType)attrType, tableExpression, attrColumnNames[0], null, false, null, "?", column.getSqlType(), column.getLength(), column.getPrecision(), column.getScale(), column.getTemporalPrecision(), column.isSqlTypeLob(creationProcess.getCreationContext().getMetadata()), column.isNullable(), value.isColumnInsertable(0), value.isColumnUpdateable(0), propertyAccess, tupleAttrDefinition.getCascadeStyle(), creationProcess);
        }
        if (attrType instanceof BasicType) {
            final NavigableRole role = this.getNavigableRole().append(bootProperty.getName());
            String attrColumnExpression;
            boolean isAttrColumnExpressionFormula;
            String customReadExpr;
            String customWriteExpr;
            String columnDefinition;
            Long length;
            Integer precision;
            Integer temporalPrecision;
            Integer scale;
            boolean isLob;
            boolean nullable;
            if (value instanceof DependantValue) {
                attrColumnExpression = attrColumnNames[0];
                isAttrColumnExpressionFormula = false;
                customReadExpr = null;
                customWriteExpr = "?";
                final Column column2 = value.getColumns().get(0);
                columnDefinition = column2.getSqlType();
                length = column2.getLength();
                precision = column2.getPrecision();
                temporalPrecision = column2.getTemporalPrecision();
                scale = column2.getScale();
                isLob = column2.isSqlTypeLob(creationProcess.getCreationContext().getMetadata());
                nullable = column2.isNullable();
            }
            else {
                final BasicValue basicBootValue = (BasicValue)value;
                if (attrColumnNames[0] != null) {
                    attrColumnExpression = attrColumnNames[0];
                    isAttrColumnExpressionFormula = false;
                    final List<Selectable> selectables = basicBootValue.getSelectables();
                    assert !selectables.isEmpty();
                    final Selectable selectable = selectables.get(0);
                    assert attrColumnExpression.equals(selectable.getText(creationContext.getDialect()));
                    customReadExpr = selectable.getTemplate(creationContext.getDialect(), creationContext.getTypeConfiguration(), creationContext.getFunctionRegistry());
                    customWriteExpr = selectable.getWriteExpr((JdbcMapping)attrType, creationContext.getDialect());
                    final Column column3 = value.getColumns().get(0);
                    columnDefinition = column3.getSqlType();
                    length = column3.getLength();
                    precision = column3.getPrecision();
                    temporalPrecision = column3.getTemporalPrecision();
                    scale = column3.getScale();
                    nullable = column3.isNullable();
                    isLob = column3.isSqlTypeLob(creationContext.getMetadata());
                    MappingModelCreationHelper.resolveAggregateColumnBasicType(creationProcess, role, column3);
                }
                else {
                    final String[] attrColumnFormulaTemplate = this.propertyColumnFormulaTemplates[propertyIndex];
                    attrColumnExpression = attrColumnFormulaTemplate[0];
                    isAttrColumnExpressionFormula = true;
                    customReadExpr = null;
                    customWriteExpr = null;
                    columnDefinition = null;
                    length = null;
                    precision = null;
                    temporalPrecision = null;
                    scale = null;
                    nullable = true;
                    isLob = false;
                }
            }
            return MappingModelCreationHelper.buildBasicAttributeMapping(attrName, role, stateArrayPosition, fetchableIndex, bootProperty, this, (BasicType)value.getType(), tableExpression, attrColumnExpression, null, isAttrColumnExpressionFormula, customReadExpr, customWriteExpr, columnDefinition, length, precision, scale, temporalPrecision, isLob, nullable, value.isColumnInsertable(0), value.isColumnUpdateable(0), propertyAccess, tupleAttrDefinition.getCascadeStyle(), creationProcess);
        }
        if (attrType instanceof AnyType) {
            final JavaType<Object> baseAssociationJtd = creationContext.getTypeConfiguration().getJavaTypeRegistry().getDescriptor(Object.class);
            final AnyType anyType = (AnyType)attrType;
            final MutabilityPlan<?> mutabilityPlan = new DiscriminatedAssociationAttributeMapping.MutabilityPlanImpl(anyType);
            final SimpleAttributeMetadata attributeMetadataAccess = new SimpleAttributeMetadata(propertyAccess, mutabilityPlan, bootProperty.isOptional(), bootProperty.isInsertable(), bootProperty.isUpdateable(), bootProperty.isOptimisticLocked(), bootProperty.isSelectable());
            return new DiscriminatedAssociationAttributeMapping(this.navigableRole.append(bootProperty.getName()), baseAssociationJtd, this, stateArrayPosition, fetchableIndex, attributeMetadataAccess, bootProperty.isLazy() ? FetchTiming.DELAYED : FetchTiming.IMMEDIATE, propertyAccess, bootProperty, (AnyType)attrType, (Any)value, creationProcess);
        }
        if (attrType instanceof CompositeType) {
            DependantValue dependantValue = null;
            if (bootProperty.getValue() instanceof DependantValue) {
                dependantValue = (DependantValue)bootProperty.getValue();
            }
            return this.buildEmbeddedAttributeMapping(attrName, stateArrayPosition, fetchableIndex, bootProperty, dependantValue, 0, this, (CompositeType)attrType, tableExpression, null, propertyAccess, tupleAttrDefinition.getCascadeStyle(), creationProcess);
        }
        if (attrType instanceof CollectionType) {
            return this.buildPluralAttributeMapping(attrName, stateArrayPosition, fetchableIndex, bootProperty, this, propertyAccess, tupleAttrDefinition.getCascadeStyle(), this.getFetchMode(stateArrayPosition), creationProcess);
        }
        if (attrType instanceof EntityType) {
            return this.buildSingularAssociationAttributeMapping(attrName, this.getNavigableRole().append(attrName), stateArrayPosition, fetchableIndex, bootProperty, this, this, (EntityType)attrType, propertyAccess, tupleAttrDefinition.getCascadeStyle(), creationProcess);
        }
        return null;
    }
    
    protected EmbeddedAttributeMapping buildEmbeddedAttributeMapping(final String attrName, final int stateArrayPosition, final int fetchableIndex, final Property bootProperty, final DependantValue dependantValue, final int dependantColumnIndex, final ManagedMappingType declaringType, final CompositeType attrType, final String tableExpression, final String[] rootTableKeyColumnNames, final PropertyAccess propertyAccess, final CascadeStyle cascadeStyle, final MappingModelCreationProcess creationProcess) {
        return MappingModelCreationHelper.buildEmbeddedAttributeMapping(attrName, stateArrayPosition, fetchableIndex, bootProperty, dependantValue, dependantColumnIndex, declaringType, attrType, tableExpression, rootTableKeyColumnNames, propertyAccess, cascadeStyle, creationProcess);
    }
    
    protected AttributeMapping buildSingularAssociationAttributeMapping(final String attrName, final NavigableRole navigableRole, final int stateArrayPosition, final int fetchableIndex, final Property bootProperty, final ManagedMappingType declaringType, final EntityPersister declaringEntityPersister, final EntityType attrType, final PropertyAccess propertyAccess, final CascadeStyle cascadeStyle, final MappingModelCreationProcess creationProcess) {
        return MappingModelCreationHelper.buildSingularAssociationAttributeMapping(attrName, navigableRole, stateArrayPosition, fetchableIndex, bootProperty, declaringType, declaringEntityPersister, attrType, propertyAccess, cascadeStyle, creationProcess);
    }
    
    protected AttributeMapping buildPluralAttributeMapping(final String attrName, final int stateArrayPosition, final int fetchableIndex, final Property bootProperty, final ManagedMappingType declaringType, final PropertyAccess propertyAccess, final CascadeStyle cascadeStyle, final FetchMode fetchMode, final MappingModelCreationProcess creationProcess) {
        return MappingModelCreationHelper.buildPluralAttributeMapping(attrName, stateArrayPosition, fetchableIndex, bootProperty, declaringType, propertyAccess, cascadeStyle, fetchMode, creationProcess);
    }
    
    @Override
    public JavaType<?> getMappedJavaType() {
        return this.javaType;
    }
    
    @Override
    public EntityPersister getEntityPersister() {
        return this;
    }
    
    @Override
    public EntityIdentifierMapping getIdentifierMapping() {
        return this.identifierMapping;
    }
    
    @Override
    public EntityVersionMapping getVersionMapping() {
        return this.versionMapping;
    }
    
    @Override
    public EntityRowIdMapping getRowIdMapping() {
        return this.rowIdMapping;
    }
    
    @Override
    public EntityDiscriminatorMapping getDiscriminatorMapping() {
        return this.discriminatorMapping;
    }
    
    @Override
    public SoftDeleteMapping getSoftDeleteMapping() {
        return this.softDeleteMapping;
    }
    
    @Override
    public TableDetails getSoftDeleteTableDetails() {
        return this.getIdentifierTableDetails();
    }
    
    @Override
    public AttributeMappingsList getAttributeMappings() {
        if (this.attributeMappings == null) {
            int sizeHint = this.declaredAttributeMappings.size();
            sizeHint += ((this.superMappingType == null) ? 0 : this.superMappingType.getAttributeMappings().size());
            final ImmutableAttributeMappingList.Builder builder = new ImmutableAttributeMappingList.Builder(sizeHint);
            if (this.superMappingType != null) {
                final EntityMappingType superMappingType = this.superMappingType;
                final ImmutableAttributeMappingList.Builder obj = builder;
                Objects.requireNonNull(obj);
                superMappingType.forEachAttributeMapping(obj::add);
            }
            for (final AttributeMapping am : this.declaredAttributeMappings.valueIterator()) {
                builder.add(am);
            }
            this.attributeMappings = builder.build();
            final Getter[] getters = new Getter[this.attributeMappings.size()];
            final Setter[] setters = new Setter[this.attributeMappings.size()];
            for (int i = 0; i < this.attributeMappings.size(); ++i) {
                final PropertyAccess propertyAccess = this.attributeMappings.get(i).getAttributeMetadata().getPropertyAccess();
                getters[i] = propertyAccess.getGetter();
                setters[i] = propertyAccess.getSetter();
            }
            this.getterCache = getters;
            this.setterCache = setters;
        }
        return this.attributeMappings;
    }
    
    @Override
    public AttributeMapping findDeclaredAttributeMapping(final String name) {
        return this.declaredAttributeMappings.get(name);
    }
    
    @Override
    public AttributeMapping findAttributeMapping(final String name) {
        final AttributeMapping declaredAttribute = this.declaredAttributeMappings.get(name);
        if (declaredAttribute != null) {
            return declaredAttribute;
        }
        if (this.superMappingType != null) {
            return this.superMappingType.findAttributeMapping(name);
        }
        return null;
    }
    
    @Override
    public ModelPart findSubPart(final String name, final EntityMappingType treatTargetType) {
        AbstractEntityPersister.LOG.tracef("#findSubPart(`%s`)", name);
        if (EntityDiscriminatorMapping.matchesRoleName(name)) {
            return this.discriminatorMapping;
        }
        final AttributeMapping declaredAttribute = this.declaredAttributeMappings.get(name);
        if (declaredAttribute != null) {
            return declaredAttribute;
        }
        if (this.superMappingType != null) {
            final ModelPart superDefinedAttribute = this.superMappingType.findSubPart(name, this.superMappingType);
            if (superDefinedAttribute != null) {
                if (superDefinedAttribute.isEntityIdentifierMapping()) {
                    final ModelPart identifierModelPart = this.getIdentifierModelPart(name, treatTargetType);
                    if (identifierModelPart != null) {
                        return identifierModelPart;
                    }
                }
                return superDefinedAttribute;
            }
        }
        if (treatTargetType != null) {
            if (!treatTargetType.isTypeOrSuperType(this)) {
                return null;
            }
            if (this.subclassMappingTypes != null && !this.subclassMappingTypes.isEmpty()) {
                for (final EntityMappingType subMappingType : this.subclassMappingTypes.values()) {
                    if (!treatTargetType.isTypeOrSuperType(subMappingType)) {
                        continue;
                    }
                    final ModelPart subDefinedAttribute = subMappingType.findSubTypesSubPart(name, treatTargetType);
                    if (subDefinedAttribute != null) {
                        return subDefinedAttribute;
                    }
                }
            }
        }
        else if (this.subclassMappingTypes != null && !this.subclassMappingTypes.isEmpty()) {
            ModelPart attribute = null;
            for (final EntityMappingType subMappingType2 : this.subclassMappingTypes.values()) {
                final ModelPart subDefinedAttribute2 = subMappingType2.findSubTypesSubPart(name, treatTargetType);
                if (subDefinedAttribute2 != null) {
                    if (attribute != null && !MappingModelHelper.isCompatibleModelPart(attribute, subDefinedAttribute2)) {
                        throw new PathException(String.format(Locale.ROOT, "Could not resolve attribute '%s' of '%s' due to the attribute being declared in multiple subtypes '%s' and '%s'", name, this.getJavaType().getTypeName(), attribute.asAttributeMapping().getDeclaringType().getJavaType().getTypeName(), subDefinedAttribute2.asAttributeMapping().getDeclaringType().getJavaType().getTypeName()));
                    }
                    attribute = subDefinedAttribute2;
                }
            }
            if (attribute != null) {
                return attribute;
            }
        }
        final ModelPart identifierModelPart2 = this.getIdentifierModelPart(name, treatTargetType);
        if (identifierModelPart2 != null) {
            return identifierModelPart2;
        }
        for (final AttributeMapping attribute2 : this.declaredAttributeMappings.valueIterator()) {
            if (attribute2 instanceof EmbeddableValuedModelPart && attribute2 instanceof VirtualModelPart) {
                final EmbeddableValuedModelPart part = (EmbeddableValuedModelPart)attribute2;
                final ModelPart subPart = part.findSubPart(name, null);
                if (subPart != null) {
                    return subPart;
                }
                continue;
            }
        }
        return null;
    }
    
    @Override
    public ModelPart findSubTypesSubPart(final String name, final EntityMappingType treatTargetType) {
        final AttributeMapping declaredAttribute = this.declaredAttributeMappings.get(name);
        if (declaredAttribute != null) {
            return declaredAttribute;
        }
        if (this.subclassMappingTypes != null && !this.subclassMappingTypes.isEmpty()) {
            for (final EntityMappingType subMappingType : this.subclassMappingTypes.values()) {
                final ModelPart subDefinedAttribute = subMappingType.findSubTypesSubPart(name, treatTargetType);
                if (subDefinedAttribute != null) {
                    return subDefinedAttribute;
                }
            }
        }
        return null;
    }
    
    private ModelPart getIdentifierModelPart(final String name, final EntityMappingType treatTargetType) {
        final EntityIdentifierMapping identifierMapping = this.getIdentifierMappingForJoin();
        if (identifierMapping instanceof NonAggregatedIdentifierMapping) {
            final NonAggregatedIdentifierMapping mapping = (NonAggregatedIdentifierMapping)identifierMapping;
            final ModelPart subPart = mapping.findSubPart(name, treatTargetType);
            if (subPart != null) {
                return subPart;
            }
        }
        if (this.isIdentifierReference(name)) {
            return identifierMapping;
        }
        return null;
    }
    
    private boolean isIdentifierReference(final String name) {
        return "{id}".equals(name) || (this.hasIdentifierProperty() && this.getIdentifierPropertyName().equals(name)) || (!this.entityMetamodel.hasNonIdentifierPropertyNamedId() && "id".equals(name));
    }
    
    @Override
    public void visitSubParts(final Consumer<ModelPart> consumer, final EntityMappingType treatTargetType) {
        consumer.accept(this.identifierMapping);
        this.declaredAttributeMappings.forEachValue(consumer);
    }
    
    @Override
    public void visitKeyFetchables(final Consumer<? super Fetchable> fetchableConsumer, final EntityMappingType treatTargetType) {
    }
    
    @Override
    public void visitKeyFetchables(final IndexedConsumer<? super Fetchable> fetchableConsumer, final EntityMappingType treatTargetType) {
    }
    
    @Override
    public int getNumberOfFetchables() {
        return this.getStaticFetchableList().size();
    }
    
    @Override
    public int getNumberOfFetchableKeys() {
        return (this.superMappingType == null) ? this.getNumberOfFetchables() : this.getRootEntityDescriptor().getNumberOfFetchables();
    }
    
    @Override
    public int getNumberOfKeyFetchables() {
        return 0;
    }
    
    @Override
    public Fetchable getKeyFetchable(final int position) {
        throw new IndexOutOfBoundsException(position);
    }
    
    @Override
    public Fetchable getFetchable(final int position) {
        return this.getStaticFetchableList().get(position);
    }
    
    @Override
    public void visitFetchables(final Consumer<? super Fetchable> fetchableConsumer, final EntityMappingType treatTargetType) {
        if (treatTargetType == null) {
            this.getStaticFetchableList().forEach(fetchableConsumer);
        }
        else if (treatTargetType.isTypeOrSuperType(this)) {
            this.visitSubTypeAttributeMappings(fetchableConsumer);
        }
        else {
            this.attributeMappings.forEach(fetchableConsumer);
        }
    }
    
    @Override
    public void visitFetchables(final IndexedConsumer<? super Fetchable> fetchableConsumer, final EntityMappingType treatTargetType) {
        if (treatTargetType == null) {
            this.getStaticFetchableList().indexedForEach(fetchableConsumer);
        }
        else {
            this.attributeMappings.indexedForEach(fetchableConsumer);
            if (treatTargetType.isTypeOrSuperType(this) && this.subclassMappingTypes != null) {
                int offset = this.attributeMappings.size();
                for (final EntityMappingType subtype : this.subclassMappingTypes.values()) {
                    final AttributeMappingsMap declaredAttributeMappings = subtype.getDeclaredAttributeMappings();
                    for (final AttributeMapping declaredAttributeMapping : declaredAttributeMappings.valueIterator()) {
                        fetchableConsumer.accept(offset++, declaredAttributeMapping);
                    }
                }
            }
        }
    }
    
    protected AttributeMappingsList getStaticFetchableList() {
        return this.staticFetchableList;
    }
    
    @Override
    public void visitAttributeMappings(final Consumer<? super AttributeMapping> action) {
        this.attributeMappings.forEach(action);
    }
    
    @Override
    public void visitSuperTypeAttributeMappings(final Consumer<? super AttributeMapping> action) {
        if (this.superMappingType != null) {
            this.superMappingType.visitSuperTypeAttributeMappings(action);
        }
    }
    
    @Override
    public int forEachSelectable(final int offset, final SelectableConsumer selectableConsumer) {
        int span = 0;
        for (int i = 0; i < this.attributeMappings.size(); ++i) {
            final AttributeMapping attributeMapping = this.attributeMappings.get(i);
            span += attributeMapping.forEachSelectable(span + offset, selectableConsumer);
        }
        return span;
    }
    
    @Override
    public void visitSubTypeAttributeMappings(final Consumer<? super AttributeMapping> action) {
        this.forEachAttributeMapping(action);
        if (this.subclassMappingTypes != null) {
            for (final EntityMappingType subType : this.subclassMappingTypes.values()) {
                subType.visitDeclaredAttributeMappings(action);
            }
        }
    }
    
    @Override
    public int getJdbcTypeCount() {
        return this.getIdentifierMapping().getJdbcTypeCount();
    }
    
    @Override
    public int forEachJdbcType(final int offset, final IndexedConsumer<JdbcMapping> action) {
        return this.getIdentifierMapping().forEachJdbcType(offset, action);
    }
    
    @Override
    public Object disassemble(final Object value, final SharedSessionContractImplementor session) {
        if (value == null) {
            return null;
        }
        final EntityIdentifierMapping identifierMapping = this.getIdentifierMapping();
        final Object identifier = identifierMapping.getIdentifier(value);
        return identifierMapping.disassemble(identifier, session);
    }
    
    @Override
    public <X, Y> int forEachDisassembledJdbcValue(final Object value, final int offset, final X x, final Y y, final Bindable.JdbcValuesBiConsumer<X, Y> valuesConsumer, final SharedSessionContractImplementor session) {
        return this.getIdentifierMapping().forEachDisassembledJdbcValue(value, offset, x, y, valuesConsumer, session);
    }
    
    @Override
    public <X, Y> int forEachJdbcValue(final Object value, final int offset, final X x, final Y y, final Bindable.JdbcValuesBiConsumer<X, Y> consumer, final SharedSessionContractImplementor session) {
        final EntityIdentifierMapping identifierMapping = this.getIdentifierMapping();
        final Object identifier = (value == null) ? null : identifierMapping.disassemble(identifierMapping.getIdentifier(value), session);
        return identifierMapping.forEachDisassembledJdbcValue(identifier, offset, x, y, consumer, session);
    }
    
    @Override
    public boolean hasPartitionedSelectionMapping() {
        return this.hasPartitionedSelectionMapping;
    }
    
    @Deprecated(since = "6", forRemoval = true)
    public boolean isInsertCallable(final int j) {
        return this.tableMappings[j].isInsertCallable();
    }
    
    @Deprecated(since = "6", forRemoval = true)
    public boolean isUpdateCallable(final int j) {
        return this.tableMappings[j].isUpdateCallable();
    }
    
    @Deprecated(since = "6", forRemoval = true)
    public boolean isDeleteCallable(final int j) {
        return this.tableMappings[j].isDeleteCallable();
    }
    
    @Deprecated(since = "6", forRemoval = true)
    protected boolean isSubclassTableSequentialSelect(final int j) {
        return false;
    }
    
    @Deprecated(since = "6", forRemoval = true)
    public EntityMappingType getElementTypeDescriptor() {
        return this;
    }
    
    @Deprecated(forRemoval = true)
    @Remove
    public abstract boolean isTableCascadeDeleteEnabled(final int p0);
    
    @Deprecated(forRemoval = true)
    @Remove
    protected boolean isInverseSubclassTable(final int j) {
        return false;
    }
    
    @Deprecated(forRemoval = true)
    @Remove
    public String[] getSQLDeleteStrings() {
        return this.extractSqlStrings(this.deleteCoordinator.getStaticMutationOperationGroup());
    }
    
    private String[] extractSqlStrings(final MutationOperationGroup operationGroup) {
        final int numberOfOperations = operationGroup.getNumberOfOperations();
        final String[] strings = new String[numberOfOperations];
        for (int i = 0; i < numberOfOperations; ++i) {
            final MutationOperation operation = operationGroup.getOperation(i);
            if (operation instanceof JdbcOperation) {
                strings[i] = ((JdbcOperation)operation).getSqlString();
            }
        }
        return strings;
    }
    
    @Deprecated(forRemoval = true)
    @Remove
    public String[] getSQLUpdateStrings() {
        return this.extractSqlStrings(this.updateCoordinator.getStaticMutationOperationGroup());
    }
    
    @Deprecated(forRemoval = true)
    @Remove
    public boolean[] getTableUpdateNeeded(final int[] dirtyProperties, final boolean hasDirtyCollection) {
        if (dirtyProperties == null) {
            return this.getTableHasColumns();
        }
        final boolean[] updateability = this.getPropertyUpdateability();
        final int[] propertyTableNumbers = this.getPropertyTableNumbers();
        final boolean[] tableUpdateNeeded = new boolean[this.getTableSpan()];
        for (final int property : dirtyProperties) {
            final int table = propertyTableNumbers[property];
            tableUpdateNeeded[table] = (tableUpdateNeeded[table] || (this.getPropertyColumnSpan(property) > 0 && updateability[property]));
            if (this.getPropertyColumnSpan(property) > 0 && !updateability[property]) {
                AbstractEntityPersister.LOG.ignoreImmutablePropertyModification(this.getPropertyNames()[property], this.getEntityName());
            }
        }
        if (this.isVersioned()) {
            tableUpdateNeeded[0] = (tableUpdateNeeded[0] || Versioning.isVersionIncrementRequired(dirtyProperties, hasDirtyCollection, this.getPropertyVersionability()));
        }
        return tableUpdateNeeded;
    }
    
    @Deprecated(forRemoval = true)
    @Remove
    public boolean isBatchable() {
        return this.optimisticLockStyle().isNone() || (!this.isVersioned() && this.optimisticLockStyle().isVersion()) || this.getFactory().getSessionFactoryOptions().isJdbcBatchVersionedData();
    }
    
    @Deprecated(forRemoval = true)
    @Remove
    public String generateDeleteString(final int j) {
        final Delete delete = new Delete(this.getFactory()).setTableName(this.getTableName(j)).addColumnRestriction(this.getKeyColumns(j));
        if (j == 0) {
            delete.setVersionColumnName(this.getVersionColumnName());
        }
        if (this.getFactory().getSessionFactoryOptions().isCommentsEnabled()) {
            delete.setComment("delete " + this.getEntityName());
        }
        return delete.toStatementString();
    }
    
    @Deprecated(forRemoval = true)
    @Remove
    public int dehydrate(final Object id, final Object[] fields, final Object rowId, final boolean[] includeProperty, final boolean[][] includeColumns, final int j, final PreparedStatement ps, final SharedSessionContractImplementor session, int index, final boolean isUpdate) throws SQLException, HibernateException {
        if (AbstractEntityPersister.LOG.isTraceEnabled()) {
            AbstractEntityPersister.LOG.tracev("Dehydrating entity: {0}", MessageHelper.infoString(this, id, this.getFactory()));
        }
        for (int i = 0; i < this.entityMetamodel.getPropertySpan(); ++i) {
            if (includeProperty[i] && this.isPropertyOfTable(i, j) && !this.lobProperties.contains(i)) {
                this.getPropertyTypes()[i].nullSafeSet(ps, fields[i], index, includeColumns[i], session);
                index += ArrayHelper.countTrue(includeColumns[i]);
            }
        }
        if (!isUpdate) {
            index += this.dehydrateId(id, rowId, ps, session, index);
        }
        for (final int k : this.lobProperties) {
            if (includeProperty[k] && this.isPropertyOfTable(k, j)) {
                this.getPropertyTypes()[k].nullSafeSet(ps, fields[k], index, includeColumns[k], session);
                index += ArrayHelper.countTrue(includeColumns[k]);
            }
        }
        if (isUpdate) {
            index += this.dehydrateId(id, rowId, ps, session, index);
        }
        return index;
    }
    
    private int dehydrateId(final Object id, final Object rowId, final PreparedStatement ps, final SharedSessionContractImplementor session, final int index) throws SQLException {
        if (rowId != null) {
            if (AbstractEntityPersister.LOG.isTraceEnabled()) {
                AbstractEntityPersister.LOG.tracev(String.format("binding parameter [%s] as ROWID - [%s]", index, rowId), new Object[0]);
            }
            ps.setObject(index, rowId);
            return 1;
        }
        if (id != null) {
            this.getIdentifierType().nullSafeSet(ps, id, index, session);
            return this.getIdentifierColumnSpan();
        }
        return 0;
    }
    
    @Deprecated(since = "6.2", forRemoval = true)
    @Remove
    protected String[] generateSQLDeleteStrings(final Object[] loadedState) {
        final int span = this.getTableSpan();
        final String[] deleteStrings = new String[span];
        for (int j = span - 1; j >= 0; --j) {
            final Delete delete = new Delete(this.getFactory()).setTableName(this.getTableName(j)).addColumnRestriction(this.getKeyColumns(j));
            if (this.getFactory().getSessionFactoryOptions().isCommentsEnabled()) {
                delete.setComment("delete " + this.getEntityName() + " [" + j);
            }
            final boolean[] versionability = this.getPropertyVersionability();
            final Type[] types = this.getPropertyTypes();
            for (int i = 0; i < this.entityMetamodel.getPropertySpan(); ++i) {
                if (this.isPropertyOfTable(i, j) && versionability[i]) {
                    final String[] propertyColumnNames = this.getPropertyColumnNames(i);
                    final boolean[] propertyNullness = types[i].toColumnNullness(loadedState[i], this.getFactory());
                    for (int k = 0; k < propertyNullness.length; ++k) {
                        if (propertyNullness[k]) {
                            delete.addColumnRestriction(propertyColumnNames[k]);
                        }
                        else {
                            delete.addColumnIsNullRestriction(propertyColumnNames[k]);
                        }
                    }
                }
            }
            deleteStrings[j] = delete.toStatementString();
        }
        return deleteStrings;
    }
    
    @Deprecated(since = "6.2", forRemoval = true)
    @Remove
    public final boolean isAllNull(final Object[] array, final int tableNumber) {
        for (int i = 0; i < array.length; ++i) {
            if (this.isPropertyOfTable(i, tableNumber) && array[i] != null) {
                return false;
            }
        }
        return true;
    }
    
    @Deprecated
    protected String[] getSubclassColumnAliasClosure() {
        return this.subclassColumnAliasClosure;
    }
    
    @Deprecated
    protected String[] getSubclassFormulaAliasClosure() {
        return this.subclassFormulaAliasClosure;
    }
    
    @Deprecated
    @Override
    public String[] getSubclassPropertyColumnAliases(final String propertyName, final String suffix) {
        final String[] rawAliases = this.subclassPropertyAliases.get(propertyName);
        if (rawAliases == null) {
            return null;
        }
        final String[] result = new String[rawAliases.length];
        for (int i = 0; i < rawAliases.length; ++i) {
            result[i] = new Alias(suffix).toUnquotedAliasString(rawAliases[i]);
        }
        return result;
    }
    
    @Deprecated
    protected void initSubclassPropertyAliasesMap(final PersistentClass model) throws MappingException {
        this.internalInitSubclassPropertyAliasesMap(null, model.getSubclassPropertyClosure());
        if (!this.entityMetamodel.hasNonIdentifierPropertyNamedId()) {
            this.subclassPropertyAliases.put("id", this.getIdentifierAliases());
            this.subclassPropertyColumnNames.put("id", this.getIdentifierColumnNames());
        }
        if (this.hasIdentifierProperty()) {
            this.subclassPropertyAliases.put(this.getIdentifierPropertyName(), this.getIdentifierAliases());
            this.subclassPropertyColumnNames.put(this.getIdentifierPropertyName(), this.getIdentifierColumnNames());
        }
        if (this.getIdentifierType() instanceof ComponentType) {
            final ComponentType componentId = (ComponentType)this.getIdentifierType();
            final String[] idPropertyNames = componentId.getPropertyNames();
            final String[] idAliases = this.getIdentifierAliases();
            final String[] idColumnNames = this.getIdentifierColumnNames();
            for (int i = 0; i < idPropertyNames.length; ++i) {
                if (this.entityMetamodel.hasNonIdentifierPropertyNamedId()) {
                    this.subclassPropertyAliases.put("id." + idPropertyNames[i], new String[] { idAliases[i] });
                    this.subclassPropertyColumnNames.put("id." + this.getIdentifierPropertyName() + "." + idPropertyNames[i], new String[] { idColumnNames[i] });
                }
                if (this.hasIdentifierProperty()) {
                    this.subclassPropertyAliases.put(this.getIdentifierPropertyName() + "." + idPropertyNames[i], new String[] { idAliases[i] });
                    this.subclassPropertyColumnNames.put(this.getIdentifierPropertyName() + "." + idPropertyNames[i], new String[] { idColumnNames[i] });
                }
                else {
                    this.subclassPropertyAliases.put(idPropertyNames[i], new String[] { idAliases[i] });
                    this.subclassPropertyColumnNames.put(idPropertyNames[i], new String[] { idColumnNames[i] });
                }
            }
        }
        if (this.entityMetamodel.isPolymorphic()) {
            this.subclassPropertyAliases.put("class", new String[] { this.getDiscriminatorAlias() });
            this.subclassPropertyColumnNames.put("class", new String[] { this.getDiscriminatorColumnName() });
        }
    }
    
    private void internalInitSubclassPropertyAliasesMap(final String path, final List<Property> properties) {
        for (final Property property : properties) {
            final String name = (path == null) ? property.getName() : (path + "." + property.getName());
            if (property.isComposite()) {
                final Component component = (Component)property.getValue();
                this.internalInitSubclassPropertyAliasesMap(name, component.getProperties());
            }
            final String[] aliases = new String[property.getColumnSpan()];
            final String[] cols = new String[property.getColumnSpan()];
            int l = 0;
            for (final Selectable selectable : property.getSelectables()) {
                final Dialect dialect = this.getFactory().getJdbcServices().getDialect();
                aliases[l] = selectable.getAlias(dialect, property.getValue().getTable());
                cols[l] = selectable.getText(dialect);
                ++l;
            }
            this.subclassPropertyAliases.put(name, aliases);
            this.subclassPropertyColumnNames.put(name, cols);
        }
    }
    
    @Deprecated
    protected String[][] getLazyPropertyColumnAliases() {
        return this.lazyPropertyColumnAliases;
    }
    
    @Deprecated
    public String getDiscriminatorAlias() {
        return "clazz_";
    }
    
    protected String getSqlWhereStringTableExpression() {
        return this.sqlWhereStringTableExpression;
    }
    
    static {
        LOG = CoreLogging.messageLogger(AbstractEntityPersister.class);
    }
    
    private static class TableMappingBuilder
    {
        private final String tableName;
        private final int relativePosition;
        private final EntityTableMapping.KeyMapping keyMapping;
        private final boolean isOptional;
        private final boolean isInverse;
        private final boolean isIdentifierTable;
        private final Expectation insertExpectation;
        private final String customInsertSql;
        private final boolean insertCallable;
        private final Expectation updateExpectation;
        private final String customUpdateSql;
        private final boolean updateCallable;
        private final boolean cascadeDeleteEnabled;
        private final Expectation deleteExpectation;
        private final String customDeleteSql;
        private final boolean deleteCallable;
        private final boolean dynamicUpdate;
        private final boolean dynamicInsert;
        private final List<Integer> attributeIndexes;
        
        public TableMappingBuilder(final String tableName, final int relativePosition, final EntityTableMapping.KeyMapping keyMapping, final boolean isOptional, final boolean isInverse, final boolean isIdentifierTable, final Expectation insertExpectation, final String customInsertSql, final boolean insertCallable, final Expectation updateExpectation, final String customUpdateSql, final boolean updateCallable, final boolean cascadeDeleteEnabled, final Expectation deleteExpectation, final String customDeleteSql, final boolean deleteCallable, final boolean dynamicUpdate, final boolean dynamicInsert) {
            this.attributeIndexes = new ArrayList<Integer>();
            this.tableName = tableName;
            this.relativePosition = relativePosition;
            this.keyMapping = keyMapping;
            this.isOptional = isOptional;
            this.isInverse = isInverse;
            this.isIdentifierTable = isIdentifierTable;
            this.insertExpectation = insertExpectation;
            this.customInsertSql = customInsertSql;
            this.insertCallable = insertCallable;
            this.updateExpectation = updateExpectation;
            this.customUpdateSql = customUpdateSql;
            this.updateCallable = updateCallable;
            this.cascadeDeleteEnabled = cascadeDeleteEnabled;
            this.deleteExpectation = deleteExpectation;
            this.customDeleteSql = customDeleteSql;
            this.deleteCallable = deleteCallable;
            this.dynamicUpdate = dynamicUpdate;
            this.dynamicInsert = dynamicInsert;
        }
        
        private EntityTableMapping build() {
            return new EntityTableMapping(this.tableName, this.relativePosition, this.keyMapping, this.isOptional, this.isInverse, this.isIdentifierTable, ArrayHelper.toIntArray(this.attributeIndexes), this.insertExpectation, this.customInsertSql, this.insertCallable, this.updateExpectation, this.customUpdateSql, this.updateCallable, this.cascadeDeleteEnabled, this.deleteExpectation, this.customDeleteSql, this.deleteCallable, this.dynamicUpdate, this.dynamicInsert);
        }
    }
    
    private static class StandardCacheEntryHelper implements CacheEntryHelper
    {
        private final EntityPersister persister;
        
        private StandardCacheEntryHelper(final EntityPersister persister) {
            this.persister = persister;
        }
        
        @Override
        public CacheEntryStructure getCacheEntryStructure() {
            return UnstructuredCacheEntry.INSTANCE;
        }
        
        @Override
        public CacheEntry buildCacheEntry(final Object entity, final Object[] state, final Object version, final SharedSessionContractImplementor session) {
            return new StandardCacheEntryImpl(state, this.persister, version, session, entity);
        }
    }
    
    private static class ReferenceCacheEntryHelper implements CacheEntryHelper
    {
        private final EntityPersister persister;
        
        private ReferenceCacheEntryHelper(final EntityPersister persister) {
            this.persister = persister;
        }
        
        @Override
        public CacheEntryStructure getCacheEntryStructure() {
            return UnstructuredCacheEntry.INSTANCE;
        }
        
        @Override
        public CacheEntry buildCacheEntry(final Object entity, final Object[] state, final Object version, final SharedSessionContractImplementor session) {
            return new ReferenceCacheEntryImpl(entity, this.persister);
        }
    }
    
    private static class StructuredCacheEntryHelper implements CacheEntryHelper
    {
        private final EntityPersister persister;
        private final StructuredCacheEntry structure;
        
        private StructuredCacheEntryHelper(final EntityPersister persister) {
            this.persister = persister;
            this.structure = new StructuredCacheEntry(persister);
        }
        
        @Override
        public CacheEntryStructure getCacheEntryStructure() {
            return this.structure;
        }
        
        @Override
        public CacheEntry buildCacheEntry(final Object entity, final Object[] state, final Object version, final SharedSessionContractImplementor session) {
            return new StandardCacheEntryImpl(state, this.persister, version, session, entity);
        }
    }
    
    private static class NoopCacheEntryHelper implements CacheEntryHelper
    {
        public static final NoopCacheEntryHelper INSTANCE;
        
        @Override
        public CacheEntryStructure getCacheEntryStructure() {
            return UnstructuredCacheEntry.INSTANCE;
        }
        
        @Override
        public CacheEntry buildCacheEntry(final Object entity, final Object[] state, final Object version, final SharedSessionContractImplementor session) {
            throw new HibernateException("Illegal attempt to build cache entry for non-cached entity");
        }
        
        static {
            INSTANCE = new NoopCacheEntryHelper();
        }
    }
    
    public interface CacheEntryHelper
    {
        CacheEntryStructure getCacheEntryStructure();
        
        CacheEntry buildCacheEntry(final Object p0, final Object[] p1, final Object p2, final SharedSessionContractImplementor p3);
    }
    
    interface MutabilityOrderedTableConsumer
    {
        void consume(final String p0, final int p1, final Supplier<Consumer<SelectableConsumer>> p2);
    }
}
