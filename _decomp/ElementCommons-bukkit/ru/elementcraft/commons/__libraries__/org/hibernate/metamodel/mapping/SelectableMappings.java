// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping;

public interface SelectableMappings
{
    int getJdbcTypeCount();
    
    SelectableMapping getSelectable(final int p0);
    
    int forEachSelectable(final int p0, final SelectableConsumer p1);
    
    default int forEachSelectable(final SelectableConsumer consumer) {
        return this.forEachSelectable(0, consumer);
    }
}
