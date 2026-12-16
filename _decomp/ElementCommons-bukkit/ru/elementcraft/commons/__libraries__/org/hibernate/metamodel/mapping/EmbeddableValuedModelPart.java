// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.SqlTuple;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAstCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.sql.SqmToSqlAstConverter;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.Clause;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableGroup;
import ru.elementcraft.commons.__libraries__.org.hibernate.property.access.spi.PropertyAccess;
import ru.elementcraft.commons.__libraries__.org.hibernate.cache.MutableCacheKeyBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import java.util.function.Consumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.IndexedConsumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableGroupJoinProducer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.FetchableContainer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.Fetchable;

public interface EmbeddableValuedModelPart extends ValuedModelPart, Fetchable, FetchableContainer, TableGroupJoinProducer
{
    EmbeddableMappingType getEmbeddableTypeDescriptor();
    
    default EmbeddableMappingType getMappedType() {
        return this.getEmbeddableTypeDescriptor();
    }
    
    default JavaType<?> getJavaType() {
        return this.getEmbeddableTypeDescriptor().getJavaType();
    }
    
    default ModelPart findSubPart(final String name, final EntityMappingType treatTargetType) {
        return this.getEmbeddableTypeDescriptor().findSubPart(name, treatTargetType);
    }
    
    default void forEachSubPart(final IndexedConsumer<ModelPart> consumer, final EntityMappingType treatTarget) {
        this.getEmbeddableTypeDescriptor().forEachSubPart(consumer, treatTarget);
    }
    
    default void visitSubParts(final Consumer<ModelPart> consumer, final EntityMappingType treatTargetType) {
        this.getEmbeddableTypeDescriptor().visitSubParts(consumer, treatTargetType);
    }
    
    default int getJdbcTypeCount() {
        return this.getEmbeddableTypeDescriptor().getJdbcTypeCount();
    }
    
    default JdbcMapping getJdbcMapping(final int index) {
        return this.getEmbeddableTypeDescriptor().getJdbcMapping(index);
    }
    
    default int forEachJdbcType(final int offset, final IndexedConsumer<JdbcMapping> action) {
        return this.getEmbeddableTypeDescriptor().forEachJdbcType(offset, action);
    }
    
    default <X, Y> int forEachJdbcValue(final Object value, final int offset, final X x, final Y y, final Bindable.JdbcValuesBiConsumer<X, Y> valuesConsumer, final SharedSessionContractImplementor session) {
        return this.getEmbeddableTypeDescriptor().forEachJdbcValue(value, offset, x, y, valuesConsumer, session);
    }
    
    default <X, Y> int breakDownJdbcValues(final Object domainValue, final int offset, final X x, final Y y, final ModelPart.JdbcValueBiConsumer<X, Y> valueConsumer, final SharedSessionContractImplementor session) {
        return this.getEmbeddableTypeDescriptor().breakDownJdbcValues(domainValue, offset, x, y, valueConsumer, session);
    }
    
    default <X, Y> int decompose(final Object domainValue, final int offset, final X x, final Y y, final ModelPart.JdbcValueBiConsumer<X, Y> valueConsumer, final SharedSessionContractImplementor session) {
        return this.getEmbeddableTypeDescriptor().decompose(domainValue, offset, x, y, valueConsumer, session);
    }
    
    default int getNumberOfFetchables() {
        return this.getEmbeddableTypeDescriptor().getNumberOfFetchables();
    }
    
    default Fetchable getFetchable(final int position) {
        return this.getEmbeddableTypeDescriptor().getFetchable(position);
    }
    
    default int getSelectableIndex(final String selectableName) {
        return this.getEmbeddableTypeDescriptor().getSelectableIndex(selectableName);
    }
    
    default SelectableMapping getSelectable(final int columnIndex) {
        return this.getEmbeddableTypeDescriptor().getSelectable(columnIndex);
    }
    
    default int forEachSelectable(final int offset, final SelectableConsumer consumer) {
        return this.getEmbeddableTypeDescriptor().forEachSelectable(offset, consumer);
    }
    
    default void forEachInsertable(final SelectableConsumer consumer) {
        this.getEmbeddableTypeDescriptor().forEachInsertable(0, consumer);
    }
    
    default void forEachUpdatable(final SelectableConsumer consumer) {
        this.getEmbeddableTypeDescriptor().forEachUpdatable(0, consumer);
    }
    
    default boolean hasPartitionedSelectionMapping() {
        return this.getEmbeddableTypeDescriptor().hasPartitionedSelectionMapping();
    }
    
    default <X, Y> int forEachDisassembledJdbcValue(final Object value, final int offset, final X x, final Y y, final Bindable.JdbcValuesBiConsumer<X, Y> valuesConsumer, final SharedSessionContractImplementor session) {
        return this.getEmbeddableTypeDescriptor().forEachDisassembledJdbcValue(value, offset, x, y, valuesConsumer, session);
    }
    
    default Object disassemble(final Object value, final SharedSessionContractImplementor session) {
        return this.getEmbeddableTypeDescriptor().disassemble(value, session);
    }
    
    default void addToCacheKey(final MutableCacheKeyBuilder cacheKey, final Object value, final SharedSessionContractImplementor session) {
        this.getEmbeddableTypeDescriptor().addToCacheKey(cacheKey, value, session);
    }
    
    default PropertyAccess getParentInjectionAttributePropertyAccess() {
        return null;
    }
    
    SqlTuple toSqlExpression(final TableGroup p0, final Clause p1, final SqmToSqlAstConverter p2, final SqlAstCreationState p3);
}
