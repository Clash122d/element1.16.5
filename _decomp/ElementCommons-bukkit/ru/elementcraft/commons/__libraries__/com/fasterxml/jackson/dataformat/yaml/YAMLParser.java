// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.dataformat.yaml;

import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core.FormatFeature;
import ru.elementcraft.commons.__libraries__.org.yaml.snakeyaml.events.CollectionStartEvent;
import java.io.OutputStream;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core.Base64Variant;
import java.io.Writer;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core.io.NumberInput;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core.StreamReadFeature;
import java.math.BigInteger;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core.Base64Variants;
import ru.elementcraft.commons.__libraries__.org.yaml.snakeyaml.nodes.Tag;
import ru.elementcraft.commons.__libraries__.org.yaml.snakeyaml.nodes.NodeId;
import ru.elementcraft.commons.__libraries__.org.yaml.snakeyaml.events.AliasEvent;
import ru.elementcraft.commons.__libraries__.org.yaml.snakeyaml.events.NodeEvent;
import ru.elementcraft.commons.__libraries__.org.yaml.snakeyaml.events.MappingStartEvent;
import ru.elementcraft.commons.__libraries__.org.yaml.snakeyaml.events.ScalarEvent;
import ru.elementcraft.commons.__libraries__.org.yaml.snakeyaml.error.YAMLException;
import ru.elementcraft.commons.__libraries__.org.yaml.snakeyaml.error.MarkedYAMLException;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core.JsonToken;
import ru.elementcraft.commons.__libraries__.org.yaml.snakeyaml.error.Mark;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core.JsonLocation;
import java.io.IOException;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core.JsonParser;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core.StreamReadCapability;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core.util.JacksonFeatureSet;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core.Version;
import ru.elementcraft.commons.__libraries__.org.yaml.snakeyaml.reader.StreamReader;
import ru.elementcraft.commons.__libraries__.org.yaml.snakeyaml.LoaderOptions;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core.util.BufferRecycler;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core.io.IOContext;
import ru.elementcraft.commons.__libraries__.org.yaml.snakeyaml.events.Event;
import ru.elementcraft.commons.__libraries__.org.yaml.snakeyaml.resolver.Resolver;
import ru.elementcraft.commons.__libraries__.org.yaml.snakeyaml.parser.ParserImpl;
import java.io.Reader;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core.ObjectCodec;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core.base.ParserBase;

public class YAMLParser extends ParserBase
{
    protected ObjectCodec _objectCodec;
    protected int _formatFeatures;
    protected boolean _cfgEmptyStringsToNull;
    protected final Reader _reader;
    protected final ParserImpl _yamlParser;
    protected final Resolver _yamlResolver;
    protected Event _lastEvent;
    protected Event _lastTagEvent;
    protected String _textValue;
    protected String _cleanedTextValue;
    protected String _currentFieldName;
    protected boolean _currentIsAlias;
    protected String _currentAnchor;
    
    @Deprecated
    public YAMLParser(final IOContext ctxt, final BufferRecycler br, final int parserFeatures, final int formatFeatures, final ObjectCodec codec, final Reader reader) {
        this(ctxt, parserFeatures, formatFeatures, null, codec, reader);
    }
    
    public YAMLParser(final IOContext ctxt, final int parserFeatures, final int formatFeatures, final LoaderOptions loaderOptions, final ObjectCodec codec, final Reader reader) {
        this(ctxt, parserFeatures, formatFeatures, codec, reader, new ParserImpl(new StreamReader(reader), (loaderOptions == null) ? new LoaderOptions() : loaderOptions));
    }
    
    protected YAMLParser(final IOContext ctxt, final int parserFeatures, final int formatFeatures, final ObjectCodec codec, final Reader reader, final ParserImpl yamlParser) {
        super(ctxt, parserFeatures);
        this._yamlResolver = new Resolver();
        this._objectCodec = codec;
        this._formatFeatures = formatFeatures;
        this._reader = reader;
        this._yamlParser = yamlParser;
        this._cfgEmptyStringsToNull = Feature.EMPTY_STRING_AS_NULL.enabledIn(formatFeatures);
    }
    
