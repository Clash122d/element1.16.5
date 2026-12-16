// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.AttributeMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.loader.ast.internal.MultiNaturalIdLoaderInPredicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.loader.ast.internal.MultiNaturalIdLoaderArrayParam;
import ru.elementcraft.commons.__libraries__.org.hibernate.loader.ast.internal.MultiKeyLoadHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.loader.ast.spi.MultiNaturalIdLoader;
import ru.elementcraft.commons.__libraries__.org.hibernate.loader.ast.internal.SimpleNaturalIdLoader;
import ru.elementcraft.commons.__libraries__.org.hibernate.loader.ast.spi.NaturalIdLoader;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.Bindable;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.cache.MutableCacheKeyBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.IndexedConsumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.SelectableConsumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.JdbcMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlSelection;
import java.util.function.BiConsumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResult;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResultCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableGroup;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.MappingType;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Locale;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.EntityPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.PersistenceContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityMappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.spi.TypeConfiguration;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.SingularAttributeMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.BasicValuedMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;

public class SimpleNaturalIdMapping extends AbstractNaturalIdMapping implements JavaType.CoercionContext, BasicValuedMapping
{
    private final SingularAttributeMapping attribute;
    private final SessionFactoryImplementor sessionFactory;
    private final TypeConfiguration typeConfiguration;
    
    public SimpleNaturalIdMapping(final SingularAttributeMapping attribute, final EntityMappingType declaringType, final MappingModelCreationProcess creationProcess) {
        super(declaringType, attribute.getAttributeMetadata().isUpdatable());
        this.attribute = attribute;
        this.sessionFactory = creationProcess.getCreationContext().getSessionFactory();
        this.typeConfiguration = creationProcess.getCreationContext().getTypeConfiguration();
    }
    
    public SingularAttributeMapping getAttribute() {
        return this.attribute;
    }
    
    @Override
    public void verifyFlushState(final Object id, final Object[] currentState, final Object[] loadedState, final SharedSessionContractImplementor session) {
        if (this.isMutable()) {
            return;
        }
        final PersistenceContext persistenceContext = session.getPersistenceContextInternal();
        final EntityPersister persister = this.getDeclaringType().getEntityPersister();
        final Object naturalId = this.extractNaturalIdFromEntityState(currentState);
        final Object snapshot = (loadedState == null) ? persistenceContext.getNaturalIdSnapshot(id, persister) : persister.getNaturalIdMapping().extractNaturalIdFromEntityState(loadedState);
        if (!this.areEqual(naturalId, snapshot, session)) {
            throw new HibernateException(String.format("An immutable natural identifier of entity %s was altered from `%s` to `%s`", persister.getEntityName(), snapshot, naturalId));
        }
    }
    
    @Override
    public Object extractNaturalIdFromEntityState(final Object[] state) {
        if (state == null) {
            return null;
        }
        if (state.length == 1) {
            return state[0];
        }
        return state[this.attribute.getStateArrayPosition()];
    }
    
    @Override
    public Object extractNaturalIdFromEntity(final Object entity) {
        return this.attribute.getPropertyAccess().getGetter().get(entity);
    }
    
    @Override
    public void validateInternalForm(Object naturalIdValue) {
        if (naturalIdValue == null) {
            return;
        }
        final Class<?> naturalIdValueClass = naturalIdValue.getClass();
        if (naturalIdValueClass.isArray() && !naturalIdValueClass.getComponentType().isPrimitive()) {
            final Object[] values = (Object[])naturalIdValue;
            if (values.length == 1) {
                naturalIdValue = values[0];
            }
        }
        if (!this.getJavaType().getJavaTypeClass().isInstance(naturalIdValue)) {
            throw new IllegalArgumentException(String.format(Locale.ROOT, "Incoming natural-id value [%s (`%s`)] is not of expected type [`%s`] and could not be coerced", naturalIdValue, naturalIdValueClass.getName(), this.getJavaType().getTypeName()));
        }
    }
    
    @Override
    public int calculateHashCode(final Object value) {
        return (value == null) ? 0 : this.getJavaType().extractHashCode(value);
    }
    
    @Override
    public Object normalizeInput(final Object incoming) {
        return this.normalizeIncomingValue(incoming);
    }
    
    public Object normalizeIncomingValue(final Object naturalIdToLoad) {
        Object normalizedValue;
        if (naturalIdToLoad instanceof Map) {
            final Map valueMap = (Map)naturalIdToLoad;
            assert valueMap.size() == 1;
            assert valueMap.containsKey(this.getAttribute().getAttributeName());
            normalizedValue = valueMap.get(this.getAttribute().getAttributeName());
        }
        else if (naturalIdToLoad instanceof Object[]) {
            final Object[] values = (Object[])naturalIdToLoad;
            assert values.length == 1;
            normalizedValue = values[0];
        }
        else {
            normalizedValue = naturalIdToLoad;
        }
        if (this.getTypeConfiguration().getJpaCompliance().isLoadByIdComplianceEnabled()) {
            return normalizedValue;
        }
        return this.getJavaType().coerce(normalizedValue, this);
    }
    
