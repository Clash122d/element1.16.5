// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.generator.values.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ast.TableMutation;
import ru.elementcraft.commons.__libraries__.org.hibernate.jdbc.Expectation;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.internal.TableUpdateStandard;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ast.ColumnValueBinding;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ast.RestrictedTableMutation;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.MutationTarget;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ast.MutatingTableReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.EntityPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.ColumnReference;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ast.builder.AbstractTableUpdateBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.MutationOperation;

public class TableUpdateReturningBuilder<O extends MutationOperation> extends AbstractTableUpdateBuilder<O>
{
    final List<ColumnReference> generatedColumns;
    
    public TableUpdateReturningBuilder(final EntityPersister mutationTarget, final MutatingTableReference tableReference, final List<ColumnReference> generatedColumns, final SessionFactoryImplementor sessionFactory) {
        super(mutationTarget, tableReference, sessionFactory);
        this.generatedColumns = generatedColumns;
    }
    
    @Override
    protected EntityPersister getMutationTarget() {
        return (EntityPersister)super.getMutationTarget();
    }
    
    @Override
    public RestrictedTableMutation<O> buildMutation() {
        return (RestrictedTableMutation<O>)new TableUpdateStandard(this.getMutatingTable(), this.getMutationTarget(), this.getSqlComment(), this.combine(this.getValueBindings(), this.getKeyBindings(), this.getLobValueBindings()), this.getKeyRestrictionBindings(), this.getOptimisticLockBindings(), null, null, this.generatedColumns);
    }
}
