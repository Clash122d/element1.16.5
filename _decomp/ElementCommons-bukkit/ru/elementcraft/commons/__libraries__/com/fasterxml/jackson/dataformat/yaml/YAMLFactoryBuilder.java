// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.dataformat.yaml;

import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core.StreamReadFeature;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core.JsonFactory;
import ru.elementcraft.commons.__libraries__.org.yaml.snakeyaml.LoaderOptions;
import ru.elementcraft.commons.__libraries__.org.yaml.snakeyaml.DumperOptions;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.dataformat.yaml.util.StringQuotingChecker;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core.TSFBuilder;

public class YAMLFactoryBuilder extends TSFBuilder<YAMLFactory, YAMLFactoryBuilder>
{
    protected int _formatGeneratorFeatures;
    protected int _formatParserFeatures;
    protected StringQuotingChecker _quotingChecker;
    protected DumperOptions.Version _version;
    protected LoaderOptions _loaderOptions;
    protected DumperOptions _dumperOptions;
    
    protected YAMLFactoryBuilder() {
        this._formatGeneratorFeatures = YAMLFactory.DEFAULT_YAML_GENERATOR_FEATURE_FLAGS;
    }
    
    public YAMLFactoryBuilder(final YAMLFactory base) {
        super(base);
        this._formatGeneratorFeatures = base._yamlGeneratorFeatures;
        this._formatParserFeatures = base._yamlParserFeatures;
        this._version = base._version;
        this._quotingChecker = base._quotingChecker;
    }
    
    public YAMLFactoryBuilder enable(final YAMLParser.Feature f) {
        this._formatParserFeatures |= f.getMask();
        return this;
    }
    
    public YAMLFactoryBuilder enable(final YAMLParser.Feature first, final YAMLParser.Feature... other) {
        this._formatParserFeatures |= first.getMask();
        for (final YAMLParser.Feature f : other) {
            this._formatParserFeatures |= f.getMask();
        }
        return this;
    }
    
    public YAMLFactoryBuilder disable(final YAMLParser.Feature f) {
        this._formatParserFeatures &= ~f.getMask();
        return this;
    }
    
    public YAMLFactoryBuilder disable(final YAMLParser.Feature first, final YAMLParser.Feature... other) {
        this._formatParserFeatures &= ~first.getMask();
        for (final YAMLParser.Feature f : other) {
            this._formatParserFeatures &= ~f.getMask();
        }
        return this;
    }
    
    public YAMLFactoryBuilder configure(final YAMLParser.Feature f, final boolean state) {
        return state ? this.enable(f) : this.disable(f);
    }
    
    public YAMLFactoryBuilder enable(final YAMLGenerator.Feature f) {
        this._formatGeneratorFeatures |= f.getMask();
        return this;
    }
    
    public YAMLFactoryBuilder enable(final YAMLGenerator.Feature first, final YAMLGenerator.Feature... other) {
        this._formatGeneratorFeatures |= first.getMask();
        for (final YAMLGenerator.Feature f : other) {
            this._formatGeneratorFeatures |= f.getMask();
        }
        return this;
    }
    
    public YAMLFactoryBuilder disable(final YAMLGenerator.Feature f) {
        this._formatGeneratorFeatures &= ~f.getMask();
        return this;
    }
    
    public YAMLFactoryBuilder disable(final YAMLGenerator.Feature first, final YAMLGenerator.Feature... other) {
        this._formatGeneratorFeatures &= ~first.getMask();
        for (final YAMLGenerator.Feature f : other) {
            this._formatGeneratorFeatures &= ~f.getMask();
        }
        return this;
    }
    
    public YAMLFactoryBuilder configure(final YAMLGenerator.Feature f, final boolean state) {
        return state ? this.enable(f) : this.disable(f);
    }
    
    public YAMLFactoryBuilder stringQuotingChecker(final StringQuotingChecker sqc) {
        this._quotingChecker = sqc;
        return this;
    }
    
    public YAMLFactoryBuilder yamlVersionToWrite(final DumperOptions.Version v) {
        this._version = v;
        return this;
    }
    
    public YAMLFactoryBuilder loaderOptions(final LoaderOptions loaderOptions) {
        this._loaderOptions = loaderOptions;
        if (!this._loaderOptions.isAllowDuplicateKeys()) {
            this.enable(StreamReadFeature.STRICT_DUPLICATE_DETECTION);
        }
        return this;
    }
    
    public YAMLFactoryBuilder dumperOptions(final DumperOptions dumperOptions) {
        this._dumperOptions = dumperOptions;
        return this;
    }
    
    public int formatParserFeaturesMask() {
        return this._formatParserFeatures;
    }
    
    public int formatGeneratorFeaturesMask() {
        return this._formatGeneratorFeatures;
    }
    
    public DumperOptions.Version yamlVersionToWrite() {
        return this._version;
    }
    
    public StringQuotingChecker stringQuotingChecker() {
        if (this._quotingChecker != null) {
            return this._quotingChecker;
        }
        return StringQuotingChecker.Default.instance();
    }
    
    public LoaderOptions loaderOptions() {
        return this._loaderOptions;
    }
    
    public DumperOptions dumperOptions() {
        return this._dumperOptions;
    }
    
    @Override
    public YAMLFactory build() {
        return new YAMLFactory(this);
    }
}