    @Override
    public ObjectCodec getCodec() {
        return this._objectCodec;
    }
    
    @Override
    public void setCodec(final ObjectCodec c) {
        this._objectCodec = c;
    }
    
    public boolean isCurrentAlias() {
        return this._currentIsAlias;
    }
    
    @Deprecated
    public String getCurrentAnchor() {
        return this._currentAnchor;
    }
    
    @Override
    public Version version() {
        return PackageVersion.VERSION;
    }
    
    @Override
    public boolean requiresCustomCodec() {
        return false;
    }
    
    @Override
    public boolean canReadObjectId() {
        return true;
    }
    
    @Override
    public boolean canReadTypeId() {
        return true;
    }
    
    @Override
    public JacksonFeatureSet<StreamReadCapability> getReadCapabilities() {
        return YAMLParser.DEFAULT_READ_CAPABILITIES;
    }
    
    @Override
    protected void _closeInput() throws IOException {
        if (this._reader != null && (this._ioContext.isResourceManaged() || this.isEnabled(JsonParser.Feature.AUTO_CLOSE_SOURCE))) {
            this._reader.close();
        }
    }
    
    @Override
    public int getFormatFeatures() {
        return this._formatFeatures;
    }
    
    @Override
    public JsonParser overrideFormatFeatures(final int values, final int mask) {
        this._formatFeatures = ((this._formatFeatures & ~mask) | (values & mask));
        this._cfgEmptyStringsToNull = Feature.EMPTY_STRING_AS_NULL.enabledIn(this._formatFeatures);
        return this;
    }
    
    public JsonParser enable(final Feature f) {
        this._formatFeatures |= f.getMask();
        this._cfgEmptyStringsToNull = Feature.EMPTY_STRING_AS_NULL.enabledIn(this._formatFeatures);
        return this;
    }
    
    public JsonParser disable(final Feature f) {
        this._formatFeatures &= ~f.getMask();
        this._cfgEmptyStringsToNull = Feature.EMPTY_STRING_AS_NULL.enabledIn(this._formatFeatures);
        return this;
    }
    
    public JsonParser configure(final Feature f, final boolean state) {
        if (state) {
            this.enable(f);
        }
        else {
            this.disable(f);
        }
        return this;
    }
    
    public boolean isEnabled(final Feature f) {
        return (this._formatFeatures & f.getMask()) != 0x0;
    }
    
    @Override
    public JsonLocation currentLocation() {
        if (this._lastEvent == null) {
            return JsonLocation.NA;
        }
        return this._locationFor(this._lastEvent.getEndMark());
    }
    
    @Override
    public JsonLocation currentTokenLocation() {
        if (this._lastEvent == null) {
            return JsonLocation.NA;
        }
        return this._locationFor(this._lastEvent.getStartMark());
    }
    
    @Deprecated
    @Override
    public JsonLocation getCurrentLocation() {
        return this.currentLocation();
    }
    
    @Deprecated
    @Override
    public JsonLocation getTokenLocation() {
        return this.currentTokenLocation();
    }
    
    protected JsonLocation _locationFor(final Mark m) {
        if (m == null) {
            return new JsonLocation(this._ioContext.contentReference(), -1L, -1, -1);
        }
        return new JsonLocation(this._ioContext.contentReference(), m.getIndex(), m.getLine() + 1, m.getColumn() + 1);
    }
    
