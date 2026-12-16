// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.util.sentry.marshaller.json;

import de.Keyle.MyPet.api.util.logger.slf4j.LoggerFactory;
import com.fasterxml.jackson.core.JsonStreamContext;
import com.fasterxml.jackson.core.TreeNode;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.io.InputStream;
import com.fasterxml.jackson.core.Base64Variant;
import com.fasterxml.jackson.core.SerializableString;
import com.fasterxml.jackson.core.Version;
import com.fasterxml.jackson.core.ObjectCodec;
import java.util.Iterator;
import java.util.Collection;
import de.Keyle.MyPet.util.sentry.util.Util;
import java.util.Map;
import java.io.IOException;
import de.Keyle.MyPet.api.util.logger.slf4j.Logger;
import com.fasterxml.jackson.core.JsonGenerator;

public class SentryJsonGenerator extends JsonGenerator
{
    private static final Logger logger;
    private static final String RECURSION_LIMIT_HIT = "<recursion limit hit>";
    private static final int MAX_LENGTH_LIST = 10;
    private static final int MAX_SIZE_MAP = 50;
    private static final int MAX_LENGTH_STRING = 400;
    private static final int MAX_NESTING = 3;
    private static final String ELIDED = "...";
    private int maxLengthList;
    private int maxLengthString;
    private int maxSizeMap;
    private int maxNesting;
    private JsonGenerator generator;
    
    public SentryJsonGenerator(final JsonGenerator generator) {
        this.generator = generator;
        this.maxLengthList = 10;
        this.maxLengthString = 400;
        this.maxSizeMap = 50;
        this.maxNesting = 3;
    }
    
    public void writeObject(final Object value) throws IOException {
        this.writeObject(value, 0);
    }
    
    private void writeObject(final Object value, final int recursionLevel) throws IOException {
        if (recursionLevel >= this.maxNesting) {
            this.generator.writeString("<recursion limit hit>");
            return;
        }
        if (value == null) {
            this.generator.writeNull();
        }
        else if (value.getClass().isArray()) {
            this.generator.writeStartArray();
            this.writeArray(value, recursionLevel);
            this.generator.writeEndArray();
        }
        else if (value instanceof Map) {
            this.generator.writeStartObject();
            int i = 0;
            for (final Map.Entry<?, ?> entry : ((Map)value).entrySet()) {
                if (i >= this.maxSizeMap) {
                    break;
                }
                if (entry.getKey() == null) {
                    this.generator.writeFieldName("null");
                }
                else {
                    this.generator.writeFieldName(Util.trimString(entry.getKey().toString(), this.maxLengthString));
                }
                this.writeObject(entry.getValue(), recursionLevel + 1);
                ++i;
            }
            this.generator.writeEndObject();
        }
        else if (value instanceof Collection) {
            this.generator.writeStartArray();
            int i = 0;
            for (final Object subValue : (Collection)value) {
                if (i >= this.maxLengthList) {
                    this.writeElided();
                    break;
                }
                this.writeObject(subValue, recursionLevel + 1);
                ++i;
            }
            this.generator.writeEndArray();
        }
        else if (value instanceof String) {
            this.generator.writeString(Util.trimString((String)value, this.maxLengthString));
        }
        else {
            try {
                this.generator.writeObject(value);
            }
            catch (final IllegalStateException e) {
                SentryJsonGenerator.logger.debug("Couldn't marshal '{}' of type '{}', had to be converted into a String", value, value.getClass());
                try {
                    this.generator.writeString(Util.trimString(value.toString(), this.maxLengthString));
                }
                catch (final IOException | RuntimeException innerE) {
                    this.generator.writeString("<exception calling toString on object>");
                }
            }
        }
    }
    
