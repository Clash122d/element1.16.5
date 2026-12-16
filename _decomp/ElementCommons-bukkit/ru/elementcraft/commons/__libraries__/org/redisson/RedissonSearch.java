// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson;

import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.DoubleCodec;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.convertor.Convertor;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.decoder.ListFirstObjectDecoder;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.convertor.EmptyMapConvertor;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.decoder.ListObjectDecoder;
import ru.elementcraft.commons.__libraries__.org.redisson.api.search.SpellcheckOptions;
import ru.elementcraft.commons.__libraries__.org.redisson.api.search.index.IndexInfo;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.LongCodec;
import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.decoder.AggregationResultDecoder;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.decoder.AggregationCursorResultDecoder;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.decoder.AggregationResultDecoderV2;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.decoder.AggregationEntryDecoder;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.decoder.AggregationCursorResultDecoderV2;
import ru.elementcraft.commons.__libraries__.org.redisson.api.search.aggregate.Expression;
import ru.elementcraft.commons.__libraries__.org.redisson.api.search.aggregate.SortedField;
import ru.elementcraft.commons.__libraries__.org.redisson.api.search.aggregate.ReducerParams;
import ru.elementcraft.commons.__libraries__.org.redisson.api.search.aggregate.Reducer;
import ru.elementcraft.commons.__libraries__.org.redisson.api.search.aggregate.GroupParams;
import ru.elementcraft.commons.__libraries__.org.redisson.api.search.aggregate.AggregationResult;
import ru.elementcraft.commons.__libraries__.org.redisson.api.search.aggregate.AggregationOptions;
import java.math.BigDecimal;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.decoder.SearchResultDecoder;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.RedisStrictCommand;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.decoder.ListMultiDecoder2;
import ru.elementcraft.commons.__libraries__.org.redisson.codec.CompositeCodec;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.decoder.ObjectMapReplayDecoder;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.decoder.ObjectListReplayDecoder;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.decoder.SearchResultDecoderV2;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.decoder.MultiDecoder;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.redisson.api.search.query.ReturnAttribute;
import ru.elementcraft.commons.__libraries__.org.redisson.api.search.query.GeoFilterParams;
import ru.elementcraft.commons.__libraries__.org.redisson.api.search.query.NumericFilterParams;
import ru.elementcraft.commons.__libraries__.org.redisson.api.search.query.QueryFilter;
import ru.elementcraft.commons.__libraries__.org.redisson.api.search.query.SearchResult;
import ru.elementcraft.commons.__libraries__.org.redisson.api.search.query.QueryOptions;
import ru.elementcraft.commons.__libraries__.org.redisson.api.search.index.TextIndexParams;
import ru.elementcraft.commons.__libraries__.org.redisson.api.search.index.TagIndexParams;
import ru.elementcraft.commons.__libraries__.org.redisson.api.search.index.GeoIndexParams;
import ru.elementcraft.commons.__libraries__.org.redisson.api.search.index.GeoIndex;
import ru.elementcraft.commons.__libraries__.org.redisson.api.search.index.SortMode;
import ru.elementcraft.commons.__libraries__.org.redisson.api.search.index.NumericIndexParams;
import ru.elementcraft.commons.__libraries__.org.redisson.api.search.index.NumericIndex;
import ru.elementcraft.commons.__libraries__.org.redisson.api.search.index.FlatVectorIndexParams;
import ru.elementcraft.commons.__libraries__.org.redisson.api.search.index.FlatVectorIndex;
import ru.elementcraft.commons.__libraries__.org.redisson.api.search.index.HNSWVectorIndexParams;
import ru.elementcraft.commons.__libraries__.org.redisson.api.search.index.HNSWVectorIndex;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.RedisCommand;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.RedisCommands;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.StringCodec;
import java.util.Collection;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RFuture;
import ru.elementcraft.commons.__libraries__.org.redisson.api.search.index.FieldIndex;
import ru.elementcraft.commons.__libraries__.org.redisson.api.search.index.IndexOptions;
import ru.elementcraft.commons.__libraries__.org.redisson.command.CommandAsyncExecutor;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.Codec;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RSearch;

public class RedissonSearch implements RSearch
{
    private final Codec codec;
    private final CommandAsyncExecutor commandExecutor;
    
    public RedissonSearch(final CommandAsyncExecutor commandExecutor) {
        this.codec = commandExecutor.getServiceManager().getCfg().getCodec();
        this.commandExecutor = commandExecutor;
    }
    
    public RedissonSearch(final Codec codec, final CommandAsyncExecutor commandExecutor) {
        this.codec = commandExecutor.getServiceManager().getCodec(codec);
        this.commandExecutor = commandExecutor;
    }
    
