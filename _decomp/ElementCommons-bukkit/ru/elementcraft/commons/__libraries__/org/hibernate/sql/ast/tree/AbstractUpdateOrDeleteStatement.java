// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.ColumnReference;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.cte.CteContainer;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.NamedTableReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate.Predicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.FromClause;

public abstract class AbstractUpdateOrDeleteStatement extends AbstractMutationStatement
{
    private final FromClause fromClause;
    private final Predicate restriction;
    
    public AbstractUpdateOrDeleteStatement(final NamedTableReference targetTable, final FromClause fromClause, final Predicate restriction) {
        this(null, targetTable, fromClause, restriction, Collections.emptyList());
    }
    
    public AbstractUpdateOrDeleteStatement(final NamedTableReference targetTable, final FromClause fromClause, final Predicate restriction, final List<ColumnReference> returningColumns) {
        this(null, targetTable, fromClause, restriction, returningColumns);
    }
    
    public AbstractUpdateOrDeleteStatement(final CteContainer cteContainer, final NamedTableReference targetTable, final FromClause fromClause, final Predicate restriction, final List<ColumnReference> returningColumns) {
        super(cteContainer, targetTable, returningColumns);
        this.fromClause = fromClause;
        this.restriction = restriction;
    }
    
    public FromClause getFromClause() {
        return this.fromClause;
    }
    
    public Predicate getRestriction() {
        return this.restriction;
    }
}
