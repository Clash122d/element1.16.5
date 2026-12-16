// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.redis.jedis.search.querybuilder;

import java.util.Iterator;
import java.util.StringJoiner;
import java.util.Arrays;
import java.util.Collection;
import java.util.ArrayList;
import java.util.List;

public abstract class QueryNode implements Node
{
    private final List<Node> children;
    
    public QueryNode() {
        this.children = new ArrayList<Node>();
    }
    
    protected abstract String getJoinString();
    
    public QueryNode add(final String field, final Value... values) {
        this.children.add(new ValueNode(field, this.getJoinString(), values));
        return this;
    }
    
    public QueryNode add(final String field, final String... values) {
        this.children.add(new ValueNode(field, this.getJoinString(), values));
        return this;
    }
    
    public QueryNode add(final String field, final Collection<Value> values) {
        return this.add(field, (Value[])values.toArray(new Value[0]));
    }
    
    public QueryNode add(final Node... nodes) {
        this.children.addAll(Arrays.asList(nodes));
        return this;
    }
    
    protected boolean shouldParenthesize(final Parenthesize mode) {
        return mode == Parenthesize.ALWAYS || (mode != Parenthesize.NEVER && this.children.size() > 1);
    }
    
    @Override
    public String toString(final Parenthesize parenMode) {
        final StringBuilder sb = new StringBuilder();
        final StringJoiner sj = new StringJoiner(this.getJoinString());
        if (this.shouldParenthesize(parenMode)) {
            sb.append('(');
        }
        for (final Node n : this.children) {
            sj.add(n.toString(parenMode));
        }
        sb.append(sj.toString());
        if (this.shouldParenthesize(parenMode)) {
            sb.append(')');
        }
        return sb.toString();
    }
    
    @Override
    public String toString() {
        return this.toString(Parenthesize.DEFAULT);
    }
}
