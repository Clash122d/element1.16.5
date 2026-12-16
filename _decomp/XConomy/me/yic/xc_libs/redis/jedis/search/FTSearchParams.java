// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.redis.jedis.search;

import java.util.HashMap;
import java.util.ArrayList;
import java.util.Arrays;
import me.yic.xc_libs.redis.jedis.args.GeoUnit;
import java.util.Iterator;
import me.yic.xc_libs.redis.jedis.Protocol;
import me.yic.xc_libs.redis.jedis.CommandArguments;
import java.util.LinkedList;
import java.util.Map;
import me.yic.xc_libs.redis.jedis.args.SortingOrder;
import java.util.Collection;
import java.util.List;
import me.yic.xc_libs.redis.jedis.params.IParams;

public class FTSearchParams implements IParams
{
    private boolean noContent;
    private boolean verbatim;
    private boolean noStopwords;
    private boolean withScores;
    private final List<IParams> filters;
    private Collection<String> inKeys;
    private Collection<String> inFields;
    private Collection<String> returnFields;
    private Collection<FieldName> returnFieldNames;
    private boolean summarize;
    private SummarizeParams summarizeParams;
    private boolean highlight;
    private HighlightParams highlightParams;
    private Integer slop;
    private Long timeout;
    private boolean inOrder;
    private String language;
    private String expander;
    private String scorer;
    private String sortBy;
    private SortingOrder sortOrder;
    private int[] limit;
    private Map<String, Object> params;
    private Integer dialect;
    
    public FTSearchParams() {
        this.noContent = false;
        this.verbatim = false;
        this.noStopwords = false;
        this.withScores = false;
        this.filters = new LinkedList<IParams>();
    }
    
    public static FTSearchParams searchParams() {
        return new FTSearchParams();
    }
    
    @Override
    public void addParams(final CommandArguments args) {
        if (this.noContent) {
            args.add(SearchProtocol.SearchKeyword.NOCONTENT);
        }
        if (this.verbatim) {
            args.add(SearchProtocol.SearchKeyword.VERBATIM);
        }
        if (this.noStopwords) {
            args.add(SearchProtocol.SearchKeyword.NOSTOPWORDS);
        }
        if (this.withScores) {
            args.add(SearchProtocol.SearchKeyword.WITHSCORES);
        }
        if (!this.filters.isEmpty()) {
            this.filters.forEach(filter -> filter.addParams(args));
        }
        if (this.inKeys != null && !this.inKeys.isEmpty()) {
            args.add(SearchProtocol.SearchKeyword.INKEYS).add(this.inKeys.size()).addObjects(this.inKeys);
        }
        if (this.inFields != null && !this.inFields.isEmpty()) {
            args.add(SearchProtocol.SearchKeyword.INFIELDS).add(this.inFields.size()).addObjects(this.inFields);
        }
        if (this.returnFieldNames != null && !this.returnFieldNames.isEmpty()) {
            args.add(SearchProtocol.SearchKeyword.RETURN);
            final LazyRawable returnCountObject = new LazyRawable();
            args.add(returnCountObject);
            int returnCount = 0;
            for (final FieldName fn : this.returnFieldNames) {
                returnCount += fn.addCommandArguments(args);
            }
            returnCountObject.setRaw(Protocol.toByteArray(returnCount));
        }
        else if (this.returnFields != null && !this.returnFields.isEmpty()) {
            args.add(SearchProtocol.SearchKeyword.RETURN).add(this.returnFields.size()).addObjects(this.returnFields);
        }
        if (this.summarizeParams != null) {
            args.addParams(this.summarizeParams);
        }
        else if (this.summarize) {
            args.add(SearchProtocol.SearchKeyword.SUMMARIZE);
        }
        if (this.highlightParams != null) {
            args.addParams(this.highlightParams);
        }
        else if (this.highlight) {
            args.add(SearchProtocol.SearchKeyword.HIGHLIGHT);
        }
        if (this.slop != null) {
            args.add(SearchProtocol.SearchKeyword.SLOP).add(this.slop);
        }
        if (this.timeout != null) {
            args.add(SearchProtocol.SearchKeyword.TIMEOUT).add(this.timeout);
        }
        if (this.inOrder) {
            args.add(SearchProtocol.SearchKeyword.INORDER);
        }
        if (this.language != null) {
            args.add(SearchProtocol.SearchKeyword.LANGUAGE).add(this.language);
        }
        if (this.expander != null) {
            args.add(SearchProtocol.SearchKeyword.EXPANDER).add(this.expander);
        }
        if (this.scorer != null) {
            args.add(SearchProtocol.SearchKeyword.SCORER).add(this.scorer);
        }
        if (this.sortBy != null) {
            args.add(SearchProtocol.SearchKeyword.SORTBY).add(this.sortBy);
            if (this.sortOrder != null) {
                args.add(this.sortOrder);
            }
        }
        if (this.limit != null) {
            args.add(SearchProtocol.SearchKeyword.LIMIT).add(this.limit[0]).add(this.limit[1]);
        }
        if (this.params != null && !this.params.isEmpty()) {
            args.add(SearchProtocol.SearchKeyword.PARAMS).add(this.params.size() * 2);
            this.params.entrySet().forEach(entry -> args.add(entry.getKey()).add(entry.getValue()));
        }
        if (this.dialect != null) {
            args.add(SearchProtocol.SearchKeyword.DIALECT).add(this.dialect);
        }
    }
    
