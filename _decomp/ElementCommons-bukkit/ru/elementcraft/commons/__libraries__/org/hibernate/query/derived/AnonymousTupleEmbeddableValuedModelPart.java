// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.derived;

import ru.elementcraft.commons.__libraries__.org.hibernate.engine.FetchStyle;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.Bindable;
import ru.elementcraft.commons.__libraries__.org.hibernate.cache.MutableCacheKeyBuilder;
import java.util.function.BiConsumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.embeddable.internal.EmbeddableResultImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResult;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.NavigableRole;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.Fetch;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResultCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.FetchTiming;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.FetchParent;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ModelPartContainer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.StandardVirtualTableGroup;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableGroupJoin;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAliasBase;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate.Predicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstJoinType;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.ColumnReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.MappingModelExpressible;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Expression;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ValuedModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.SqlTuple;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAstCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.sql.SqmToSqlAstConverter;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.Clause;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableGroup;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.SelectableConsumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.JdbcMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.Fetchable;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.SelectableMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.AttributeMappingsList;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.AttributeMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.internal.MappingModelCreationProcess;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.SelectableMappings;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableGroupProducer;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.internal.EmbeddedAttributeMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.spi.EmbeddableRepresentationStrategy;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import java.util.function.Consumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.IndexedConsumer;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.MappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityMappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.SingularPersistentAttribute;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.collections.CollectionHelper;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.Attribute;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlSelection;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SqmExpressible;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.DomainType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ModelPart;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.FetchOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.Incubating;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EmbeddableMappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EmbeddableValuedModelPart;

@Incubating
public class AnonymousTupleEmbeddableValuedModelPart implements EmbeddableValuedModelPart, EmbeddableMappingType
{
    private static final FetchOptions FETCH_OPTIONS;
    private final Map<String, ModelPart> modelPartMap;
    private final ModelPart[] modelParts;
    private final DomainType<?> domainType;
    private final String componentName;
    private final EmbeddableValuedModelPart existingModelPartContainer;
    private final int fetchableIndex;
    
    public AnonymousTupleEmbeddableValuedModelPart(final SqmExpressible<?> sqmExpressible, final List<SqlSelection> sqlSelections, final int selectionIndex, final String selectionExpression, final Set<String> compatibleTableExpressions, final Set<Attribute<?, ?>> attributes, final DomainType<?> domainType, final String componentName, final EmbeddableValuedModelPart existingModelPartContainer, final int fetchableIndex) {
        this.modelPartMap = this.createModelParts(sqmExpressible, sqlSelections, selectionIndex, selectionExpression, compatibleTableExpressions, attributes, existingModelPartContainer);
        this.modelParts = this.modelPartMap.values().toArray(new ModelPart[0]);
        this.domainType = domainType;
        this.componentName = componentName;
        this.existingModelPartContainer = existingModelPartContainer;
        this.fetchableIndex = fetchableIndex;
    }
    
    private Map<String, ModelPart> createModelParts(final SqmExpressible<?> sqmExpressible, final List<SqlSelection> sqlSelections, final int selectionIndex, final String selectionExpression, final Set<String> compatibleTableExpressions, final Set<Attribute<?, ?>> attributes, final EmbeddableValuedModelPart modelPartContainer) {
        final Map<String, ModelPart> modelParts = (Map<String, ModelPart>)CollectionHelper.linkedMapOfSize(attributes.size());
        int index = 0;
        for (Attribute<?, ?> attribute : attributes) {
            if (!(attribute instanceof SingularPersistentAttribute)) {
                throw new IllegalArgumentException("Only embeddables without collections are supported!");
            }
            final DomainType<?> attributeType = ((SingularPersistentAttribute)attribute).getType();
            final ModelPart modelPart = AnonymousTupleTableGroupProducer.createModelPart((MappingType)this, sqmExpressible, attributeType, sqlSelections, selectionIndex, selectionExpression + "_" + attribute.getName(), attribute.getName(), modelPartContainer.findSubPart(attribute.getName(), null), compatibleTableExpressions, index++);
            modelParts.put(modelPart.getPartName(), modelPart);
        }
        return modelParts;
    }
    
