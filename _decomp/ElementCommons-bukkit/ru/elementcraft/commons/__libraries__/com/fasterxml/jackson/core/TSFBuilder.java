// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core;

import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core.json.JsonWriteFeature;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core.json.JsonReadFeature;
import java.util.Collection;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core.util.JsonRecyclerPools;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core.util.JsonGeneratorDecorator;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core.io.OutputDecorator;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core.io.InputDecorator;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core.util.BufferRecycler;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core.util.RecyclerPool;

public abstract class TSFBuilder<F extends JsonFactory, B extends TSFBuilder<F, B>>
{
    protected static final int DEFAULT_FACTORY_FEATURE_FLAGS;
    protected static final int DEFAULT_PARSER_FEATURE_FLAGS;
    protected static final int DEFAULT_GENERATOR_FEATURE_FLAGS;
    protected int _factoryFeatures;
    protected int _streamReadFeatures;
    protected int _streamWriteFeatures;
    protected RecyclerPool<BufferRecycler> _recyclerPool;
    protected InputDecorator _inputDecorator;
    protected OutputDecorator _outputDecorator;
    protected StreamReadConstraints _streamReadConstraints;
    protected StreamWriteConstraints _streamWriteConstraints;
    protected ErrorReportConfiguration _errorReportConfiguration;
    protected List<JsonGeneratorDecorator> _generatorDecorators;
    
    protected TSFBuilder() {
        this(TSFBuilder.DEFAULT_FACTORY_FEATURE_FLAGS, TSFBuilder.DEFAULT_PARSER_FEATURE_FLAGS, TSFBuilder.DEFAULT_GENERATOR_FEATURE_FLAGS);
    }
    
    protected TSFBuilder(final JsonFactory base) {
        this(base._factoryFeatures, base._parserFeatures, base._generatorFeatures);
        this._inputDecorator = base._inputDecorator;
        this._outputDecorator = base._outputDecorator;
        this._streamReadConstraints = base._streamReadConstraints;
        this._streamWriteConstraints = base._streamWriteConstraints;
        this._errorReportConfiguration = base._errorReportConfiguration;
        this._generatorDecorators = _copy(base._generatorDecorators);
    }
    
    protected TSFBuilder(final int factoryFeatures, final int parserFeatures, final int generatorFeatures) {
        this._recyclerPool = JsonRecyclerPools.defaultPool();
        this._factoryFeatures = factoryFeatures;
        this._streamReadFeatures = parserFeatures;
        this._streamWriteFeatures = generatorFeatures;
        this._inputDecorator = null;
        this._outputDecorator = null;
        this._streamReadConstraints = StreamReadConstraints.defaults();
        this._streamWriteConstraints = StreamWriteConstraints.defaults();
        this._errorReportConfiguration = ErrorReportConfiguration.defaults();
        this._generatorDecorators = null;
    }
    
    protected static <T> List<T> _copy(final List<T> src) {
        if (src == null) {
            return src;
        }
        return new ArrayList<T>((Collection<? extends T>)src);
    }
    
    public int factoryFeaturesMask() {
        return this._factoryFeatures;
    }
    
    public int streamReadFeatures() {
        return this._streamReadFeatures;
    }
    
    public int streamWriteFeatures() {
        return this._streamWriteFeatures;
    }
    
    public RecyclerPool<BufferRecycler> recyclerPool() {
        return this._recyclerPool;
    }
    
    public InputDecorator inputDecorator() {
        return this._inputDecorator;
    }
    
    public OutputDecorator outputDecorator() {
        return this._outputDecorator;
    }
    
    public B enable(final JsonFactory.Feature f) {
        this._factoryFeatures |= f.getMask();
        return this._this();
    }
    
    public B disable(final JsonFactory.Feature f) {
        this._factoryFeatures &= ~f.getMask();
        return this._this();
    }
    
    public B configure(final JsonFactory.Feature f, final boolean state) {
        return state ? this.enable(f) : this.disable(f);
    }
    
    public B enable(final StreamReadFeature f) {
        this._streamReadFeatures |= f.mappedFeature().getMask();
        return this._this();
    }
    
    public B enable(final StreamReadFeature first, final StreamReadFeature... other) {
        this._streamReadFeatures |= first.mappedFeature().getMask();
        for (final StreamReadFeature f : other) {
            this._streamReadFeatures |= f.mappedFeature().getMask();
        }
        return this._this();
    }
    
    public B disable(final StreamReadFeature f) {
        this._streamReadFeatures &= ~f.mappedFeature().getMask();
        return this._this();
    }
    
    public B disable(final StreamReadFeature first, final StreamReadFeature... other) {
        this._streamReadFeatures &= ~first.mappedFeature().getMask();
        for (final StreamReadFeature f : other) {
            this._streamReadFeatures &= ~f.mappedFeature().getMask();
        }
        return this._this();
    }
    
