// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreLogging;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.ForeignKey;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.KeyValue;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.PrimaryKeyJoinColumns;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.PrimaryKeyJoinColumn;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.OneToOne;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.LazyToOneOption;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.FetchType;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.LazyToOne;
import ru.elementcraft.commons.__libraries__.org.hibernate.AssertionFailure;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.FetchMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.Fetch;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.InFlightMetadataCollector;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.FetchProfileOverrides;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.FetchProfileOverride;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.JoinColumns;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Value;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.AccessType;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.JoinColumn;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Entity;
import java.util.List;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Join;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.SimpleValue;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.ToOne;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.SecondPass;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.StringHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.common.reflection.XClass;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.OnDeleteAction;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.MapsId;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Id;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.JoinTable;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.NotFoundAction;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.OnDelete;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.NotFound;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.Cascade;
import ru.elementcraft.commons.__libraries__.org.hibernate.AnnotationException;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.Columns;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Column;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.ManyToOne;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.common.reflection.XProperty;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.MetadataBuildingContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.PropertyData;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreMessageLogger;

public class ToOneBinder
{
    private static final CoreMessageLogger LOG;
    
    static void bindManyToOne(final PropertyHolder propertyHolder, final PropertyData inferredData, final boolean isIdentifierMapper, final boolean inSecondPass, final MetadataBuildingContext context, final XProperty property, final AnnotatedJoinColumns joinColumns, final PropertyBinder propertyBinder, final boolean forcePersist) {
        final ManyToOne manyToOne = property.getAnnotation(ManyToOne.class);
        if (property.isAnnotationPresent(Column.class) || property.isAnnotationPresent(Columns.class)) {
            throw new AnnotationException("Property '" + BinderHelper.getPath(propertyHolder, inferredData) + "' is a '@ManyToOne' association and may not use '@Column' to specify column mappings (use '@JoinColumn' instead)");
        }
        if (joinColumns.hasMappedBy() && isIdentifier(propertyHolder, propertyBinder, isIdentifierMapper)) {
            throw new AnnotationException("Property '" + BinderHelper.getPath(propertyHolder, inferredData) + "' is the inverse side of a '@ManyToOne' association and cannot be used as identifier");
        }
        final Cascade hibernateCascade = property.getAnnotation(Cascade.class);
        final NotFound notFound = property.getAnnotation(NotFound.class);
        final NotFoundAction notFoundAction = (notFound == null) ? null : notFound.action();
        matchIgnoreNotFoundWithFetchType(propertyHolder.getEntityName(), property.getName(), notFoundAction, manyToOne.fetch());
        final OnDelete onDelete = property.getAnnotation(OnDelete.class);
        final JoinTable joinTable = propertyHolder.getJoinTable(property);
        bindManyToOne(BinderHelper.getCascadeStrategy(manyToOne.cascade(), hibernateCascade, false, forcePersist), joinColumns, joinTable, !isMandatory(manyToOne.optional(), property, notFoundAction), notFoundAction, (onDelete == null) ? null : onDelete.action(), getTargetEntity(inferredData, context), propertyHolder, inferredData, false, isIdentifierMapper, inSecondPass, propertyBinder, context);
    }
    
    private static boolean isIdentifier(final PropertyHolder propertyHolder, final PropertyBinder propertyBinder, final boolean isIdentifierMapper) {
        return propertyBinder.isId() || propertyHolder.isOrWithinEmbeddedId() || propertyHolder.isInIdClass() || isIdentifierMapper;
    }
    
    private static boolean isMandatory(final boolean optional, final XProperty property, final NotFoundAction notFoundAction) {
        return !optional || property.isAnnotationPresent(Id.class) || (property.isAnnotationPresent(MapsId.class) && notFoundAction != NotFoundAction.IGNORE);
    }
    
