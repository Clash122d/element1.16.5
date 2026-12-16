// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.select;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstWalker;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlSelection;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.SqlAstNode;

public class SelectClause implements SqlAstNode
{
    private boolean distinct;
    private final List<SqlSelection> sqlSelections;
    
    public SelectClause() {
        this.sqlSelections = new ArrayList<SqlSelection>();
    }
    
    public SelectClause(final int estimateSelectionSize) {
        this.sqlSelections = new ArrayList<SqlSelection>(estimateSelectionSize);
    }
    
    public void makeDistinct(final boolean distinct) {
        this.distinct = distinct;
    }
    
    public boolean isDistinct() {
        return this.distinct;
    }
    
    public void addSqlSelection(final SqlSelection sqlSelection) {
        this.sqlSelections.add(sqlSelection);
    }
    
    public List<SqlSelection> getSqlSelections() {
        return this.sqlSelections;
    }
    
    @Override
    public void accept(final SqlAstWalker sqlTreeWalker) {
        sqlTreeWalker.visitSelectClause(this);
    }
}
