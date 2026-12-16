// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping;

public interface ValuedModelPart extends ModelPart, ValueMapping, SelectableMappings
{
    String getContainingTableExpression();
    
    default int getJdbcTypeCount() {
        return super.getJdbcTypeCount();
    }
    
    default JdbcMapping getSingleJdbcMapping() {
        return super.getSingleJdbcMapping();
    }
    
    default int forEachSelectable(final int offset, final SelectableConsumer consumer) {
        return super.forEachSelectable(offset, consumer);
    }
    
    default int forEachSelectable(final SelectableConsumer consumer) {
        return super.forEachSelectable(consumer);
    }
    
    default void forEachInsertable(final SelectableConsumer consumer) {
        super.forEachSelectable((selectionIndex, selectableMapping) -> {
            if (selectableMapping.isInsertable() && !selectableMapping.isFormula()) {
                consumer.accept(selectionIndex, selectableMapping);
            }
        });
    }
    
    default void forEachNonFormula(final SelectableConsumer consumer) {
        super.forEachSelectable((selectionIndex, selectableMapping) -> {
            if (!selectableMapping.isFormula()) {
                consumer.accept(selectionIndex, selectableMapping);
            }
        });
    }
    
    default void forEachUpdatable(final SelectableConsumer consumer) {
        super.forEachSelectable((selectionIndex, selectableMapping) -> {
            if (selectableMapping.isUpdateable() && !selectableMapping.isFormula()) {
                consumer.accept(selectionIndex, selectableMapping);
            }
        });
    }
}
