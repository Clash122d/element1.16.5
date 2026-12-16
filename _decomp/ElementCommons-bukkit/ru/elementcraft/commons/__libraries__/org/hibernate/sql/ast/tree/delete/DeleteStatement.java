// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.delete;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstWalker;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.ColumnReference;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.cte.CteContainer;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.FromClause;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate.Predicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.NamedTableReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.AbstractUpdateOrDeleteStatement;

public class DeleteStatement extends AbstractUpdateOrDeleteStatement
{
    public static final String DEFAULT_ALIAS = "to_delete_";
    
    public DeleteStatement(final NamedTableReference targetTable, final Predicate restriction) {
        this(null, targetTable, new FromClause(), restriction, Collections.emptyList());
    }
    
    public DeleteStatement(final NamedTableReference targetTable, final Predicate restriction, final List<ColumnReference> returningColumns) {
        this(null, targetTable, new FromClause(), restriction, returningColumns);
    }
    
    public DeleteStatement(final NamedTableReference targetTable, final FromClause fromClause, final Predicate restriction) {
        this(null, targetTable, fromClause, restriction, Collections.emptyList());
    }
    
    public DeleteStatement(final NamedTableReference targetTable, final FromClause fromClause, final Predicate restriction, final List<ColumnReference> returningColumns) {
        this(null, targetTable, fromClause, restriction, returningColumns);
    }
    
    public DeleteStatement(final CteContainer cteContainer, final NamedTableReference targetTable, final FromClause fromClause, final Predicate restriction, final List<ColumnReference> returningColumns) {
        super(cteContainer, targetTable, fromClause, restriction, returningColumns);
    }
    
    @Override
    public void accept(final SqlAstWalker walker) {
        walker.visitDeleteStatement(this);
    }
}
