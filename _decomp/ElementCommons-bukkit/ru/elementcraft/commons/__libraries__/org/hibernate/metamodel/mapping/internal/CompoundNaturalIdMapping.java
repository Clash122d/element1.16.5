// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.jdbc.spi.RowProcessingState;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.Fetch;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.Initializer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResultAssembler;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.AssemblerCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.InitializerParent;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.internal.ImmutableFetchList;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.FetchParent;
import java.util.function.Consumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.Fetchable;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.Bindable;
import ru.elementcraft.commons.__libraries__.org.hibernate.cache.MutableCacheKeyBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.IndexedConsumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.SelectableConsumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlSelection;
import java.util.function.BiConsumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResult;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResultCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableGroup;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.AttributeMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.loader.ast.internal.MultiNaturalIdLoaderInPredicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.loader.ast.spi.MultiNaturalIdLoader;
import ru.elementcraft.commons.__libraries__.org.hibernate.loader.ast.internal.CompoundNaturalIdLoader;
import ru.elementcraft.commons.__libraries__.org.hibernate.loader.ast.spi.NaturalIdLoader;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.EntityPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.PersistenceContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.UnsupportedMappingException;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.AttributeMetadata;
import java.util.Iterator;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityMappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.JdbcMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.SingularAttributeMapping;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.FetchableContainer;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.MappingType;

public class CompoundNaturalIdMapping extends AbstractNaturalIdMapping implements MappingType, FetchableContainer
{
    private final List<SingularAttributeMapping> attributes;
    private List<JdbcMapping> jdbcMappings;
    private final int maxFetchableKeyIndex;
    
    public CompoundNaturalIdMapping(final EntityMappingType declaringType, final List<SingularAttributeMapping> attributes, final MappingModelCreationProcess creationProcess) {
        super(declaringType, isMutable(attributes));
        this.attributes = attributes;
        int maxIndex = 0;
        final Iterator<SingularAttributeMapping> iterator = attributes.iterator();
        SingularAttributeMapping attribute = null;
        while (iterator.hasNext()) {
            attribute = iterator.next();
            if (attribute.getFetchableKey() > maxIndex) {
                maxIndex = attribute.getFetchableKey();
            }
        }
        this.maxFetchableKeyIndex = maxIndex + 1;
        creationProcess.registerInitializationCallback("Determine compound natural-id JDBC mappings ( " + declaringType.getEntityName(), () -> {
            final List<JdbcMapping> jdbcMappings = new ArrayList<JdbcMapping>();
            attributes.forEach(attribute -> attribute.forEachJdbcType((index, jdbcMapping) -> jdbcMappings.add(jdbcMapping)));
            this.jdbcMappings = jdbcMappings;
            return true;
        });
    }
    
    private static boolean isMutable(final List<SingularAttributeMapping> attributes) {
        for (int i = 0; i < attributes.size(); ++i) {
            final SingularAttributeMapping attributeMapping = attributes.get(i);
            final AttributeMetadata metadata = attributeMapping.getAttributeMetadata();
            if (metadata.isUpdatable()) {
                return true;
            }
        }
        return false;
    }
    
    @Override
    public Object[] extractNaturalIdFromEntityState(final Object[] state) {
        if (state == null) {
            return null;
        }
        if (state.length == this.attributes.size()) {
            return state;
        }
        final Object[] values = new Object[this.attributes.size()];
        for (int i = 0; i <= this.attributes.size() - 1; ++i) {
            final SingularAttributeMapping attributeMapping = this.attributes.get(i);
            values[i] = state[attributeMapping.getStateArrayPosition()];
        }
        return values;
    }
    
    @Override
    public Object[] extractNaturalIdFromEntity(final Object entity) {
        final Object[] values = new Object[this.attributes.size()];
        for (int i = 0; i < this.attributes.size(); ++i) {
            values[i] = this.attributes.get(i).getPropertyAccess().getGetter().get(entity);
        }
        return values;
    }
    
