// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.internal;

import ru.elementcraft.commons.__libraries__.org.jboss.logging.Logger;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.CompositeType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.spi.EmbeddableInstantiator;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Entity;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.SoftDeletable;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.CheckConstraint;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.Check;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.Checks;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Table;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Any;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.AttributeOverrides;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.AttributeOverride;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Access;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Component;
import ru.elementcraft.commons.__libraries__.org.hibernate.usertype.CompositeUserType;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.ManyToOne;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.SimpleValue;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.ConstraintMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.ForeignKey;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.KeyValue;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.DependantValue;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Selectable;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.FilterDefinition;
import java.lang.annotation.Annotation;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.internal.hbm.ModelBinder;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.Where;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.SQLRestriction;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.WhereJoinTable;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.SQLJoinTableRestriction;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.FilterJoinTables;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.FilterJoinTable;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.Filters;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.Filter;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.env.spi.JdbcEnvironment;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.Synchronize;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Backref;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Join;
import ru.elementcraft.commons.__libraries__.org.hibernate.MappingException;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.FetchType;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.LazyCollectionOption;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.LazyCollection;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.FetchMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.Fetch;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.FetchProfileOverrides;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.SecondPass;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.FetchProfileOverride;
import java.util.Comparator;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.Loader;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.HQLSelect;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.SQLSelect;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.SQLDeleteAll;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.SQLDelete;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.SQLUpdate;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.ReflectHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.jdbc.Expectation;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.ExecuteUpdateResultCheckStyle;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.SQLInsert;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Property;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.LazyGroup;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Value;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.TypeDefinition;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.OptimisticLock;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.collection.CollectionPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.Persister;
import ru.elementcraft.commons.__libraries__.org.hibernate.AssertionFailure;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.Immutable;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.PersistentClass;
import java.util.Iterator;
import java.util.SortedMap;
import java.util.Set;
import java.util.SortedSet;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.ListIndexJavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.ListIndexJdbcTypeCode;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.ListIndexJdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.CollectionIdJavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.CollectionIdJdbcTypeCode;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.CollectionIdJdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.Bag;
import java.util.Locale;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.BootLogging;
import java.util.Properties;
import ru.elementcraft.commons.__libraries__.org.hibernate.usertype.ParameterizedType;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.beans.spi.ManagedBeanRegistry;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.MappingHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.collections.CollectionHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.InFlightMetadataCollector;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.CollectionClassification;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.Parameter;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.CollectionType;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Index;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.UniqueConstraint;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.JoinTable;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.CollectionTable;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.MapKeyColumn;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.MapKeyJoinColumn;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.MapKeyJoinColumns;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.Columns;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.Formula;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.FractionalSeconds;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Column;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.MapKeyType;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.MapKeyMutability;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.MapKeyJdbcTypeCode;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.MapKeyJdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.MapKeyJavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.common.reflection.ReflectionManager;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.CascadeType;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.ManyToAny;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.StringHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.ListIndexBase;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.JoinColumns;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.JoinColumn;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.OrderColumn;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.UnsupportedMappingException;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.SoftDelete;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.OnDelete;
import ru.elementcraft.commons.__libraries__.org.hibernate.AnnotationException;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.NotFound;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.CollectionId;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.Cascade;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Embedded;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.QueryCacheLayout;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.Cache;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.common.reflection.XAnnotatedElement;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.MapKey;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.ElementCollection;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.ManyToMany;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.OneToMany;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.PropertyData;
import java.util.HashMap;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.SortComparator;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.SortNatural;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.SQLOrder;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.OrderBy;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.AccessType;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.IdentifierGeneratorDefinition;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.NotFoundAction;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.common.reflection.XProperty;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.OnDeleteAction;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.CacheLayout;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.common.reflection.XClass;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Collection;
import ru.elementcraft.commons.__libraries__.org.hibernate.usertype.UserCollectionType;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.beans.spi.ManagedBean;
import java.util.function.Supplier;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.MetadataBuildingContext;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreMessageLogger;

public abstract class CollectionBinder
{
    private static final CoreMessageLogger LOG;
    private static final List<Class<?>> INFERRED_CLASS_PRIORITY;
    final MetadataBuildingContext buildingContext;
    private final Supplier<ManagedBean<? extends UserCollectionType>> customTypeBeanResolver;
    private final boolean isSortedCollection;
    protected Collection collection;
    protected String propertyName;
    protected PropertyHolder propertyHolder;
    private String mappedBy;
    private XClass collectionElementType;
    private XClass targetEntity;
    private String cascadeStrategy;
    private String cacheConcurrencyStrategy;
    private String cacheRegionName;
    private CacheLayout queryCacheLayout;
    private boolean oneToMany;
    protected IndexColumn indexColumn;
    protected OnDeleteAction onDeleteAction;
    protected boolean hasMapKeyProperty;
    protected String mapKeyPropertyName;
    private boolean insertable;
    private boolean updatable;
    protected AnnotatedJoinColumns inverseJoinColumns;
    protected AnnotatedJoinColumns foreignJoinColumns;
    private AnnotatedJoinColumns joinColumns;
    private boolean isExplicitAssociationTable;
    private AnnotatedColumns elementColumns;
    protected boolean isEmbedded;
    protected XProperty property;
    protected NotFoundAction notFoundAction;
    private TableBinder tableBinder;
    protected AnnotatedColumns mapKeyColumns;
    protected AnnotatedJoinColumns mapKeyManyToManyColumns;
    protected Map<String, IdentifierGeneratorDefinition> localGenerators;
    protected Map<XClass, InheritanceState> inheritanceStatePerClass;
    private XClass declaringClass;
    private boolean declaringClassSet;
    private AccessType accessType;
    private boolean hibernateExtensionMapping;
    private OrderBy jpaOrderBy;
    private ru.elementcraft.commons.__libraries__.org.hibernate.annotations.OrderBy sqlOrderBy;
    private SQLOrder sqlOrder;
    private SortNatural naturalSort;
    private SortComparator comparatorSort;
    private String explicitType;
    private final Map<String, String> explicitTypeParameters;
    
    protected CollectionBinder(final Supplier<ManagedBean<? extends UserCollectionType>> customTypeBeanResolver, final boolean isSortedCollection, final MetadataBuildingContext buildingContext) {
        this.insertable = true;
        this.updatable = true;
        this.explicitTypeParameters = new HashMap<String, String>();
        this.customTypeBeanResolver = customTypeBeanResolver;
        this.isSortedCollection = isSortedCollection;
        this.buildingContext = buildingContext;
    }
    
    public static void bindCollection(final PropertyHolder propertyHolder, final Nullability nullability, final PropertyData inferredData, final Map<String, IdentifierGeneratorDefinition> classGenerators, final EntityBinder entityBinder, final boolean isIdentifierMapper, final MetadataBuildingContext context, final Map<XClass, InheritanceState> inheritanceStatePerClass, final XProperty property, final AnnotatedJoinColumns joinColumns) {
        final OneToMany oneToManyAnn = property.getAnnotation(OneToMany.class);
        final ManyToMany manyToManyAnn = property.getAnnotation(ManyToMany.class);
        final ElementCollection elementCollectionAnn = property.getAnnotation(ElementCollection.class);
        checkAnnotations(propertyHolder, inferredData, property, oneToManyAnn, manyToManyAnn, elementCollectionAnn);
        final CollectionBinder collectionBinder = getCollectionBinder(property, hasMapKeyAnnotation(property), context);
        collectionBinder.setIndexColumn(getIndexColumn(propertyHolder, inferredData, entityBinder, context, property));
        collectionBinder.setMapKey(property.getAnnotation(MapKey.class));
        collectionBinder.setPropertyName(inferredData.getPropertyName());
        collectionBinder.setJpaOrderBy(property.getAnnotation(OrderBy.class));
        collectionBinder.setSqlOrderBy(BinderHelper.getOverridableAnnotation(property, ru.elementcraft.commons.__libraries__.org.hibernate.annotations.OrderBy.class, context));
        collectionBinder.setSqlOrder(BinderHelper.getOverridableAnnotation(property, SQLOrder.class, context));
        collectionBinder.setNaturalSort(property.getAnnotation(SortNatural.class));
        collectionBinder.setComparatorSort(property.getAnnotation(SortComparator.class));
        collectionBinder.setCache(property.getAnnotation(Cache.class));
        collectionBinder.setQueryCacheLayout(property.getAnnotation(QueryCacheLayout.class));
        collectionBinder.setPropertyHolder(propertyHolder);
        collectionBinder.setNotFoundAction(notFoundAction(propertyHolder, inferredData, property, manyToManyAnn));
        collectionBinder.setElementType(inferredData.getProperty().getElementClass());
        collectionBinder.setAccessType(inferredData.getDefaultAccess());
        collectionBinder.setEmbedded(property.isAnnotationPresent(Embedded.class));
        collectionBinder.setProperty(property);
        collectionBinder.setOnDeleteActionAction(onDeleteAction(property));
        collectionBinder.setInheritanceStatePerClass(inheritanceStatePerClass);
        collectionBinder.setDeclaringClass(inferredData.getDeclaringClass());
        final Cascade hibernateCascade = property.getAnnotation(Cascade.class);
        collectionBinder.setElementColumns(elementColumns(propertyHolder, nullability, entityBinder, context, property, virtualPropertyData(inferredData, property)));
        collectionBinder.setMapKeyColumns(mapKeyColumns(propertyHolder, inferredData, entityBinder, context, property));
        collectionBinder.setMapKeyManyToManyColumns(mapKeyJoinColumns(propertyHolder, inferredData, entityBinder, context, property));
        bindJoinedTableAssociation(property, context, entityBinder, collectionBinder, propertyHolder, inferredData, handleTargetEntity(propertyHolder, inferredData, context, property, joinColumns, oneToManyAnn, manyToManyAnn, elementCollectionAnn, collectionBinder, hibernateCascade));
        if (isIdentifierMapper) {
            collectionBinder.setInsertable(false);
            collectionBinder.setUpdatable(false);
        }
        if (property.isAnnotationPresent(CollectionId.class)) {
            final HashMap<String, IdentifierGeneratorDefinition> localGenerators = new HashMap<String, IdentifierGeneratorDefinition>(classGenerators);
            localGenerators.putAll(GeneratorBinder.buildGenerators(property, context));
            collectionBinder.setLocalGenerators(localGenerators);
        }
        collectionBinder.bind();
    }
    
    private static NotFoundAction notFoundAction(final PropertyHolder propertyHolder, final PropertyData inferredData, final XProperty property, final ManyToMany manyToManyAnn) {
        final NotFound notFound = property.getAnnotation(NotFound.class);
        if (notFound == null) {
            return null;
        }
        if (manyToManyAnn == null) {
            throw new AnnotationException("Collection '" + BinderHelper.getPath(propertyHolder, inferredData) + "' annotated '@NotFound' is not a '@ManyToMany' association");
        }
        return notFound.action();
    }
    
    private static AnnotatedJoinColumns mapKeyJoinColumns(final PropertyHolder propertyHolder, final PropertyData inferredData, final EntityBinder entityBinder, final MetadataBuildingContext context, final XProperty property) {
        return AnnotatedJoinColumns.buildJoinColumnsWithDefaultColumnSuffix(mapKeyJoinColumnAnnotations(propertyHolder, inferredData, property), null, entityBinder.getSecondaryTables(), propertyHolder, inferredData, "_KEY", context);
    }
    
    private static OnDeleteAction onDeleteAction(final XProperty property) {
        final OnDelete onDelete = property.getAnnotation(OnDelete.class);
        return (onDelete == null) ? null : onDelete.action();
    }
    
    private static PropertyData virtualPropertyData(final PropertyData inferredData, final XProperty property) {
        return property.isAnnotationPresent(ElementCollection.class) ? inferredData : new WrappedInferredData(inferredData, "element");
    }
    
    private static void checkAnnotations(final PropertyHolder propertyHolder, final PropertyData inferredData, final XProperty property, final OneToMany oneToMany, final ManyToMany manyToMany, final ElementCollection elementCollection) {
        if ((oneToMany != null || manyToMany != null || elementCollection != null) && isToManyAssociationWithinEmbeddableCollection(propertyHolder)) {
            throw new AnnotationException("Property '" + BinderHelper.getPath(propertyHolder, inferredData) + "' belongs to an '@Embeddable' class that is contained in an '@ElementCollection' and may not be a " + annotationName(oneToMany, manyToMany, elementCollection));
        }
        if (oneToMany != null && property.isAnnotationPresent(SoftDelete.class)) {
            throw new UnsupportedMappingException("@SoftDelete cannot be applied to @OneToMany - " + property.getDeclaringClass().getName() + "." + property.getName());
        }
        if (property.isAnnotationPresent(OrderColumn.class) && manyToMany != null && !manyToMany.mappedBy().isEmpty()) {
            throw new AnnotationException("Collection '" + BinderHelper.getPath(propertyHolder, inferredData) + "' is the unowned side of a bidirectional '@ManyToMany' and may not have an '@OrderColumn'");
        }
        if ((manyToMany != null || elementCollection != null) && (property.isAnnotationPresent(JoinColumn.class) || property.isAnnotationPresent(JoinColumns.class))) {
            throw new AnnotationException("Property '" + BinderHelper.getPath(propertyHolder, inferredData) + "' is a " + annotationName(oneToMany, manyToMany, elementCollection) + " and is directly annotated '@JoinColumn' (specify '@JoinColumn' inside '@JoinTable' or '@CollectionTable')");
        }
    }
    
