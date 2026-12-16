// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.query;

import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.internal.EmbeddedAttributeMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.internal.FetchMementoEntityStandard;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.entity.EntityValuedFetchable;
import ru.elementcraft.commons.__libraries__.org.hibernate.MappingException;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ModelPartContainer;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.EntityIdentifierNavigablePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.internal.ModelPartResultMementoBasicImpl;
import java.util.Locale;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityDiscriminatorMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.BasicValuedModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.internal.FetchMementoBasicStandard;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.named.FetchMementoBasic;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityMappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.RuntimeMetamodels;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.internal.ResultMementoEntityJpa;
import ru.elementcraft.commons.__libraries__.org.hibernate.LockMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.named.FetchMemento;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.FieldResult;
import java.util.HashMap;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.internal.ResultMementoInstantiationStandard;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.named.ResultMementoInstantiation;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.internal.ResultMementoBasicStandard;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.named.ResultMemento;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.internal.NamedResultSetMappingMementoImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.named.NamedResultSetMappingMemento;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.internal.ResultSetMappingResolutionContext;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.ColumnResult;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.ConstructorResult;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.EntityResult;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.collections.CollectionHelper;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.SqlResultSetMapping;
import java.util.List;

public class SqlResultSetMappingDescriptor implements NamedResultSetMappingDescriptor
{
    private final String mappingName;
    private final List<ResultDescriptor> resultDescriptors;
    
    public static SqlResultSetMappingDescriptor from(final SqlResultSetMapping mappingAnnotation, final String name) {
        final EntityResult[] entityResults = mappingAnnotation.entities();
        final ConstructorResult[] constructorResults = mappingAnnotation.classes();
        final ColumnResult[] columnResults = mappingAnnotation.columns();
        final List<ResultDescriptor> resultDescriptors = (List<ResultDescriptor>)CollectionHelper.arrayList(entityResults.length + columnResults.length + columnResults.length);
        for (final EntityResult entityResult : entityResults) {
            resultDescriptors.add(new EntityResultDescriptor(entityResult));
        }
        for (final ConstructorResult constructorResult : constructorResults) {
            resultDescriptors.add(new ConstructorResultDescriptor(constructorResult, mappingAnnotation));
        }
        for (final ColumnResult columnResult : columnResults) {
            resultDescriptors.add(new JpaColumnResultDescriptor(columnResult, mappingAnnotation));
        }
        return new SqlResultSetMappingDescriptor(name, resultDescriptors);
    }
    
    public static SqlResultSetMappingDescriptor from(final SqlResultSetMapping mappingAnnotation) {
        return from(mappingAnnotation, mappingAnnotation.name());
    }
    
    private SqlResultSetMappingDescriptor(final String mappingName, final List<ResultDescriptor> resultDescriptors) {
        this.mappingName = mappingName;
        this.resultDescriptors = resultDescriptors;
    }
    
    @Override
    public String getRegistrationName() {
        return this.mappingName;
    }
    
    @Override
    public NamedResultSetMappingMemento resolve(final ResultSetMappingResolutionContext resolutionContext) {
        final List<ResultMemento> resultMementos = (List<ResultMemento>)CollectionHelper.arrayList(this.resultDescriptors.size());
        this.resultDescriptors.forEach(resultDescriptor -> resultMementos.add(resultDescriptor.resolve(resolutionContext)));
        return new NamedResultSetMappingMementoImpl(this.mappingName, resultMementos);
    }
    
    private static class JpaColumnResultDescriptor implements ResultDescriptor
    {
        private final ColumnResult columnResult;
        private final String mappingName;
        
        public JpaColumnResultDescriptor(final ColumnResult columnResult, final SqlResultSetMapping mappingAnnotation) {
            this.columnResult = columnResult;
            this.mappingName = mappingAnnotation.name();
        }
        
        @Override
        public ResultMemento resolve(final ResultSetMappingResolutionContext resolutionContext) {
            BootQueryLogging.BOOT_QUERY_LOGGER.debugf("Generating ScalarResultMappingMemento for JPA ColumnResult(%s) for ResultSet mapping `%s`", this.columnResult.name(), this.mappingName);
            return new ResultMementoBasicStandard(this.columnResult, resolutionContext);
        }
    }
    
    private static class ConstructorResultDescriptor implements ResultDescriptor
    {
        private final String mappingName;
        private final Class<?> targetJavaType;
        private final List<ArgumentDescriptor> argumentResultDescriptors;
        