    @Override
    public JsonToken nextToken() throws IOException {
        this._currentIsAlias = false;
        this._binaryValue = null;
        if (this._closed) {
            return null;
        }
        while (true) {
            Event evt;
            try {
                evt = this.getEvent();
            }
            catch (final YAMLException e) {
                if (e instanceof MarkedYAMLException) {
                    throw ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.dataformat.yaml.snakeyaml.error.MarkedYAMLException.from(this, (MarkedYAMLException)e);
                }
                throw new JacksonYAMLParseException(this, e.getMessage(), e);
            }
            catch (final NumberFormatException e2) {
                throw this._constructError(String.format("Malformed Number token: failed to tokenize due to (%s): %s", e2.getClass().getName(), e2.getMessage()), e2);
            }
            if (evt == null) {
                this._currentAnchor = null;
                this._lastTagEvent = null;
                return this._updateTokenToNull();
            }
            this._lastEvent = evt;
            if (this._parsingContext.inObject()) {
                if (this._currToken != JsonToken.FIELD_NAME) {
                    if (!evt.is(Event.ID.Scalar)) {
                        this._currentAnchor = null;
                        this._lastTagEvent = null;
                        if (evt.is(Event.ID.MappingEnd)) {
                            if (!this._parsingContext.inObject()) {
                                this._reportMismatchedEndMarker(125, ']');
                            }
                            this._parsingContext = this._parsingContext.getParent();
                            return this._updateToken(JsonToken.END_OBJECT);
                        }
                        this._reportError("Expected a field name (Scalar value in YAML), got this instead: " + evt);
                    }
                    final ScalarEvent scalar = (ScalarEvent)evt;
                    final String newAnchor = scalar.getAnchor();
                    final boolean firstEntry = this._currToken == JsonToken.START_OBJECT;
                    if (newAnchor != null || !firstEntry) {
                        this._currentAnchor = scalar.getAnchor();
                    }
                    if (!firstEntry) {
                        this._lastTagEvent = evt;
                    }
                    final String name = scalar.getValue();
                    this._currentFieldName = name;
                    this._parsingContext.setCurrentName(name);
                    return this._updateToken(JsonToken.FIELD_NAME);
                }
            }
            else if (this._parsingContext.inArray()) {
                this._parsingContext.expectComma();
            }
            this._currentAnchor = null;
            this._lastTagEvent = evt;
            if (evt.is(Event.ID.Scalar)) {
                return this._updateToken(this._decodeScalar((ScalarEvent)evt));
            }
            if (evt.is(Event.ID.MappingStart)) {
                final Mark m = evt.getStartMark();
                final MappingStartEvent map = (MappingStartEvent)evt;
                this._currentAnchor = map.getAnchor();
                this.createChildObjectContext(m.getLine(), m.getColumn());
                return this._updateToken(JsonToken.START_OBJECT);
            }
            if (evt.is(Event.ID.MappingEnd)) {
                this._reportError("Not expecting END_OBJECT but a value");
            }
            if (evt.is(Event.ID.SequenceStart)) {
                final Mark m = evt.getStartMark();
                this._currentAnchor = ((NodeEvent)evt).getAnchor();
                this.createChildArrayContext(m.getLine(), m.getColumn());
                return this._updateToken(JsonToken.START_ARRAY);
            }
            if (evt.is(Event.ID.SequenceEnd)) {
                if (!this._parsingContext.inArray()) {
                    this._reportMismatchedEndMarker(93, '}');
                }
                this._parsingContext = this._parsingContext.getParent();
                return this._updateToken(JsonToken.END_ARRAY);
            }
            if (evt.is(Event.ID.DocumentEnd)) {
                continue;
            }
            if (evt.is(Event.ID.DocumentStart)) {
                continue;
            }
            if (evt.is(Event.ID.Alias)) {
                final AliasEvent alias = (AliasEvent)evt;
                this._currentIsAlias = true;
                this._textValue = alias.getAnchor();
                this._cleanedTextValue = null;
                return this._updateToken(JsonToken.VALUE_STRING);
            }
            if (evt.is(Event.ID.StreamEnd)) {
                this.close();
                return this._updateTokenToNull();
            }
        }
    }
    
    protected Event getEvent() {
        return this._yamlParser.getEvent();
    }
    