    private static String annotationName(final OneToMany oneToMany, final ManyToMany manyToMany, final ElementCollection elementCollection) {
        return (oneToMany != null) ? "'@OneToMany'" : ((manyToMany != null) ? "'@ManyToMany'" : "'@ElementCollection'");
    }
    
    private static IndexColumn getIndexColumn(final PropertyHolder propertyHolder, final PropertyData inferredData, final EntityBinder entityBinder, final MetadataBuildingContext context, final XProperty property) {
        return IndexColumn.fromAnnotations(property.getAnnotation(OrderColumn.class), property.getAnnotation(ru.elementcraft.commons.__libraries__.org.hibernate.annotations.IndexColumn.class), property.getAnnotation(ListIndexBase.class), propertyHolder, inferredData, entityBinder.getSecondaryTables(), context);
    }
    
    private static String handleTargetEntity(final PropertyHolder propertyHolder, final PropertyData inferredData, final MetadataBuildingContext context, final XProperty property, final AnnotatedJoinColumns joinColumns, final OneToMany oneToManyAnn, final ManyToMany manyToManyAnn, final ElementCollection elementCollectionAnn, final CollectionBinder collectionBinder, final Cascade hibernateCascade) {
        if (oneToManyAnn != null && manyToManyAnn != null) {
            throw new AnnotationException("Property '" + BinderHelper.getPath(propertyHolder, inferredData) + "' is annotated both '@OneToMany' and '@ManyToMany'");
        }
        final ReflectionManager reflectionManager = context.getBootstrapContext().getReflectionManager();
        String mappedBy;
        if (oneToManyAnn != null) {
            if (joinColumns.isSecondary()) {
                throw new AnnotationException("Collection '" + BinderHelper.getPath(propertyHolder, inferredData) + "' has foreign key in secondary table");
            }
            collectionBinder.setFkJoinColumns(joinColumns);
            mappedBy = StringHelper.nullIfEmpty(oneToManyAnn.mappedBy());
            collectionBinder.setTargetEntity(reflectionManager.toXClass((Class<Object>)oneToManyAnn.targetEntity()));
            collectionBinder.setCascadeStrategy(BinderHelper.getCascadeStrategy(oneToManyAnn.cascade(), hibernateCascade, oneToManyAnn.orphanRemoval(), false));
            collectionBinder.setOneToMany(true);
        }
        else if (elementCollectionAnn != null) {
            if (joinColumns.isSecondary()) {
                throw new AnnotationException("Collection '" + BinderHelper.getPath(propertyHolder, inferredData) + "' has foreign key in secondary table");
            }
            collectionBinder.setFkJoinColumns(joinColumns);
            mappedBy = null;
            final Class<?> targetElement = elementCollectionAnn.targetClass();
            collectionBinder.setTargetEntity(reflectionManager.toXClass(targetElement));
            collectionBinder.setOneToMany(false);
        }
        else if (manyToManyAnn != null) {
            mappedBy = StringHelper.nullIfEmpty(manyToManyAnn.mappedBy());
            collectionBinder.setTargetEntity(reflectionManager.toXClass((Class<Object>)manyToManyAnn.targetEntity()));
            collectionBinder.setCascadeStrategy(BinderHelper.getCascadeStrategy(manyToManyAnn.cascade(), hibernateCascade, false, false));
            collectionBinder.setOneToMany(false);
        }
        else if (property.isAnnotationPresent(ManyToAny.class)) {
            mappedBy = null;
            collectionBinder.setTargetEntity(reflectionManager.toXClass(Void.TYPE));
            collectionBinder.setCascadeStrategy(BinderHelper.getCascadeStrategy(null, hibernateCascade, false, false));
            collectionBinder.setOneToMany(false);
        }
        else {
            mappedBy = null;
        }
        collectionBinder.setMappedBy(mappedBy);
        return mappedBy;
    }
    
    private static boolean hasMapKeyAnnotation(final XProperty property) {
        return property.isAnnotationPresent(MapKeyJavaType.class) || property.isAnnotationPresent(MapKeyJdbcType.class) || property.isAnnotationPresent(MapKeyJdbcTypeCode.class) || property.isAnnotationPresent(MapKeyMutability.class) || property.isAnnotationPresent(MapKey.class) || property.isAnnotationPresent(MapKeyType.class);
    }
    
    private static boolean isToManyAssociationWithinEmbeddableCollection(final PropertyHolder propertyHolder) {
        if (propertyHolder instanceof ComponentPropertyHolder) {
            final ComponentPropertyHolder componentPropertyHolder = (ComponentPropertyHolder)propertyHolder;
            return componentPropertyHolder.isWithinElementCollection();
        }
        return false;
    }
    
    private static AnnotatedColumns elementColumns(final PropertyHolder propertyHolder, final Nullability nullability, final EntityBinder entityBinder, final MetadataBuildingContext context, final XProperty property, final PropertyData virtualProperty) {
        if (property.isAnnotationPresent(Column.class)) {
            return AnnotatedColumn.buildColumnFromAnnotation(property.getAnnotation(Column.class), null, nullability, propertyHolder, virtualProperty, entityBinder.getSecondaryTables(), context);
        }
        if (property.isAnnotationPresent(Formula.class)) {
            return AnnotatedColumn.buildFormulaFromAnnotation(BinderHelper.getOverridableAnnotation(property, Formula.class, context), nullability, propertyHolder, virtualProperty, entityBinder.getSecondaryTables(), context);
        }
        if (property.isAnnotationPresent(Columns.class)) {
            return AnnotatedColumn.buildColumnsFromAnnotations(property.getAnnotation(Columns.class).columns(), null, nullability, propertyHolder, virtualProperty, entityBinder.getSecondaryTables(), context);
        }
        return AnnotatedColumn.buildColumnFromNoAnnotation(null, nullability, propertyHolder, virtualProperty, entityBinder.getSecondaryTables(), context);
    }
    
    private static JoinColumn[] mapKeyJoinColumnAnnotations(final PropertyHolder propertyHolder, final PropertyData inferredData, final XProperty property) {
        if (property.isAnnotationPresent(MapKeyJoinColumns.class)) {
            final MapKeyJoinColumn[] mapKeyJoinColumns = property.getAnnotation(MapKeyJoinColumns.class).value();
            final JoinColumn[] joinKeyColumns = new JoinColumn[mapKeyJoinColumns.length];
            int index = 0;
            for (final MapKeyJoinColumn joinColumn : mapKeyJoinColumns) {
                joinKeyColumns[index] = new MapKeyJoinColumnDelegator(joinColumn);
                ++index;
            }
            if (property.isAnnotationPresent(MapKeyJoinColumn.class)) {
                throw new AnnotationException("Property '" + BinderHelper.getPath(propertyHolder, inferredData) + "' is annotated both '@MapKeyJoinColumn' and '@MapKeyJoinColumns'");
            }
            return joinKeyColumns;
        }
        else {
            if (property.isAnnotationPresent(MapKeyJoinColumn.class)) {
                return new JoinColumn[] { new MapKeyJoinColumnDelegator(property.getAnnotation(MapKeyJoinColumn.class)) };
            }
            return null;
        }
    }
    
    private static AnnotatedColumns mapKeyColumns(final PropertyHolder propertyHolder, final PropertyData inferredData, final EntityBinder entityBinder, final MetadataBuildingContext context, final XProperty property) {
        return AnnotatedColumn.buildColumnsFromAnnotations((Column[])(property.isAnnotationPresent(MapKeyColumn.class) ? new Column[] { new MapKeyColumnDelegator(property.getAnnotation(MapKeyColumn.class)) } : null), Nullability.FORCED_NOT_NULL, propertyHolder, inferredData, "_KEY", entityBinder.getSecondaryTables(), context);
    }
    
    private static void bindJoinedTableAssociation(final XProperty property, final MetadataBuildingContext buildingContext, final EntityBinder entityBinder, final CollectionBinder collectionBinder, final PropertyHolder propertyHolder, final PropertyData inferredData, final String mappedBy) {
        final TableBinder associationTableBinder = new TableBinder();
        final JoinTable assocTable = propertyHolder.getJoinTable(property);
        final CollectionTable collectionTable = property.getAnnotation(CollectionTable.class);
        JoinColumn[] annJoins;
        JoinColumn[] annInverseJoins;
        if (assocTable != null || collectionTable != null) {
            String catalog;
            String schema;
            String tableName;
            UniqueConstraint[] uniqueConstraints;
            JoinColumn[] joins;
            JoinColumn[] inverseJoins;
            Index[] jpaIndexes;
            if (collectionTable != null) {
                catalog = collectionTable.catalog();
                schema = collectionTable.schema();
                tableName = collectionTable.name();
                uniqueConstraints = collectionTable.uniqueConstraints();
                joins = collectionTable.joinColumns();
                inverseJoins = null;
                jpaIndexes = collectionTable.indexes();
            }
            else {
                catalog = assocTable.catalog();
                schema = assocTable.schema();
                tableName = assocTable.name();
                uniqueConstraints = assocTable.uniqueConstraints();
                joins = assocTable.joinColumns();
                inverseJoins = assocTable.inverseJoinColumns();
                jpaIndexes = assocTable.indexes();
            }
            collectionBinder.setExplicitAssociationTable(true);
            if (jpaIndexes != null && jpaIndexes.length > 0) {
                associationTableBinder.setJpaIndex(jpaIndexes);
            }
            if (!schema.isEmpty()) {
                associationTableBinder.setSchema(schema);
            }
            if (!catalog.isEmpty()) {
                associationTableBinder.setCatalog(catalog);
            }
            if (!tableName.isEmpty()) {
                associationTableBinder.setName(tableName);
            }
            associationTableBinder.setUniqueConstraints(uniqueConstraints);
            associationTableBinder.setJpaIndex(jpaIndexes);
            annJoins = (JoinColumn[])((joins.length == 0) ? null : joins);
            annInverseJoins = (JoinColumn[])((inverseJoins == null || inverseJoins.length == 0) ? null : inverseJoins);
        }
        else {
            annJoins = null;
            annInverseJoins = null;
        }
        associationTableBinder.setBuildingContext(buildingContext);
        collectionBinder.setTableBinder(associationTableBinder);
        collectionBinder.setJoinColumns(AnnotatedJoinColumns.buildJoinTableJoinColumns(annJoins, entityBinder.getSecondaryTables(), propertyHolder, inferredData, mappedBy, buildingContext));
        collectionBinder.setInverseJoinColumns(AnnotatedJoinColumns.buildJoinTableJoinColumns(annInverseJoins, entityBinder.getSecondaryTables(), propertyHolder, inferredData, mappedBy, buildingContext));
    }
    
    protected MetadataBuildingContext getBuildingContext() {
        return this.buildingContext;
    }
    
    public Supplier<ManagedBean<? extends UserCollectionType>> getCustomTypeBeanResolver() {
        return this.customTypeBeanResolver;
    }
    
    public boolean isMap() {
        return false;
    }
    
    protected void setIsHibernateExtensionMapping(final boolean hibernateExtensionMapping) {
        this.hibernateExtensionMapping = hibernateExtensionMapping;
    }
    
    protected boolean isHibernateExtensionMapping() {
        return this.hibernateExtensionMapping;
    }
    
    public void setUpdatable(final boolean updatable) {
        this.updatable = updatable;
    }
    
    public void setInheritanceStatePerClass(final Map<XClass, InheritanceState> inheritanceStatePerClass) {
        this.inheritanceStatePerClass = inheritanceStatePerClass;
    }
    
    public void setInsertable(final boolean insertable) {
        this.insertable = insertable;
    }
    
    public void setCascadeStrategy(final String cascadeStrategy) {
        this.cascadeStrategy = cascadeStrategy;
    }
    
    public void setAccessType(final AccessType accessType) {
        this.accessType = accessType;
    }
    
    public void setInverseJoinColumns(final AnnotatedJoinColumns inverseJoinColumns) {
        this.inverseJoinColumns = inverseJoinColumns;
    }
    
    public void setJoinColumns(final AnnotatedJoinColumns joinColumns) {
        this.joinColumns = joinColumns;
    }
    
    public void setPropertyHolder(final PropertyHolder propertyHolder) {
        this.propertyHolder = propertyHolder;
    }
    
