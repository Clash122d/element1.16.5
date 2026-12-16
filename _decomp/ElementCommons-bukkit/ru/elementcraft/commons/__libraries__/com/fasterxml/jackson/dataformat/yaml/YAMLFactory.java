// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.dataformat.yaml;

import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core.JsonParseException;
import java.io.ByteArrayInputStream;
import java.io.InputStreamReader;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core.JsonParser;
import java.io.OutputStreamWriter;
import java.io.FileOutputStream;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core.JsonGenerator;
import java.io.Writer;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core.JsonEncoding;
import java.io.OutputStream;
import java.io.CharArrayReader;
import java.net.URL;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core.io.IOContext;
import java.io.InputStream;
import java.io.FileInputStream;
import java.io.File;
import java.io.Reader;
import java.io.StringReader;
import java.io.IOException;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core.format.MatchStrength;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core.format.InputAccessor;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core.Version;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core.TSFBuilder;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core.ObjectCodec;
import ru.elementcraft.commons.__libraries__.org.yaml.snakeyaml.LoaderOptions;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.dataformat.yaml.util.StringQuotingChecker;
import ru.elementcraft.commons.__libraries__.org.yaml.snakeyaml.DumperOptions;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core.JsonFactory;

public class YAMLFactory extends JsonFactory
{
    private static final long serialVersionUID = 1L;
    public static final String FORMAT_NAME_YAML = "YAML";
    protected static final int DEFAULT_YAML_PARSER_FEATURE_FLAGS;
    protected static final int DEFAULT_YAML_GENERATOR_FEATURE_FLAGS;
    private static final byte UTF8_BOM_1 = -17;
    private static final byte UTF8_BOM_2 = -69;
    private static final byte UTF8_BOM_3 = -65;
    protected int _yamlGeneratorFeatures;
    protected int _yamlParserFeatures;
    protected final DumperOptions.Version _version;
    protected final StringQuotingChecker _quotingChecker;
    protected final LoaderOptions _loaderOptions;
    protected final DumperOptions _dumperOptions;
    
    public YAMLFactory() {
        this((ObjectCodec)null);
    }
    
    public YAMLFactory(final ObjectCodec oc) {
        super(oc);
        this._yamlGeneratorFeatures = YAMLFactory.DEFAULT_YAML_GENERATOR_FEATURE_FLAGS;
        this._yamlParserFeatures = YAMLFactory.DEFAULT_YAML_PARSER_FEATURE_FLAGS;
        this._yamlGeneratorFeatures = YAMLFactory.DEFAULT_YAML_GENERATOR_FEATURE_FLAGS;
        this._yamlParserFeatures = YAMLFactory.DEFAULT_YAML_PARSER_FEATURE_FLAGS;
        this._version = null;
        this._quotingChecker = StringQuotingChecker.Default.instance();
        this._loaderOptions = null;
        this._dumperOptions = null;
    }
    
    public YAMLFactory(final YAMLFactory src, final ObjectCodec oc) {
        super(src, oc);
        this._yamlGeneratorFeatures = YAMLFactory.DEFAULT_YAML_GENERATOR_FEATURE_FLAGS;
        this._yamlParserFeatures = YAMLFactory.DEFAULT_YAML_PARSER_FEATURE_FLAGS;
        this._yamlGeneratorFeatures = src._yamlGeneratorFeatures;
        this._yamlParserFeatures = src._yamlParserFeatures;
        this._version = src._version;
        this._quotingChecker = src._quotingChecker;
        this._loaderOptions = src._loaderOptions;
        this._dumperOptions = src._dumperOptions;
    }
    
    protected YAMLFactory(final YAMLFactoryBuilder b) {
        super(b, false);
        this._yamlGeneratorFeatures = YAMLFactory.DEFAULT_YAML_GENERATOR_FEATURE_FLAGS;
        this._yamlParserFeatures = YAMLFactory.DEFAULT_YAML_PARSER_FEATURE_FLAGS;
        this._yamlGeneratorFeatures = b.formatGeneratorFeaturesMask();
        this._yamlParserFeatures = b.formatParserFeaturesMask();
        this._version = b.yamlVersionToWrite();
        this._quotingChecker = b.stringQuotingChecker();
        this._loaderOptions = b.loaderOptions();
        this._dumperOptions = b.dumperOptions();
    }
    
    @Override
    public YAMLFactoryBuilder rebuild() {
        return new YAMLFactoryBuilder(this);
    }
    
    public static YAMLFactoryBuilder builder() {
        return new YAMLFactoryBuilder();
    }
    
    @Override
    public YAMLFactory copy() {
        this._checkInvalidCopy(YAMLFactory.class);
        return new YAMLFactory(this, null);
    }
    
    @Override
    protected Object readResolve() {
        return new YAMLFactory(this, this._objectCodec);
    }
    
    @Override
    public Version version() {
        return PackageVersion.VERSION;
    }
    
    @Override
    public boolean canUseCharArrays() {
        return false;
    }
    
