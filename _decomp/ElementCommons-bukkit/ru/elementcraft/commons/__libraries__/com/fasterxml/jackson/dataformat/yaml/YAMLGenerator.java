// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.dataformat.yaml;

import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core.FormatFeature;
import ru.elementcraft.commons.__libraries__.org.yaml.snakeyaml.nodes.Tag;
import ru.elementcraft.commons.__libraries__.org.yaml.snakeyaml.events.DocumentEndEvent;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.yaml.snakeyaml.events.DocumentStartEvent;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.org.yaml.snakeyaml.events.ScalarEvent;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core.Base64Variants;
import ru.elementcraft.commons.__libraries__.org.yaml.snakeyaml.events.AliasEvent;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core.Base64Variant;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core.JsonGenerationException;
import ru.elementcraft.commons.__libraries__.org.yaml.snakeyaml.events.MappingEndEvent;
import ru.elementcraft.commons.__libraries__.org.yaml.snakeyaml.events.MappingStartEvent;
import ru.elementcraft.commons.__libraries__.org.yaml.snakeyaml.events.SequenceEndEvent;
import ru.elementcraft.commons.__libraries__.org.yaml.snakeyaml.events.SequenceStartEvent;
import ru.elementcraft.commons.__libraries__.org.yaml.snakeyaml.events.StreamEndEvent;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core.SerializableString;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core.StreamWriteCapability;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core.util.JacksonFeatureSet;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core.FormatSchema;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core.JsonGenerator;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core.PrettyPrinter;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core.Version;
import java.io.IOException;
import ru.elementcraft.commons.__libraries__.org.yaml.snakeyaml.events.Event;
import ru.elementcraft.commons.__libraries__.org.yaml.snakeyaml.error.Mark;
import ru.elementcraft.commons.__libraries__.org.yaml.snakeyaml.events.StreamStartEvent;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core.ObjectCodec;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core.io.IOContext;
import ru.elementcraft.commons.__libraries__.org.yaml.snakeyaml.events.ImplicitTuple;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.dataformat.yaml.util.StringQuotingChecker;
import ru.elementcraft.commons.__libraries__.org.yaml.snakeyaml.emitter.Emitter;
import ru.elementcraft.commons.__libraries__.org.yaml.snakeyaml.DumperOptions;
import java.io.Writer;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core.StreamWriteConstraints;
import java.util.regex.Pattern;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core.base.GeneratorBase;

public class YAMLGenerator extends GeneratorBase
{
    protected static final long MIN_INT_AS_LONG = -2147483648L;
    protected static final long MAX_INT_AS_LONG = 2147483647L;
    protected static final Pattern PLAIN_NUMBER_P;
    protected static final String TAG_BINARY;
    protected final StreamWriteConstraints _streamWriteConstraints;
    protected int _formatFeatures;
    protected Writer _writer;
    protected DumperOptions _outputOptions;
    protected final DumperOptions.Version _docVersion;
    private static final DumperOptions.ScalarStyle STYLE_UNQUOTED_NAME;
    private static final DumperOptions.ScalarStyle STYLE_SCALAR;
    private static final DumperOptions.ScalarStyle STYLE_QUOTED;
    private static final DumperOptions.ScalarStyle STYLE_LITERAL;
    private static final DumperOptions.ScalarStyle STYLE_BASE64;
    private static final DumperOptions.ScalarStyle STYLE_PLAIN;
    protected Emitter _emitter;
    protected String _objectId;
    protected String _typeId;
    protected int _rootValueCount;
    protected final StringQuotingChecker _quotingChecker;
    private static final ImplicitTuple NO_TAGS;
    private static final ImplicitTuple EXPLICIT_TAGS;
    
    public YAMLGenerator(final IOContext ctxt, final int jsonFeatures, final int yamlFeatures, final StringQuotingChecker quotingChecker, final ObjectCodec codec, final Writer out, final DumperOptions.Version version) throws IOException {
        super(jsonFeatures, codec, ctxt);
        this._streamWriteConstraints = ctxt.streamWriteConstraints();
        this._formatFeatures = yamlFeatures;
        this._quotingChecker = ((quotingChecker == null) ? StringQuotingChecker.Default.instance() : quotingChecker);
        this._writer = out;
        this._docVersion = version;
        this._outputOptions = this.buildDumperOptions(jsonFeatures, yamlFeatures, version);
        this._emitter = new Emitter(this._writer, this._outputOptions);
        this._emit(new StreamStartEvent(null, null));
        this._emitStartDocument();
    }
    
