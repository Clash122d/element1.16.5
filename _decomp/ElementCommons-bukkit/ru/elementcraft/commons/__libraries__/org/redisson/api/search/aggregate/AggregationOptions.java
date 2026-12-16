// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api.search.aggregate;

import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.Arrays;
import java.util.Collections;
import java.util.Map;
import java.util.List;

public final class AggregationOptions
{
    private boolean verbatim;
    private List<String> load;
    private Long timeout;
    private boolean loadAll;
    private List<GroupParams> groupByParams;
    private List<SortedField> sortedByFields;
    private Integer sortedByMax;
    private boolean sortedByWithCount;
    private List<Expression> expressions;
    private Integer offset;
    private Integer count;
    private String filter;
    private boolean withCursor;
    private Integer cursorCount;
    private Integer cursorMaxIdle;
    private Map<String, Object> params;
    private Integer dialect;
    
    private AggregationOptions() {
        this.load = Collections.emptyList();
        this.groupByParams = Collections.emptyList();
        this.sortedByFields = Collections.emptyList();
        this.expressions = Collections.emptyList();
        this.params = Collections.emptyMap();
    }
    
    public static AggregationOptions defaults() {
        return new AggregationOptions();
    }
    
    public AggregationOptions verbatim(final boolean verbatim) {
        this.verbatim = verbatim;
        return this;
    }
    
    public AggregationOptions load(final String... attributes) {
        this.load = Arrays.asList(attributes);
        return this;
    }
    
    public AggregationOptions timeout(final Long timeout) {
        this.timeout = timeout;
        return this;
    }
    
    public AggregationOptions loadAll() {
        this.loadAll = true;
        return this;
    }
    
    public AggregationOptions groupBy(final GroupBy... groups) {
        this.groupByParams = Arrays.stream(groups).map(g -> g).collect((Collector<? super Object, ?, List<GroupParams>>)Collectors.toList());
        return this;
    }
    
    public AggregationOptions sortBy(final SortedField... fields) {
        this.sortedByFields = Arrays.asList(fields);
        return this;
    }
    
    public AggregationOptions sortBy(final int max, final SortedField... fields) {
        this.sortedByMax = max;
        this.sortedByFields = Arrays.asList(fields);
        return this;
    }
    
    public AggregationOptions sortBy(final boolean withCount, final SortedField... fields) {
        this.sortedByWithCount = withCount;
        this.sortedByFields = Arrays.asList(fields);
        return this;
    }
    
    public AggregationOptions sortBy(final int max, final boolean withCount, final SortedField... fields) {
        this.sortedByMax = max;
        this.sortedByWithCount = withCount;
        this.sortedByFields = Arrays.asList(fields);
        return this;
    }
    
    public AggregationOptions apply(final Expression... expressions) {
        this.expressions = Arrays.asList(expressions);
        return this;
    }
    
    public AggregationOptions limit(final int offset, final int count) {
        this.offset = offset;
        this.count = count;
        return this;
    }
    
    public AggregationOptions filter(final String filter) {
        this.filter = filter;
        return this;
    }
    
    public AggregationOptions withCursor() {
        this.withCursor = true;
        return this;
    }
    
    public AggregationOptions withCursor(final int count) {
        this.withCursor = true;
        this.cursorCount = count;
        return this;
    }
    
    public AggregationOptions withCursor(final int count, final int maxIdle) {
        this.withCursor = true;
        this.cursorCount = count;
        this.cursorMaxIdle = maxIdle;
        return this;
    }
    
    public AggregationOptions params(final Map<String, Object> params) {
        this.params = params;
        return this;
    }
    
    public AggregationOptions dialect(final Integer dialect) {
        this.dialect = dialect;
        return this;
    }
    
    public boolean isVerbatim() {
        return this.verbatim;
    }
    
    public List<String> getLoad() {
        return this.load;
    }
    
    public Long getTimeout() {
        return this.timeout;
    }
    
    public boolean isLoadAll() {
        return this.loadAll;
    }
    
    public List<GroupParams> getGroupByParams() {
        return this.groupByParams;
    }
    
    public List<SortedField> getSortedByFields() {
        return this.sortedByFields;
    }
    
    public Integer getSortedByMax() {
        return this.sortedByMax;
    }
    
    public boolean isSortedByWithCount() {
        return this.sortedByWithCount;
    }
    
    public List<Expression> getExpressions() {
        return this.expressions;
    }
    
    public Integer getOffset() {
        return this.offset;
    }
    
    public Integer getCount() {
        return this.count;
    }
    
    public String getFilter() {
        return this.filter;
    }
    
    public boolean isWithCursor() {
        return this.withCursor;
    }
    
    public Integer getCursorCount() {
        return this.cursorCount;
    }
    
    public Integer getCursorMaxIdle() {
        return this.cursorMaxIdle;
    }
    
    public Map<String, Object> getParams() {
        return this.params;
    }
    
    public Integer getDialect() {
        return this.dialect;
    }
}