    protected JsonToken _decodeScalar(final ScalarEvent scalar) throws IOException {
        String value = scalar.getValue();
        this._textValue = value;
        this._cleanedTextValue = null;
        if (!this._cfgEmptyStringsToNull && value.isEmpty()) {
            return JsonToken.VALUE_STRING;
        }
        String typeTag = scalar.getTag();
        final int len = value.length();
        if (typeTag == null || typeTag.equals("!")) {
            final Tag nodeTag = this._yamlResolver.resolve(NodeId.scalar, value, scalar.getImplicit().canOmitTagInPlainScalar());
            if (nodeTag == Tag.STR) {
                return JsonToken.VALUE_STRING;
            }
            if (nodeTag == Tag.INT) {
                return this._decodeNumberScalar(value, len);
            }
            if (nodeTag == Tag.FLOAT) {
                this._numTypesValid = 0;
                return this._cleanYamlFloat(value);
            }
            if (nodeTag == Tag.BOOL) {
                final Boolean B = this._matchYAMLBoolean(value, len);
                if (B != null) {
                    return B ? JsonToken.VALUE_TRUE : JsonToken.VALUE_FALSE;
                }
            }
            else {
                if (nodeTag == Tag.NULL) {
                    return JsonToken.VALUE_NULL;
                }
                return JsonToken.VALUE_STRING;
            }
        }
        else {
            if (typeTag.startsWith("tag:yaml.org,2002:")) {
                typeTag = typeTag.substring("tag:yaml.org,2002:".length());
                if (typeTag.contains(",")) {
                    final String[] tags = typeTag.split(",");
                    typeTag = ((tags.length == 0) ? "" : tags[0]);
                }
            }
            if ("binary".equals(typeTag)) {
                value = value.trim();
                try {
                    this._binaryValue = Base64Variants.MIME.decode(value);
                }
                catch (final IllegalArgumentException e) {
                    this._reportError(e.getMessage());
                }
                return JsonToken.VALUE_EMBEDDED_OBJECT;
            }
            if ("bool".equals(typeTag)) {
                final Boolean B2 = this._matchYAMLBoolean(value, len);
                if (B2 != null) {
                    return B2 ? JsonToken.VALUE_TRUE : JsonToken.VALUE_FALSE;
                }
            }
            else if (len > 0) {
                if ("int".equals(typeTag)) {
                    return this._decodeNumberScalar(value, len);
                }
                if ("float".equals(typeTag)) {
                    this._numTypesValid = 0;
                    return this._cleanYamlFloat(value);
                }
                if ("null".equals(typeTag)) {
                    return JsonToken.VALUE_NULL;
                }
            }
        }
        return JsonToken.VALUE_STRING;
    }
    
    protected Boolean _matchYAMLBoolean(final String value, final int len) {
        Label_0215: {
            if (this.isEnabled(Feature.PARSE_BOOLEAN_LIKE_WORDS_AS_STRINGS)) {
                if ("true".equalsIgnoreCase(value)) {
                    return Boolean.TRUE;
                }
                if ("false".equalsIgnoreCase(value)) {
                    return Boolean.FALSE;
                }
            }
            else {
                switch (len) {
                    case 1: {
                        switch (value.charAt(0)) {
                            case 'Y':
                            case 'y': {
                                return Boolean.TRUE;
                            }
                            case 'N':
                            case 'n': {
                                return Boolean.FALSE;
                            }
                            default: {
                                break Label_0215;
                            }
                        }
                        break;
                    }
                    case 2: {
                        if ("no".equalsIgnoreCase(value)) {
                            return Boolean.FALSE;
                        }
                        if ("on".equalsIgnoreCase(value)) {
                            return Boolean.TRUE;
                        }
                        break;
                    }
                    case 3: {
                        if ("yes".equalsIgnoreCase(value)) {
                            return Boolean.TRUE;
                        }
                        if ("off".equalsIgnoreCase(value)) {
                            return Boolean.FALSE;
                        }
                        break;
                    }
                    case 4: {
                        if ("true".equalsIgnoreCase(value)) {
                            return Boolean.TRUE;
                        }
                        break;
                    }
                    case 5: {
                        if ("false".equalsIgnoreCase(value)) {
                            return Boolean.FALSE;
                        }
                        break;
                    }
                }
            }
        }
        return null;
    }
    