    public B configure(final StreamReadFeature f, final boolean state) {
        return state ? this.enable(f) : this.disable(f);
    }
    
    public B enable(final StreamWriteFeature f) {
        this._streamWriteFeatures |= f.mappedFeature().getMask();
        return this._this();
    }
    
    public B enable(final StreamWriteFeature first, final StreamWriteFeature... other) {
        this._streamWriteFeatures |= first.mappedFeature().getMask();
        for (final StreamWriteFeature f : other) {
            this._streamWriteFeatures |= f.mappedFeature().getMask();
        }
        return this._this();
    }
    
    public B disable(final StreamWriteFeature f) {
        this._streamWriteFeatures &= ~f.mappedFeature().getMask();
        return this._this();
    }
    
    public B disable(final StreamWriteFeature first, final StreamWriteFeature... other) {
        this._streamWriteFeatures &= ~first.mappedFeature().getMask();
        for (final StreamWriteFeature f : other) {
            this._streamWriteFeatures &= ~f.mappedFeature().getMask();
        }
        return this._this();
    }
    
    public B configure(final StreamWriteFeature f, final boolean state) {
        return state ? this.enable(f) : this.disable(f);
    }
    
    public B enable(final JsonReadFeature f) {
        return this._failNonJSON(f);
    }
    
    public B enable(final JsonReadFeature first, final JsonReadFeature... other) {
        return this._failNonJSON(first);
    }
    
    public B disable(final JsonReadFeature f) {
        return this._failNonJSON(f);
    }
    
    public B disable(final JsonReadFeature first, final JsonReadFeature... other) {
        return this._failNonJSON(first);
    }
    
    public B configure(final JsonReadFeature f, final boolean state) {
        return this._failNonJSON(f);
    }
    
    private B _failNonJSON(final Object feature) {
        throw new IllegalArgumentException("Feature " + feature.getClass().getName() + "#" + feature.toString() + " not supported for non-JSON backend");
    }
    
    public B enable(final JsonWriteFeature f) {
        return this._failNonJSON(f);
    }
    
    public B enable(final JsonWriteFeature first, final JsonWriteFeature... other) {
        return this._failNonJSON(first);
    }
    
    public B disable(final JsonWriteFeature f) {
        return this._failNonJSON(f);
    }
    
    public B disable(final JsonWriteFeature first, final JsonWriteFeature... other) {
        return this._failNonJSON(first);
    }
    
    public B configure(final JsonWriteFeature f, final boolean state) {
        return this._failNonJSON(f);
    }
    
    public B recyclerPool(final RecyclerPool<BufferRecycler> p) {
        this._recyclerPool = Objects.requireNonNull(p);
        return this._this();
    }
    
    public B inputDecorator(final InputDecorator dec) {
        this._inputDecorator = dec;
        return this._this();
    }
    
    public B outputDecorator(final OutputDecorator dec) {
        this._outputDecorator = dec;
        return this._this();
    }
    
    public B addDecorator(final JsonGeneratorDecorator decorator) {
        if (this._generatorDecorators == null) {
            this._generatorDecorators = new ArrayList<JsonGeneratorDecorator>();
        }
        this._generatorDecorators.add(decorator);
        return this._this();
    }
    
    public B streamReadConstraints(final StreamReadConstraints streamReadConstraints) {
        this._streamReadConstraints = Objects.requireNonNull(streamReadConstraints);
        return this._this();
    }
    
    public B streamWriteConstraints(final StreamWriteConstraints streamWriteConstraints) {
        this._streamWriteConstraints = Objects.requireNonNull(streamWriteConstraints);
        return this._this();
    }
    
    public B errorReportConfiguration(final ErrorReportConfiguration errorReportConfiguration) {
        this._errorReportConfiguration = Objects.requireNonNull(errorReportConfiguration);
        return this._this();
    }
    
    public abstract F build();
    
    protected final B _this() {
        return (B)this;
    }
    
    protected void _legacyEnable(final JsonParser.Feature f) {
        if (f != null) {
            this._streamReadFeatures |= f.getMask();
        }
    }
    
    protected void _legacyDisable(final JsonParser.Feature f) {
        if (f != null) {
            this._streamReadFeatures &= ~f.getMask();
        }
    }
    
    protected void _legacyEnable(final JsonGenerator.Feature f) {
        if (f != null) {
            this._streamWriteFeatures |= f.getMask();
        }
    }
    
    protected void _legacyDisable(final JsonGenerator.Feature f) {
        if (f != null) {
            this._streamWriteFeatures &= ~f.getMask();
        }
    }
    
    static {
        DEFAULT_FACTORY_FEATURE_FLAGS = JsonFactory.Feature.collectDefaults();
        DEFAULT_PARSER_FEATURE_FLAGS = JsonParser.Feature.collectDefaults();
        DEFAULT_GENERATOR_FEATURE_FLAGS = JsonGenerator.Feature.collectDefaults();
    }
}
