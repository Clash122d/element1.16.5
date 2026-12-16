// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping;

import ru.elementcraft.commons.__libraries__.org.hibernate.cache.MutableCacheKeyBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlSelection;
import java.util.function.BiConsumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResult;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResultCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableGroup;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;
import java.util.function.Consumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.IndexedConsumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.FetchableContainer;

public interface EntityValuedModelPart extends FetchableContainer
{
    EntityMappingType getEntityMappingType();
    
    default ModelPart findSubPart(final String name) {
        return this.getEntityMappingType().findSubPart(name, null);
    }
    
    default void forEachSubPart(final IndexedConsumer<ModelPart> consumer, final EntityMappingType treatTarget) {
        this.getEntityMappingType().forEachSubPart(consumer, treatTarget);
    }
    
    default ModelPart findSubPart(final String name, final EntityMappingType targetType) {
        return this.getEntityMappingType().findSubPart(name, targetType);
    }
    
    default void visitSubParts(final Consumer<ModelPart> consumer, final EntityMappingType targetType) {
        this.getEntityMappingType().visitSubParts(consumer, targetType);
    }
    
    default <T> DomainResult<T> createDomainResult(final NavigablePath navigablePath, final TableGroup tableGroup, final String resultVariable, final DomainResultCreationState creationState) {
        return this.getEntityMappingType().createDomainResult(navigablePath, tableGroup, resultVariable, creationState);
    }
    
    default void applySqlSelections(final NavigablePath navigablePath, final TableGroup tableGroup, final DomainResultCreationState creationState) {
        this.getEntityMappingType().applySqlSelections(navigablePath, tableGroup, creationState);
    }
    
    default void applySqlSelections(final NavigablePath navigablePath, final TableGroup tableGroup, final DomainResultCreationState creationState, final BiConsumer<SqlSelection, JdbcMapping> selectionConsumer) {
        this.getEntityMappingType().applySqlSelections(navigablePath, tableGroup, creationState, selectionConsumer);
    }
    
    default int getJdbcTypeCount() {
        return this.getEntityMappingType().getJdbcTypeCount();
    }
    
    default int forEachJdbcType(final int offset, final IndexedConsumer<JdbcMapping> action) {
        return this.getEntityMappingType().forEachJdbcType(offset, action);
    }
    
    default Object disassemble(final Object value, final SharedSessionContractImplementor session) {
        return this.getEntityMappingType().disassemble(value, session);
    }
    
    default void addToCacheKey(final MutableCacheKeyBuilder cacheKey, final Object value, final SharedSessionContractImplementor session) {
        this.getEntityMappingType().addToCacheKey(cacheKey, value, session);
    }
    
    default <X, Y> int forEachDisassembledJdbcValue(final Object value, final int offset, final X x, final Y y, final Bindable.JdbcValuesBiConsumer<X, Y> valuesConsumer, final SharedSessionContractImplementor session) {
        return this.getEntityMappingType().forEachDisassembledJdbcValue(value, offset, x, y, valuesConsumer, session);
    }
    
    default <X, Y> int forEachJdbcValue(final Object value, final int offset, final X x, final Y y, final Bindable.JdbcValuesBiConsumer<X, Y> consumer, final SharedSessionContractImplementor session) {
        return this.getEntityMappingType().forEachJdbcValue(value, offset, x, y, consumer, session);
    }
}