    protected JsonToken _decodeNumberScalar(final String value, final int len) throws IOException {
        char ch = value.charAt(0);
        int i;
        if (ch == '-') {
            this._numberNegative = true;
            i = 1;
        }
        else if (ch == '+') {
            this._numberNegative = false;
            if (len == 1) {
                return null;
            }
            i = 1;
        }
        else {
            this._numberNegative = false;
            i = 0;
        }
        if (len == i) {
            return null;
        }
        if (value.charAt(i) == '0') {
            if (++i == len) {
                this._numberInt = 0;
                this._numTypesValid = 1;
                return JsonToken.VALUE_NUMBER_INT;
            }
            ch = value.charAt(i);
            switch (ch) {
                case 'B':
                case 'b': {
                    return this._decodeNumberIntBinary(value, i + 1, len, this._numberNegative);
                }
                case 'X':
                case 'x': {
                    return this._decodeNumberIntHex(value, i + 1, len, this._numberNegative);
                }
                case '0':
                case '1':
                case '2':
                case '3':
                case '4':
                case '5':
                case '6':
                case '7':
                case '8':
                case '9':
                case '_': {
                    return this._decodeNumberIntOctal(value, i, len, this._numberNegative);
                }
                default: {
                    return JsonToken.VALUE_STRING;
                }
            }
        }
        else {
            boolean underscores = false;
            while (true) {
                final int c = value.charAt(i);
                if (c > 57 || c < 48) {
                    if (c != 95) {
                        return JsonToken.VALUE_STRING;
                    }
                    underscores = true;
                }
                if (++i == len) {
                    this._numTypesValid = 0;
                    if (underscores) {
                        return this._cleanYamlInt(value);
                    }
                    this._cleanedTextValue = this._textValue;
                    return JsonToken.VALUE_NUMBER_INT;
                }
            }
        }
    }
    
    protected JsonToken _decodeNumberIntBinary(final String value, final int i, final int origLen, final boolean negative) throws IOException {
        final String cleansed = this._cleanUnderscores(value, i, origLen);
        final int digitLen = cleansed.length();
        if (digitLen <= 31) {
            int v = this._decodeInt(cleansed, 2);
            if (negative) {
                v = -v;
            }
            this._numberInt = v;
            this._numTypesValid = 1;
            return JsonToken.VALUE_NUMBER_INT;
        }
        if (digitLen <= 63) {
            return this._decodeFromLong(this._decodeLong(cleansed, 2), negative, digitLen == 32);
        }
        return this._decodeFromBigInteger(this._decodeBigInt(cleansed, 2), negative);
    }
    
    protected JsonToken _decodeNumberIntOctal(final String value, final int i, final int origLen, final boolean negative) throws IOException {
        final String cleansed = this._cleanUnderscores(value, i, origLen);
        final int digitLen = cleansed.length();
        if (digitLen <= 10) {
            int v = this._decodeInt(cleansed, 8);
            if (negative) {
                v = -v;
            }
            this._numberInt = v;
            this._numTypesValid = 1;
            return JsonToken.VALUE_NUMBER_INT;
        }
        if (digitLen <= 21) {
            return this._decodeFromLong(this._decodeLong(cleansed, 8), negative, false);
        }
        return this._decodeFromBigInteger(this._decodeBigInt(cleansed, 8), negative);
    }
    
    protected JsonToken _decodeNumberIntHex(final String value, final int i, final int origLen, final boolean negative) throws IOException {
        final String cleansed = this._cleanUnderscores(value, i, origLen);
        final int digitLen = cleansed.length();
        if (digitLen <= 7) {
            int v = this._decodeInt(cleansed, 16);
            if (negative) {
                v = -v;
            }
            this._numberInt = v;
            this._numTypesValid = 1;
            return JsonToken.VALUE_NUMBER_INT;
        }
        if (digitLen <= 15) {
            return this._decodeFromLong(this._decodeLong(cleansed, 16), negative, digitLen == 8);
        }
        return this._decodeFromBigInteger(this._decodeBigInt(cleansed, 16), negative);
    }
    