    private void writeArray(final Object value, final int recursionLevel) throws IOException {
        if (value instanceof byte[]) {
            final byte[] byteArray = (byte[])value;
            for (int i = 0; i < byteArray.length && i < this.maxLengthList; ++i) {
                this.generator.writeNumber((int)byteArray[i]);
            }
            if (byteArray.length > this.maxLengthList) {
                this.writeElided();
            }
        }
        else if (value instanceof short[]) {
            final short[] shortArray = (short[])value;
            for (int i = 0; i < shortArray.length && i < this.maxLengthList; ++i) {
                this.generator.writeNumber((int)shortArray[i]);
            }
            if (shortArray.length > this.maxLengthList) {
                this.writeElided();
            }
        }
        else if (value instanceof int[]) {
            final int[] intArray = (int[])value;
            for (int i = 0; i < intArray.length && i < this.maxLengthList; ++i) {
                this.generator.writeNumber(intArray[i]);
            }
            if (intArray.length > this.maxLengthList) {
                this.writeElided();
            }
        }
        else if (value instanceof long[]) {
            final long[] longArray = (long[])value;
            for (int i = 0; i < longArray.length && i < this.maxLengthList; ++i) {
                this.generator.writeNumber(longArray[i]);
            }
            if (longArray.length > this.maxLengthList) {
                this.writeElided();
            }
        }
        else if (value instanceof float[]) {
            final float[] floatArray = (float[])value;
            for (int i = 0; i < floatArray.length && i < this.maxLengthList; ++i) {
                this.generator.writeNumber(floatArray[i]);
            }
            if (floatArray.length > this.maxLengthList) {
                this.writeElided();
            }
        }
        else if (value instanceof double[]) {
            final double[] doubleArray = (double[])value;
            for (int i = 0; i < doubleArray.length && i < this.maxLengthList; ++i) {
                this.generator.writeNumber(doubleArray[i]);
            }
            if (doubleArray.length > this.maxLengthList) {
                this.writeElided();
            }
        }
        else if (value instanceof char[]) {
            final char[] charArray = (char[])value;
            for (int i = 0; i < charArray.length && i < this.maxLengthList; ++i) {
                this.generator.writeString(String.valueOf(charArray[i]));
            }
            if (charArray.length > this.maxLengthList) {
                this.writeElided();
            }
        }
        else if (value instanceof boolean[]) {
            final boolean[] boolArray = (boolean[])value;
            for (int i = 0; i < boolArray.length && i < this.maxLengthList; ++i) {
                this.generator.writeBoolean(boolArray[i]);
            }
            if (boolArray.length > this.maxLengthList) {
                this.writeElided();
            }
        }
        else {
            final Object[] objArray = (Object[])value;
            for (int i = 0; i < objArray.length && i < this.maxLengthList; ++i) {
                this.writeObject(objArray[i], recursionLevel + 1);
            }
            if (objArray.length > this.maxLengthList) {
                this.writeElided();
            }
        }
    }
    
    private void writeElided() throws IOException {
        this.generator.writeString("...");
    }
    
    public void setMaxLengthList(final int maxLengthList) {
        this.maxLengthList = maxLengthList;
    }
    
    public void setMaxLengthString(final int maxLengthString) {
        this.maxLengthString = maxLengthString;
    }
    
    public void setMaxSizeMap(final int maxSizeMap) {
        this.maxSizeMap = maxSizeMap;
    }
    
    public void setMaxNesting(final int maxNesting) {
        this.maxNesting = maxNesting;
    }
    
    public JsonGenerator setCodec(final ObjectCodec oc) {
        return this.generator.setCodec(oc);
    }
    
    public ObjectCodec getCodec() {
        return this.generator.getCodec();
    }
    
    public Version version() {
        return this.generator.version();
    }
    
    public JsonGenerator enable(final JsonGenerator.Feature f) {
        return this.generator.enable(f);
    }
    
    public JsonGenerator disable(final JsonGenerator.Feature f) {
        return this.generator.disable(f);
    }
    
    public boolean isEnabled(final JsonGenerator.Feature f) {
        return this.generator.isEnabled(f);
    }
    
    public int getFeatureMask() {
        return this.generator.getFeatureMask();
    }
    
    public JsonGenerator setFeatureMask(final int values) {
        return this.generator.setFeatureMask(values);
    }
    
