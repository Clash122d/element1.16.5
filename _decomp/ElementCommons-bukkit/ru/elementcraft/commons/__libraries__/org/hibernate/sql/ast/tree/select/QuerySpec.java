// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.select;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstWalker;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAstTreeHelper;
import java.util.function.Function;
import java.util.function.Consumer;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Expression;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate.Predicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.FromClause;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate.PredicateContainer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.SqlAstNode;

public class QuerySpec extends QueryPart implements SqlAstNode, PredicateContainer
{
    private final FromClause fromClause;
    private final SelectClause selectClause;
    private Predicate whereClauseRestrictions;
    private List<Expression> groupByClauseExpressions;
    private Predicate havingClauseRestrictions;
    
    public QuerySpec(final boolean isRoot) {
        super(isRoot);
        this.groupByClauseExpressions = Collections.emptyList();
        this.fromClause = new FromClause();
        this.selectClause = new SelectClause();
    }
    
    public QuerySpec(final boolean isRoot, final int expectedNumberOfRoots) {
        super(isRoot);
        this.groupByClauseExpressions = Collections.emptyList();
        this.fromClause = new FromClause(expectedNumberOfRoots);
        this.selectClause = new SelectClause();
    }
    
    private QuerySpec(final QuerySpec original, final boolean root) {
        super(root, original);
        this.groupByClauseExpressions = Collections.emptyList();
        this.fromClause = original.fromClause;
        this.selectClause = original.selectClause;
        this.whereClauseRestrictions = original.whereClauseRestrictions;
        this.groupByClauseExpressions = original.groupByClauseExpressions;
        this.havingClauseRestrictions = original.havingClauseRestrictions;
    }
    
    public QuerySpec asSubQuery() {
        return this.isRoot() ? new QuerySpec(this, false) : this;
    }
    
    public QuerySpec asRootQuery() {
        return this.isRoot() ? this : new QuerySpec(this, true);
    }
    
    @Override
    public QuerySpec getFirstQuerySpec() {
        return this;
    }
    
    @Override
    public QuerySpec getLastQuerySpec() {
        return this;
    }
    
    @Override
    public void visitQuerySpecs(final Consumer<QuerySpec> querySpecConsumer) {
        querySpecConsumer.accept(this);
    }
    
    @Override
    public <T> T queryQuerySpecs(final Function<QuerySpec, T> querySpecConsumer) {
        return querySpecConsumer.apply(this);
    }
    
    public FromClause getFromClause() {
        return this.fromClause;
    }
    
    public SelectClause getSelectClause() {
        return this.selectClause;
    }
    
    public Predicate getWhereClauseRestrictions() {
        return this.whereClauseRestrictions;
    }
    
    @Override
    public void applyPredicate(final Predicate predicate) {
        this.whereClauseRestrictions = SqlAstTreeHelper.combinePredicates(this.whereClauseRestrictions, predicate);
    }
    
    public List<Expression> getGroupByClauseExpressions() {
        return this.groupByClauseExpressions;
    }
    
    public void setGroupByClauseExpressions(final List<Expression> groupByClauseExpressions) {
        this.groupByClauseExpressions = ((groupByClauseExpressions == null) ? Collections.emptyList() : groupByClauseExpressions);
    }
    
    public Predicate getHavingClauseRestrictions() {
        return this.havingClauseRestrictions;
    }
    
    public void setHavingClauseRestrictions(final Predicate havingClauseRestrictions) {
        this.havingClauseRestrictions = havingClauseRestrictions;
    }
    
    @Override
    public void accept(final SqlAstWalker sqlTreeWalker) {
        sqlTreeWalker.visitQuerySpec(this);
    }
}