    public void setJpaOrderBy(final OrderBy jpaOrderBy) {
        this.jpaOrderBy = jpaOrderBy;
    }
    
    public void setSqlOrderBy(final ru.elementcraft.commons.__libraries__.org.hibernate.annotations.OrderBy sqlOrderBy) {
        this.sqlOrderBy = sqlOrderBy;
    }
    
    public void setSqlOrder(final SQLOrder sqlOrder) {
        this.sqlOrder = sqlOrder;
    }
    
    public void setNaturalSort(final SortNatural naturalSort) {
        this.naturalSort = naturalSort;
    }
    
    public void setComparatorSort(final SortComparator comparatorSort) {
        this.comparatorSort = comparatorSort;
    }
    
    public static CollectionBinder getCollectionBinder(final XProperty property, final boolean isHibernateExtensionMapping, final MetadataBuildingContext buildingContext) {
        final CollectionType typeAnnotation = HCANNHelper.findAnnotation(property, CollectionType.class);
        CollectionBinder binder;
        if (typeAnnotation != null) {
            binder = createBinderFromCustomTypeAnnotation(property, typeAnnotation, buildingContext);
            binder.explicitType = typeAnnotation.type().getName();
            for (final Parameter param : typeAnnotation.parameters()) {
                binder.explicitTypeParameters.put(param.name(), param.value());
            }
        }
        else {
            binder = createBinderAutomatically(property, buildingContext);
        }
        binder.setIsHibernateExtensionMapping(isHibernateExtensionMapping);
        return binder;
    }
    
    private static CollectionBinder createBinderAutomatically(final XProperty property, final MetadataBuildingContext context) {
        final CollectionClassification classification = determineCollectionClassification(property, context);
        final InFlightMetadataCollector.CollectionTypeRegistrationDescriptor typeRegistration = context.getMetadataCollector().findCollectionTypeRegistration(classification);
        return (typeRegistration != null) ? createBinderFromTypeRegistration(property, classification, typeRegistration, context) : createBinderFromProperty(property, context);
    }
    
    private static CollectionBinder createBinderFromTypeRegistration(final XProperty property, final CollectionClassification classification, final InFlightMetadataCollector.CollectionTypeRegistrationDescriptor typeRegistration, final MetadataBuildingContext buildingContext) {
        return createBinder(property, () -> createCustomType(property.getDeclaringClass().getName() + "#" + property.getName(), typeRegistration.getImplementation(), typeRegistration.getParameters(), buildingContext), classification, buildingContext);
    }
    
    private static ManagedBean<? extends UserCollectionType> createCustomType(final String role, final Class<? extends UserCollectionType> implementation, final Map<String, String> parameters, final MetadataBuildingContext buildingContext) {
        final boolean hasParameters = CollectionHelper.isNotEmpty(parameters);
        if (!buildingContext.getBuildingOptions().isAllowExtensionsInCdi()) {
            return MappingHelper.createLocalUserCollectionTypeBean(role, implementation, hasParameters, parameters);
        }
        final ManagedBean<? extends UserCollectionType> managedBean = buildingContext.getBuildingOptions().getServiceRegistry().requireService(ManagedBeanRegistry.class).getBean(implementation);
        if (hasParameters) {
            if (ParameterizedType.class.isAssignableFrom(managedBean.getBeanClass())) {
                final Properties copy = new Properties();
                copy.putAll(parameters);
                return new DelayedParameterizedTypeBean<UserCollectionType>(managedBean, copy);
            }
            BootLogging.BOOT_LOGGER.debugf("`@CollectionType` (%s) specified parameters, but the implementation does not implement `%s` which is used to inject them - `%s`", role, ParameterizedType.class.getName(), implementation.getName());
        }
        return managedBean;
    }
    
    private static CollectionBinder createBinderFromProperty(final XProperty property, final MetadataBuildingContext context) {
        final CollectionClassification classification = determineCollectionClassification(property, context);
        return createBinder(property, null, classification, context);
    }
    
    private static CollectionBinder createBinderFromCustomTypeAnnotation(final XProperty property, final CollectionType typeAnnotation, final MetadataBuildingContext buildingContext) {
        determineSemanticJavaType(property);
        final ManagedBean<? extends UserCollectionType> customTypeBean = resolveCustomType(property, typeAnnotation, buildingContext);
        return createBinder(property, () -> customTypeBean, ((UserCollectionType)customTypeBean.getBeanInstance()).getClassification(), buildingContext);
    }
    
    public static ManagedBean<? extends UserCollectionType> resolveCustomType(final XProperty property, final CollectionType typeAnnotation, final MetadataBuildingContext context) {
        final Properties parameters = extractParameters(typeAnnotation);
        return createCustomType(property.getDeclaringClass().getName() + "." + property.getName(), typeAnnotation.type(), (Map<String, String>)parameters, context);
    }
    
    private static Properties extractParameters(final CollectionType typeAnnotation) {
        final Parameter[] parameterAnnotations = typeAnnotation.parameters();
        final Properties configParams = new Properties(parameterAnnotations.length);
        for (final Parameter parameterAnnotation : parameterAnnotations) {
            configParams.put(parameterAnnotation.name(), parameterAnnotation.value());
        }
        return configParams;
    }
    
    private static CollectionBinder createBinder(final XProperty property, final Supplier<ManagedBean<? extends UserCollectionType>> customTypeBeanAccess, final CollectionClassification classification, final MetadataBuildingContext buildingContext) {
        switch (classification) {
            case ARRAY: {
                return property.getElementClass().isPrimitive() ? new PrimitiveArrayBinder(customTypeBeanAccess, buildingContext) : new ArrayBinder(customTypeBeanAccess, buildingContext);
            }
            case BAG: {
                return new BagBinder(customTypeBeanAccess, buildingContext);
            }
            case ID_BAG: {
                return new IdBagBinder(customTypeBeanAccess, buildingContext);
            }
            case LIST: {
                return new ListBinder(customTypeBeanAccess, buildingContext);
            }
            case MAP:
            case ORDERED_MAP: {
                return new MapBinder(customTypeBeanAccess, false, buildingContext);
            }
            case SORTED_MAP: {
                return new MapBinder(customTypeBeanAccess, true, buildingContext);
            }
            case SET:
            case ORDERED_SET: {
                return new SetBinder(customTypeBeanAccess, false, buildingContext);
            }
            case SORTED_SET: {
                return new SetBinder(customTypeBeanAccess, true, buildingContext);
            }
            default: {
                throw new AnnotationException(String.format(Locale.ROOT, "Unable to determine proper CollectionBinder (`%s) : %s.%s", classification, property.getDeclaringClass().getName(), property.getName()));
            }
        }
    }
    
    private static CollectionClassification determineCollectionClassification(final XProperty property, final MetadataBuildingContext buildingContext) {
        if (property.isArray()) {
            return CollectionClassification.ARRAY;
        }
        if (HCANNHelper.findAnnotation(property, Bag.class) == null) {
            return determineCollectionClassification(determineSemanticJavaType(property), property, buildingContext);
        }
        if (property.isAnnotationPresent(OrderColumn.class)) {
            throw new AnnotationException("Attribute '" + StringHelper.qualify(property.getDeclaringClass().getName(), property.getName()) + "' is annotated '@Bag' and may not also be annotated '@OrderColumn'");
        }
        if (property.isAnnotationPresent(ListIndexBase.class)) {
            throw new AnnotationException("Attribute '" + StringHelper.qualify(property.getDeclaringClass().getName(), property.getName()) + "' is annotated '@Bag' and may not also be annotated '@ListIndexBase'");
        }
        final Class<?> collectionJavaType = property.getCollectionClass();
        if (List.class.equals(collectionJavaType) || java.util.Collection.class.equals(collectionJavaType)) {
            return CollectionClassification.BAG;
        }
        throw new AnnotationException(String.format(Locale.ROOT, "Attribute '%s.%s' of type '%s' is annotated '@Bag' (bags are of type '%s' or '%s')", property.getDeclaringClass().getName(), property.getName(), collectionJavaType.getName(), List.class.getName(), java.util.Collection.class.getName()));
    }
    
    private static CollectionClassification determineCollectionClassification(final Class<?> semanticJavaType, final XProperty property, final MetadataBuildingContext buildingContext) {
        if (semanticJavaType.isArray()) {
            return CollectionClassification.ARRAY;
        }
        if (property.isAnnotationPresent(CollectionId.class) || property.isAnnotationPresent(CollectionIdJdbcType.class) || property.isAnnotationPresent(CollectionIdJdbcTypeCode.class) || property.isAnnotationPresent(CollectionIdJavaType.class)) {
            return CollectionClassification.ID_BAG;
        }
        if (List.class.isAssignableFrom(semanticJavaType)) {
            if (property.isAnnotationPresent(OrderColumn.class) || property.isAnnotationPresent(ru.elementcraft.commons.__libraries__.org.hibernate.annotations.IndexColumn.class) || property.isAnnotationPresent(ListIndexBase.class) || property.isAnnotationPresent(ListIndexJdbcType.class) || property.isAnnotationPresent(ListIndexJdbcTypeCode.class) || property.isAnnotationPresent(ListIndexJavaType.class)) {
                return CollectionClassification.LIST;
            }
            if (property.isAnnotationPresent(OrderBy.class) || property.isAnnotationPresent(ru.elementcraft.commons.__libraries__.org.hibernate.annotations.OrderBy.class)) {
                return CollectionClassification.BAG;
            }
            final ManyToMany manyToMany = property.getAnnotation(ManyToMany.class);
            if (manyToMany != null && !manyToMany.mappedBy().isEmpty()) {
                return CollectionClassification.BAG;
            }
            final OneToMany oneToMany = property.getAnnotation(OneToMany.class);
            if (oneToMany != null && !oneToMany.mappedBy().isEmpty()) {
                return CollectionClassification.BAG;
            }
            return buildingContext.getBuildingOptions().getMappingDefaults().getImplicitListClassification();
        }
        else {
            if (SortedSet.class.isAssignableFrom(semanticJavaType)) {
                return CollectionClassification.SORTED_SET;
            }
            if (Set.class.isAssignableFrom(semanticJavaType)) {
                return CollectionClassification.SET;
            }
            if (SortedMap.class.isAssignableFrom(semanticJavaType)) {
                return CollectionClassification.SORTED_MAP;
            }
            if (Map.class.isAssignableFrom(semanticJavaType)) {
                return CollectionClassification.MAP;
            }
            if (!java.util.Collection.class.isAssignableFrom(semanticJavaType)) {
                return null;
            }
            if (property.isAnnotationPresent(CollectionId.class)) {
                return CollectionClassification.ID_BAG;
            }
            return CollectionClassification.BAG;
        }
    }
    
    private static Class<?> determineSemanticJavaType(final XProperty property) {
        final Class<? extends java.util.Collection> collectionClass = property.getCollectionClass();
        if (collectionClass != null) {
            return inferCollectionClassFromSubclass(collectionClass);
        }
        throw new AnnotationException(String.format(Locale.ROOT, "Property '%s.%s' is not a collection and may not be a '@OneToMany', '@ManyToMany', or '@ElementCollection'", property.getDeclaringClass().getName(), property.getName()));
    }
    
    private static Class<?> inferCollectionClassFromSubclass(final Class<?> clazz) {
        for (final Class<?> priorityClass : CollectionBinder.INFERRED_CLASS_PRIORITY) {
            if (priorityClass.isAssignableFrom(clazz)) {
                return priorityClass;
            }
        }
        return null;
    }
    
    public void setMappedBy(final String mappedBy) {
        this.mappedBy = StringHelper.nullIfEmpty(mappedBy);
    }
    
    public void setTableBinder(final TableBinder tableBinder) {
        this.tableBinder = tableBinder;
    }
    
    public void setElementType(final XClass collectionElementType) {
        this.collectionElementType = collectionElementType;
    }
    
    public void setTargetEntity(final XClass targetEntity) {
        this.targetEntity = targetEntity;
    }
    
    protected abstract Collection createCollection(final PersistentClass p0);
    
    public Collection getCollection() {
        return this.collection;
    }
    
    public void setPropertyName(final String propertyName) {
        this.propertyName = propertyName;
    }
    
    public void setDeclaringClass(final XClass declaringClass) {
        this.declaringClass = declaringClass;
        this.declaringClassSet = true;
    }
    
    public void bind() {
        this.collection = this.createCollection(this.propertyHolder.getPersistentClass());
        final String role = StringHelper.qualify(this.propertyHolder.getPath(), this.propertyName);
        CollectionBinder.LOG.debugf("Collection role: %s", role);
        this.collection.setRole(role);
        this.collection.setMappedByProperty(this.mappedBy);
        this.checkMapKeyColumn();
        this.bindExplicitTypes();
        this.defineFetchingStrategy();
        this.collection.setMutable(this.isMutable());
        final boolean isUnowned = this.isUnownedCollection();
        this.bindOptimisticLock(isUnowned);
        this.bindCustomPersister();
        this.applySortingAndOrdering();
        this.bindCache();
        this.bindLoader();
        this.detectMappedByProblem(isUnowned);
        this.collection.setInverse(isUnowned);
        this.scheduleSecondPass(isUnowned);
        this.buildingContext.getMetadataCollector().addCollectionBinding(this.collection);
        this.bindProperty();
    }
    
