// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ast;

import java.util.Collection;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.ColumnReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.SelectableMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.mutation.ParameterUsage;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.Internal;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.SelectableConsumer;
import java.util.ArrayList;

@Internal
public class ColumnValueParameterList extends ArrayList<ColumnValueParameter> implements SelectableConsumer
{
    private final TableReference tableReference;
    private final ParameterUsage parameterUsage;
    
    public ColumnValueParameterList(final TableReference tableReference, final ParameterUsage parameterUsage, final int jdbcTypeCount) {
        super(jdbcTypeCount);
        this.tableReference = tableReference;
        this.parameterUsage = parameterUsage;
    }
    
    @Override
    public Object clone() {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public void accept(final int selectionIndex, final SelectableMapping selectableMapping) {
        this.add(new ColumnValueParameter(new ColumnReference(this.tableReference, selectableMapping), this.parameterUsage));
    }
    
    public void apply(final Object parameterRef) {
        if (parameterRef instanceof ColumnValueParameterList) {
            this.addAll((Collection<? extends ColumnValueParameter>)parameterRef);
        }
        else {
            this.add((ColumnValueParameter)parameterRef);
        }
    }
}