    private static void bindManyToOne(final String cascadeStrategy, final AnnotatedJoinColumns joinColumns, final JoinTable joinTable, final boolean optional, final NotFoundAction notFoundAction, final OnDeleteAction onDeleteAction, final XClass targetEntity, final PropertyHolder propertyHolder, final PropertyData inferredData, final boolean unique, final boolean isIdentifierMapper, final boolean inSecondPass, final PropertyBinder propertyBinder, final MetadataBuildingContext context) {
        if (joinTable != null && !StringHelper.isEmpty(joinTable.name())) {
            final Join join = propertyHolder.addJoin(joinTable, false);
            for (final AnnotatedJoinColumn joinColumn : joinColumns.getJoinColumns()) {
                joinColumn.setExplicitTableName(join.getTable().getName());
            }
            if (notFoundAction != null) {
                join.disableForeignKeyCreation();
            }
        }
        final ru.elementcraft.commons.__libraries__.org.hibernate.mapping.ManyToOne value = new ru.elementcraft.commons.__libraries__.org.hibernate.mapping.ManyToOne(context, joinColumns.getTable());
        if (joinTable != null && StringHelper.isEmpty(joinTable.name())) {
            context.getMetadataCollector().addSecondPass(new ImplicitToOneJoinTableSecondPass(propertyHolder, inferredData, context, joinColumns, joinTable, notFoundAction, value));
        }
        if (unique) {
            value.markAsLogicalOneToOne();
        }
        value.setReferencedEntityName(getReferenceEntityName(inferredData, targetEntity, context));
        final XProperty property = inferredData.getProperty();
        defineFetchingStrategy(value, property, inferredData, propertyHolder);
        value.setNotFoundAction(notFoundAction);
        value.setOnDeleteAction(onDeleteAction);
        if (!optional) {
            for (final AnnotatedJoinColumn column : joinColumns.getJoinColumns()) {
                column.setNullable(false);
            }
        }
        if (property.isAnnotationPresent(MapsId.class)) {
            final MapsId mapsId = property.getAnnotation(MapsId.class);
            final List<AnnotatedJoinColumn> joinColumnList = joinColumns.getJoinColumns();
            for (final AnnotatedJoinColumn column2 : joinColumnList) {
                column2.setInsertable(false);
                column2.setUpdatable(false);
            }
            joinColumns.setMapsId(mapsId.value());
        }
        final boolean hasSpecjManyToOne = handleSpecjSyntax(joinColumns, inferredData, context, property);
        value.setTypeName(inferredData.getClassOrElementName());
        final String propertyName = inferredData.getPropertyName();
        value.setTypeUsingReflection(propertyHolder.getClassName(), propertyName);
        final String fullPath = StringHelper.qualify(propertyHolder.getPath(), propertyName);
        bindForeignKeyNameAndDefinition(value, property, propertyHolder.getOverriddenForeignKey(fullPath), context);
        final FkSecondPass secondPass = new ToOneFkSecondPass(value, joinColumns, unique, isTargetAnnotatedEntity(targetEntity, property, context), propertyHolder.getPersistentClass(), fullPath, context);
        if (inSecondPass) {
            secondPass.doSecondPass(context.getMetadataCollector().getEntityBindingMap());
        }
        else {
            context.getMetadataCollector().addSecondPass(secondPass);
        }
        processManyToOneProperty(cascadeStrategy, joinColumns, optional, inferredData, isIdentifierMapper, propertyBinder, value, property, hasSpecjManyToOne, propertyName);
    }
    
    static boolean isTargetAnnotatedEntity(final XClass targetEntity, final XProperty property, final MetadataBuildingContext context) {
        final XClass target = BinderHelper.isDefault(targetEntity, context) ? property.getType() : targetEntity;
        return target.isAnnotationPresent(Entity.class);
    }
    
