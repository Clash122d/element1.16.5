// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.SortableValue;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.DependantValue;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.StringHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.KeyValue;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Component;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Column;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Join;
import ru.elementcraft.commons.__libraries__.org.hibernate.AnnotationException;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.ManyToOne;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.ForeignKeyDirection;
import ru.elementcraft.commons.__libraries__.org.hibernate.MappingException;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Property;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.common.reflection.XProperty;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.LazyGroup;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Value;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.SimpleValue;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.ForeignKey;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.ToOne;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.OneToOne;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.PersistentClass;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.OnDeleteAction;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.PropertyData;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.NotFoundAction;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.MetadataBuildingContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.SecondPass;

public class OneToOneSecondPass implements SecondPass
{
    private final MetadataBuildingContext buildingContext;
    private final String mappedBy;
    private final String ownerEntity;
    private final PropertyHolder propertyHolder;
    private final NotFoundAction notFoundAction;
    private final PropertyData inferredData;
    private final OnDeleteAction onDeleteAction;
    private final boolean optional;
    private final String cascadeStrategy;
    private final AnnotatedJoinColumns joinColumns;
    private final String referencedEntityName;
    private final boolean annotatedEntity;
    
    public OneToOneSecondPass(final String mappedBy, final String ownerEntity, final PropertyHolder propertyHolder, final PropertyData inferredData, final String referencedEntityName, final boolean annotatedEntity, final NotFoundAction notFoundAction, final OnDeleteAction onDeleteAction, final boolean optional, final String cascadeStrategy, final AnnotatedJoinColumns columns, final MetadataBuildingContext buildingContext) {
        this.ownerEntity = ownerEntity;
        this.mappedBy = mappedBy;
        this.propertyHolder = propertyHolder;
        this.referencedEntityName = referencedEntityName;
        this.buildingContext = buildingContext;
        this.notFoundAction = notFoundAction;
        this.inferredData = inferredData;
        this.annotatedEntity = annotatedEntity;
        this.onDeleteAction = onDeleteAction;
        this.optional = optional;
        this.cascadeStrategy = cascadeStrategy;
        this.joinColumns = columns;
    }
    
    @Override
    public void doSecondPass(final Map<String, PersistentClass> persistentClasses) throws MappingException {
        final OneToOne value = new OneToOne(this.buildingContext, this.propertyHolder.getTable(), this.propertyHolder.getPersistentClass());
        final String propertyName = this.inferredData.getPropertyName();
        value.setPropertyName(propertyName);
        value.setReferencedEntityName(this.referencedEntityName);
        final XProperty property = this.inferredData.getProperty();
        ToOneBinder.defineFetchingStrategy(value, property, this.inferredData, this.propertyHolder);
        value.setOnDeleteAction(this.onDeleteAction);
        value.setConstrained(!this.optional);
        value.setForeignKeyType(this.getForeignKeyDirection());
        ToOneBinder.bindForeignKeyNameAndDefinition(value, property, property.getAnnotation(ForeignKey.class), this.buildingContext);
        final PropertyBinder binder = new PropertyBinder();
        binder.setName(propertyName);
        binder.setProperty(property);
        binder.setValue(value);
        binder.setCascade(this.cascadeStrategy);
        binder.setAccessType(this.inferredData.getDefaultAccess());
        binder.setBuildingContext(this.buildingContext);
        binder.setHolder(this.propertyHolder);
        final LazyGroup lazyGroupAnnotation = property.getAnnotation(LazyGroup.class);
        if (lazyGroupAnnotation != null) {
            binder.setLazyGroup(lazyGroupAnnotation.value());
        }
        final Property result = binder.makeProperty();
        result.setOptional(this.optional);
        if (this.mappedBy == null) {
            this.bindOwned(persistentClasses, value, propertyName, result);
        }
        else {
            this.bindUnowned(persistentClasses, value, result);
        }
        binder.callAttributeBindersInSecondPass(result);
        value.sortProperties();
    }
    
    private ForeignKeyDirection getForeignKeyDirection() {
        return (this.mappedBy == null) ? ForeignKeyDirection.FROM_PARENT : ForeignKeyDirection.TO_PARENT;
    }
    
    private void bindUnowned(final Map<String, PersistentClass> persistentClasses, final OneToOne oneToOne, final Property property) {
        oneToOne.setMappedByProperty(this.mappedBy);
        final String targetEntityName = oneToOne.getReferencedEntityName();
        final PersistentClass targetEntity = persistentClasses.get(targetEntityName);
        if (targetEntity == null) {
            final String problem = this.annotatedEntity ? " which does not belong to the same persistence unit" : " which is not an '@Entity' type";
            throw new MappingException("Association '" + BinderHelper.getPath(this.propertyHolder, this.inferredData) + "' targets the type '" + targetEntityName + "'" + problem);
        }
        final Property targetProperty = this.targetProperty(oneToOne, targetEntity);
        if (targetProperty.getValue() instanceof OneToOne) {
            this.propertyHolder.addProperty(property, this.inferredData.getDeclaringClass());
        }
        else {
            if (!(targetProperty.getValue() instanceof ManyToOne)) {
                throw new AnnotationException("Association '" + BinderHelper.getPath(this.propertyHolder, this.inferredData) + "' is 'mappedBy' a property named '" + this.mappedBy + "' of the target entity type '" + targetEntityName + "' which is not a '@OneToOne' or '@ManyToOne' association");
            }
            this.bindTargetManyToOne(persistentClasses, oneToOne, property, targetEntity, targetProperty);
        }
        BinderHelper.checkMappedByType(this.mappedBy, targetProperty.getValue(), oneToOne.getPropertyName(), this.propertyHolder, persistentClasses);
    }
    
