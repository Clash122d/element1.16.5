// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core.json;

import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core.io.CharTypes;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core.JsonLocation;
import java.io.IOException;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core.JsonParser;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core.StreamReadCapability;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core.util.JacksonFeatureSet;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core.io.IOContext;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core.ObjectCodec;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core.base.ParserBase;

public abstract class JsonParserBase extends ParserBase
{
    protected static final int FEAT_MASK_TRAILING_COMMA;
    protected static final int FEAT_MASK_LEADING_ZEROS;
    protected static final int FEAT_MASK_NON_NUM_NUMBERS;
    protected static final int FEAT_MASK_ALLOW_MISSING;
    protected static final int FEAT_MASK_ALLOW_SINGLE_QUOTES;
    protected static final int FEAT_MASK_ALLOW_UNQUOTED_NAMES;
    protected static final int FEAT_MASK_ALLOW_JAVA_COMMENTS;
    protected static final int FEAT_MASK_ALLOW_YAML_COMMENTS;
    protected static final int[] INPUT_CODES_LATIN1;
    protected static final int[] INPUT_CODES_UTF8;
    protected ObjectCodec _objectCodec;
    
    protected JsonParserBase(final IOContext ioCtxt, final int features, final ObjectCodec codec) {
        super(ioCtxt, features);
        this._objectCodec = codec;
    }
    
    @Override
    public ObjectCodec getCodec() {
        return this._objectCodec;
    }
    
    @Override
    public void setCodec(final ObjectCodec c) {
        this._objectCodec = c;
    }
    
    @Override
    public final JacksonFeatureSet<StreamReadCapability> getReadCapabilities() {
        return JsonParserBase.JSON_READ_CAPABILITIES;
    }
    
    @Override
    public NumberTypeFP getNumberTypeFP() throws IOException {
        return NumberTypeFP.UNKNOWN;
    }
    
    @Override
    public abstract JsonLocation currentLocation();
    
    @Override
    public abstract JsonLocation currentTokenLocation();
    
    @Override
    protected abstract JsonLocation _currentLocationMinusOne();
    
    @Deprecated
    @Override
    public final JsonLocation getCurrentLocation() {
        return this.currentLocation();
    }
    
    @Deprecated
    @Override
    public final JsonLocation getTokenLocation() {
        return this.currentTokenLocation();
    }
    
    static {
        FEAT_MASK_TRAILING_COMMA = Feature.ALLOW_TRAILING_COMMA.getMask();
        FEAT_MASK_LEADING_ZEROS = Feature.ALLOW_NUMERIC_LEADING_ZEROS.getMask();
        FEAT_MASK_NON_NUM_NUMBERS = Feature.ALLOW_NON_NUMERIC_NUMBERS.getMask();
        FEAT_MASK_ALLOW_MISSING = Feature.ALLOW_MISSING_VALUES.getMask();
        FEAT_MASK_ALLOW_SINGLE_QUOTES = Feature.ALLOW_SINGLE_QUOTES.getMask();
        FEAT_MASK_ALLOW_UNQUOTED_NAMES = Feature.ALLOW_UNQUOTED_FIELD_NAMES.getMask();
        FEAT_MASK_ALLOW_JAVA_COMMENTS = Feature.ALLOW_COMMENTS.getMask();
        FEAT_MASK_ALLOW_YAML_COMMENTS = Feature.ALLOW_YAML_COMMENTS.getMask();
        INPUT_CODES_LATIN1 = CharTypes.getInputCodeLatin1();
        INPUT_CODES_UTF8 = CharTypes.getInputCodeUtf8();
    }
}
