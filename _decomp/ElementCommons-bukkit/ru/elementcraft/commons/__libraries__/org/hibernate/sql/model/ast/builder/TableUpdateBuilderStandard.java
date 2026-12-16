// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ast.builder;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ast.TableMutation;
import ru.elementcraft.commons.__libraries__.org.hibernate.jdbc.Expectation;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.internal.TableUpdateStandard;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.internal.OptionalTableUpdate;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.internal.TableUpdateCustomSql;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.internal.TableUpdateNoSet;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ast.ColumnValueBinding;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ast.RestrictedTableMutation;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ast.MutatingTableReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.TableMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.MutationTarget;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.MutationOperation;

public class TableUpdateBuilderStandard<O extends MutationOperation> extends AbstractTableUpdateBuilder<O>
{
    private final String whereFragment;
    
    public TableUpdateBuilderStandard(final MutationTarget<?> mutationTarget, final TableMapping tableMapping, final SessionFactoryImplementor sessionFactory) {
        super(mutationTarget, tableMapping, sessionFactory);
        this.whereFragment = null;
    }
    
    public TableUpdateBuilderStandard(final MutationTarget<?> mutationTarget, final MutatingTableReference tableReference, final SessionFactoryImplementor sessionFactory) {
        this(mutationTarget, tableReference, sessionFactory, null);
    }
    
    public TableUpdateBuilderStandard(final MutationTarget<?> mutationTarget, final MutatingTableReference tableReference, final SessionFactoryImplementor sessionFactory, final String whereFragment) {
        super(mutationTarget, tableReference, sessionFactory);
        this.whereFragment = whereFragment;
    }
    
    public String getWhereFragment() {
        return this.whereFragment;
    }
    
    @Override
    public RestrictedTableMutation<O> buildMutation() {
        final List<ColumnValueBinding> valueBindings = this.combine(this.getValueBindings(), this.getKeyBindings(), this.getLobValueBindings());
        if (valueBindings.isEmpty()) {
            return (RestrictedTableMutation<O>)new TableUpdateNoSet(this.getMutatingTable(), this.getMutationTarget());
        }
        if (this.getMutatingTable().getTableMapping().getUpdateDetails().getCustomSql() != null) {
            return (RestrictedTableMutation<O>)new TableUpdateCustomSql(this.getMutatingTable(), this.getMutationTarget(), this.getSqlComment(), valueBindings, this.getKeyRestrictionBindings(), this.getOptimisticLockBindings());
        }
        if (this.getMutatingTable().getTableMapping().isOptional()) {
            return (RestrictedTableMutation<O>)new OptionalTableUpdate(this.getMutatingTable(), this.getMutationTarget(), valueBindings, this.getKeyRestrictionBindings(), this.getOptimisticLockBindings());
        }
        return (RestrictedTableMutation<O>)new TableUpdateStandard(this.getMutatingTable(), this.getMutationTarget(), this.getSqlComment(), valueBindings, this.getKeyRestrictionBindings(), this.getOptimisticLockBindings(), this.whereFragment, null, Collections.emptyList());
    }
}