    private JsonToken _decodeFromLong(final long unsignedValue, final boolean negative, final boolean checkIfInt) {
        long actualValue;
        if (negative) {
            actualValue = -unsignedValue;
            if (checkIfInt && actualValue >= -2147483648L) {
                this._numberInt = (int)actualValue;
                this._numTypesValid = 1;
                return JsonToken.VALUE_NUMBER_INT;
            }
        }
        else {
            if (checkIfInt && unsignedValue < 2147483647L) {
                this._numberInt = (int)unsignedValue;
                this._numTypesValid = 1;
                return JsonToken.VALUE_NUMBER_INT;
            }
            actualValue = unsignedValue;
        }
        this._numberLong = actualValue;
        this._numTypesValid = 2;
        return JsonToken.VALUE_NUMBER_INT;
    }
    
    private JsonToken _decodeFromBigInteger(final BigInteger unsignedValue, final boolean negative) {
        if (negative) {
            this._numberBigInt = unsignedValue.negate();
        }
        else {
            this._numberBigInt = unsignedValue;
        }
        this._numTypesValid = 4;
        return JsonToken.VALUE_NUMBER_INT;
    }
    
    private int _decodeInt(final String str, final int base) throws IOException {
        try {
            return Integer.parseInt(str, base);
        }
        catch (final NumberFormatException e) {
            return this._reportInvalidNumber(str, base, e);
        }
    }
    
    private long _decodeLong(final String str, final int base) throws IOException {
        try {
            return Long.parseLong(str, base);
        }
        catch (final NumberFormatException e) {
            return this._reportInvalidNumber(str, base, e);
        }
    }
    
    private BigInteger _decodeBigInt(final String numStr, final int base) throws IOException {
        this.streamReadConstraints().validateIntegerLength(numStr.length());
        try {
            return (base == 10) ? NumberInput.parseBigInteger(numStr, this.isEnabled(StreamReadFeature.USE_FAST_BIG_NUMBER_PARSER)) : NumberInput.parseBigIntegerWithRadix(numStr, base, this.isEnabled(StreamReadFeature.USE_FAST_BIG_NUMBER_PARSER));
        }
        catch (final NumberFormatException e) {
            return this._reportInvalidNumber(numStr, base, e);
        }
    }
    
    private <T> T _reportInvalidNumber(final String str, final int base, final Exception e) throws IOException {
        this._reportError(String.format("Invalid base-%d number ('%s'), problem: %s", base, str, e.getMessage()));
        return null;
    }
    
    @Override
    public String currentName() throws IOException {
        if (this._currToken == JsonToken.FIELD_NAME) {
            return this._currentFieldName;
        }
        return super.currentName();
    }
    
    @Deprecated
    @Override
    public String getCurrentName() throws IOException {
        if (this._currToken == JsonToken.FIELD_NAME) {
            return this._currentFieldName;
        }
        return super.getCurrentName();
    }
    
    @Override
    public boolean hasTextCharacters() {
        return false;
    }
    
    @Override
    public String getText() throws IOException {
        if (this._currToken == JsonToken.VALUE_STRING) {
            return this._textValue;
        }
        if (this._currToken == JsonToken.FIELD_NAME) {
            return this._currentFieldName;
        }
        if (this._currToken == null) {
            return null;
        }
        if (this._currToken.isScalarValue()) {
            return this._textValue;
        }
        return this._currToken.asString();
    }
    
    @Override
    public char[] getTextCharacters() throws IOException {
        final String text = this.getText();
        return (char[])((text == null) ? null : text.toCharArray());
    }
    
    @Override
    public int getTextLength() throws IOException {
        final String text = this.getText();
        return (text == null) ? 0 : text.length();
    }
    
