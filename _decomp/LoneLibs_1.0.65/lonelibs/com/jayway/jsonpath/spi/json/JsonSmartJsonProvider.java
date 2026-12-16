// 
// Decompiled by Procyon v0.6.0
// 

package lonelibs.com.jayway.jsonpath.spi.json;

import lonelibs.net.minidev.json.parser.JSONParser;
import lonelibs.net.minidev.json.JSONArray;
import java.util.List;
import lonelibs.net.minidev.json.JSONObject;
import lonelibs.net.minidev.json.JSONStyle;
import java.util.Map;
import java.io.UnsupportedEncodingException;
import lonelibs.com.jayway.jsonpath.JsonPathException;
import java.io.Reader;
import java.io.InputStreamReader;
import java.io.InputStream;
import lonelibs.net.minidev.json.parser.ParseException;
import lonelibs.com.jayway.jsonpath.InvalidJsonException;
import lonelibs.net.minidev.json.JSONValue;
import lonelibs.net.minidev.json.writer.JsonReaderI;

public class JsonSmartJsonProvider extends AbstractJsonProvider
{
    private final int parseMode;
    private final JsonReaderI<?> mapper;
    
    public JsonSmartJsonProvider() {
        this(-1, JSONValue.defaultReader.DEFAULT_ORDERED);
    }
    
    public JsonSmartJsonProvider(final int parseMode) {
        this(parseMode, JSONValue.defaultReader.DEFAULT_ORDERED);
    }
    
    public JsonSmartJsonProvider(final int parseMode, final JsonReaderI<?> mapper) {
        this.parseMode = parseMode;
        this.mapper = mapper;
    }
    
    @Override
    public Object createArray() {
        return this.mapper.createArray();
    }
    
    @Override
    public Object createMap() {
        return this.mapper.createObject();
    }
    
    @Override
    public Object parse(final String json) {
        try {
            return this.createParser().parse(json, this.mapper);
        }
        catch (final ParseException e) {
            throw new InvalidJsonException(e);
        }
    }
    
    @Override
    public Object parse(final InputStream jsonStream, final String charset) throws InvalidJsonException {
        try {
            return this.createParser().parse(new InputStreamReader(jsonStream, charset), this.mapper);
        }
        catch (final ParseException e) {
            throw new InvalidJsonException(e);
        }
        catch (final UnsupportedEncodingException e2) {
            throw new JsonPathException(e2);
        }
    }
    
    @Override
    public String toJson(final Object obj) {
        if (obj instanceof Map) {
            return JSONObject.toJSONString((Map<String, ?>)obj, JSONStyle.LT_COMPRESS);
        }
        if (obj instanceof List) {
            return JSONArray.toJSONString((List<?>)obj, JSONStyle.LT_COMPRESS);
        }
        if (obj instanceof Number || obj instanceof Boolean) {
            return JSONValue.toJSONString(obj);
        }
        throw new UnsupportedOperationException(obj.getClass().getName() + " can not be converted to JSON");
    }
    
    private JSONParser createParser() {
        return new JSONParser(this.parseMode);
    }
}