    @Override
    public void createIndex(final String indexName, final IndexOptions options, final FieldIndex... fields) {
        this.commandExecutor.get(this.createIndexAsync(indexName, options, fields));
    }
    
    @Override
    public RFuture<Void> createIndexAsync(final String indexName, final IndexOptions options, final FieldIndex... fields) {
        if (fields.length == 0) {
            throw new IllegalArgumentException("At least one field index should be defined");
        }
        final List<Object> args = new ArrayList<Object>();
        args.add(indexName);
        if (options.getOn() != null) {
            args.add("ON");
            args.add(options.getOn());
        }
        if (!options.getPrefix().isEmpty()) {
            args.add("PREFIX");
            args.add(options.getPrefix().size());
            args.addAll(options.getPrefix());
        }
        if (options.getFilter() != null) {
            args.add("FILTER");
            args.add(options.getFilter());
        }
        if (options.getLanguage() != null) {
            args.add("LANGUAGE");
            args.add(options.getLanguage());
        }
        if (options.getLanguageField() != null) {
            args.add("LANGUAGE_FIELD");
            args.add(options.getLanguageField());
        }
        if (options.getScore() != null) {
            args.add("SCORE");
            args.add(options.getScore());
        }
        if (options.getScoreField() != null) {
            args.add("SCORE_FIELD");
            args.add(options.getScoreField());
        }
        if (options.getPayloadField() != null) {
            args.add("PAYLOAD_FIELD");
            args.add(options.getPayloadField());
        }
        if (options.isMaxTextFields()) {
            args.add("MAXTEXTFIELDS");
        }
        if (options.getTemporary() != null) {
            args.add("TEMPORARY");
            args.add(options.getTemporary());
        }
        if (options.isNoOffsets()) {
            args.add("NOOFFSETS");
        }
        if (options.isNoHL()) {
            args.add("NOHL");
        }
        if (options.isNoFields()) {
            args.add("NOFIELDS");
        }
        if (options.isNoFreqs()) {
            args.add("NOFREQS");
        }
        if (options.getStopwords() != null) {
            args.add("STOPWORDS");
            if (options.getStopwords().isEmpty()) {
                args.add(0);
            }
            else {
                args.add(options.getStopwords().size());
                args.addAll(options.getStopwords());
            }
        }
        if (options.isSkipInitialScan()) {
            args.add("SKIPINITIALSCAN");
        }
        args.add("SCHEMA");
        for (final FieldIndex field : fields) {
            addTextIndex(args, field);
            addTagIndex(args, field);
            addGeoIndex(args, field);
            addNumericIndex(args, field);
            addFlatVectorIndex(args, field);
            addHNSWVectorIndex(args, field);
        }
        return this.commandExecutor.writeAsync(indexName, StringCodec.INSTANCE, RedisCommands.FT_CREATE, args.toArray());
    }
    
    private static void addHNSWVectorIndex(final List<Object> args, final FieldIndex field) {
        if (field instanceof HNSWVectorIndex) {
            final HNSWVectorIndexParams params = (HNSWVectorIndexParams)field;
            args.add(params.getFieldName());
            if (params.getAs() != null) {
                args.add("AS");
                args.add(params.getAs());
            }
            args.add("VECTOR");
            args.add("HNSW");
            args.add(params.getCount() * 2);
            args.add("TYPE");
            args.add(params.getType());
            args.add("DIM");
            args.add(params.getDim());
            args.add("DISTANCE_METRIC");
            args.add(params.getDistanceMetric());
            if (params.getInitialCap() != null) {
                args.add("INITIAL_CAP");
                args.add(params.getInitialCap());
            }
            if (params.getM() != null) {
                args.add("M");
                args.add(params.getM());
            }
            if (params.getEfConstruction() != null) {
                args.add("EF_CONSTRUCTION");
                args.add(params.getEfConstruction());
            }
            if (params.getEfRuntime() != null) {
                args.add("EF_RUNTIME");
                args.add(params.getEfRuntime());
            }
            if (params.getEpsilon() != null) {
                args.add("EPSILON");
                args.add(params.getEpsilon());
            }
        }
    }
    
    private static void addFlatVectorIndex(final List<Object> args, final FieldIndex field) {
        if (field instanceof FlatVectorIndex) {
            final FlatVectorIndexParams params = (FlatVectorIndexParams)field;
            args.add(params.getFieldName());
            if (params.getAs() != null) {
                args.add("AS");
                args.add(params.getAs());
            }
            args.add("VECTOR");
            args.add("FLAT");
            args.add(params.getCount() * 2);
            args.add("TYPE");
            args.add(params.getType());
            args.add("DIM");
            args.add(params.getDim());
            args.add("DISTANCE_METRIC");
            args.add(params.getDistanceMetric());
            if (params.getInitialCapacity() != null) {
                args.add("INITIAL_CAP");
                args.add(params.getInitialCapacity());
            }
            if (params.getBlockSize() != null) {
                args.add("BLOCK_SIZE");
                args.add(params.getBlockSize());
            }
        }
    }
    
