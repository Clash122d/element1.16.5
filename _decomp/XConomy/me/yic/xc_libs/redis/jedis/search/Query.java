// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.redis.jedis.search;

import java.util.HashMap;
import java.util.Iterator;
import me.yic.xc_libs.redis.jedis.Protocol;
import me.yic.xc_libs.redis.jedis.util.SafeEncoder;
import me.yic.xc_libs.redis.jedis.CommandArguments;
import java.util.LinkedList;
import java.util.Map;
import java.util.List;
import me.yic.xc_libs.redis.jedis.params.IParams;

public class Query implements IParams
{
    private final List<Filter> _filters;
    private final String _queryString;
    private final Paging _paging;
    private boolean _verbatim;
    private boolean _noContent;
    private boolean _noStopwords;
    private boolean _withScores;
    private boolean _withPayloads;
    private String _language;
    private String[] _fields;
    private String[] _keys;
    private String[] _returnFields;
    private FieldName[] returnFieldNames;
    private String[] highlightFields;
    private String[] summarizeFields;
    private String[] highlightTags;
    private String summarizeSeparator;
    private int summarizeNumFragments;
    private int summarizeFragmentLen;
    private byte[] _payload;
    private String _sortBy;
    private boolean _sortAsc;
    private boolean wantsHighlight;
    private boolean wantsSummarize;
    private String _scorer;
    private Map<String, Object> _params;
    private int _dialect;
    private int _slop;
    private long _timeout;
    private boolean _inOrder;
    private String _expander;
    
    public Query() {
        this("*");
    }
    
    public Query(final String queryString) {
        this._filters = new LinkedList<Filter>();
        this._paging = new Paging(0, 10);
        this._verbatim = false;
        this._noContent = false;
        this._noStopwords = false;
        this._withScores = false;
        this._withPayloads = false;
        this._language = null;
        this._fields = null;
        this._keys = null;
        this._returnFields = null;
        this.returnFieldNames = null;
        this.highlightFields = null;
        this.summarizeFields = null;
        this.highlightTags = null;
        this.summarizeSeparator = null;
        this.summarizeNumFragments = -1;
        this.summarizeFragmentLen = -1;
        this._payload = null;
        this._sortBy = null;
        this._sortAsc = true;
        this.wantsHighlight = false;
        this.wantsSummarize = false;
        this._scorer = null;
        this._params = null;
        this._dialect = 0;
        this._slop = -1;
        this._timeout = -1L;
        this._inOrder = false;
        this._expander = null;
        this._queryString = queryString;
    }
    