    @Override
    public int getTextOffset() throws IOException {
        return 0;
    }
    
    @Override
    public int getText(final Writer writer) throws IOException {
        final String str = this.getText();
        if (str == null) {
            return 0;
        }
        writer.write(str);
        return str.length();
    }
    
    @Override
    public Object getEmbeddedObject() throws IOException {
        if (this._currToken == JsonToken.VALUE_EMBEDDED_OBJECT) {
            return this._binaryValue;
        }
        return null;
    }
    
    @Override
    public int readBinaryValue(final Base64Variant b64variant, final OutputStream out) throws IOException {
        final byte[] b = this.getBinaryValue(b64variant);
        out.write(b);
        return b.length;
    }
    
    @Override
    public NumberTypeFP getNumberTypeFP() throws IOException {
        return NumberTypeFP.UNKNOWN;
    }
    
    @Override
    public Object getNumberValueDeferred() throws IOException {
        if (this._currToken == JsonToken.VALUE_NUMBER_INT) {
            if ((this._numTypesValid & 0x1) != 0x0) {
                return this._numberInt;
            }
            if ((this._numTypesValid & 0x2) != 0x0) {
                return this._numberLong;
            }
            if ((this._numTypesValid & 0x4) != 0x0) {
                return this._getBigInteger();
            }
            if (this._cleanedTextValue == null) {
                this._reportError("Internal number decoding error: `_cleanedTextValue` null when nothing decoded for `JsonToken.VALUE_NUMBER_INT`");
            }
            return this._cleanedTextValue;
        }
        else {
            if (this._currToken != JsonToken.VALUE_NUMBER_FLOAT) {
                this._reportError("Current token (" + this._currToken + ") not numeric, can not use numeric value accessors");
            }
            if ((this._numTypesValid & 0x10) != 0x0) {
                return this._getBigDecimal();
            }
            if ((this._numTypesValid & 0x8) != 0x0) {
                return this._getNumberDouble();
            }
            if ((this._numTypesValid & 0x20) != 0x0) {
                return this._getNumberFloat();
            }
            return this._cleanedTextValue;
        }
    }
    
    @Override
    protected void _parseNumericValue(final int expType) throws IOException {
        if (this._currToken == JsonToken.VALUE_NUMBER_INT) {
            int len = this._cleanedTextValue.length();
            if (this._numberNegative) {
                --len;
            }
            if (len <= 9) {
                this._numberInt = this._decodeInt(this._cleanedTextValue, 10);
                this._numTypesValid = 1;
                return;
            }
            if (len <= 18) {
                final long l = Long.parseLong(this._cleanedTextValue);
                if (len == 10) {
                    if (this._numberNegative) {
                        if (l >= -2147483648L) {
                            this._numberInt = (int)l;
                            this._numTypesValid = 1;
                            return;
                        }
                    }
                    else if (l <= 2147483647L) {
                        this._numberInt = (int)l;
                        this._numTypesValid = 1;
                        return;
                    }
                }
                this._numberLong = l;
                this._numTypesValid = 2;
                return;
            }
            final String numStr = this._cleanedTextValue;
            try {
                this.streamReadConstraints().validateIntegerLength(numStr.length());
                final BigInteger n = NumberInput.parseBigInteger(numStr, this.isEnabled(StreamReadFeature.USE_FAST_BIG_NUMBER_PARSER));
                if (len == 19 && n.bitLength() <= 63) {
                    this._numberLong = n.longValue();
                    this._numTypesValid = 2;
                    return;
                }
                this._numberBigInt = n;
                this._numTypesValid = 4;
                return;
            }
            catch (final NumberFormatException nex) {
                this._wrapError("Malformed numeric value '" + this._textValue + "'", nex);
            }
        }
        if (this._currToken == JsonToken.VALUE_NUMBER_FLOAT) {
            final String numStr2 = this._cleanedTextValue;
            try {
                if (expType == 16) {
                    this.streamReadConstraints().validateFPLength(numStr2.length());
                    this._numberBigDecimal = NumberInput.parseBigDecimal(numStr2, this.isEnabled(StreamReadFeature.USE_FAST_BIG_NUMBER_PARSER));
                    this._numTypesValid = 16;
                }
                else {
                    this.streamReadConstraints().validateFPLength(numStr2.length());
                    this._numberDouble = NumberInput.parseDouble(numStr2, this.isEnabled(StreamReadFeature.USE_FAST_DOUBLE_PARSER));
                    this._numTypesValid = 8;
                }
            }
            catch (final NumberFormatException nex2) {
                this._wrapError("Malformed numeric value '" + this._textValue + "'", nex2);
            }
            return;
        }
        this._reportError("Current token (" + this._currToken + ") not numeric, can not use numeric value accessors");
    }
    
