// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.sql.SqmToSqlAstConverter;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.ManagedDomainType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.cte.SqmCteTable;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.internal.EntityCollectionPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ModelPartContainer;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.AbstractSqmSpecificPluralPartPath;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityMappingType;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.Type;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.SqmTreatedPath;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SqmExpressible;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.BasicType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.SqmPath;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.MappingModelExpressible;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableGroup;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;
import java.util.function.Function;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.MappingMetamodel;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmTypedNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.internal.MappedSuperclassSqmPathSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.MappedSuperclassDomainType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.internal.EntitySqmPathSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.internal.EmbeddedSqmPathSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.EmbeddableDomainType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.internal.AnyMappingSqmPathSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.AnyMappingDomainType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.internal.BasicSqmPathSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.BasicDomainType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.CollectionPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SqmPathSource;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.Bindable;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.DomainType;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.EntityPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.EntityDomainType;

public class SqmMappingModelHelper
{
    private SqmMappingModelHelper() {
    }
    
    public static EntityPersister resolveEntityPersister(final EntityDomainType<?> entityType, final SessionFactoryImplementor sessionFactory) {
        final String hibernateEntityName = entityType.getHibernateEntityName();
        return sessionFactory.getRuntimeMetamodels().getMappingMetamodel().getEntityDescriptor(hibernateEntityName);
    }
    
    public static <J> SqmPathSource<J> resolveSqmKeyPathSource(final DomainType<J> valueDomainType, final Bindable.BindableType jpaBindableType, final boolean isGeneric) {
        return resolveSqmPathSource(CollectionPart.Nature.INDEX.getName(), valueDomainType, jpaBindableType, isGeneric);
    }
    
    public static <J> SqmPathSource<J> resolveSqmPathSource(final String name, final DomainType<J> valueDomainType, final Bindable.BindableType jpaBindableType, final boolean isGeneric) {
        return resolveSqmPathSource(name, null, valueDomainType, valueDomainType.getExpressibleJavaType(), jpaBindableType, isGeneric);
    }
    
    public static <J> SqmPathSource<J> resolveSqmPathSource(final String name, final SqmPathSource<J> pathModel, final DomainType<J> valueDomainType, final JavaType<?> relationalJavaType, final Bindable.BindableType jpaBindableType, final boolean isGeneric) {
        if (valueDomainType instanceof BasicDomainType) {
            return new BasicSqmPathSource<J>(name, pathModel, (BasicDomainType)valueDomainType, relationalJavaType, jpaBindableType, isGeneric);
        }
        if (valueDomainType instanceof AnyMappingDomainType) {
            return new AnyMappingSqmPathSource<J>(name, pathModel, (AnyMappingDomainType)valueDomainType, jpaBindableType);
        }
        if (valueDomainType instanceof EmbeddableDomainType) {
            return new EmbeddedSqmPathSource<J>(name, pathModel, (EmbeddableDomainType)valueDomainType, jpaBindableType, isGeneric);
        }
        if (valueDomainType instanceof EntityDomainType) {
            return new EntitySqmPathSource<J>(name, pathModel, (EntityDomainType)valueDomainType, jpaBindableType, isGeneric);
        }
        if (valueDomainType instanceof MappedSuperclassDomainType) {
            return new MappedSuperclassSqmPathSource<J>(name, pathModel, (MappedSuperclassDomainType)valueDomainType, jpaBindableType, isGeneric);
        }
        throw new IllegalArgumentException("Unrecognized value type Java-type [" + valueDomainType.getTypeName() + "] for plural attribute value");
    }
    
    public static MappingModelExpressible<?> resolveMappingModelExpressible(final SqmTypedNode<?> sqmNode, final MappingMetamodel domainModel, final Function<NavigablePath, TableGroup> tableGroupLocator) {
        if (sqmNode instanceof SqmPath) {
            return resolveSqmPath((SqmPath)sqmNode, domainModel, tableGroupLocator);
        }
        final SqmExpressible<?> nodeType = sqmNode.getNodeType();
        if (nodeType instanceof BasicType) {
            return (BasicType)nodeType;
        }
        return null;
    }
    
