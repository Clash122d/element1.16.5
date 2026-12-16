// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.jodd.typeconverter;

import ru.elementcraft.commons.__libraries__.jodd.typeconverter.impl.CollectionConverter;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.jodd.util.ClassUtil;
import ru.elementcraft.commons.__libraries__.jodd.typeconverter.impl.UUIDConverter;
import java.util.UUID;
import ru.elementcraft.commons.__libraries__.jodd.typeconverter.impl.TimeZoneConverter;
import java.util.TimeZone;
import ru.elementcraft.commons.__libraries__.jodd.typeconverter.impl.LocaleConverter;
import java.util.Locale;
import ru.elementcraft.commons.__libraries__.jodd.typeconverter.impl.URLConverter;
import java.net.URL;
import ru.elementcraft.commons.__libraries__.jodd.typeconverter.impl.URIConverter;
import java.net.URI;
import ru.elementcraft.commons.__libraries__.jodd.typeconverter.impl.ClassArrayConverter;
import ru.elementcraft.commons.__libraries__.jodd.typeconverter.impl.ClassConverter;
import ru.elementcraft.commons.__libraries__.jodd.typeconverter.impl.FileConverter;
import java.io.File;
import ru.elementcraft.commons.__libraries__.jodd.typeconverter.impl.LocalTimeConverter;
import java.time.LocalTime;
import ru.elementcraft.commons.__libraries__.jodd.typeconverter.impl.LocalDateConverter;
import java.time.LocalDate;
import ru.elementcraft.commons.__libraries__.jodd.typeconverter.impl.LocalDateTimeConverter;
import java.time.LocalDateTime;
import ru.elementcraft.commons.__libraries__.jodd.typeconverter.impl.CalendarConverter;
import java.util.Calendar;
import ru.elementcraft.commons.__libraries__.jodd.typeconverter.impl.SqlTimestampConverter;
import java.sql.Timestamp;
import ru.elementcraft.commons.__libraries__.jodd.typeconverter.impl.SqlTimeConverter;
import java.sql.Time;
import ru.elementcraft.commons.__libraries__.jodd.typeconverter.impl.SqlDateConverter;
import ru.elementcraft.commons.__libraries__.jodd.typeconverter.impl.DateConverter;
import java.util.Date;
import ru.elementcraft.commons.__libraries__.jodd.typeconverter.impl.BigIntegerConverter;
import java.math.BigInteger;
import ru.elementcraft.commons.__libraries__.jodd.typeconverter.impl.BigDecimalConverter;
import java.math.BigDecimal;
import ru.elementcraft.commons.__libraries__.jodd.typeconverter.impl.ArrayConverter;
import ru.elementcraft.commons.__libraries__.jodd.typeconverter.impl.CharacterArrayConverter;
import ru.elementcraft.commons.__libraries__.jodd.typeconverter.impl.BooleanArrayConverter;
import ru.elementcraft.commons.__libraries__.jodd.typeconverter.impl.DoubleArrayConverter;
import ru.elementcraft.commons.__libraries__.jodd.typeconverter.impl.FloatArrayConverter;
import ru.elementcraft.commons.__libraries__.jodd.typeconverter.impl.LongArrayConverter;
import ru.elementcraft.commons.__libraries__.jodd.typeconverter.impl.IntegerArrayConverter;
import ru.elementcraft.commons.__libraries__.jodd.typeconverter.impl.ShortArrayConverter;
import ru.elementcraft.commons.__libraries__.jodd.typeconverter.impl.ByteArrayConverter;
import ru.elementcraft.commons.__libraries__.jodd.typeconverter.impl.CharacterConverter;
import ru.elementcraft.commons.__libraries__.jodd.typeconverter.impl.BooleanConverter;
import ru.elementcraft.commons.__libraries__.jodd.typeconverter.impl.DoubleConverter;
import ru.elementcraft.commons.__libraries__.jodd.typeconverter.impl.FloatConverter;
import ru.elementcraft.commons.__libraries__.jodd.typeconverter.impl.ByteConverter;
import ru.elementcraft.commons.__libraries__.jodd.typeconverter.impl.LongConverter;
import ru.elementcraft.commons.__libraries__.jodd.typeconverter.impl.ShortConverter;
import ru.elementcraft.commons.__libraries__.jodd.typeconverter.impl.IntegerConverter;
import ru.elementcraft.commons.__libraries__.jodd.typeconverter.impl.StringArrayConverter;
import ru.elementcraft.commons.__libraries__.jodd.typeconverter.impl.StringConverter;
import ru.elementcraft.commons.__libraries__.jodd.util.TypeCache;

