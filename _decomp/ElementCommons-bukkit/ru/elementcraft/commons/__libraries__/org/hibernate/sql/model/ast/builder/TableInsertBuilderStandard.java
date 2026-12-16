// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ast.builder;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ast.TableMutation;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.internal.TableInsertStandard;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ast.ColumnValueParameter;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.internal.TableInsertCustomSql;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ast.ColumnValueBinding;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ast.TableInsert;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ast.MutatingTableReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.TableMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.MutationTarget;

public class TableInsertBuilderStandard extends AbstractTableInsertBuilder
{
    private final boolean isCustomSql;
    
    public TableInsertBuilderStandard(final MutationTarget<?> mutationTarget, final TableMapping table, final SessionFactoryImplementor sessionFactory) {
        super(mutationTarget, table, sessionFactory);
        this.isCustomSql = (table.getInsertDetails().getCustomSql() != null);
    }
    
    public TableInsertBuilderStandard(final MutationTarget<?> mutationTarget, final MutatingTableReference tableReference, final SessionFactoryImplementor sessionFactory) {
        super(mutationTarget, tableReference, sessionFactory);
        this.isCustomSql = (tableReference.getTableMapping().getInsertDetails().getCustomSql() != null);
    }
    
    @Override
    public TableInsert buildMutation() {
        if (this.isCustomSql) {
            return new TableInsertCustomSql(this.getMutatingTable(), this.getMutationTarget(), this.combine(this.getValueBindingList(), this.getKeyBindingList(), this.getLobValueBindingList()), this.getParameters());
        }
        return new TableInsertStandard(this.getMutatingTable(), this.getMutationTarget(), this.combine(this.getValueBindingList(), this.getKeyBindingList(), this.getLobValueBindingList()), Collections.emptyList(), this.getParameters());
    }
}
