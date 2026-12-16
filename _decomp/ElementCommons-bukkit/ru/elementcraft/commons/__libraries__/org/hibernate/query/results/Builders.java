// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.results;

import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.BasicValuedModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.results.implicit.ImplicitFetchBuilderDiscriminatedAssociation;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.internal.DiscriminatedAssociationAttributeMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.results.implicit.ImplicitFetchBuilderEntityPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.internal.EntityCollectionPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.results.implicit.ImplicitFetchBuilderPlural;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.PluralAttributeMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.results.implicit.ImplicitFetchBuilderEntity;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.internal.ToOneAttributeMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.results.implicit.ImplicitFetchBuilderEmbeddable;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.embeddable.EmbeddableValuedFetchable;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.results.implicit.ImplicitFetchBuilderBasic;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.results.implicit.ImplicitFetchBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResultCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.Fetchable;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.spi.MappingMetamodelImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.results.implicit.ImplicitResultClassBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.results.implicit.ImplicitModelPartResultBuilderEntity;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.internal.ResultSetMappingResolutionContext;
import java.util.Map;
import java.util.List;
import java.util.HashMap;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.results.dynamic.DynamicFetchBuilderLegacy;
import ru.elementcraft.commons.__libraries__.org.hibernate.LockMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.results.dynamic.DynamicResultBuilderEntityCalculated;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityMappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.results.dynamic.DynamicResultBuilderEntityStandard;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.EntityType;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.SingularAttribute;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.AttributeMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.EntityPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.RuntimeMetamodels;
import java.util.Locale;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.results.dynamic.DynamicResultBuilderAttribute;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.SingularAttributeMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.results.dynamic.DynamicResultBuilderInstantiation;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.results.dynamic.DynamicResultBuilderBasicConverted;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.AttributeConverter;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.BasicType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.results.dynamic.DynamicResultBuilderBasicStandard;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.results.dynamic.DynamicResultBuilderBasic;

public class Builders
{
    public static DynamicResultBuilderBasic scalar(final String columnAlias) {
        return scalar(columnAlias, columnAlias);
    }
    
    public static DynamicResultBuilderBasic scalar(final String columnAlias, final String resultAlias) {
        return new DynamicResultBuilderBasicStandard(columnAlias, resultAlias);
    }
    
    public static DynamicResultBuilderBasic scalar(final String columnAlias, final BasicType<?> type) {
        return scalar(columnAlias, columnAlias, type);
    }
    
    public static DynamicResultBuilderBasic scalar(final String columnAlias, final String resultAlias, final BasicType<?> type) {
        return new DynamicResultBuilderBasicStandard(columnAlias, resultAlias, type);
    }
    
    public static DynamicResultBuilderBasic scalar(final String columnAlias, final Class<?> javaType, final SessionFactoryImplementor factory) {
        return scalar(columnAlias, columnAlias, javaType, factory);
    }
    
    public static DynamicResultBuilderBasic scalar(final String columnAlias, final String resultAlias, final Class<?> javaTypeClass, final SessionFactoryImplementor factory) {
        final JavaType<?> javaType = factory.getTypeConfiguration().getJavaTypeRegistry().getDescriptor(javaTypeClass);
        return new DynamicResultBuilderBasicStandard(columnAlias, resultAlias, javaType);
    }
    
    public static <R> ResultBuilder converted(final String columnAlias, final Class<R> jdbcJavaType, final AttributeConverter<?, R> converter, final SessionFactoryImplementor sessionFactory) {
        return converted(columnAlias, null, jdbcJavaType, converter, sessionFactory);
    }
    
    public static <O, R> ResultBuilder converted(final String columnAlias, final Class<O> domainJavaType, final Class<R> jdbcJavaType, final AttributeConverter<O, R> converter, final SessionFactoryImplementor sessionFactory) {
        return new DynamicResultBuilderBasicConverted<Object, Object>(columnAlias, domainJavaType, jdbcJavaType, converter, sessionFactory);
    }
    
    public static <R> ResultBuilder converted(final String columnAlias, final Class<R> jdbcJavaType, final Class<? extends AttributeConverter<?, R>> converterJavaType, final SessionFactoryImplementor sessionFactory) {
        return converted(columnAlias, (Class<Object>)null, jdbcJavaType, (Class<? extends AttributeConverter<Object, R>>)converterJavaType, sessionFactory);
    }
    
    public static <O, R> ResultBuilder converted(final String columnAlias, final Class<O> domainJavaType, final Class<R> jdbcJavaType, final Class<? extends AttributeConverter<O, R>> converterJavaType, final SessionFactoryImplementor sessionFactory) {
        return new DynamicResultBuilderBasicConverted<Object, Object>(columnAlias, domainJavaType, jdbcJavaType, converterJavaType, sessionFactory);
    }
    
    public static ResultBuilderBasicValued scalar(final int position) {
        return new DynamicResultBuilderBasicStandard(position);
    }
    
    public static ResultBuilderBasicValued scalar(final int position, final BasicType<?> type) {
        return new DynamicResultBuilderBasicStandard(position, type);
    }
    
    public static <J> DynamicResultBuilderInstantiation<J> instantiation(final Class<J> targetJavaType, final SessionFactoryImplementor factory) {
        final JavaType<J> targetJtd = factory.getTypeConfiguration().getJavaTypeRegistry().getDescriptor(targetJavaType);
        return new DynamicResultBuilderInstantiation<J>(targetJtd);
    }
    