    private static void addNumericIndex(final List<Object> args, final FieldIndex field) {
        if (field instanceof NumericIndex) {
            final NumericIndexParams params = (NumericIndexParams)field;
            args.add(params.getFieldName());
            if (params.getAs() != null) {
                args.add("AS");
                args.add(params.getAs());
            }
            args.add("NUMERIC");
            if (params.getSortMode() != null) {
                args.add("SORTABLE");
                if (params.getSortMode() == SortMode.UNNORMALIZED) {
                    args.add("UNF");
                }
            }
            if (params.isNoIndex()) {
                args.add("NOINDEX");
            }
            if (params.isIndexMissing()) {
                args.add("INDEXMISSING");
            }
        }
    }
    
    private static void addGeoIndex(final List<Object> args, final FieldIndex field) {
        if (field instanceof GeoIndex) {
            final GeoIndexParams params = (GeoIndexParams)field;
            args.add(params.getFieldName());
            if (params.getAs() != null) {
                args.add("AS");
                args.add(params.getAs());
            }
            args.add("GEO");
            if (params.getSortMode() != null) {
                args.add("SORTABLE");
                if (params.getSortMode() == SortMode.UNNORMALIZED) {
                    args.add("UNF");
                }
            }
            if (params.isNoIndex()) {
                args.add("NOINDEX");
            }
            if (params.isIndexMissing()) {
                args.add("INDEXMISSING");
            }
        }
    }
    
    private static void addTagIndex(final List<Object> args, final FieldIndex field) {
        if (field instanceof TagIndexParams) {
            final TagIndexParams params = (TagIndexParams)field;
            args.add(params.getFieldName());
            if (params.getAs() != null) {
                args.add("AS");
                args.add(params.getAs());
            }
            args.add("TAG");
            if (params.isCaseSensitive()) {
                args.add("CASESENSITIVE");
            }
            if (params.getSeparator() != null) {
                args.add("SEPARATOR");
                args.add(params.getSeparator());
            }
            if (params.isWithSuffixTrie()) {
                args.add("WITHSUFFIXTRIE");
            }
            if (params.getSortMode() != null) {
                args.add("SORTABLE");
                if (params.getSortMode() == SortMode.UNNORMALIZED) {
                    args.add("UNF");
                }
            }
            if (params.isNoIndex()) {
                args.add("NOINDEX");
            }
            if (params.isIndexEmpty()) {
                args.add("INDEXEMPTY");
            }
            if (params.isIndexMissing()) {
                args.add("INDEXMISSING");
            }
        }
    }
    
    private static void addTextIndex(final List<Object> args, final FieldIndex field) {
        if (field instanceof TextIndexParams) {
            final TextIndexParams params = (TextIndexParams)field;
            args.add(params.getFieldName());
            if (params.getAs() != null) {
                args.add("AS");
                args.add(params.getAs());
            }
            args.add("TEXT");
            if (params.isNoStem()) {
                args.add("NOSTEM");
            }
            if (params.getMatcher() != null) {
                args.add("PHONETIC");
                args.add(params.getMatcher());
            }
            if (params.getWeight() != null) {
                args.add("WEIGHT");
                args.add(params.getWeight());
            }
            if (params.isWithSuffixTrie()) {
                args.add("WITHSUFFIXTRIE");
            }
            if (params.getSortMode() != null) {
                args.add("SORTABLE");
                if (params.getSortMode() == SortMode.UNNORMALIZED) {
                    args.add("UNF");
                }
            }
            if (params.isNoIndex()) {
                args.add("NOINDEX");
            }
            if (params.isIndexEmpty()) {
                args.add("INDEXEMPTY");
            }
            if (params.isIndexMissing()) {
                args.add("INDEXMISSING");
            }
        }
    }
    
    @Override
    public SearchResult search(final String indexName, final String query, final QueryOptions options) {
        return this.commandExecutor.get(this.searchAsync(indexName, query, options));
    }
    
