// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.insert;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstWalker;
import java.util.Collection;
import java.util.function.BiConsumer;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.cte.CteContainer;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.NamedTableReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.select.QueryPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.ColumnReference;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.AbstractMutationStatement;

public class InsertSelectStatement extends AbstractMutationStatement implements InsertStatement
{
    public static final String DEFAULT_ALIAS = "to_insert_";
    private List<ColumnReference> targetColumnReferences;
    private QueryPart sourceSelectStatement;
    private List<Values> valuesList;
    private ConflictClause conflictClause;
    
    public InsertSelectStatement(final NamedTableReference targetTable) {
        this(null, targetTable, Collections.emptyList());
    }
    
    public InsertSelectStatement(final NamedTableReference targetTable, final List<ColumnReference> returningColumns) {
        this(null, targetTable, returningColumns);
    }
    
    public InsertSelectStatement(final CteContainer cteContainer, final NamedTableReference targetTable, final List<ColumnReference> returningColumns) {
        super(cteContainer, targetTable, returningColumns);
        this.valuesList = new ArrayList<Values>();
    }
    
    @Override
    public List<ColumnReference> getTargetColumns() {
        return (this.targetColumnReferences == null) ? Collections.emptyList() : this.targetColumnReferences;
    }
    
    @Override
    public void forEachTargetColumn(final BiConsumer<Integer, ColumnReference> consumer) {
        if (this.targetColumnReferences == null) {
            return;
        }
        for (int i = 0; i < this.targetColumnReferences.size(); ++i) {
            consumer.accept(i, this.targetColumnReferences.get(i));
        }
    }
    
    public void addTargetColumnReferences(final ColumnReference... references) {
        if (this.targetColumnReferences == null) {
            this.targetColumnReferences = new ArrayList<ColumnReference>();
        }
        Collections.addAll(this.targetColumnReferences, references);
    }
    
    public void addTargetColumnReferences(final List<ColumnReference> references) {
        if (this.targetColumnReferences == null) {
            this.targetColumnReferences = new ArrayList<ColumnReference>();
        }
        this.targetColumnReferences.addAll(references);
    }
    
    public QueryPart getSourceSelectStatement() {
        return this.sourceSelectStatement;
    }
    
    public void setSourceSelectStatement(final QueryPart sourceSelectStatement) {
        this.sourceSelectStatement = sourceSelectStatement;
    }
    
    public List<Values> getValuesList() {
        return this.valuesList;
    }
    
    public void setValuesList(final List<Values> valuesList) {
        this.valuesList = valuesList;
    }
    
    public ConflictClause getConflictClause() {
        return this.conflictClause;
    }
    
    public void setConflictClause(final ConflictClause conflictClause) {
        this.conflictClause = conflictClause;
    }
    
    @Override
    public void accept(final SqlAstWalker walker) {
        walker.visitInsertStatement(this);
    }
}