    public static ResultBuilder attributeResult(final String columnAlias, final String entityName, final String attributePath, final SessionFactoryImplementor sessionFactory) {
        if (attributePath.contains(".")) {
            throw new UnsupportedOperationException("Support for defining a NativeQuery attribute result based on a composite path is not yet implemented");
        }
        final RuntimeMetamodels runtimeMetamodels = sessionFactory.getRuntimeMetamodels();
        final String fullEntityName = runtimeMetamodels.getMappingMetamodel().getImportedName(entityName);
        final EntityPersister entityMapping = runtimeMetamodels.getMappingMetamodel().findEntityDescriptor(fullEntityName);
        if (entityMapping == null) {
            throw new IllegalArgumentException("Could not locate entity mapping : " + fullEntityName);
        }
        final AttributeMapping attributeMapping = entityMapping.findAttributeMapping(attributePath);
        if (attributeMapping == null) {
            throw new IllegalArgumentException("Could not locate attribute mapping : " + fullEntityName + "." + attributePath);
        }
        if (attributeMapping instanceof SingularAttributeMapping) {
            final SingularAttributeMapping singularAttributeMapping = (SingularAttributeMapping)attributeMapping;
            return new DynamicResultBuilderAttribute(singularAttributeMapping, columnAlias, fullEntityName, attributePath);
        }
        throw new IllegalArgumentException(String.format(Locale.ROOT, "Specified attribute mapping [%s.%s] not a basic attribute: %s", fullEntityName, attributePath, attributeMapping));
    }
    
    public static ResultBuilder attributeResult(final String columnAlias, final SingularAttribute<?, ?> attribute) {
        if (!(attribute.getDeclaringType() instanceof EntityType)) {
            throw new UnsupportedOperationException("Support for defining a NativeQuery attribute result based on a composite path is not yet implemented");
        }
        throw new UnsupportedOperationException();
    }
    
    public static DynamicResultBuilderEntityStandard entity(final String tableAlias, final String entityName, final SessionFactoryImplementor sessionFactory) {
        final RuntimeMetamodels runtimeMetamodels = sessionFactory.getRuntimeMetamodels();
        final EntityMappingType entityMapping = runtimeMetamodels.getEntityMappingType(entityName);
        return new DynamicResultBuilderEntityStandard(entityMapping, tableAlias);
    }
    
    public static DynamicResultBuilderEntityCalculated entityCalculated(final String tableAlias, final String entityName, final SessionFactoryImplementor sessionFactory) {
        return entityCalculated(tableAlias, entityName, null, sessionFactory);
    }
    
    public static DynamicResultBuilderEntityCalculated entityCalculated(final String tableAlias, final String entityName, final LockMode explicitLockMode, final SessionFactoryImplementor sessionFactory) {
        final EntityMappingType entityMapping = sessionFactory.getRuntimeMetamodels().getEntityMappingType(entityName);
        return new DynamicResultBuilderEntityCalculated(entityMapping, tableAlias, explicitLockMode);
    }
    
    public static DynamicFetchBuilderLegacy fetch(final String tableAlias, final String ownerTableAlias, final String joinPropertyName) {
        return new DynamicFetchBuilderLegacy(tableAlias, ownerTableAlias, joinPropertyName, new ArrayList<String>(), new HashMap<String, FetchBuilder>());
    }
    
    public static ResultBuilder resultClassBuilder(final Class<?> resultMappingClass, final ResultSetMappingResolutionContext resolutionContext) {
        return resultClassBuilder(resultMappingClass, resolutionContext.getSessionFactory());
    }
    
    public static ResultBuilder resultClassBuilder(final Class<?> resultMappingClass, final SessionFactoryImplementor sessionFactory) {
        final MappingMetamodelImplementor mappingMetamodel = sessionFactory.getRuntimeMetamodels().getMappingMetamodel();
        final EntityMappingType entityMappingType = mappingMetamodel.findEntityDescriptor(resultMappingClass);
        if (entityMappingType != null) {
            return new ImplicitModelPartResultBuilderEntity(entityMappingType);
        }
        return new ImplicitResultClassBuilder(resultMappingClass);
    }
    
    public static ImplicitFetchBuilder implicitFetchBuilder(final NavigablePath fetchPath, final Fetchable fetchable, final DomainResultCreationState creationState) {
        final BasicValuedModelPart basicValuedFetchable = fetchable.asBasicValuedModelPart();
        if (basicValuedFetchable != null) {
            return new ImplicitFetchBuilderBasic(fetchPath, basicValuedFetchable, creationState);
        }
        if (fetchable instanceof EmbeddableValuedFetchable) {
            final EmbeddableValuedFetchable embeddableValuedFetchable = (EmbeddableValuedFetchable)fetchable;
            return new ImplicitFetchBuilderEmbeddable(fetchPath, embeddableValuedFetchable, creationState);
        }
        if (fetchable instanceof ToOneAttributeMapping) {
            final ToOneAttributeMapping toOneAttributeMapping = (ToOneAttributeMapping)fetchable;
            return new ImplicitFetchBuilderEntity(fetchPath, toOneAttributeMapping, creationState);
        }
        if (fetchable instanceof PluralAttributeMapping) {
            return new ImplicitFetchBuilderPlural(fetchPath, (PluralAttributeMapping)fetchable, creationState);
        }
        if (fetchable instanceof EntityCollectionPart) {
            return new ImplicitFetchBuilderEntityPart(fetchPath, (EntityCollectionPart)fetchable);
        }
        if (fetchable instanceof DiscriminatedAssociationAttributeMapping) {
            return new ImplicitFetchBuilderDiscriminatedAssociation(fetchPath, (DiscriminatedAssociationAttributeMapping)fetchable, creationState);
        }
        throw new UnsupportedOperationException();
    }
}