    @Override
    public RFuture<SearchResult> searchAsync(final String indexName, final String query, final QueryOptions options) {
        final List<Object> args = new ArrayList<Object>();
        args.add(indexName);
        args.add(query);
        if (options.isNoContent()) {
            args.add("NOCONTENT");
        }
        if (options.isVerbatim()) {
            args.add("VERBATIM");
        }
        if (options.isNoStopwords()) {
            args.add("NOSTOPWORDS");
        }
        if (options.isWithScores()) {
            args.add("WITHSCORES");
        }
        if (options.isWithSortKeys()) {
            args.add("WITHSORTKEYS");
        }
        for (final QueryFilter filter : options.getFilters()) {
            if (filter instanceof NumericFilterParams) {
                final NumericFilterParams params = (NumericFilterParams)filter;
                args.add("FILTER");
                args.add(params.getFieldName());
                args.add(this.value(params.getMin(), params.isMinExclusive()));
                args.add(this.value(params.getMax(), params.isMaxExclusive()));
            }
        }
        for (final QueryFilter filter : options.getFilters()) {
            if (filter instanceof GeoFilterParams) {
                final GeoFilterParams params2 = (GeoFilterParams)filter;
                args.add("GEOFILTER");
                args.add(params2.getFieldName());
                args.add(params2.getLongitude());
                args.add(params2.getLatitude());
                args.add(params2.getRadius());
                args.add(params2.getUnit());
            }
        }
        if (!options.getInKeys().isEmpty()) {
            args.add("INKEYS");
            args.add(options.getInKeys().size());
            args.addAll(options.getInKeys());
        }
        if (!options.getInFields().isEmpty()) {
            args.add("INFIELDS");
            args.add(options.getInFields().size());
            args.addAll(options.getInFields());
        }
        if (!options.getReturnAttributes().isEmpty()) {
            args.add("RETURN");
            args.add(options.getReturnAttributes().size());
            final int pos = args.size() - 1;
            int amount = 0;
            for (final ReturnAttribute attr : options.getReturnAttributes()) {
                args.add(attr.getIdentifier());
                ++amount;
                if (attr.getProperty() != null) {
                    args.add("AS");
                    args.add(attr.getProperty());
                    amount += 2;
                }
            }
            args.set(pos, amount);
        }
        if (options.getSummarize() != null) {
            args.add("SUMMARIZE");
            if (!options.getSummarize().getFields().isEmpty()) {
                args.add("FIELDS");
                args.add(options.getSummarize().getFields().size());
                args.addAll(options.getSummarize().getFields());
            }
            if (options.getSummarize().getFragsNum() != null) {
                args.add("FRAGS");
                args.add(options.getSummarize().getFragsNum());
            }
            if (options.getSummarize().getFragSize() != null) {
                args.add("LEN");
                args.add(options.getSummarize().getFragSize());
            }
            if (options.getSummarize().getSeparator() != null) {
                args.add("SEPARATOR");
                args.add(options.getSummarize().getSeparator());
            }
        }
        if (options.getHighlight() != null) {
            args.add("HIGHLIGHT");
            if (!options.getHighlight().getFields().isEmpty()) {
                args.add("FIELDS");
                args.add(options.getHighlight().getFields().size());
                args.addAll(options.getHighlight().getFields());
            }
            if (options.getHighlight().getOpenTag() != null && options.getHighlight().getCloseTag() != null) {
                args.add("TAGS");
                args.add(options.getHighlight().getOpenTag());
                args.add(options.getHighlight().getCloseTag());
            }
        }
        if (options.getSlop() != null) {
            args.add("SLOP");
            args.add(options.getSlop());
        }
        if (options.getTimeout() != null) {
            args.add("TIMEOUT");
            args.add(options.getTimeout());
        }
        if (options.isInOrder()) {
            args.add("INORDER");
        }
        if (options.getLanguage() != null) {
            args.add("LANGUAGE");
            args.add(options.getLanguage());
        }
        if (options.getExpander() != null) {
            args.add("EXPANDER");
            args.add(options.getExpander());
        }
        if (options.getScorer() != null) {
            args.add("SCORER");
            args.add(options.getScorer());
        }
        if (options.isExplainScore()) {
            args.add("EXPLAINSCORE");
        }
        if (options.getSortBy() != null) {
            args.add("SORTBY");
            args.add(options.getSortBy());
            if (options.getSortOrder() != null) {
                args.add(options.getSortOrder());
            }
            if (options.isWithCount()) {
                args.add("WITHCOUNT");
            }
        }
        if (options.getOffset() != null && options.getCount() != null) {
            args.add("LIMIT");
            args.add(options.getOffset());
            args.add(options.getCount());
        }
        if (!options.getParams().isEmpty()) {
            if (options.getDialect() == null || options.getDialect() < 2) {
                throw new IllegalArgumentException("When use 'PARAMS', you should set DIALECT to 2 or greater than 2.");
            }
            args.add("PARAMS");
            args.add(options.getParams().size() * 2);
            for (final Map.Entry<String, Object> entry : options.getParams().entrySet()) {
                args.add(entry.getKey());
                args.add(entry.getValue());
            }
        }
        if (options.getDialect() != null) {
            args.add("DIALECT");
            args.add(options.getDialect());
        }
        RedisStrictCommand<SearchResult> command;
        if (this.commandExecutor.getServiceManager().isResp3()) {
            command = new RedisStrictCommand<SearchResult>("FT.SEARCH", (MultiDecoder<SearchResult>)new ListMultiDecoder2((MultiDecoder<?>[])new MultiDecoder[] { new SearchResultDecoderV2(), new ObjectListReplayDecoder(), new ObjectMapReplayDecoder(), new ObjectMapReplayDecoder(new CompositeCodec(StringCodec.INSTANCE, this.codec)) }));
        }
        else {
            command = new RedisStrictCommand<SearchResult>("FT.SEARCH", (MultiDecoder<SearchResult>)new ListMultiDecoder2((MultiDecoder<?>[])new MultiDecoder[] { new SearchResultDecoder(), new ObjectMapReplayDecoder(new CompositeCodec(StringCodec.INSTANCE, this.codec)), new ObjectListReplayDecoder() }));
        }
        return this.commandExecutor.writeAsync(indexName, StringCodec.INSTANCE, command, args.toArray());
    }
    