        public ConstructorResultDescriptor(final ConstructorResult constructorResult, final SqlResultSetMapping mappingAnnotation) {
            this.mappingName = mappingAnnotation.name();
            this.targetJavaType = constructorResult.targetClass();
            final ColumnResult[] columnResults = constructorResult.columns();
            if (columnResults.length == 0) {
                throw new IllegalArgumentException("ConstructorResult did not define any ColumnResults");
            }
            this.argumentResultDescriptors = (List<ArgumentDescriptor>)CollectionHelper.arrayList(columnResults.length);
            for (final ColumnResult columnResult : columnResults) {
                final JpaColumnResultDescriptor argumentResultDescriptor = new JpaColumnResultDescriptor(columnResult, mappingAnnotation);
                this.argumentResultDescriptors.add(new ArgumentDescriptor(argumentResultDescriptor));
            }
        }
        
        @Override
        public ResultMemento resolve(final ResultSetMappingResolutionContext resolutionContext) {
            BootQueryLogging.BOOT_QUERY_LOGGER.debugf("Generating InstantiationResultMappingMemento for JPA ConstructorResult(%s) for ResultSet mapping `%s`", this.targetJavaType.getName(), this.mappingName);
            final List<ResultMementoInstantiation.ArgumentMemento> argumentResultMementos = new ArrayList<ResultMementoInstantiation.ArgumentMemento>(this.argumentResultDescriptors.size());
            this.argumentResultDescriptors.forEach(mapping -> argumentResultMementos.add(mapping.resolve(resolutionContext)));
            final SessionFactoryImplementor sessionFactory = resolutionContext.getSessionFactory();
            final JavaType<?> targetJtd = sessionFactory.getTypeConfiguration().getJavaTypeRegistry().getDescriptor(this.targetJavaType);
            return new ResultMementoInstantiationStandard(targetJtd, argumentResultMementos);
        }
        
        private static class ArgumentDescriptor
        {
            private final JpaColumnResultDescriptor argumentResultDescriptor;
            
            private ArgumentDescriptor(final JpaColumnResultDescriptor argumentResultDescriptor) {
                this.argumentResultDescriptor = argumentResultDescriptor;
            }
            
            ResultMementoInstantiation.ArgumentMemento resolve(final ResultSetMappingResolutionContext resolutionContext) {
                return new ResultMementoInstantiation.ArgumentMemento(this.argumentResultDescriptor.resolve(resolutionContext));
            }
        }
    }
    
    public static class EntityResultDescriptor implements ResultDescriptor
    {
        private final NavigablePath navigablePath;
        private final String entityName;
        private final String discriminatorColumn;
        private final Map<String, AttributeFetchDescriptor> explicitFetchMappings;
        
        public EntityResultDescriptor(final EntityResult entityResult) {
            this.entityName = entityResult.entityClass().getName();
            this.discriminatorColumn = entityResult.discriminatorColumn();
            this.navigablePath = new NavigablePath(this.entityName);
            this.explicitFetchMappings = new HashMap<String, AttributeFetchDescriptor>();
            for (int i = 0; i < entityResult.fields().length; ++i) {
                final FieldResult fieldResult = entityResult.fields()[i];
                final AttributeFetchDescriptor existing = this.explicitFetchMappings.get(fieldResult.name());
                if (existing != null) {
                    existing.addColumn(fieldResult);
                }
                else {
                    this.explicitFetchMappings.put(fieldResult.name(), AttributeFetchDescriptor.from(this.navigablePath, this.entityName, fieldResult));
                }
            }
        }
        
        @Override
        public ResultMemento resolve(final ResultSetMappingResolutionContext resolutionContext) {
            final RuntimeMetamodels runtimeMetamodels = resolutionContext.getSessionFactory().getRuntimeMetamodels();
            final EntityMappingType entityDescriptor = runtimeMetamodels.getEntityMappingType(this.entityName);
            final FetchMementoBasic discriminatorMemento = resolveDiscriminatorMemento(entityDescriptor, this.discriminatorColumn, this.navigablePath);
            final Map<String, FetchMemento> fetchMementos = new HashMap<String, FetchMemento>();
            this.explicitFetchMappings.forEach((relativePath, fetchDescriptor) -> fetchMementos.put(relativePath, fetchDescriptor.resolve(resolutionContext)));
            return new ResultMementoEntityJpa(entityDescriptor, LockMode.READ, discriminatorMemento, fetchMementos);
        }
        
        private static FetchMementoBasic resolveDiscriminatorMemento(final EntityMappingType entityMapping, final String discriminatorColumn, final NavigablePath entityPath) {
            final EntityDiscriminatorMapping discriminatorMapping = entityMapping.getDiscriminatorMapping();
            if (discriminatorMapping == null || discriminatorColumn == null || !entityMapping.hasSubclasses()) {
                return null;
            }
            return new FetchMementoBasicStandard(entityPath.append("{discriminator}"), discriminatorMapping, discriminatorColumn);
        }
    }
    