    private boolean isUnownedCollection() {
        return this.mappedBy != null;
    }
    
    private boolean isMutable() {
        return !this.property.isAnnotationPresent(Immutable.class);
    }
    
    private void checkMapKeyColumn() {
        if (this.property.isAnnotationPresent(MapKeyColumn.class) && this.hasMapKeyProperty) {
            throw new AnnotationException("Collection '" + StringHelper.qualify(this.propertyHolder.getPath(), this.propertyName) + "' is annotated both '@MapKey' and '@MapKeyColumn'");
        }
    }
    
    private void scheduleSecondPass(final boolean isMappedBy) {
        final InFlightMetadataCollector metadataCollector = this.buildingContext.getMetadataCollector();
        if (!this.oneToMany && isMappedBy) {
            metadataCollector.addMappedBy(this.getElementType().getName(), this.mappedBy, this.propertyName);
        }
        if (this.inheritanceStatePerClass == null) {
            throw new AssertionFailure("inheritanceStatePerClass not set");
        }
        metadataCollector.addSecondPass(this.getSecondPass(), !isMappedBy);
    }
    
    private void bindCustomPersister() {
        final Persister persisterAnn = this.property.getAnnotation(Persister.class);
        if (persisterAnn != null) {
            final Class clazz = persisterAnn.impl();
            if (!CollectionPersister.class.isAssignableFrom(clazz)) {
                throw new AnnotationException("Persister class '" + clazz.getName() + "' does not implement 'CollectionPersister'");
            }
            this.collection.setCollectionPersisterClass(clazz);
        }
    }
    
    private void bindOptimisticLock(final boolean isMappedBy) {
        final OptimisticLock lockAnn = this.property.getAnnotation(OptimisticLock.class);
        final boolean includeInOptimisticLockChecks = (lockAnn != null) ? (!lockAnn.excluded()) : (!isMappedBy);
        this.collection.setOptimisticLocked(includeInOptimisticLockChecks);
    }
    
    private void bindCache() {
        if (StringHelper.isNotEmpty(this.cacheConcurrencyStrategy)) {
            this.collection.setCacheConcurrencyStrategy(this.cacheConcurrencyStrategy);
            this.collection.setCacheRegionName(this.cacheRegionName);
        }
        this.collection.setQueryCacheLayout(this.queryCacheLayout);
    }
    
    private void bindExplicitTypes() {
        final InFlightMetadataCollector metadataCollector = this.buildingContext.getMetadataCollector();
        if (this.explicitType != null) {
            final TypeDefinition typeDef = metadataCollector.getTypeDefinition(this.explicitType);
            if (typeDef == null) {
                this.collection.setTypeName(this.explicitType);
                this.collection.setTypeParameters(this.explicitTypeParameters);
            }
            else {
                this.collection.setTypeName(typeDef.getTypeImplementorClass().getName());
                this.collection.setTypeParameters(typeDef.getParameters());
            }
        }
    }
    
    private void detectMappedByProblem(final boolean isMappedBy) {
        if (isMappedBy && (this.property.isAnnotationPresent(JoinColumn.class) || this.property.isAnnotationPresent(JoinColumns.class))) {
            throw new AnnotationException("Association '" + StringHelper.qualify(this.propertyHolder.getPath(), this.propertyName) + "' is 'mappedBy' another entity and may not specify the '@JoinColumn'");
        }
        if (isMappedBy && this.propertyHolder.getJoinTable(this.property) != null) {
            throw new AnnotationException("Association '" + StringHelper.qualify(this.propertyHolder.getPath(), this.propertyName) + "' is 'mappedBy' another entity and may not specify the '@JoinTable'");
        }
        if (!isMappedBy && this.oneToMany && this.property.isAnnotationPresent(OnDelete.class) && !this.property.isAnnotationPresent(JoinColumn.class) && !this.property.isAnnotationPresent(JoinColumns.class)) {
            throw new AnnotationException("Unidirectional '@OneToMany' association '" + StringHelper.qualify(this.propertyHolder.getPath(), this.propertyName) + "' is annotated '@OnDelete' and must explicitly specify a '@JoinColumn'");
        }
    }
    
    private void bindProperty() {
        final PropertyBinder binder = new PropertyBinder();
        binder.setName(this.propertyName);
        binder.setValue(this.collection);
        binder.setCascade(this.cascadeStrategy);
        if (this.cascadeStrategy != null && this.cascadeStrategy.contains("delete-orphan")) {
            this.collection.setOrphanDelete(true);
        }
        binder.setLazy(this.collection.isLazy());
        final LazyGroup lazyGroupAnnotation = this.property.getAnnotation(LazyGroup.class);
        if (lazyGroupAnnotation != null) {
            binder.setLazyGroup(lazyGroupAnnotation.value());
        }
        binder.setAccessType(this.accessType);
        binder.setProperty(this.property);
        binder.setInsertable(this.insertable);
        binder.setUpdatable(this.updatable);
        binder.setBuildingContext(this.buildingContext);
        binder.setHolder(this.propertyHolder);
        final Property prop = binder.makeProperty();
        if (!this.declaringClassSet) {
            throw new AssertionFailure("DeclaringClass is not set in CollectionBinder while binding");
        }
        this.propertyHolder.addProperty(prop, this.declaringClass);
        binder.callAttributeBindersInSecondPass(prop);
    }
    
    private void bindLoader() {
        final SQLInsert sqlInsert = this.property.getAnnotation(SQLInsert.class);
        if (sqlInsert != null) {
            this.collection.setCustomSQLInsert(sqlInsert.sql().trim(), sqlInsert.callable(), ExecuteUpdateResultCheckStyle.fromResultCheckStyle(sqlInsert.check()));
            if (sqlInsert.verify() != Expectation.class) {
                this.collection.setInsertExpectation(ReflectHelper.getDefaultSupplier(sqlInsert.verify()));
            }
        }
        final SQLUpdate sqlUpdate = this.property.getAnnotation(SQLUpdate.class);
        if (sqlUpdate != null) {
            this.collection.setCustomSQLUpdate(sqlUpdate.sql().trim(), sqlUpdate.callable(), ExecuteUpdateResultCheckStyle.fromResultCheckStyle(sqlUpdate.check()));
            if (sqlUpdate.verify() != Expectation.class) {
                this.collection.setUpdateExpectation(ReflectHelper.getDefaultSupplier(sqlUpdate.verify()));
            }
        }
        final SQLDelete sqlDelete = this.property.getAnnotation(SQLDelete.class);
        if (sqlDelete != null) {
            this.collection.setCustomSQLDelete(sqlDelete.sql().trim(), sqlDelete.callable(), ExecuteUpdateResultCheckStyle.fromResultCheckStyle(sqlDelete.check()));
            if (sqlDelete.verify() != Expectation.class) {
                this.collection.setDeleteExpectation(ReflectHelper.getDefaultSupplier(sqlDelete.verify()));
            }
        }
        final SQLDeleteAll sqlDeleteAll = this.property.getAnnotation(SQLDeleteAll.class);
        if (sqlDeleteAll != null) {
            this.collection.setCustomSQLDeleteAll(sqlDeleteAll.sql().trim(), sqlDeleteAll.callable(), ExecuteUpdateResultCheckStyle.fromResultCheckStyle(sqlDeleteAll.check()));
            if (sqlDeleteAll.verify() != Expectation.class) {
                this.collection.setDeleteAllExpectation(ReflectHelper.getDefaultSupplier(sqlDeleteAll.verify()));
            }
        }
        final SQLSelect sqlSelect = this.property.getAnnotation(SQLSelect.class);
        if (sqlSelect != null) {
            final String loaderName = this.collection.getRole() + "$SQLSelect";
            this.collection.setLoaderName(loaderName);
            QueryBinder.bindNativeQuery(loaderName, sqlSelect, null, this.buildingContext);
        }
        final HQLSelect hqlSelect = this.property.getAnnotation(HQLSelect.class);
        if (hqlSelect != null) {
            final String loaderName2 = this.collection.getRole() + "$HQLSelect";
            this.collection.setLoaderName(loaderName2);
            QueryBinder.bindQuery(loaderName2, hqlSelect, this.buildingContext);
        }
        final Loader loader = this.property.getAnnotation(Loader.class);
        if (loader != null) {
            this.collection.setLoaderName(loader.namedQuery());
        }
    }
    
    private void applySortingAndOrdering() {
        if (this.naturalSort != null && this.comparatorSort != null) {
            throw this.buildIllegalSortCombination();
        }
        final boolean sorted = this.naturalSort != null || this.comparatorSort != null;
        Class<? extends Comparator<?>> comparatorClass;
        if (this.naturalSort != null) {
            comparatorClass = null;
        }
        else if (this.comparatorSort != null) {
            comparatorClass = this.comparatorSort.value();
        }
        else {
            comparatorClass = null;
        }
        if (this.jpaOrderBy != null && (this.sqlOrderBy != null || this.sqlOrder != null)) {
            throw this.buildIllegalOrderCombination();
        }
        final boolean ordered = this.jpaOrderBy != null || this.sqlOrderBy != null || this.sqlOrder != null;
        if (ordered) {
            if (this.sqlOrderBy != null) {
                this.collection.setOrderBy(this.sqlOrderBy.clause());
            }
            if (this.sqlOrder != null) {
                this.collection.setOrderBy(this.sqlOrder.value());
            }
        }
        final boolean isSorted = this.isSortedCollection || sorted;
        if (isSorted && ordered) {
            throw this.buildIllegalOrderAndSortCombination();
        }
        this.collection.setSorted(isSorted);
        this.instantiateComparator(this.collection, comparatorClass);
    }
    
    private void instantiateComparator(final Collection collection, final Class<? extends Comparator<?>> comparatorClass) {
        if (comparatorClass != null) {
            try {
                collection.setComparator((Comparator)comparatorClass.newInstance());
            }
            catch (final Exception e) {
                throw new AnnotationException(String.format("Could not instantiate comparator class '%s' for collection '%s'", comparatorClass.getName(), this.safeCollectionRole()), e);
            }
        }
    }
    
    private AnnotationException buildIllegalOrderCombination() {
        return new AnnotationException(String.format(Locale.ROOT, "Collection '%s' is annotated both '@%s' and '@%s'", this.safeCollectionRole(), OrderBy.class.getName(), ru.elementcraft.commons.__libraries__.org.hibernate.annotations.OrderBy.class.getName()));
    }
    
    private AnnotationException buildIllegalOrderAndSortCombination() {
        throw new AnnotationException(String.format(Locale.ROOT, "Collection '%s' is both sorted and ordered (only one of '@%s', '@%s', '@%s', and '@%s' may be used)", this.safeCollectionRole(), OrderBy.class.getName(), ru.elementcraft.commons.__libraries__.org.hibernate.annotations.OrderBy.class.getName(), SortComparator.class.getName(), SortNatural.class.getName()));
    }
    
    private AnnotationException buildIllegalSortCombination() {
        return new AnnotationException(String.format("Collection '%s' is annotated both '@%s' and '@%s'", this.safeCollectionRole(), SortNatural.class.getName(), SortComparator.class.getName()));
    }
    
    private void defineFetchingStrategy() {
        this.handleLazy();
        this.handleFetch();
        this.handleFetchProfileOverrides();
    }
    
    private void handleFetchProfileOverrides() {
        if (this.property.isAnnotationPresent(FetchProfileOverride.class)) {
            final FetchProfileOverride fetch = this.property.getAnnotation(FetchProfileOverride.class);
            this.buildingContext.getMetadataCollector().addSecondPass(new FetchSecondPass(fetch, this.propertyHolder, this.propertyName, this.buildingContext));
        }
        else if (this.property.isAnnotationPresent(FetchProfileOverrides.class)) {
            for (final FetchProfileOverride fetch2 : this.property.getAnnotation(FetchProfileOverrides.class).value()) {
                this.buildingContext.getMetadataCollector().addSecondPass(new FetchSecondPass(fetch2, this.propertyHolder, this.propertyName, this.buildingContext));
            }
        }
    }
    
    private void handleFetch() {
        if (this.property.isAnnotationPresent(Fetch.class)) {
            this.setHibernateFetchMode(this.property.getAnnotation(Fetch.class).value());
        }
        else {
            this.collection.setFetchMode(BinderHelper.getFetchMode(this.getJpaFetchType()));
        }
    }
    