    @Override
    public Object[] normalizeInput(final Object incoming) {
        if (incoming instanceof Object[]) {
            return (Object[])incoming;
        }
        if (incoming instanceof Map) {
            final Map valueMap = (Map)incoming;
            final List<SingularAttributeMapping> attributes = this.getNaturalIdAttributes();
            final Object[] values = new Object[attributes.size()];
            for (int i = 0; i < attributes.size(); ++i) {
                values[i] = valueMap.get(attributes.get(i).getAttributeName());
            }
            return values;
        }
        throw new UnsupportedMappingException("Do not know how to normalize compound natural-id value : " + incoming);
    }
    
    @Override
    public void validateInternalForm(final Object naturalIdValue) {
        if (naturalIdValue == null) {
            return;
        }
        if (!(naturalIdValue instanceof Object[])) {
            throw new IllegalArgumentException("Natural-id value [" + naturalIdValue + "] was not an array as expected");
        }
        final Object[] values = (Object[])naturalIdValue;
        if (values.length != this.attributes.size()) {
            throw new IllegalArgumentException("Natural-id value [" + naturalIdValue + "] did not contain the expected number of elements [" + this.attributes.size());
        }
    }
    
    @Override
    public int calculateHashCode(final Object value) {
        if (value == null) {
            return 0;
        }
        final Object[] values = (Object[])value;
        int hashcode = 0;
        for (int i = 0; i < this.attributes.size(); ++i) {
            final Object o = values[i];
            if (o != null) {
                hashcode = 27 * hashcode + this.attributes.get(i).getExpressibleJavaType().extractHashCode(o);
            }
        }
        return hashcode;
    }
    
    @Override
    public void verifyFlushState(final Object id, final Object[] currentState, final Object[] loadedState, final SharedSessionContractImplementor session) {
        if (this.isMutable()) {
            return;
        }
        final PersistenceContext persistenceContext = session.getPersistenceContextInternal();
        final EntityPersister persister = this.getDeclaringType().getEntityPersister();
        final Object[] naturalId = this.extractNaturalIdFromEntityState(currentState);
        final Object snapshot = (loadedState == null) ? persistenceContext.getNaturalIdSnapshot(id, persister) : persister.getNaturalIdMapping().extractNaturalIdFromEntityState(loadedState);
        final Object[] previousNaturalId = (Object[])snapshot;
        assert naturalId.length == this.getNaturalIdAttributes().size();
        assert previousNaturalId.length == naturalId.length;
        for (int i = 0; i < this.getNaturalIdAttributes().size(); ++i) {
            final SingularAttributeMapping attributeMapping = this.getNaturalIdAttributes().get(i);
            final boolean updatable = attributeMapping.getAttributeMetadata().isUpdatable();
            if (!updatable) {
                final Object currentValue = naturalId[i];
                final Object previousValue = previousNaturalId[i];
                if (!attributeMapping.areEqual(currentValue, previousValue, session)) {
                    throw new HibernateException(String.format("An immutable attribute [%s] within compound natural identifier of entity %s was altered from `%s` to `%s`", attributeMapping.getAttributeName(), persister.getEntityName(), previousValue, currentValue));
                }
            }
        }
    }
    
    @Override
    public boolean areEqual(final Object one, final Object other, final SharedSessionContractImplementor session) {
        final Object[] one2 = (Object[])one;
        final Object[] other2 = (Object[])other;
        final List<SingularAttributeMapping> naturalIdAttributes = this.getNaturalIdAttributes();
        for (int i = 0; i < naturalIdAttributes.size(); ++i) {
            if (!naturalIdAttributes.get(i).areEqual(one2[i], other2[i], session)) {
                return false;
            }
        }
        return true;
    }
    
    @Override
    public List<SingularAttributeMapping> getNaturalIdAttributes() {
        return this.attributes;
    }
    
    @Override
    public NaturalIdLoader<?> makeLoader(final EntityMappingType entityDescriptor) {
        return new CompoundNaturalIdLoader<Object>(this, entityDescriptor);
    }
    
    @Override
    public MultiNaturalIdLoader<?> makeMultiLoader(final EntityMappingType entityDescriptor) {
        return new MultiNaturalIdLoaderInPredicate<Object>(entityDescriptor);
    }
    
