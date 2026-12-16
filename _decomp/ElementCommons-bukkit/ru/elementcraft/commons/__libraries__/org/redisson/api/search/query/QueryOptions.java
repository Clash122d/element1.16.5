// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api.search.query;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.redisson.api.SortOrder;

public final class QueryOptions
{
    private boolean noContent;
    private boolean verbatim;
    private boolean noStopwords;
    private boolean withScores;
    private boolean withSortKeys;
    private Integer slop;
    private Long timeout;
    private boolean inOrder;
    private String language;
    private String expander;
    private String scorer;
    private boolean explainScore;
    private String sortBy;
    private SortOrder sortOrder;
    private boolean withCount;
    private Integer offset;
    private Integer count;
    private Map<String, Object> params;
    private Integer dialect;
    private List<QueryFilter> filters;
    private SummarizeOptions summarize;
    private HighlightOptions highlight;
    private List<String> inKeys;
    private List<String> inFields;
    private List<ReturnAttribute> returnAttributes;
    
    private QueryOptions() {
        this.params = Collections.emptyMap();
        this.filters = Collections.emptyList();
        this.inKeys = Collections.emptyList();
        this.inFields = Collections.emptyList();
        this.returnAttributes = Collections.emptyList();
    }
    
    public static QueryOptions defaults() {
        return new QueryOptions();
    }
    
    public QueryOptions filters(final QueryFilter... filters) {
        this.filters = Arrays.asList(filters);
        return this;
    }
    
    public QueryOptions noContent(final boolean noContent) {
        this.noContent = noContent;
        return this;
    }
    
    public QueryOptions verbatim(final boolean verbatim) {
        this.verbatim = verbatim;
        return this;
    }
    
    public QueryOptions noStopwords(final boolean noStopwords) {
        this.noStopwords = noStopwords;
        return this;
    }
    
    public QueryOptions withScores(final boolean withScores) {
        this.withScores = withScores;
        return this;
    }
    
    public QueryOptions withSortKeys(final boolean withSortKeys) {
        this.withSortKeys = withSortKeys;
        return this;
    }
    
    public QueryOptions slop(final Integer slop) {
        this.slop = slop;
        return this;
    }
    
    public QueryOptions timeout(final Long timeout) {
        this.timeout = timeout;
        return this;
    }
    
    public QueryOptions inOrder(final boolean inOrder) {
        this.inOrder = inOrder;
        return this;
    }
    
    public QueryOptions language(final String language) {
        this.language = language;
        return this;
    }
    
    public QueryOptions expander(final String expander) {
        this.expander = expander;
        return this;
    }
    
    public QueryOptions scorer(final String scorer) {
        this.scorer = scorer;
        return this;
    }
    
    public QueryOptions explainScore(final boolean explainScore) {
        this.explainScore = explainScore;
        return this;
    }
    
    public QueryOptions sortBy(final String sortBy) {
        this.sortBy = sortBy;
        return this;
    }
    
    public QueryOptions sortOrder(final SortOrder sortOrder) {
        this.sortOrder = sortOrder;
        return this;
    }
    
    public QueryOptions withCount(final boolean withCount) {
        this.withCount = withCount;
        return this;
    }
    
    public QueryOptions limit(final int offset, final int count) {
        this.offset = offset;
        this.count = count;
        return this;
    }
    
    public QueryOptions params(final Map<String, Object> params) {
        this.params = params;
        return this;
    }
    
    public QueryOptions dialect(final Integer dialect) {
        this.dialect = dialect;
        return this;
    }
    
    public QueryOptions summarize(final SummarizeOptions summarize) {
        this.summarize = summarize;
        return this;
    }
    
    public QueryOptions highlight(final HighlightOptions highlight) {
        this.highlight = highlight;
        return this;
    }
    
    public QueryOptions inKeys(final List<String> inKeys) {
        this.inKeys = inKeys;
        return this;
    }
    
    public QueryOptions inFields(final List<String> inFields) {
        this.inFields = inFields;
        return this;
    }
    
    public QueryOptions returnAttributes(final ReturnAttribute... returnAttributes) {
        return this.returnAttributes(Arrays.asList(returnAttributes));
    }
    
    public QueryOptions returnAttributes(final List<ReturnAttribute> returnAttributes) {
        this.returnAttributes = returnAttributes;
        return this;
    }
    
    public boolean isNoContent() {
        return this.noContent;
    }
    
    public boolean isVerbatim() {
        return this.verbatim;
    }
    
    public boolean isNoStopwords() {
        return this.noStopwords;
    }
    
    public boolean isWithScores() {
        return this.withScores;
    }
    
    public boolean isWithSortKeys() {
        return this.withSortKeys;
    }
    
    public Integer getSlop() {
        return this.slop;
    }
    
    public Long getTimeout() {
        return this.timeout;
    }
    
    public boolean isInOrder() {
        return this.inOrder;
    }
    
    public String getLanguage() {
        return this.language;
    }
    
    public String getExpander() {
        return this.expander;
    }
    
    public String getScorer() {
        return this.scorer;
    }
    
    public boolean isExplainScore() {
        return this.explainScore;
    }
    
    public String getSortBy() {
        return this.sortBy;
    }
    
    public boolean isWithCount() {
        return this.withCount;
    }
    
    public Integer getOffset() {
        return this.offset;
    }
    
    public Integer getCount() {
        return this.count;
    }
    
    public Map<String, Object> getParams() {
        return this.params;
    }
    
    public Integer getDialect() {
        return this.dialect;
    }
    
    public List<QueryFilter> getFilters() {
        return this.filters;
    }
    
    public SummarizeOptions getSummarize() {
        return this.summarize;
    }
    
    public HighlightOptions getHighlight() {
        return this.highlight;
    }
    
    public List<String> getInKeys() {
        return this.inKeys;
    }
    
    public List<String> getInFields() {
        return this.inFields;
    }
    
    public List<ReturnAttribute> getReturnAttributes() {
        return this.returnAttributes;
    }
    
    public SortOrder getSortOrder() {
        return this.sortOrder;
    }
}