public class TypeConverterManager
{
    private static final TypeConverterManager TYPE_CONVERTER_MANAGER;
    private final TypeCache<TypeConverter> converters;
    
    public static TypeConverterManager get() {
        return TypeConverterManager.TYPE_CONVERTER_MANAGER;
    }
    
    public TypeConverterManager() {
        this.converters = (TypeCache<TypeConverter>)TypeCache.createDefault();
        this.registerDefaults();
    }
    
    public void registerDefaults() {
        this.register(String.class, new StringConverter());
        this.register(String[].class, new StringArrayConverter(this));
        final IntegerConverter integerConverter = new IntegerConverter();
        this.register(Integer.class, integerConverter);
        this.register(Integer.TYPE, integerConverter);
        final ShortConverter shortConverter = new ShortConverter();
        this.register(Short.class, shortConverter);
        this.register(Short.TYPE, shortConverter);
        final LongConverter longConverter = new LongConverter();
        this.register(Long.class, longConverter);
        this.register(Long.TYPE, longConverter);
        final ByteConverter byteConverter = new ByteConverter();
        this.register(Byte.class, byteConverter);
        this.register(Byte.TYPE, byteConverter);
        final FloatConverter floatConverter = new FloatConverter();
        this.register(Float.class, floatConverter);
        this.register(Float.TYPE, floatConverter);
        final DoubleConverter doubleConverter = new DoubleConverter();
        this.register(Double.class, doubleConverter);
        this.register(Double.TYPE, doubleConverter);
        final BooleanConverter booleanConverter = new BooleanConverter();
        this.register(Boolean.class, booleanConverter);
        this.register(Boolean.TYPE, booleanConverter);
        final CharacterConverter characterConverter = new CharacterConverter();
        this.register(Character.class, characterConverter);
        this.register(Character.TYPE, characterConverter);
        this.register(byte[].class, new ByteArrayConverter(this));
        this.register(short[].class, new ShortArrayConverter(this));
        this.register(int[].class, new IntegerArrayConverter(this));
        this.register(long[].class, new LongArrayConverter(this));
        this.register(float[].class, new FloatArrayConverter(this));
        this.register(double[].class, new DoubleArrayConverter(this));
        this.register(boolean[].class, new BooleanArrayConverter(this));
        this.register(char[].class, new CharacterArrayConverter(this));
        this.register(Integer[].class, new ArrayConverter<Integer>(this, Integer.class) {
            @Override
            protected Integer[] createArray(final int length) {
                return new Integer[length];
            }
        });
        this.register(Long[].class, new ArrayConverter<Long>(this, Long.class) {
            @Override
            protected Long[] createArray(final int length) {
                return new Long[length];
            }
        });
        this.register(Byte[].class, new ArrayConverter<Byte>(this, Byte.class) {
            @Override
            protected Byte[] createArray(final int length) {
                return new Byte[length];
            }
        });
        this.register(Short[].class, new ArrayConverter<Short>(this, Short.class) {
            @Override
            protected Short[] createArray(final int length) {
                return new Short[length];
            }
        });
        this.register(Float[].class, new ArrayConverter<Float>(this, Float.class) {
            @Override
            protected Float[] createArray(final int length) {
                return new Float[length];
            }
        });
        this.register(Double[].class, new ArrayConverter<Double>(this, Double.class) {
            @Override
            protected Double[] createArray(final int length) {
                return new Double[length];
            }
        });
        this.register(Boolean[].class, new ArrayConverter<Boolean>(this, Boolean.class) {
            @Override
            protected Boolean[] createArray(final int length) {
                return new Boolean[length];
            }
        });
        this.register(Character[].class, new ArrayConverter<Character>(this, Character.class) {
            @Override
            protected Character[] createArray(final int length) {
                return new Character[length];
            }
        });
        this.register(BigDecimal.class, new BigDecimalConverter());
        this.register(BigInteger.class, new BigIntegerConverter());
        this.register((Class<Object>)BigDecimal[].class, new ArrayConverter(this, (Class<Object>)BigDecimal.class));
        this.register((Class<Object>)BigInteger[].class, new ArrayConverter(this, (Class<Object>)BigInteger.class));
        this.register(Date.class, new DateConverter());
        this.register(java.sql.Date.class, new SqlDateConverter());
        this.register(Time.class, new SqlTimeConverter());
        this.register(Timestamp.class, new SqlTimestampConverter());
        this.register(Calendar.class, new CalendarConverter());
        this.register(LocalDateTime.class, new LocalDateTimeConverter());
        this.register(LocalDate.class, new LocalDateConverter());
        this.register(LocalTime.class, new LocalTimeConverter());
        this.register(File.class, new FileConverter());
        this.register(Class.class, new ClassConverter());
        this.register((Class<Class[]>)Class[].class, (TypeConverter<Class[]>)new ClassArrayConverter(this));
        this.register(URI.class, new URIConverter());
        this.register(URL.class, new URLConverter());
        this.register(Locale.class, new LocaleConverter());
        this.register(TimeZone.class, new TimeZoneConverter());
        this.register(UUID.class, new UUIDConverter());
    }
    