    @Override
    public MappingType getPartMappingType() {
        return this;
    }
    
    @Override
    public JavaType<?> getJavaType() {
        return this.getDeclaringType().getJavaType();
    }
    
    @Override
    public JavaType<?> getMappedJavaType() {
        return this.getJavaType();
    }
    
    @Override
    public boolean hasPartitionedSelectionMapping() {
        for (final AttributeMapping attributeMapping : this.attributes) {
            if (attributeMapping.hasPartitionedSelectionMapping()) {
                return true;
            }
        }
        return false;
    }
    
    @Override
    public <T> DomainResult<T> createDomainResult(final NavigablePath navigablePath, final TableGroup tableGroup, final String resultVariable, final DomainResultCreationState creationState) {
        assert navigablePath.getLocalName().equals("{natural-id}");
        final SessionFactoryImplementor sessionFactory = creationState.getSqlAstCreationState().getCreationContext().getSessionFactory();
        final JavaType<Object[]> jtd = sessionFactory.getTypeConfiguration().getJavaTypeRegistry().getDescriptor(Object[].class);
        creationState.getSqlAstCreationState().getFromClauseAccess().resolveTableGroup(navigablePath, np -> tableGroup);
        return (DomainResult<T>)new DomainResultImpl(navigablePath, this, jtd, resultVariable, creationState);
    }
    
    @Override
    public void applySqlSelections(final NavigablePath navigablePath, final TableGroup tableGroup, final DomainResultCreationState creationState) {
        for (int i = 0; i < this.attributes.size(); ++i) {
            this.attributes.get(i).applySqlSelections(navigablePath, tableGroup, creationState);
        }
    }
    
    @Override
    public void applySqlSelections(final NavigablePath navigablePath, final TableGroup tableGroup, final DomainResultCreationState creationState, final BiConsumer<SqlSelection, JdbcMapping> selectionConsumer) {
        for (int i = 0; i < this.attributes.size(); ++i) {
            this.attributes.get(i).applySqlSelections(navigablePath, tableGroup, creationState, selectionConsumer);
        }
    }
    
    @Override
    public <X, Y> int breakDownJdbcValues(final Object domainValue, final int offset, final X x, final Y y, final ModelPart.JdbcValueBiConsumer<X, Y> valueConsumer, final SharedSessionContractImplementor session) {
        int span = 0;
        if (domainValue == null) {
            for (int i = 0; i < this.attributes.size(); ++i) {
                span += this.attributes.get(i).breakDownJdbcValues(null, offset + span, x, y, valueConsumer, session);
            }
        }
        else {
            assert domainValue instanceof Object[];
            final Object[] values = (Object[])domainValue;
            assert values.length == this.attributes.size();
            for (int j = 0; j < this.attributes.size(); ++j) {
                span += this.attributes.get(j).breakDownJdbcValues(values[j], offset + span, x, y, valueConsumer, session);
            }
        }
        return span;
    }
    
    @Override
    public int forEachSelectable(final int offset, final SelectableConsumer consumer) {
        int span = 0;
        for (int i = 0; i < this.attributes.size(); ++i) {
            span += this.attributes.get(i).forEachSelectable(span + offset, consumer);
        }
        return span;
    }
    
    @Override
    public int getJdbcTypeCount() {
        return this.jdbcMappings.size();
    }
    
    @Override
    public JdbcMapping getJdbcMapping(final int index) {
        return this.jdbcMappings.get(index);
    }
    
    @Override
    public int forEachJdbcType(final int offset, final IndexedConsumer<JdbcMapping> action) {
        int span;
        for (span = 0; span < this.jdbcMappings.size(); ++span) {
            action.accept(span + offset, this.jdbcMappings.get(span));
        }
        return span;
    }
    
    @Override
    public Object disassemble(final Object value, final SharedSessionContractImplementor session) {
        if (value == null) {
            return null;
        }
        assert value instanceof Object[];
        final Object[] incoming = (Object[])value;
        assert incoming.length == this.attributes.size();
        final Object[] outgoing = new Object[incoming.length];
        for (int i = 0; i < this.attributes.size(); ++i) {
            final SingularAttributeMapping attribute = this.attributes.get(i);
            outgoing[i] = attribute.disassemble(incoming[i], session);
        }
        return outgoing;
    }
    