    private static boolean handleSpecjSyntax(final AnnotatedJoinColumns columns, final PropertyData inferredData, final MetadataBuildingContext context, final XProperty property) {
        boolean hasSpecjManyToOne = false;
        if (context.getBuildingOptions().isSpecjProprietarySyntaxEnabled()) {
            final JoinColumn joinColumn = property.getAnnotation(JoinColumn.class);
            String columnName = "";
            for (final XProperty prop : inferredData.getDeclaringClass().getDeclaredProperties(AccessType.FIELD.getType())) {
                if (prop.isAnnotationPresent(Id.class) && prop.isAnnotationPresent(Column.class)) {
                    columnName = prop.getAnnotation(Column.class).name();
                }
                if (property.isAnnotationPresent(ManyToOne.class) && joinColumn != null && !joinColumn.name().isEmpty() && joinColumn.name().equals(columnName) && !property.isAnnotationPresent(MapsId.class)) {
                    hasSpecjManyToOne = true;
                    for (final AnnotatedJoinColumn column : columns.getJoinColumns()) {
                        column.setInsertable(false);
                        column.setUpdatable(false);
                    }
                }
            }
        }
        return hasSpecjManyToOne;
    }
    
    private static void processManyToOneProperty(final String cascadeStrategy, final AnnotatedJoinColumns columns, final boolean optional, final PropertyData inferredData, final boolean isIdentifierMapper, final PropertyBinder propertyBinder, final ru.elementcraft.commons.__libraries__.org.hibernate.mapping.ManyToOne value, final XProperty property, final boolean hasSpecjManyToOne, final String propertyName) {
        columns.checkPropertyConsistency();
        propertyBinder.setName(propertyName);
        propertyBinder.setValue(value);
        if (isIdentifierMapper) {
            propertyBinder.setInsertable(false);
            propertyBinder.setUpdatable(false);
        }
        else if (hasSpecjManyToOne) {
            propertyBinder.setInsertable(false);
            propertyBinder.setUpdatable(false);
        }
        propertyBinder.setColumns(columns);
        propertyBinder.setAccessType(inferredData.getDefaultAccess());
        propertyBinder.setCascade(cascadeStrategy);
        propertyBinder.setProperty(property);
        propertyBinder.setToMany(true);
        final JoinColumn joinColumn = property.getAnnotation(JoinColumn.class);
        final JoinColumns joinColumns = property.getAnnotation(JoinColumns.class);
        propertyBinder.makePropertyAndBind().setOptional(optional && isNullable(joinColumns, joinColumn));
    }
    
    private static boolean isNullable(final JoinColumns joinColumns, final JoinColumn joinColumn) {
        if (joinColumn != null) {
            return joinColumn.nullable();
        }
        if (joinColumns != null) {
            for (final JoinColumn column : joinColumns.value()) {
                if (column.nullable()) {
                    return true;
                }
            }
            return false;
        }
        return true;
    }
    
    static void defineFetchingStrategy(final ToOne toOne, final XProperty property, final PropertyData inferredData, final PropertyHolder propertyHolder) {
        handleLazy(toOne, property, inferredData, propertyHolder);
        handleFetch(toOne, property);
        handleFetchProfileOverrides(toOne, property, propertyHolder, inferredData);
    }
    
    private static void handleLazy(final ToOne toOne, final XProperty property, final PropertyData inferredData, final PropertyHolder propertyHolder) {
        if (property.isAnnotationPresent(NotFound.class)) {
            toOne.setLazy(false);
            toOne.setUnwrapProxy(true);
        }
        else {
            final boolean eager = isEager(property, inferredData, propertyHolder);
            toOne.setLazy(!eager);
            toOne.setUnwrapProxy(eager);
            toOne.setUnwrapProxyImplicit(true);
        }
    }
    
    private static void handleFetchProfileOverrides(final ToOne toOne, final XProperty property, final PropertyHolder propertyHolder, final PropertyData inferredData) {
        final MetadataBuildingContext context = toOne.getBuildingContext();
        final InFlightMetadataCollector collector = context.getMetadataCollector();
        if (property.isAnnotationPresent(FetchProfileOverride.class)) {
            final FetchProfileOverride fetch = property.getAnnotation(FetchProfileOverride.class);
            collector.addSecondPass(new FetchSecondPass(fetch, propertyHolder, inferredData.getPropertyName(), context));
        }
        else if (property.isAnnotationPresent(FetchProfileOverrides.class)) {
            for (final FetchProfileOverride fetch2 : property.getAnnotation(FetchProfileOverrides.class).value()) {
                collector.addSecondPass(new FetchSecondPass(fetch2, propertyHolder, inferredData.getPropertyName(), context));
            }
        }
    }
    
