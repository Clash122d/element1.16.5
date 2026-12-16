// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.tuple;

import ru.elementcraft.commons.__libraries__.org.hibernate.type.ComponentType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.AnyType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.EntityType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.CollectionType;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.MetadataImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.SessionFactoryOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import ru.elementcraft.commons.__libraries__.org.hibernate.tuple.entity.EntityBasedAssociationAttribute;
import ru.elementcraft.commons.__libraries__.org.hibernate.tuple.entity.EntityBasedCompositionAttribute;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.CompositeType;
import ru.elementcraft.commons.__libraries__.org.hibernate.tuple.entity.EntityBasedBasicAttribute;
import ru.elementcraft.commons.__libraries__.org.hibernate.bytecode.enhance.spi.interceptor.EnhancementHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.AssociationType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.spi.RuntimeModelCreationContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.tuple.entity.VersionProperty;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.EntityPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Property;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.Type;
import ru.elementcraft.commons.__libraries__.org.hibernate.generator.Generator;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.PersistentClass;

@Deprecated(forRemoval = true)
public final class PropertyFactory
{
    static final /* synthetic */ boolean $assertionsDisabled;
    
    private PropertyFactory() {
    }
    
    public static IdentifierProperty buildIdentifierAttribute(final PersistentClass mappedEntity, final Generator generator) {
        final Type type = mappedEntity.getIdentifier().getType();
        final Property property = mappedEntity.getIdentifierProperty();
        if (property == null) {
            return new IdentifierProperty(type, mappedEntity.hasEmbeddedIdentifier(), mappedEntity.hasIdentifierMapper(), generator);
        }
        return new IdentifierProperty(property.getName(), type, mappedEntity.hasEmbeddedIdentifier(), generator);
    }
    
    public static VersionProperty buildVersionProperty(final EntityPersister persister, final SessionFactoryImplementor sessionFactory, final int attributeNumber, final Property property, final boolean lazyAvailable) {
        final boolean lazy = lazyAvailable && property.isLazy();
        return new VersionProperty(persister, sessionFactory, attributeNumber, property.getName(), property.getValue().getType(), new BaselineAttributeInformation.Builder().setLazy(lazy).setInsertable(property.isInsertable()).setUpdateable(property.isUpdateable()).setNullable(property.isOptional()).setDirtyCheckable(property.isUpdateable() && !lazy).setVersionable(property.isOptimisticLocked()).setCascadeStyle(property.getCascadeStyle()).createInformation());
    }
    
    public static NonIdentifierAttribute buildEntityBasedAttribute(final EntityPersister persister, final SessionFactoryImplementor sessionFactory, final int attributeNumber, final Property property, final boolean lazyAvailable, final RuntimeModelCreationContext creationContext) {
        final Type type = property.getValue().getType();
        final NonIdentifierAttributeNature nature = decode(type);
        final boolean alwaysDirtyCheck = type.isAssociationType() && ((AssociationType)type).isAlwaysDirtyChecked();
        final SessionFactoryOptions sessionFactoryOptions = sessionFactory.getSessionFactoryOptions();
        final boolean lazy = !EnhancementHelper.includeInBaseFetchGroup(property, lazyAvailable, entityName -> {
            final MetadataImplementor metadata = creationContext.getMetadata();
            final PersistentClass entityBinding = metadata.getEntityBinding(entityName);
            if (!PropertyFactory.$assertionsDisabled && entityBinding == null) {
                throw new AssertionError();
            }
            else {
                return entityBinding.hasSubclasses();
            }
        }, sessionFactoryOptions.isCollectionsInDefaultFetchGroupEnabled());
        switch (nature) {
            case BASIC: {
                return new EntityBasedBasicAttribute(persister, sessionFactory, attributeNumber, property.getName(), type, new BaselineAttributeInformation.Builder().setLazy(lazy).setInsertable(property.isInsertable()).setUpdateable(property.isUpdateable()).setNullable(property.isOptional()).setDirtyCheckable(alwaysDirtyCheck || property.isUpdateable()).setVersionable(property.isOptimisticLocked()).setCascadeStyle(property.getCascadeStyle()).setFetchMode(property.getValue().getFetchMode()).createInformation());
            }
            case COMPOSITE: {
                return new EntityBasedCompositionAttribute(persister, sessionFactory, attributeNumber, property.getName(), (CompositeType)type, new BaselineAttributeInformation.Builder().setLazy(lazy).setInsertable(property.isInsertable()).setUpdateable(property.isUpdateable()).setNullable(property.isOptional()).setDirtyCheckable(alwaysDirtyCheck || property.isUpdateable()).setVersionable(property.isOptimisticLocked()).setCascadeStyle(property.getCascadeStyle()).setFetchMode(property.getValue().getFetchMode()).createInformation());
            }
            case ENTITY:
            case ANY:
            case COLLECTION: {
                return new EntityBasedAssociationAttribute(persister, sessionFactory, attributeNumber, property.getName(), (AssociationType)type, new BaselineAttributeInformation.Builder().setLazy(lazy).setInsertable(property.isInsertable()).setUpdateable(property.isUpdateable()).setNullable(property.isOptional()).setDirtyCheckable(alwaysDirtyCheck || property.isUpdateable()).setVersionable(property.isOptimisticLocked()).setCascadeStyle(property.getCascadeStyle()).setFetchMode(property.getValue().getFetchMode()).createInformation());
            }
            default: {
                throw new HibernateException("Internal error");
            }
        }
    }
    
    private static NonIdentifierAttributeNature decode(final Type type) {
        if (type instanceof CollectionType) {
            return NonIdentifierAttributeNature.COLLECTION;
        }
        if (type instanceof EntityType) {
            return NonIdentifierAttributeNature.ENTITY;
        }
        if (type instanceof AnyType) {
            return NonIdentifierAttributeNature.ANY;
        }
        if (type instanceof ComponentType) {
            return NonIdentifierAttributeNature.COMPOSITE;
        }
        return NonIdentifierAttributeNature.BASIC;
    }
    
    public enum NonIdentifierAttributeNature
    {
        BASIC, 
        COMPOSITE, 
        ANY, 
        ENTITY, 
        COLLECTION;
    }
}