    public YAMLGenerator(final IOContext ctxt, final int jsonFeatures, final int yamlFeatures, final StringQuotingChecker quotingChecker, final ObjectCodec codec, final Writer out, final DumperOptions dumperOptions) throws IOException {
        super(jsonFeatures, codec, ctxt);
        this._streamWriteConstraints = ctxt.streamWriteConstraints();
        this._formatFeatures = yamlFeatures;
        this._quotingChecker = ((quotingChecker == null) ? StringQuotingChecker.Default.instance() : quotingChecker);
        this._writer = out;
        this._docVersion = dumperOptions.getVersion();
        this._outputOptions = dumperOptions;
        this._emitter = new Emitter(this._writer, this._outputOptions);
        this._emit(new StreamStartEvent(null, null));
        this._emitStartDocument();
    }
    
    @Deprecated
    public YAMLGenerator(final IOContext ctxt, final int jsonFeatures, final int yamlFeatures, final ObjectCodec codec, final Writer out, final DumperOptions.Version version) throws IOException {
        this(ctxt, jsonFeatures, yamlFeatures, null, codec, out, version);
    }
    
    protected DumperOptions buildDumperOptions(final int jsonFeatures, final int yamlFeatures, final DumperOptions.Version version) {
        final DumperOptions opt = new DumperOptions();
        if (Feature.CANONICAL_OUTPUT.enabledIn(this._formatFeatures)) {
            opt.setCanonical(true);
        }
        else {
            opt.setCanonical(false);
            opt.setDefaultFlowStyle(DumperOptions.FlowStyle.BLOCK);
        }
        opt.setSplitLines(Feature.SPLIT_LINES.enabledIn(this._formatFeatures));
        if (Feature.INDENT_ARRAYS.enabledIn(this._formatFeatures)) {
            opt.setIndicatorIndent(1);
            opt.setIndent(2);
        }
        if (Feature.INDENT_ARRAYS_WITH_INDICATOR.enabledIn(this._formatFeatures)) {
            opt.setIndicatorIndent(2);
            opt.setIndentWithIndicator(true);
        }
        if (Feature.USE_PLATFORM_LINE_BREAKS.enabledIn(this._formatFeatures)) {
            opt.setLineBreak(DumperOptions.LineBreak.getPlatformLineBreak());
        }
        if (Feature.ALLOW_LONG_KEYS.enabledIn(this._formatFeatures)) {
            opt.setMaxSimpleKeyLength(1024);
        }
        return opt;
    }
    
    @Override
    public StreamWriteConstraints streamWriteConstraints() {
        return this._streamWriteConstraints;
    }
    
    @Override
    public Version version() {
        return PackageVersion.VERSION;
    }
    
    @Override
    public YAMLGenerator useDefaultPrettyPrinter() {
        return this;
    }
    
    @Override
    public YAMLGenerator setPrettyPrinter(final PrettyPrinter pp) {
        return this;
    }
    
    @Override
    public Object getOutputTarget() {
        return this._writer;
    }
    
    @Override
    public int getOutputBuffered() {
        return -1;
    }
    
    @Override
    public int getFormatFeatures() {
        return this._formatFeatures;
    }
    
    @Override
    public JsonGenerator overrideFormatFeatures(final int values, final int mask) {
        this._formatFeatures = ((this._formatFeatures & ~mask) | (values & mask));
        return this;
    }
    
    @Override
    public boolean canUseSchema(final FormatSchema schema) {
        return false;
    }
    
    @Override
    public boolean canWriteFormattedNumbers() {
        return true;
    }
    
    @Override
    public JacksonFeatureSet<StreamWriteCapability> getWriteCapabilities() {
        return YAMLGenerator.DEFAULT_TEXTUAL_WRITE_CAPABILITIES;
    }
    
    public YAMLGenerator enable(final Feature f) {
        this._formatFeatures |= f.getMask();
        return this;
    }
    