    private static void handleFetch(final ToOne toOne, final XProperty property) {
        if (property.isAnnotationPresent(Fetch.class)) {
            setHibernateFetchMode(toOne, property, property.getAnnotation(Fetch.class).value());
        }
        else {
            toOne.setFetchMode(BinderHelper.getFetchMode(getJpaFetchType(property)));
        }
    }
    
    private static void setHibernateFetchMode(final ToOne toOne, final XProperty property, final FetchMode fetchMode) {
        switch (fetchMode) {
            case JOIN: {
                toOne.setFetchMode(ru.elementcraft.commons.__libraries__.org.hibernate.FetchMode.JOIN);
                toOne.setLazy(false);
                toOne.setUnwrapProxy(false);
                break;
            }
            case SELECT: {
                toOne.setFetchMode(ru.elementcraft.commons.__libraries__.org.hibernate.FetchMode.SELECT);
                break;
            }
            case SUBSELECT: {
                throw new AnnotationException("Association '" + property.getName() + "' is annotated '@Fetch(SUBSELECT)' but is not many-valued");
            }
            default: {
                throw new AssertionFailure("unknown fetch type");
            }
        }
    }
    
    private static boolean isEager(final XProperty property, final PropertyData inferredData, final PropertyHolder propertyHolder) {
        final FetchType fetchType = getJpaFetchType(property);
        if (!property.isAnnotationPresent(LazyToOne.class)) {
            return fetchType == FetchType.EAGER;
        }
        final LazyToOne lazy = property.getAnnotation(LazyToOne.class);
        final boolean eager = lazy.value() == LazyToOneOption.FALSE;
        if (eager && fetchType == FetchType.LAZY) {
            throw new AnnotationException("Association '" + BinderHelper.getPath(propertyHolder, inferredData) + "' is marked 'fetch=LAZY' and '@LazyToOne(FALSE)'");
        }
        return eager;
    }
    
    private static FetchType getJpaFetchType(final XProperty property) {
        final ManyToOne manyToOne = property.getAnnotation(ManyToOne.class);
        final OneToOne oneToOne = property.getAnnotation(OneToOne.class);
        if (manyToOne != null) {
            return manyToOne.fetch();
        }
        if (oneToOne != null) {
            return oneToOne.fetch();
        }
        throw new AssertionFailure("Define fetch strategy on a property not annotated with @OneToMany nor @OneToOne");
    }
    