    public FTSearchParams noContent() {
        this.noContent = true;
        return this;
    }
    
    public FTSearchParams verbatim() {
        this.verbatim = true;
        return this;
    }
    
    public FTSearchParams noStopwords() {
        this.noStopwords = true;
        return this;
    }
    
    public FTSearchParams withScores() {
        this.withScores = true;
        return this;
    }
    
    public FTSearchParams filter(final String field, final double min, final double max) {
        return this.filter(new NumericFilter(field, min, max));
    }
    
    public FTSearchParams filter(final String field, final double min, final boolean exclusiveMin, final double max, final boolean exclusiveMax) {
        return this.filter(new NumericFilter(field, min, exclusiveMin, max, exclusiveMax));
    }
    
    public FTSearchParams filter(final NumericFilter numericFilter) {
        this.filters.add(numericFilter);
        return this;
    }
    
    public FTSearchParams geoFilter(final String field, final double lon, final double lat, final double radius, final GeoUnit unit) {
        return this.geoFilter(new GeoFilter(field, lon, lat, radius, unit));
    }
    
    public FTSearchParams geoFilter(final GeoFilter geoFilter) {
        this.filters.add(geoFilter);
        return this;
    }
    
    public FTSearchParams inKeys(final String... keys) {
        return this.inKeys(Arrays.asList(keys));
    }
    
    public FTSearchParams inKeys(final Collection<String> keys) {
        this.inKeys = keys;
        return this;
    }
    
    public FTSearchParams inFields(final String... fields) {
        return this.inFields(Arrays.asList(fields));
    }
    
    public FTSearchParams inFields(final Collection<String> fields) {
        if (this.inFields == null) {
            this.inFields = new ArrayList<String>(fields);
        }
        else {
            this.inFields.addAll(fields);
        }
        return this;
    }
    
    public FTSearchParams returnFields(final String... fields) {
        if (this.returnFieldNames != null) {
            Arrays.stream(fields).forEach(f -> this.returnFieldNames.add(FieldName.of(f)));
        }
        else {
            if (this.returnFields == null) {
                this.returnFields = new ArrayList<String>();
            }
            Arrays.stream(fields).forEach(f -> this.returnFields.add(f));
        }
        return this;
    }
    
    public FTSearchParams returnField(final FieldName field) {
        this.initReturnFieldNames();
        this.returnFieldNames.add(field);
        return this;
    }
    
    public FTSearchParams returnFields(final FieldName... fields) {
        return this.returnFields(Arrays.asList(fields));
    }
    
    public FTSearchParams returnFields(final Collection<FieldName> fields) {
        this.initReturnFieldNames();
        this.returnFieldNames.addAll(fields);
        return this;
    }
    
    private void initReturnFieldNames() {
        if (this.returnFieldNames == null) {
            this.returnFieldNames = new ArrayList<FieldName>();
        }
        if (this.returnFields != null) {
            this.returnFields.forEach(f -> this.returnFieldNames.add(FieldName.of(f)));
            this.returnFields = null;
        }
    }
    
    public FTSearchParams summarize() {
        this.summarize = true;
        return this;
    }
    
    public FTSearchParams summarize(final SummarizeParams summarizeParams) {
        this.summarizeParams = summarizeParams;
        return this;
    }
    
    public FTSearchParams highlight() {
        this.highlight = true;
        return this;
    }
    
    public FTSearchParams highlight(final HighlightParams highlightParams) {
        this.highlightParams = highlightParams;
        return this;
    }
    
    public FTSearchParams scorer(final String scorer) {
        this.scorer = scorer;
        return this;
    }
    
    public FTSearchParams slop(final int slop) {
        this.slop = slop;
        return this;
    }
    
    public FTSearchParams timeout(final long timeout) {
        this.timeout = timeout;
        return this;
    }
    
    public FTSearchParams inOrder() {
        this.inOrder = true;
        return this;
    }
    
    public FTSearchParams language(final String language) {
        this.language = language;
        return this;
    }
    
    public FTSearchParams sortBy(final String sortBy, final SortingOrder order) {
        this.sortBy = sortBy;
        this.sortOrder = order;
        return this;
    }
    
    public FTSearchParams limit(final int offset, final int num) {
        this.limit = new int[] { offset, num };
        return this;
    }
    
