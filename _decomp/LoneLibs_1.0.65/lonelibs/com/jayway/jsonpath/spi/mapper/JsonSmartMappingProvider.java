// 
// Decompiled by Procyon v0.6.0
// 

package lonelibs.com.jayway.jsonpath.spi.mapper;

import java.text.ParseException;
import java.text.DateFormat;
import java.math.BigInteger;
import java.util.Date;
import java.math.BigDecimal;
import lonelibs.net.minidev.json.writer.JsonReaderI;
import lonelibs.com.jayway.jsonpath.TypeRef;
import lonelibs.net.minidev.json.JSONValue;
import lonelibs.com.jayway.jsonpath.Configuration;
import java.util.concurrent.Callable;
import lonelibs.net.minidev.json.writer.JsonReader;

public class JsonSmartMappingProvider implements MappingProvider
{
    private static JsonReader DEFAULT;
    private final Callable<JsonReader> factory;
    
    public JsonSmartMappingProvider(final JsonReader jsonReader) {
        this(new Callable<JsonReader>() {
            @Override
            public JsonReader call() {
                return jsonReader;
            }
        });
    }
    
    public JsonSmartMappingProvider(final Callable<JsonReader> factory) {
        this.factory = factory;
    }
    
    public JsonSmartMappingProvider() {
        this(JsonSmartMappingProvider.DEFAULT);
    }
    
    @Override
    public <T> T map(final Object source, final Class<T> targetType, final Configuration configuration) {
        if (source == null) {
            return null;
        }
        if (targetType.isAssignableFrom(source.getClass())) {
            return (T)source;
        }
        try {
            if (!configuration.jsonProvider().isMap(source) && !configuration.jsonProvider().isArray(source)) {
                return this.factory.call().getMapper(targetType).convert(source);
            }
            final String s = configuration.jsonProvider().toJson(source);
            return JSONValue.parse(s, targetType);
        }
        catch (final Exception e) {
            throw new MappingException(e);
        }
    }
    
    @Override
    public <T> T map(final Object source, final TypeRef<T> targetType, final Configuration configuration) {
        throw new UnsupportedOperationException("Json-smart provider does not support TypeRef! Use a Jackson or Gson based provider");
    }
    
    static {
        (JsonSmartMappingProvider.DEFAULT = new JsonReader()).registerReader(Long.class, new LongReader());
        JsonSmartMappingProvider.DEFAULT.registerReader(Long.TYPE, new LongReader());
        JsonSmartMappingProvider.DEFAULT.registerReader(Integer.class, new IntegerReader());
        JsonSmartMappingProvider.DEFAULT.registerReader(Integer.TYPE, new IntegerReader());
        JsonSmartMappingProvider.DEFAULT.registerReader(Double.class, new DoubleReader());
        JsonSmartMappingProvider.DEFAULT.registerReader(Double.TYPE, new DoubleReader());
        JsonSmartMappingProvider.DEFAULT.registerReader(Float.class, new FloatReader());
        JsonSmartMappingProvider.DEFAULT.registerReader(Float.TYPE, new FloatReader());
        JsonSmartMappingProvider.DEFAULT.registerReader(BigDecimal.class, new BigDecimalReader());
        JsonSmartMappingProvider.DEFAULT.registerReader(String.class, new StringReader());
        JsonSmartMappingProvider.DEFAULT.registerReader(Date.class, new DateReader());
        JsonSmartMappingProvider.DEFAULT.registerReader(BigInteger.class, new BigIntegerReader());
        JsonSmartMappingProvider.DEFAULT.registerReader(Boolean.TYPE, new BooleanReader());
    }
    
    private static class StringReader extends JsonReaderI<String>
    {
        public StringReader() {
            super(null);
        }
        
        @Override
        public String convert(final Object src) {
            if (src == null) {
                return null;
            }
            return src.toString();
        }
    }
    
    private static class IntegerReader extends JsonReaderI<Integer>
    {
        public IntegerReader() {
            super(null);
        }
        
        @Override
        public Integer convert(final Object src) {
            if (src == null) {
                return null;
            }
            if (Integer.class.isAssignableFrom(src.getClass())) {
                return (Integer)src;
            }
            if (Long.class.isAssignableFrom(src.getClass())) {
                return ((Long)src).intValue();
            }
            if (Double.class.isAssignableFrom(src.getClass())) {
                return ((Double)src).intValue();
            }
            if (BigDecimal.class.isAssignableFrom(src.getClass())) {
                return ((BigDecimal)src).intValue();
            }
            if (Float.class.isAssignableFrom(src.getClass())) {
                return ((Float)src).intValue();
            }
            if (String.class.isAssignableFrom(src.getClass())) {
                return Integer.valueOf(src.toString());
            }
            throw new MappingException("can not map a " + src.getClass() + " to " + Integer.class.getName());
        }
    }
    