    @Override
    public ModelPart findSubPart(final String name, final EntityMappingType treatTargetType) {
        return this.modelPartMap.get(name);
    }
    
    @Override
    public void forEachSubPart(final IndexedConsumer<ModelPart> consumer, final EntityMappingType treatTarget) {
        for (int i = 0; i < this.modelParts.length; ++i) {
            consumer.accept(i, this.modelParts[i]);
        }
    }
    
    @Override
    public void visitSubParts(final Consumer<ModelPart> consumer, final EntityMappingType treatTargetType) {
        for (int i = 0; i < this.modelParts.length; ++i) {
            consumer.accept(this.modelParts[i]);
        }
    }
    
    @Override
    public JavaType<?> getJavaType() {
        return this.domainType.getExpressibleJavaType();
    }
    
    @Override
    public String getPartName() {
        return this.componentName;
    }
    
    @Override
    public int getJdbcTypeCount() {
        return this.existingModelPartContainer.getJdbcTypeCount();
    }
    
    @Override
    public EmbeddableMappingType getEmbeddableTypeDescriptor() {
        return this;
    }
    
    @Override
    public EmbeddableValuedModelPart getEmbeddedValueMapping() {
        return this;
    }
    
    @Override
    public EmbeddableRepresentationStrategy getRepresentationStrategy() {
        return this.existingModelPartContainer.getEmbeddableTypeDescriptor().getRepresentationStrategy();
    }
    
    @Override
    public boolean isCreateEmptyCompositesEnabled() {
        return false;
    }
    
    @Override
    public EmbeddableMappingType createInverseMappingType(final EmbeddedAttributeMapping valueMapping, final TableGroupProducer declaringTableGroupProducer, final SelectableMappings selectableMappings, final MappingModelCreationProcess creationProcess) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public int getNumberOfAttributeMappings() {
        return this.modelParts.length;
    }
    