    private void setHibernateFetchMode(final FetchMode fetchMode) {
        switch (fetchMode) {
            case JOIN: {
                this.collection.setFetchMode(ru.elementcraft.commons.__libraries__.org.hibernate.FetchMode.JOIN);
                this.collection.setLazy(false);
                break;
            }
            case SELECT: {
                this.collection.setFetchMode(ru.elementcraft.commons.__libraries__.org.hibernate.FetchMode.SELECT);
                break;
            }
            case SUBSELECT: {
                this.collection.setFetchMode(ru.elementcraft.commons.__libraries__.org.hibernate.FetchMode.SELECT);
                this.collection.setSubselectLoadable(true);
                this.collection.getOwner().setSubselectLoadableCollections(true);
                break;
            }
            default: {
                throw new AssertionFailure("unknown fetch type");
            }
        }
    }
    
    private void handleLazy() {
        final FetchType jpaFetchType = this.getJpaFetchType();
        if (this.property.isAnnotationPresent(LazyCollection.class)) {
            final LazyCollection lazy = this.property.getAnnotation(LazyCollection.class);
            final boolean eager = lazy.value() == LazyCollectionOption.FALSE;
            if (!eager && jpaFetchType == FetchType.EAGER) {
                throw new AnnotationException("Collection '" + this.safeCollectionRole() + "' is marked 'fetch=EAGER' and '@LazyCollection(" + lazy.value() + ")'");
            }
            this.collection.setLazy(!eager);
            this.collection.setExtraLazy(lazy.value() == LazyCollectionOption.EXTRA);
        }
        else {
            this.collection.setLazy(jpaFetchType == FetchType.LAZY);
            this.collection.setExtraLazy(false);
        }
    }
    
    private FetchType getJpaFetchType() {
        final OneToMany oneToMany = this.property.getAnnotation(OneToMany.class);
        final ManyToMany manyToMany = this.property.getAnnotation(ManyToMany.class);
        final ElementCollection elementCollection = this.property.getAnnotation(ElementCollection.class);
        final ManyToAny manyToAny = this.property.getAnnotation(ManyToAny.class);
        if (oneToMany != null) {
            return oneToMany.fetch();
        }
        if (manyToMany != null) {
            return manyToMany.fetch();
        }
        if (elementCollection != null) {
            return elementCollection.fetch();
        }
        if (manyToAny != null) {
            return FetchType.LAZY;
        }
        throw new AssertionFailure("Define fetch strategy on a property not annotated with @ManyToOne nor @OneToMany nor @CollectionOfElements");
    }
    
    XClass getElementType() {
        if (!BinderHelper.isDefault(this.targetEntity, this.buildingContext)) {
            return this.targetEntity;
        }
        if (this.collectionElementType != null) {
            return this.collectionElementType;
        }
        throw new AnnotationException("Collection '" + this.safeCollectionRole() + "' is declared with a raw type and has an explicit 'targetEntity'");
    }
    
    SecondPass getSecondPass() {
        return new CollectionSecondPass(this.collection) {
            @Override
            public void secondPass(final Map<String, PersistentClass> persistentClasses) throws MappingException {
                CollectionBinder.this.bindStarToManySecondPass(persistentClasses);
            }
        };
    }
    
    protected boolean bindStarToManySecondPass(final Map<String, PersistentClass> persistentClasses) {
        if (this.noAssociationTable(persistentClasses)) {
            this.bindOneToManySecondPass(persistentClasses);
            return true;
        }
        this.bindManyToManySecondPass(persistentClasses);
        return false;
    }
    
    private boolean isReversePropertyInJoin(final XClass elementType, final PersistentClass persistentClass, final Map<String, PersistentClass> persistentClasses) {
        if (persistentClass != null && this.isUnownedCollection()) {
            Property mappedByProperty;
            try {
                mappedByProperty = persistentClass.getRecursiveProperty(this.mappedBy);
            }
            catch (final MappingException e) {
                throw new AnnotationException("Collection '" + this.safeCollectionRole() + "' is 'mappedBy' a property named '" + this.mappedBy + "' which does not exist in the target entity '" + elementType.getName());
            }
            BinderHelper.checkMappedByType(this.mappedBy, mappedByProperty.getValue(), this.propertyName, this.propertyHolder, persistentClasses);
            return persistentClass.getJoinNumber(mappedByProperty) != 0;
        }
        return false;
    }
    
    private boolean noAssociationTable(final Map<String, PersistentClass> persistentClasses) {
        final PersistentClass persistentClass = persistentClasses.get(this.getElementType().getName());
        return persistentClass != null && !this.isReversePropertyInJoin(this.getElementType(), persistentClass, persistentClasses) && this.oneToMany && !this.isExplicitAssociationTable && (this.implicitJoinColumn() || this.explicitForeignJoinColumn());
    }
    
    private boolean implicitJoinColumn() {
        return this.joinColumns.getJoinColumns().get(0).isImplicit() && this.isUnownedCollection();
    }
    
    private boolean explicitForeignJoinColumn() {
        return !this.foreignJoinColumns.getJoinColumns().get(0).isImplicit();
    }
    
    protected void bindOneToManySecondPass(final Map<String, PersistentClass> persistentClasses) {
        if (this.property == null) {
            throw new AssertionFailure("null was passed for argument property");
        }
        this.logOneToManySecondPass();
        final ru.elementcraft.commons.__libraries__.org.hibernate.mapping.OneToMany oneToMany = new ru.elementcraft.commons.__libraries__.org.hibernate.mapping.OneToMany(this.buildingContext, this.getCollection().getOwner());
        this.collection.setElement(oneToMany);
        oneToMany.setReferencedEntityName(this.getElementType().getName());
        oneToMany.setNotFoundAction(this.notFoundAction);
        final String referencedEntityName = oneToMany.getReferencedEntityName();
        final PersistentClass associatedClass = persistentClasses.get(referencedEntityName);
        this.handleJpaOrderBy(this.collection, associatedClass);
        if (associatedClass == null) {
            throw new MappingException(String.format("Association [%s] for entity [%s] references unmapped class [%s]", this.propertyName, this.propertyHolder.getClassName(), referencedEntityName));
        }
        oneToMany.setAssociatedClass(associatedClass);
        final Map<String, Join> joins = this.buildingContext.getMetadataCollector().getJoins(referencedEntityName);
        this.foreignJoinColumns.setPropertyHolder(PropertyHolderBuilder.buildPropertyHolder(associatedClass, joins, this.foreignJoinColumns.getBuildingContext(), this.inheritanceStatePerClass));
        this.foreignJoinColumns.setJoins(joins);
        if (this.foreignJoinColumns.hasMappedBy()) {
            this.collection.setCollectionTable(associatedClass.getRecursiveProperty(this.foreignJoinColumns.getMappedBy()).getValue().getTable());
        }
        else {
            this.collection.setCollectionTable(this.foreignJoinColumns.getTable());
        }
        if (CollectionBinder.LOG.isDebugEnabled()) {
            CollectionBinder.LOG.debugf("Mapping collection: %s -> %s", this.collection.getRole(), this.collection.getCollectionTable().getName());
        }
        this.bindSynchronize();
        this.bindFilters(false);
        this.handleWhere(false);
        final PersistentClass targetEntity = persistentClasses.get(this.getElementType().getName());
        this.bindCollectionSecondPass(targetEntity, this.foreignJoinColumns);
        if (!this.collection.isInverse() && !this.collection.getKey().isNullable()) {
            this.createOneToManyBackref(oneToMany);
        }
    }
    
    private void createOneToManyBackref(final ru.elementcraft.commons.__libraries__.org.hibernate.mapping.OneToMany oneToMany) {
        final InFlightMetadataCollector collector = this.buildingContext.getMetadataCollector();
        final String entityName = oneToMany.getReferencedEntityName();
        final PersistentClass referenced = collector.getEntityBinding(entityName);
        final Backref backref = new Backref();
        final String backrefName = "_" + this.foreignJoinColumns.getPropertyName() + "_" + this.foreignJoinColumns.getColumns().get(0).getLogicalColumnName() + "Backref";
        backref.setName(backrefName);
        backref.setOptional(true);
        backref.setUpdateable(false);
        backref.setSelectable(false);
        backref.setCollectionRole(this.collection.getRole());
        backref.setEntityName(this.collection.getOwner().getEntityName());
        backref.setValue(this.collection.getKey());
        referenced.addProperty(backref);
    }
    
    private void handleJpaOrderBy(final Collection collection, final PersistentClass associatedClass) {
        if (this.jpaOrderBy != null) {
            final String orderByFragment = buildOrderByClauseFromHql(this.jpaOrderBy.value(), associatedClass);
            if (StringHelper.isNotEmpty(orderByFragment)) {
                collection.setOrderBy(orderByFragment);
            }
        }
    }
    
    private void bindSynchronize() {
        if (this.property.isAnnotationPresent(Synchronize.class)) {
            final JdbcEnvironment jdbcEnvironment = this.buildingContext.getMetadataCollector().getDatabase().getJdbcEnvironment();
            final Synchronize synchronize = this.property.getAnnotation(Synchronize.class);
            for (final String table : synchronize.value()) {
                final String physicalName = synchronize.logical() ? this.toPhysicalName(jdbcEnvironment, table) : table;
                this.collection.addSynchronizedTable(physicalName);
            }
        }
    }
    
    private String toPhysicalName(final JdbcEnvironment jdbcEnvironment, final String logicalName) {
        return this.buildingContext.getBuildingOptions().getPhysicalNamingStrategy().toPhysicalTableName(jdbcEnvironment.getIdentifierHelper().toIdentifier(logicalName), jdbcEnvironment).render(jdbcEnvironment.getDialect());
    }
    
    private void bindFilters(final boolean hasAssociationTable) {
        final Filter simpleFilter = this.property.getAnnotation(Filter.class);
        if (simpleFilter != null) {
            this.addFilter(hasAssociationTable, simpleFilter);
        }
        final Filters filters = BinderHelper.getOverridableAnnotation(this.property, Filters.class, this.buildingContext);
        if (filters != null) {
            for (final Filter filter : filters.value()) {
                this.addFilter(hasAssociationTable, filter);
            }
        }
        final FilterJoinTable simpleFilterJoinTable = this.property.getAnnotation(FilterJoinTable.class);
        if (simpleFilterJoinTable != null) {
            this.addFilter(hasAssociationTable, simpleFilterJoinTable);
        }
        final FilterJoinTables filterJoinTables = this.property.getAnnotation(FilterJoinTables.class);
        if (filterJoinTables != null) {
            for (final FilterJoinTable filter2 : filterJoinTables.value()) {
                this.addFilter(hasAssociationTable, filter2);
            }
        }
    }
    
    private void addFilter(final boolean hasAssociationTable, final Filter filter) {
        if (hasAssociationTable) {
            this.collection.addManyToManyFilter(filter.name(), this.getFilterCondition(filter), filter.deduceAliasInjectionPoints(), BinderHelper.toAliasTableMap(filter.aliases()), BinderHelper.toAliasEntityMap(filter.aliases()));
        }
        else {
            this.collection.addFilter(filter.name(), this.getFilterCondition(filter), filter.deduceAliasInjectionPoints(), BinderHelper.toAliasTableMap(filter.aliases()), BinderHelper.toAliasEntityMap(filter.aliases()));
        }
    }
    
    private void handleWhere(final boolean hasAssociationTable) {
        final String whereClause = this.getWhereClause();
        if (hasAssociationTable) {
            this.collection.setManyToManyWhere(whereClause);
        }
        else {
            this.collection.setWhere(whereClause);
        }
        final String whereJoinTableClause = this.getWhereJoinTableClause();
        if (StringHelper.isNotEmpty(whereJoinTableClause)) {
            if (!hasAssociationTable) {
                throw new AnnotationException("Collection '" + StringHelper.qualify(this.propertyHolder.getPath(), this.propertyName) + "' is an association with no join table and may not have a 'WhereJoinTable'");
            }
            this.collection.setWhere(whereJoinTableClause);
        }
    }
    
    private String getWhereJoinTableClause() {
        final SQLJoinTableRestriction joinTableRestriction = this.property.getAnnotation(SQLJoinTableRestriction.class);
        if (joinTableRestriction != null) {
            return joinTableRestriction.value();
        }
        final WhereJoinTable whereJoinTable = this.property.getAnnotation(WhereJoinTable.class);
        return (whereJoinTable == null) ? null : whereJoinTable.clause();
    }
    
    private String getWhereClause() {
        return StringHelper.getNonEmptyOrConjunctionIfBothNonEmpty(this.getWhereOnClassClause(), this.getWhereOnCollectionClause());
    }
    
    private String getWhereOnCollectionClause() {
        final SQLRestriction restrictionOnCollection = BinderHelper.getOverridableAnnotation(this.property, SQLRestriction.class, this.getBuildingContext());
        if (restrictionOnCollection != null) {
            return restrictionOnCollection.value();
        }
        final Where whereOnCollection = BinderHelper.getOverridableAnnotation(this.property, Where.class, this.buildingContext);
        if (whereOnCollection != null) {
            return whereOnCollection.clause();
        }
        return null;
    }
    
