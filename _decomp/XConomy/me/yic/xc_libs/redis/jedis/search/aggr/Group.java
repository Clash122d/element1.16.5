// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.redis.jedis.search.aggr;

import java.util.Iterator;
import java.util.Collection;
import java.util.Arrays;
import java.util.ArrayList;
import java.util.List;

public class Group
{
    private final List<Reducer> reducers;
    private final List<String> fields;
    private Limit limit;
    
    public Group(final String... fields) {
        this.reducers = new ArrayList<Reducer>();
        this.fields = new ArrayList<String>();
        this.limit = new Limit(0, 0);
        this.fields.addAll(Arrays.asList(fields));
    }
    
    public Group reduce(final Reducer r) {
        this.reducers.add(r);
        return this;
    }
    
    public Group limit(final Limit limit) {
        this.limit = limit;
        return this;
    }
    
    public void addArgs(final List<String> args) {
        args.add(Integer.toString(this.fields.size()));
        args.addAll(this.fields);
        for (final Reducer r : this.reducers) {
            args.add("REDUCE");
            args.add(r.getName());
            r.addArgs(args);
            final String alias = r.getAlias();
            if (alias != null && !alias.isEmpty()) {
                args.add("AS");
                args.add(alias);
            }
        }
        args.addAll(this.limit.getArgs());
    }
    
    public List<String> getArgs() {
        final List<String> args = new ArrayList<String>();
        this.addArgs(args);
        return args;
    }
}
