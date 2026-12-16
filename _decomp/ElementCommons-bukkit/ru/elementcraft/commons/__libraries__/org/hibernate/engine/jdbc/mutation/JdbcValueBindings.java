// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.mutation;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.TableMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.mutation.group.PreparedStatementDetails;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.SelectableMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.mutation.spi.BindingGroup;
import ru.elementcraft.commons.__libraries__.org.hibernate.Incubating;

@Incubating
public interface JdbcValueBindings
{
    BindingGroup getBindingGroup(final String p0);
    
    void bindValue(final Object p0, final String p1, final String p2, final ParameterUsage p3);
    
    default void bindValue(final Object value, final SelectableMapping selectableMapping, final ParameterUsage usage) {
        this.bindValue(value, selectableMapping.getContainingTableExpression(), selectableMapping.getSelectionExpression(), usage);
    }
    
    void beforeStatement(final PreparedStatementDetails p0);
    
    void afterStatement(final TableMapping p0);
}
