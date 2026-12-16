// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.redis.jedis.search.aggr;

import java.util.StringJoiner;
import me.yic.xc_libs.redis.jedis.util.SafeEncoder;
import java.util.Map;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.Collection;
import me.yic.xc_libs.redis.jedis.search.FieldName;
import java.util.ArrayList;
import java.util.List;

public class AggregationBuilder
{
    private final List<String> args;
    private boolean isWithCursor;
    
    public AggregationBuilder(final String query) {
        this.args = new ArrayList<String>();
        this.isWithCursor = false;
        this.args.add(query);
    }
    
    public AggregationBuilder() {
        this("*");
    }
    
    public AggregationBuilder load(final String... fields) {
        return this.load(FieldName.convert(fields));
    }
    
    public AggregationBuilder load(final FieldName... fields) {
        this.args.add("LOAD");
        final int loadCountIndex = this.args.size();
        this.args.add(null);
        int loadCount = 0;
        for (final FieldName fn : fields) {
            loadCount += fn.addCommandEncodedArguments(this.args);
        }
        this.args.set(loadCountIndex, Integer.toString(loadCount));
        return this;
    }
    
    public AggregationBuilder loadAll() {
        this.args.add("LOAD");
        this.args.add("*");
        return this;
    }
    
    public AggregationBuilder limit(final int offset, final int count) {
        final Limit limit = new Limit(offset, count);
        limit.addArgs(this.args);
        return this;
    }
    
    public AggregationBuilder limit(final int count) {
        return this.limit(0, count);
    }
    
    public AggregationBuilder sortBy(final SortedField... fields) {
        this.args.add("SORTBY");
        this.args.add(Integer.toString(fields.length * 2));
        for (final SortedField field : fields) {
            this.args.add(field.getField());
            this.args.add(field.getOrder());
        }
        return this;
    }
    
    public AggregationBuilder sortBy(final int max, final SortedField... fields) {
        this.sortBy(fields);
        if (max > 0) {
            this.args.add("MAX");
            this.args.add(Integer.toString(max));
        }
        return this;
    }
    
    public AggregationBuilder sortByAsc(final String field) {
        return this.sortBy(SortedField.asc(field));
    }
    
    public AggregationBuilder sortByDesc(final String field) {
        return this.sortBy(SortedField.desc(field));
    }
    
    public AggregationBuilder apply(final String projection, final String alias) {
        this.args.add("APPLY");
        this.args.add(projection);
        this.args.add("AS");
        this.args.add(alias);
        return this;
    }
    
    public AggregationBuilder groupBy(final Collection<String> fields, final Collection<Reducer> reducers) {
        final String[] fieldsArr = new String[fields.size()];
        final Group g = new Group((String[])fields.toArray(fieldsArr));
        for (final Reducer r : reducers) {
            g.reduce(r);
        }
        this.groupBy(g);
        return this;
    }
    
    public AggregationBuilder groupBy(final String field, final Reducer... reducers) {
        return this.groupBy(Collections.singletonList(field), Arrays.asList(reducers));
    }
    
    public AggregationBuilder groupBy(final Group group) {
        this.args.add("GROUPBY");
        group.addArgs(this.args);
        return this;
    }
    
    public AggregationBuilder filter(final String expression) {
        this.args.add("FILTER");
        this.args.add(expression);
        return this;
    }
    
    public AggregationBuilder cursor(final int count, final long maxIdle) {
        this.isWithCursor = true;
        if (count > 0) {
            this.args.add("WITHCURSOR");
            this.args.add("COUNT");
            this.args.add(Integer.toString(count));
            if (maxIdle < Long.MAX_VALUE && maxIdle >= 0L) {
                this.args.add("MAXIDLE");
                this.args.add(Long.toString(maxIdle));
            }
        }
        return this;
    }
    
    public AggregationBuilder verbatim() {
        this.args.add("VERBATIM");
        return this;
    }
    
    public AggregationBuilder timeout(final long timeout) {
        if (timeout >= 0L) {
            this.args.add("TIMEOUT");
            this.args.add(Long.toString(timeout));
        }
        return this;
    }
    
    public AggregationBuilder params(final Map<String, Object> params) {
        if (params.size() >= 1) {
            this.args.add("PARAMS");
            this.args.add(Integer.toString(params.size() * 2));
            for (final Map.Entry<String, Object> entry : params.entrySet()) {
                this.args.add(entry.getKey());
                this.args.add(String.valueOf(entry.getValue()));
            }
        }
        return this;
    }
    
    public AggregationBuilder dialect(final int dialect) {
        this.args.add("DIALECT");
        this.args.add(Integer.toString(dialect));
        return this;
    }
    
    public List<String> getArgs() {
        return Collections.unmodifiableList((List<? extends String>)this.args);
    }
    
    public void serializeRedisArgs(final List<byte[]> redisArgs) {
        for (final String s : this.getArgs()) {
            redisArgs.add(SafeEncoder.encode(s));
        }
    }
    
    public String getArgsString() {
        final StringJoiner sj = new StringJoiner(" ");
        for (final String s : this.getArgs()) {
            sj.add(s);
        }
        return sj.toString();
    }
    
    public boolean isWithCursor() {
        return this.isWithCursor;
    }
}
