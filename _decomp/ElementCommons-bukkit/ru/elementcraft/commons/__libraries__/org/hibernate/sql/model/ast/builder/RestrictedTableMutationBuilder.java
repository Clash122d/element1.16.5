// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ast.builder;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ast.ColumnValueBindingList;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.JdbcMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.SelectableMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.SelectableMappings;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ast.RestrictedTableMutation;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.MutationOperation;

public interface RestrictedTableMutationBuilder<O extends MutationOperation, M extends RestrictedTableMutation<O>> extends TableMutationBuilder<M>
{
    default void addKeyRestrictions(final SelectableMappings selectableMappings) {
        for (int jdbcTypeCount = selectableMappings.getJdbcTypeCount(), i = 0; i < jdbcTypeCount; ++i) {
            this.addKeyRestriction(selectableMappings.getSelectable(i));
        }
    }
    
    default void addKeyRestrictionsLeniently(final SelectableMappings selectableMappings) {
        for (int jdbcTypeCount = selectableMappings.getJdbcTypeCount(), i = 0; i < jdbcTypeCount; ++i) {
            this.addKeyRestrictionLeniently(selectableMappings.getSelectable(i));
        }
    }
    
    default void addOptimisticLockRestrictions(final SelectableMappings selectableMappings) {
        for (int jdbcTypeCount = selectableMappings.getJdbcTypeCount(), i = 0; i < jdbcTypeCount; ++i) {
            this.addOptimisticLockRestriction(selectableMappings.getSelectable(i));
        }
    }
    
    default void addKeyRestriction(final SelectableMapping selectableMapping) {
        if (selectableMapping.isNullable()) {
            return;
        }
        this.addKeyRestrictionLeniently(selectableMapping);
    }
    
    default void addKeyRestrictionLeniently(final SelectableMapping selectableMapping) {
        if (selectableMapping.isFormula()) {
            return;
        }
        this.addKeyRestriction(selectableMapping.getSelectionExpression(), selectableMapping.getWriteExpression(), selectableMapping.getJdbcMapping());
    }
    
    void addKeyRestriction(final String p0, final String p1, final JdbcMapping p2);
    
    void addNullOptimisticLockRestriction(final SelectableMapping p0);
    
    default void addOptimisticLockRestriction(final SelectableMapping selectableMapping) {
        this.addOptimisticLockRestriction(selectableMapping.getSelectionExpression(), selectableMapping.getWriteExpression(), selectableMapping.getJdbcMapping());
    }
    
    void addOptimisticLockRestriction(final String p0, final String p1, final JdbcMapping p2);
    
    void addLiteralRestriction(final String p0, final String p1, final JdbcMapping p2);
    
    ColumnValueBindingList getKeyRestrictionBindings();
    
    ColumnValueBindingList getOptimisticLockBindings();
    
    void setWhere(final String p0);
    
    void addWhereFragment(final String p0);
}
