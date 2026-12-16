// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ast.builder;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ast.TableMutation;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.ColumnReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.internal.TableUpdateStandard;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.org.hibernate.jdbc.Expectation;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.internal.TableUpdateCustomSql;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ast.ColumnValueBinding;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ast.RestrictedTableMutation;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.collection.mutation.CollectionTableMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ast.MutatingTableReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.MutationTarget;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.MutationOperation;

public class CollectionRowDeleteByUpdateSetNullBuilder<O extends MutationOperation> extends TableUpdateBuilderStandard<O>
{
    public CollectionRowDeleteByUpdateSetNullBuilder(final MutationTarget<?> mutationTarget, final MutatingTableReference tableReference, final SessionFactoryImplementor sessionFactory, final String whereFragment) {
        super(mutationTarget, tableReference, sessionFactory, whereFragment);
        assert tableReference.getTableMapping() instanceof CollectionTableMapping;
    }
    
    @Override
    public RestrictedTableMutation<O> buildMutation() {
        final CollectionTableMapping tableMapping = (CollectionTableMapping)this.getMutatingTable().getTableMapping();
        final List<ColumnValueBinding> valueBindings = this.combine(this.getValueBindings(), this.getKeyBindings(), this.getLobValueBindings());
        if (tableMapping.getDeleteRowDetails().getCustomSql() != null) {
            return (RestrictedTableMutation<O>)new TableUpdateCustomSql(this.getMutatingTable(), this.getMutationTarget(), this.getSqlComment(), valueBindings, this.getKeyRestrictionBindings(), this.getOptimisticLockBindings()) {
                @Override
                public String getCustomSql() {
                    return tableMapping.getDeleteRowDetails().getCustomSql();
                }
                
                @Override
                public boolean isCallable() {
                    return tableMapping.getDeleteRowDetails().isCallable();
                }
                
                @Override
                public Expectation getExpectation() {
                    return tableMapping.getDeleteRowDetails().getExpectation();
                }
            };
        }
        return (RestrictedTableMutation<O>)new TableUpdateStandard(this.getMutatingTable(), this.getMutationTarget(), this.getSqlComment(), valueBindings, this.getKeyRestrictionBindings(), this.getOptimisticLockBindings(), this.getWhereFragment(), null, Collections.emptyList()) {
            @Override
            public Expectation getExpectation() {
                return tableMapping.getDeleteRowDetails().getExpectation();
            }
        };
    }
}