    public YAMLGenerator disable(final Feature f) {
        this._formatFeatures &= ~f.getMask();
        return this;
    }
    
    public final boolean isEnabled(final Feature f) {
        return (this._formatFeatures & f.getMask()) != 0x0;
    }
    
    public YAMLGenerator configure(final Feature f, final boolean state) {
        if (state) {
            this.enable(f);
        }
        else {
            this.disable(f);
        }
        return this;
    }
    
    @Override
    public final void writeFieldName(final String name) throws IOException {
        if (this._writeContext.writeFieldName(name) == 4) {
            this._reportError("Can not write a field name, expecting a value");
        }
        this._writeFieldName(name);
    }
    
    @Override
    public final void writeFieldName(final SerializableString name) throws IOException {
        if (this._writeContext.writeFieldName(name.getValue()) == 4) {
            this._reportError("Can not write a field name, expecting a value");
        }
        this._writeFieldName(name.getValue());
    }
    
    @Override
    public void writeFieldId(final long id) throws IOException {
        final String idStr = Long.valueOf(id).toString();
        if (this._writeContext.writeFieldName(idStr) == 4) {
            this._reportError("Can not write a field id, expecting a value");
        }
        this._writeScalar(idStr, "int", YAMLGenerator.STYLE_SCALAR);
    }
    
    private final void _writeFieldName(final String name) throws IOException {
        this._writeScalar(name, "string", this._quotingChecker.needToQuoteName(name) ? YAMLGenerator.STYLE_QUOTED : YAMLGenerator.STYLE_UNQUOTED_NAME);
    }
    
    @Override
    public final void flush() throws IOException {
        if (this.isEnabled(JsonGenerator.Feature.FLUSH_PASSED_TO_STREAM)) {
            this._writer.flush();
        }
    }
    
    @Override
    public void close() throws IOException {
        if (!this.isClosed()) {
            this._emitEndDocument();
            this._emit(new StreamEndEvent(null, null));
            if (this._writer != null) {
                if (this._ioContext.isResourceManaged() || this.isEnabled(JsonGenerator.Feature.AUTO_CLOSE_TARGET)) {
                    this._writer.close();
                }
                else if (this.isEnabled(JsonGenerator.Feature.FLUSH_PASSED_TO_STREAM)) {
                    this._writer.flush();
                }
            }
            super.close();
        }
    }
    
    @Override
    public final void writeStartArray() throws IOException {
        this._verifyValueWrite("start an array");
        this._writeContext = this._writeContext.createChildArrayContext();
        this._streamWriteConstraints.validateNestingDepth(this._writeContext.getNestingDepth());
        final DumperOptions.FlowStyle style = this._outputOptions.getDefaultFlowStyle();
        final String yamlTag = this._typeId;
        final boolean implicit = yamlTag == null;
        final String anchor = this._objectId;
        if (anchor != null) {
            this._objectId = null;
        }
        this._emit(new SequenceStartEvent(anchor, yamlTag, implicit, null, null, style));
    }
    
    @Override
    public final void writeEndArray() throws IOException {
        if (!this._writeContext.inArray()) {
            this._reportError("Current context not Array but " + this._writeContext.typeDesc());
        }
        this._typeId = null;
        this._writeContext = this._writeContext.getParent();
        this._emit(new SequenceEndEvent(null, null));
    }
    
    @Override
    public final void writeStartObject() throws IOException {
        this._verifyValueWrite("start an object");
        this._writeContext = this._writeContext.createChildObjectContext();
        this._streamWriteConstraints.validateNestingDepth(this._writeContext.getNestingDepth());
        final DumperOptions.FlowStyle style = this._outputOptions.getDefaultFlowStyle();
        final String yamlTag = this._typeId;
        final boolean implicit = yamlTag == null;
        final String anchor = this._objectId;
        if (anchor != null) {
            this._objectId = null;
        }
        this._emit(new MappingStartEvent(anchor, yamlTag, implicit, null, null, style));
    }
    
    @Override
    public final void writeEndObject() throws IOException {
        if (!this._writeContext.inObject()) {
            this._reportError("Current context not Object but " + this._writeContext.typeDesc());
        }
        this._typeId = null;
        this._writeContext = this._writeContext.getParent();
        this._emit(new MappingEndEvent(null, null));
    }
    
