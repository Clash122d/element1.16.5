// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.select;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstWalker;
import java.util.function.Function;
import java.util.function.Consumer;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SetOperator;

public class QueryGroup extends QueryPart
{
    private final SetOperator setOperator;
    private final List<QueryPart> queryParts;
    
    public QueryGroup(final boolean isRoot, final SetOperator setOperator, final List<QueryPart> queryParts) {
        super(isRoot);
        this.setOperator = setOperator;
        this.queryParts = queryParts;
    }
    
    @Override
    public QuerySpec getFirstQuerySpec() {
        return this.queryParts.get(0).getFirstQuerySpec();
    }
    
    @Override
    public QuerySpec getLastQuerySpec() {
        return this.queryParts.get(this.queryParts.size() - 1).getLastQuerySpec();
    }
    
    @Override
    public void visitQuerySpecs(final Consumer<QuerySpec> querySpecConsumer) {
        for (int i = 0; i < this.queryParts.size(); ++i) {
            this.queryParts.get(i).visitQuerySpecs(querySpecConsumer);
        }
    }
    
    @Override
    public <T> T queryQuerySpecs(final Function<QuerySpec, T> querySpecConsumer) {
        for (int i = 0; i < this.queryParts.size(); ++i) {
            final T result = this.queryParts.get(i).queryQuerySpecs(querySpecConsumer);
            if (result != null) {
                return result;
            }
        }
        return null;
    }
    
    public SetOperator getSetOperator() {
        return this.setOperator;
    }
    
    public List<QueryPart> getQueryParts() {
        return this.queryParts;
    }
    
    @Override
    public void accept(final SqlAstWalker sqlTreeWalker) {
        sqlTreeWalker.visitQueryGroup(this);
    }
}
