// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ast.builder;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ast.TableMutation;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.internal.TableDeleteStandard;
import ru.elementcraft.commons.__libraries__.org.hibernate.jdbc.Expectation;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ast.ColumnValueParameter;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ast.ColumnValueBinding;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.internal.TableDeleteCustomSql;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ast.TableDelete;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.collection.mutation.CollectionTableMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ast.MutatingTableReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.MutationTarget;

public class CollectionRowDeleteBuilder extends TableDeleteBuilderStandard
{
    public CollectionRowDeleteBuilder(final MutationTarget<?> mutationTarget, final MutatingTableReference tableReference, final SessionFactoryImplementor sessionFactory, final String whereFragment) {
        super(mutationTarget, tableReference, sessionFactory, whereFragment);
        assert tableReference.getTableMapping() instanceof CollectionTableMapping;
    }
    
    @Override
    public TableDelete buildMutation() {
        final CollectionTableMapping tableMapping = (CollectionTableMapping)this.getMutatingTable().getTableMapping();
        if (tableMapping.getDeleteRowDetails().getCustomSql() != null) {
            return new TableDeleteCustomSql(this.getMutatingTable(), this.getMutationTarget(), this.getSqlComment(), this.getKeyRestrictionBindings(), this.getOptimisticLockBindings(), this.getParameters()) {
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
        return new TableDeleteStandard(this.getMutatingTable(), this.getMutationTarget(), this.getSqlComment(), this.getKeyRestrictionBindings(), this.getOptimisticLockBindings(), this.getParameters(), this.getWhereFragment()) {
            @Override
            public Expectation getExpectation() {
                return tableMapping.getDeleteRowDetails().getExpectation();
            }
        };
    }
}