    private String value(final double score, final boolean exclusive) {
        final StringBuilder element = new StringBuilder();
        if (Double.isInfinite(score)) {
            if (score > 0.0) {
                element.append("+inf");
            }
            else {
                element.append("-inf");
            }
        }
        else {
            if (exclusive) {
                element.append("(");
            }
            element.append(BigDecimal.valueOf(score).toPlainString());
        }
        return element.toString();
    }
    
    @Override
    public AggregationResult aggregate(final String indexName, final String query, final AggregationOptions options) {
        return this.commandExecutor.get(this.aggregateAsync(indexName, query, options));
    }
    
    @Override
    public RFuture<AggregationResult> aggregateAsync(final String indexName, final String query, final AggregationOptions options) {
        final List<Object> args = new ArrayList<Object>();
        args.add(indexName);
        args.add(query);
        if (options.isVerbatim()) {
            args.add("VERBATIM");
        }
        if (!options.getLoad().isEmpty()) {
            args.add("LOAD");
            args.add(options.getLoad().size());
            args.addAll(options.getLoad());
        }
        if (options.getTimeout() != null) {
            args.add("TIMEOUT");
            args.add(options.getTimeout());
        }
        if (options.isLoadAll()) {
            args.add("LOAD");
            args.add("*");
        }
        for (final GroupParams group : options.getGroupByParams()) {
            args.add("GROUPBY");
            args.add(group.getFieldNames().size());
            args.addAll(group.getFieldNames());
            for (final Reducer reducer : group.getReducers()) {
                args.add("REDUCE");
                final ReducerParams params = (ReducerParams)reducer;
                args.add(params.getFunctionName());
                args.add(params.getArgs().size());
                args.addAll(params.getArgs());
                if (params.getAs() != null) {
                    args.add("AS");
                    args.add(params.getAs());
                }
            }
        }
        if (!options.getSortedByFields().isEmpty()) {
            args.add("SORTBY");
            args.add(options.getSortedByFields().size() * 2);
            for (final SortedField sortedByField : options.getSortedByFields()) {
                args.add(sortedByField.getName());
                args.add(sortedByField.getOrder());
            }
            if (options.getSortedByMax() != null) {
                args.add("MAX");
                args.add(options.getSortedByMax());
            }
            if (options.isSortedByWithCount()) {
                args.add("WITHCOUNT");
            }
        }
        for (final Expression expression : options.getExpressions()) {
            args.add("APPLY");
            args.add(expression.getValue());
            args.add("AS");
            args.add(expression.getAs());
        }
        if (options.getOffset() != null && options.getCount() != null) {
            args.add("LIMIT");
            args.add(options.getOffset());
            args.add(options.getCount());
        }
        if (options.getFilter() != null) {
            args.add("FILTER");
            args.add(options.getFilter());
        }
        if (options.isWithCursor()) {
            args.add("WITHCURSOR");
            if (options.getCursorCount() != null) {
                args.add("COUNT");
                args.add(options.getCursorCount());
            }
            if (options.getCursorMaxIdle() != null) {
                args.add("MAXIDLE");
                args.add(options.getCursorMaxIdle());
            }
        }
        if (!options.getParams().isEmpty()) {
            args.add("PARAMS");
            args.add(options.getParams().size() * 2);
            for (final Map.Entry<String, Object> entry : options.getParams().entrySet()) {
                args.add(entry.getKey());
                args.add(entry.getValue());
            }
        }
        if (options.getDialect() != null) {
            args.add("DIALECT");
            args.add(options.getDialect());
        }
        final int reducers = options.getGroupByParams().stream().mapToInt(g -> g.getReducers().size()).sum();
        RedisStrictCommand<AggregationResult> command;
        if (this.commandExecutor.getServiceManager().isResp3()) {
            if (options.isWithCursor()) {
                command = new RedisStrictCommand<AggregationResult>("FT.AGGREGATE", (MultiDecoder<AggregationResult>)new ListMultiDecoder2((MultiDecoder<?>[])new MultiDecoder[] { new AggregationCursorResultDecoderV2(), new ObjectListReplayDecoder(), new ObjectListReplayDecoder(), new ObjectMapReplayDecoder(), new AggregationEntryDecoder(new CompositeCodec(StringCodec.INSTANCE, this.codec), reducers) }));
            }
            else {
                command = new RedisStrictCommand<AggregationResult>("FT.AGGREGATE", (MultiDecoder<AggregationResult>)new ListMultiDecoder2((MultiDecoder<?>[])new MultiDecoder[] { new AggregationResultDecoderV2(), new ObjectListReplayDecoder(), new ObjectMapReplayDecoder(), new AggregationEntryDecoder(new CompositeCodec(StringCodec.INSTANCE, this.codec), reducers) }));
            }
        }
        else if (options.isWithCursor()) {
            command = new RedisStrictCommand<AggregationResult>("FT.AGGREGATE", (MultiDecoder<AggregationResult>)new ListMultiDecoder2((MultiDecoder<?>[])new MultiDecoder[] { new AggregationCursorResultDecoder(), new ObjectListReplayDecoder(), new AggregationEntryDecoder(new CompositeCodec(StringCodec.INSTANCE, this.codec), reducers) }));
        }
        else {
            command = new RedisStrictCommand<AggregationResult>("FT.AGGREGATE", (MultiDecoder<AggregationResult>)new ListMultiDecoder2((MultiDecoder<?>[])new MultiDecoder[] { new AggregationResultDecoder(), new AggregationEntryDecoder(new CompositeCodec(StringCodec.INSTANCE, this.codec), reducers), new ObjectListReplayDecoder() }));
        }
        return this.commandExecutor.writeAsync(indexName, StringCodec.INSTANCE, command, args.toArray());
    }
    
