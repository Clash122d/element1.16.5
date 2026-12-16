// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.update;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstWalker;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.ColumnReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.cte.CteContainer;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.FromClause;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate.Predicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.NamedTableReference;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.AbstractUpdateOrDeleteStatement;

public class UpdateStatement extends AbstractUpdateOrDeleteStatement
{
    private final List<Assignment> assignments;
    
    public UpdateStatement(final NamedTableReference targetTable, final List<Assignment> assignments, final Predicate restriction) {
        this(null, targetTable, new FromClause(), assignments, restriction, Collections.emptyList());
    }
    
    public UpdateStatement(final NamedTableReference targetTable, final List<Assignment> assignments, final Predicate restriction, final List<ColumnReference> returningColumns) {
        this(null, targetTable, new FromClause(), assignments, restriction, returningColumns);
    }
    
    public UpdateStatement(final NamedTableReference targetTable, final FromClause fromClause, final List<Assignment> assignments, final Predicate restriction) {
        this(null, targetTable, fromClause, assignments, restriction, Collections.emptyList());
    }
    
    public UpdateStatement(final NamedTableReference targetTable, final FromClause fromClause, final List<Assignment> assignments, final Predicate restriction, final List<ColumnReference> returningColumns) {
        this(null, targetTable, fromClause, assignments, restriction, returningColumns);
    }
    
    public UpdateStatement(final CteContainer cteContainer, final NamedTableReference targetTable, final FromClause fromClause, final List<Assignment> assignments, final Predicate restriction, final List<ColumnReference> returningColumns) {
        super(cteContainer, targetTable, fromClause, restriction, returningColumns);
        this.assignments = assignments;
    }
    
    public List<Assignment> getAssignments() {
        return this.assignments;
    }
    
    @Override
    public void accept(final SqlAstWalker walker) {
        walker.visitUpdateStatement(this);
    }
}