    @Override
    public void addToCacheKey(final MutableCacheKeyBuilder cacheKey, final Object value, final SharedSessionContractImplementor session) {
        if (value == null) {
            for (int i = 0; i < this.attributes.size(); ++i) {
                this.attributes.get(i).addToCacheKey(cacheKey, null, session);
            }
        }
        else {
            assert value instanceof Object[];
            final Object[] values = (Object[])value;
            assert values.length == this.attributes.size();
            for (int j = 0; j < this.attributes.size(); ++j) {
                this.attributes.get(j).addToCacheKey(cacheKey, values[j], session);
            }
        }
    }
    
    @Override
    public <X, Y> int forEachDisassembledJdbcValue(final Object value, final int offset, final X x, final Y y, final Bindable.JdbcValuesBiConsumer<X, Y> valuesConsumer, final SharedSessionContractImplementor session) {
        int span = 0;
        if (value == null) {
            for (int i = 0; i < this.attributes.size(); ++i) {
                final SingularAttributeMapping attribute = this.attributes.get(i);
                span += attribute.forEachDisassembledJdbcValue(null, span + offset, x, y, valuesConsumer, session);
            }
        }
        else {
            assert value instanceof Object[];
            final Object[] incoming = (Object[])value;
            assert incoming.length == this.attributes.size();
            for (int j = 0; j < this.attributes.size(); ++j) {
                final SingularAttributeMapping attribute2 = this.attributes.get(j);
                span += attribute2.forEachDisassembledJdbcValue(incoming[j], span + offset, x, y, valuesConsumer, session);
            }
        }
        return span;
    }
    
    @Override
    public <X, Y> int forEachJdbcValue(final Object value, final int offset, final X x, final Y y, final Bindable.JdbcValuesBiConsumer<X, Y> valuesConsumer, final SharedSessionContractImplementor session) {
        int span = 0;
        if (value == null) {
            for (int i = 0; i < this.attributes.size(); ++i) {
                final SingularAttributeMapping attribute = this.attributes.get(i);
                span += attribute.forEachJdbcValue(null, span + offset, x, y, valuesConsumer, session);
            }
        }
        else {
            assert value instanceof Object[];
            final Object[] incoming = (Object[])value;
            assert incoming.length == this.attributes.size();
            for (int j = 0; j < this.attributes.size(); ++j) {
                final SingularAttributeMapping attribute2 = this.attributes.get(j);
                span += attribute2.forEachJdbcValue(incoming[j], span + offset, x, y, valuesConsumer, session);
            }
        }
        return span;
    }
    
    @Override
    public int getNumberOfFetchables() {
        return this.attributes.size();
    }
    
    @Override
    public Fetchable getFetchable(final int position) {
        return this.attributes.get(position);
    }
    
    @Override
    public ModelPart findSubPart(final String name, final EntityMappingType treatTargetType) {
        for (int i = 0; i < this.attributes.size(); ++i) {
            if (name.equals(this.attributes.get(i).getAttributeName())) {
                return this.attributes.get(i);
            }
        }
        return null;
    }
    
    @Override
    public void forEachSubPart(final IndexedConsumer<ModelPart> consumer, final EntityMappingType treatTarget) {
        for (int i = 0; i < this.attributes.size(); ++i) {
            consumer.accept(i, this.attributes.get(i));
        }
    }
    
    @Override
    public void visitSubParts(final Consumer<ModelPart> consumer, final EntityMappingType treatTargetType) {
        this.attributes.forEach(consumer);
    }
    
    @Override
    public int getNumberOfFetchableKeys() {
        return this.maxFetchableKeyIndex;
    }
    
    public static class DomainResultImpl implements DomainResult<Object[]>, FetchParent
    {
        private final NavigablePath navigablePath;
        private final CompoundNaturalIdMapping naturalIdMapping;
        private final JavaType<Object[]> arrayJtd;
        private final ImmutableFetchList fetches;
        private final boolean hasJoinFetches;
        private final boolean containsCollectionFetches;
        private final String resultVariable;
        