    @Override
    public void addAlias(final String alias, final String indexName) {
        this.commandExecutor.get(this.addAliasAsync(alias, indexName));
    }
    
    @Override
    public RFuture<Void> addAliasAsync(final String alias, final String indexName) {
        return this.commandExecutor.writeAsync(alias, StringCodec.INSTANCE, RedisCommands.FT_ALIASADD, alias, indexName);
    }
    
    @Override
    public void delAlias(final String alias) {
        this.commandExecutor.get(this.delAliasAsync(alias));
    }
    
    @Override
    public RFuture<Void> delAliasAsync(final String alias) {
        return this.commandExecutor.writeAsync(alias, StringCodec.INSTANCE, RedisCommands.FT_ALIASDEL, alias);
    }
    
    @Override
    public void updateAlias(final String alias, final String indexName) {
        this.commandExecutor.get(this.updateAliasAsync(alias, indexName));
    }
    
    @Override
    public RFuture<Void> updateAliasAsync(final String alias, final String indexName) {
        return this.commandExecutor.writeAsync(alias, StringCodec.INSTANCE, RedisCommands.FT_ALIASUPDATE, alias, indexName);
    }
    
    @Override
    public void alter(final String indexName, final boolean skipInitialScan, final FieldIndex... fields) {
        this.commandExecutor.get(this.alterAsync(indexName, skipInitialScan, fields));
    }
    
    @Override
    public RFuture<Void> alterAsync(final String indexName, final boolean skipInitialScan, final FieldIndex... fields) {
        final List<Object> args = new ArrayList<Object>();
        args.add(indexName);
        if (skipInitialScan) {
            args.add("SKIPINITIALSCAN");
        }
        args.add("SCHEMA");
        for (final FieldIndex field : fields) {
            args.add("ADD");
            addTextIndex(args, field);
            addTagIndex(args, field);
            addGeoIndex(args, field);
            addNumericIndex(args, field);
            addFlatVectorIndex(args, field);
            addHNSWVectorIndex(args, field);
        }
        return this.commandExecutor.writeAsync(indexName, StringCodec.INSTANCE, RedisCommands.FT_ALTER, args.toArray());
    }
    
    @Override
    public Map<String, String> getConfig(final String parameter) {
        return this.commandExecutor.get(this.getConfigAsync(parameter));
    }
    