    @Override
    public void writeString(final String text) throws IOException, JsonGenerationException {
        if (text == null) {
            this.writeNull();
            return;
        }
        this._verifyValueWrite("write String value");
        if (text.isEmpty()) {
            this._writeScalar(text, "string", YAMLGenerator.STYLE_QUOTED);
            return;
        }
        DumperOptions.ScalarStyle style;
        if (Feature.MINIMIZE_QUOTES.enabledIn(this._formatFeatures)) {
            if (text.indexOf(10) >= 0) {
                style = YAMLGenerator.STYLE_LITERAL;
            }
            else if (this._quotingChecker.needToQuoteValue(text) || (Feature.ALWAYS_QUOTE_NUMBERS_AS_STRINGS.enabledIn(this._formatFeatures) && YAMLGenerator.PLAIN_NUMBER_P.matcher(text).matches())) {
                style = YAMLGenerator.STYLE_QUOTED;
            }
            else {
                style = YAMLGenerator.STYLE_PLAIN;
            }
        }
        else if (Feature.LITERAL_BLOCK_STYLE.enabledIn(this._formatFeatures) && text.indexOf(10) >= 0) {
            style = YAMLGenerator.STYLE_LITERAL;
        }
        else {
            style = YAMLGenerator.STYLE_QUOTED;
        }
        this._writeScalar(text, "string", style);
    }
    
    @Override
    public void writeString(final char[] text, final int offset, final int len) throws IOException {
        this.writeString(new String(text, offset, len));
    }
    
    @Override
    public final void writeString(final SerializableString sstr) throws IOException {
        this.writeString(sstr.toString());
    }
    
    @Override
    public void writeRawUTF8String(final byte[] text, final int offset, final int len) throws IOException {
        this._reportUnsupportedOperation();
    }
    
    @Override
    public final void writeUTF8String(final byte[] text, final int offset, final int len) throws IOException {
        this.writeString(new String(text, offset, len, "UTF-8"));
    }
    
    @Override
    public void writeRaw(final String text) throws IOException {
        this._reportUnsupportedOperation();
    }
    
    @Override
    public void writeRaw(final String text, final int offset, final int len) throws IOException {
        this._reportUnsupportedOperation();
    }
    
    @Override
    public void writeRaw(final char[] text, final int offset, final int len) throws IOException {
        this._reportUnsupportedOperation();
    }
    
    @Override
    public void writeRaw(final char c) throws IOException {
        this._reportUnsupportedOperation();
    }
    
    @Override
    public void writeRawValue(final String text) throws IOException {
        this._reportUnsupportedOperation();
    }
    
    @Override
    public void writeRawValue(final String text, final int offset, final int len) throws IOException {
        this._reportUnsupportedOperation();
    }
    
    @Override
    public void writeRawValue(final char[] text, final int offset, final int len) throws IOException {
        this._reportUnsupportedOperation();
    }
    
    @Override
    public void writeBinary(final Base64Variant b64variant, byte[] data, final int offset, final int len) throws IOException {
        if (data == null) {
            this.writeNull();
            return;
        }
        this._verifyValueWrite("write Binary value");
        if (offset > 0 || offset + len != data.length) {
            data = Arrays.copyOfRange(data, offset, offset + len);
        }
        this._writeScalarBinary(b64variant, data);
    }
    
    @Override
    public void writeBoolean(final boolean state) throws IOException {
        this._verifyValueWrite("write boolean value");
        this._writeScalar(state ? "true" : "false", "bool", YAMLGenerator.STYLE_SCALAR);
    }
    
    @Override
    public void writeNumber(final int i) throws IOException {
        this._verifyValueWrite("write number");
        this._writeScalar(String.valueOf(i), "int", YAMLGenerator.STYLE_SCALAR);
    }
    
    @Override
    public void writeNumber(final long l) throws IOException {
        if (l <= 2147483647L && l >= -2147483648L) {
            this.writeNumber((int)l);
            return;
        }
        this._verifyValueWrite("write number");
        this._writeScalar(String.valueOf(l), "long", YAMLGenerator.STYLE_SCALAR);
    }
    