    private void bindTargetManyToOne(final Map<String, PersistentClass> persistentClasses, final OneToOne oneToOne, final Property property, final PersistentClass targetEntity, final Property targetProperty) {
        Join otherSideJoin = null;
        for (final Join otherSideJoinValue : targetEntity.getJoins()) {
            if (otherSideJoinValue.containsProperty(targetProperty)) {
                otherSideJoin = otherSideJoinValue;
                break;
            }
        }
        if (otherSideJoin != null) {
            final Join mappedByJoin = this.buildJoinFromMappedBySide(persistentClasses.get(this.ownerEntity), targetProperty, otherSideJoin);
            final ManyToOne manyToOne = new ManyToOne(this.buildingContext, mappedByJoin.getTable());
            manyToOne.setNotFoundAction(this.notFoundAction);
            manyToOne.setOnDeleteAction(oneToOne.getOnDeleteAction());
            manyToOne.setFetchMode(oneToOne.getFetchMode());
            manyToOne.setLazy(oneToOne.isLazy());
            manyToOne.setReferencedEntityName(oneToOne.getReferencedEntityName());
            manyToOne.setReferencedPropertyName(this.mappedBy);
            manyToOne.setUnwrapProxy(oneToOne.isUnwrapProxy());
            manyToOne.markAsLogicalOneToOne();
            property.setValue(manyToOne);
            for (final Column column : otherSideJoin.getKey().getColumns()) {
                final Column copy = column.clone();
                copy.setValue(manyToOne);
                manyToOne.addColumn(copy);
            }
            mappedByJoin.addProperty(property);
        }
        else {
            this.propertyHolder.addProperty(property, this.inferredData.getDeclaringClass());
        }
        oneToOne.setReferencedPropertyName(this.mappedBy);
        final KeyValue targetEntityIdentifier = targetEntity.getIdentifier();
        final boolean referenceToPrimaryKey = this.mappedBy == null || (targetEntityIdentifier instanceof Component && ((Component)targetEntityIdentifier).matchesAllProperties(this.mappedBy));
        oneToOne.setReferenceToPrimaryKey(referenceToPrimaryKey);
        final String propertyRef = oneToOne.getReferencedPropertyName();
        if (propertyRef != null) {
            this.buildingContext.getMetadataCollector().addUniquePropertyReference(oneToOne.getReferencedEntityName(), propertyRef);
        }
    }
    
    private Property targetProperty(final OneToOne oneToOne, final PersistentClass targetEntity) {
        try {
            final Property targetProperty = BinderHelper.findPropertyByName(targetEntity, this.mappedBy);
            if (targetProperty != null) {
                return targetProperty;
            }
        }
        catch (final MappingException ex) {}
        throw new AnnotationException("Association '" + BinderHelper.getPath(this.propertyHolder, this.inferredData) + "' is 'mappedBy' a property named '" + this.mappedBy + "' which does not exist in the target entity type '" + oneToOne.getReferencedEntityName());
    }
    
    private void bindOwned(final Map<String, PersistentClass> persistentClasses, final OneToOne oneToOne, final String propertyName, final Property property) {
        final ToOneFkSecondPass secondPass = new ToOneFkSecondPass(oneToOne, this.joinColumns, true, this.annotatedEntity, this.propertyHolder.getPersistentClass(), StringHelper.qualify(this.propertyHolder.getPath(), propertyName), this.buildingContext);
        secondPass.doSecondPass(persistentClasses);
        this.propertyHolder.addProperty(property, this.inferredData.getDeclaringClass());
    }
    
    private Join buildJoinFromMappedBySide(final PersistentClass persistentClass, final Property otherSideProperty, final Join originalJoin) {
        final Join join = new Join();
        join.setPersistentClass(persistentClass);
        join.setTable(originalJoin.getTable());
        join.setInverse(true);
        final DependantValue key = new DependantValue(this.buildingContext, join.getTable(), persistentClass.getIdentifier());
        if (this.notFoundAction != null) {
            join.disableForeignKeyCreation();
        }
        join.setKey(key);
        join.setOptional(true);
        key.setOnDeleteAction(null);
        for (final Column column : otherSideProperty.getValue().getColumns()) {
            final Column copy = column.clone();
            copy.setValue(key);
            key.addColumn(copy);
        }
        if (otherSideProperty.getValue() instanceof SortableValue) {
            final SortableValue value = (SortableValue)otherSideProperty.getValue();
            if (!value.isSorted()) {
                key.sortProperties();
            }
        }
        persistentClass.addJoin(join);
        return join;
    }
}