    @Override
    public RFuture<Map<String, String>> getConfigAsync(final String parameter) {
        return this.commandExecutor.readAsync((String)null, StringCodec.INSTANCE, RedisCommands.FT_CONFIG_GET, parameter);
    }
    
    @Override
    public void setConfig(final String parameter, final String value) {
        this.commandExecutor.get(this.setConfigAsync(parameter, value));
    }
    
    @Override
    public RFuture<Void> setConfigAsync(final String parameter, final String value) {
        return this.commandExecutor.writeAsync((String)null, StringCodec.INSTANCE, RedisCommands.FT_CONFIG_SET, parameter, value);
    }
    
    @Override
    public void delCursor(final String indexName, final long cursorId) {
        this.commandExecutor.get(this.delCursorAsync(indexName, cursorId));
    }
    
    @Override
    public RFuture<Void> delCursorAsync(final String indexName, final long cursorId) {
        return this.commandExecutor.writeAsync((String)null, StringCodec.INSTANCE, RedisCommands.FT_CURSOR_DEL, indexName, cursorId);
    }
    
    @Override
    public AggregationResult readCursor(final String indexName, final long cursorId) {
        return this.commandExecutor.get(this.readCursorAsync(indexName, cursorId));
    }
    
    @Override
    public RFuture<AggregationResult> readCursorAsync(final String indexName, final long cursorId) {
        RedisStrictCommand command;
        if (this.commandExecutor.getServiceManager().isResp3()) {
            command = new RedisStrictCommand("FT.CURSOR", "READ", (MultiDecoder<T>)new ListMultiDecoder2((MultiDecoder<?>[])new MultiDecoder[] { new AggregationCursorResultDecoderV2(), new ObjectListReplayDecoder(), new ObjectListReplayDecoder(), new ObjectMapReplayDecoder(), new ObjectMapReplayDecoder(new CompositeCodec(StringCodec.INSTANCE, this.codec)) }));
        }
        else {
            command = new RedisStrictCommand("FT.CURSOR", "READ", (MultiDecoder<T>)new ListMultiDecoder2((MultiDecoder<?>[])new MultiDecoder[] { new AggregationCursorResultDecoder(), new ObjectListReplayDecoder(), new ObjectMapReplayDecoder(new CompositeCodec(StringCodec.INSTANCE, this.codec)) }));
        }
        return this.commandExecutor.writeAsync(indexName, StringCodec.INSTANCE, (RedisCommand<Object>)command, indexName, cursorId);
    }
    
    @Override
    public AggregationResult readCursor(final String indexName, final long cursorId, final int count) {
        return this.commandExecutor.get(this.readCursorAsync(indexName, cursorId, count));
    }
    
    @Override
    public RFuture<AggregationResult> readCursorAsync(final String indexName, final long cursorId, final int count) {
        final RedisStrictCommand command = new RedisStrictCommand("FT.CURSOR", "READ", (MultiDecoder<T>)new ListMultiDecoder2((MultiDecoder<?>[])new MultiDecoder[] { new AggregationCursorResultDecoder(), new ObjectListReplayDecoder(), new ObjectMapReplayDecoder(new CompositeCodec(StringCodec.INSTANCE, this.codec)) }));
        return this.commandExecutor.writeAsync(indexName, StringCodec.INSTANCE, (RedisCommand<Object>)command, indexName, cursorId, "COUNT", count);
    }
    
    @Override
    public long addDict(final String dictionary, final String... terms) {
        return this.commandExecutor.get(this.addDictAsync(dictionary, terms));
    }
    
    @Override
    public RFuture<Long> addDictAsync(final String dictionary, final String... terms) {
        final List<Object> args = new ArrayList<Object>();
        args.add(dictionary);
        args.addAll(Arrays.asList(terms));
        return this.commandExecutor.writeAsync(dictionary, LongCodec.INSTANCE, RedisCommands.FT_DICTADD, args.toArray());
    }
    
    @Override
    public long delDict(final String dictionary, final String... terms) {
        return this.commandExecutor.get(this.delDictAsync(dictionary, terms));
    }
    
    @Override
    public RFuture<Long> delDictAsync(final String dictionary, final String... terms) {
        final List<Object> args = new ArrayList<Object>();
        args.add(dictionary);
        args.addAll(Arrays.asList(terms));
        return this.commandExecutor.writeAsync(dictionary, LongCodec.INSTANCE, RedisCommands.FT_DICTDEL, args.toArray());
    }
    
    @Override
    public List<String> dumpDict(final String dictionary) {
        return this.commandExecutor.get(this.dumpDictAsync(dictionary));
    }
    
    @Override
    public RFuture<List<String>> dumpDictAsync(final String dictionary) {
        return this.commandExecutor.readAsync(dictionary, StringCodec.INSTANCE, RedisCommands.FT_DICTDUMP, dictionary);
    }
    