    @Override
    public Class<YAMLParser.Feature> getFormatReadFeatureType() {
        return YAMLParser.Feature.class;
    }
    
    @Override
    public Class<YAMLGenerator.Feature> getFormatWriteFeatureType() {
        return YAMLGenerator.Feature.class;
    }
    
    @Override
    public String getFormatName() {
        return "YAML";
    }
    
    @Override
    public MatchStrength hasFormat(final InputAccessor acc) throws IOException {
        if (!acc.hasMoreBytes()) {
            return MatchStrength.INCONCLUSIVE;
        }
        byte b = acc.nextByte();
        if (b == -17) {
            if (!acc.hasMoreBytes()) {
                return MatchStrength.INCONCLUSIVE;
            }
            if (acc.nextByte() != -69) {
                return MatchStrength.NO_MATCH;
            }
            if (!acc.hasMoreBytes()) {
                return MatchStrength.INCONCLUSIVE;
            }
            if (acc.nextByte() != -65) {
                return MatchStrength.NO_MATCH;
            }
            if (!acc.hasMoreBytes()) {
                return MatchStrength.INCONCLUSIVE;
            }
            b = acc.nextByte();
        }
        if (b == 45 && acc.hasMoreBytes() && acc.nextByte() == 45 && acc.hasMoreBytes() && acc.nextByte() == 45) {
            return MatchStrength.FULL_MATCH;
        }
        return MatchStrength.INCONCLUSIVE;
    }
    
    public final YAMLFactory configure(final YAMLGenerator.Feature f, final boolean state) {
        if (state) {
            this.enable(f);
        }
        else {
            this.disable(f);
        }
        return this;
    }
    
    public YAMLFactory enable(final YAMLGenerator.Feature f) {
        this._yamlGeneratorFeatures |= f.getMask();
        return this;
    }
    
    public YAMLFactory disable(final YAMLGenerator.Feature f) {
        this._yamlGeneratorFeatures &= ~f.getMask();
        return this;
    }
    
    public final boolean isEnabled(final YAMLGenerator.Feature f) {
        return (this._yamlGeneratorFeatures & f.getMask()) != 0x0;
    }
    
    @Override
    public int getFormatGeneratorFeatures() {
        return this._yamlGeneratorFeatures;
    }
    
    public final YAMLFactory configure(final YAMLParser.Feature f, final boolean state) {
        if (state) {
            this.enable(f);
        }
        else {
            this.disable(f);
        }
        return this;
    }
    
    public YAMLFactory enable(final YAMLParser.Feature f) {
        this._yamlParserFeatures |= f.getMask();
        return this;
    }
    
    public YAMLFactory disable(final YAMLParser.Feature f) {
        this._yamlParserFeatures &= ~f.getMask();
        return this;
    }
    
    public final boolean isEnabled(final YAMLParser.Feature f) {
        return (this._yamlParserFeatures & f.getMask()) != 0x0;
    }
    
    @Override
    public int getFormatParserFeatures() {
        return this._yamlParserFeatures;
    }
    
    @Override
    public YAMLParser createParser(final String content) throws IOException {
        return this.createParser(new StringReader(content));
    }
    
    @Override
    public YAMLParser createParser(final File f) throws IOException {
        final IOContext ctxt = this._createContext(this._createContentReference(f), true);
        return this._createParser(this._decorate(new FileInputStream(f), ctxt), ctxt);
    }
    
    @Override
    public YAMLParser createParser(final URL url) throws IOException {
        final IOContext ctxt = this._createContext(this._createContentReference(url), true);
        return this._createParser(this._decorate(this._optimizedStreamFromURL(url), ctxt), ctxt);
    }
    
    @Override
    public YAMLParser createParser(final InputStream in) throws IOException {
        final IOContext ctxt = this._createContext(this._createContentReference(in), false);
        return this._createParser(this._decorate(in, ctxt), ctxt);
    }
    
    @Override
    public YAMLParser createParser(final Reader r) throws IOException {
        final IOContext ctxt = this._createContext(this._createContentReference(r), false);
        return this._createParser(this._decorate(r, ctxt), ctxt);
    }
    
    @Override
    public YAMLParser createParser(final char[] data) throws IOException {
        return this.createParser(data, 0, data.length);
    }
    
    @Override
    public YAMLParser createParser(final char[] data, final int offset, final int len) throws IOException {
        return this.createParser(new CharArrayReader(data, offset, len));
    }
    
    @Override
    public YAMLParser createParser(final byte[] data) throws IOException {
        final IOContext ctxt = this._createContext(this._createContentReference(data), true);
        if (this._inputDecorator != null) {
            final InputStream in = this._inputDecorator.decorate(ctxt, data, 0, data.length);
            if (in != null) {
                return this._createParser(in, ctxt);
            }
        }
        return this._createParser(data, 0, data.length, ctxt);
    }
    
    @Override
    public YAMLParser createParser(final byte[] data, final int offset, final int len) throws IOException {
        final IOContext ctxt = this._createContext(this._createContentReference(data, offset, len), true);
        if (this._inputDecorator != null) {
            final InputStream in = this._inputDecorator.decorate(ctxt, data, offset, len);
            if (in != null) {
                return this._createParser(in, ctxt);
            }
        }
        return this._createParser(data, offset, len, ctxt);
    }
    