    public JsonGenerator useDefaultPrettyPrinter() {
        return this.generator.useDefaultPrettyPrinter();
    }
    
    public void writeStartArray() throws IOException {
        this.generator.writeStartArray();
    }
    
    public void writeEndArray() throws IOException {
        this.generator.writeEndArray();
    }
    
    public void writeStartObject() throws IOException {
        this.generator.writeStartObject();
    }
    
    public void writeEndObject() throws IOException {
        this.generator.writeEndObject();
    }
    
    public void writeFieldName(final String name) throws IOException {
        this.generator.writeFieldName(name);
    }
    
    public void writeFieldName(final SerializableString name) throws IOException {
        this.generator.writeFieldName(name);
    }
    
    public void writeString(final String text) throws IOException {
        this.generator.writeString(text);
    }
    
    public void writeString(final char[] text, final int offset, final int len) throws IOException {
        this.generator.writeString(text, offset, len);
    }
    
    public void writeString(final SerializableString text) throws IOException {
        this.generator.writeString(text);
    }
    
    public void writeRawUTF8String(final byte[] text, final int offset, final int length) throws IOException {
        this.generator.writeRawUTF8String(text, offset, length);
    }
    
    public void writeUTF8String(final byte[] text, final int offset, final int length) throws IOException {
        this.generator.writeUTF8String(text, offset, length);
    }
    
    public void writeRaw(final String text) throws IOException {
        this.generator.writeRaw(text);
    }
    
    public void writeRaw(final String text, final int offset, final int len) throws IOException {
        this.generator.writeRaw(text, offset, len);
    }
    
    public void writeRaw(final char[] text, final int offset, final int len) throws IOException {
        this.generator.writeRaw(text, offset, len);
    }
    
    public void writeRaw(final char c) throws IOException {
        this.generator.writeRaw(c);
    }
    
    public void writeRawValue(final String text) throws IOException {
        this.generator.writeRawValue(text);
    }
    
    public void writeRawValue(final String text, final int offset, final int len) throws IOException {
        this.generator.writeRawValue(text, offset, len);
    }
    
    public void writeRawValue(final char[] text, final int offset, final int len) throws IOException {
        this.generator.writeRawValue(text, offset, len);
    }
    
    public void writeBinary(final Base64Variant bv, final byte[] data, final int offset, final int len) throws IOException {
        this.generator.writeBinary(bv, data, offset, len);
    }
    
    public int writeBinary(final Base64Variant bv, final InputStream data, final int dataLength) throws IOException {
        return this.generator.writeBinary(bv, data, dataLength);
    }
    
    public void writeNumber(final int v) throws IOException {
        this.generator.writeNumber(v);
    }
    
    public void writeNumber(final long v) throws IOException {
        this.generator.writeNumber(v);
    }
    
    public void writeNumber(final BigInteger v) throws IOException {
        this.generator.writeNumber(v);
    }
    
    public void writeNumber(final double v) throws IOException {
        this.generator.writeNumber(v);
    }
    
    public void writeNumber(final float v) throws IOException {
        this.generator.writeNumber(v);
    }
    
    public void writeNumber(final BigDecimal v) throws IOException {
        this.generator.writeNumber(v);
    }
    
    public void writeNumber(final String encodedValue) throws IOException {
        this.generator.writeNumber(encodedValue);
    }
    
    public void writeBoolean(final boolean state) throws IOException {
        this.generator.writeBoolean(state);
    }
    
    public void writeNull() throws IOException {
        this.generator.writeNull();
    }
    
    public void writeTree(final TreeNode rootNode) throws IOException {
        this.generator.writeTree(rootNode);
    }
    
    public JsonStreamContext getOutputContext() {
        return this.generator.getOutputContext();
    }
    
    public void flush() throws IOException {
        this.generator.flush();
    }
    
    public boolean isClosed() {
        return this.generator.isClosed();
    }
    
    public void close() throws IOException {
        this.generator.close();
    }
    
    static {
        logger = LoggerFactory.getLogger(Util.class);
    }
}