    @Override
    protected int _parseIntValue() throws IOException {
        if (this._currToken == JsonToken.VALUE_NUMBER_INT) {
            int len = this._cleanedTextValue.length();
            if (this._numberNegative) {
                --len;
            }
            if (len <= 9) {
                this._numberInt = this._decodeInt(this._cleanedTextValue, 10);
                this._numTypesValid = 1;
                return this._numberInt;
            }
        }
        this._parseNumericValue(1);
        if ((this._numTypesValid & 0x1) == 0x0) {
            this.convertNumberToInt();
        }
        return this._numberInt;
    }
    
    @Override
    public String getObjectId() throws IOException {
        return this._currentAnchor;
    }
    
    @Override
    public String getTypeId() throws IOException {
        String tag;
        if (this._lastTagEvent instanceof CollectionStartEvent) {
            tag = ((CollectionStartEvent)this._lastTagEvent).getTag();
        }
        else {
            if (!(this._lastTagEvent instanceof ScalarEvent)) {
                return null;
            }
            tag = ((ScalarEvent)this._lastTagEvent).getTag();
        }
        if (tag != null) {
            while (tag.startsWith("!")) {
                tag = tag.substring(1);
            }
            return tag;
        }
        return null;
    }
    
    private JsonToken _cleanYamlInt(final String str) throws IOException {
        final int len = str.length();
        final StringBuilder sb = new StringBuilder(len);
        for (int i = (str.charAt(0) == '+') ? 1 : 0; i < len; ++i) {
            final char c = str.charAt(i);
            if (c != '_') {
                sb.append(c);
            }
        }
        this._cleanedTextValue = sb.toString();
        if (this._cleanedTextValue.isEmpty() || "-".equals(this._cleanedTextValue)) {
            this._reportError(String.format("Invalid number ('%s')", str));
        }
        return JsonToken.VALUE_NUMBER_INT;
    }
    
    private String _cleanUnderscores(final String str, int i, final int len) {
        final StringBuilder sb = new StringBuilder(len);
        while (i < len) {
            final char ch = str.charAt(i);
            if (ch != '_') {
                sb.append(ch);
            }
            ++i;
        }
        if (sb.length() == len) {
            return str;
        }
        return sb.toString();
    }
    
    private JsonToken _cleanYamlFloat(final String str) {
        final int len = str.length();
        final int ix = str.indexOf(95);
        if (ix < 0 || len == 0) {
            this._cleanedTextValue = str;
            return JsonToken.VALUE_NUMBER_FLOAT;
        }
        final StringBuilder sb = new StringBuilder(len);
        for (int i = (str.charAt(0) == '+') ? 1 : 0; i < len; ++i) {
            final char c = str.charAt(i);
            if (c != '_') {
                sb.append(c);
            }
        }
        this._cleanedTextValue = sb.toString();
        return JsonToken.VALUE_NUMBER_FLOAT;
    }
    
    public enum Feature implements FormatFeature
    {
        EMPTY_STRING_AS_NULL(true), 
        PARSE_BOOLEAN_LIKE_WORDS_AS_STRINGS(false);
        
        final boolean _defaultState;
        final int _mask;
        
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
