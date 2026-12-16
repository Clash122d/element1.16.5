// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping;

import java.util.Objects;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlSelection;
import java.util.function.BiConsumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResult;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResultCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableGroup;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.NavigableRole;

public interface ModelPart extends MappingModelExpressible
{
    NavigableRole getNavigableRole();
    
    String getPartName();
    
    MappingType getPartMappingType();
    
    JavaType<?> getJavaType();
    
    default boolean isVirtual() {
        return false;
    }
    
    default boolean isEntityIdentifierMapping() {
        return false;
    }
    
    boolean hasPartitionedSelectionMapping();
    
     <T> DomainResult<T> createDomainResult(final NavigablePath p0, final TableGroup p1, final String p2, final DomainResultCreationState p3);
    
    void applySqlSelections(final NavigablePath p0, final TableGroup p1, final DomainResultCreationState p2);
    
    void applySqlSelections(final NavigablePath p0, final TableGroup p1, final DomainResultCreationState p2, final BiConsumer<SqlSelection, JdbcMapping> p3);
    
    default int forEachSelectable(final SelectableConsumer consumer) {
        return this.forEachSelectable(0, consumer);
    }
    
    default int forEachSelectable(final int offset, final SelectableConsumer consumer) {
        return 0;
    }
    
    default AttributeMapping asAttributeMapping() {
        return null;
    }
    
    default EntityMappingType asEntityMappingType() {
        return null;
    }
    
    default BasicValuedModelPart asBasicValuedModelPart() {
        return null;
    }
    
    default int breakDownJdbcValues(final Object domainValue, final JdbcValueConsumer valueConsumer, final SharedSessionContractImplementor session) {
        return this.breakDownJdbcValues(domainValue, 0, null, null, (JdbcValueBiConsumer<Object, Object>)valueConsumer, session);
    }
    
     <X, Y> int breakDownJdbcValues(final Object p0, final int p1, final X p2, final Y p3, final JdbcValueBiConsumer<X, Y> p4, final SharedSessionContractImplementor p5);
    
    default int decompose(final Object domainValue, final JdbcValueConsumer valueConsumer, final SharedSessionContractImplementor session) {
        return this.decompose(domainValue, 0, null, null, (JdbcValueBiConsumer<Object, Object>)valueConsumer, session);
    }
    
    default <X, Y> int decompose(final Object domainValue, final int offset, final X x, final Y y, final JdbcValueBiConsumer<X, Y> valueConsumer, final SharedSessionContractImplementor session) {
        return this.breakDownJdbcValues(domainValue, offset, x, y, (JdbcValueBiConsumer<Object, Object>)valueConsumer, session);
    }
    
    EntityMappingType findContainingEntityMapping();
    
    default boolean areEqual(final Object one, final Object other, final SharedSessionContractImplementor session) {
        return Objects.deepEquals(one, other);
    }
    
    @FunctionalInterface
    public interface JdbcValueConsumer extends JdbcValueBiConsumer<Object, Object>
    {
        default void consume(final int valueIndex, final Object x, final Object y, final Object value, final SelectableMapping jdbcValueMapping) {
            this.consume(valueIndex, value, jdbcValueMapping);
        }
        
        void consume(final int p0, final Object p1, final SelectableMapping p2);
    }
    
    @FunctionalInterface
    public interface JdbcValueBiConsumer<X, Y>
    {
        void consume(final int p0, final X p1, final Y p2, final Object p3, final SelectableMapping p4);
    }
}
