// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.Fetchable;

public interface BasicValuedModelPart extends BasicValuedMapping, ValuedModelPart, Fetchable, SelectableMapping
{
    default MappingType getPartMappingType() {
        return this::getJavaType;
    }
    
    default int getJdbcTypeCount() {
        return 1;
    }
    
    default JdbcMapping getJdbcMapping(final int index) {
        return super.getJdbcMapping(index);
    }
    
    default JdbcMapping getSingleJdbcMapping() {
        return super.getSingleJdbcMapping();
    }
    
    default SelectableMapping getSelectable(final int columnIndex) {
        return this;
    }
    
    default int forEachSelectable(final int offset, final SelectableConsumer consumer) {
        consumer.accept(offset, this);
        return this.getJdbcTypeCount();
    }
    
    default int forEachSelectable(final SelectableConsumer consumer) {
        consumer.accept(0, this);
        return this.getJdbcTypeCount();
    }
    
    default boolean hasPartitionedSelectionMapping() {
        return this.isPartitioned();
    }
    
    default BasicValuedModelPart asBasicValuedModelPart() {
        return this;
    }
}
