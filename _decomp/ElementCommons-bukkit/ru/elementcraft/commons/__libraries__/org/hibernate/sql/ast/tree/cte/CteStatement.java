// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.cte;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Literal;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.Statement;

public class CteStatement
{
    private final CteTable cteTable;
    private final Statement cteDefinition;
    private final CteMaterialization materialization;
    private final CteSearchClauseKind searchClauseKind;
    private final List<SearchClauseSpecification> searchBySpecifications;
    private final CteColumn searchColumn;
    private final List<CteColumn> cycleColumns;
    private final CteColumn cycleMarkColumn;
    private final CteColumn cyclePathColumn;
    private final Literal cycleValue;
    private final Literal noCycleValue;
    private boolean recursive;
    
    public CteStatement(final CteTable cteTable, final Statement cteDefinition) {
        this(cteTable, cteDefinition, CteMaterialization.UNDEFINED);
    }
    
    public CteStatement(final CteTable cteTable, final Statement cteDefinition, final CteMaterialization materialization) {
        this.cteDefinition = cteDefinition;
        this.cteTable = cteTable;
        this.materialization = materialization;
        this.searchClauseKind = null;
        this.searchBySpecifications = null;
        this.searchColumn = null;
        this.cycleColumns = null;
        this.cycleMarkColumn = null;
        this.cyclePathColumn = null;
        this.cycleValue = null;
        this.noCycleValue = null;
    }
    
    public CteStatement(final CteTable cteTable, final Statement cteDefinition, final CteMaterialization materialization, final CteSearchClauseKind searchClauseKind, final List<SearchClauseSpecification> searchBySpecifications, final CteColumn searchColumn, final List<CteColumn> cycleColumns, final CteColumn cycleMarkColumn, final CteColumn cyclePathColumn, final Literal cycleValue, final Literal noCycleValue) {
        this.cteTable = cteTable;
        this.cteDefinition = cteDefinition;
        this.materialization = materialization;
        this.searchClauseKind = searchClauseKind;
        this.searchBySpecifications = searchBySpecifications;
        this.searchColumn = searchColumn;
        this.cycleColumns = cycleColumns;
        this.cycleMarkColumn = cycleMarkColumn;
        this.cyclePathColumn = cyclePathColumn;
        this.cycleValue = cycleValue;
        this.noCycleValue = noCycleValue;
    }
    
    public CteTable getCteTable() {
        return this.cteTable;
    }
    
    public Statement getCteDefinition() {
        return this.cteDefinition;
    }
    
    public CteMaterialization getMaterialization() {
        return this.materialization;
    }
    
    public CteSearchClauseKind getSearchClauseKind() {
        return this.searchClauseKind;
    }
    
    public List<SearchClauseSpecification> getSearchBySpecifications() {
        return this.searchBySpecifications;
    }
    
    public CteColumn getSearchColumn() {
        return this.searchColumn;
    }
    
    public List<CteColumn> getCycleColumns() {
        return this.cycleColumns;
    }
    
    public CteColumn getCycleMarkColumn() {
        return this.cycleMarkColumn;
    }
    
    public CteColumn getCyclePathColumn() {
        return this.cyclePathColumn;
    }
    
    public Literal getCycleValue() {
        return this.cycleValue;
    }
    
    public Literal getNoCycleValue() {
        return this.noCycleValue;
    }
    
    public boolean isRecursive() {
        return this.recursive;
    }
    
    public void setRecursive() {
        this.recursive = true;
    }
}