    private String getWhereOnClassClause() {
        final XClass elementClass = this.property.getElementClass();
        if (elementClass == null || !ModelBinder.useEntityWhereClauseForCollections(this.buildingContext)) {
            return null;
        }
        final SQLRestriction restrictionOnClass = BinderHelper.getOverridableAnnotation(elementClass, SQLRestriction.class, this.buildingContext);
        if (restrictionOnClass != null) {
            return restrictionOnClass.value();
        }
        final Where whereOnClass = BinderHelper.getOverridableAnnotation(elementClass, Where.class, this.buildingContext);
        if (whereOnClass != null) {
            return whereOnClass.clause();
        }
        return null;
    }
    
    private void addFilter(final boolean hasAssociationTable, final FilterJoinTable filter) {
        if (hasAssociationTable) {
            this.collection.addFilter(filter.name(), this.getFilterConditionForJoinTable(filter), filter.deduceAliasInjectionPoints(), BinderHelper.toAliasTableMap(filter.aliases()), BinderHelper.toAliasEntityMap(filter.aliases()));
            return;
        }
        throw new AnnotationException("Collection '" + StringHelper.qualify(this.propertyHolder.getPath(), this.propertyName) + "' is an association with no join table and may not have a '@FilterJoinTable'");
    }
    
    private String getFilterConditionForJoinTable(final FilterJoinTable filter) {
        final String condition = filter.condition();
        return condition.isEmpty() ? this.getDefaultFilterCondition(filter.name(), filter) : condition;
    }
    
    private String getFilterCondition(final Filter filter) {
        final String condition = filter.condition();
        return condition.isEmpty() ? this.getDefaultFilterCondition(filter.name(), filter) : condition;
    }
    
    private String getDefaultFilterCondition(final String name, final Annotation annotation) {
        final FilterDefinition definition = this.buildingContext.getMetadataCollector().getFilterDefinition(name);
        if (definition == null) {
            throw new AnnotationException("Collection '" + StringHelper.qualify(this.propertyHolder.getPath(), this.propertyName) + "' has a '@" + annotation.annotationType().getSimpleName() + "' for an undefined filter named '" + name);
        }
        final String defaultCondition = definition.getDefaultFilterCondition();
        if (StringHelper.isEmpty(defaultCondition)) {
            throw new AnnotationException("Collection '" + StringHelper.qualify(this.propertyHolder.getPath(), this.propertyName) + "' has a '@" + annotation.annotationType().getSimpleName() + "' with no 'condition' and no default condition was given by the '@FilterDef' named '" + name);
        }
        return defaultCondition;
    }
    
    public void setCache(final Cache cache) {
        if (cache != null) {
            this.cacheRegionName = StringHelper.nullIfEmpty(cache.region());
            this.cacheConcurrencyStrategy = EntityBinder.getCacheConcurrencyStrategy(cache.usage());
        }
        else {
            this.cacheConcurrencyStrategy = null;
            this.cacheRegionName = null;
        }
    }
    
    public void setQueryCacheLayout(final QueryCacheLayout queryCacheLayout) {
        this.queryCacheLayout = ((queryCacheLayout == null) ? null : queryCacheLayout.layout());
    }
    
    public void setOneToMany(final boolean oneToMany) {
        this.oneToMany = oneToMany;
    }
    
    public void setIndexColumn(final IndexColumn indexColumn) {
        this.indexColumn = indexColumn;
    }
    
    public void setMapKey(final MapKey key) {
        this.hasMapKeyProperty = (key != null);
        if (this.hasMapKeyProperty) {
            this.mapKeyPropertyName = StringHelper.nullIfEmpty(key.name());
        }
    }
    
    private static String buildOrderByClauseFromHql(final String orderByFragment, final PersistentClass associatedClass) {
        if (orderByFragment == null) {
            return null;
        }
        if (orderByFragment.isEmpty()) {
            return buildOrderById(associatedClass, " asc");
        }
        if ("desc".equalsIgnoreCase(orderByFragment)) {
            return buildOrderById(associatedClass, " desc");
        }
        return orderByFragment;
    }
    
    private static String buildOrderById(final PersistentClass associatedClass, final String order) {
        final StringBuilder sb = new StringBuilder();
        for (final Selectable selectable : associatedClass.getIdentifier().getSelectables()) {
            sb.append(selectable.getText());
            sb.append(order);
            sb.append(", ");
        }
        sb.setLength();
        return sb.toString();
    }
    
    public static String adjustUserSuppliedValueCollectionOrderingFragment(String orderByFragment) {
        if (orderByFragment != null) {
            orderByFragment = orderByFragment.trim();
            if (orderByFragment.length() == 0 || orderByFragment.equalsIgnoreCase("asc")) {
                return "$element$ asc";
            }
            if (orderByFragment.equalsIgnoreCase("desc")) {
                return "$element$ desc";
            }
        }
        return orderByFragment;
    }
    
    private DependantValue buildCollectionKey(final AnnotatedJoinColumns joinColumns, final OnDeleteAction onDeleteAction) {
        final boolean noConstraintByDefault = this.buildingContext.getBuildingOptions().isNoConstraintByDefault();
        this.overrideReferencedPropertyName(this.collection, joinColumns);
        final String referencedPropertyName = this.collection.getReferencedPropertyName();
        final PersistentClass owner = this.collection.getOwner();
        final KeyValue keyValue = (KeyValue)((referencedPropertyName == null) ? owner.getIdentifier() : owner.getReferencedProperty(referencedPropertyName).getValue());
        final DependantValue key = new DependantValue(this.buildingContext, this.collection.getCollectionTable(), keyValue);
        key.setTypeName(null);
        joinColumns.checkPropertyConsistency();
        final List<AnnotatedColumn> columns = joinColumns.getColumns();
        key.setNullable(columns.isEmpty() || columns.get(0).isNullable());
        key.setUpdateable(columns.isEmpty() || columns.get(0).isUpdatable());
        key.setOnDeleteAction(onDeleteAction);
        this.collection.setKey(key);
        if (this.property != null) {
            final ForeignKey fk = this.property.getAnnotation(ForeignKey.class);
            if (fk != null && !fk.name().isEmpty()) {
                key.setForeignKeyName(fk.name());
            }
            else {
                final CollectionTable collectionTableAnn = this.property.getAnnotation(CollectionTable.class);
                if (collectionTableAnn != null) {
                    final ru.elementcraft.commons.__libraries__.jakarta.persistence.ForeignKey foreignKey = collectionTableAnn.foreignKey();
                    if (foreignKey.value() == ConstraintMode.NO_CONSTRAINT || (foreignKey.value() == ConstraintMode.PROVIDER_DEFAULT && noConstraintByDefault)) {
                        key.disableForeignKey();
                    }
                    else {
                        key.setForeignKeyName(StringHelper.nullIfEmpty(foreignKey.name()));
                        key.setForeignKeyDefinition(StringHelper.nullIfEmpty(foreignKey.foreignKeyDefinition()));
                        if (key.getForeignKeyName() == null && key.getForeignKeyDefinition() == null && collectionTableAnn.joinColumns().length == 1) {
                            final JoinColumn joinColumn = collectionTableAnn.joinColumns()[0];
                            key.setForeignKeyName(StringHelper.nullIfEmpty(joinColumn.foreignKey().name()));
                            key.setForeignKeyDefinition(StringHelper.nullIfEmpty(joinColumn.foreignKey().foreignKeyDefinition()));
                        }
                    }
                }
                else {
                    final JoinTable joinTableAnn = this.property.getAnnotation(JoinTable.class);
                    if (joinTableAnn != null) {
                        final ru.elementcraft.commons.__libraries__.jakarta.persistence.ForeignKey foreignKey2 = joinTableAnn.foreignKey();
                        String foreignKeyName = foreignKey2.name();
                        String foreignKeyDefinition = foreignKey2.foreignKeyDefinition();
                        ConstraintMode foreignKeyValue = foreignKey2.value();
                        if (joinTableAnn.joinColumns().length > 0) {
                            final JoinColumn joinColumnAnn = joinTableAnn.joinColumns()[0];
                            if (foreignKeyName.isEmpty()) {
                                foreignKeyName = joinColumnAnn.foreignKey().name();
                                foreignKeyDefinition = joinColumnAnn.foreignKey().foreignKeyDefinition();
                            }
                            if (foreignKeyValue != ConstraintMode.NO_CONSTRAINT) {
                                foreignKeyValue = joinColumnAnn.foreignKey().value();
                            }
                        }
                        if (foreignKeyValue == ConstraintMode.NO_CONSTRAINT || (foreignKeyValue == ConstraintMode.PROVIDER_DEFAULT && noConstraintByDefault)) {
                            key.disableForeignKey();
                        }
                        else {
                            key.setForeignKeyName(StringHelper.nullIfEmpty(foreignKeyName));
                            key.setForeignKeyDefinition(StringHelper.nullIfEmpty(foreignKeyDefinition));
                        }
                    }
                    else {
                        final String propertyPath = StringHelper.qualify(this.propertyHolder.getPath(), this.property.getName());
                        final ru.elementcraft.commons.__libraries__.jakarta.persistence.ForeignKey foreignKey3 = this.propertyHolder.getOverriddenForeignKey(propertyPath);
                        if (foreignKey3 != null) {
                            handleForeignKeyConstraint(noConstraintByDefault, key, foreignKey3);
                        }
                        else {
                            final OneToMany oneToManyAnn = this.property.getAnnotation(OneToMany.class);
                            final OnDelete onDeleteAnn = this.property.getAnnotation(OnDelete.class);
                            if (oneToManyAnn != null && !oneToManyAnn.mappedBy().isEmpty() && (onDeleteAnn == null || onDeleteAnn.action() != OnDeleteAction.CASCADE)) {
                                key.disableForeignKey();
                            }
                            else {
                                final JoinColumn joinColumnAnn = this.property.getAnnotation(JoinColumn.class);
                                if (joinColumnAnn != null) {
                                    handleForeignKeyConstraint(noConstraintByDefault, key, joinColumnAnn.foreignKey());
                                }
                            }
                        }
                    }
                }
            }
        }
        return key;
    }
    
    private static void handleForeignKeyConstraint(final boolean noConstraintByDefault, final DependantValue key, final ru.elementcraft.commons.__libraries__.jakarta.persistence.ForeignKey foreignKey) {
        final ConstraintMode constraintMode = foreignKey.value();
        if (constraintMode == ConstraintMode.NO_CONSTRAINT || (constraintMode == ConstraintMode.PROVIDER_DEFAULT && noConstraintByDefault)) {
            key.disableForeignKey();
        }
        else {
            key.setForeignKeyName(StringHelper.nullIfEmpty(foreignKey.name()));
            key.setForeignKeyDefinition(StringHelper.nullIfEmpty(foreignKey.foreignKeyDefinition()));
        }
    }
    
    private void overrideReferencedPropertyName(final Collection collection, final AnnotatedJoinColumns joinColumns) {
        if (this.isUnownedCollection() && !joinColumns.getColumns().isEmpty()) {
            final String entityName = (joinColumns.getManyToManyOwnerSideEntityName() != null) ? ("inverse__" + joinColumns.getManyToManyOwnerSideEntityName()) : joinColumns.getPropertyHolder().getEntityName();
            final InFlightMetadataCollector collector = this.buildingContext.getMetadataCollector();
            final String referencedProperty = collector.getPropertyReferencedAssociation(entityName, this.mappedBy);
            if (referencedProperty != null) {
                collection.setReferencedPropertyName(referencedProperty);
                collector.addPropertyReference(collection.getOwnerEntityName(), referencedProperty);
            }
        }
    }
    
    private void bindManyToManySecondPass(final Map<String, PersistentClass> persistentClasses) throws MappingException {
        if (this.property == null) {
            throw new AssertionFailure("null was passed for argument property");
        }
        final XClass elementType = this.getElementType();
        final PersistentClass targetEntity = persistentClasses.get(elementType.getName());
        final String hqlOrderBy = this.extractHqlOrderBy(this.jpaOrderBy);
        final boolean isCollectionOfEntities = targetEntity != null;
        final boolean isManyToAny = this.property.isAnnotationPresent(ManyToAny.class);
        this.logManyToManySecondPass(this.oneToMany, isCollectionOfEntities, isManyToAny);
        this.detectManyToManyProblems(elementType, isCollectionOfEntities, isManyToAny);
        if (this.isUnownedCollection()) {
            this.handleUnownedManyToMany(elementType, targetEntity, isCollectionOfEntities);
        }
        else {
            this.handleOwnedManyToMany(targetEntity, isCollectionOfEntities);
        }
        this.bindSynchronize();
        this.bindFilters(isCollectionOfEntities);
        this.handleWhere(isCollectionOfEntities);
        this.bindCollectionSecondPass(targetEntity, this.joinColumns);
        if (isCollectionOfEntities) {
            final ManyToOne element = this.handleCollectionOfEntities(elementType, targetEntity, hqlOrderBy);
            this.bindManyToManyInverseForeignKey(targetEntity, this.inverseJoinColumns, element, this.oneToMany);
        }
        else if (isManyToAny) {
            this.handleManyToAny();
        }
        else {
            this.handleElementCollection(elementType, hqlOrderBy);
        }
        checkFilterConditions(this.collection);
        checkConsistentColumnMutability(this.collection);
    }
    