    @Override
    public void writeNumber(final BigInteger v) throws IOException {
        if (v == null) {
            this.writeNull();
            return;
        }
        this._verifyValueWrite("write number");
        this._writeScalar(String.valueOf(v.toString()), "java.math.BigInteger", YAMLGenerator.STYLE_SCALAR);
    }
    
    @Override
    public void writeNumber(final double d) throws IOException {
        this._verifyValueWrite("write number");
        this._writeScalar(String.valueOf(d), "double", YAMLGenerator.STYLE_SCALAR);
    }
    
    @Override
    public void writeNumber(final float f) throws IOException {
        this._verifyValueWrite("write number");
        this._writeScalar(String.valueOf(f), "float", YAMLGenerator.STYLE_SCALAR);
    }
    
    @Override
    public void writeNumber(final BigDecimal dec) throws IOException {
        if (dec == null) {
            this.writeNull();
            return;
        }
        this._verifyValueWrite("write number");
        final String str = this.isEnabled(JsonGenerator.Feature.WRITE_BIGDECIMAL_AS_PLAIN) ? dec.toPlainString() : dec.toString();
        this._writeScalar(str, "java.math.BigDecimal", YAMLGenerator.STYLE_SCALAR);
    }
    
    @Override
    public void writeNumber(final String encodedValue) throws IOException, JsonGenerationException, UnsupportedOperationException {
        if (encodedValue == null) {
            this.writeNull();
            return;
        }
        this._verifyValueWrite("write number");
        this._writeScalar(encodedValue, "number", YAMLGenerator.STYLE_SCALAR);
    }
    
    @Override
    public void writeNull() throws IOException {
        this._verifyValueWrite("write null value");
        this._writeScalar("null", "object", YAMLGenerator.STYLE_SCALAR);
    }
    
    @Override
    public boolean canWriteObjectId() {
        return Feature.USE_NATIVE_OBJECT_ID.enabledIn(this._formatFeatures);
    }
    
    @Override
    public boolean canWriteTypeId() {
        return Feature.USE_NATIVE_TYPE_ID.enabledIn(this._formatFeatures);
    }
    
    @Override
    public void writeTypeId(final Object id) throws IOException {
        this._typeId = String.valueOf(id);
    }
    
    @Override
    public void writeObjectRef(final Object id) throws IOException {
        this._verifyValueWrite("write Object reference");
        final AliasEvent evt = new AliasEvent(String.valueOf(id), null, null);
        this._emit(evt);
    }
    
    @Override
    public void writeObjectId(final Object id) throws IOException {
        this._objectId = ((id == null) ? null : String.valueOf(id));
    }
    
    @Override
    protected final void _verifyValueWrite(final String typeMsg) throws IOException {
        final int status = this._writeContext.writeValue();
        if (status == 5) {
            this._reportError("Can not " + typeMsg + ", expecting field name");
        }
        if (this._writeContext.inRoot() && this._writeContext.getCurrentIndex() > 0) {
            this._emitEndDocument();
            this._emitStartDocument();
        }
    }
    
    @Override
    protected void _releaseBuffers() {
    }
    
    protected void _writeScalar(final String value, final String type, final DumperOptions.ScalarStyle style) throws IOException {
        this._emit(this._scalarEvent(value, style));
    }
    
    private void _writeScalarBinary(Base64Variant b64variant, final byte[] data) throws IOException {
        if (b64variant == Base64Variants.getDefaultVariant()) {
            b64variant = Base64Variants.MIME;
        }
        final String lf = this._lf();
        final String encoded = this._base64encode(b64variant, data, lf);
        this._emit(new ScalarEvent(null, YAMLGenerator.TAG_BINARY, YAMLGenerator.EXPLICIT_TAGS, encoded, null, null, YAMLGenerator.STYLE_BASE64));
    }
    
    protected ScalarEvent _scalarEvent(final String value, final DumperOptions.ScalarStyle style) {
        final String yamlTag = this._typeId;
        if (yamlTag != null) {
            this._typeId = null;
        }
        final String anchor = this._objectId;
        if (anchor != null) {
            this._objectId = null;
        }
        return new ScalarEvent(anchor, yamlTag, YAMLGenerator.NO_TAGS, value, null, null, style);
    }
    