    @Override
    public AttributeMapping getAttributeMapping(final int position) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public AttributeMappingsList getAttributeMappings() {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public void forEachAttributeMapping(final Consumer<? super AttributeMapping> action) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public <X, Y> int decompose(final Object domainValue, final int offset, final X x, final Y y, final ModelPart.JdbcValueBiConsumer<X, Y> valueConsumer, final SharedSessionContractImplementor session) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public Object[] getValues(final Object instance) {
        return this.existingModelPartContainer.getEmbeddableTypeDescriptor().getValues(instance);
    }
    
    @Override
    public Object getValue(final Object instance, final int position) {
        return this.existingModelPartContainer.getEmbeddableTypeDescriptor().getValue(instance, position);
    }
    
    @Override
    public void setValues(final Object instance, final Object[] resolvedValues) {
        this.existingModelPartContainer.getEmbeddableTypeDescriptor().setValues(instance, resolvedValues);
    }
    
    @Override
    public void setValue(final Object instance, final int position, final Object value) {
        this.existingModelPartContainer.getEmbeddableTypeDescriptor().setValue(instance, position, value);
    }
    
    @Override
    public int getSelectableIndex(final String selectableName) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public SelectableMapping getSelectable(final int columnIndex) {
        final List<SelectableMapping> results = new ArrayList<SelectableMapping>();
        this.forEachSelectable((index, selection) -> results.add(selection));
        return results.get(columnIndex);
    }
    
    @Override
    public Fetchable getFetchable(final int position) {
        return (Fetchable)this.modelParts[position];
    }
    
    @Override
    public JdbcMapping getJdbcMapping(final int index) {
        return this.getSelectable(index).getJdbcMapping();
    }
    
    @Override
    public int forEachSelectable(final SelectableConsumer consumer) {
        return this.forEachSelectable(0, consumer);
    }
    
    @Override
    public int forEachSelectable(final int offset, final SelectableConsumer consumer) {
        int span = 0;
        for (final ModelPart mapping : this.modelParts) {
            span += mapping.forEachSelectable(offset + span, consumer);
        }
        return span;
    }
    
    @Override
    public void forEachInsertable(final int offset, final SelectableConsumer consumer) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public void forEachUpdatable(final int offset, final SelectableConsumer consumer) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public String getContainingTableExpression() {
        return "";
    }
    
    @Override
    public SqlTuple toSqlExpression(final TableGroup tableGroup, final Clause clause, final SqmToSqlAstConverter walker, final SqlAstCreationState sqlAstCreationState) {
        final List<ColumnReference> columnReferences = (List<ColumnReference>)CollectionHelper.arrayList(this.getJdbcTypeCount());
        final NavigablePath navigablePath = tableGroup.getNavigablePath().append(this.componentName);
        final TableReference tableReference = tableGroup.resolveTableReference(navigablePath, this, this.getContainingTableExpression());
        for (final ModelPart modelPart : this.modelParts) {
            modelPart.forEachSelectable((columnIndex, selection) -> {
                final Expression columnReference = sqlAstCreationState.getSqlExpressionResolver().resolveSqlExpression(tableReference, selection);
                columnReferences.add(columnReference.getColumnReference());
                return;
            });
        }
        return new SqlTuple(columnReferences, this);
    }
    
    @Override
    public JavaType<?> getMappedJavaType() {
        return this.existingModelPartContainer.getJavaType();
    }
    
    @Override
    public SqlAstJoinType getDefaultSqlAstJoinType(final TableGroup parentTableGroup) {
        return SqlAstJoinType.INNER;
    }
    
    @Override
    public boolean isSimpleJoinPredicate(final Predicate predicate) {
        return predicate == null;
    }
    
    @Override
    public TableGroupJoin createTableGroupJoin(final NavigablePath navigablePath, final TableGroup lhs, final String explicitSourceAlias, final SqlAliasBase explicitSqlAliasBase, final SqlAstJoinType requestedJoinType, final boolean fetched, final boolean addsPredicate, final SqlAstCreationState creationState) {
        final SqlAstJoinType joinType = Objects.requireNonNullElse(requestedJoinType, SqlAstJoinType.INNER);
        final TableGroup tableGroup = this.createRootTableGroupJoin(navigablePath, lhs, explicitSourceAlias, explicitSqlAliasBase, requestedJoinType, fetched, null, creationState);
        return new TableGroupJoin(navigablePath, joinType, tableGroup);
    }
    
    @Override
    public TableGroup createRootTableGroupJoin(final NavigablePath navigablePath, final TableGroup lhs, final String explicitSourceAlias, final SqlAliasBase explicitSqlAliasBase, final SqlAstJoinType sqlAstJoinType, final boolean fetched, final Consumer<Predicate> predicateConsumer, final SqlAstCreationState creationState) {
        return new StandardVirtualTableGroup(navigablePath, this, lhs, fetched);
    }
    
    @Override
    public String getSqlAliasStem() {
        return this.getPartName();
    }
    
    @Override
    public String getFetchableName() {
        return this.getPartName();
    }
    
    @Override
    public int getFetchableKey() {
        return this.fetchableIndex;
    }
    
    @Override
    public FetchOptions getMappedFetchOptions() {
        return AnonymousTupleEmbeddableValuedModelPart.FETCH_OPTIONS;
    }
    
    @Override
    public Fetch generateFetch(final FetchParent fetchParent, final NavigablePath fetchablePath, final FetchTiming fetchTiming, final boolean selected, final String resultVariable, final DomainResultCreationState creationState) {
        throw new UnsupportedOperationException("AnonymousTupleEmbeddableValuedModelPart is not fetchable");
    }
    
    @Override
    public int getNumberOfFetchables() {
        return this.modelParts.length;
    }
    
    @Override
    public NavigableRole getNavigableRole() {
        return null;
    }
    
    @Override
    public EntityMappingType findContainingEntityMapping() {
        return null;
    }
    
    @Override
    public boolean hasPartitionedSelectionMapping() {
        return false;
    }
    
    @Override
    public <T> DomainResult<T> createDomainResult(final NavigablePath navigablePath, final TableGroup tableGroup, final String resultVariable, final DomainResultCreationState creationState) {
        return new EmbeddableResultImpl<T>(navigablePath, this, resultVariable, creationState);
    }
    
    @Override
    public void applySqlSelections(final NavigablePath navigablePath, final TableGroup tableGroup, final DomainResultCreationState creationState) {
        for (final ModelPart mapping : this.modelParts) {
            mapping.applySqlSelections(navigablePath, tableGroup, creationState);
        }
    }
    
    @Override
    public void applySqlSelections(final NavigablePath navigablePath, final TableGroup tableGroup, final DomainResultCreationState creationState, final BiConsumer<SqlSelection, JdbcMapping> selectionConsumer) {
        for (final ModelPart mapping : this.modelParts) {
            mapping.applySqlSelections(navigablePath, tableGroup, creationState, selectionConsumer);
        }
    }
    
    @Override
    public <X, Y> int breakDownJdbcValues(final Object domainValue, final int offset, final X x, final Y y, final ModelPart.JdbcValueBiConsumer<X, Y> valueConsumer, final SharedSessionContractImplementor session) {
        int span = 0;
        if (domainValue == null) {
            for (final ModelPart mapping : this.modelParts) {
                span += mapping.breakDownJdbcValues(null, offset + span, x, y, valueConsumer, session);
            }
        }
        else {
            final Object[] values = (Object[])domainValue;
            assert values.length == this.modelParts.length;
            for (int i = 0; i < this.modelParts.length; ++i) {
                final Object attributeValue = values[i];
                span += this.modelParts[i].breakDownJdbcValues(attributeValue, offset + span, x, y, valueConsumer, session);
            }
        }
        return span;
    }
    
    @Override
    public Object disassemble(final Object value, final SharedSessionContractImplementor session) {
        if (value == null) {
            return null;
        }
        final Object[] values = (Object[])value;
        final Object[] result = new Object[this.modelParts.length];
        for (int i = 0; i < this.modelParts.length; ++i) {
            final Object o = values[i];
            result[i] = this.modelParts[i].disassemble(o, session);
        }
        return result;
    }
    
    @Override
    public void addToCacheKey(final MutableCacheKeyBuilder cacheKey, final Object value, final SharedSessionContractImplementor session) {
        if (value == null) {
            for (final ModelPart mapping : this.modelParts) {
                mapping.addToCacheKey(cacheKey, null, session);
            }
        }
        else {
            final Object[] values = (Object[])value;
            int i = 0;
            for (final ModelPart mapping2 : this.modelParts) {
                mapping2.addToCacheKey(cacheKey, values[i], session);
                ++i;
            }
        }
    }
    
    @Override
    public <X, Y> int forEachDisassembledJdbcValue(final Object value, final int offset, final X x, final Y y, final Bindable.JdbcValuesBiConsumer<X, Y> valuesConsumer, final SharedSessionContractImplementor session) {
        int span = 0;
        if (value == null) {
            for (final ModelPart mapping : this.modelParts) {
                span += mapping.forEachDisassembledJdbcValue(null, span + offset, x, y, valuesConsumer, session);
            }
        }
        else {
            final Object[] values = (Object[])value;
            for (int i = 0; i < this.modelParts.length; ++i) {
                span += this.modelParts[i].forEachDisassembledJdbcValue(values[i], span + offset, x, y, valuesConsumer, session);
            }
        }
        return span;
    }
    
    @Override
    public <X, Y> int forEachJdbcValue(final Object value, final int offset, final X x, final Y y, final Bindable.JdbcValuesBiConsumer<X, Y> consumer, final SharedSessionContractImplementor session) {
        int span = 0;
        if (value == null) {
            for (final ModelPart mapping : this.modelParts) {
                span += mapping.forEachJdbcValue(null, span + offset, x, y, consumer, session);
            }
        }
        else {
            final Object[] values = (Object[])value;
            for (int i = 0; i < this.modelParts.length; ++i) {
                final Object o = values[i];
                span += this.modelParts[i].forEachJdbcValue(o, span + offset, x, y, consumer, session);
            }
        }
        return span;
    }
    
    @Override
    public int forEachJdbcType(final int offset, final IndexedConsumer<JdbcMapping> action) {
        int span = 0;
        for (final ModelPart attributeMapping : this.modelParts) {
            span += attributeMapping.forEachJdbcType(span + offset, action);
        }
        return span;
    }
    
    static {
        FETCH_OPTIONS = FetchOptions.valueOf(FetchTiming.IMMEDIATE, FetchStyle.JOIN);
    }
}