    static void bindOneToOne(final PropertyHolder propertyHolder, final PropertyData inferredData, final boolean isIdentifierMapper, final boolean inSecondPass, final MetadataBuildingContext context, final XProperty property, final AnnotatedJoinColumns joinColumns, final PropertyBinder propertyBinder, final boolean forcePersist) {
        final OneToOne oneToOne = property.getAnnotation(OneToOne.class);
        if (property.isAnnotationPresent(Column.class) || property.isAnnotationPresent(Columns.class)) {
            throw new AnnotationException("Property '" + BinderHelper.getPath(propertyHolder, inferredData) + "' is a '@OneToOne' association and may not use '@Column' to specify column mappings (use '@PrimaryKeyJoinColumn' instead)");
        }
        if (joinColumns.hasMappedBy() && isIdentifier(propertyHolder, propertyBinder, isIdentifierMapper)) {
            throw new AnnotationException("Property '" + BinderHelper.getPath(propertyHolder, inferredData) + "' is the inverse side of a '@OneToOne' association and cannot be used as identifier");
        }
        final boolean trueOneToOne = property.isAnnotationPresent(PrimaryKeyJoinColumn.class) || property.isAnnotationPresent(PrimaryKeyJoinColumns.class);
        final Cascade hibernateCascade = property.getAnnotation(Cascade.class);
        final NotFound notFound = property.getAnnotation(NotFound.class);
        final NotFoundAction notFoundAction = (notFound == null) ? null : notFound.action();
        matchIgnoreNotFoundWithFetchType(propertyHolder.getEntityName(), property.getName(), notFoundAction, oneToOne.fetch());
        final OnDelete onDelete = property.getAnnotation(OnDelete.class);
        final JoinTable joinTable = propertyHolder.getJoinTable(property);
        bindOneToOne(BinderHelper.getCascadeStrategy(oneToOne.cascade(), hibernateCascade, oneToOne.orphanRemoval(), forcePersist), joinColumns, joinTable, !isMandatory(oneToOne.optional(), property, notFoundAction), BinderHelper.getFetchMode(oneToOne.fetch()), notFoundAction, (onDelete == null) ? null : onDelete.action(), getTargetEntity(inferredData, context), property, propertyHolder, inferredData, StringHelper.nullIfEmpty(oneToOne.mappedBy()), trueOneToOne, isIdentifierMapper, inSecondPass, propertyBinder, context);
    }
    
    private static void bindOneToOne(final String cascadeStrategy, final AnnotatedJoinColumns joinColumns, final JoinTable joinTable, final boolean optional, final ru.elementcraft.commons.__libraries__.org.hibernate.FetchMode fetchMode, final NotFoundAction notFoundAction, final OnDeleteAction cascadeOnDelete, final XClass targetEntity, final XProperty annotatedProperty, final PropertyHolder propertyHolder, final PropertyData inferredData, final String mappedBy, final boolean trueOneToOne, final boolean isIdentifierMapper, final boolean inSecondPass, final PropertyBinder propertyBinder, final MetadataBuildingContext context) {
        final String propertyName = inferredData.getPropertyName();
        ToOneBinder.LOG.tracev("Fetching {0} with {1}", propertyName, fetchMode);
        if (isMapToPK(joinColumns, propertyHolder, trueOneToOne) || mappedBy != null) {
            final OneToOneSecondPass secondPass = new OneToOneSecondPass(mappedBy, propertyHolder.getEntityName(), propertyHolder, inferredData, getReferenceEntityName(inferredData, targetEntity, context), isTargetAnnotatedEntity(targetEntity, annotatedProperty, context), notFoundAction, cascadeOnDelete, optional, cascadeStrategy, joinColumns, context);
            if (inSecondPass) {
                secondPass.doSecondPass(context.getMetadataCollector().getEntityBindingMap());
            }
            else {
                context.getMetadataCollector().addSecondPass(secondPass, mappedBy == null);
            }
        }
        else {
            bindManyToOne(cascadeStrategy, joinColumns, joinTable, optional, notFoundAction, cascadeOnDelete, targetEntity, propertyHolder, inferredData, true, isIdentifierMapper, inSecondPass, propertyBinder, context);
        }
    }
    
    private static boolean isMapToPK(final AnnotatedJoinColumns joinColumns, final PropertyHolder propertyHolder, final boolean trueOneToOne) {
        if (trueOneToOne) {
            return true;
        }
        final KeyValue identifier = propertyHolder.getIdentifier();
        if (identifier == null) {
            return false;
        }
        final List<String> idColumnNames = new ArrayList<String>();
        final List<AnnotatedJoinColumn> columns = joinColumns.getJoinColumns();
        if (identifier.getColumnSpan() != columns.size()) {
            return false;
        }
        for (final ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Column currentColumn : identifier.getColumns()) {
            idColumnNames.add(currentColumn.getName());
        }
        for (final AnnotatedJoinColumn column : columns) {
            if (!idColumnNames.contains(column.getMappingColumn().getName())) {
                return false;
            }
        }
        return true;
    }
    