    @Override
    public void addParams(final CommandArguments args) {
        args.add(SafeEncoder.encode(this._queryString));
        if (this._verbatim) {
            args.add(SearchProtocol.SearchKeyword.VERBATIM.getRaw());
        }
        if (this._noContent) {
            args.add(SearchProtocol.SearchKeyword.NOCONTENT.getRaw());
        }
        if (this._noStopwords) {
            args.add(SearchProtocol.SearchKeyword.NOSTOPWORDS.getRaw());
        }
        if (this._withScores) {
            args.add(SearchProtocol.SearchKeyword.WITHSCORES.getRaw());
        }
        if (this._withPayloads) {
            args.add(SearchProtocol.SearchKeyword.WITHPAYLOADS.getRaw());
        }
        if (this._language != null) {
            args.add(SearchProtocol.SearchKeyword.LANGUAGE.getRaw());
            args.add(SafeEncoder.encode(this._language));
        }
        if (this._scorer != null) {
            args.add(SearchProtocol.SearchKeyword.SCORER.getRaw());
            args.add(SafeEncoder.encode(this._scorer));
        }
        if (this._fields != null && this._fields.length > 0) {
            args.add(SearchProtocol.SearchKeyword.INFIELDS.getRaw());
            args.add(Protocol.toByteArray(this._fields.length));
            for (final String f : this._fields) {
                args.add(SafeEncoder.encode(f));
            }
        }
        if (this._sortBy != null) {
            args.add(SearchProtocol.SearchKeyword.SORTBY.getRaw());
            args.add(SafeEncoder.encode(this._sortBy));
            args.add((this._sortAsc ? SearchProtocol.SearchKeyword.ASC : SearchProtocol.SearchKeyword.DESC).getRaw());
        }
        if (this._payload != null) {
            args.add(SearchProtocol.SearchKeyword.PAYLOAD.getRaw());
            args.add(this._payload);
        }
        if (this._paging.offset != 0 || this._paging.num != 10) {
            args.add(SearchProtocol.SearchKeyword.LIMIT.getRaw()).add(Protocol.toByteArray(this._paging.offset)).add(Protocol.toByteArray(this._paging.num));
        }
        if (!this._filters.isEmpty()) {
            this._filters.forEach(filter -> filter.addParams(args));
        }
        if (this.wantsHighlight) {
            args.add(SearchProtocol.SearchKeyword.HIGHLIGHT.getRaw());
            if (this.highlightFields != null) {
                args.add(SearchProtocol.SearchKeyword.FIELDS.getRaw());
                args.add(Protocol.toByteArray(this.highlightFields.length));
                for (final String s : this.highlightFields) {
                    args.add(SafeEncoder.encode(s));
                }
            }
            if (this.highlightTags != null) {
                args.add(SearchProtocol.SearchKeyword.TAGS.getRaw());
                for (final String t : this.highlightTags) {
                    args.add(SafeEncoder.encode(t));
                }
            }
        }
        if (this.wantsSummarize) {
            args.add(SearchProtocol.SearchKeyword.SUMMARIZE.getRaw());
            if (this.summarizeFields != null) {
                args.add(SearchProtocol.SearchKeyword.FIELDS.getRaw());
                args.add(Protocol.toByteArray(this.summarizeFields.length));
                for (final String s : this.summarizeFields) {
                    args.add(SafeEncoder.encode(s));
                }
            }
            if (this.summarizeNumFragments != -1) {
                args.add(SearchProtocol.SearchKeyword.FRAGS.getRaw());
                args.add(Protocol.toByteArray(this.summarizeNumFragments));
            }
            if (this.summarizeFragmentLen != -1) {
                args.add(SearchProtocol.SearchKeyword.LEN.getRaw());
                args.add(Protocol.toByteArray(this.summarizeFragmentLen));
            }
            if (this.summarizeSeparator != null) {
                args.add(SearchProtocol.SearchKeyword.SEPARATOR.getRaw());
                args.add(SafeEncoder.encode(this.summarizeSeparator));
            }
        }
        if (this._keys != null && this._keys.length > 0) {
            args.add(SearchProtocol.SearchKeyword.INKEYS.getRaw());
            args.add(Protocol.toByteArray(this._keys.length));
            for (final String f : this._keys) {
                args.add(SafeEncoder.encode(f));
            }
        }
        if (this._returnFields != null && this._returnFields.length > 0) {
            args.add(SearchProtocol.SearchKeyword.RETURN.getRaw());
            args.add(Protocol.toByteArray(this._returnFields.length));
            for (final String f : this._returnFields) {
                args.add(SafeEncoder.encode(f));
            }
        }
        else if (this.returnFieldNames != null && this.returnFieldNames.length > 0) {
            args.add(SearchProtocol.SearchKeyword.RETURN.getRaw());
            final LazyRawable returnCountObject = new LazyRawable();
            args.add(returnCountObject);
            int returnCount = 0;
            for (final FieldName fn : this.returnFieldNames) {
                returnCount += fn.addCommandArguments(args);
            }
            returnCountObject.setRaw(Protocol.toByteArray(returnCount));
        }
        if (this._params != null && this._params.size() > 0) {
            args.add(SearchProtocol.SearchKeyword.PARAMS.getRaw());
            args.add(this._params.size() * 2);
            for (final Map.Entry<String, Object> entry : this._params.entrySet()) {
                args.add(entry.getKey());
                args.add(entry.getValue());
            }
        }
        if (this._dialect != 0) {
            args.add(SearchProtocol.SearchKeyword.DIALECT.getRaw());
            args.add(this._dialect);
        }
        if (this._slop >= 0) {
            args.add(SearchProtocol.SearchKeyword.SLOP.getRaw());
            args.add(this._slop);
        }
        if (this._timeout >= 0L) {
            args.add(SearchProtocol.SearchKeyword.TIMEOUT.getRaw());
            args.add(this._timeout);
        }
        if (this._inOrder) {
            args.add(SearchProtocol.SearchKeyword.INORDER.getRaw());
        }
        if (this._expander != null) {
            args.add(SearchProtocol.SearchKeyword.EXPANDER.getRaw());
            args.add(SafeEncoder.encode(this._expander));
        }
    }
    
    public Query limit(final Integer offset, final Integer limit) {
        this._paging.offset = offset;
        this._paging.num = limit;
        return this;
    }
    
    public Query addFilter(final Filter f) {
        this._filters.add(f);
        return this;
    }
    
    @Deprecated
    public Query setPayload(final byte[] payload) {
        this._payload = payload;
        return this;
    }
    
    public Query setVerbatim() {
        this._verbatim = true;
        return this;
    }
    
    public boolean getNoContent() {
        return this._noContent;
    }
    
    public Query setNoContent() {
        this._noContent = true;
        return this;
    }
    
    public Query setNoStopwords() {
        this._noStopwords = true;
        return this;
    }
    
    public boolean getWithScores() {
        return this._withScores;
    }
    
    public Query setWithScores() {
        this._withScores = true;
        return this;
    }
    
    public boolean getWithPayloads() {
        return this._withPayloads;
    }
    
    @Deprecated
    public Query setWithPayload() {
        this._withPayloads = true;
        return this;
    }
    