    private String _base64encode(final Base64Variant b64v, final byte[] input, final String linefeed) {
        final int inputEnd = input.length;
        final StringBuilder sb = new StringBuilder(inputEnd + (inputEnd >> 2) + (inputEnd >> 3));
        int chunksBeforeLF = b64v.getMaxLineLength() >> 2;
        int inputPtr = 0;
        final int safeInputEnd = inputEnd - 3;
        while (inputPtr <= safeInputEnd) {
            int b24 = input[inputPtr++] << 8;
            b24 |= (input[inputPtr++] & 0xFF);
            b24 = (b24 << 8 | (input[inputPtr++] & 0xFF));
            b64v.encodeBase64Chunk(sb, b24);
            if (--chunksBeforeLF <= 0) {
                sb.append(linefeed);
                chunksBeforeLF = b64v.getMaxLineLength() >> 2;
            }
        }
        final int inputLeft = inputEnd - inputPtr;
        if (inputLeft > 0) {
            int b25 = input[inputPtr++] << 16;
            if (inputLeft == 2) {
                b25 |= (input[inputPtr++] & 0xFF) << 8;
            }
            b64v.encodeBase64Partial(sb, b25, inputLeft);
        }
        return sb.toString();
    }
    
    protected String _lf() {
        return this._outputOptions.getLineBreak().getString();
    }
    
    protected void _emitStartDocument() throws IOException {
        final Map<String, String> noTags = Collections.emptyMap();
        final boolean startMarker = Feature.WRITE_DOC_START_MARKER.enabledIn(this._formatFeatures);
        this._emit(new DocumentStartEvent(null, null, startMarker, this._docVersion, noTags));
    }
    
    protected void _emitEndDocument() throws IOException {
        this._emit(new DocumentEndEvent(null, null, false));
    }
    
    protected final void _emit(final Event e) throws IOException {
        this._emitter.emit(e);
    }
    
    static {
        PLAIN_NUMBER_P = Pattern.compile("[+-]?[0-9]*(\\.[0-9]*)?");
        TAG_BINARY = Tag.BINARY.toString();
        STYLE_UNQUOTED_NAME = DumperOptions.ScalarStyle.PLAIN;
        STYLE_SCALAR = DumperOptions.ScalarStyle.PLAIN;
        STYLE_QUOTED = DumperOptions.ScalarStyle.DOUBLE_QUOTED;
        STYLE_LITERAL = DumperOptions.ScalarStyle.LITERAL;
        STYLE_BASE64 = YAMLGenerator.STYLE_LITERAL;
        STYLE_PLAIN = DumperOptions.ScalarStyle.PLAIN;
        NO_TAGS = new ImplicitTuple(true, true);
        EXPLICIT_TAGS = new ImplicitTuple(false, false);
    }
    
    public enum Feature implements FormatFeature
    {
        WRITE_DOC_START_MARKER(true), 
        USE_NATIVE_OBJECT_ID(true), 
        USE_NATIVE_TYPE_ID(true), 
        CANONICAL_OUTPUT(false), 
        SPLIT_LINES(true), 
        MINIMIZE_QUOTES(false), 
        ALWAYS_QUOTE_NUMBERS_AS_STRINGS(false), 
        LITERAL_BLOCK_STYLE(false), 
        INDENT_ARRAYS(false), 
        INDENT_ARRAYS_WITH_INDICATOR(false), 
        USE_PLATFORM_LINE_BREAKS(false), 
        ALLOW_LONG_KEYS(false);
        
        protected final boolean _defaultState;
        protected final int _mask;
        
        public static int collectDefaults() {
            int flags = 0;
            for (final Feature f : values()) {
                if (f.enabledByDefault()) {
                    flags |= f.getMask();
                }
            }
            return flags;
        }
        
        private Feature(final boolean defaultState) {
            this._defaultState = defaultState;
            this._mask = 1 << this.ordinal();
        }
        
        @Override
        public boolean enabledByDefault() {
            return this._defaultState;
        }
        
        @Override
        public boolean enabledIn(final int flags) {
            return (flags & this._mask) != 0x0;
        }
        
        @Override
        public int getMask() {
            return this._mask;
        }
    }
}