    private void handleElementCollection(final XClass elementType, final String hqlOrderBy) {
        final XClass elementClass = BinderHelper.isPrimitive(elementType.getName()) ? null : elementType;
        final AnnotatedClassType classType = this.annotatedElementType(this.isEmbedded, this.property, elementType);
        final boolean primitive = classType == AnnotatedClassType.NONE;
        if (!primitive) {
            this.propertyHolder.startingProperty(this.property);
        }
        final CollectionPropertyHolder holder = PropertyHolderBuilder.buildPropertyHolder(this.collection, this.collection.getRole(), elementClass, this.property, this.propertyHolder, this.buildingContext);
        final Class<? extends CompositeUserType<?>> compositeUserType = resolveCompositeUserType(this.property, elementClass, this.buildingContext);
        final boolean isComposite = classType == AnnotatedClassType.EMBEDDABLE || compositeUserType != null;
        holder.prepare(this.property, isComposite);
        if (isComposite) {
            this.handleCompositeCollectionElement(hqlOrderBy, elementClass, holder, compositeUserType);
        }
        else {
            this.handleCollectionElement(elementType, hqlOrderBy, elementClass, holder);
        }
    }
    
    private void handleCollectionElement(final XClass elementType, final String hqlOrderBy, final XClass elementClass, final CollectionPropertyHolder holder) {
        final BasicValueBinder elementBinder = new BasicValueBinder(BasicValueBinder.Kind.COLLECTION_ELEMENT, this.buildingContext);
        elementBinder.setReturnedClassName(elementType.getName());
        final AnnotatedColumns actualColumns = createElementColumnsIfNecessary(this.collection, this.elementColumns, "elt", null, this.buildingContext);
        elementBinder.setColumns(actualColumns);
        elementBinder.setType(this.property, elementClass, this.collection.getOwnerEntityName(), holder.resolveElementAttributeConverterDescriptor(this.property, elementClass));
        elementBinder.setPersistentClassName(this.propertyHolder.getEntityName());
        elementBinder.setAccessType(this.accessType);
        this.collection.setElement(elementBinder.make());
        final String orderBy = adjustUserSuppliedValueCollectionOrderingFragment(hqlOrderBy);
        if (orderBy != null) {
            this.collection.setOrderBy(orderBy);
        }
    }
    
    private void handleCompositeCollectionElement(final String hqlOrderBy, final XClass elementClass, final CollectionPropertyHolder holder, final Class<? extends CompositeUserType<?>> compositeUserType) {
        final AccessType accessType = accessType(this.property, this.collection.getOwner());
        final EntityBinder entityBinder = new EntityBinder();
        entityBinder.setPropertyAccessType(accessType);
        final Component component = EmbeddableBinder.fillEmbeddable(holder, this.getSpecialMembers(elementClass), accessType, true, entityBinder, false, false, true, this.resolveCustomInstantiator(this.property, elementClass, this.buildingContext), compositeUserType, null, this.buildingContext, this.inheritanceStatePerClass);
        this.collection.setElement(component);
        if (StringHelper.isNotEmpty(hqlOrderBy)) {
            final String orderBy = adjustUserSuppliedValueCollectionOrderingFragment(hqlOrderBy);
            if (orderBy != null) {
                this.collection.setOrderBy(orderBy);
            }
        }
    }
    
    static AccessType accessType(final XProperty property, final PersistentClass owner) {
        final Access accessAnn = property.getAnnotation(Access.class);
        if (accessAnn != null) {
            return (accessAnn.value() == ru.elementcraft.commons.__libraries__.jakarta.persistence.AccessType.PROPERTY) ? AccessType.PROPERTY : AccessType.FIELD;
        }
        if (owner.getIdentifierProperty() != null) {
            return owner.getIdentifierProperty().getPropertyAccessorName().equals("property") ? AccessType.PROPERTY : AccessType.FIELD;
        }
        if (owner.getIdentifierMapper() != null && owner.getIdentifierMapper().getPropertySpan() > 0) {
            return owner.getIdentifierMapper().getProperties().get(0).getPropertyAccessorName().equals("property") ? AccessType.PROPERTY : AccessType.FIELD;
        }
        throw new AssertionFailure("Unable to guess collection property accessor name");
    }
    
    private AnnotatedClassType annotatedElementType(final boolean isEmbedded, final XProperty property, final XClass elementType) {
        if (BinderHelper.isPrimitive(elementType.getName())) {
            return AnnotatedClassType.NONE;
        }
        final boolean attributeOverride = this.mappingDefinedAttributeOverrideOnElement(property);
        return (isEmbedded || attributeOverride) ? AnnotatedClassType.EMBEDDABLE : this.buildingContext.getMetadataCollector().getClassType(elementType);
    }
    
    protected boolean mappingDefinedAttributeOverrideOnElement(final XProperty property) {
        return property.isAnnotationPresent(AttributeOverride.class) || property.isAnnotationPresent(AttributeOverrides.class);
    }
    
    static AnnotatedColumns createElementColumnsIfNecessary(final Collection collection, AnnotatedColumns elementColumns, final String defaultName, final Long defaultLength, final MetadataBuildingContext context) {
        if (elementColumns == null || elementColumns.getColumns().isEmpty()) {
            final AnnotatedColumns columns = new AnnotatedColumns();
            columns.setBuildingContext(context);
            final AnnotatedColumn column = new AnnotatedColumn();
            column.setLogicalColumnName(defaultName);
            if (defaultLength != null) {
                column.setLength(defaultLength);
            }
            column.setImplicit(false);
            column.setNullable(true);
            column.setParent(columns);
            column.bind();
            elementColumns = columns;
        }
        elementColumns.setTable(collection.getCollectionTable());
        return elementColumns;
    }
    
    private ManyToOne handleCollectionOfEntities(final XClass elementType, final PersistentClass collectionEntity, final String hqlOrderBy) {
        final ManyToOne element = new ManyToOne(this.buildingContext, this.collection.getCollectionTable());
        this.collection.setElement(element);
        element.setReferencedEntityName(elementType.getName());
        element.setFetchMode(ru.elementcraft.commons.__libraries__.org.hibernate.FetchMode.JOIN);
        element.setLazy(false);
        element.setNotFoundAction(this.notFoundAction);
        if (hqlOrderBy != null) {
            this.collection.setManyToManyOrdering(buildOrderByClauseFromHql(hqlOrderBy, collectionEntity));
        }
        final ForeignKey fk = this.property.getAnnotation(ForeignKey.class);
        if (fk != null && !fk.name().isEmpty()) {
            element.setForeignKeyName(fk.name());
        }
        else {
            final JoinTable joinTableAnn = this.property.getAnnotation(JoinTable.class);
            if (joinTableAnn != null) {
                String foreignKeyName = joinTableAnn.inverseForeignKey().name();
                String foreignKeyDefinition = joinTableAnn.inverseForeignKey().foreignKeyDefinition();
                if (joinTableAnn.inverseJoinColumns().length != 0) {
                    final JoinColumn joinColumnAnn = joinTableAnn.inverseJoinColumns()[0];
                    if (foreignKeyName.isEmpty()) {
                        foreignKeyName = joinColumnAnn.foreignKey().name();
                        foreignKeyDefinition = joinColumnAnn.foreignKey().foreignKeyDefinition();
                    }
                }
                final ConstraintMode constraintMode = joinTableAnn.inverseForeignKey().value();
                if (constraintMode == ConstraintMode.NO_CONSTRAINT || (constraintMode == ConstraintMode.PROVIDER_DEFAULT && this.buildingContext.getBuildingOptions().isNoConstraintByDefault())) {
                    element.disableForeignKey();
                }
                else {
                    element.setForeignKeyName(StringHelper.nullIfEmpty(foreignKeyName));
                    element.setForeignKeyDefinition(StringHelper.nullIfEmpty(foreignKeyDefinition));
                }
            }
        }
        return element;
    }
    
    private void handleManyToAny() {
        final PropertyData inferredData = new PropertyInferredData(null, this.property, "unsupported", this.buildingContext.getBootstrapContext().getReflectionManager());
        final XProperty prop = inferredData.getProperty();
        final Column discriminatorColumnAnn = prop.getAnnotation(Column.class);
        final Formula discriminatorFormulaAnn = BinderHelper.getOverridableAnnotation(prop, Formula.class, this.buildingContext);
        this.inverseJoinColumns.setTable(this.collection.getCollectionTable());
        final ManyToAny anyAnn = this.property.getAnnotation(ManyToAny.class);
        final Any any = BinderHelper.buildAnyValue(discriminatorColumnAnn, discriminatorFormulaAnn, this.inverseJoinColumns, inferredData, this.onDeleteAction, anyAnn.fetch() == FetchType.LAZY, Nullability.NO_CONSTRAINT, this.propertyHolder, new EntityBinder(), true, this.buildingContext);
        this.collection.setElement(any);
    }
    
    private PropertyData getSpecialMembers(final XClass elementClass) {
        if (this.isMap()) {
            if (this.isHibernateExtensionMapping()) {
                return new PropertyPreloadedData(AccessType.PROPERTY, "element", elementClass);
            }
            return new PropertyPreloadedData(AccessType.PROPERTY, "value", elementClass);
        }
        else {
            if (this.isHibernateExtensionMapping()) {
                return new PropertyPreloadedData(AccessType.PROPERTY, "element", elementClass);
            }
            return new PropertyPreloadedData(AccessType.PROPERTY, "collection&&element", elementClass);
        }
    }
    
    private void handleOwnedManyToMany(final PersistentClass collectionEntity, final boolean isCollectionOfEntities) {
        final InFlightMetadataCollector collector = this.buildingContext.getMetadataCollector();
        final PersistentClass owner = this.collection.getOwner();
        this.joinColumns.setMappedBy(owner.getEntityName(), collector.getLogicalTableName(owner.getTable()), collector.getFromMappedBy(owner.getEntityName(), this.joinColumns.getPropertyName()));
        if (StringHelper.isEmpty(this.tableBinder.getName())) {
            this.tableBinder.setDefaultName(owner.getClassName(), owner.getEntityName(), owner.getJpaEntityName(), collector.getLogicalTableName(owner.getTable()), (collectionEntity != null) ? collectionEntity.getClassName() : null, (collectionEntity != null) ? collectionEntity.getEntityName() : null, (collectionEntity != null) ? collectionEntity.getJpaEntityName() : null, (collectionEntity != null) ? collector.getLogicalTableName(collectionEntity.getTable()) : null, this.joinColumns.getPropertyName());
        }
        this.tableBinder.setJPA2ElementCollection(!isCollectionOfEntities && this.property.isAnnotationPresent(ElementCollection.class));
        final Table collectionTable = this.tableBinder.bind();
        this.collection.setCollectionTable(collectionTable);
        this.handleCheckConstraints(collectionTable);
        this.processSoftDeletes();
    }
    
    private void handleCheckConstraints(final Table collectionTable) {
        if (this.property.isAnnotationPresent(Checks.class)) {
            for (final Check check : this.property.getAnnotation(Checks.class).value()) {
                addCheckToCollection(collectionTable, check);
            }
        }
        else {
            final Check check2 = BinderHelper.getOverridableAnnotation(this.property, Check.class, this.buildingContext);
            if (check2 != null) {
                addCheckToCollection(collectionTable, check2);
            }
        }
    }
    
    private static void addCheckToCollection(final Table collectionTable, final Check check) {
        final String name = check.name();
        final String constraint = check.constraints();
        collectionTable.addCheck(name.isEmpty() ? new CheckConstraint(constraint) : new CheckConstraint(name, constraint));
    }
    
    private void processSoftDeletes() {
        assert this.collection.getCollectionTable() != null;
        final SoftDelete softDelete = extractSoftDelete(this.property, this.propertyHolder, this.buildingContext);
        if (softDelete == null) {
            return;
        }
        SoftDeleteHelper.bindSoftDeleteIndicator(softDelete, this.collection, this.collection.getCollectionTable(), this.buildingContext);
    }
    
