// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ast.builder;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ast.TableMutation;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.internal.OptionalTableUpdate;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.internal.TableUpdateNoSet;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ast.ColumnValueBinding;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ast.RestrictedTableMutation;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ast.MutatingTableReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.TableMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.MutationTarget;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.MutationOperation;

public class TableMergeBuilder<O extends MutationOperation> extends AbstractTableUpdateBuilder<O>
{
    public TableMergeBuilder(final MutationTarget<?> mutationTarget, final TableMapping tableMapping, final SessionFactoryImplementor sessionFactory) {
        super(mutationTarget, tableMapping, sessionFactory);
    }
    
    public TableMergeBuilder(final MutationTarget<?> mutationTarget, final MutatingTableReference tableReference, final SessionFactoryImplementor sessionFactory) {
        super(mutationTarget, tableReference, sessionFactory);
    }
    
    @Override
    public RestrictedTableMutation<O> buildMutation() {
        final List<ColumnValueBinding> valueBindings = this.combine(this.getValueBindings(), this.getKeyBindings(), this.getLobValueBindings());
        if (valueBindings.isEmpty()) {
            return (RestrictedTableMutation<O>)new TableUpdateNoSet(this.getMutatingTable(), this.getMutationTarget());
        }
        return (RestrictedTableMutation<O>)new OptionalTableUpdate(this.getMutatingTable(), this.getMutationTarget(), valueBindings, this.getKeyRestrictionBindings(), this.getOptimisticLockBindings());
    }
}