    public Query setLanguage(final String language) {
        this._language = language;
        return this;
    }
    
    public Query setScorer(final String scorer) {
        this._scorer = scorer;
        return this;
    }
    
    public Query limitFields(final String... fields) {
        this._fields = fields;
        return this;
    }
    
    public Query limitKeys(final String... keys) {
        this._keys = keys;
        return this;
    }
    
    public Query returnFields(final String... fields) {
        this._returnFields = fields;
        this.returnFieldNames = null;
        return this;
    }
    
    public Query returnFields(final FieldName... fields) {
        this.returnFieldNames = fields;
        this._returnFields = null;
        return this;
    }
    
    public Query highlightFields(final HighlightTags tags, final String... fields) {
        if (fields == null || fields.length > 0) {
            this.highlightFields = fields;
        }
        if (tags != null) {
            this.highlightTags = new String[] { tags.open, tags.close };
        }
        else {
            this.highlightTags = null;
        }
        this.wantsHighlight = true;
        return this;
    }
    
    public Query highlightFields(final String... fields) {
        return this.highlightFields((HighlightTags)null, fields);
    }
    
    public Query summarizeFields(final int contextLen, final int fragmentCount, final String separator, final String... fields) {
        if (fields == null || fields.length > 0) {
            this.summarizeFields = fields;
        }
        this.summarizeFragmentLen = contextLen;
        this.summarizeNumFragments = fragmentCount;
        this.summarizeSeparator = separator;
        this.wantsSummarize = true;
        return this;
    }
    
    public Query summarizeFields(final String... fields) {
        return this.summarizeFields(-1, -1, null, fields);
    }
    
    public Query setSortBy(final String field, final boolean ascending) {
        this._sortBy = field;
        this._sortAsc = ascending;
        return this;
    }
    
    public Query addParam(final String name, final Object value) {
        if (this._params == null) {
            this._params = new HashMap<String, Object>();
        }
        this._params.put(name, value);
        return this;
    }
    
    public Query dialect(final int dialect) {
        this._dialect = dialect;
        return this;
    }
    
    public Query slop(final int slop) {
        this._slop = slop;
        return this;
    }
    
    public Query timeout(final long timeout) {
        this._timeout = timeout;
        return this;
    }
    
    public Query setInOrder() {
        this._inOrder = true;
        return this;
    }
    
    public Query setExpander(final String field) {
        this._expander = field;
        return this;
    }
    
    public abstract static class Filter implements IParams
    {
        public final String property;
        
        public Filter(final String property) {
            this.property = property;
        }
    }
    
    public static class NumericFilter extends Filter
    {
        private final double min;
        private final boolean exclusiveMin;
        private final double max;
        private final boolean exclusiveMax;
        
        public NumericFilter(final String property, final double min, final boolean exclusiveMin, final double max, final boolean exclusiveMax) {
            super(property);
            this.min = min;
            this.max = max;
            this.exclusiveMax = exclusiveMax;
            this.exclusiveMin = exclusiveMin;
        }
        
        public NumericFilter(final String property, final double min, final double max) {
            this(property, min, false, max, false);
        }
        
        private byte[] formatNum(final double num, final boolean exclude) {
            return exclude ? SafeEncoder.encode("(" + num) : Protocol.toByteArray(num);
        }
        
        @Override
        public void addParams(final CommandArguments args) {
            args.add(SearchProtocol.SearchKeyword.FILTER.getRaw());
            args.add(SafeEncoder.encode(this.property));
            args.add(this.formatNum(this.min, this.exclusiveMin));
            args.add(this.formatNum(this.max, this.exclusiveMax));
        }
    }
    
    public static class GeoFilter extends Filter
    {
        public static final String KILOMETERS = "km";
        public static final String METERS = "m";
        public static final String FEET = "ft";
        public static final String MILES = "mi";
        private final double lon;
        private final double lat;
        private final double radius;
        private final String unit;
        
        public GeoFilter(final String property, final double lon, final double lat, final double radius, final String unit) {
            super(property);
            this.lon = lon;
            this.lat = lat;
            this.radius = radius;
            this.unit = unit;
        }
        
        @Override
        public void addParams(final CommandArguments args) {
            args.add(SearchProtocol.SearchKeyword.GEOFILTER.getRaw());
            args.add(SafeEncoder.encode(this.property));
            args.add(Protocol.toByteArray(this.lon));
            args.add(Protocol.toByteArray(this.lat));
            args.add(Protocol.toByteArray(this.radius));
            args.add(SafeEncoder.encode(this.unit));
        }
    }
    
    public static class Paging
    {
        int offset;
        int num;
        
        public Paging(final int offset, final int num) {
            this.offset = offset;
            this.num = num;
        }
    }
    
    public static class HighlightTags
    {
        private final String open;
        private final String close;
        
        public HighlightTags(final String open, final String close) {
            this.open = open;
            this.close = close;
        }
    }
}