    private static class LongReader extends JsonReaderI<Long>
    {
        public LongReader() {
            super(null);
        }
        
        @Override
        public Long convert(final Object src) {
            if (src == null) {
                return null;
            }
            if (Long.class.isAssignableFrom(src.getClass())) {
                return (Long)src;
            }
            if (Integer.class.isAssignableFrom(src.getClass())) {
                return (long)src;
            }
            if (Double.class.isAssignableFrom(src.getClass())) {
                return ((Double)src).longValue();
            }
            if (BigDecimal.class.isAssignableFrom(src.getClass())) {
                return ((BigDecimal)src).longValue();
            }
            if (Float.class.isAssignableFrom(src.getClass())) {
                return ((Float)src).longValue();
            }
            if (String.class.isAssignableFrom(src.getClass())) {
                return Long.valueOf(src.toString());
            }
            throw new MappingException("can not map a " + src.getClass() + " to " + Long.class.getName());
        }
    }
    
    private static class DoubleReader extends JsonReaderI<Double>
    {
        public DoubleReader() {
            super(null);
        }
        
        @Override
        public Double convert(final Object src) {
            if (src == null) {
                return null;
            }
            if (Double.class.isAssignableFrom(src.getClass())) {
                return (Double)src;
            }
            if (Integer.class.isAssignableFrom(src.getClass())) {
                return (double)src;
            }
            if (Long.class.isAssignableFrom(src.getClass())) {
                return (double)src;
            }
            if (BigDecimal.class.isAssignableFrom(src.getClass())) {
                return ((BigDecimal)src).doubleValue();
            }
            if (Float.class.isAssignableFrom(src.getClass())) {
                return (double)src;
            }
            if (String.class.isAssignableFrom(src.getClass())) {
                return Double.valueOf(src.toString());
            }
            throw new MappingException("can not map a " + src.getClass() + " to " + Double.class.getName());
        }
    }
    
    private static class FloatReader extends JsonReaderI<Float>
    {
        public FloatReader() {
            super(null);
        }
        
        @Override
        public Float convert(final Object src) {
            if (src == null) {
                return null;
            }
            if (Float.class.isAssignableFrom(src.getClass())) {
                return (Float)src;
            }
            if (Integer.class.isAssignableFrom(src.getClass())) {
                return (float)src;
            }
            if (Long.class.isAssignableFrom(src.getClass())) {
                return (float)src;
            }
            if (BigDecimal.class.isAssignableFrom(src.getClass())) {
                return ((BigDecimal)src).floatValue();
            }
            if (Double.class.isAssignableFrom(src.getClass())) {
                return ((Double)src).floatValue();
            }
            if (String.class.isAssignableFrom(src.getClass())) {
                return Float.valueOf(src.toString());
            }
            throw new MappingException("can not map a " + src.getClass() + " to " + Float.class.getName());
        }
    }
    
    private static class BigDecimalReader extends JsonReaderI<BigDecimal>
    {
        public BigDecimalReader() {
            super(null);
        }
        
        @Override
        public BigDecimal convert(final Object src) {
            if (src == null) {
                return null;
            }
            return new BigDecimal(src.toString());
        }
    }
    
    private static class BigIntegerReader extends JsonReaderI<BigInteger>
    {
        public BigIntegerReader() {
            super(null);
        }
        
        @Override
        public BigInteger convert(final Object src) {
            if (src == null) {
                return null;
            }
            return new BigInteger(src.toString());
        }
    }
    
    private static class DateReader extends JsonReaderI<Date>
    {
        public DateReader() {
            super(null);
        }
        
        @Override
        public Date convert(final Object src) {
            if (src == null) {
                return null;
            }
            if (Date.class.isAssignableFrom(src.getClass())) {
                return (Date)src;
            }
            if (Long.class.isAssignableFrom(src.getClass())) {
                return new Date((long)src);
            }
            if (String.class.isAssignableFrom(src.getClass())) {
                try {
                    return DateFormat.getInstance().parse(src.toString());
                }
                catch (final ParseException e) {
                    throw new MappingException(e);
                }
            }
            throw new MappingException("can not map a " + src.getClass() + " to " + Date.class.getName());
        }
    }
    
    private static class BooleanReader extends JsonReaderI<Boolean>
    {
        public BooleanReader() {
            super(null);
        }
        
        @Override
        public Boolean convert(final Object src) {
            if (src == null) {
                return null;
            }
            if (Boolean.class.isAssignableFrom(src.getClass())) {
                return (Boolean)src;
            }
            throw new MappingException("can not map a " + src.getClass() + " to " + Boolean.class.getName());
        }
    }
}