    @Override
    public YAMLGenerator createGenerator(final OutputStream out, final JsonEncoding enc) throws IOException {
        final IOContext ctxt = this._createContext(this._createContentReference(out), false);
        ctxt.setEncoding(enc);
        return this._createGenerator(this._createWriter(this._decorate(out, ctxt), enc, ctxt), ctxt);
    }
    
    @Override
    public YAMLGenerator createGenerator(final OutputStream out) throws IOException {
        final IOContext ctxt = this._createContext(this._createContentReference(out), false);
        return this._createGenerator(this._createWriter(this._decorate(out, ctxt), JsonEncoding.UTF8, ctxt), ctxt);
    }
    
    @Override
    public YAMLGenerator createGenerator(final Writer out) throws IOException {
        final IOContext ctxt = this._createContext(this._createContentReference(out), false);
        return this._createGenerator(this._decorate(out, ctxt), ctxt);
    }
    
    @Override
    public JsonGenerator createGenerator(final File f, final JsonEncoding enc) throws IOException {
        final OutputStream out = new FileOutputStream(f);
        final IOContext ctxt = this._createContext(this._createContentReference(f), true);
        ctxt.setEncoding(enc);
        return this._createGenerator(this._createWriter(this._decorate(out, ctxt), enc, ctxt), ctxt);
    }
    
    @Override
    protected YAMLParser _createParser(final InputStream in, final IOContext ctxt) throws IOException {
        return new YAMLParser(ctxt, this._parserFeatures, this._yamlParserFeatures, this._loaderOptions, this._objectCodec, this._createReader(in, null, ctxt));
    }
    
    @Override
    protected YAMLParser _createParser(final Reader r, final IOContext ctxt) throws IOException {
        return new YAMLParser(ctxt, this._parserFeatures, this._yamlParserFeatures, this._loaderOptions, this._objectCodec, r);
    }
    
    @Override
    protected YAMLParser _createParser(final char[] data, final int offset, final int len, final IOContext ctxt, final boolean recyclable) throws IOException {
        return new YAMLParser(ctxt, this._parserFeatures, this._yamlParserFeatures, this._loaderOptions, this._objectCodec, new CharArrayReader(data, offset, len));
    }
    
    @Override
    protected YAMLParser _createParser(final byte[] data, final int offset, final int len, final IOContext ctxt) throws IOException {
        return new YAMLParser(ctxt, this._parserFeatures, this._yamlParserFeatures, this._loaderOptions, this._objectCodec, this._createReader(data, offset, len, null, ctxt));
    }
    
    @Override
    protected YAMLGenerator _createGenerator(final Writer out, final IOContext ctxt) throws IOException {
        final int feats = this._yamlGeneratorFeatures;
        if (this._dumperOptions == null) {
            return new YAMLGenerator(ctxt, this._generatorFeatures, feats, this._quotingChecker, this._objectCodec, out, this._version);
        }
        return new YAMLGenerator(ctxt, this._generatorFeatures, feats, this._quotingChecker, this._objectCodec, out, this._dumperOptions);
    }
    
    @Override
    protected YAMLGenerator _createUTF8Generator(final OutputStream out, final IOContext ctxt) throws IOException {
        throw new IllegalStateException();
    }
    
    @Override
    protected Writer _createWriter(final OutputStream out, final JsonEncoding enc, final IOContext ctxt) throws IOException {
        if (enc == JsonEncoding.UTF8) {
            return new UTF8Writer(out);
        }
        return new OutputStreamWriter(out, enc.getJavaName());
    }
    
    protected Reader _createReader(final InputStream in, JsonEncoding enc, final IOContext ctxt) throws IOException {
        if (enc == null) {
            enc = JsonEncoding.UTF8;
        }
        if (enc == JsonEncoding.UTF8) {
            final boolean autoClose = ctxt.isResourceManaged() || this.isEnabled(JsonParser.Feature.AUTO_CLOSE_SOURCE);
            return new UTF8Reader(in, autoClose);
        }
        return new InputStreamReader(in, enc.getJavaName());
    }
    
    protected Reader _createReader(final byte[] data, final int offset, final int len, JsonEncoding enc, final IOContext ctxt) throws IOException {
        if (enc == null) {
            enc = JsonEncoding.UTF8;
        }
        if (enc == null || enc == JsonEncoding.UTF8) {
            return new UTF8Reader(data, offset, len, true);
        }
        final ByteArrayInputStream in = new ByteArrayInputStream(data, offset, len);
        return new InputStreamReader(in, enc.getJavaName());
    }
    
    static {
        DEFAULT_YAML_PARSER_FEATURE_FLAGS = YAMLParser.Feature.collectDefaults();
        DEFAULT_YAML_GENERATOR_FEATURE_FLAGS = YAMLGenerator.Feature.collectDefaults();
    }
}