    private static class AttributeFetchDescriptor implements FetchDescriptor
    {
        private final NavigablePath navigablePath;
        private final String entityName;
        private final String propertyPath;
        private final String[] propertyPathParts;
        private final List<String> columnNames;
        
        private static AttributeFetchDescriptor from(final NavigablePath entityPath, final String entityName, final FieldResult fieldResult) {
            return new AttributeFetchDescriptor(entityPath, entityName, fieldResult.name(), fieldResult.column());
        }
        
        private AttributeFetchDescriptor(final NavigablePath entityPath, final String entityName, final String propertyPath, final String columnName) {
            this.entityName = entityName;
            this.propertyPath = propertyPath;
            this.propertyPathParts = propertyPath.split("\\.");
            this.navigablePath = entityPath;
            (this.columnNames = new ArrayList<String>()).add(columnName);
        }
        
        private void addColumn(final FieldResult fieldResult) {
            if (!this.propertyPath.equals(fieldResult.name())) {
                throw new IllegalArgumentException(String.format(Locale.ROOT, "Passed FieldResult [%s, %s] does not match AttributeFetchMapping [%s]", fieldResult.name(), fieldResult.column(), this.propertyPath));
            }
            this.columnNames.add(fieldResult.column());
        }
        
        @Override
        public ResultMemento asResultMemento(final NavigablePath path, final ResultSetMappingResolutionContext resolutionContext) {
            final RuntimeMetamodels runtimeMetamodels = resolutionContext.getSessionFactory().getRuntimeMetamodels();
            final EntityMappingType entityMapping = runtimeMetamodels.getEntityMappingType(this.entityName);
            final ModelPart subPart = entityMapping.findSubPart(this.propertyPath, null);
            final BasicValuedModelPart basicPart = (subPart != null) ? subPart.asBasicValuedModelPart() : null;
            if (basicPart == null) {
                throw new UnsupportedOperationException("Only support for basic-valued model-parts have been implemented : " + this.propertyPath + " [" + subPart);
            }
            assert this.columnNames.size() == 1;
            return new ModelPartResultMementoBasicImpl(path, basicPart, this.columnNames.get(0));
        }
        
        @Override
        public FetchMemento resolve(final ResultSetMappingResolutionContext resolutionContext) {
            final RuntimeMetamodels runtimeMetamodels = resolutionContext.getSessionFactory().getRuntimeMetamodels();
            final EntityMappingType entityMapping = runtimeMetamodels.getEntityMappingType(this.entityName);
            ModelPart subPart = entityMapping.findSubPart(this.propertyPathParts[0], null);
            NavigablePath parentNavigablePath;
            if (!subPart.getNavigableRole().getParent().equals(entityMapping.getNavigableRole()) && subPart.getNavigableRole().getParent().getLocalName().equals("{id}")) {
                parentNavigablePath = new EntityIdentifierNavigablePath(this.navigablePath, null);
            }
            else {
                parentNavigablePath = this.navigablePath;
            }
            NavigablePath navigablePath = subPart.isEntityIdentifierMapping() ? new EntityIdentifierNavigablePath(parentNavigablePath, this.propertyPathParts[0]) : parentNavigablePath.append(this.propertyPathParts[0]);
            for (int i = 1; i < this.propertyPathParts.length; ++i) {
                if (!(subPart instanceof ModelPartContainer)) {
                    throw new MappingException(String.format(Locale.ROOT, "Non-terminal property path did not reference FetchableContainer - %s ", navigablePath));
                }
                navigablePath = navigablePath.append(this.propertyPathParts[i]);
                subPart = ((ModelPartContainer)subPart).findSubPart(this.propertyPathParts[i], null);
            }
            return this.getFetchMemento(navigablePath, subPart);
        }
        
        private FetchMemento getFetchMemento(final NavigablePath navigablePath, final ModelPart subPart) {
            final BasicValuedModelPart basicPart = subPart.asBasicValuedModelPart();
            if (basicPart != null) {
                assert this.columnNames.size() == 1;
                return new FetchMementoBasicStandard(navigablePath, basicPart, this.columnNames.get(0));
            }
            else {
                if (subPart instanceof EntityValuedFetchable) {
                    return new FetchMementoEntityStandard(navigablePath, (EntityValuedFetchable)subPart, this.columnNames);
                }
                if (subPart instanceof EmbeddedAttributeMapping) {
                    final ModelPart subPart2 = ((EmbeddedAttributeMapping)subPart).findSubPart(this.propertyPath.substring(this.propertyPath.indexOf(46) + 1), null);
                    return this.getFetchMemento(navigablePath, subPart2);
                }
                throw new UnsupportedOperationException("Only support for basic-valued, entity-valued and embedded model-parts have been implemented : " + this.propertyPath + " [" + subPart);
            }
        }
    }
}