    @Override
    public void dropIndex(final String indexName) {
        this.commandExecutor.get(this.dropIndexAsync(indexName));
    }
    
    @Override
    public RFuture<Void> dropIndexAsync(final String indexName) {
        return this.commandExecutor.writeAsync((String)null, StringCodec.INSTANCE, RedisCommands.FT_DROPINDEX, indexName);
    }
    
    @Override
    public void dropIndexAndDocuments(final String indexName) {
        this.commandExecutor.get(this.dropIndexAndDocumentsAsync(indexName));
    }
    
    @Override
    public RFuture<Void> dropIndexAndDocumentsAsync(final String indexName) {
        return this.commandExecutor.writeAsync((String)null, StringCodec.INSTANCE, RedisCommands.FT_DROPINDEX, indexName, "DD");
    }
    
    @Override
    public IndexInfo info(final String indexName) {
        return this.commandExecutor.get(this.infoAsync(indexName));
    }
    
    @Override
    public RFuture<IndexInfo> infoAsync(final String indexName) {
        return this.commandExecutor.readAsync((String)null, StringCodec.INSTANCE, RedisCommands.FT_INFO, indexName);
    }
    
    @Override
    public Map<String, Map<String, Double>> spellcheck(final String indexName, final String query, final SpellcheckOptions options) {
        return this.commandExecutor.get(this.spellcheckAsync(indexName, query, options));
    }
    
    @Override
    public RFuture<Map<String, Map<String, Double>>> spellcheckAsync(final String indexName, final String query, final SpellcheckOptions options) {
        final List<Object> args = new ArrayList<Object>();
        args.add(indexName);
        args.add(query);
        if (options.getDistance() != null) {
            args.add("DISTANCE");
            args.add(options.getDistance());
        }
        if (options.getExcludedDictionary() != null) {
            args.add("TERMS");
            args.add("EXCLUDE");
            args.add(options.getExcludedDictionary());
            args.addAll(options.getExcludedTerms());
        }
        if (options.getIncludedDictionary() != null) {
            args.add("TERMS");
            args.add("INCLUDE");
            args.add(options.getIncludedDictionary());
            args.addAll(options.getIncludedTerms());
        }
        if (options.getDialect() != null) {
            args.add("DIALECT");
            args.add(options.getDialect());
        }
        RedisCommand<Map<String, Map<String, Object>>> command = RedisCommands.FT_SPELLCHECK;
        if (this.commandExecutor.getServiceManager().isResp3()) {
            command = new RedisCommand<Map<String, Map<String, Object>>>("FT.SPELLCHECK", (MultiDecoder<Map<String, Map<String, Object>>>)new ListMultiDecoder2((MultiDecoder<?>[])new MultiDecoder[] { new ListObjectDecoder(1), new ObjectMapReplayDecoder(), new ListFirstObjectDecoder(new EmptyMapConvertor()), new ObjectMapReplayDecoder(new CompositeCodec(StringCodec.INSTANCE, DoubleCodec.INSTANCE)) }));
        }
        return this.commandExecutor.readAsync(indexName, StringCodec.INSTANCE, command, args.toArray());
    }
    
    @Override
    public Map<String, List<String>> dumpSynonyms(final String indexName) {
        return this.commandExecutor.get(this.dumpSynonymsAsync(indexName));
    }
    
    @Override
    public RFuture<Map<String, List<String>>> dumpSynonymsAsync(final String indexName) {
        return this.commandExecutor.readAsync(indexName, StringCodec.INSTANCE, RedisCommands.FT_SYNDUMP, indexName);
    }
    
    @Override
    public void updateSynonyms(final String indexName, final String synonymGroupId, final String... terms) {
        this.commandExecutor.get(this.updateSynonymsAsync(indexName, synonymGroupId, terms));
    }
    
    @Override
    public RFuture<Void> updateSynonymsAsync(final String indexName, final String synonymGroupId, final String... terms) {
        final List<Object> args = new ArrayList<Object>();
        args.add(indexName);
        args.add(synonymGroupId);
        args.addAll(Arrays.asList(terms));
        return this.commandExecutor.writeAsync(indexName, StringCodec.INSTANCE, RedisCommands.FT_SYNUPDATE, args.toArray());
    }
    
    @Override
    public List<String> getIndexes() {
        return this.commandExecutor.get(this.getIndexesAsync());
    }
    
    @Override
    public RFuture<List<String>> getIndexesAsync() {
        return this.commandExecutor.readAsync((String)null, StringCodec.INSTANCE, RedisCommands.FT_LIST, new Object[0]);
    }
}