    private static SoftDelete extractSoftDelete(final XProperty property, final PropertyHolder propertyHolder, final MetadataBuildingContext context) {
        final SoftDelete fromProperty = property.getAnnotation(SoftDelete.class);
        if (fromProperty != null) {
            return fromProperty;
        }
        return BinderHelper.extractFromPackage(SoftDelete.class, property.getDeclaringClass(), context);
    }
    
    private void handleUnownedManyToMany(final XClass elementType, final PersistentClass collectionEntity, final boolean isCollectionOfEntities) {
        if (!isCollectionOfEntities) {
            throw new AnnotationException("Association '" + this.safeCollectionRole() + "'" + targetEntityMessage(elementType));
        }
        this.joinColumns.setManyToManyOwnerSideEntityName(collectionEntity.getEntityName());
        Property otherSideProperty;
        try {
            otherSideProperty = collectionEntity.getRecursiveProperty(this.mappedBy);
        }
        catch (final MappingException e) {
            throw new AnnotationException("Association '" + this.safeCollectionRole() + "is 'mappedBy' a property named '" + this.mappedBy + "' which does not exist in the target entity '" + elementType.getName());
        }
        final Value otherSidePropertyValue = otherSideProperty.getValue();
        final Table table = (otherSidePropertyValue instanceof Collection) ? ((Collection)otherSidePropertyValue).getCollectionTable() : otherSidePropertyValue.getTable();
        this.collection.setCollectionTable(table);
        this.processSoftDeletes();
        if (this.property.isAnnotationPresent(Checks.class) || this.property.isAnnotationPresent(Check.class)) {
            throw new AnnotationException("Association '" + this.safeCollectionRole() + " is an unowned collection and may not be annotated '@Check'");
        }
    }
    
    private void detectManyToManyProblems(final XClass elementType, final boolean isCollectionOfEntities, final boolean isManyToAny) {
        if (!isCollectionOfEntities) {
            if (this.property.isAnnotationPresent(ManyToMany.class) || this.property.isAnnotationPresent(OneToMany.class)) {
                throw new AnnotationException("Association '" + this.safeCollectionRole() + "'" + targetEntityMessage(elementType));
            }
            if (isManyToAny) {
                if (this.propertyHolder.getJoinTable(this.property) == null) {
                    throw new AnnotationException("Association '" + this.safeCollectionRole() + "' is a '@ManyToAny' and must specify a '@JoinTable'");
                }
            }
            else {
                final JoinTable joinTableAnn = this.propertyHolder.getJoinTable(this.property);
                if (joinTableAnn != null && joinTableAnn.inverseJoinColumns().length > 0) {
                    throw new AnnotationException("Association '" + this.safeCollectionRole() + " has a '@JoinTable' with 'inverseJoinColumns' and" + targetEntityMessage(elementType));
                }
            }
        }
    }
    
    static String targetEntityMessage(final XClass elementType) {
        final String problem = elementType.isAnnotationPresent(Entity.class) ? " which does not belong to the same persistence unit" : " which is not an '@Entity' type";
        return " targets the type '" + elementType.getName() + "'" + problem;
    }
    
    private Class<? extends EmbeddableInstantiator> resolveCustomInstantiator(final XProperty property, final XClass propertyClass, final MetadataBuildingContext context) {
        final ru.elementcraft.commons.__libraries__.org.hibernate.annotations.EmbeddableInstantiator propertyAnnotation = property.getAnnotation(ru.elementcraft.commons.__libraries__.org.hibernate.annotations.EmbeddableInstantiator.class);
        if (propertyAnnotation != null) {
            return propertyAnnotation.value();
        }
        final ru.elementcraft.commons.__libraries__.org.hibernate.annotations.EmbeddableInstantiator classAnnotation = propertyClass.getAnnotation(ru.elementcraft.commons.__libraries__.org.hibernate.annotations.EmbeddableInstantiator.class);
        if (classAnnotation != null) {
            return classAnnotation.value();
        }
        final Class<?> embeddableClass = context.getBootstrapContext().getReflectionManager().toClass(propertyClass);
        if (embeddableClass != null) {
            return context.getMetadataCollector().findRegisteredEmbeddableInstantiator(embeddableClass);
        }
        return null;
    }
    
    private static Class<? extends CompositeUserType<?>> resolveCompositeUserType(final XProperty property, final XClass returnedClass, final MetadataBuildingContext context) {
        final CompositeType compositeType = property.getAnnotation(CompositeType.class);
        if (compositeType != null) {
            return compositeType.value();
        }
        if (returnedClass != null) {
            final Class<?> embeddableClass = context.getBootstrapContext().getReflectionManager().toClass(returnedClass);
            return (embeddableClass == null) ? null : context.getMetadataCollector().findRegisteredCompositeUserType(embeddableClass);
        }
        return null;
    }
    
    private String extractHqlOrderBy(final OrderBy jpaOrderBy) {
        if (jpaOrderBy != null) {
            return jpaOrderBy.value();
        }
        return null;
    }
    
    private static void checkFilterConditions(final Collection collection) {
        if ((!collection.getFilters().isEmpty() || StringHelper.isNotEmpty(collection.getWhere())) && collection.getFetchMode() == ru.elementcraft.commons.__libraries__.org.hibernate.FetchMode.JOIN && !(collection.getElement() instanceof SimpleValue) && collection.getElement().getFetchMode() != ru.elementcraft.commons.__libraries__.org.hibernate.FetchMode.JOIN) {
            throw new MappingException("@ManyToMany or @ElementCollection defining filter or where without join fetching not valid within collection using join fetching[" + collection.getRole());
        }
    }
    
    private static void checkConsistentColumnMutability(final Collection collection) {
        checkConsistentColumnMutability(collection.getRole(), collection.getKey());
        checkConsistentColumnMutability(collection.getRole(), collection.getElement());
    }
    
    private static void checkConsistentColumnMutability(final String collectionRole, final Value value) {
        Boolean readOnly = null;
        for (int i = 0; i < value.getColumnSpan(); ++i) {
            final boolean insertable = value.isColumnInsertable(i);
            if (insertable != value.isColumnUpdateable(i)) {
                throw new AnnotationException("Join column '" + value.getColumns().get(i).getName() + "' on collection property '" + collectionRole + "' must be defined with the same insertable and updatable attributes");
            }
            if (readOnly == null) {
                readOnly = insertable;
            }
            else if (readOnly != insertable && !value.getColumns().get(i).isFormula()) {
                throw new AnnotationException("All join columns on collection '" + collectionRole + "' should have the same insertable and updatable setting");
            }
        }
    }
    
    private void bindCollectionSecondPass(final PersistentClass targetEntity, final AnnotatedJoinColumns joinColumns) {
        if (!this.isUnownedCollection()) {
            BinderHelper.createSyntheticPropertyReference(joinColumns, this.collection.getOwner(), this.collection.getOwner(), this.collection, this.propertyName, false, this.buildingContext);
        }
        if (this.property.isAnnotationPresent(ElementCollection.class)) {
            joinColumns.setElementCollection(true);
        }
        final DependantValue key = this.buildCollectionKey(joinColumns, this.onDeleteAction);
        TableBinder.bindForeignKey(this.collection.getOwner(), targetEntity, joinColumns, key, false, this.buildingContext);
        key.sortProperties();
    }
    
    public void setOnDeleteActionAction(final OnDeleteAction onDeleteAction) {
        this.onDeleteAction = onDeleteAction;
    }
    
    String safeCollectionRole() {
        return (this.propertyHolder != null) ? (this.propertyHolder.getEntityName() + "." + this.propertyName) : "";
    }
    
    public void bindManyToManyInverseForeignKey(final PersistentClass targetEntity, final AnnotatedJoinColumns joinColumns, final SimpleValue value, final boolean unique) {
        if (joinColumns.hasMappedBy()) {
            this.bindUnownedManyToManyInverseForeignKey(targetEntity, joinColumns, value);
        }
        else {
            this.bindOwnedManyToManyForeignKeyMappedBy(targetEntity, joinColumns, value, unique);
        }
    }
    
    private void bindOwnedManyToManyForeignKeyMappedBy(final PersistentClass targetEntity, final AnnotatedJoinColumns joinColumns, final SimpleValue value, final boolean unique) {
        BinderHelper.createSyntheticPropertyReference(joinColumns, targetEntity, this.collection.getOwner(), value, this.propertyName, true, this.buildingContext);
        if (this.notFoundAction == NotFoundAction.IGNORE) {
            value.disableForeignKey();
        }
        TableBinder.bindForeignKey(targetEntity, this.collection.getOwner(), joinColumns, value, unique, this.buildingContext);
    }
    
    private void bindUnownedManyToManyInverseForeignKey(final PersistentClass targetEntity, final AnnotatedJoinColumns joinColumns, final SimpleValue value) {
        final Property property = targetEntity.getRecursiveProperty(this.mappedBy);
        final List<Selectable> mappedByColumns = mappedByColumns(targetEntity, property);
        final AnnotatedJoinColumn firstColumn = joinColumns.getJoinColumns().get(0);
        for (final Selectable selectable : mappedByColumns) {
            firstColumn.linkValueUsingAColumnCopy((ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Column)selectable, value);
        }
        final String referencedPropertyName = this.buildingContext.getMetadataCollector().getPropertyReferencedAssociation(targetEntity.getEntityName(), this.mappedBy);
        if (referencedPropertyName != null) {
            ((ManyToOne)value).setReferencedPropertyName(referencedPropertyName);
            this.buildingContext.getMetadataCollector().addUniquePropertyReference(targetEntity.getEntityName(), referencedPropertyName);
        }
        ((ManyToOne)value).setReferenceToPrimaryKey(referencedPropertyName == null);
        value.createForeignKey();
    }
    
    private static List<Selectable> mappedByColumns(final PersistentClass referencedEntity, final Property property) {
        if (property.getValue() instanceof Collection) {
            return ((Collection)property.getValue()).getKey().getSelectables();
        }
        KeyValue key = null;
        for (final Join join : referencedEntity.getJoins()) {
            if (join.containsProperty(property)) {
                key = join.getKey();
                break;
            }
        }
        if (key == null) {
            key = property.getPersistentClass().getIdentifier();
        }
        return key.getSelectables();
    }
    
    public void setFkJoinColumns(final AnnotatedJoinColumns annotatedJoinColumns) {
        this.foreignJoinColumns = annotatedJoinColumns;
    }
    
    public void setExplicitAssociationTable(final boolean isExplicitAssociationTable) {
        this.isExplicitAssociationTable = isExplicitAssociationTable;
    }
    
    public void setElementColumns(final AnnotatedColumns elementColumns) {
        this.elementColumns = elementColumns;
    }
    
    public void setEmbedded(final boolean annotationPresent) {
        this.isEmbedded = annotationPresent;
    }
    
    public void setProperty(final XProperty property) {
        this.property = property;
    }
    
    public NotFoundAction getNotFoundAction() {
        return this.notFoundAction;
    }
    
    public void setNotFoundAction(final NotFoundAction notFoundAction) {
        this.notFoundAction = notFoundAction;
    }
    
    public void setMapKeyColumns(final AnnotatedColumns mapKeyColumns) {
        this.mapKeyColumns = mapKeyColumns;
    }
    
    public void setMapKeyManyToManyColumns(final AnnotatedJoinColumns mapJoinColumns) {
        this.mapKeyManyToManyColumns = mapJoinColumns;
    }
    
    public void setLocalGenerators(final Map<String, IdentifierGeneratorDefinition> localGenerators) {
        this.localGenerators = localGenerators;
    }
    
    private void logOneToManySecondPass() {
        if (CollectionBinder.LOG.isDebugEnabled()) {
            CollectionBinder.LOG.debugf("Binding a OneToMany: %s through a foreign key", this.safeCollectionRole());
        }
    }
    
    private void logManyToManySecondPass(final boolean isOneToMany, final boolean isCollectionOfEntities, final boolean isManyToAny) {
        if (CollectionBinder.LOG.isDebugEnabled()) {
            if (isCollectionOfEntities && isOneToMany) {
                CollectionBinder.LOG.debugf("Binding a OneToMany: %s through an association table", this.safeCollectionRole());
            }
            else if (isCollectionOfEntities) {
                CollectionBinder.LOG.debugf("Binding a ManyToMany: %s", this.safeCollectionRole());
            }
            else if (isManyToAny) {
                CollectionBinder.LOG.debugf("Binding a ManyToAny: %s", this.safeCollectionRole());
            }
            else {
                CollectionBinder.LOG.debugf("Binding a collection of element: %s", this.safeCollectionRole());
            }
        }
    }
    
    static {
        LOG = Logger.getMessageLogger(CoreMessageLogger.class, CollectionBinder.class.getName());
        INFERRED_CLASS_PRIORITY = List.of((Class<List<Object>>)List.class, (Class<List<Object>>)SortedSet.class, (Class<List<Object>>)Set.class, (Class<List<Object>>)SortedMap.class, (Class<List<Object>>)Map.class, (Class<List<Object>>)java.util.Collection.class);
    }
}