    public FTSearchParams addParam(final String name, final Object value) {
        if (this.params == null) {
            this.params = new HashMap<String, Object>();
        }
        this.params.put(name, value);
        return this;
    }
    
    public FTSearchParams params(final Map<String, Object> paramValues) {
        if (this.params == null) {
            this.params = new HashMap<String, Object>(paramValues);
        }
        else {
            this.params.putAll(this.params);
        }
        return this;
    }
    
    public FTSearchParams dialect(final int dialect) {
        this.dialect = dialect;
        return this;
    }
    
    public boolean getNoContent() {
        return this.noContent;
    }
    
    public boolean getWithScores() {
        return this.withScores;
    }
    
    public static SummarizeParams summarizeParams() {
        return new SummarizeParams();
    }
    
    public static HighlightParams highlightParams() {
        return new HighlightParams();
    }
    
    public static class NumericFilter implements IParams
    {
        private final String field;
        private final double min;
        private final boolean exclusiveMin;
        private final double max;
        private final boolean exclusiveMax;
        
        public NumericFilter(final String field, final double min, final double max) {
            this(field, min, false, max, false);
        }
        
        public NumericFilter(final String field, final double min, final boolean exclusiveMin, final double max, final boolean exclusiveMax) {
            this.field = field;
            this.min = min;
            this.max = max;
            this.exclusiveMax = exclusiveMax;
            this.exclusiveMin = exclusiveMin;
        }
        
        @Override
        public void addParams(final CommandArguments args) {
            args.add(SearchProtocol.SearchKeyword.FILTER).add(this.field).add(this.formatNum(this.min, this.exclusiveMin)).add(this.formatNum(this.max, this.exclusiveMax));
        }
        
        private Object formatNum(final double num, final boolean exclude) {
            return exclude ? ("(" + num) : Protocol.toByteArray(num);
        }
    }
    
    public static class GeoFilter implements IParams
    {
        private final String field;
        private final double lon;
        private final double lat;
        private final double radius;
        private final GeoUnit unit;
        
        public GeoFilter(final String field, final double lon, final double lat, final double radius, final GeoUnit unit) {
            this.field = field;
            this.lon = lon;
            this.lat = lat;
            this.radius = radius;
            this.unit = unit;
        }
        
        @Override
        public void addParams(final CommandArguments args) {
            args.add(SearchProtocol.SearchKeyword.GEOFILTER).add(this.field).add(this.lon).add(this.lat).add(this.radius).add(this.unit);
        }
    }
    
    public static class SummarizeParams implements IParams
    {
        private Collection<String> fields;
        private Integer fragsNum;
        private Integer fragSize;
        private String separator;
        
        public SummarizeParams fields(final String... fields) {
            return this.fields(Arrays.asList(fields));
        }
        
        public SummarizeParams fields(final Collection<String> fields) {
            this.fields = fields;
            return this;
        }
        
        public SummarizeParams fragsNum(final int num) {
            this.fragsNum = num;
            return this;
        }
        
        public SummarizeParams fragSize(final int size) {
            this.fragSize = size;
            return this;
        }
        
        public SummarizeParams separator(final String separator) {
            this.separator = separator;
            return this;
        }
        
        @Override
        public void addParams(final CommandArguments args) {
            args.add(SearchProtocol.SearchKeyword.SUMMARIZE);
            if (this.fields != null) {
                args.add(SearchProtocol.SearchKeyword.FIELDS).add(this.fields.size()).addObjects(this.fields);
            }
            if (this.fragsNum != null) {
                args.add(SearchProtocol.SearchKeyword.FRAGS).add(this.fragsNum);
            }
            if (this.fragSize != null) {
                args.add(SearchProtocol.SearchKeyword.LEN).add(this.fragSize);
            }
            if (this.separator != null) {
                args.add(SearchProtocol.SearchKeyword.SEPARATOR).add(this.separator);
            }
        }
    }
    
    public static class HighlightParams implements IParams
    {
        private Collection<String> fields;
        private String[] tags;
        
        public HighlightParams fields(final String fields) {
            return this.fields(Arrays.asList(fields));
        }
        
        public HighlightParams fields(final Collection<String> fields) {
            this.fields = fields;
            return this;
        }
        
        public HighlightParams tags(final String open, final String close) {
            this.tags = new String[] { open, close };
            return this;
        }
        
        @Override
        public void addParams(final CommandArguments args) {
            args.add(SearchProtocol.SearchKeyword.HIGHLIGHT);
            if (this.fields != null) {
                args.add(SearchProtocol.SearchKeyword.FIELDS).add(this.fields.size()).addObjects(this.fields);
            }
            if (this.tags != null) {
                args.add(SearchProtocol.SearchKeyword.TAGS).add(this.tags[0]).add(this.tags[1]);
            }
        }
    }
}