        public DomainResultImpl(final NavigablePath navigablePath, final CompoundNaturalIdMapping naturalIdMapping, final JavaType<Object[]> arrayJtd, final String resultVariable, final DomainResultCreationState creationState) {
            this.navigablePath = navigablePath;
            this.naturalIdMapping = naturalIdMapping;
            this.arrayJtd = arrayJtd;
            this.resultVariable = resultVariable;
            this.fetches = creationState.visitFetches(this);
            this.hasJoinFetches = this.fetches.hasJoinFetches();
            this.containsCollectionFetches = this.fetches.containsCollectionFetches();
        }
        
        @Override
        public String getResultVariable() {
            return this.resultVariable;
        }
        
        @Override
        public DomainResultAssembler<Object[]> createResultAssembler(final InitializerParent<?> parent, final AssemblerCreationState creationState) {
            return new AssemblerImpl(this.fetches, this.navigablePath, this.naturalIdMapping, this.arrayJtd, creationState);
        }
        
        @Override
        public JavaType<Object[]> getResultJavaType() {
            return this.arrayJtd;
        }
        
        @Override
        public Initializer<?> createInitializer(final InitializerParent<?> parent, final AssemblerCreationState creationState) {
            throw new UnsupportedOperationException("Compound natural id mappings should not use an initializer");
        }
        
        @Override
        public FetchableContainer getReferencedMappingContainer() {
            return this.getReferencedMappingType();
        }
        
        @Override
        public FetchableContainer getReferencedMappingType() {
            return this.naturalIdMapping;
        }
        
        @Override
        public NavigablePath getNavigablePath() {
            return this.navigablePath;
        }
        
        @Override
        public ImmutableFetchList getFetches() {
            return this.fetches;
        }
        
        @Override
        public Fetch findFetch(final Fetchable fetchable) {
            assert fetchable != null;
            return this.fetches.get(fetchable);
        }
        
        @Override
        public boolean hasJoinFetches() {
            return this.hasJoinFetches;
        }
        
        @Override
        public boolean containsCollectionFetches() {
            return this.containsCollectionFetches;
        }
    }
    
    private static class AssemblerImpl implements DomainResultAssembler<Object[]>
    {
        private final JavaType<Object[]> jtd;
        private final DomainResultAssembler<?>[] subAssemblers;
        
        private AssemblerImpl(final ImmutableFetchList fetches, final NavigablePath navigablePath, final CompoundNaturalIdMapping naturalIdMapping, final JavaType<Object[]> jtd, final AssemblerCreationState creationState) {
            this.jtd = jtd;
            this.subAssemblers = new DomainResultAssembler[fetches.size()];
            int i = 0;
            for (final Fetch fetch : fetches) {
                this.subAssemblers[i++] = fetch.createAssembler(null, creationState);
            }
        }
        
        private AssemblerImpl(final JavaType<Object[]> jtd, final DomainResultAssembler<?>[] subAssemblers) {
            this.jtd = jtd;
            this.subAssemblers = subAssemblers;
        }
        
        @Override
        public Object[] assemble(final RowProcessingState rowProcessingState) {
            final Object[] result = new Object[this.subAssemblers.length];
            for (int i = 0; i < this.subAssemblers.length; ++i) {
                result[i] = this.subAssemblers[i].assemble(rowProcessingState);
            }
            return result;
        }
        
        @Override
        public void resolveState(final RowProcessingState rowProcessingState) {
            for (final DomainResultAssembler<?> subAssembler : this.subAssemblers) {
                subAssembler.resolveState(rowProcessingState);
            }
        }
        
        @Override
        public <X> void forEachResultAssembler(final BiConsumer<Initializer<?>, X> consumer, final X arg) {
            for (final DomainResultAssembler<?> subAssembler : this.subAssemblers) {
                final Initializer<?> initializer = subAssembler.getInitializer();
                if (initializer != null) {
                    consumer.accept(initializer, arg);
                }
            }
        }
        
        @Override
        public JavaType<Object[]> getAssembledJavaType() {
            return this.jtd;
        }
    }
}