    @Override
    public List<SingularAttributeMapping> getNaturalIdAttributes() {
        return Collections.singletonList(this.attribute);
    }
    
    @Override
    public MappingType getPartMappingType() {
        return this.attribute.getPartMappingType();
    }
    
    @Override
    public JavaType<?> getJavaType() {
        return this.attribute.getJavaType();
    }
    
    @Override
    public <T> DomainResult<T> createDomainResult(final NavigablePath navigablePath, final TableGroup tableGroup, final String resultVariable, final DomainResultCreationState creationState) {
        return this.attribute.createDomainResult(navigablePath, tableGroup, resultVariable, creationState);
    }
    
    @Override
    public void applySqlSelections(final NavigablePath navigablePath, final TableGroup tableGroup, final DomainResultCreationState creationState) {
        this.attribute.applySqlSelections(navigablePath, tableGroup, creationState);
    }
    
    @Override
    public void applySqlSelections(final NavigablePath navigablePath, final TableGroup tableGroup, final DomainResultCreationState creationState, final BiConsumer<SqlSelection, JdbcMapping> selectionConsumer) {
        this.attribute.applySqlSelections(navigablePath, tableGroup, creationState, selectionConsumer);
    }
    
    @Override
    public int forEachSelectable(final int offset, final SelectableConsumer consumer) {
        return this.attribute.forEachSelectable(offset, consumer);
    }
    
    @Override
    public int getJdbcTypeCount() {
        return this.attribute.getJdbcTypeCount();
    }
    
    @Override
    public JdbcMapping getJdbcMapping(final int index) {
        return this.attribute.getJdbcMapping(index);
    }
    
    @Override
    public JdbcMapping getSingleJdbcMapping() {
        return this.attribute.getSingleJdbcMapping();
    }
    
    @Override
    public JdbcMapping getJdbcMapping() {
        return this.attribute.getSingleJdbcMapping();
    }
    
    @Override
    public int forEachJdbcType(final int offset, final IndexedConsumer<JdbcMapping> action) {
        return this.attribute.forEachJdbcType(offset, action);
    }
    
    @Override
    public Object disassemble(final Object value, final SharedSessionContractImplementor session) {
        return this.attribute.disassemble(value, session);
    }
    
    @Override
    public void addToCacheKey(final MutableCacheKeyBuilder cacheKey, final Object value, final SharedSessionContractImplementor session) {
        this.attribute.addToCacheKey(cacheKey, value, session);
    }
    
    @Override
    public <X, Y> int breakDownJdbcValues(final Object domainValue, final int offset, final X x, final Y y, final ModelPart.JdbcValueBiConsumer<X, Y> valueConsumer, final SharedSessionContractImplementor session) {
        return this.attribute.breakDownJdbcValues(domainValue, offset, x, y, valueConsumer, session);
    }
    
    @Override
    public <X, Y> int forEachDisassembledJdbcValue(final Object value, final int offset, final X x, final Y y, final Bindable.JdbcValuesBiConsumer<X, Y> valuesConsumer, final SharedSessionContractImplementor session) {
        return this.attribute.forEachDisassembledJdbcValue(value, offset, x, y, valuesConsumer, session);
    }
    
    @Override
    public <X, Y> int forEachJdbcValue(final Object value, final int offset, final X x, final Y y, final Bindable.JdbcValuesBiConsumer<X, Y> valuesConsumer, final SharedSessionContractImplementor session) {
        return this.attribute.forEachJdbcValue(value, offset, x, y, valuesConsumer, session);
    }
    
    @Override
    public NaturalIdLoader<?> makeLoader(final EntityMappingType entityDescriptor) {
        return new SimpleNaturalIdLoader<Object>(this, entityDescriptor);
    }
    
    @Override
    public MultiNaturalIdLoader<?> makeMultiLoader(final EntityMappingType entityDescriptor) {
        final boolean supportsSqlArrayType = MultiKeyLoadHelper.supportsSqlArrayType(this.sessionFactory.getFastSessionServices().jdbcServices.getDialect());
        if (supportsSqlArrayType && this.attribute instanceof BasicAttributeMapping) {
            return new MultiNaturalIdLoaderArrayParam<Object>(entityDescriptor);
        }
        return new MultiNaturalIdLoaderInPredicate<Object>(entityDescriptor);
    }
    
    @Override
    public TypeConfiguration getTypeConfiguration() {
        return this.typeConfiguration;
    }
    
    @Override
    public AttributeMapping asAttributeMapping() {
        return this.getAttribute();
    }
    
    @Override
    public boolean hasPartitionedSelectionMapping() {
        return this.attribute.hasPartitionedSelectionMapping();
    }
    
    @Override
    public MappingType getMappedType() {
        return this.attribute.getMappedType();
    }
}