    private static ModelPart resolveSqmPath(final SqmPath<?> sqmPath, final MappingMetamodel domainModel, final Function<NavigablePath, TableGroup> tableGroupLocator) {
        if (sqmPath instanceof SqmTreatedPath) {
            final SqmTreatedPath<?, ?> treatedPath = (SqmTreatedPath)sqmPath;
            final ManagedDomainType<?> treatTarget = treatedPath.getTreatTarget();
            if (treatTarget.getPersistenceType() == Type.PersistenceType.ENTITY) {
                final EntityDomainType<?> treatTargetType = (EntityDomainType)treatTarget;
                return domainModel.findEntityDescriptor(treatTargetType.getHibernateEntityName());
            }
        }
        if (sqmPath.getLhs() instanceof SqmTreatedPath) {
            final SqmTreatedPath<?, ?> treatedPath = (SqmTreatedPath)sqmPath.getLhs();
            final ManagedDomainType<?> treatTarget = treatedPath.getTreatTarget();
            if (treatTarget.getPersistenceType() == Type.PersistenceType.ENTITY) {
                final EntityPersister container = domainModel.findEntityDescriptor(treatTarget.getTypeName());
                return container.findSubPart(sqmPath.getNavigablePath().getLocalName(), container);
            }
        }
        if (sqmPath instanceof AbstractSqmSpecificPluralPartPath) {
            final TableGroup lhsTableGroup = tableGroupLocator.apply(sqmPath.getLhs().getLhs().getNavigablePath());
            final ModelPartContainer pluralPart = (ModelPartContainer)lhsTableGroup.getModelPart().findSubPart(sqmPath.getLhs().getReferencedPathSource().getPathName(), null);
            final CollectionPart collectionPart = (CollectionPart)pluralPart.findSubPart(sqmPath.getReferencedPathSource().getPathName(), null);
            if (collectionPart instanceof EntityCollectionPart) {
                return ((EntityCollectionPart)collectionPart).getAssociatedEntityMappingType();
            }
            return collectionPart;
        }
        else {
            if (sqmPath.getLhs() != null) {
                final TableGroup lhsTableGroup = tableGroupLocator.apply(sqmPath.getLhs().getNavigablePath());
                ModelPartContainer modelPart;
                if (lhsTableGroup == null) {
                    modelPart = (ModelPartContainer)resolveSqmPath(sqmPath.getLhs(), domainModel, tableGroupLocator);
                    if (modelPart == null) {
                        return null;
                    }
                }
                else {
                    modelPart = lhsTableGroup.getModelPart();
                }
                return modelPart.findSubPart(sqmPath.getReferencedPathSource().getPathName(), null);
            }
            final SqmPathSource<?> referencedPathSource = sqmPath.getReferencedPathSource();
            if (referencedPathSource instanceof EntityDomainType) {
                final EntityDomainType<?> entityDomainType = (EntityDomainType)referencedPathSource;
                return domainModel.findEntityDescriptor(entityDomainType.getHibernateEntityName());
            }
            assert referencedPathSource instanceof SqmCteTable;
            return null;
        }
    }
    
    public static EntityMappingType resolveExplicitTreatTarget(final SqmPath<?> sqmPath, final SqmToSqlAstConverter converter) {
        final SqmPath<?> parentPath = sqmPath.getLhs();
        if (parentPath instanceof SqmTreatedPath) {
            final SqmTreatedPath<?, ?> treatedPath = (SqmTreatedPath)parentPath;
            final ManagedDomainType<?> treatTarget = treatedPath.getTreatTarget();
            if (treatTarget.getPersistenceType() == Type.PersistenceType.ENTITY) {
                return resolveEntityPersister((EntityDomainType)treatTarget, converter.getCreationContext().getSessionFactory());
            }
        }
        return null;
    }
}
