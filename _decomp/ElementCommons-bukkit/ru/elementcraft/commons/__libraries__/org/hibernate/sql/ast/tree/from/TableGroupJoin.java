// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResult;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResultCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstWalker;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAstTreeHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.SqlAstNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlTreeCreationLogger;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate.Predicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstJoinType;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.sql.internal.DomainResultProducer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate.PredicateContainer;

public class TableGroupJoin implements TableJoin, PredicateContainer, DomainResultProducer
{
    private final NavigablePath navigablePath;
    private final TableGroup joinedGroup;
    private SqlAstJoinType joinType;
    private Predicate predicate;
    
    public TableGroupJoin(final NavigablePath navigablePath, final SqlAstJoinType joinType, final TableGroup joinedGroup) {
        this(navigablePath, joinType, joinedGroup, null);
    }
    
    public TableGroupJoin(final NavigablePath navigablePath, final SqlAstJoinType joinType, final TableGroup joinedGroup, final Predicate predicate) {
        assert joinType == SqlAstJoinType.CROSS : "Lateral is only allowed with inner, left or cross joins";
        this.navigablePath = navigablePath;
        this.joinType = joinType;
        this.joinedGroup = joinedGroup;
        this.predicate = predicate;
    }
    
    @Override
    public SqlAstJoinType getJoinType() {
        return this.joinType;
    }
    
    public void setJoinType(final SqlAstJoinType joinType) {
        SqlTreeCreationLogger.LOGGER.debugf("Adjusting join-type for TableGroupJoin(%s) : %s -> %s", this.navigablePath, this.joinType, joinType);
        this.joinType = joinType;
    }
    
    public TableGroup getJoinedGroup() {
        return this.joinedGroup;
    }
    
    @Override
    public SqlAstNode getJoinedNode() {
        return this.joinedGroup;
    }
    
    @Override
    public Predicate getPredicate() {
        return this.predicate;
    }
    
    @Override
    public void applyPredicate(final Predicate predicate) {
        this.predicate = SqlAstTreeHelper.combinePredicates(this.predicate, predicate);
    }
    
    @Override
    public void accept(final SqlAstWalker sqlTreeWalker) {
        sqlTreeWalker.visitTableGroupJoin(this);
    }
    
    @Override
    public boolean isInitialized() {
        return this.joinedGroup.isInitialized();
    }
    
    public NavigablePath getNavigablePath() {
        return this.navigablePath;
    }
    
    public boolean isImplicit() {
        return !this.navigablePath.isAliased();
    }
    
    @Override
    public DomainResult createDomainResult(final String resultVariable, final DomainResultCreationState creationState) {
        return this.getJoinedGroup().createDomainResult(resultVariable, creationState);
    }
    
    @Override
    public void applySqlSelections(final DomainResultCreationState creationState) {
        this.getJoinedGroup().applySqlSelections(creationState);
    }
}