    public static void bindForeignKeyNameAndDefinition(final SimpleValue value, final XProperty property, final ForeignKey foreignKey, final MetadataBuildingContext context) {
        if (property.getAnnotation(NotFound.class) != null) {
            value.disableForeignKey();
        }
        else {
            final JoinColumn joinColumn = property.getAnnotation(JoinColumn.class);
            final JoinColumns joinColumns = property.getAnnotation(JoinColumns.class);
            final boolean noConstraintByDefault = context.getBuildingOptions().isNoConstraintByDefault();
            if ((joinColumn != null && BinderHelper.noConstraint(joinColumn.foreignKey(), noConstraintByDefault)) || (joinColumns != null && BinderHelper.noConstraint(joinColumns.foreignKey(), noConstraintByDefault))) {
                value.disableForeignKey();
            }
            else {
                final ru.elementcraft.commons.__libraries__.org.hibernate.annotations.ForeignKey fk = property.getAnnotation(ru.elementcraft.commons.__libraries__.org.hibernate.annotations.ForeignKey.class);
                if (fk != null && StringHelper.isNotEmpty(fk.name())) {
                    value.setForeignKeyName(fk.name());
                }
                else if (BinderHelper.noConstraint(foreignKey, noConstraintByDefault)) {
                    value.disableForeignKey();
                }
                else if (foreignKey != null) {
                    value.setForeignKeyName(StringHelper.nullIfEmpty(foreignKey.name()));
                    value.setForeignKeyDefinition(StringHelper.nullIfEmpty(foreignKey.foreignKeyDefinition()));
                }
                else if (noConstraintByDefault) {
                    value.disableForeignKey();
                }
                else if (joinColumns != null) {
                    value.setForeignKeyName(StringHelper.nullIfEmpty(joinColumns.foreignKey().name()));
                    value.setForeignKeyDefinition(StringHelper.nullIfEmpty(joinColumns.foreignKey().foreignKeyDefinition()));
                }
                else if (joinColumn != null) {
                    value.setForeignKeyName(StringHelper.nullIfEmpty(joinColumn.foreignKey().name()));
                    value.setForeignKeyDefinition(StringHelper.nullIfEmpty(joinColumn.foreignKey().foreignKeyDefinition()));
                }
            }
        }
    }
    
    public static String getReferenceEntityName(final PropertyData propertyData, final XClass targetEntity, final MetadataBuildingContext context) {
        return BinderHelper.isDefault(targetEntity, context) ? propertyData.getClassOrElementName() : targetEntity.getName();
    }
    
    public static String getReferenceEntityName(final PropertyData propertyData, final MetadataBuildingContext context) {
        final XClass targetEntity = getTargetEntity(propertyData, context);
        return BinderHelper.isDefault(targetEntity, context) ? propertyData.getClassOrElementName() : targetEntity.getName();
    }
    
    public static XClass getTargetEntity(final PropertyData propertyData, final MetadataBuildingContext context) {
        return context.getBootstrapContext().getReflectionManager().toXClass(getTargetEntityClass(propertyData.getProperty()));
    }
    
    private static Class<?> getTargetEntityClass(final XProperty property) {
        final ManyToOne manyToOne = property.getAnnotation(ManyToOne.class);
        if (manyToOne != null) {
            return manyToOne.targetEntity();
        }
        final OneToOne oneToOne = property.getAnnotation(OneToOne.class);
        if (oneToOne != null) {
            return oneToOne.targetEntity();
        }
        throw new AssertionFailure("Unexpected discovery of a targetEntity: " + property.getName());
    }
    
    private static void matchIgnoreNotFoundWithFetchType(final String entity, final String association, final NotFoundAction notFoundAction, final FetchType fetchType) {
        if (notFoundAction != null && fetchType == FetchType.LAZY) {
            ToOneBinder.LOG.ignoreNotFoundWithFetchTypeLazy(entity, association);
        }
    }
    
    static {
        LOG = CoreLogging.messageLogger(ToOneBinder.class);
    }
}