    public <T> void register(final Class<T> type, final TypeConverter<T> typeConverter) {
        this.converters.put(type, typeConverter);
    }
    
    public void unregister(final Class type) {
        this.converters.remove(type);
    }
    
    public <T> TypeConverter<T> lookup(final Class<T> type) {
        return this.converters.get(type);
    }
    
    public <T> T convertType(final Object value, final Class<T> destinationType) {
        if (destinationType == Object.class) {
            return (T)value;
        }
        final TypeConverter converter = this.lookup(destinationType);
        if (converter != null) {
            return converter.convert(value);
        }
        if (value == null) {
            return null;
        }
        if (ClassUtil.isInstanceOf(value, destinationType)) {
            return (T)value;
        }
        if (destinationType.isArray()) {
            final ArrayConverter<T> arrayConverter = new ArrayConverter<T>(this, (Class<T>)destinationType.getComponentType());
            return (T)(Object)arrayConverter.convert(value);
        }
        if (destinationType.isEnum()) {
            final Object[] enums = destinationType.getEnumConstants();
            final String valStr = value.toString();
            for (final Object e : enums) {
                if (e.toString().equals(valStr)) {
                    return (T)e;
                }
            }
        }
        if (ClassUtil.isTypeOf(destinationType, Collection.class)) {
            final CollectionConverter<T> collectionConverter = new CollectionConverter<T>(this, (Class<? extends Collection>)destinationType, (Class<T>)Object.class);
            return (T)collectionConverter.convert(value);
        }
        throw new TypeConversionException("Conversion failed of input type: " + value.getClass() + " into: " + destinationType.getName());
    }
    
    public <C extends Collection<T>, T> C convertToCollection(final Object value, final Class<? extends Collection> destinationType, final Class<T> componentType) {
        if (value == null) {
            return null;
        }
        if (ClassUtil.isInstanceOf(value, destinationType)) {
            return (C)value;
        }
        CollectionConverter collectionConverter;
        if (componentType == null) {
            collectionConverter = new CollectionConverter(destinationType, (Class<T>)Object.class);
        }
        else {
            collectionConverter = new CollectionConverter(destinationType, (Class<T>)componentType);
        }
        return (C)collectionConverter.convert(value);
    }
    
    static {
        TYPE_CONVERTER_MANAGER = new TypeConverterManager();
    }
}
